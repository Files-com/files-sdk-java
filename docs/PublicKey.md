# Files.Models.PublicKey

## Example PublicKey Object

```
{
  "id": 1,
  "workspace_id": 1,
  "title": "My public key",
  "created_at": "2000-01-01T01:00:00Z",
  "expires_at": "2000-01-01T01:00:00Z",
  "expired": true,
  "fingerprint": "43:51:43:a1:b5:fc:8b:b7:0a:3a:a9:b1:0f:66:73:a8",
  "fingerprint_sha256": "V5Q5t/ghT3R8Tol5GX9385bzmpygWVRnLuI9EXNrjCX",
  "key_type": "ssh-rsa",
  "key_size": 4096,
  "status": "complete",
  "last_login_at": "2000-01-01T01:00:00Z",
  "generated_private_key": "example",
  "generated_public_key": "example",
  "username": "User",
  "user_id": 1
}
```

* `id` / `id`  (int64): Public key ID
* `workspace_id` / `workspaceId`  (int64): Workspace ID (0 for default workspace).
* `title` / `title`  (string): Public key title
* `created_at` / `createdAt`  (date-time): Public key created at date/time
* `expires_at` / `expiresAt`  (date-time): Public key expiration date/time
* `expired` / `expired`  (boolean): Is this public key expired?
* `fingerprint` / `fingerprint`  (string): Public key fingerprint (MD5)
* `fingerprint_sha256` / `fingerprintSha256`  (string): Public key fingerprint (SHA256)
* `key_type` / `keyType`  (string): SSH public key type. Not available while a key is being generated or if the key cannot be parsed.
* `key_size` / `keySize`  (int64): SSH public key size in bits. Not available while a key is being generated or if the key cannot be parsed.
* `status` / `status`  (string): Only returned when generating keys. Can be invalid, not_generated, generating, complete
* `last_login_at` / `lastLoginAt`  (date-time): Key's most recent login time via SFTP
* `generated_private_key` / `generatedPrivateKey`  (string): Available for 60 minutes after key creation, only to the API key or login session that requested generation.
* `generated_public_key` / `generatedPublicKey`  (string): Only returned when generating keys. Public key generated for the user.
* `username` / `username`  (string): Username of the user this public key is associated with
* `user_id` / `userId`  (int64): User ID this public key is associated with
* `public_key` / `publicKey`  (string): Actual contents of SSH key.
* `generate_keypair` / `generateKeypair`  (boolean): If true, generate a new SSH key pair. Can not be used with `public_key`
* `generate_private_key_password` / `generatePrivateKeyPassword`  (string): Password for the private key. Used for the generation of the key. Will be ignored if `generate_keypair` is false.
* `generate_algorithm` / `generateAlgorithm`  (string): Type of key to generate.  One of rsa, dsa, ecdsa, ed25519. Used for the generation of the key. Will be ignored if `generate_keypair` is false.
* `generate_length` / `generateLength`  (int64): Length of key to generate. If algorithm is ecdsa, this is the signature size. Used for the generation of the key. Will be ignored if `generate_keypair` is false.


---

## List Public Keys

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("user_id", 1L);
ListIterator<PublicKey> publicKeys = PublicKey.list(parameters, null);
```

### Parameters

* `user_id` (Long): User ID.  Provide a value of `0` to operate the current session's user.
* `cursor` (String): Used for pagination.  When a list request has more records available, cursors are provided in the response headers `X-Files-Cursor-Next` and `X-Files-Cursor-Prev`.  Send one of those cursor value here to resume an existing list from the next available record.  Note: many of our SDKs have iterator methods that will automatically handle cursor-based pagination.
* `per_page` (Long): Number of records to show per page.  (Max: 10000, 1,000 or less is recommended).
* `sort_by` (Object): If set, sort records by the specified field in either `asc` or `desc` direction. Valid fields are `workspace_id`, `user_id`, `title` or `created_at`.
* `filter` (Object): If set, return records where the specified field is equal to the supplied value. Valid fields are `created_at` and `workspace_id`. Valid field combinations are `[ workspace_id, created_at ]`.
* `filter_gt` (Object): If set, return records where the specified field is greater than the supplied value. Valid fields are `created_at`.
* `filter_gteq` (Object): If set, return records where the specified field is greater than or equal the supplied value. Valid fields are `created_at`.
* `filter_lt` (Object): If set, return records where the specified field is less than the supplied value. Valid fields are `created_at`.
* `filter_lteq` (Object): If set, return records where the specified field is less than or equal the supplied value. Valid fields are `created_at`.


---

## Show Public Key

```java
HashMap<String, Object> parameters = new HashMap<>();
PublicKey publicKey = PublicKey.find(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Public Key ID.


---

## Create Public Key

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("user_id", 1L);
parameters.put("title", "My Main Key");
parameters.put("generate_keypair", false);
parameters.put("generate_private_key_password", "[your private key password]");
parameters.put("generate_algorithm", "rsa");
parameters.put("generate_length", 4096L);
PublicKey publicKey = PublicKey.create(parameters, null);
```

### Parameters

* `user_id` (Long): User ID.  Provide a value of `0` to operate the current session's user.
* `title` (String): Required - Internal reference for key.
* `public_key` (String): Actual contents of SSH key.
* `generate_keypair` (Boolean): If true, generate a new SSH key pair. Can not be used with `public_key`
* `generate_private_key_password` (String): Password for the private key. Used for the generation of the key. Will be ignored if `generate_keypair` is false.
* `generate_algorithm` (String): Type of key to generate.  One of rsa, dsa, ecdsa, ed25519. Used for the generation of the key. Will be ignored if `generate_keypair` is false.
* `generate_length` (Long): Length of key to generate. If algorithm is ecdsa, this is the signature size. Used for the generation of the key. Will be ignored if `generate_keypair` is false.


---

## Update Public Key

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("title", "My Main Key");
PublicKey publicKey = PublicKey.update(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Public Key ID.
* `title` (String): Required - Internal reference for key.


---

## Delete Public Key

```java
HashMap<String, Object> parameters = new HashMap<>();
PublicKey.delete(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Public Key ID.


---

## Update Public Key

```java
PublicKey publicKey = PublicKey.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("title", "My Main Key");
PublicKey result = publicKey.update(parameters);
```

### Parameters

* `id` (Long): Required - Public Key ID.
* `title` (String): Required - Internal reference for key.


---

## Delete Public Key

```java
PublicKey publicKey = PublicKey.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
publicKey.delete(parameters);
```

### Parameters

* `id` (Long): Required - Public Key ID.
