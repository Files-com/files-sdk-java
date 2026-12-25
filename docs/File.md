# Files.Models.File

## Upload, copy and move to Remote Servers, Snapshots and Child Sites

Remote Servers, Snapshots and Child Sites are reached through the underscore folders
`_/RemoteServers/<id>`, `_/Snapshots/<id>` and `_/Sites/<id>`. Each helper normalizes the destination
path (both slash kinds separate folders; empty, `.` and `..` components are dropped, so the path stays
inside the destination), then calls the ordinary upload, copy or move with the full path, so the
requests are the same.

* `client.transfers().uploadToRemoteServer(Path source, Long remoteServerId[, String destinationPath[, UploadOptions options]])`,
  `uploadToSnapshot(Path, Long snapshotId, ...)` and `uploadToChildSite(Path, Long siteId, ...)` upload a
  local file with that client, sending its bytes and completing the upload, and return its
  `UploadResult`. Without a destination path, the file keeps its own name.
* `File.copyToRemoteServer(String path, Long remoteServerId, String destinationPath[, HashMap parameters[, HashMap options]])`,
  `File.copyToSnapshot`, `File.copyToChildSite`, `File.moveToRemoteServer`, `File.moveToSnapshot` and
  `File.moveToChildSite` copy or move a remote file or folder with the global settings and the options
  given.
* On a `File`, `file.copyToRemoteServer(Long remoteServerId, String destinationPath[, HashMap parameters])`
  and the other five copy or move it with the client and request options it was returned with.
* `File.uploadToRemoteServer(Long remoteServerId, String destinationPath[, HashMap parameters[, HashMap options]])`,
  `File.uploadToSnapshot` and `File.uploadToChildSite` only start an upload: they return the
  `FileUploadPart` for its first part and send no file data.

## Example File Object

```
{
  "path": "path/file.txt",
  "created_by_id": 1,
  "created_by_api_key_id": 1,
  "created_by_as2_incoming_message_id": 1,
  "created_by_automation_id": 1,
  "created_by_bundle_registration_id": 1,
  "created_by_inbox_id": 1,
  "created_by_remote_server_id": 1,
  "created_by_sync_id": 1,
  "custom_metadata": {
    "department": "finance"
  },
  "display_name": "file.txt",
  "type": "file",
  "size": 1024,
  "created_at": "2000-01-01T01:00:00Z",
  "last_modified_by_id": 1,
  "last_modified_by_api_key_id": 1,
  "last_modified_by_automation_id": 1,
  "last_modified_by_bundle_registration_id": 1,
  "last_modified_by_remote_server_id": 1,
  "last_modified_by_sync_id": 1,
  "mtime": "2000-01-01T01:00:00Z",
  "provided_mtime": "2000-01-01T01:00:00Z",
  "crc32": "70976923",
  "md5": "17c54824e9931a4688ca032d03f6663c",
  "sha1": "a94a8fe5ccb19ba61c4c0873d391e987982fbbd3",
  "sha256": "9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08",
  "mime_type": "application/octet-stream",
  "region": "us-east-1",
  "permissions": "rwd",
  "subfolders_locked?": true,
  "is_locked": true,
  "download_uri": "https://mysite.files.com/...",
  "direct_connection_info": {
    "version": 1,
    "server_name": "example",
    "addresses": [
      "example"
    ],
    "direct_uri": "example",
    "ca_pem": "example"
  },
  "priority_color": "red",
  "preview_id": 1,
  "preview": {
    "id": 1,
    "status": "complete",
    "download_uri": "https://mysite.files.com/...",
    "type": "image",
    "size": "large"
  }
}
```

