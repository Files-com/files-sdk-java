# Files.Models.As2Partner

## Example As2Partner Object

```
{
  "id": 1,
  "workspace_id": 1,
  "as2_station_id": 1,
  "name": "AS2 Partner Name",
  "uri": "example",
  "server_certificate": "require_match",
  "http_auth_username": "username",
  "additional_http_headers": {
    "X-Partner": "acme"
  },
  "default_mime_type": "application/octet-stream",
  "mdn_validation_level": "none",
  "signature_validation_level": "normal",
  "enable_dedicated_ips": true,
  "hex_public_certificate_serial": "A5:EB:C1:95:DC:D8:2B:E7",
  "public_certificate": "example",
  "public_certificate_md5": "example",
  "public_certificate_subject": "example",
  "public_certificate_issuer": "example",
  "public_certificate_serial": "example",
  "public_certificate_not_before": "example",
  "public_certificate_not_after": "example"
}
```

* `id` / `id`  (int64): ID of the AS2 Partner.
* `workspace_id` / `workspaceId`  (int64): ID of the Workspace associated with this AS2 Partner.
* `as2_station_id` / `as2StationId`  (int64): ID of the AS2 Station associated with this partner.
* `name` / `name`  (string): The partner's formal AS2 name.
* `uri` / `uri`  (string): Public URI where we will send the AS2 messages (via HTTP/HTTPS). Changing this clears the saved HTTP Authentication password unless http_auth_password is provided with the change.
* `server_certificate` / `serverCertificate`  (string): Should we require that the remote HTTP server have a valid SSL Certificate for HTTPS? (This only applies to Outgoing AS2 message from Files.com to a Partner.)
* `http_auth_username` / `httpAuthUsername`  (string): Username to send to server for HTTP Authentication.
* `additional_http_headers` / `additionalHttpHeaders`  (object): Additional HTTP Headers for outgoing message sent to this partner.
* `default_mime_type` / `defaultMimeType`  (string): Default mime type of the file attached to the encrypted message
* `mdn_validation_level` / `mdnValidationLevel`  (string): How should Files.com evaluate message transfer success based on a partner's MDN response?  This setting does not affect MDN storage; all MDNs received from a partner are always stored. `none`: MDN is stored for informational purposes only, a successful HTTPS transfer is a successful AS2 transfer. `weak`: Inspect the MDN for MIC and Disposition only. `normal`: `weak` plus validate MDN signature matches body, `strict`: `normal` but do not allow signatures from self-signed or incorrectly purposed certificates. `auto`: Automatically set the correct value for this setting based on next mdn received.
* `signature_validation_level` / `signatureValidationLevel`  (string): Should Files.com require signatures on incoming AS2 messages?  `normal`: require that incoming messages are signed with a valid matching signature. `none`: Unsigned incoming messages are allowed. `auto`: A one-time starting state. The next message received is always accepted and switches this to `normal` if it carries a valid signature, or `none` if it does not.
* `enable_dedicated_ips` / `enableDedicatedIps`  (boolean): If `true`, we will use your site's dedicated IPs for all outbound connections to this AS2 Partner.
* `hex_public_certificate_serial` / `hexPublicCertificateSerial`  (string): Serial of public certificate used for message security in hex format.
* `public_certificate` / `publicCertificate`  (string): Public certificate used for message security.
* `public_certificate_md5` / `publicCertificateMd5`  (string): MD5 hash of public certificate used for message security.
* `public_certificate_subject` / `publicCertificateSubject`  (string): Subject of public certificate used for message security.
* `public_certificate_issuer` / `publicCertificateIssuer`  (string): Issuer of public certificate used for message security.
* `public_certificate_serial` / `publicCertificateSerial`  (string): Serial of public certificate used for message security.
* `public_certificate_not_before` / `publicCertificateNotBefore`  (string): Not before value of public certificate used for message security.
* `public_certificate_not_after` / `publicCertificateNotAfter`  (string): Not after value of public certificate used for message security.
* `http_auth_password` / `httpAuthPassword`  (string): Password to send to server for HTTP Authentication.
* `pkcs12` / `pkcs12`  (string): Base64-encoded PKCS#12 (.pfx or .p12) file containing the partner's public certificate. Provide this instead of public_certificate. Any private key in the file is discarded. A public-only file must contain exactly one certificate.
* `pkcs12_password` / `pkcs12Password`  (string): Password for pkcs12. The file and password are used only for import; the extracted public certificate is stored as PEM.


---

## List AS2 Partners

```java
HashMap<String, Object> parameters = new HashMap<>();
ListIterator<As2Partner> as2Partners = As2Partner.list(parameters, null);
```

### Parameters

