# Files.Models.AutomationFormFillerPreview

## Example AutomationFormFillerPreview Object

```
{
  "id": 1,
  "workspace_id": 1,
  "mode": "example",
  "status": "example",
  "format": "example",
  "fields": [
    "example"
  ],
  "error": {
    "key": "example value"
  },
  "preview_url": "example",
  "created_at": "2000-01-01T01:00:00Z"
}
```

* `id` / `id`  (int64): Form Filler inspection or preview ID.
* `workspace_id` / `workspaceId`  (int64): Workspace ID. `0` means the default workspace.
* `mode` / `mode`  (string): Operation: inspect or preview.
* `status` / `status`  (string): Status: pending, processing, completed, or failed.
* `format` / `format`  (string): Template format: docx, xlsx, or pdf.
* `fields` / `fields`  (array(object)): Placeholders and block tags with their document locations, or named PDF fields with their types, options, and maximum text lengths.
* `error` / `error`  (object): Failure type and message.
* `preview_url` / `previewUrl`  (string): Signed PDF preview URL valid for ten minutes.
* `created_at` / `createdAt`  (date-time): Creation time. Records and generated files expire after 24 hours.
* `template_file` / `templateFile`  (string): DOCX, XLSX, or PDF template file path.
* `mapping_script` / `mappingScript`  (string): TransformScript mapping script. Required for PDF templates.
* `flatten_pdf` / `flattenPdf`  (boolean): Flatten filled PDF fields.
* `shrink_pdf_text` / `shrinkPdfText`  (boolean): Automatically size PDF text fields to fit their values.


---

## Show Automation Form Filler Preview

```java
HashMap<String, Object> parameters = new HashMap<>();
AutomationFormFillerPreview automationFormFillerPreview = AutomationFormFillerPreview.find(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Automation Form Filler Preview ID.


---

## Create Automation Form Filler Preview

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("mode", "example");
parameters.put("template_file", "template_file");
parameters.put("flatten_pdf", false);
parameters.put("shrink_pdf_text", false);
AutomationFormFillerPreview automationFormFillerPreview = AutomationFormFillerPreview.create(parameters, null);
```

### Parameters

* `mode` (String): Required - Operation: inspect or preview.
* `template_file` (String): Required - DOCX, XLSX, or PDF template file path.
* `mapping_script` (String): TransformScript mapping script. Required for PDF templates.
* `flatten_pdf` (Boolean): Flatten filled PDF fields.
* `shrink_pdf_text` (Boolean): Automatically size PDF text fields to fit their values.