* `path` / `path`  (string): File/Folder path. This must be slash-delimited, but it must neither start nor end with a slash. Maximum of 5000 characters.
* `created_by_id` / `createdById`  (int64): User ID of the User who created the file/folder. Returned only to site-wide API keys, Site Admins, Read-Only Site Admins, Workspace Admins, Partner Admins, Group Admins, and Folder Admins outside Custom Workspaces. Not returned for files on another Site opened through Connected Sites or a Files.com Remote Server.
* `created_by_api_key_id` / `createdByApiKeyId`  (int64): ID of the API key that created the file/folder. Returned only to site-wide API keys, Site Admins, Read-Only Site Admins, Workspace Admins, Partner Admins, Group Admins, and Folder Admins outside Custom Workspaces. Not returned for files on another Site opened through Connected Sites or a Files.com Remote Server.
* `created_by_as2_incoming_message_id` / `createdByAs2IncomingMessageId`  (int64): ID of the AS2 Incoming Message that created the file/folder. Returned only to site-wide API keys, Site Admins, Read-Only Site Admins, Workspace Admins, Partner Admins, Group Admins, and Folder Admins outside Custom Workspaces. Not returned for files on another Site opened through Connected Sites or a Files.com Remote Server.
* `created_by_automation_id` / `createdByAutomationId`  (int64): ID of the Automation that created the file/folder. Returned only to site-wide API keys, Site Admins, Read-Only Site Admins, Workspace Admins, Partner Admins, Group Admins, and Folder Admins outside Custom Workspaces. Not returned for files on another Site opened through Connected Sites or a Files.com Remote Server.
* `created_by_bundle_registration_id` / `createdByBundleRegistrationId`  (int64): ID of the Bundle Registration that created the file/folder. Returned only to site-wide API keys, Site Admins, Read-Only Site Admins, Workspace Admins, Partner Admins, Group Admins, and Folder Admins outside Custom Workspaces. Not returned for files on another Site opened through Connected Sites or a Files.com Remote Server.
* `created_by_inbox_id` / `createdByInboxId`  (int64): ID of the Inbox that created the file/folder. Returned only to site-wide API keys, Site Admins, Read-Only Site Admins, Workspace Admins, Partner Admins, Group Admins, and Folder Admins outside Custom Workspaces. Not returned for files on another Site opened through Connected Sites or a Files.com Remote Server.
* `created_by_remote_server_id` / `createdByRemoteServerId`  (int64): ID of the Remote Server that created the file/folder. Returned only to site-wide API keys, Site Admins, Read-Only Site Admins, Workspace Admins, Partner Admins, Group Admins, and Folder Admins outside Custom Workspaces. Not returned for files on another Site opened through Connected Sites or a Files.com Remote Server.
* `created_by_sync_id` / `createdBySyncId`  (int64): ID of the Sync that created the file/folder. Returned only to site-wide API keys, Site Admins, Read-Only Site Admins, Workspace Admins, Partner Admins, Group Admins, and Folder Admins outside Custom Workspaces. Not returned for files on another Site opened through Connected Sites or a Files.com Remote Server.
* `custom_metadata` / `customMetadata`  (object): Custom metadata map of keys and values. Limited to 32 keys, 256 characters per key and 1024 characters per value.
* `display_name` / `displayName`  (string): File/Folder display name
* `type` / `type`  (string): Type: `directory` or `file`.
* `size` / `size`  (int64): File/Folder size
* `created_at` / `createdAt`  (date-time): File created date/time
* `last_modified_by_id` / `lastModifiedById`  (int64): User ID of the User who last modified the file/folder. Returned only to site-wide API keys, Site Admins, Read-Only Site Admins, Workspace Admins, Partner Admins, Group Admins, and Folder Admins outside Custom Workspaces. Not returned for files on another Site opened through Connected Sites or a Files.com Remote Server.
* `last_modified_by_api_key_id` / `lastModifiedByApiKeyId`  (int64): ID of the API key that last modified the file/folder. Returned only to site-wide API keys, Site Admins, Read-Only Site Admins, Workspace Admins, Partner Admins, Group Admins, and Folder Admins outside Custom Workspaces. Not returned for files on another Site opened through Connected Sites or a Files.com Remote Server.
* `last_modified_by_automation_id` / `lastModifiedByAutomationId`  (int64): ID of the Automation that last modified the file/folder. Returned only to site-wide API keys, Site Admins, Read-Only Site Admins, Workspace Admins, Partner Admins, Group Admins, and Folder Admins outside Custom Workspaces. Not returned for files on another Site opened through Connected Sites or a Files.com Remote Server.
* `last_modified_by_bundle_registration_id` / `lastModifiedByBundleRegistrationId`  (int64): ID of the Bundle Registration that last modified the file/folder. Returned only to site-wide API keys, Site Admins, Read-Only Site Admins, Workspace Admins, Partner Admins, Group Admins, and Folder Admins outside Custom Workspaces. Not returned for files on another Site opened through Connected Sites or a Files.com Remote Server.
* `last_modified_by_remote_server_id` / `lastModifiedByRemoteServerId`  (int64): ID of the Remote Server that last modified the file/folder. Returned only to site-wide API keys, Site Admins, Read-Only Site Admins, Workspace Admins, Partner Admins, Group Admins, and Folder Admins outside Custom Workspaces. Not returned for files on another Site opened through Connected Sites or a Files.com Remote Server.
* `last_modified_by_sync_id` / `lastModifiedBySyncId`  (int64): ID of the Sync that last modified the file/folder. Returned only to site-wide API keys, Site Admins, Read-Only Site Admins, Workspace Admins, Partner Admins, Group Admins, and Folder Admins outside Custom Workspaces. Not returned for files on another Site opened through Connected Sites or a Files.com Remote Server.
* `mtime` / `mtime`  (date-time): File last modified date/time, according to the server.  This is the timestamp of the last Files.com operation of the file, regardless of what modified timestamp was sent.
* `provided_mtime` / `providedMtime`  (date-time): File last modified date/time, according to the client who set it.  Files.com allows desktop, FTP, SFTP, and WebDAV clients to set modified at times.  This allows Desktop<->Cloud syncing to preserve modified at times.
* `crc32` / `crc32`  (string): File CRC32 checksum. This is sometimes delayed, so if you get a blank response, wait and try again.
* `md5` / `md5`  (string): File MD5 checksum. This is sometimes delayed, so if you get a blank response, wait and try again.
* `sha1` / `sha1`  (string): File SHA1 checksum. This is sometimes delayed, so if you get a blank response, wait and try again.
* `sha256` / `sha256`  (string): File SHA256 checksum. This is sometimes delayed, so if you get a blank response, wait and try again.
* `mime_type` / `mimeType`  (string): MIME Type.  This is determined by the filename extension and is not stored separately internally.
* `region` / `region`  (string): Region location
* `permissions` / `permissions`  (string): A short string representing the current user's permissions.  Can be `r` (Read),`w` (Write),`d` (Delete), `l` (List) or any combination
* `subfolders_locked?` / `subfoldersLocked`  (boolean): Are subfolders locked and unable to be modified?
* `is_locked` / `isLocked`  (boolean): Is this folder locked and unable to be modified?
* `download_uri` / `downloadUri`  (string): Link to download file. Provided only in response to a download request.
* `direct_connection_info` / `directConnectionInfo`  (directConnectionInfo): Optional direct connection information for direct Agent transfer attempts
* `priority_color` / `priorityColor`  (string): Bookmark/priority color of file/folder
* `preview_id` / `previewId`  (int64): File preview ID
* `preview` / `preview`  (preview): File preview
* `action` / `action`  (string): The action to perform.  Can be `append`, `attachment`, `end`, `upload`, `put`, or may not exist
* `length` / `length`  (int64): Length of file.
* `mkdir_parents` / `mkdirParents`  (boolean): Create parent directories if they do not exist?
* `part` / `part`  (int64): Part if uploading a part.
* `parts` / `parts`  (int64): How many parts to fetch?
* `ref` / `ref`  (string): Upload reference used to request further parts or finalize the existing upload.
* `restart` / `restart`  (int64): File byte offset to restart from.
* `copy_behaviors` / `copyBehaviors`  (boolean): If copying a folder, also copy supported behaviors, email notification subscriptions, and per-folder branding to the destination folder tree?
* `structure` / `structure`  (string): If copying folder, copy just the structure?
* `with_rename` / `withRename`  (boolean): Allow file rename instead of overwrite?
* `buffered_upload` / `bufferedUpload`  (boolean): If true, and the path refers to a destination not stored on Files.com (such as a remote server mount), the upload will be uploaded first to Files.com before being sent to the remote server mount. This can allow clients to upload using parallel parts to a remote server destination that does not offer parallel parts support natively.
* `with_direct_connection_info` / `withDirectConnectionInfo`  (boolean): Include optional direct connection information for a direct Agent transfer attempt?