* `cursor` (String): Used for pagination.  When a list request has more records available, cursors are provided in the response headers `X-Files-Cursor-Next` and `X-Files-Cursor-Prev`.  Send one of those cursor value here to resume an existing list from the next available record.  Note: many of our SDKs have iterator methods that will automatically handle cursor-based pagination.
* `per_page` (Long): Number of records to show per page.  (Max: 10000, 1,000 or less is recommended).
* `sort_by` (Object): If set, sort records by the specified field in either `asc` or `desc` direction. Valid fields are `workspace_id`, `as2_station_id` or `name`.
* `filter` (Object): If set, return records where the specified field is equal to the supplied value. Valid fields are `as2_station_id` and `workspace_id`. Valid field combinations are `[ workspace_id, as2_station_id ]`.


---

## Show AS2 Partner

```java
HashMap<String, Object> parameters = new HashMap<>();
As2Partner as2Partner = As2Partner.find(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - As2 Partner ID.


---

## Create AS2 Partner

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("enable_dedicated_ips", true);
parameters.put("http_auth_username", "username");
parameters.put("mdn_validation_level", "none");
parameters.put("signature_validation_level", "normal");
parameters.put("server_certificate", "require_match");
parameters.put("default_mime_type", "application/octet-stream");
HashMap<String, Object> map1 = new HashMap<>();
map1.put("X-Partner", "acme");
parameters.put("additional_http_headers", map1);
parameters.put("as2_station_id", 1L);
parameters.put("name", "AS2 Partner Name");
parameters.put("uri", "example");
parameters.put("public_certificate", "example");
As2Partner as2Partner = As2Partner.create(parameters, null);
```

### Parameters

* `enable_dedicated_ips` (Boolean): If `true`, we will use your site's dedicated IPs for all outbound connections to this AS2 Partner.
* `http_auth_username` (String): Username to send to server for HTTP Authentication.
* `http_auth_password` (String): Password to send to server for HTTP Authentication.
* `mdn_validation_level` (String): How should Files.com evaluate message transfer success based on a partner's MDN response?  This setting does not affect MDN storage; all MDNs received from a partner are always stored. `none`: MDN is stored for informational purposes only, a successful HTTPS transfer is a successful AS2 transfer. `weak`: Inspect the MDN for MIC and Disposition only. `normal`: `weak` plus validate MDN signature matches body, `strict`: `normal` but do not allow signatures from self-signed or incorrectly purposed certificates. `auto`: Automatically set the correct value for this setting based on next mdn received.
* `signature_validation_level` (String): Should Files.com require signatures on incoming AS2 messages?  `normal`: require that incoming messages are signed with a valid matching signature. `none`: Unsigned incoming messages are allowed. `auto`: A one-time starting state. The next message received is always accepted and switches this to `normal` if it carries a valid signature, or `none` if it does not.
* `server_certificate` (String): Should we require that the remote HTTP server have a valid SSL Certificate for HTTPS? (This only applies to Outgoing AS2 message from Files.com to a Partner.)
* `default_mime_type` (String): Default mime type of the file attached to the encrypted message
* `additional_http_headers` (Object): Additional HTTP Headers for outgoing message sent to this partner.
* `as2_station_id` (Long): Required - ID of the AS2 Station associated with this partner.
* `name` (String): Required - The partner's formal AS2 name.
* `uri` (String): Required - Public URI where we will send the AS2 messages (via HTTP/HTTPS). Changing this clears the saved HTTP Authentication password unless http_auth_password is provided with the change.
* `public_certificate` (String): Public certificate for AS2 Partner.  Note: This is the certificate for AS2 message security, not a certificate used for HTTPS authentication.
* `pkcs12` (String): Base64-encoded PKCS#12 (.pfx or .p12) file containing the partner's public certificate. Provide this instead of public_certificate. Any private key in the file is discarded. A public-only file must contain exactly one certificate.
* `pkcs12_password` (String): Password for pkcs12. The file and password are used only for import; the extracted public certificate is stored as PEM.


---

