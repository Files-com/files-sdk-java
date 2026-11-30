# Files.Models.Bundle

## Example Bundle Object

```
{
  "code": "abc123",
  "color_left": "#0066a7",
  "color_link": "#d34f5d",
  "color_text": "#0066a7",
  "color_top": "#000000",
  "color_top_text": "#ffffff",
  "url": "https://subdomain.files.com/f/12345678",
  "description": "The public description of the bundle.",
  "expires_at": "2000-01-01T01:00:00Z",
  "password_protected": false,
  "permissions": "read",
  "preview_only": false,
  "require_registration": false,
  "require_share_recipient": false,
  "require_logout": true,
  "clickwrap_body": "[Legal text]",
  "form_field_set": {
    "id": 1,
    "title": "Sample Form Title",
    "require_complete_metadata_capture": false,
    "form_layout": [
      1,
      2,
      3,
      4
    ],
    "form_fields": [
      {
        "id": 1,
        "label": "Sample Label",
        "required": true,
        "help_text": "Help Text",
        "field_type": "text",
        "options_for_select": [
          "red",
          "green",
          "blue"
        ],
        "default_option": "red",
        "form_field_set_id": 1
      }
    ],
    "skip_name": true,
    "skip_email": true,
    "skip_company": true,
    "in_use": true
  },
  "skip_name": true,
  "skip_email": true,
  "start_access_on_date": "2000-01-01T01:00:00Z",
  "skip_company": true,
  "id": 1,
  "bypasses_site_expiration_rules": true,
  "created_at": "2000-01-01T01:00:00Z",
  "deleted": true,
  "deleted_at": "2000-01-01T01:00:00Z",
  "dont_separate_submissions_by_folder": true,
  "effective_expires_at": "2000-01-01T01:00:00Z",
  "max_uses": 1,
  "effective_max_uses": 1,
  "internal_name": "Quarterly reports",
  "note": "The internal note on the bundle.",
  "path_template": "{{name}}_{{ip}}",
  "path_template_time_zone": "Eastern Time (US & Canada)",
  "send_email_receipt_to_uploader": true,
  "snapshot_id": 1,
  "user_id": 1,
  "username": "user",
  "group_id": 1,
  "clickwrap_id": 1,
  "inbox_id": 1,
  "watermark_attachment": {
    "name": "My logo",
    "uri": "https://mysite.files.com/.../my_image.png"
  },
  "watermark_value": {
    "gravity": "SouthWest",
    "max_height_or_width": 20,
    "transparency": 25
  },
  "send_one_time_password_to_recipient_at_registration": true,
  "workspace_id": 1,
  "has_inbox": true,
  "dont_allow_folders_in_uploads": true,
  "requested_upload_slots": [
    {
      "name": "Photo ID"
    }
  ],
  "paths": [
    "file.txt"
  ],
  "bundlepaths": [
    {
      "recursive": true,
      "path": "example"
    }
  ]
}
```