---

## Download File

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("with_previews", false);
parameters.put("with_priority_color", false);
parameters.put("with_direct_connection_info", false);
File file = File.download("path", parameters, null);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `action` (String): Can be blank, `redirect` or `stat`.  If set to `stat`, we will return file information but without a download URL, and without logging a download.  If set to `redirect` we will serve a 302 redirect directly to the file.  This is used for integrations with Zapier, and is not recommended for most integrations.
* `preview_size` (String): Request a preview size.  Can be `small` (default), `large`, `xlarge`, or `pdf`.
* `with_previews` (Boolean): Include file preview information?
* `with_priority_color` (Boolean): Include file priority color information?
* `with_direct_connection_info` (Boolean): Include optional direct connection information for a direct Agent transfer attempt?


---

## Upload File

```java
HashMap<String, Object> parameters = new HashMap<>();
HashMap<String, Object> map1 = new HashMap<>();
map1.put("department", "finance");
parameters.put("custom_metadata", map1);
parameters.put("length", 1L);
parameters.put("mkdir_parents", false);
parameters.put("part", 1L);
parameters.put("parts", 1L);
parameters.put("provided_mtime", "2000-01-01T01:00:00Z");
parameters.put("restart", 1L);
parameters.put("size", 1L);
parameters.put("copy_behaviors", false);
parameters.put("with_rename", false);
parameters.put("buffered_upload", false);
parameters.put("with_direct_connection_info", false);
FileUploadPart fileUploadPart = File.create("path", parameters, null);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `action` (String): The action to perform.  Can be `append`, `attachment`, `end`, `upload`, `put`, or may not exist
* `custom_metadata` (Object): Custom metadata map to save when `action=end` completes the upload.  Replaces existing metadata; an empty map clears it.  No separate metadata-edit permission is required.  Supported on native files and configured remote mounts, excluding remote server automount paths.  Limited to 32 keys, 256 characters per key and 1024 characters per value.
* `etags[etag]` (String[]): etag identifier.
* `etags[part]` (Long[]): Part number.
* `length` (Long): Length of file.
* `mkdir_parents` (Boolean): Create parent directories if they do not exist?
* `part` (Long): Part if uploading a part.
* `parts` (Long): How many parts to fetch?
* `provided_mtime` (String): User provided modification time.
* `ref` (String): 
* `restart` (Long): File byte offset to restart from.
* `size` (Long): Size of file.
* `copy_behaviors` (Boolean): If copying a folder, also copy supported behaviors, email notification subscriptions, and per-folder branding to the destination folder tree?
* `structure` (String): If copying folder, copy just the structure?
* `with_rename` (Boolean): Allow file rename instead of overwrite?
* `buffered_upload` (Boolean): If true, and the path refers to a destination not stored on Files.com (such as a remote server mount), the upload will be uploaded first to Files.com before being sent to the remote server mount. This can allow clients to upload using parallel parts to a remote server destination that does not offer parallel parts support natively.
* `with_direct_connection_info` (Boolean): Include optional direct connection information for a direct Agent transfer attempt?


---

## Update File/Folder Metadata

```java
HashMap<String, Object> parameters = new HashMap<>();
HashMap<String, Object> map1 = new HashMap<>();
map1.put("department", "finance");
parameters.put("custom_metadata", map1);
parameters.put("provided_mtime", "2000-01-01T01:00:00Z");
parameters.put("priority_color", "red");
File file = File.update("path", parameters, null);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `custom_metadata` (Object): Custom metadata map. Replaces existing metadata; an empty map clears it. Requires Full or Admin permission. Uploaders with Write permission can supply custom metadata when completing an upload instead.
* `provided_mtime` (String): Modified time of file.
* `priority_color` (String): Priority/Bookmark color of file.


