package com.salesmanager.shop.store.api.v1.content;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.content.ContentType;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.content.ContentFile;
import com.salesmanager.shop.model.content.ContentFolder;
import com.salesmanager.shop.model.content.ContentName;
import com.salesmanager.shop.model.content.PersistableContentEntity;
import com.salesmanager.shop.model.content.ReadableContentFull;
import com.salesmanager.shop.model.content.box.PersistableContentBox;
import com.salesmanager.shop.model.content.box.ReadableContentBox;
import com.salesmanager.shop.model.content.common.ContentDescription;
import com.salesmanager.shop.model.content.page.PersistableContentPage;
import com.salesmanager.shop.model.content.page.ReadableContentPage;
import com.salesmanager.shop.model.entity.ReadableEntityList;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import com.salesmanager.shop.store.controller.content.facade.ContentFacade;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.utils.ImageFilePath;
import java.util.ArrayList;
import java.util.Optional;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.FormLoginRequestBuilder;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMultipartHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.multipart.MultipartFile;

@ContextConfiguration(
    classes = {
      ContentApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ContentApiDiffblueTest {
  @Autowired private ContentApi contentApi;

  @MockBean private ContentFacade contentFacade;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean(name = "img")
  private ImageFilePath imageFilePath;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ContentApi#pages(MerchantStore, Language, int, int)}.
   *
   * <ul>
   *   <li>When {@code https://example.org/example}.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#pages(MerchantStore, Language, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableEntityList ContentApi.pages(MerchantStore, Language, int, int)"})
  public void testPages_whenHttpsExampleOrgExample_thenStatusIsInternalServerError()
      throws Exception {
    // Arrange
    ReadableEntityList<ReadableContentPage> readableEntityList = new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(contentFacade.getContentPages(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), anyInt(), anyInt()))
        .thenReturn(readableEntityList);
    MockHttpServletRequestBuilder paramResult =
        MockMvcRequestBuilders.get("/api/v1/private/content/pages")
            .param("count", "https://example.org/example");
    MockHttpServletRequestBuilder requestBuilder = paramResult.param("page", String.valueOf(1));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'int'; nested exception is java.lang.NumberFormatException: For input string: \\\"https://example.org"
                        + "/example\\\", For input string: \\\"https://example.org/example\\\"\"}"));
  }

  /**
   * Test {@link ContentApi#pages(MerchantStore, Language, int, int)}.
   *
   * <ul>
   *   <li>When {@link MockHttpServletRequestBuilder#param(String, String[])} {@code count} is
   *       valueOf one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#pages(MerchantStore, Language, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableEntityList ContentApi.pages(MerchantStore, Language, int, int)"})
  public void testPages_whenParamCountIsValueOfOne_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableEntityList<ReadableContentPage> readableEntityList = new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(contentFacade.getContentPages(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), anyInt(), anyInt()))
        .thenReturn(readableEntityList);
    MockHttpServletRequestBuilder getResult =
        MockMvcRequestBuilders.get("/api/v1/private/content/pages");
    MockHttpServletRequestBuilder paramResult = getResult.param("count", String.valueOf(1));
    MockHttpServletRequestBuilder requestBuilder = paramResult.param("page", String.valueOf(1));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"items\":[]}"));
  }

  /**
   * Test {@link ContentApi#pagesSummary(MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentApi#pagesSummary(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ContentApi.pagesSummary(MerchantStore, Language)"})
  public void testPagesSummary() throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/content/summary");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ContentApi#boxes(MerchantStore, Language, int, int)}.
   *
   * <ul>
   *   <li>When {@code https://example.org/example}.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#boxes(MerchantStore, Language, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableEntityList ContentApi.boxes(MerchantStore, Language, int, int)"})
  public void testBoxes_whenHttpsExampleOrgExample_thenStatusIsInternalServerError()
      throws Exception {
    // Arrange
    ReadableEntityList<ReadableContentBox> readableEntityList = new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(contentFacade.getContentBoxes(
            Mockito.<ContentType>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableEntityList);
    MockHttpServletRequestBuilder paramResult =
        MockMvcRequestBuilders.get("/api/v1/content/boxes")
            .param("count", "https://example.org/example");
    MockHttpServletRequestBuilder requestBuilder = paramResult.param("page", String.valueOf(1));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'int'; nested exception is java.lang.NumberFormatException: For input string: \\\"https://example.org"
                        + "/example\\\", For input string: \\\"https://example.org/example\\\"\"}"));
  }

  /**
   * Test {@link ContentApi#boxes(MerchantStore, Language, int, int)}.
   *
   * <ul>
   *   <li>When {@link MockHttpServletRequestBuilder#param(String, String[])} {@code count} is
   *       valueOf one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#boxes(MerchantStore, Language, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableEntityList ContentApi.boxes(MerchantStore, Language, int, int)"})
  public void testBoxes_whenParamCountIsValueOfOne_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableEntityList<ReadableContentBox> readableEntityList = new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(contentFacade.getContentBoxes(
            Mockito.<ContentType>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableEntityList);
    MockHttpServletRequestBuilder getResult = MockMvcRequestBuilders.get("/api/v1/content/boxes");
    MockHttpServletRequestBuilder paramResult = getResult.param("count", String.valueOf(1));
    MockHttpServletRequestBuilder requestBuilder = paramResult.param("page", String.valueOf(1));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"items\":[]}"));
  }

  /**
   * Test {@link ContentApi#page(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentApi#page(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableContentPage ContentApi.page(String, MerchantStore, Language)"})
  public void testPage() throws Exception {
    // Arrange
    ReadableContentPage readableContentPage = new ReadableContentPage();
    readableContentPage.setCode("Code");
    readableContentPage.setContentType("text/plain");
    readableContentPage.setDescription(new ContentDescription());
    readableContentPage.setId(1L);
    readableContentPage.setLinkToMenu(true);
    readableContentPage.setPath("Path");
    readableContentPage.setVisible(true);
    when(contentFacade.getContentPage(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableContentPage);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/content/pages/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"visible\":true,\"contentType\":\"text/plain\",\"linkToMenu\":true,\"description\":{\"id"
                        + "\":0,\"language\":null,\"name\":null,\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\""
                        + ":null,\"metaDescription\":null,\"title\":null},\"path\":\"Path\"}"));
  }

  /**
   * Test {@link ContentApi#pageByName(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ContentFacade} {@link ContentFacade#getContentPage(String, MerchantStore,
   *       Language)} return {@link ReadableContentPage} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#pageByName(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableContentPage ContentApi.pageByName(String, MerchantStore, Language)"})
  public void testPageByName_givenContentFacadeGetContentPageReturnReadableContentPage()
      throws Exception {
    // Arrange
    ReadableContentPage readableContentPage = new ReadableContentPage();
    readableContentPage.setCode("Code");
    readableContentPage.setContentType("text/plain");
    readableContentPage.setDescription(new ContentDescription());
    readableContentPage.setId(1L);
    readableContentPage.setLinkToMenu(true);
    readableContentPage.setPath("Path");
    readableContentPage.setVisible(true);

    ReadableContentPage readableContentPage2 = new ReadableContentPage();
    readableContentPage2.setCode("Code");
    readableContentPage2.setContentType("text/plain");
    readableContentPage2.setDescription(new ContentDescription());
    readableContentPage2.setId(1L);
    readableContentPage2.setLinkToMenu(true);
    readableContentPage2.setPath("Path");
    readableContentPage2.setVisible(true);
    when(contentFacade.getContentPage(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableContentPage2);
    when(contentFacade.getContentPageByName(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableContentPage);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/content/pages/name/{name}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"visible\":true,\"contentType\":\"text/plain\",\"linkToMenu\":true,\"description\":{\"id"
                        + "\":0,\"language\":null,\"name\":null,\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\""
                        + ":null,\"metaDescription\":null,\"title\":null},\"path\":\"Path\"}"));
  }

  /**
   * Test {@link ContentApi#pageByName(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When {@code Name}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#pageByName(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableContentPage ContentApi.pageByName(String, MerchantStore, Language)"})
  public void testPageByName_whenName() throws Exception {
    // Arrange
    ReadableContentPage readableContentPage = new ReadableContentPage();
    readableContentPage.setCode("Code");
    readableContentPage.setContentType("text/plain");
    readableContentPage.setDescription(new ContentDescription());
    readableContentPage.setId(1L);
    readableContentPage.setLinkToMenu(true);
    readableContentPage.setPath("Path");
    readableContentPage.setVisible(true);
    when(contentFacade.getContentPageByName(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableContentPage);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/content/pages/name/{name}", "Name");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"visible\":true,\"contentType\":\"text/plain\",\"linkToMenu\":true,\"description\":{\"id"
                        + "\":0,\"language\":null,\"name\":null,\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\""
                        + ":null,\"metaDescription\":null,\"title\":null},\"path\":\"Path\"}"));
  }

  /**
   * Test {@link ContentApi#createBox(PersistableContentBox, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentApi#createBox(PersistableContentBox, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ContentApi.createBox(PersistableContentBox, MerchantStore, Language)"
  })
  public void testCreateBox() throws Exception {
    // Arrange
    when(contentFacade.saveContentBox(
            Mockito.<PersistableContentBox>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);

    PersistableContentBox persistableContentBox = new PersistableContentBox();
    persistableContentBox.setCode("Code");
    persistableContentBox.setContentType("text/plain");
    persistableContentBox.setDescriptions(new ArrayList<>());
    persistableContentBox.setId(1L);
    persistableContentBox.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableContentBox);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/content/box")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"id\":1}"));
  }

  /**
   * Test {@link ContentApi#boxExists(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@code /api/v1/private/content/box/{code}/exists}.
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#boxExists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.EntityExists ContentApi.boxExists(String, MerchantStore, Language)"
  })
  public void testBoxExists_givenApiV1PrivateContentBoxCodeExists_thenStatusIsNotFound()
      throws Exception {
    // Arrange
    when(contentFacade.codeExist(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(true);
    FormLoginRequestBuilder requestBuilder = SecurityMockMvcRequestBuilders.formLogin();

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound());
  }

  /**
   * Test {@link ContentApi#boxExists(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When {@code Code}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#boxExists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.EntityExists ContentApi.boxExists(String, MerchantStore, Language)"
  })
  public void testBoxExists_whenCode_thenStatusIsOk() throws Exception {
    // Arrange
    when(contentFacade.codeExist(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/content/box/{code}/exists", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link ContentApi#pageExists(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentApi#pageExists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.EntityExists ContentApi.pageExists(String, MerchantStore, Language)"
  })
  public void testPageExists() throws Exception {
    // Arrange
    when(contentFacade.codeExist(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/content/page/{code}/exists", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link ContentApi#createPage(PersistableContentPage, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentApi#createPage(PersistableContentPage, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ContentApi.createPage(PersistableContentPage, MerchantStore, Language)"
  })
  public void testCreatePage() throws Exception {
    // Arrange
    when(contentFacade.saveContentPage(
            Mockito.<PersistableContentPage>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);

    PersistableContentPage persistableContentPage = new PersistableContentPage();
    persistableContentPage.setCode("Code");
    persistableContentPage.setContentType("text/plain");
    persistableContentPage.setDescriptions(new ArrayList<>());
    persistableContentPage.setId(1L);
    persistableContentPage.setLinkToMenu(true);
    persistableContentPage.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableContentPage);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/content/page")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"id\":1}"));
  }

  /**
   * Test {@link ContentApi#deletePage(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#deletePage(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentApi.deletePage(Long, MerchantStore, Language)"})
  public void testDeletePage_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    doNothing().when(contentFacade).delete(Mockito.<MerchantStore>any(), Mockito.<Long>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/content/page/{id}", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"UriVars\\\","
                        + " For input string: \\\"UriVars\\\"\"}"));
  }

  /**
   * Test {@link ContentApi#deletePage(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#deletePage(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentApi.deletePage(Long, MerchantStore, Language)"})
  public void testDeletePage_whenOne_thenStatusIsOk() throws Exception {
    // Arrange
    doNothing().when(contentFacade).delete(Mockito.<MerchantStore>any(), Mockito.<Long>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/content/page/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ContentApi#deleteBox(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#deleteBox(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentApi.deleteBox(Long, MerchantStore, Language)"})
  public void testDeleteBox_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    doNothing().when(contentFacade).delete(Mockito.<MerchantStore>any(), Mockito.<Long>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/content/box/{id}", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"UriVars\\\","
                        + " For input string: \\\"UriVars\\\"\"}"));
  }

  /**
   * Test {@link ContentApi#deleteBox(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#deleteBox(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentApi.deleteBox(Long, MerchantStore, Language)"})
  public void testDeleteBox_whenOne_thenStatusIsOk() throws Exception {
    // Arrange
    doNothing().when(contentFacade).delete(Mockito.<MerchantStore>any(), Mockito.<Long>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/content/box/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ContentApi#updatePage(Long, PersistableContentEntity, MerchantStore, Language)}
   * with {@code id}, {@code page}, {@code merchantStore}, {@code language}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#updatePage(Long, PersistableContentEntity,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentApi.updatePage(Long, PersistableContentEntity, MerchantStore, Language)"
  })
  public void testUpdatePageWithIdPageMerchantStoreLanguage_thenStatusIsInternalServerError()
      throws Exception {
    // Arrange
    PersistableContentEntity persistableContentEntity = new PersistableContentEntity();
    persistableContentEntity.setCode("Code");
    persistableContentEntity.setContentType("text/plain");
    persistableContentEntity.setDescriptions(new ArrayList<>());
    persistableContentEntity.setDisplayedInMenu(true);
    persistableContentEntity.setId(1L);
    persistableContentEntity.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableContentEntity);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/content/{id}", "Uri Vars", "Uri Vars")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"UriVars\\\","
                        + " For input string: \\\"UriVars\\\"\"}"));
  }

  /**
   * Test {@link ContentApi#updatePage(Long, PersistableContentEntity, MerchantStore, Language)}
   * with {@code id}, {@code page}, {@code merchantStore}, {@code language}.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#updatePage(Long, PersistableContentEntity,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentApi.updatePage(Long, PersistableContentEntity, MerchantStore, Language)"
  })
  public void testUpdatePageWithIdPageMerchantStoreLanguage_whenOne_thenStatusIsOk()
      throws Exception {
    // Arrange
    PersistableContentEntity persistableContentEntity = new PersistableContentEntity();
    persistableContentEntity.setCode("Code");
    persistableContentEntity.setContentType("text/plain");
    persistableContentEntity.setDescriptions(new ArrayList<>());
    persistableContentEntity.setDisplayedInMenu(true);
    persistableContentEntity.setId(1L);
    persistableContentEntity.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableContentEntity);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/content/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ContentApi#updatePage(PersistableContentPage, Long, MerchantStore, Language)} with
   * {@code page}, {@code id}, {@code merchantStore}, {@code language}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#updatePage(PersistableContentPage, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentApi.updatePage(PersistableContentPage, Long, MerchantStore, Language)"
  })
  public void testUpdatePageWithPageIdMerchantStoreLanguage_thenStatusIsInternalServerError()
      throws Exception {
    // Arrange
    doNothing()
        .when(contentFacade)
        .updateContentPage(
            Mockito.<Long>any(),
            Mockito.<PersistableContentPage>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableContentPage persistableContentPage = new PersistableContentPage();
    persistableContentPage.setCode("Code");
    persistableContentPage.setContentType("text/plain");
    persistableContentPage.setDescriptions(new ArrayList<>());
    persistableContentPage.setId(1L);
    persistableContentPage.setLinkToMenu(true);
    persistableContentPage.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableContentPage);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/content/page/{id}", "Uri Vars", "Uri Vars")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"UriVars\\\","
                        + " For input string: \\\"UriVars\\\"\"}"));
  }

  /**
   * Test {@link ContentApi#updatePage(PersistableContentPage, Long, MerchantStore, Language)} with
   * {@code page}, {@code id}, {@code merchantStore}, {@code language}.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#updatePage(PersistableContentPage, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentApi.updatePage(PersistableContentPage, Long, MerchantStore, Language)"
  })
  public void testUpdatePageWithPageIdMerchantStoreLanguage_whenOne_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(contentFacade)
        .updateContentPage(
            Mockito.<Long>any(),
            Mockito.<PersistableContentPage>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableContentPage persistableContentPage = new PersistableContentPage();
    persistableContentPage.setCode("Code");
    persistableContentPage.setContentType("text/plain");
    persistableContentPage.setDescriptions(new ArrayList<>());
    persistableContentPage.setId(1L);
    persistableContentPage.setLinkToMenu(true);
    persistableContentPage.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableContentPage);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/content/page/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ContentApi#updateBox(PersistableContentBox, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#updateBox(PersistableContentBox, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentApi.updateBox(PersistableContentBox, Long, MerchantStore, Language)"
  })
  public void testUpdateBox_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    doNothing()
        .when(contentFacade)
        .updateContentBox(
            Mockito.<Long>any(),
            Mockito.<PersistableContentBox>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableContentBox persistableContentBox = new PersistableContentBox();
    persistableContentBox.setCode("Code");
    persistableContentBox.setContentType("text/plain");
    persistableContentBox.setDescriptions(new ArrayList<>());
    persistableContentBox.setId(1L);
    persistableContentBox.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableContentBox);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/content/box/{id}", "Uri Vars", "Uri Vars")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"UriVars\\\","
                        + " For input string: \\\"UriVars\\\"\"}"));
  }

  /**
   * Test {@link ContentApi#updateBox(PersistableContentBox, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#updateBox(PersistableContentBox, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentApi.updateBox(PersistableContentBox, Long, MerchantStore, Language)"
  })
  public void testUpdateBox_whenOne_thenStatusIsOk() throws Exception {
    // Arrange
    doNothing()
        .when(contentFacade)
        .updateContentBox(
            Mockito.<Long>any(),
            Mockito.<PersistableContentBox>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableContentBox persistableContentBox = new PersistableContentBox();
    persistableContentBox.setCode("Code");
    persistableContentBox.setContentType("text/plain");
    persistableContentBox.setDescriptions(new ArrayList<>());
    persistableContentBox.setId(1L);
    persistableContentBox.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableContentBox);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/content/box/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ContentApi#content(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentApi#content(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableContentFull ContentApi.content(String, MerchantStore, Language)"})
  public void testContent() throws Exception {
    // Arrange
    ReadableContentFull readableContentFull = new ReadableContentFull();
    readableContentFull.setCode("Code");
    readableContentFull.setContentType("text/plain");
    readableContentFull.setDescriptions(new ArrayList<>());
    readableContentFull.setDisplayedInMenu(true);
    readableContentFull.setId(1L);
    readableContentFull.setVisible(true);
    when(contentFacade.getContent(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableContentFull);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/content/any/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"visible\":true,\"contentType\":\"text/plain\",\"descriptions\":[],\"displayedInMenu"
                        + "\":true}"));
  }

  /**
   * Test {@link ContentApi#contents(MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentApi#contents(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ContentApi.contents(MerchantStore, Language)"})
  public void testContents() throws Exception {
    // Arrange
    when(contentFacade.getContents(
            Mockito.<Optional<String>>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/contents/any");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link ContentApi#manageBoxByCode(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentApi#manageBoxByCode(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableContentBox ContentApi.manageBoxByCode(String, MerchantStore, Language)"
  })
  public void testManageBoxByCode() throws Exception {
    // Arrange
    ReadableContentBox readableContentBox = new ReadableContentBox();
    readableContentBox.setCode("Code");
    readableContentBox.setContentType("text/plain");
    readableContentBox.setDescription(new ContentDescription());
    readableContentBox.setId(1L);
    readableContentBox.setVisible(true);
    when(contentFacade.getContentBox(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableContentBox);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/content/boxes/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"visible\":true,\"contentType\":\"text/plain\",\"description\":{\"id\":0,\"language\":null"
                        + ",\"name\":null,\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription"
                        + "\":null,\"title\":null}}"));
  }

  /**
   * Test {@link ContentApi#getBoxByCode(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentApi#getBoxByCode(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableContentBox ContentApi.getBoxByCode(String, MerchantStore, Language)"})
  public void testGetBoxByCode() throws Exception {
    // Arrange
    ReadableContentBox readableContentBox = new ReadableContentBox();
    readableContentBox.setCode("Code");
    readableContentBox.setContentType("text/plain");
    readableContentBox.setDescription(new ContentDescription());
    readableContentBox.setId(1L);
    readableContentBox.setVisible(true);
    when(contentFacade.getContentBox(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableContentBox);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/content/boxes/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"visible\":true,\"contentType\":\"text/plain\",\"description\":{\"id\":0,\"language\":null"
                        + ",\"name\":null,\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription"
                        + "\":null,\"title\":null}}"));
  }

  /**
   * Test {@link ContentApi#images(MerchantStore, Language, String, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link ContentApi#images(MerchantStore, Language, String,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ContentFolder ContentApi.images(MerchantStore, Language, String, HttpServletRequest, HttpServletResponse)"
  })
  public void testImages() throws Exception {
    // Arrange
    ContentFolder contentFolder = new ContentFolder();
    contentFolder.setContent(new ArrayList<>());
    contentFolder.setPath("Path");
    when(contentFacade.getContentFolder(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(contentFolder);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/content/images");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"path\":\"Path\",\"content\":[]}"));
  }

  /**
   * Test {@link ContentApi#upload(MultipartFile, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#upload(MultipartFile, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentApi.upload(MultipartFile, MerchantStore, Language)"})
  public void testUpload_thenThrowServiceRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ContentApi contentApi = new ContentApi();
    MultipartFile file = mock(MultipartFile.class);
    when(file.getContentType()).thenThrow(new ServiceRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> contentApi.upload(file, mock(MerchantStore.class), mock(Language.class)));
    verify(file).getContentType();
  }

  /**
   * Test {@link ContentApi#uploadMultipleFiles(MultipartFile[], MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentApi#uploadMultipleFiles(MultipartFile[], MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentApi.uploadMultipleFiles(MultipartFile[], MerchantStore, Language)"
  })
  public void testUploadMultipleFiles() throws Exception {
    // Arrange
    doNothing()
        .when(contentFacade)
        .addContentFile(Mockito.<ContentFile>any(), Mockito.<String>any());
    MockMultipartHttpServletRequestBuilder multipartResult =
        MockMvcRequestBuilders.multipart("/api/v1/private/files");
    MockMultipartHttpServletRequestBuilder requestBuilder =
        multipartResult.file(
            new MockMultipartFile(
                "file[]", "file.json", "application/json", "{\"id\":\"42\"}".getBytes()));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated());
  }

  /**
   * Test {@link ContentApi#deleteContent(Long, MerchantStore)}.
   *
   * <ul>
   *   <li>When {@code https://example.org/example}.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#deleteContent(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentApi.deleteContent(Long, MerchantStore)"})
  public void testDeleteContent_whenHttpsExampleOrgExample_thenStatusIsInternalServerError()
      throws Exception {
    // Arrange
    doNothing().when(contentFacade).delete(Mockito.<MerchantStore>any(), Mockito.<Long>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/content/{id}", 1L)
            .param("id", "https://example.org/example");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"https:/"
                        + "/example.org/example\\\", For input string: \\\"https://example.org/example\\\"\"}"));
  }

  /**
   * Test {@link ContentApi#deleteContent(Long, MerchantStore)}.
   *
   * <ul>
   *   <li>When valueOf one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentApi#deleteContent(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentApi.deleteContent(Long, MerchantStore)"})
  public void testDeleteContent_whenValueOfOne_thenStatusIsOk() throws Exception {
    // Arrange
    doNothing().when(contentFacade).delete(Mockito.<MerchantStore>any(), Mockito.<Long>any());
    MockHttpServletRequestBuilder deleteResult =
        MockMvcRequestBuilders.delete("/api/v1/private/content/{id}", 1L);
    MockHttpServletRequestBuilder requestBuilder = deleteResult.param("id", String.valueOf(1L));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ContentApi#deleteFile(ContentName, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentApi#deleteFile(ContentName, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentApi.deleteFile(ContentName, MerchantStore, Language)"})
  public void testDeleteFile() throws Exception {
    // Arrange
    doNothing()
        .when(contentFacade)
        .delete(Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<String>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/content/");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }
}
