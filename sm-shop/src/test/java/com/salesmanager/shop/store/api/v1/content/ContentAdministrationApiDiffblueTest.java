package com.salesmanager.shop.store.api.v1.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.content.FileContentType;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.content.Content;
import com.salesmanager.shop.model.content.ContentFile;
import com.salesmanager.shop.model.content.ContentFolder;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestApiException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import com.salesmanager.shop.store.api.v1.content.ContentAdministrationApi.FileStatus;
import com.salesmanager.shop.store.api.v1.content.ContentAdministrationApi.ImageFile;
import com.salesmanager.shop.store.controller.content.facade.ContentFacade;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.utils.FileNameUtils;
import com.salesmanager.shop.utils.ImageFilePath;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      ContentAdministrationApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ContentAdministrationApiDiffblueTest {
  @Autowired private ContentAdministrationApi contentAdministrationApi;

  @MockBean private ContentFacade contentFacade;

  @MockBean private FileNameUtils fileNameUtils;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean(name = "img")
  private ImageFilePath imageFilePath;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test FileStatus getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link FileStatus#FileStatus(ContentAdministrationApi)}
   *   <li>{@link FileStatus#setError(String)}
   *   <li>{@link FileStatus#setPreventRetry(boolean)}
   *   <li>{@link FileStatus#setSuccess(boolean)}
   *   <li>{@link FileStatus#getError()}
   *   <li>{@link FileStatus#isPreventRetry()}
   *   <li>{@link FileStatus#isSuccess()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void FileStatus.<init>(ContentAdministrationApi)",
    "String FileStatus.getError()",
    "boolean FileStatus.isPreventRetry()",
    "boolean FileStatus.isSuccess()",
    "void FileStatus.setError(String)",
    "void FileStatus.setPreventRetry(boolean)",
    "void FileStatus.setSuccess(boolean)"
  })
  public void testFileStatusGettersAndSetters() {
    // Arrange and Act
    FileStatus actualFileStatus = new ContentAdministrationApi().new FileStatus();
    actualFileStatus.setError("An error occurred");
    actualFileStatus.setPreventRetry(true);
    actualFileStatus.setSuccess(true);
    String actualError = actualFileStatus.getError();
    boolean actualIsPreventRetryResult = actualFileStatus.isPreventRetry();

    // Assert
    assertEquals("An error occurred", actualError);
    assertTrue(actualIsPreventRetryResult);
    assertTrue(actualFileStatus.isSuccess());
  }

  /**
   * Test ImageFile getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ImageFile#ImageFile(ContentAdministrationApi)}
   *   <li>{@link ImageFile#setDir(boolean)}
   *   <li>{@link ImageFile#setId(String)}
   *   <li>{@link ImageFile#setName(String)}
   *   <li>{@link ImageFile#setPath(String)}
   *   <li>{@link ImageFile#setSize(String)}
   *   <li>{@link ImageFile#setUrl(String)}
   *   <li>{@link ImageFile#getId()}
   *   <li>{@link ImageFile#getName()}
   *   <li>{@link ImageFile#getPath()}
   *   <li>{@link ImageFile#getSize()}
   *   <li>{@link ImageFile#getUrl()}
   *   <li>{@link ImageFile#isDir()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ImageFile.<init>(ContentAdministrationApi)",
    "String ImageFile.getId()",
    "String ImageFile.getName()",
    "String ImageFile.getPath()",
    "String ImageFile.getSize()",
    "String ImageFile.getUrl()",
    "boolean ImageFile.isDir()",
    "void ImageFile.setDir(boolean)",
    "void ImageFile.setId(String)",
    "void ImageFile.setName(String)",
    "void ImageFile.setPath(String)",
    "void ImageFile.setSize(String)",
    "void ImageFile.setUrl(String)"
  })
  public void testImageFileGettersAndSetters() {
    // Arrange and Act
    ImageFile actualImageFile = new ContentAdministrationApi().new ImageFile();
    actualImageFile.setDir(true);
    actualImageFile.setId("42");
    actualImageFile.setName("Name");
    actualImageFile.setPath("Path");
    actualImageFile.setSize("Size");
    actualImageFile.setUrl("https://example.org/example");
    String actualId = actualImageFile.getId();
    String actualName = actualImageFile.getName();
    String actualPath = actualImageFile.getPath();
    String actualSize = actualImageFile.getSize();
    String actualUrl = actualImageFile.getUrl();

    // Assert
    assertEquals("42", actualId);
    assertEquals("Name", actualName);
    assertEquals("Path", actualPath);
    assertEquals("Size", actualSize);
    assertEquals("https://example.org/example", actualUrl);
    assertTrue(actualImageFile.isDir());
  }

  /**
   * Test {@link ContentAdministrationApi#list(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentAdministrationApi#list(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ContentAdministrationApi.list(String, MerchantStore, Language)"
  })
  public void testList() throws Exception {
    // Arrange
    when(contentFacade.getContentFolder(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new RestApiException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/content/list");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentAdministrationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ContentAdministrationApi#list(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentAdministrationApi#list(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ContentAdministrationApi.list(String, MerchantStore, Language)"
  })
  public void testList2() throws Exception {
    // Arrange
    ArrayList<Content> content = new ArrayList<>();
    content.add(new ContentFile());

    ContentFolder contentFolder = new ContentFolder();
    contentFolder.setContent(content);
    contentFolder.setPath("Path");
    when(contentFacade.getContentFolder(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(contentFolder);
    when(imageFilePath.buildStaticImageUtils(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenThrow(new RestApiException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/content/list");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentAdministrationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ContentAdministrationApi#list(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given Bean Name{img}.
   *   <li>Then content string {@code []}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAdministrationApi#list(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ContentAdministrationApi.list(String, MerchantStore, Language)"
  })
  public void testList_givenBeanNameImg_thenContentStringLeftSquareBracketRightSquareBracket()
      throws Exception {
    // Arrange
    ContentFolder contentFolder = new ContentFolder();
    contentFolder.setContent(new ArrayList<>());
    contentFolder.setPath("Path");
    when(contentFacade.getContentFolder(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(contentFolder);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/content/list");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentAdministrationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link ContentAdministrationApi#list(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string a string.
   * </ul>
   *
   * <p>Method under test: {@link ContentAdministrationApi#list(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ContentAdministrationApi.list(String, MerchantStore, Language)"
  })
  public void testList_thenContentStringAString() throws Exception {
    // Arrange
    ArrayList<Content> content = new ArrayList<>();
    content.add(new ContentFile());

    ContentFolder contentFolder = new ContentFolder();
    contentFolder.setContent(content);
    contentFolder.setPath("Path");
    when(contentFacade.getContentFolder(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(contentFolder);
    when(imageFilePath.buildStaticImageUtils(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenReturn("Build Static Image Utils");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/content/list");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentAdministrationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "[{\"url\":\"Build Static Image Utils\",\"name\":null,\"size\":null,\"dir\":false,\"path\":\"image.png\",\"id\":\"Build"
                        + " Static Image Utils\"}]"));
  }

  /**
   * Test {@link ContentAdministrationApi#list(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string a string.
   * </ul>
   *
   * <p>Method under test: {@link ContentAdministrationApi#list(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ContentAdministrationApi.list(String, MerchantStore, Language)"
  })
  public void testList_thenContentStringAString2() throws Exception {
    // Arrange
    ArrayList<Content> content = new ArrayList<>();
    content.add(new ContentFile());
    content.add(new ContentFile());

    ContentFolder contentFolder = new ContentFolder();
    contentFolder.setContent(content);
    contentFolder.setPath("Path");
    when(contentFacade.getContentFolder(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(contentFolder);
    when(imageFilePath.buildStaticImageUtils(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenReturn("Build Static Image Utils");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/content/list");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentAdministrationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "[{\"url\":\"Build Static Image Utils\",\"name\":null,\"size\":null,\"dir\":false,\"path\":\"image.png\",\"id\":\"Build"
                        + " Static Image Utils\"},{\"url\":\"Build Static Image Utils\",\"name\":null,\"size\":null,\"dir\":false,\"path\":"
                        + "\"image.png\",\"id\":\"Build Static Image Utils\"}]"));
  }

  /**
   * Test {@link ContentAdministrationApi#list(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When {@code foo}.
   *   <li>Then content string a string.
   * </ul>
   *
   * <p>Method under test: {@link ContentAdministrationApi#list(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ContentAdministrationApi.list(String, MerchantStore, Language)"
  })
  public void testList_whenFoo_thenContentStringAString() throws Exception {
    // Arrange
    ArrayList<Content> content = new ArrayList<>();
    content.add(new ContentFile());

    ContentFolder contentFolder = new ContentFolder();
    contentFolder.setContent(content);
    contentFolder.setPath("Path");
    when(contentFacade.getContentFolder(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(contentFolder);
    when(imageFilePath.buildStaticImageUtils(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenReturn("Build Static Image Utils");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/content/list").param("parentPath", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentAdministrationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "[{\"url\":\"Build Static Image Utils\",\"name\":null,\"size\":null,\"dir\":false,\"path\":\"image.png\",\"id\":\"Build"
                        + " Static Image Utils\"}]"));
  }

  /**
   * Test {@link ContentAdministrationApi#folder(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ContentFolder} (default constructor) Content is {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAdministrationApi#folder(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ContentFolder ContentAdministrationApi.folder(String, MerchantStore, Language)"
  })
  public void testFolder_givenContentFolderContentIsArrayList_thenStatusIsOk() throws Exception {
    // Arrange
    ContentFolder contentFolder = new ContentFolder();
    contentFolder.setContent(new ArrayList<>());
    contentFolder.setPath("Path");
    when(contentFacade.getContentFolder(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(contentFolder);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/content/folder");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentAdministrationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"path\":\"Path\",\"content\":[]}"));
  }

  /**
   * Test {@link ContentAdministrationApi#folder(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ContentFolder} (default constructor) Content is {@link
   *       ArrayList#ArrayList()}.
   *   <li>When {@code foo}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAdministrationApi#folder(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ContentFolder ContentAdministrationApi.folder(String, MerchantStore, Language)"
  })
  public void testFolder_givenContentFolderContentIsArrayList_whenFoo_thenStatusIsOk()
      throws Exception {
    // Arrange
    ContentFolder contentFolder = new ContentFolder();
    contentFolder.setContent(new ArrayList<>());
    contentFolder.setPath("Path");
    when(contentFacade.getContentFolder(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(contentFolder);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/content/folder").param("path", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentAdministrationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"path\":\"Path\",\"content\":[]}"));
  }

  /**
   * Test {@link ContentAdministrationApi#folder(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link ContentAdministrationApi#folder(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ContentFolder ContentAdministrationApi.folder(String, MerchantStore, Language)"
  })
  public void testFolder_thenStatusFourHundred() throws Exception {
    // Arrange
    when(contentFacade.getContentFolder(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new RestApiException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/content/folder");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentAdministrationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ContentAdministrationApi#download(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentAdministrationApi#download(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ContentAdministrationApi.download(String, MerchantStore, Language)"})
  public void testDownload() throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/content/images/download").param("path", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentAdministrationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ContentAdministrationApi#rename(String, String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string {@code {"success":false,"error":null,"preventRetry":true}}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAdministrationApi#rename(String, String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "FileStatus ContentAdministrationApi.rename(String, String, MerchantStore, Language)"
  })
  public void testRename_thenContentStringSuccessFalseErrorNullPreventRetryTrue() throws Exception {
    // Arrange
    doThrow(new ServiceRuntimeException("An error occurred"))
        .when(contentFacade)
        .renameFile(
            Mockito.<MerchantStore>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any(),
            Mockito.<String>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/content/images/rename")
            .param("newName", "foo")
            .param("path", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentAdministrationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"success\":false,\"error\":null,\"preventRetry\":true}"));
  }

  /**
   * Test {@link ContentAdministrationApi#rename(String, String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string {@code {"success":true,"error":null,"preventRetry":true}}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAdministrationApi#rename(String, String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "FileStatus ContentAdministrationApi.rename(String, String, MerchantStore, Language)"
  })
  public void testRename_thenContentStringSuccessTrueErrorNullPreventRetryTrue() throws Exception {
    // Arrange
    doNothing()
        .when(contentFacade)
        .renameFile(
            Mockito.<MerchantStore>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any(),
            Mockito.<String>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/content/images/rename")
            .param("newName", "foo")
            .param("path", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentAdministrationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"success\":true,\"error\":null,\"preventRetry\":true}"));
  }

  /**
   * Test {@link ContentAdministrationApi#remove(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string {@code {"success":false,"error":null,"preventRetry":true}}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAdministrationApi#remove(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"FileStatus ContentAdministrationApi.remove(String, MerchantStore, Language)"})
  public void testRemove_thenContentStringSuccessFalseErrorNullPreventRetryTrue() throws Exception {
    // Arrange
    doThrow(new ServiceRuntimeException("An error occurred"))
        .when(contentFacade)
        .delete(Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<String>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/content/images/remove").param("path", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentAdministrationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"success\":false,\"error\":null,\"preventRetry\":true}"));
  }

  /**
   * Test {@link ContentAdministrationApi#remove(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string {@code {"success":true,"error":null,"preventRetry":true}}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAdministrationApi#remove(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"FileStatus ContentAdministrationApi.remove(String, MerchantStore, Language)"})
  public void testRemove_thenContentStringSuccessTrueErrorNullPreventRetryTrue() throws Exception {
    // Arrange
    doNothing()
        .when(contentFacade)
        .delete(Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<String>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/content/images/remove").param("path", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentAdministrationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"success\":true,\"error\":null,\"preventRetry\":true}"));
  }
}