---

## Delete File/Folder

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("recursive", false);
File.delete("path", parameters, null);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `recursive` (Boolean): If true, will recursively delete folders.  Otherwise, will error on non-empty folders.


---

## List the contents of a ZIP file

```java
HashMap<String, Object> parameters = new HashMap<>();
ListIterator<ZipListEntry> zipListEntries = File.zipListContents("path", parameters, null);
```

### Parameters

* `path` (String): Required - Path to operate on.


---

## Find File/Folder by Path

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("with_previews", false);
parameters.put("with_priority_color", false);
File file = File.find("path", parameters, null);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `preview_size` (String): Request a preview size.  Can be `small` (default), `large`, `xlarge`, or `pdf`.
* `with_previews` (Boolean): Include file preview information?
* `with_priority_color` (Boolean): Include file priority color information?


---

## Create a ZIP from one or more paths and save it to a destination path

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("paths", "paths");
parameters.put("destination", "destination");
parameters.put("overwrite", false);
FileAction fileAction = File.zip(parameters, null);
```

### Parameters

* `paths` (String[]): Required - Paths to include in the ZIP.
* `destination` (String): Required - Destination file path for the ZIP.
* `archive_format` (String): Archive format to create.
* `overwrite` (Boolean): Overwrite existing file in the destination?


---

## Extract a ZIP file to a destination folder

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("destination", "destination");
parameters.put("overwrite", false);
FileAction fileAction = File.unzip("path", parameters, null);
```