## Update AS2 Partner

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("enable_dedicated_ips", true);
parameters.put("http_auth_username", "username");
parameters.put("mdn_validation_level", "none");
parameters.put("signature_validation_level", "normal");
parameters.put("server_certificate", "require_match");
parameters.put("default_mime_type", "application/octet-stream");
HashMap<String, Object> map1 = new HashMap<>();
map1.put("X-Partner", "acme");
parameters.put("additional_http_headers", map1);
parameters.put("name", "AS2 Partner Name");
parameters.put("uri", "example");
parameters.put("public_certificate", "example");
As2Partner as2Partner = As2Partner.update(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - As2 Partner ID.
* `enable_dedicated_ips` (Boolean): If `true`, we will use your site's dedicated IPs for all outbound connections to this AS2 Partner.
* `http_auth_username` (String): Username to send to server for HTTP Authentication.
* `http_auth_password` (String): Password to send to server for HTTP Authentication.
* `mdn_validation_level` (String): How should Files.com evaluate message transfer success based on a partner's MDN response?  This setting does not affect MDN storage; all MDNs received from a partner are always stored. `none`: MDN is stored for informational purposes only, a successful HTTPS transfer is a successful AS2 transfer. `weak`: Inspect the MDN for MIC and Disposition only. `normal`: `weak` plus validate MDN signature matches body, `strict`: `normal` but do not allow signatures from self-signed or incorrectly purposed certificates. `auto`: Automatically set the correct value for this setting based on next mdn received.
* `signature_validation_level` (String): Should Files.com require signatures on incoming AS2 messages?  `normal`: require that incoming messages are signed with a valid matching signature. `none`: Unsigned incoming messages are allowed. `auto`: A one-time starting state. The next message received is always accepted and switches this to `normal` if it carries a valid signature, or `none` if it does not.
* `server_certificate` (String): Should we require that the remote HTTP server have a valid SSL Certificate for HTTPS? (This only applies to Outgoing AS2 message from Files.com to a Partner.)
* `default_mime_type` (String): Default mime type of the file attached to the encrypted message
* `additional_http_headers` (Object): Additional HTTP Headers for outgoing message sent to this partner.
* `name` (String): The partner's formal AS2 name.
* `uri` (String): Public URI where we will send the AS2 messages (via HTTP/HTTPS). Changing this clears the saved HTTP Authentication password unless http_auth_password is provided with the change.
* `public_certificate` (String): Public certificate for AS2 Partner.  Note: This is the certificate for AS2 message security, not a certificate used for HTTPS authentication.
* `pkcs12` (String): Base64-encoded PKCS#12 (.pfx or .p12) file containing the partner's public certificate. Provide this instead of public_certificate. Any private key in the file is discarded. A public-only file must contain exactly one certificate.
* `pkcs12_password` (String): Password for pkcs12. The file and password are used only for import; the extracted public certificate is stored as PEM.


---

## Delete AS2 Partner

```java
HashMap<String, Object> parameters = new HashMap<>();
As2Partner.delete(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - As2 Partner ID.


---

## Update AS2 Partner

```java
As2Partner as2Partner = As2Partner.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("enable_dedicated_ips", true);
parameters.put("http_auth_username", "username");
parameters.put("mdn_validation_level", "none");
parameters.put("signature_validation_level", "normal");
parameters.put("server_certificate", "require_match");
parameters.put("default_mime_type", "application/octet-stream");
HashMap<String, Object> map1 = new HashMap<>();
map1.put("X-Partner", "acme");
parameters.put("additional_http_headers", map1);
parameters.put("name", "AS2 Partner Name");
parameters.put("uri", "example");
parameters.put("public_certificate", "example");
As2Partner result = as2Partner.update(parameters);
```

### Parameters

* `id` (Long): Required - As2 Partner ID.
* `enable_dedicated_ips` (Boolean): If `true`, we will use your site's dedicated IPs for all outbound connections to this AS2 Partner.
* `http_auth_username` (String): Username to send to server for HTTP Authentication.
* `http_auth_password` (String): Password to send to server for HTTP Authentication.
* `mdn_validation_level` (String): How should Files.com evaluate message transfer success based on a partner's MDN response?  This setting does not affect MDN storage; all MDNs received from a partner are always stored. `none`: MDN is stored for informational purposes only, a successful HTTPS transfer is a successful AS2 transfer. `weak`: Inspect the MDN for MIC and Disposition only. `normal`: `weak` plus validate MDN signature matches body, `strict`: `normal` but do not allow signatures from self-signed or incorrectly purposed certificates. `auto`: Automatically set the correct value for this setting based on next mdn received.
* `signature_validation_level` (String): Should Files.com require signatures on incoming AS2 messages?  `normal`: require that incoming messages are signed with a valid matching signature. `none`: Unsigned incoming messages are allowed. `auto`: A one-time starting state. The next message received is always accepted and switches this to `normal` if it carries a valid signature, or `none` if it does not.
* `server_certificate` (String): Should we require that the remote HTTP server have a valid SSL Certificate for HTTPS? (This only applies to Outgoing AS2 message from Files.com to a Partner.)
* `default_mime_type` (String): Default mime type of the file attached to the encrypted message
* `additional_http_headers` (Object): Additional HTTP Headers for outgoing message sent to this partner.
* `name` (String): The partner's formal AS2 name.
* `uri` (String): Public URI where we will send the AS2 messages (via HTTP/HTTPS). Changing this clears the saved HTTP Authentication password unless http_auth_password is provided with the change.
* `public_certificate` (String): Public certificate for AS2 Partner.  Note: This is the certificate for AS2 message security, not a certificate used for HTTPS authentication.
* `pkcs12` (String): Base64-encoded PKCS#12 (.pfx or .p12) file containing the partner's public certificate. Provide this instead of public_certificate. Any private key in the file is discarded. A public-only file must contain exactly one certificate.
* `pkcs12_password` (String): Password for pkcs12. The file and password are used only for import; the extracted public certificate is stored as PEM.


---

## Delete AS2 Partner

```java
As2Partner as2Partner = As2Partner.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
as2Partner.delete(parameters);
```

### Parameters

* `id` (Long): Required - As2 Partner ID.
