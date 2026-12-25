package com.files.operations;

import com.fasterxml.jackson.core.type.TypeReference;
import com.files.FilesClient;
import com.files.ListIterator;
import com.files.ResourceOperations;
import com.files.models.File;
import com.files.models.Folder;
import com.files.net.HttpMethods.RequestMethods;
import com.files.util.UrlUtils;
import java.util.HashMap;
import java.util.List;

/**
 * Folder operations that run with one client: its API root, credentials, workspace
 * and connections. Get them with {@link FilesClient#folders()}. The
 * objects and listings they return keep using that client and the request options they were
 * requested with.
 *
 * <p>Each method matches the static {@link com.files.models.Folder} method of the same name, which
 * runs with {@link FilesClient#defaultClient()}. The maps you pass are copied, never changed.
 */
public final class FolderOperations extends ResourceOperations {
  public FolderOperations(FilesClient client) {
    super(client);
  }

  /**
   * List Folders by Path
   *
   * @see #listFor(String, HashMap, HashMap)
   */
  public ListIterator<File> listFor() throws RuntimeException {
    return listFor(null, null, null);
  }

  /**
   * List Folders by Path
   *
   * @see #listFor(String, HashMap, HashMap)
   */
  public ListIterator<File> listFor(String path, HashMap<String, Object> parameters) throws RuntimeException {
    return listFor(path, parameters, null);
  }

  /**
   * List Folders by Path
   *
   * @see #listFor(String, HashMap, HashMap)
   */
  public ListIterator<File> listFor(HashMap<String, Object> parameters, HashMap<String, Object> options) throws RuntimeException {
    return listFor(null, parameters, options);
  }

  /**
   * List Folders by Path
   * <p>The parameters map may hold:</p>
   * <ul>
   * <li>{@code cursor} (String): Send cursor to resume an existing list from the point at which you left off.  Get a cursor from an existing list via the X-Files-Cursor-Next header or the X-Files-Cursor-Prev header.</li>
   * <li>{@code per_page} (Long): Number of records to show per page.  (Max: 10000, 1,000 or less is recommended).</li>
   * <li>{@code preview_size} (String): Request a preview size.  Can be `small` (default), `large`, `xlarge`, or `pdf`.</li>
   * <li>{@code sort_by} (Object): Search by field and direction. Valid fields are `path`, `size`, `modified_at_datetime`, `provided_modified_at`.  Valid directions are `asc` and `desc`.  Defaults to `{"path":"asc"}`.</li>
   * <li>{@code search} (String): If specified, will search the folders/files list by name. Ignores text before last `/`. This is the same API used by the search bar in the web UI when running 'Search This Folder'.  Search results are a best effort, not real time, and not guaranteed to perfectly match the latest folder listing.  Results may be truncated if 10,000 or more possible matches exist, in which case the response includes the header `X-Files-Search-Truncated: true`.  This field should only be used for ad-hoc (human) searching, and not as part of an automated process.</li>
   * <li>{@code search_custom_metadata_key} (String): If provided, the search string in `search` will search for files where this custom metadata key matches the value sent in `search`.  Set this to `*` to allow any metadata key to match the value sent in `search`.</li>
   * <li>{@code search_all} (Boolean): Search entire site?  If true, we will search the entire site.  Do not provide a path when using this parameter.  The search term must contain at least 3 characters after replacing `*` with spaces and trimming leading and trailing whitespace.  This is the same API used by the search bar in the web UI when running 'Search All Files'.  Search results are a best effort, not real time, and not guaranteed to match every file.  Results may be truncated if 10,000 or more possible matches exist, in which case the response includes the header `X-Files-Search-Truncated: true`.  This field should only be used for ad-hoc (human) searching, and not as part of an automated process.</li>
   * <li>{@code with_previews} (Boolean): Include file previews?</li>
   * <li>{@code with_priority_color} (Boolean): Include file priority color information?</li>
   * <li>{@code type} (String): Type of objects to return.  Can be `folder` or `file`.</li>
   * <li>{@code modified_at_datetime} (String): If provided, will only return files/folders modified after this time. Can be used only in combination with `type` filter.</li>
   * </ul>
   *
   * @param path Path to operate on.
   * @param parameters the request's parameters, by their API names
   * @param options the request options for this call, such as {@code api_key} or {@code workspace_id}
   * @return the {@code File} records, in a {@code ListIterator}
   */
  public ListIterator<File> listFor(String path, HashMap<String, Object> parameters, HashMap<String, Object> options) throws RuntimeException {
    parameters = copy(parameters);
    options = copy(options);

    if (path == null && parameters.containsKey("path") && parameters.get("path") != null) {
      path = (String) parameters.get("path");
    }

    if (path == null) {
      throw new NullPointerException("Argument or Parameter missing: path parameters[\"path\"]");
    }

    if (!(path instanceof String)) {
      throw new IllegalArgumentException("Bad parameter: path must be of type String parameters[\"path\"]");
    }

    if (parameters.containsKey("cursor") && !(parameters.get("cursor") instanceof String)) {
      throw new IllegalArgumentException("Bad parameter: cursor must be of type String parameters[\"cursor\"]");
    }

    if (parameters.containsKey("per_page") && !(parameters.get("per_page") instanceof Long || parameters.get("per_page") instanceof Integer)) {
      throw new IllegalArgumentException("Bad parameter: per_page must be of type Long or Integer parameters[\"per_page\"]");
    }

    if (parameters.containsKey("preview_size") && !(parameters.get("preview_size") instanceof String)) {
      throw new IllegalArgumentException("Bad parameter: preview_size must be of type String parameters[\"preview_size\"]");
    }

    if (parameters.containsKey("sort_by") && !(parameters.get("sort_by") instanceof Object)) {
      throw new IllegalArgumentException("Bad parameter: sort_by must be of type Object parameters[\"sort_by\"]");
    }

    if (parameters.containsKey("search") && !(parameters.get("search") instanceof String)) {
      throw new IllegalArgumentException("Bad parameter: search must be of type String parameters[\"search\"]");
    }

    if (parameters.containsKey("search_custom_metadata_key") && !(parameters.get("search_custom_metadata_key") instanceof String)) {
      throw new IllegalArgumentException("Bad parameter: search_custom_metadata_key must be of type String parameters[\"search_custom_metadata_key\"]");
    }

    if (parameters.containsKey("search_all") && !(parameters.get("search_all") instanceof Boolean)) {
      throw new IllegalArgumentException("Bad parameter: search_all must be of type Boolean parameters[\"search_all\"]");
    }

    if (parameters.containsKey("with_previews") && !(parameters.get("with_previews") instanceof Boolean)) {
      throw new IllegalArgumentException("Bad parameter: with_previews must be of type Boolean parameters[\"with_previews\"]");
    }

    if (parameters.containsKey("with_priority_color") && !(parameters.get("with_priority_color") instanceof Boolean)) {
      throw new IllegalArgumentException("Bad parameter: with_priority_color must be of type Boolean parameters[\"with_priority_color\"]");
    }

    if (parameters.containsKey("type") && !(parameters.get("type") instanceof String)) {
      throw new IllegalArgumentException("Bad parameter: type must be of type String parameters[\"type\"]");
    }

    if (parameters.containsKey("modified_at_datetime") && !(parameters.get("modified_at_datetime") instanceof String)) {
      throw new IllegalArgumentException("Bad parameter: modified_at_datetime must be of type String parameters[\"modified_at_datetime\"]");
    }

    String apiPath = String.format("/folders/%s", UrlUtils.encodeUrlPath(path));
    TypeReference<List<File>> typeReference = new TypeReference<List<File>>() {};
    return requestList(RequestMethods.GET, apiPath, typeReference, parameters, options);
  }