### Parameters

* `path` (String): Required - ZIP file path to extract.
* `destination` (String): Required - Destination folder path for extracted files.
* `filename` (String): Optional single entry filename to extract.
* `overwrite` (Boolean): Overwrite existing files in the destination?


---

## Encrypt a file with GPG and save it to a destination path

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("destination", "destination");
parameters.put("gpg_key_partner_id", 1L);
parameters.put("signing_key_id", 1L);
parameters.put("armor", false);
parameters.put("overwrite", false);
FileAction fileAction = File.gpgEncrypt("path", parameters, null);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `destination` (String): Required - Destination file path for the encrypted file.
* `gpg_key_ids` (Long[]): GPG Key IDs to encrypt with.
* `gpg_key_partner_id` (Long): Partner ID whose GPG keys should be used for encryption.
* `signing_key_id` (Long): Optional GPG Key ID to sign with.
* `armor` (Boolean): Output ASCII-armored encrypted data.
* `overwrite` (Boolean): Overwrite existing file in the destination?


---

## Decrypt a GPG-encrypted file and save it to a destination path

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("destination", "destination");
parameters.put("gpg_key_partner_id", 1L);
parameters.put("use_all_private_keys", false);
parameters.put("ignore_mdc_error", false);
parameters.put("overwrite", false);
FileAction fileAction = File.gpgDecrypt("path", parameters, null);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `destination` (String): Required - Destination file path for the decrypted file.
* `gpg_key_ids` (Long[]): GPG Key IDs to decrypt with. If omitted, every accessible private GPG key in the source workspace is used.
* `gpg_key_partner_id` (Long): Partner ID whose GPG keys should be used for decryption.
* `use_all_private_keys` (Boolean): Use every accessible private GPG key in the source workspace for decryption.
* `ignore_mdc_error` (Boolean): Ignore errors from the MDC (modification detection code) check.
* `overwrite` (Boolean): Overwrite existing file in the destination?


---

## Transform a file and save the output to a destination path

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("destination", "destination");
parameters.put("transform_type", "transform_type");
parameters.put("target_format", "target_format");
parameters.put("width", 1L);
parameters.put("height", 1L);
parameters.put("overwrite", false);
FileAction fileAction = File.transform("path", parameters, null);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `destination` (String): Required - Destination file path for the transformed output.
* `transform_type` (String): Required - Transform type. Supported values are `image_convert`, `document_convert`, and `files_transform_script_execute`.
* `target_format` (String): Required - Destination format to create.
* `script` (String): Files TransformScript source. Required when transform_type is `files_transform_script_execute`.
* `width` (Long): Maximum output width for image_convert.
* `height` (Long): Maximum output height for image_convert.
* `overwrite` (Boolean): Overwrite existing file in the destination?


---

## Move File/Folder

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("destination", "destination");
parameters.put("overwrite", false);
FileAction fileAction = File.move("path", parameters, null);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `destination` (String): Required - Move destination path.
* `overwrite` (Boolean): Overwrite existing file(s) in the destination?


---

## Copy File/Folder

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("destination", "destination");
parameters.put("copy_behaviors", false);
parameters.put("structure", false);
parameters.put("overwrite", false);
FileAction fileAction = File.copy("path", parameters, null);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `destination` (String): Required - Copy destination path.
* `copy_behaviors` (Boolean): If copying a folder, also copy supported behaviors, email notification subscriptions, and per-folder branding to the destination folder tree?
* `structure` (Boolean): Copy structure only?
* `overwrite` (Boolean): Overwrite existing file(s) in the destination?


---

## Delete File/Folder and return its File Action.  A pending or processing deletion continues in the background after this returns; check its File Migration for completion.  Waiting for the File Migration does not cancel the deletion

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("recursive", false);
FileAction fileAction = File.beginDelete("path", parameters, null);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `recursive` (Boolean): If true, will recursively delete folders.  Otherwise, will error on non-empty folders.


---

