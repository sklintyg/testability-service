# SendMessageToCare SOAP Implementation Guide

This package contains DTOs and marshalling utilities for constructing valid SOAP/XML messages conforming to the Swedish healthcare messaging protocol (SendMessageToCare).

## Files Overview

### Core DTOs
- **SendMessageToCareDto.java** - Main message DTO (record) with all required and optional fields
- **IntygIdDto.java** - Certificate ID (OID root + extension)
- **PersonIdDto.java** - Swedish person ID (OID root + 12-digit ID)
- **AmnesKodDto.java** - Message subject/topic code (AVSTMN, PAMIN, KOMPLT, etc.)
- **PartKodDto.java** - Sender organization code (FKASSA, etc.)
- **SkickatAvDto.java** - Sender information container
- **MeddelandeReferensDto.java** - Reference to another message
- **KompletteringDto.java** - Completion request item (repeatable)

### Utilities
- **SendMessageToCareMarshaller.java** - Converts DTOs to valid SOAP/XML strings
- **SendMessageToCareExamples.java** - Usage examples and quick reference

## Quick Start

### 1. Create a Simple Inquiry Message

```java
SendMessageToCareDto message = new SendMessageToCareDto(
    UUID.randomUUID().toString(),           // meddelandeId
    LocalDateTime.now(),                    // skickatTidpunkt
    new IntygIdDto("TSTNMT2321000156-105F", "12345"),     // intygsId
    new PersonIdDto("1.2.752.129.2.1.3.1", "194011306125"), // patientPersonId
    "TSTNMT2321000156-1004",                // logiskAdressMottagare
    new AmnesKodDto("AVSTMN", "Inquiry"),   // amne
    "Please clarify the diagnosis.",        // meddelande
    new SkickatAvDto(                       // skickatAv
        new PartKodDto("FKASSA", "Försäkringskassan")
    ),
    null,                                   // referensId
    "Diagnosis Clarification",              // rubrik
    LocalDate.now().plusDays(14),          // sistaDatumForSvar
    null,                                   // paminnelseMeddelandeId
    null,                                   // komplettering
    null                                    // svarPa
);
```

### 2. Convert to SOAP/XML

```java
String soapXml = SendMessageToCareMarshaller.toSoapXml(
    message,
    "T_SERVICES_SE165565594230-105M"  // recipient HSA ID
);
System.out.println(soapXml);
```

### 3. Result

Produces a complete, valid SOAP 1.1 envelope:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope
  xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
  xmlns:urn="urn:riv:itintegration:registry:1"
  xmlns:urn1="urn:riv:clinicalprocess:healthcond:certificate:SendMessageToCareResponder:2"
  xmlns:urn2="urn:riv:clinicalprocess:healthcond:certificate:types:3"
  xmlns:urn3="urn:riv:clinicalprocess:healthcond:certificate:3">
  <soapenv:Header>
    <urn:LogicalAddress>T_SERVICES_SE165565594230-105M</urn:LogicalAddress>
  </soapenv:Header>
  <soapenv:Body>
    <urn1:SendMessageToCare>
      <urn1:meddelande-id>12345-67890-abcdef</urn1:meddelande-id>
      <urn1:skickatTidpunkt>2026-02-04T14:30:45</urn1:skickatTidpunkt>
      <!-- ... other fields ... -->
    </urn1:SendMessageToCare>
  </soapenv:Body>
