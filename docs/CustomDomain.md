# Files.Models.CustomDomain

## Example CustomDomain Object

```
{
  "id": 1,
  "workspace_id": 1,
  "available_to_all_workspaces": false,
  "outbound_ip_addresses": [
    "203.0.113.1",
    "203.0.113.2"
  ],
  "domain": "files.example.com",
  "destination": "site_alias",
  "s3_cors_allowed_origins": [
    "https://portal.example.com"
  ],
  "dns_status": "correct",
  "ssl_certificate_id": 1,
  "brick_managed": true,
  "folder_behavior_id": 1,
  "ip_addresses": [
    "203.0.113.1",
    "203.0.113.2"
  ],
  "created_at": "2000-01-01T01:00:00Z",
  "updated_at": "2000-01-01T01:00:00Z"
}
```

* `id` / `id`  (int64): Custom Domain ID.
* `workspace_id` / `workspaceId`  (int64): Workspace ID (0 for the default workspace).
* `available_to_all_workspaces` / `availableToAllWorkspaces`  (boolean): Allow all workspaces to use this default-workspace Custom Domain.
* `outbound_ip_addresses` / `outboundIpAddresses`  (array(string)): Eligible public IP addresses for Remote Server outbound connections. Empty when this Custom Domain is not eligible for outbound selection.
* `domain` / `domain`  (string): Customer-owned domain name.
* `destination` / `destination`  (string): Where this custom domain routes. Can be `site_alias`, `public_hosting`, `s3_endpoint`, `file_content`, or `unassigned` (not routing traffic). Each Site can have one File Content domain in its default workspace. It applies to the whole Site and uses the Site's existing dedicated HTTPS IPs. Set to `unassigned` automatically when a bound `public_hosting` folder behavior is deleted, and can be set manually via the API for any reason.
* `s3_cors_allowed_origins` / `s3CorsAllowedOrigins`  (array(string)): Exact HTTP or HTTPS origins allowed to make cross-origin S3 requests on this custom domain. Requires destination s3_endpoint. Include nondefault ports when needed. Wildcards and null origins are not supported. An unset or empty list disables CORS.
* `dns_status` / `dnsStatus`  (string): Current DNS verification status.
* `ssl_certificate_id` / `sslCertificateId`  (int64): Current SSL certificate ID.
* `brick_managed` / `brickManaged`  (boolean): Is this domain's SSL certificate automatically managed and renewed by Files.com?
* `folder_behavior_id` / `folderBehaviorId`  (int64): Public Hosting behavior ID when this domain routes to a specific Public Hosting behavior.  Preserved as historical context when `destination` becomes `unassigned`.
* `ip_addresses` / `ipAddresses`  (array(string)): Dedicated public IP addresses allocated to this Custom Domain.
* `created_at` / `createdAt`  (date-time): When this Custom Domain was created.
* `updated_at` / `updatedAt`  (date-time): When this Custom Domain was last updated.


---

## List Custom Domains

```java
HashMap<String, Object> parameters = new HashMap<>();
ListIterator<CustomDomain> customDomains = CustomDomain.list(parameters, null);
```

### Parameters

* `cursor` (String): Used for pagination.  When a list request has more records available, cursors are provided in the response headers `X-Files-Cursor-Next` and `X-Files-Cursor-Prev`.  Send one of those cursor value here to resume an existing list from the next available record.  Note: many of our SDKs have iterator methods that will automatically handle cursor-based pagination.
* `per_page` (Long): Number of records to show per page.  (Max: 10000, 1,000 or less is recommended).
* `sort_by` (Object): If set, sort records by the specified field in either `asc` or `desc` direction. Valid fields are `workspace_id`, `id` or `available_to_all_workspaces`.
* `filter` (Object): If set, return records where the specified field is equal to the supplied value. Valid fields are `workspace_id`.


---

## Show Custom Domain

```java
HashMap<String, Object> parameters = new HashMap<>();
CustomDomain customDomain = CustomDomain.find(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Custom Domain ID.


---

## Create Custom Domain

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("available_to_all_workspaces", false);
parameters.put("workspace_id", 0L);
parameters.put("destination", "site_alias");
parameters.put("s3_cors_allowed_origins", new String[] {"https://portal.example.com"});
parameters.put("folder_behavior_id", 1L);
parameters.put("ssl_certificate_id", 1L);
parameters.put("domain", "files.example.com");
CustomDomain customDomain = CustomDomain.create(parameters, null);
```

### Parameters