## Begin File Upload

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("mkdir_parents", false);
parameters.put("part", 1L);
parameters.put("parts", 1L);
parameters.put("ref", "upload-1");
parameters.put("restart", 1L);
parameters.put("size", 1L);
parameters.put("with_rename", false);
parameters.put("buffered_upload", false);
parameters.put("with_direct_connection_info", false);
List<FileUploadPart> fileUploadParts = File.beginUpload("path", parameters, null);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `mkdir_parents` (Boolean): Create parent directories if they do not exist?
* `part` (Long): Part if uploading a part.
* `parts` (Long): How many parts to fetch?
* `ref` (String): 
* `restart` (Long): File byte offset to restart from.
* `size` (Long): Total bytes of file being uploaded (include bytes being retained if appending/restarting).
* `with_rename` (Boolean): Allow file rename instead of overwrite?
* `buffered_upload` (Boolean): If true, and the path refers to a destination not stored on Files.com (such as a remote server mount), the upload will be uploaded first to Files.com before being sent to the remote server mount. This can allow clients to upload using parallel parts to a remote server destination that does not offer parallel parts support natively.
* `with_direct_connection_info` (Boolean): Include optional direct connection information for a direct Agent transfer attempt?


---

## Download File

```java
File file = File.find("path", null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("with_previews", false);
parameters.put("with_priority_color", false);
parameters.put("with_direct_connection_info", false);
File result = file.download(parameters);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `action` (String): Can be blank, `redirect` or `stat`.  If set to `stat`, we will return file information but without a download URL, and without logging a download.  If set to `redirect` we will serve a 302 redirect directly to the file.  This is used for integrations with Zapier, and is not recommended for most integrations.
* `preview_size` (String): Request a preview size.  Can be `small` (default), `large`, `xlarge`, or `pdf`.
* `with_previews` (Boolean): Include file preview information?
* `with_priority_color` (Boolean): Include file priority color information?
* `with_direct_connection_info` (Boolean): Include optional direct connection information for a direct Agent transfer attempt?


---

## Update File/Folder Metadata

```java
File file = File.find("path", null, null);
HashMap<String, Object> parameters = new HashMap<>();
HashMap<String, Object> map1 = new HashMap<>();
map1.put("department", "finance");
parameters.put("custom_metadata", map1);
parameters.put("provided_mtime", "2000-01-01T01:00:00Z");
parameters.put("priority_color", "red");
File result = file.update(parameters);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `custom_metadata` (Object): Custom metadata map. Replaces existing metadata; an empty map clears it. Requires Full or Admin permission. Uploaders with Write permission can supply custom metadata when completing an upload instead.
* `provided_mtime` (String): Modified time of file.
* `priority_color` (String): Priority/Bookmark color of file.


---

## Delete File/Folder

