# Files.Models.Partner

## Example Partner Object

```
{
  "allow_bypassing_2fa_policies": false,
  "allowed_ips": "10.0.0.0/8\n127.0.0.1",
  "allow_credential_changes": false,
  "allow_providing_gpg_keys": false,
  "allow_user_creation": false,
  "cc_emails_to_responsible_party": false,
  "connections": [
    {
      "id": 1,
      "role": "guest",
      "site_id": 2,
      "site_name": "Acme Site",
      "mount_path": "_/Sites/2"
    }
  ],
  "id": 1,
  "ai_assistant_personality_id": 1,
  "workspace_id": 1,
  "name": "Acme Corp",
  "notes": "This is a note about the partner.",
  "partner_admin_ids": [
    1,
    2,
    3
  ],
  "partner_channel_template_id": 1,
  "partner_channel_template_ids": [
    1,
    2
  ],
  "partnership_role": "host",
  "responsible_group_id": 1,
  "responsible_user_id": 1,
  "root_folder": "/AcmeCorp",
  "show_partner_channel_home_page": false,
  "tags": "example",
  "user_ids": [
    1,
    2,
    3
  ]
}
```

* `allow_bypassing_2fa_policies` / `allowBypassing2faPolicies`  (boolean): Allow Partner Admins to change Two-Factor Authentication requirements for Partner Users.
* `allowed_ips` / `allowedIps`  (string): A list of allowed IPs for this Partner. Newline delimited. Partner User IP access is allowed when the IP matches the Partner, User, or Site allowed IP lists.
* `allow_credential_changes` / `allowCredentialChanges`  (boolean): Allow Partner Admins to change usernames and email addresses, and change or reset credentials, for users belonging to this Partner.
* `allow_providing_gpg_keys` / `allowProvidingGpgKeys`  (boolean): Allow Partner Admins to provide GPG keys.
* `allow_user_creation` / `allowUserCreation`  (boolean): Allow Partner Admins to create users.
* `cc_emails_to_responsible_party` / `ccEmailsToResponsibleParty`  (boolean): When `true`, the responsible User or Group receives eligible email copies for Partner Users without their own Responsible Party. Welcome emails trigger a separate onboarding notice. Password recovery links, email verification codes, and signed export links go only to the primary email address.
* `connections` / `connections`  (PartnerConnection[]): Approved Connected Sites relationships for this Partner, in both directions. Empty when this Partner has no connections. Read-only.
* `id` / `id`  (int64): The unique ID of the Partner.
* `ai_assistant_personality_id` / `aiAssistantPersonalityId`  (int64): AI Assistant Personality ID assigned to this Partner, if any. Users in the Partner inherit it unless a direct per-user assignment overrides it.
* `workspace_id` / `workspaceId`  (int64): ID of the Workspace associated with this Partner.
* `name` / `name`  (string): The name of the Partner.
* `notes` / `notes`  (string): Notes about this Partner.
* `partner_admin_ids` / `partnerAdminIds`  (array(int64)): Array of User IDs that are Partner Admins for this Partner.
* `partner_channel_template_id` / `partnerChannelTemplateId`  (int64): First assigned Partner Channel Template ID, for compatibility. Use partner_channel_template_ids for all assignments. Writing this field replaces all assignments with this one Template; null removes all assignments. The list takes precedence when both fields are provided.
* `partner_channel_template_ids` / `partnerChannelTemplateIds`  (array(int64)): IDs of Partner Channel Templates assigned to this Partner, in the same Site and Workspace. Providing this replaces all assignments; an empty array removes all assignments. Each Template maintains its own Channel. Unassigned Channels remain in place as manually managed Channels.
* `partnership_role` / `partnershipRole`  (string): This site's role for this Partner in Connected Sites relationships. `host` is a Partner this site configured. `guest` is a Partner created by approving another site's connection request; it has no root folder and cannot hold users, permissions, or Partner Channels, or host a connection. `host_and_guest` is a configured Partner that is also the guest side of a connection. Promote a `guest` Partner by setting this to `host_and_guest` together with a `root_folder`.
* `responsible_group_id` / `responsibleGroupId`  (int64): ID of the Group responsible for this Partner.
* `responsible_user_id` / `responsibleUserId`  (int64): ID of the User responsible for this Partner.
* `root_folder` / `rootFolder`  (string): The root folder path for this Partner.
* `show_partner_channel_home_page` / `showPartnerChannelHomePage`  (boolean): Show Partner users a simplified home page built from this Partner's Channels.
* `tags` / `tags`  (string): Comma-separated list of Tags for this Partner. Tags are used for other features, such as UserLifecycleRules, which can target specific tags.  Tags must only contain lowercase letters, numbers, and hyphens.
* `user_ids` / `userIds`  (array(int64)): Array of User IDs that belong to this Partner.