* `code` / `code`  (string): Bundle code.  This code forms the end part of the Public URL.
* `color_left` / `colorLeft`  (string): Page link and button color
* `color_link` / `colorLink`  (string): Top bar link color
* `color_text` / `colorText`  (string): Page link and button color
* `color_top` / `colorTop`  (string): Top bar background color
* `color_top_text` / `colorTopText`  (string): Top bar text color
* `url` / `url`  (string): Public URL of Share Link
* `description` / `description`  (string): Public description
* `expires_at` / `expiresAt`  (date-time): Explicit Bundle expiration date/time. If not set, the site-wide expiration setting may apply.
* `password_protected` / `passwordProtected`  (boolean): Is this bundle password protected?
* `permissions` / `permissions`  (string): Permissions that apply to Folders in this Share Link.
* `preview_only` / `previewOnly`  (boolean): Deprecated preview-only Share Link setting. It mirrors whether permissions is preview_only; use permissions for the Share Link permission mode.
* `require_registration` / `requireRegistration`  (boolean): Show a registration page that captures the downloader's name and email address?
* `require_share_recipient` / `requireShareRecipient`  (boolean): Only allow access to recipients who have explicitly received the share via an email sent through the Files.com UI?
* `require_logout` / `requireLogout`  (boolean): If true, we will hide the 'Remember Me' box on the Bundle registration page, requiring that the user logout and log back in every time they visit the page.
* `clickwrap_body` / `clickwrapBody`  (string): Legal text that must be agreed to prior to accessing Bundle.
* `form_field_set` / `formFieldSet`  (formFieldSet): Custom Form to use
* `skip_name` / `skipName`  (boolean): BundleRegistrations can be saved without providing name?
* `skip_email` / `skipEmail`  (boolean): BundleRegistrations can be saved without providing email?
* `start_access_on_date` / `startAccessOnDate`  (date-time): Date when share will start to be accessible. If `nil` access granted right after create.
* `skip_company` / `skipCompany`  (boolean): BundleRegistrations can be saved without providing company?
* `id` / `id`  (int64): Bundle ID
* `bypasses_site_expiration_rules` / `bypassesSiteExpirationRules`  (boolean): If true, this Share Link bypasses site-wide expiration rules. Only site admins may set this.
* `created_at` / `createdAt`  (date-time): Bundle created at date/time
* `deleted` / `deleted`  (boolean): Indicates if the bundle has been deleted.
* `deleted_at` / `deletedAt`  (date-time): Bundle deleted at date/time
* `dont_separate_submissions_by_folder` / `dontSeparateSubmissionsByFolder`  (boolean): Do not create subfolders for files uploaded to this share. Upload-only Share Links with non-recursive folder access require this to be true. If omitted on create, the API sets it to true for those links. Note: there are subtle security pitfalls with allowing anonymous uploads from multiple users to live in the same folder. We strongly discourage use of this option unless absolutely required.
* `effective_expires_at` / `effectiveExpiresAt`  (date-time): Read-only expiration date/time, using the explicit expiration or the site-wide setting when applicable. Null when the Share Link does not expire.
* `max_uses` / `maxUses`  (int64): Visitor limit configured for this Share Link. Null uses the Site-wide cap, if set. The configured limit cannot exceed the Site-wide cap.
* `effective_max_uses` / `effectiveMaxUses`  (int64): Read-only visitor limit actually enforced for this Share Link. Uses the lower of the link limit and the Site-wide cap when both are set. Null means unlimited.
* `internal_name` / `internalName`  (string): Internal name for identifying this Share Link.
* `note` / `note`  (string): Bundle internal note
* `path_template` / `pathTemplate`  (string): Template for creating submission subfolders. Can use the uploader's name, email address, ip, company, `strftime` directives, and any custom form data.
* `path_template_time_zone` / `pathTemplateTimeZone`  (string): Timezone to use when rendering timestamps in path templates.
* `send_email_receipt_to_uploader` / `sendEmailReceiptToUploader`  (boolean): Send delivery receipt to the uploader. Note: For writable share only
* `snapshot_id` / `snapshotId`  (int64): ID of the snapshot containing this bundle's contents.
* `user_id` / `userId`  (int64): Bundle creator user ID
* `username` / `username`  (string): Bundle creator username
* `group_id` / `groupId`  (int64): Owning group ID. If set, members of this group can view, edit, and share this Share Link.
* `clickwrap_id` / `clickwrapId`  (int64): ID of the clickwrap to use with this bundle.
* `inbox_id` / `inboxId`  (int64): ID of the associated inbox, if available.
* `watermark_attachment` / `watermarkAttachment`  (image): Preview watermark image applied to all bundle items.
* `watermark_value` / `watermarkValue`  (object): Preview watermark settings applied to all bundle items. Uses the same keys as Behavior.value
* `send_one_time_password_to_recipient_at_registration` / `sendOneTimePasswordToRecipientAtRegistration`  (boolean): If true, require_share_recipient bundles will send a one-time password to the recipient when they register. Cannot be enabled if the bundle has a password set.
* `workspace_id` / `workspaceId`  (int64): Workspace ID. `0` means the default workspace.
* `has_inbox` / `hasInbox`  (boolean): Does this bundle have an associated inbox?
* `dont_allow_folders_in_uploads` / `dontAllowFoldersInUploads`  (boolean): Should folder uploads be prevented?
* `requested_upload_slots` / `requestedUploadSlots`  (array(object)): Upload slots requested by the associated Inbox. Each slot contains a name used as its label and destination subfolder name.
* `paths` / `paths`  (array(string)): A list of paths in this bundle.  For performance reasons, this is not provided when listing bundles.
* `bundlepaths` / `bundlepaths`  (BundlePath[]): A list of bundlepaths in this bundle.  For performance reasons, this is not provided when listing bundles.
* `password` / `password`  (string): Password for this bundle.
* `form_field_set_id` / `formFieldSetId`  (int64): Id of Form Field Set to use with this bundle
* `create_snapshot` / `createSnapshot`  (boolean): If true, create a snapshot of this bundle's contents.
* `finalize_snapshot` / `finalizeSnapshot`  (boolean): If true, finalize the snapshot of this bundle's contents. Note that `create_snapshot` must also be true.
* `watermark_attachment_file` / `watermarkAttachmentFile`  (file): Preview watermark image applied to all bundle items.
* `watermark_attachment_delete` / `watermarkAttachmentDelete`  (boolean): If true, will delete the file stored in watermark_attachment