```java
File file = File.find("path", null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("recursive", false);
file.delete(parameters);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `recursive` (Boolean): If true, will recursively delete folders.  Otherwise, will error on non-empty folders.


---

## List the contents of a ZIP file

```java
File file = File.find("path", null, null);
HashMap<String, Object> parameters = new HashMap<>();
ListIterator<ZipListEntry> result = file.zipListContents(parameters);
```

### Parameters

* `path` (String): Required - Path to operate on.


---

## Extract a ZIP file to a destination folder

```java
File file = File.find("path", null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("destination", "destination");
parameters.put("overwrite", false);
FileAction result = file.unzip(parameters);
```

### Parameters

* `path` (String): Required - ZIP file path to extract.
* `destination` (String): Required - Destination folder path for extracted files.
* `filename` (String): Optional single entry filename to extract.
* `overwrite` (Boolean): Overwrite existing files in the destination?


---

## Encrypt a file with GPG and save it to a destination path

```java
File file = File.find("path", null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("destination", "destination");
parameters.put("gpg_key_partner_id", 1L);
parameters.put("signing_key_id", 1L);
parameters.put("armor", false);
parameters.put("overwrite", false);
FileAction result = file.gpgEncrypt(parameters);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `destination` (String): Required - Destination file path for the encrypted file.
* `gpg_key_ids` (Long[]): GPG Key IDs to encrypt with.
* `gpg_key_partner_id` (Long): Partner ID whose GPG keys should be used for encryption.
* `signing_key_id` (Long): Optional GPG Key ID to sign with.
* `armor` (Boolean): Output ASCII-armored encrypted data.
* `overwrite` (Boolean): Overwrite existing file in the destination?


---

## Decrypt a GPG-encrypted file and save it to a destination path

```java
File file = File.find("path", null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("destination", "destination");
parameters.put("gpg_key_partner_id", 1L);
parameters.put("use_all_private_keys", false);
parameters.put("ignore_mdc_error", false);
parameters.put("overwrite", false);
FileAction result = file.gpgDecrypt(parameters);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `destination` (String): Required - Destination file path for the decrypted file.
* `gpg_key_ids` (Long[]): GPG Key IDs to decrypt with. If omitted, every accessible private GPG key in the source workspace is used.
* `gpg_key_partner_id` (Long): Partner ID whose GPG keys should be used for decryption.
* `use_all_private_keys` (Boolean): Use every accessible private GPG key in the source workspace for decryption.
* `ignore_mdc_error` (Boolean): Ignore errors from the MDC (modification detection code) check.
* `overwrite` (Boolean): Overwrite existing file in the destination?


---

## Transform a file and save the output to a destination path

```java
File file = File.find("path", null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("destination", "destination");
parameters.put("transform_type", "transform_type");
parameters.put("target_format", "target_format");
parameters.put("width", 1L);
parameters.put("height", 1L);
parameters.put("overwrite", false);
FileAction result = file.transform(parameters);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `destination` (String): Required - Destination file path for the transformed output.
* `transform_type` (String): Required - Transform type. Supported values are `image_convert`, `document_convert`, and `files_transform_script_execute`.
* `target_format` (String): Required - Destination format to create.
* `script` (String): Files TransformScript source. Required when transform_type is `files_transform_script_execute`.
* `width` (Long): Maximum output width for image_convert.
* `height` (Long): Maximum output height for image_convert.
* `overwrite` (Boolean): Overwrite existing file in the destination?


---

## Move File/Folder

```java
File file = File.find("path", null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("destination", "destination");
parameters.put("overwrite", false);
FileAction result = file.move(parameters);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `destination` (String): Required - Move destination path.
* `overwrite` (Boolean): Overwrite existing file(s) in the destination?


---

## Copy File/Folder

```java
File file = File.find("path", null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("destination", "destination");
parameters.put("copy_behaviors", false);
parameters.put("structure", false);
parameters.put("overwrite", false);
FileAction result = file.copy(parameters);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `destination` (String): Required - Copy destination path.
* `copy_behaviors` (Boolean): If copying a folder, also copy supported behaviors, email notification subscriptions, and per-folder branding to the destination folder tree?
* `structure` (Boolean): Copy structure only?
* `overwrite` (Boolean): Overwrite existing file(s) in the destination?


---

## Delete File/Folder and return its File Action.  A pending or processing deletion continues in the background after this returns; check its File Migration for completion.  Waiting for the File Migration does not cancel the deletion

```java
File file = File.find("path", null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("recursive", false);
FileAction result = file.beginDelete(parameters);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `recursive` (Boolean): If true, will recursively delete folders.  Otherwise, will error on non-empty folders.


---

## Begin File Upload

```java
File file = File.find("path", null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("mkdir_parents", false);
parameters.put("part", 1L);
parameters.put("parts", 1L);
parameters.put("ref", "upload-1");
parameters.put("restart", 1L);
parameters.put("size", 1L);
parameters.put("with_rename", false);
parameters.put("buffered_upload", false);
parameters.put("with_direct_connection_info", false);
List<FileUploadPart> result = file.beginUpload(parameters);
```

### Parameters

* `path` (String): Required - Path to operate on.
* `mkdir_parents` (Boolean): Create parent directories if they do not exist?
* `part` (Long): Part if uploading a part.
* `parts` (Long): How many parts to fetch?
* `ref` (String): 
* `restart` (Long): File byte offset to restart from.
* `size` (Long): Total bytes of file being uploaded (include bytes being retained if appending/restarting).
* `with_rename` (Boolean): Allow file rename instead of overwrite?
* `buffered_upload` (Boolean): If true, and the path refers to a destination not stored on Files.com (such as a remote server mount), the upload will be uploaded first to Files.com before being sent to the remote server mount. This can allow clients to upload using parallel parts to a remote server destination that does not offer parallel parts support natively.
* `with_direct_connection_info` (Boolean): Include optional direct connection information for a direct Agent transfer attempt?