---

## List Partners

```java
HashMap<String, Object> parameters = new HashMap<>();
ListIterator<Partner> partners = Partner.list(parameters, null);
```

### Parameters

* `cursor` (String): Used for pagination.  When a list request has more records available, cursors are provided in the response headers `X-Files-Cursor-Next` and `X-Files-Cursor-Prev`.  Send one of those cursor value here to resume an existing list from the next available record.  Note: many of our SDKs have iterator methods that will automatically handle cursor-based pagination.
* `per_page` (Long): Number of records to show per page.  (Max: 10000, 1,000 or less is recommended).
* `sort_by` (Object): If set, sort records by the specified field in either `asc` or `desc` direction. Valid fields are `workspace_id` and `name`.
* `filter` (Object): If set, return records where the specified field is equal to the supplied value. Valid fields are `workspace_id`.


---

## Show Partner

```java
HashMap<String, Object> parameters = new HashMap<>();
Partner partner = Partner.find(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Partner ID.


---

## Create Partner

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("ai_assistant_personality_id", 1L);
parameters.put("allowed_ips", "10.0.0.0/8\n127.0.0.1");
parameters.put("allow_bypassing_2fa_policies", false);
parameters.put("allow_credential_changes", false);
parameters.put("allow_providing_gpg_keys", false);
parameters.put("allow_user_creation", false);
parameters.put("cc_emails_to_responsible_party", false);
parameters.put("notes", "This is a note about the partner.");
parameters.put("partner_channel_template_id", 1L);
parameters.put("partner_channel_template_ids", new Long[] {1L, 2L});
parameters.put("responsible_group_id", 1L);
parameters.put("responsible_user_id", 1L);
parameters.put("show_partner_channel_home_page", false);
parameters.put("tags", "example");
parameters.put("name", "Acme Corp");
parameters.put("root_folder", "/AcmeCorp");
parameters.put("workspace_id", 1L);
Partner partner = Partner.create(parameters, null);
```

### Parameters

* `ai_assistant_personality_id` (Long): AI Assistant Personality ID assigned to this Partner, if any. Users in the Partner inherit it unless a direct per-user assignment overrides it.
* `allowed_ips` (String): A list of allowed IPs for this Partner. Newline delimited. Partner User IP access is allowed when the IP matches the Partner, User, or Site allowed IP lists.
* `allow_bypassing_2fa_policies` (Boolean): Allow Partner Admins to change Two-Factor Authentication requirements for Partner Users.
* `allow_credential_changes` (Boolean): Allow Partner Admins to change usernames and email addresses, and change or reset credentials, for users belonging to this Partner.
* `allow_providing_gpg_keys` (Boolean): Allow Partner Admins to provide GPG keys.
* `allow_user_creation` (Boolean): Allow Partner Admins to create users.
* `cc_emails_to_responsible_party` (Boolean): When `true`, the responsible User or Group receives eligible email copies for Partner Users without their own Responsible Party. Welcome emails trigger a separate onboarding notice. Password recovery links, email verification codes, and signed export links go only to the primary email address.
* `notes` (String): Notes about this Partner.
* `partner_channel_template_id` (Long): First assigned Partner Channel Template ID, for compatibility. Use partner_channel_template_ids for all assignments. Writing this field replaces all assignments with this one Template; null removes all assignments. The list takes precedence when both fields are provided.
* `partner_channel_template_ids` (Long[]): IDs of Partner Channel Templates assigned to this Partner, in the same Site and Workspace. Providing this replaces all assignments; an empty array removes all assignments. Each Template maintains its own Channel. Unassigned Channels remain in place as manually managed Channels.
* `responsible_group_id` (Long): ID of the Group responsible for this Partner.
* `responsible_user_id` (Long): ID of the User responsible for this Partner.
* `show_partner_channel_home_page` (Boolean): Show Partner users a simplified home page built from this Partner's Channels.
* `tags` (String): Comma-separated list of Tags for this Partner. Tags are used for other features, such as UserLifecycleRules, which can target specific tags.  Tags must only contain lowercase letters, numbers, and hyphens.
* `name` (String): Required - The name of the Partner.
* `root_folder` (String): Required - The root folder path for this Partner.
* `workspace_id` (Long): ID of the Workspace associated with this Partner.