---

## List Share Links

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("user_id", 1L);
parameters.put("deleted", false);
ListIterator<Bundle> bundles = Bundle.list(parameters, null);
```

### Parameters

* `user_id` (Long): User ID.  Provide a value of `0` to operate the current session's user.
* `cursor` (String): Used for pagination.  When a list request has more records available, cursors are provided in the response headers `X-Files-Cursor-Next` and `X-Files-Cursor-Prev`.  Send one of those cursor value here to resume an existing list from the next available record.  Note: many of our SDKs have iterator methods that will automatically handle cursor-based pagination.
* `per_page` (Long): Number of records to show per page.  (Max: 10000, 1,000 or less is recommended).
* `sort_by` (Object): If set, sort records by the specified field in either `asc` or `desc` direction. Valid fields are `expires_at`.
* `filter` (Object): If set, return records where the specified field is equal to the supplied value. Valid fields are `created_at`, `expires_at`, `code`, `group_id`, `user_id` or `bypasses_site_expiration_rules`. Valid field combinations are `[ group_id, expires_at ]` and `[ user_id, expires_at ]`.
* `filter_gt` (Object): If set, return records where the specified field is greater than the supplied value. Valid fields are `created_at` and `expires_at`.
* `filter_gteq` (Object): If set, return records where the specified field is greater than or equal the supplied value. Valid fields are `created_at` and `expires_at`.
* `filter_prefix` (Object): If set, return records where the specified field is prefixed by the supplied value. Valid fields are `code`.
* `filter_lt` (Object): If set, return records where the specified field is less than the supplied value. Valid fields are `created_at` and `expires_at`.
* `filter_lteq` (Object): If set, return records where the specified field is less than or equal the supplied value. Valid fields are `created_at` and `expires_at`.
* `deleted` (Boolean): If true, only list deleted Share Links.


---

## Show Share Link

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("deleted", false);
Bundle bundle = Bundle.find(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Bundle ID.
* `deleted` (Boolean): If true, show a deleted Share Link.


---

## Create Share Link

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("user_id", 1L);
parameters.put("paths", new String[] {"file.txt"});
parameters.put("password", "Password");
parameters.put("bypasses_site_expiration_rules", true);
parameters.put("form_field_set_id", 1L);
parameters.put("create_snapshot", false);
parameters.put("dont_separate_submissions_by_folder", true);
parameters.put("expires_at", "2000-01-01T01:00:00Z");
parameters.put("finalize_snapshot", false);
parameters.put("max_uses", 1L);
parameters.put("group_id", 1L);
parameters.put("internal_name", "Quarterly reports");
parameters.put("description", "The public description of the bundle.");
parameters.put("note", "The internal note on the bundle.");
parameters.put("code", "abc123");
parameters.put("path_template", "{{name}}_{{ip}}");
parameters.put("path_template_time_zone", "Eastern Time (US & Canada)");
parameters.put("permissions", "read");
parameters.put("require_registration", false);
parameters.put("clickwrap_id", 1L);
parameters.put("inbox_id", 1L);
parameters.put("require_share_recipient", false);
parameters.put("send_one_time_password_to_recipient_at_registration", true);
parameters.put("send_email_receipt_to_uploader", true);
parameters.put("skip_email", true);
parameters.put("skip_name", true);
parameters.put("skip_company", true);
parameters.put("start_access_on_date", "2000-01-01T01:00:00Z");
parameters.put("snapshot_id", 1L);
parameters.put("workspace_id", 1L);
HashMap<String, Object> map1 = new HashMap<>();
map1.put("gravity", "SouthWest");
map1.put("max_height_or_width", 20);
map1.put("transparency", 25);
parameters.put("watermark_value", map1);
Bundle bundle = Bundle.create(parameters, null);
```

