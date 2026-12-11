package com.files.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.files.FilesClient;
import com.files.net.ClientRuntime;
import com.files.util.ModelUtils;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AutomationFormFillerPreview implements ModelInterface {
  private HashMap<String, Object> options;
  private FilesClient filesClient;

  /**
   * Sets the request options, such as {@code api_key} or {@code workspace_id}, that this object's
   * own operations send. The map is copied; options that control a single call, such as a
   * {@code cancellation} token or a {@code timeout}, are not kept.
   */
  public void setOptions(HashMap<String, Object> options) {
    this.options = ClientRuntime.retainedOptions(options);
  }

  /**
   * Sets the client this object's own operations run with.
   *
   * @param client the client
   */
  @JsonIgnore
  @Override
  public void setClient(FilesClient client) {
    this.filesClient = client;
  }

  // The client this object's own operations run with: the one that returned it, or one set with
  // setClient, and otherwise the default client as it is when the operation runs.
  private FilesClient filesClient() {
    return filesClient != null ? filesClient : FilesClient.defaultClient();
  }

  // One mapper for every AutomationFormFillerPreview, built once: a configured Jackson mapper is safe to share
  // between threads, and it uses a copy of its date format each time it reads or writes a date.
  private static final ObjectMapper MAPPER = JsonMapper
      .builder()
      .disable(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS)
      .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
      .defaultDateFormat(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssX"))
      .addModule(new SimpleModule().addSerializer(BigDecimal.class, ToStringSerializer.instance))
      .build();


  /**
   * Creates a {@code AutomationFormFillerPreview} with no attributes set.
   */
  public AutomationFormFillerPreview() {
    this(null, null);
  }

  /**
   * Creates a {@code AutomationFormFillerPreview} with the given attributes.
   *
   * @param parameters the attributes, by their API names
   */
  public AutomationFormFillerPreview(HashMap<String, Object> parameters) {
    this(parameters, null);
  }

  /**
   * Creates a {@code AutomationFormFillerPreview} with the given attributes and the request options its own
   * operations send.
   *
   * @param parameters the attributes, by their API names
   * @param options the request options, such as {@code api_key} or {@code workspace_id}
   */
  public AutomationFormFillerPreview(HashMap<String, Object> parameters, HashMap<String, Object> options) {
    this.options = ClientRuntime.retainedOptions(options);
    try {
      ObjectReader objectReader = MAPPER.readerForUpdating(this);
      objectReader.readValue(MAPPER.writeValueAsString(parameters));
    } catch (JsonProcessingException e) {
      // TODO: error generation on constructor
    }
  }


  /**
   * Form Filler inspection or preview ID.
   */
  @JsonProperty("id")
  public Long id;

  /**
   * Gets {@link #id}.
   *
   * @return the value of {@link #id}
   */
  public Long getId() {
    return id;
  }

  /**
   * Sets {@link #id}.
   *
   * @param id the new value
   */
  public void setId(Long id) {
    this.id = id;
  }

  /**
   * Workspace ID. `0` means the default workspace.
   */
  @JsonProperty("workspace_id")
  public Long workspaceId;

  /**
   * Gets {@link #workspaceId}.
   *
   * @return the value of {@link #workspaceId}
   */
  public Long getWorkspaceId() {
    return workspaceId;
  }

  /**
   * Sets {@link #workspaceId}.
   *
   * @param workspaceId the new value
   */
  public void setWorkspaceId(Long workspaceId) {
    this.workspaceId = workspaceId;
  }

  /**
   * Operation: inspect or preview.
   */
  @JsonProperty("mode")
  public String mode;

  /**
   * Gets {@link #mode}.
   *
   * @return the value of {@link #mode}
   */
  public String getMode() {
    return mode;
  }

  /**
   * Sets {@link #mode}.
   *
   * @param mode the new value
   */
  public void setMode(String mode) {
    this.mode = mode;
  }

  /**
   * Status: pending, processing, completed, or failed.
   */
  @JsonProperty("status")
  public String status;

  /**
   * Gets {@link #status}.
   *
   * @return the value of {@link #status}
   */
  public String getStatus() {
    return status;
  }

  /**
   * Sets {@link #status}.
   *
   * @param status the new value
   */
  public void setStatus(String status) {
    this.status = status;
  }

  /**
   * Template format: docx, xlsx, or pdf.
   */
  @JsonProperty("format")
  public String format;

  /**
   * Gets {@link #format}.
   *
   * @return the value of {@link #format}
   */
  public String getFormat() {
    return format;
  }

  /**
   * Sets {@link #format}.
   *
   * @param format the new value
   */
  public void setFormat(String format) {
    this.format = format;
  }

  /**
   * Placeholders and block tags with their document locations, or named PDF fields with their types, options, and maximum text lengths.
   */
  @JsonProperty("fields")
  public Object[] fields;

  /**
   * Gets {@link #fields}.
   *
   * @return the value of {@link #fields}
   */
  public Object[] getFields() {
    return fields;
  }

  /**
   * Sets {@link #fields}.
   *
   * @param fields the new value
   */
  public void setFields(Object[] fields) {
    this.fields = fields;
  }

  /**
   * Failure type and message.
   */
  @JsonProperty("error")
  public Object error;

  /**
   * Gets {@link #error}.
   *
   * @return the value of {@link #error}
   */
  public Object getError() {
    return error;
  }

  /**
   * Sets {@link #error}.
   *
   * @param error the new value
   */
  public void setError(Object error) {
    this.error = error;
  }

  /**
   * Signed PDF preview URL valid for ten minutes.
   */
  @JsonProperty("preview_url")
  public String previewUrl;

  /**
   * Gets {@link #previewUrl}.
   *
   * @return the value of {@link #previewUrl}
   */
  public String getPreviewUrl() {
    return previewUrl;
  }

  /**
   * Sets {@link #previewUrl}.
   *
   * @param previewUrl the new value
   */
  public void setPreviewUrl(String previewUrl) {
    this.previewUrl = previewUrl;
  }

  /**
   * Creation time. Records and generated files expire after 24 hours.
   */
  @JsonProperty("created_at")
  public Date createdAt;

  /**
   * Gets {@link #createdAt}.
   *
   * @return the value of {@link #createdAt}
   */
  public Date getCreatedAt() {
    return createdAt;
  }

  /**
   * DOCX, XLSX, or PDF template file path.
   */
  @JsonProperty("template_file")
  public String templateFile;

  /**
   * Gets {@link #templateFile}.
   *
   * @return the value of {@link #templateFile}
   */
  public String getTemplateFile() {
    return templateFile;
  }

  /**
   * Sets {@link #templateFile}.
   *
   * @param templateFile the new value
   */
  public void setTemplateFile(String templateFile) {
    this.templateFile = templateFile;
  }

  /**
   * TransformScript mapping script. Required for PDF templates.
   */
  @JsonProperty("mapping_script")
  public String mappingScript;

  /**
   * Gets {@link #mappingScript}.
   *
   * @return the value of {@link #mappingScript}
   */
  public String getMappingScript() {
    return mappingScript;
  }

  /**
   * Sets {@link #mappingScript}.
   *
   * @param mappingScript the new value
   */
  public void setMappingScript(String mappingScript) {
    this.mappingScript = mappingScript;
  }

  /**
   * Flatten filled PDF fields.
   */
  @JsonProperty("flatten_pdf")
  public Boolean flattenPdf;

  /**
   * Gets {@link #flattenPdf}.
   *
   * @return the value of {@link #flattenPdf}
   */
  public Boolean getFlattenPdf() {
    return flattenPdf;
  }

  /**
   * Sets {@link #flattenPdf}.
   *
   * @param flattenPdf the new value
   */
  public void setFlattenPdf(Boolean flattenPdf) {
    this.flattenPdf = flattenPdf;
  }

  /**
   * Automatically size PDF text fields to fit their values.
   */
  @JsonProperty("shrink_pdf_text")
  public Boolean shrinkPdfText;

  /**
   * Gets {@link #shrinkPdfText}.
   *
   * @return the value of {@link #shrinkPdfText}
   */
  public Boolean getShrinkPdfText() {
    return shrinkPdfText;
  }

  /**
   * Sets {@link #shrinkPdfText}.
   *
   * @param shrinkPdfText the new value
   */
  public void setShrinkPdfText(Boolean shrinkPdfText) {
    this.shrinkPdfText = shrinkPdfText;
  }


  /**
   * Creates this AutomationFormFillerPreview.
   * On success, this object's attributes are replaced by the server's response.
   * AutomationFormFillerPreviews cannot be updated, so saving one that already has an id throws
   * {@link UnsupportedOperationException}.
   */
  public void save() throws IOException {
    HashMap<String, Object> parameters = saveParameters();
    if (parameters.get("id") != null) {
      throw new UnsupportedOperationException("The AutomationFormFillerPreview Object doesn't support updates.");
    }
    refreshFrom(filesClient().automationFormFillerPreviews().create(parameters, this.options));
  }

  // Save sends the attributes in their JSON form, so dates, for example, become the API's date
  // text. Where an operation validates a parameter as a Java array, file, or exact decimal instead,
  // the attribute's own value is sent, and an array for a string parameter is comma-delimited.
  private HashMap<String, Object> saveParameters() throws JsonProcessingException {
    return ModelUtils.toParameterMap(MAPPER.writeValueAsString(this));
  }

  // Replaces every attribute with the server's representation of this record after a successful
  // save or update. Request options are not attributes, so they stay as they are.
  private void refreshFrom(AutomationFormFillerPreview canonical) {
    this.id = canonical.id;
    this.workspaceId = canonical.workspaceId;
    this.mode = canonical.mode;
    this.status = canonical.status;
    this.format = canonical.format;
    this.fields = canonical.fields;
    this.error = canonical.error;
    this.previewUrl = canonical.previewUrl;
    this.createdAt = canonical.createdAt;
    this.templateFile = canonical.templateFile;
    this.mappingScript = canonical.mappingScript;
    this.flattenPdf = canonical.flattenPdf;
    this.shrinkPdfText = canonical.shrinkPdfText;
  }

  /**
   * Show Automation Form Filler Preview
   *
   * @see #find(Long, HashMap, HashMap)
   */
  public static AutomationFormFillerPreview find() throws RuntimeException {
    return find(null, null, null);
  }

  /**
   * Show Automation Form Filler Preview
   *
   * @see #find(Long, HashMap, HashMap)
   */
  public static AutomationFormFillerPreview find(Long id, HashMap<String, Object> parameters) throws RuntimeException {
    return find(id, parameters, null);
  }

  /**
   * Show Automation Form Filler Preview
   *
   * @see #find(Long, HashMap, HashMap)
   */
  public static AutomationFormFillerPreview find(HashMap<String, Object> parameters, HashMap<String, Object> options) throws RuntimeException {
    return find(null, parameters, options);
  }

  /**
   * Show Automation Form Filler Preview
   *
   * @param id Automation Form Filler Preview ID.
   * @param parameters the request's parameters, by their API names
   * @param options the request options for this call, such as {@code api_key} or {@code workspace_id}
   * @return the {@code AutomationFormFillerPreview}
   */
  public static AutomationFormFillerPreview find(Long id, HashMap<String, Object> parameters, HashMap<String, Object> options) throws RuntimeException {
    return FilesClient.defaultClient().automationFormFillerPreviews().find(id, parameters, options);
  }

  /**
   * Show Automation Form Filler Preview
   *
   * @see #find(Long, HashMap, HashMap)
   */
  public static AutomationFormFillerPreview get() throws RuntimeException {
    return get(null, null, null);
  }

  /**
   * Show Automation Form Filler Preview
   *
   * @see #find(Long, HashMap, HashMap)
   */
  public static AutomationFormFillerPreview get(Long id, HashMap<String, Object> parameters, HashMap<String, Object> options) throws RuntimeException {
    return find(id, parameters, options);
  }

  /**
   * Create Automation Form Filler Preview
   *
   * @see #create(HashMap, HashMap)
   */
  public static AutomationFormFillerPreview create() throws RuntimeException {
    return create(null, null);
  }

  /**
   * Create Automation Form Filler Preview
   *
   * @see #create(HashMap, HashMap)
   */
  public static AutomationFormFillerPreview create(HashMap<String, Object> parameters) throws RuntimeException {
    return create(parameters, null);
  }


  /**
   * Create Automation Form Filler Preview
   * <p>The parameters map may hold:</p>
   * <ul>
   * <li>{@code mode} (String): Required. Operation: inspect or preview.</li>
   * <li>{@code template_file} (String): Required. DOCX, XLSX, or PDF template file path.</li>
   * <li>{@code mapping_script} (String): TransformScript mapping script. Required for PDF templates.</li>
   * <li>{@code flatten_pdf} (Boolean): Flatten filled PDF fields.</li>
   * <li>{@code shrink_pdf_text} (Boolean): Automatically size PDF text fields to fit their values.</li>
   * </ul>
   *
   * @param parameters the request's parameters, by their API names
   * @param options the request options for this call, such as {@code api_key} or {@code workspace_id}
   * @return the {@code AutomationFormFillerPreview}
   */
  public static AutomationFormFillerPreview create(HashMap<String, Object> parameters, HashMap<String, Object> options) throws RuntimeException {
    return FilesClient.defaultClient().automationFormFillerPreviews().create(parameters, options);
  }


}