---

## Update Partner

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("ai_assistant_personality_id", 1L);
parameters.put("allowed_ips", "10.0.0.0/8\n127.0.0.1");
parameters.put("allow_bypassing_2fa_policies", false);
parameters.put("allow_credential_changes", false);
parameters.put("allow_providing_gpg_keys", false);
parameters.put("allow_user_creation", false);
parameters.put("cc_emails_to_responsible_party", false);
parameters.put("notes", "This is a note about the partner.");
parameters.put("partner_channel_template_id", 1L);
parameters.put("partner_channel_template_ids", new Long[] {1L, 2L});
parameters.put("responsible_group_id", 1L);
parameters.put("responsible_user_id", 1L);
parameters.put("show_partner_channel_home_page", false);
parameters.put("tags", "example");
parameters.put("name", "Acme Corp");
parameters.put("partnership_role", "host");
parameters.put("root_folder", "/AcmeCorp");
Partner partner = Partner.update(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Partner ID.
* `ai_assistant_personality_id` (Long): AI Assistant Personality ID assigned to this Partner, if any. Users in the Partner inherit it unless a direct per-user assignment overrides it.
* `allowed_ips` (String): A list of allowed IPs for this Partner. Newline delimited. Partner User IP access is allowed when the IP matches the Partner, User, or Site allowed IP lists.
* `allow_bypassing_2fa_policies` (Boolean): Allow Partner Admins to change Two-Factor Authentication requirements for Partner Users.
* `allow_credential_changes` (Boolean): Allow Partner Admins to change usernames and email addresses, and change or reset credentials, for users belonging to this Partner.
* `allow_providing_gpg_keys` (Boolean): Allow Partner Admins to provide GPG keys.
* `allow_user_creation` (Boolean): Allow Partner Admins to create users.
* `cc_emails_to_responsible_party` (Boolean): When `true`, the responsible User or Group receives eligible email copies for Partner Users without their own Responsible Party. Welcome emails trigger a separate onboarding notice. Password recovery links, email verification codes, and signed export links go only to the primary email address.
* `notes` (String): Notes about this Partner.
* `partner_channel_template_id` (Long): First assigned Partner Channel Template ID, for compatibility. Use partner_channel_template_ids for all assignments. Writing this field replaces all assignments with this one Template; null removes all assignments. The list takes precedence when both fields are provided.
* `partner_channel_template_ids` (Long[]): IDs of Partner Channel Templates assigned to this Partner, in the same Site and Workspace. Providing this replaces all assignments; an empty array removes all assignments. Each Template maintains its own Channel. Unassigned Channels remain in place as manually managed Channels.
* `responsible_group_id` (Long): ID of the Group responsible for this Partner.
* `responsible_user_id` (Long): ID of the User responsible for this Partner.
* `show_partner_channel_home_page` (Boolean): Show Partner users a simplified home page built from this Partner's Channels.
* `tags` (String): Comma-separated list of Tags for this Partner. Tags are used for other features, such as UserLifecycleRules, which can target specific tags.  Tags must only contain lowercase letters, numbers, and hyphens.
* `name` (String): The name of the Partner.
* `partnership_role` (String): This site's role for this Partner in Connected Sites relationships. `host` is a Partner this site configured. `guest` is a Partner created by approving another site's connection request; it has no root folder and cannot hold users, permissions, or Partner Channels, or host a connection. `host_and_guest` is a configured Partner that is also the guest side of a connection. Promote a `guest` Partner by setting this to `host_and_guest` together with a `root_folder`.
* `root_folder` (String): The root folder path for this Partner.


---

## Delete Partner

```java
HashMap<String, Object> parameters = new HashMap<>();
Partner.delete(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Partner ID.


---

## Update Partner

```java
Partner partner = Partner.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("ai_assistant_personality_id", 1L);
parameters.put("allowed_ips", "10.0.0.0/8\n127.0.0.1");
parameters.put("allow_bypassing_2fa_policies", false);
parameters.put("allow_credential_changes", false);
parameters.put("allow_providing_gpg_keys", false);
parameters.put("allow_user_creation", false);
parameters.put("cc_emails_to_responsible_party", false);
parameters.put("notes", "This is a note about the partner.");
parameters.put("partner_channel_template_id", 1L);
parameters.put("partner_channel_template_ids", new Long[] {1L, 2L});
parameters.put("responsible_group_id", 1L);
parameters.put("responsible_user_id", 1L);
parameters.put("show_partner_channel_home_page", false);
parameters.put("tags", "example");
parameters.put("name", "Acme Corp");
parameters.put("partnership_role", "host");
parameters.put("root_folder", "/AcmeCorp");
Partner result = partner.update(parameters);
```

### Parameters

* `id` (Long): Required - Partner ID.
* `ai_assistant_personality_id` (Long): AI Assistant Personality ID assigned to this Partner, if any. Users in the Partner inherit it unless a direct per-user assignment overrides it.
* `allowed_ips` (String): A list of allowed IPs for this Partner. Newline delimited. Partner User IP access is allowed when the IP matches the Partner, User, or Site allowed IP lists.
* `allow_bypassing_2fa_policies` (Boolean): Allow Partner Admins to change Two-Factor Authentication requirements for Partner Users.
* `allow_credential_changes` (Boolean): Allow Partner Admins to change usernames and email addresses, and change or reset credentials, for users belonging to this Partner.
* `allow_providing_gpg_keys` (Boolean): Allow Partner Admins to provide GPG keys.
* `allow_user_creation` (Boolean): Allow Partner Admins to create users.
* `cc_emails_to_responsible_party` (Boolean): When `true`, the responsible User or Group receives eligible email copies for Partner Users without their own Responsible Party. Welcome emails trigger a separate onboarding notice. Password recovery links, email verification codes, and signed export links go only to the primary email address.
* `notes` (String): Notes about this Partner.
* `partner_channel_template_id` (Long): First assigned Partner Channel Template ID, for compatibility. Use partner_channel_template_ids for all assignments. Writing this field replaces all assignments with this one Template; null removes all assignments. The list takes precedence when both fields are provided.
* `partner_channel_template_ids` (Long[]): IDs of Partner Channel Templates assigned to this Partner, in the same Site and Workspace. Providing this replaces all assignments; an empty array removes all assignments. Each Template maintains its own Channel. Unassigned Channels remain in place as manually managed Channels.
* `responsible_group_id` (Long): ID of the Group responsible for this Partner.
* `responsible_user_id` (Long): ID of the User responsible for this Partner.
* `show_partner_channel_home_page` (Boolean): Show Partner users a simplified home page built from this Partner's Channels.
* `tags` (String): Comma-separated list of Tags for this Partner. Tags are used for other features, such as UserLifecycleRules, which can target specific tags.  Tags must only contain lowercase letters, numbers, and hyphens.
* `name` (String): The name of the Partner.
* `partnership_role` (String): This site's role for this Partner in Connected Sites relationships. `host` is a Partner this site configured. `guest` is a Partner created by approving another site's connection request; it has no root folder and cannot hold users, permissions, or Partner Channels, or host a connection. `host_and_guest` is a configured Partner that is also the guest side of a connection. Promote a `guest` Partner by setting this to `host_and_guest` together with a `root_folder`.
* `root_folder` (String): The root folder path for this Partner.


---

## Delete Partner

```java
Partner partner = Partner.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
partner.delete(parameters);
```

### Parameters

* `id` (Long): Required - Partner ID.