### Parameters

* `user_id` (Long): User ID.  Provide a value of `0` to operate the current session's user.
* `paths` (String[]): Required - A list of paths to include in this bundle.
* `password` (String): Password for this bundle.
* `bypasses_site_expiration_rules` (Boolean): If true, this Share Link bypasses site-wide expiration rules. Only site admins may set this.
* `form_field_set_id` (Long): Id of Form Field Set to use with this bundle
* `create_snapshot` (Boolean): If true, create a snapshot of this bundle's contents.
* `dont_separate_submissions_by_folder` (Boolean): Do not create subfolders for files uploaded to this share. Upload-only Share Links with non-recursive folder access require this to be true. If omitted on create, the API sets it to true for those links. Note: there are subtle security pitfalls with allowing anonymous uploads from multiple users to live in the same folder. We strongly discourage use of this option unless absolutely required.
* `expires_at` (String): Explicit Bundle expiration date/time. If not set, the site-wide expiration setting may apply.
* `finalize_snapshot` (Boolean): If true, finalize the snapshot of this bundle's contents. Note that `create_snapshot` must also be true.
* `max_uses` (Long): Visitor limit configured for this Share Link. Null uses the Site-wide cap, if set. The configured limit cannot exceed the Site-wide cap.
* `group_id` (Long): Owning group ID. If set, members of this group can view, edit, and share this Share Link.
* `internal_name` (String): Internal name for identifying this Share Link.
* `description` (String): Public description
* `note` (String): Bundle internal note
* `code` (String): Bundle code.  This code forms the end part of the Public URL.
* `path_template` (String): Template for creating submission subfolders. Can use the uploader's name, email address, ip, company, `strftime` directives, and any custom form data.
* `path_template_time_zone` (String): Timezone to use when rendering timestamps in path templates.
* `permissions` (String): Permissions that apply to Folders in this Share Link.
* `require_registration` (Boolean): Show a registration page that captures the downloader's name and email address?
* `clickwrap_id` (Long): ID of the clickwrap to use with this bundle.
* `inbox_id` (Long): ID of the associated inbox, if available.
* `require_share_recipient` (Boolean): Only allow access to recipients who have explicitly received the share via an email sent through the Files.com UI?
* `send_one_time_password_to_recipient_at_registration` (Boolean): If true, require_share_recipient bundles will send a one-time password to the recipient when they register. Cannot be enabled if the bundle has a password set.
* `send_email_receipt_to_uploader` (Boolean): Send delivery receipt to the uploader. Note: For writable share only
* `skip_email` (Boolean): BundleRegistrations can be saved without providing email?
* `skip_name` (Boolean): BundleRegistrations can be saved without providing name?
* `skip_company` (Boolean): BundleRegistrations can be saved without providing company?
* `start_access_on_date` (String): Date when share will start to be accessible. If `nil` access granted right after create.
* `snapshot_id` (Long): ID of the snapshot containing this bundle's contents.
* `workspace_id` (Long): Workspace ID. `0` means the default workspace.
* `watermark_attachment_file` (byte[] or Attachment): Preview watermark image applied to all bundle items.
* `watermark_value` (Object): Preview watermark settings applied to all bundle items. Uses the same keys as Behavior.value


---