* `available_to_all_workspaces` (Boolean): Allow all workspaces to use this default-workspace Custom Domain.
* `workspace_id` (Long): Workspace ID (0 for the default workspace).
* `destination` (String): Where this custom domain routes. Can be `site_alias`, `public_hosting`, `s3_endpoint`, `file_content`, or `unassigned` (not routing traffic). Each Site can have one File Content domain in its default workspace. It applies to the whole Site and uses the Site's existing dedicated HTTPS IPs. Set to `unassigned` automatically when a bound `public_hosting` folder behavior is deleted, and can be set manually via the API for any reason.
* `s3_cors_allowed_origins` (String[]): Exact HTTP or HTTPS origins allowed to make cross-origin S3 requests on this custom domain. Requires destination s3_endpoint. Include nondefault ports when needed. Wildcards and null origins are not supported. An unset or empty list disables CORS.
* `folder_behavior_id` (Long): Public Hosting behavior ID when this domain routes to a specific Public Hosting behavior.  Preserved as historical context when `destination` becomes `unassigned`.
* `ssl_certificate_id` (Long): Current SSL certificate ID.
* `domain` (String): Required - Customer-owned domain name.


---

## Allocate dedicated IP addresses to this Custom Domain

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("count", 1L);
CustomDomain customDomain = CustomDomain.createAllocateIp(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Custom Domain ID.
* `count` (Long): Required - Number of dedicated IP addresses to allocate.


---

## Update Custom Domain

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("available_to_all_workspaces", false);
parameters.put("workspace_id", 0L);
parameters.put("destination", "site_alias");
parameters.put("s3_cors_allowed_origins", new String[] {"https://portal.example.com"});
parameters.put("folder_behavior_id", 1L);
parameters.put("ssl_certificate_id", 1L);
parameters.put("domain", "files.example.com");
CustomDomain customDomain = CustomDomain.update(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Custom Domain ID.
* `available_to_all_workspaces` (Boolean): Allow all workspaces to use this default-workspace Custom Domain.
* `workspace_id` (Long): Workspace ID (0 for the default workspace).
* `destination` (String): Where this custom domain routes. Can be `site_alias`, `public_hosting`, `s3_endpoint`, `file_content`, or `unassigned` (not routing traffic). Each Site can have one File Content domain in its default workspace. It applies to the whole Site and uses the Site's existing dedicated HTTPS IPs. Set to `unassigned` automatically when a bound `public_hosting` folder behavior is deleted, and can be set manually via the API for any reason.
* `s3_cors_allowed_origins` (String[]): Exact HTTP or HTTPS origins allowed to make cross-origin S3 requests on this custom domain. Requires destination s3_endpoint. Include nondefault ports when needed. Wildcards and null origins are not supported. An unset or empty list disables CORS.
* `folder_behavior_id` (Long): Public Hosting behavior ID when this domain routes to a specific Public Hosting behavior.  Preserved as historical context when `destination` becomes `unassigned`.
* `ssl_certificate_id` (Long): Current SSL certificate ID.
* `domain` (String): Customer-owned domain name.


---

## Delete Custom Domain

```java
HashMap<String, Object> parameters = new HashMap<>();
CustomDomain.delete(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Custom Domain ID.


---

## Update Custom Domain

```java
CustomDomain customDomain = CustomDomain.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("available_to_all_workspaces", false);
parameters.put("workspace_id", 0L);
parameters.put("destination", "site_alias");
parameters.put("s3_cors_allowed_origins", new String[] {"https://portal.example.com"});
parameters.put("folder_behavior_id", 1L);
parameters.put("ssl_certificate_id", 1L);
parameters.put("domain", "files.example.com");
CustomDomain result = customDomain.update(parameters);
```

### Parameters

* `id` (Long): Required - Custom Domain ID.
* `available_to_all_workspaces` (Boolean): Allow all workspaces to use this default-workspace Custom Domain.
* `workspace_id` (Long): Workspace ID (0 for the default workspace).
* `destination` (String): Where this custom domain routes. Can be `site_alias`, `public_hosting`, `s3_endpoint`, `file_content`, or `unassigned` (not routing traffic). Each Site can have one File Content domain in its default workspace. It applies to the whole Site and uses the Site's existing dedicated HTTPS IPs. Set to `unassigned` automatically when a bound `public_hosting` folder behavior is deleted, and can be set manually via the API for any reason.
* `s3_cors_allowed_origins` (String[]): Exact HTTP or HTTPS origins allowed to make cross-origin S3 requests on this custom domain. Requires destination s3_endpoint. Include nondefault ports when needed. Wildcards and null origins are not supported. An unset or empty list disables CORS.
* `folder_behavior_id` (Long): Public Hosting behavior ID when this domain routes to a specific Public Hosting behavior.  Preserved as historical context when `destination` becomes `unassigned`.
* `ssl_certificate_id` (Long): Current SSL certificate ID.
* `domain` (String): Customer-owned domain name.


---

## Delete Custom Domain

```java
CustomDomain customDomain = CustomDomain.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
customDomain.delete(parameters);
```

### Parameters

* `id` (Long): Required - Custom Domain ID.