</soapenv:Envelope>
```

## Message Types

The `amne` (subject) field determines the message type:

### AVSTMN - Inquiry
Used when asking a question about a certificate.

**Required fields:**
- `amne.code = "AVSTMN"`

**Optional fields:**
- `rubrik` - Subject line
- `sistaDatumForSvar` - Deadline for response (recommended)

**Skip these:**
- `paminnelseMeddelandeId`
- `komplettering`
- `svarPa`

### PAMIN - Reminder
Follow-up to an unanswered inquiry.

**Required fields:**
- `amne.code = "PAMIN"`
- `paminnelseMeddelandeId` - ID of original inquiry

**Skip these:**
- `sistaDatumForSvar`
- `komplettering`
- `svarPa`

### KOMPLT - Completion/Supplementary Request
Request specific information to complete the certificate.

**Required fields:**
- `amne.code = "KOMPLT"`
- `komplettering` - List of question references (can have multiple items)

**Optional fields:**
- `sistaDatumForSvar` - New deadline for response
- `rubrik` - Subject line

**Skip these:**
- `paminnelseMeddelandeId`
- `svarPa`

**Example komplettering entries:**
```java
List.of(
    new KompletteringDto("6.2", null, "Provide work environment details"),
    new KompletteringDto("8.1", 2, "Update second instance"),
    new KompletteringDto("4.3", null, "Add medication info")
)
```

### SVARFRAGEREFERENS - Answer/Reply
Response to a previous inquiry.

**Required fields:**
- `amne.code = "SVARFRAGEREFERENS"`
- `svarPa` - Reference to original inquiry ID

**Skip these:**
- `paminnelseMeddelandeId`
- `komplettering`

### KONTKT - Contact
General contact message.

**Required fields:**
- `amne.code = "KONTKT"`

**Use like:** AVSTMN

### OVRIGT - Other
Catch-all for other message types.

**Required fields:**
- `amne.code = "OVRIGT"`

## Field Reference

### Common/Always Required

| Field | Type | Format | Example |
|-------|------|--------|---------|
| `meddelandeId` | String | UUID | `"12345678-1234-1234-1234-123456789012"` |
| `skickatTidpunkt` | LocalDateTime | ISO 8601 | `2026-02-04T14:30:45` |
| `intygsId` | IntygIdDto | OID + extension | root: `"TSTNMT2321000156-105F"`, extension: `"12345"` |
| `patientPersonId` | PersonIdDto | OID + 12-digit ID | root: `"1.2.752.129.2.1.3.1"`, extension: `"194011306125"` |
| `logiskAdressMottagare` | String | HSA ID | `"TSTNMT2321000156-1004"` |
| `amne` | AmnesKodDto | Code + system | code: `"AVSTMN"`, codeSystem: `"ffa59d8f-8d7e-46ae-ac9e-31804e8e8499"` |
| `meddelande` | String | Text (any) | `"Please clarify the diagnosis."` |
| `skickatAv` | SkickatAvDto | Part + contacts | part.code: `"FKASSA"` |

### Optional Fields

| Field | Type | Format | When to Use |
|-------|------|--------|------------|
| `referensId` | String | Free text | External reference identifier |
| `rubrik` | String | Text | Subject/title line |
| `sistaDatumForSvar` | LocalDate | YYYY-MM-DD | Deadline (AVSTMN, SVARFRAGEREFERENS) |
| `paminnelseMeddelandeId` | String | UUID | Original message ID (PAMIN only) |
| `komplettering` | List<KompletteringDto> | Array | Completion requests (KOMPLT only) |
| `svarPa` | MeddelandeReferensDto | Message ID + optional ref | Original inquiry ID (SVARFRAGEREFERENS only) |

## Code Examples

See **SendMessageToCareExamples.java** for:
- `buildInquiryMessage()` - AVSTMN example
- `buildReminderMessage()` - PAMIN example
- `buildCompletionMessage()` - KOMPLT example
- `buildReplyMessage()` - SVARFRAGEREFERENS example

## Validation

The marshaller performs basic validation:
- All required fields must be present and non-empty
- `skickatTidpunkt` and `sistaDatumForSvar` must be valid dates
- Invalid data throws `IllegalArgumentException`

**Validated fields:**
- `meddelandeId` (non-empty)
- `skickatTidpunkt` (not null)
- `intygsId` (not null)
- `patientPersonId` (not null)
- `logiskAdressMottagare` (non-empty)
- `amne` (not null)
- `meddelande` (non-empty)
- `skickatAv.part` (not null)

## Integration Notes

- Use `UUID.randomUUID().toString()` for `meddelandeId`
- Use `LocalDateTime.now()` for `skickatTidpunkt`
- Always escape special XML characters (handled by marshaller)
- SOAP header's `LogicalAddress` = recipient's HSA ID
- SOAP namespaces are fixed and automatically included

## Testing

Test data is available in **SendMessageToCareExamples.java**:
```java
SendMessageToCareExamples.printSoapExample();
```

## Compliance

Generated XML conforms to:
- WSDL: `SendMessageToCareInteraction_2.0_RIVTABP21.wsdl`
- SOAP: SOAP 1.1 (document/literal style)
- Encoding: UTF-8
- Schemas: RIV messaging standards (Swedish healthcare)