## Send email(s) with a link to bundle

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("to", new String[] {"johndoe@gmail.com"});
parameters.put("note", "Just a note.");
HashMap<String, Object> map1 = new HashMap<>();
map1.put("name", "John Doe");
map1.put("company", "Acme Ltd");
map1.put("recipient", "johndoe@gmail.com");
parameters.put("recipients", new Object[] {map1});
Bundle.share(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Bundle ID.
* `to` (String[]): A list of email addresses to share this bundle with. Required unless `recipients` is used.
* `note` (String): Note to include in email.
* `recipients` (Object[]): A list of recipients to share this bundle with. Required unless `to` is used.


---

## Update Share Link

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("paths", new String[] {"file.txt"});
parameters.put("password", "Password");
parameters.put("bypasses_site_expiration_rules", true);
parameters.put("form_field_set_id", 1L);
parameters.put("clickwrap_id", 1L);
parameters.put("code", "abc123");
parameters.put("create_snapshot", false);
parameters.put("description", "The public description of the bundle.");
parameters.put("dont_separate_submissions_by_folder", true);
parameters.put("expires_at", "2000-01-01T01:00:00Z");
parameters.put("finalize_snapshot", false);
parameters.put("inbox_id", 1L);
parameters.put("max_uses", 1L);
parameters.put("group_id", 1L);
parameters.put("internal_name", "Quarterly reports");
parameters.put("note", "The internal note on the bundle.");
parameters.put("path_template", "{{name}}_{{ip}}");
parameters.put("path_template_time_zone", "Eastern Time (US & Canada)");
parameters.put("permissions", "read");
parameters.put("require_registration", false);
parameters.put("require_share_recipient", false);
parameters.put("send_one_time_password_to_recipient_at_registration", true);
parameters.put("send_email_receipt_to_uploader", true);
parameters.put("skip_company", true);
parameters.put("start_access_on_date", "2000-01-01T01:00:00Z");
parameters.put("skip_email", true);
parameters.put("skip_name", true);
parameters.put("user_id", 1L);
parameters.put("watermark_attachment_delete", false);
HashMap<String, Object> map1 = new HashMap<>();
map1.put("gravity", "SouthWest");
map1.put("max_height_or_width", 20);
map1.put("transparency", 25);
parameters.put("watermark_value", map1);
parameters.put("workspace_id", 1L);
Bundle bundle = Bundle.update(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Bundle ID.
* `paths` (String[]): A list of paths to include in this bundle.
* `password` (String): Password for this bundle.
* `bypasses_site_expiration_rules` (Boolean): If true, this Share Link bypasses site-wide expiration rules. Only site admins may set this.
* `form_field_set_id` (Long): Id of Form Field Set to use with this bundle
* `clickwrap_id` (Long): ID of the clickwrap to use with this bundle.
* `code` (String): Bundle code.  This code forms the end part of the Public URL.
* `create_snapshot` (Boolean): If true, create a snapshot of this bundle's contents.
* `description` (String): Public description
* `dont_separate_submissions_by_folder` (Boolean): Do not create subfolders for files uploaded to this share. Upload-only Share Links with non-recursive folder access require this to be true. If omitted on create, the API sets it to true for those links. Note: there are subtle security pitfalls with allowing anonymous uploads from multiple users to live in the same folder. We strongly discourage use of this option unless absolutely required.
* `expires_at` (String): Explicit Bundle expiration date/time. If not set, the site-wide expiration setting may apply.
* `finalize_snapshot` (Boolean): If true, finalize the snapshot of this bundle's contents. Note that `create_snapshot` must also be true.
* `inbox_id` (Long): ID of the associated inbox, if available.
* `max_uses` (Long): Visitor limit configured for this Share Link. Null uses the Site-wide cap, if set. The configured limit cannot exceed the Site-wide cap.
* `group_id` (Long): Owning group ID. If set, members of this group can view, edit, and share this Share Link.
* `internal_name` (String): Internal name for identifying this Share Link.
* `note` (String): Bundle internal note
* `path_template` (String): Template for creating submission subfolders. Can use the uploader's name, email address, ip, company, `strftime` directives, and any custom form data.
* `path_template_time_zone` (String): Timezone to use when rendering timestamps in path templates.
* `permissions` (String): Permissions that apply to Folders in this Share Link.
* `require_registration` (Boolean): Show a registration page that captures the downloader's name and email address?
* `require_share_recipient` (Boolean): Only allow access to recipients who have explicitly received the share via an email sent through the Files.com UI?
* `send_one_time_password_to_recipient_at_registration` (Boolean): If true, require_share_recipient bundles will send a one-time password to the recipient when they register. Cannot be enabled if the bundle has a password set.
* `send_email_receipt_to_uploader` (Boolean): Send delivery receipt to the uploader. Note: For writable share only
* `skip_company` (Boolean): BundleRegistrations can be saved without providing company?
* `start_access_on_date` (String): Date when share will start to be accessible. If `nil` access granted right after create.
* `skip_email` (Boolean): BundleRegistrations can be saved without providing email?
* `skip_name` (Boolean): BundleRegistrations can be saved without providing name?
* `user_id` (Long): The owning user id. Only site admins can set this.
* `watermark_attachment_delete` (Boolean): If true, will delete the file stored in watermark_attachment
* `watermark_attachment_file` (byte[] or Attachment): Preview watermark image applied to all bundle items.
* `watermark_value` (Object): Preview watermark settings applied to all bundle items. Uses the same keys as Behavior.value
* `workspace_id` (Long): Workspace ID. `0` means the default workspace.


---

## Update Bundle Path

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("recursive", true);
BundlePath bundlePath = Bundle.updateBundle(1L, "path", parameters, null);
```

### Parameters

* `id` (Long): Required - Bundle ID.
* `path` (String): Required - Path to operate on.
* `recursive` (Boolean): Required - Allow access to subfolders content?


---

## Delete Share Link

```java
HashMap<String, Object> parameters = new HashMap<>();
Bundle.delete(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Bundle ID.


---

## Send email(s) with a link to bundle

```java
Bundle bundle = Bundle.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("to", new String[] {"johndoe@gmail.com"});
parameters.put("note", "Just a note.");
HashMap<String, Object> map1 = new HashMap<>();
map1.put("name", "John Doe");
map1.put("company", "Acme Ltd");
map1.put("recipient", "johndoe@gmail.com");
parameters.put("recipients", new Object[] {map1});
bundle.share(parameters);
```

### Parameters

* `id` (Long): Required - Bundle ID.
* `to` (String[]): A list of email addresses to share this bundle with. Required unless `recipients` is used.
* `note` (String): Note to include in email.
* `recipients` (Object[]): A list of recipients to share this bundle with. Required unless `to` is used.


---

## Update Share Link

```java
Bundle bundle = Bundle.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("paths", new String[] {"file.txt"});
parameters.put("password", "Password");
parameters.put("bypasses_site_expiration_rules", true);
parameters.put("form_field_set_id", 1L);
parameters.put("clickwrap_id", 1L);
parameters.put("code", "abc123");
parameters.put("create_snapshot", false);
parameters.put("description", "The public description of the bundle.");
parameters.put("dont_separate_submissions_by_folder", true);
parameters.put("expires_at", "2000-01-01T01:00:00Z");
parameters.put("finalize_snapshot", false);
parameters.put("inbox_id", 1L);
parameters.put("max_uses", 1L);
parameters.put("group_id", 1L);
parameters.put("internal_name", "Quarterly reports");
parameters.put("note", "The internal note on the bundle.");
parameters.put("path_template", "{{name}}_{{ip}}");
parameters.put("path_template_time_zone", "Eastern Time (US & Canada)");
parameters.put("permissions", "read");
parameters.put("require_registration", false);
parameters.put("require_share_recipient", false);
parameters.put("send_one_time_password_to_recipient_at_registration", true);
parameters.put("send_email_receipt_to_uploader", true);
parameters.put("skip_company", true);
parameters.put("start_access_on_date", "2000-01-01T01:00:00Z");
parameters.put("skip_email", true);
parameters.put("skip_name", true);
parameters.put("user_id", 1L);
parameters.put("watermark_attachment_delete", false);
HashMap<String, Object> map1 = new HashMap<>();
map1.put("gravity", "SouthWest");
map1.put("max_height_or_width", 20);
map1.put("transparency", 25);
parameters.put("watermark_value", map1);
parameters.put("workspace_id", 1L);
Bundle result = bundle.update(parameters);
```

### Parameters

* `id` (Long): Required - Bundle ID.
* `paths` (String[]): A list of paths to include in this bundle.
* `password` (String): Password for this bundle.
* `bypasses_site_expiration_rules` (Boolean): If true, this Share Link bypasses site-wide expiration rules. Only site admins may set this.
* `form_field_set_id` (Long): Id of Form Field Set to use with this bundle
* `clickwrap_id` (Long): ID of the clickwrap to use with this bundle.
* `code` (String): Bundle code.  This code forms the end part of the Public URL.
* `create_snapshot` (Boolean): If true, create a snapshot of this bundle's contents.
* `description` (String): Public description
* `dont_separate_submissions_by_folder` (Boolean): Do not create subfolders for files uploaded to this share. Upload-only Share Links with non-recursive folder access require this to be true. If omitted on create, the API sets it to true for those links. Note: there are subtle security pitfalls with allowing anonymous uploads from multiple users to live in the same folder. We strongly discourage use of this option unless absolutely required.
* `expires_at` (String): Explicit Bundle expiration date/time. If not set, the site-wide expiration setting may apply.
* `finalize_snapshot` (Boolean): If true, finalize the snapshot of this bundle's contents. Note that `create_snapshot` must also be true.
* `inbox_id` (Long): ID of the associated inbox, if available.
* `max_uses` (Long): Visitor limit configured for this Share Link. Null uses the Site-wide cap, if set. The configured limit cannot exceed the Site-wide cap.
* `group_id` (Long): Owning group ID. If set, members of this group can view, edit, and share this Share Link.
* `internal_name` (String): Internal name for identifying this Share Link.
* `note` (String): Bundle internal note
* `path_template` (String): Template for creating submission subfolders. Can use the uploader's name, email address, ip, company, `strftime` directives, and any custom form data.
* `path_template_time_zone` (String): Timezone to use when rendering timestamps in path templates.
* `permissions` (String): Permissions that apply to Folders in this Share Link.
* `require_registration` (Boolean): Show a registration page that captures the downloader's name and email address?
* `require_share_recipient` (Boolean): Only allow access to recipients who have explicitly received the share via an email sent through the Files.com UI?
* `send_one_time_password_to_recipient_at_registration` (Boolean): If true, require_share_recipient bundles will send a one-time password to the recipient when they register. Cannot be enabled if the bundle has a password set.
* `send_email_receipt_to_uploader` (Boolean): Send delivery receipt to the uploader. Note: For writable share only
* `skip_company` (Boolean): BundleRegistrations can be saved without providing company?
* `start_access_on_date` (String): Date when share will start to be accessible. If `nil` access granted right after create.
* `skip_email` (Boolean): BundleRegistrations can be saved without providing email?
* `skip_name` (Boolean): BundleRegistrations can be saved without providing name?
* `user_id` (Long): The owning user id. Only site admins can set this.
* `watermark_attachment_delete` (Boolean): If true, will delete the file stored in watermark_attachment
* `watermark_attachment_file` (byte[] or Attachment): Preview watermark image applied to all bundle items.
* `watermark_value` (Object): Preview watermark settings applied to all bundle items. Uses the same keys as Behavior.value
* `workspace_id` (Long): Workspace ID. `0` means the default workspace.


---

## Update Bundle Path

```java
Bundle bundle = Bundle.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("path", "path");
parameters.put("recursive", true);
BundlePath result = bundle.updateBundle(parameters);
```

### Parameters

* `id` (Long): Required - Bundle ID.
* `path` (String): Required - Path to operate on.
* `recursive` (Boolean): Required - Allow access to subfolders content?


---

## Delete Share Link

```java
Bundle bundle = Bundle.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
bundle.delete(parameters);
```

### Parameters

* `id` (Long): Required - Bundle ID.