  /**
   * Create Folder
   *
   * @see #create(String, HashMap, HashMap)
   */
  public Folder create() throws RuntimeException {
    return create(null, null, null);
  }

  /**
   * Create Folder
   *
   * @see #create(String, HashMap, HashMap)
   */
  public Folder create(String path, HashMap<String, Object> parameters) throws RuntimeException {
    return create(path, parameters, null);
  }

  /**
   * Create Folder
   *
   * @see #create(String, HashMap, HashMap)
   */
  public Folder create(HashMap<String, Object> parameters, HashMap<String, Object> options) throws RuntimeException {
    return create(null, parameters, options);
  }

  /**
   * Create Folder
   * <p>The parameters map may hold:</p>
   * <ul>
   * <li>{@code mkdir_parents} (Boolean): Create parent directories if they do not exist?</li>
   * <li>{@code provided_mtime} (String): User provided modification time.</li>
   * </ul>
   *
   * @param path Path to operate on.
   * @param parameters the request's parameters, by their API names
   * @param options the request options for this call, such as {@code api_key} or {@code workspace_id}
   * @return the {@code Folder}
   */
  public Folder create(String path, HashMap<String, Object> parameters, HashMap<String, Object> options) throws RuntimeException {
    parameters = copy(parameters);
    options = copy(options);

    if (path == null && parameters.containsKey("path") && parameters.get("path") != null) {
      path = (String) parameters.get("path");
    }

    if (path == null) {
      throw new NullPointerException("Argument or Parameter missing: path parameters[\"path\"]");
    }

    if (!(path instanceof String)) {
      throw new IllegalArgumentException("Bad parameter: path must be of type String parameters[\"path\"]");
    }

    if (parameters.containsKey("mkdir_parents") && !(parameters.get("mkdir_parents") instanceof Boolean)) {
      throw new IllegalArgumentException("Bad parameter: mkdir_parents must be of type Boolean parameters[\"mkdir_parents\"]");
    }

    if (parameters.containsKey("provided_mtime") && !(parameters.get("provided_mtime") instanceof String)) {
      throw new IllegalArgumentException("Bad parameter: provided_mtime must be of type String parameters[\"provided_mtime\"]");
    }

    String apiPath = String.format("/folders/%s", UrlUtils.encodeUrlPath(path));
    TypeReference<Folder> typeReference = new TypeReference<Folder>() {};
    return requestItem(RequestMethods.POST, apiPath, typeReference, parameters, options);
  }
}
