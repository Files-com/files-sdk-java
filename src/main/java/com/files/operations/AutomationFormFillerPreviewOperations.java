package com.files.operations;

import com.fasterxml.jackson.core.type.TypeReference;
import com.files.FilesClient;
import com.files.ResourceOperations;
import com.files.models.AutomationFormFillerPreview;
import com.files.net.HttpMethods.RequestMethods;
import com.files.util.UrlUtils;
import java.util.HashMap;

/**
 * AutomationFormFillerPreview operations that run with one client: its API root, credentials, workspace
 * and connections. Get them with {@link FilesClient#automationFormFillerPreviews()}. The
 * objects and listings they return keep using that client and the request options they were
 * requested with.
 *
 * <p>Each method matches the static {@link com.files.models.AutomationFormFillerPreview} method of the same name, which
 * runs with {@link FilesClient#defaultClient()}. The maps you pass are copied, never changed.
 */
public final class AutomationFormFillerPreviewOperations extends ResourceOperations {
  public AutomationFormFillerPreviewOperations(FilesClient client) {
    super(client);
  }

  /**
   * Show Automation Form Filler Preview
   *
   * @see #find(Long, HashMap, HashMap)
   */
  public AutomationFormFillerPreview find() throws RuntimeException {
    return find(null, null, null);
  }

  /**
   * Show Automation Form Filler Preview
   *
   * @see #find(Long, HashMap, HashMap)
   */
  public AutomationFormFillerPreview find(Long id, HashMap<String, Object> parameters) throws RuntimeException {
    return find(id, parameters, null);
  }

  /**
   * Show Automation Form Filler Preview
   *
   * @see #find(Long, HashMap, HashMap)
   */
  public AutomationFormFillerPreview find(HashMap<String, Object> parameters, HashMap<String, Object> options) throws RuntimeException {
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
  public AutomationFormFillerPreview find(Long id, HashMap<String, Object> parameters, HashMap<String, Object> options) throws RuntimeException {
    parameters = copy(parameters);
    options = copy(options);

    if (id == null && parameters.containsKey("id") && parameters.get("id") != null) {
      id = (Long) parameters.get("id");
    }

    if (id == null) {
      throw new NullPointerException("Argument or Parameter missing: id parameters[\"id\"]");
    }

    if (!(id instanceof Long || parameters.get("id") instanceof Integer)) {
      throw new IllegalArgumentException("Bad parameter: id must be of type Long or Integer parameters[\"id\"]");
    }

    String apiPath = String.format("/automation_form_filler_previews/%s", UrlUtils.encodeUrlPath(String.valueOf(id)));
    TypeReference<AutomationFormFillerPreview> typeReference = new TypeReference<AutomationFormFillerPreview>() {};
    return requestItem(RequestMethods.GET, apiPath, typeReference, parameters, options);
  }

  /**
   * Show Automation Form Filler Preview
   *
   * @see #find(Long, HashMap, HashMap)
   */
  public AutomationFormFillerPreview get() throws RuntimeException {
    return get(null, null, null);
  }

  /**
   * Show Automation Form Filler Preview
   *
   * @see #find(Long, HashMap, HashMap)
   */
  public AutomationFormFillerPreview get(Long id, HashMap<String, Object> parameters, HashMap<String, Object> options) throws RuntimeException {
    return find(id, parameters, options);
  }

  /**
   * Create Automation Form Filler Preview
   *
   * @see #create(HashMap, HashMap)
   */
  public AutomationFormFillerPreview create() throws RuntimeException {
    return create(null, null);
  }

  /**
   * Create Automation Form Filler Preview
   *
   * @see #create(HashMap, HashMap)
   */
  public AutomationFormFillerPreview create(HashMap<String, Object> parameters) throws RuntimeException {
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
  public AutomationFormFillerPreview create(HashMap<String, Object> parameters, HashMap<String, Object> options) throws RuntimeException {
    parameters = copy(parameters);
    options = copy(options);

    if (!parameters.containsKey("mode") || parameters.get("mode") == null) {
      throw new NullPointerException("Parameter missing: mode parameters[\"mode\"]");
    }

    if (!parameters.containsKey("template_file") || parameters.get("template_file") == null) {
      throw new NullPointerException("Parameter missing: template_file parameters[\"template_file\"]");
    }

    if (parameters.containsKey("mode") && !(parameters.get("mode") instanceof String)) {
      throw new IllegalArgumentException("Bad parameter: mode must be of type String parameters[\"mode\"]");
    }

    if (parameters.containsKey("template_file") && !(parameters.get("template_file") instanceof String)) {
      throw new IllegalArgumentException("Bad parameter: template_file must be of type String parameters[\"template_file\"]");
    }

    if (parameters.containsKey("mapping_script") && !(parameters.get("mapping_script") instanceof String)) {
      throw new IllegalArgumentException("Bad parameter: mapping_script must be of type String parameters[\"mapping_script\"]");
    }

    if (parameters.containsKey("flatten_pdf") && !(parameters.get("flatten_pdf") instanceof Boolean)) {
      throw new IllegalArgumentException("Bad parameter: flatten_pdf must be of type Boolean parameters[\"flatten_pdf\"]");
    }

    if (parameters.containsKey("shrink_pdf_text") && !(parameters.get("shrink_pdf_text") instanceof Boolean)) {
      throw new IllegalArgumentException("Bad parameter: shrink_pdf_text must be of type Boolean parameters[\"shrink_pdf_text\"]");
    }

    String apiPath = "/automation_form_filler_previews";
    TypeReference<AutomationFormFillerPreview> typeReference = new TypeReference<AutomationFormFillerPreview>() {};
    return requestItem(RequestMethods.POST, apiPath, typeReference, parameters, options);
  }
}
