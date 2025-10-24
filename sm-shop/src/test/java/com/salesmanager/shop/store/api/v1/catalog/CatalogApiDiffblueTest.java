package com.salesmanager.shop.store.api.v1.catalog;

import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.catalog.PersistableCatalog;
import com.salesmanager.shop.model.catalog.catalog.PersistableCatalogCategoryEntry;
import com.salesmanager.shop.model.catalog.catalog.ReadableCatalog;
import com.salesmanager.shop.model.catalog.catalog.ReadableCatalogCategoryEntry;
import com.salesmanager.shop.model.catalog.category.CategoryDescription;
import com.salesmanager.shop.model.catalog.category.ReadableCategory;
import com.salesmanager.shop.model.content.ReadableImage;
import com.salesmanager.shop.model.entity.ReadableAudit;
import com.salesmanager.shop.model.entity.ReadableEntityList;
import com.salesmanager.shop.model.references.MeasureUnit;
import com.salesmanager.shop.model.references.ReadableAddress;
import com.salesmanager.shop.model.references.WeightUnit;
import com.salesmanager.shop.model.store.ReadableMerchantStore;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.catalog.facade.CatalogFacade;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import java.util.ArrayList;
import java.util.Optional;
import javax.servlet.http.HttpServletRequest;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      CatalogApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class CatalogApiDiffblueTest {
  @Autowired private CatalogApi catalogApi;

  @MockBean private CatalogFacade catalogFacade;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link CatalogApi#getCatalogs(MerchantStore, Language, Optional, Integer, Integer)}.
   *
   * <ul>
   *   <li>Given {@link ReadableEntityList} (default constructor) Items is {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#getCatalogs(MerchantStore, Language, Optional, Integer,
   * Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList CatalogApi.getCatalogs(MerchantStore, Language, Optional, Integer, Integer)"
  })
  public void testGetCatalogs_givenReadableEntityListItemsIsArrayList_thenStatusIsOk()
      throws Exception {
    // Arrange
    ReadableEntityList<ReadableCatalog> readableEntityList = new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(catalogFacade.getListCatalogs(
            Mockito.<Optional<String>>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableEntityList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/catalogs");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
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
   * Test {@link CatalogApi#getCatalogs(MerchantStore, Language, Optional, Integer, Integer)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#getCatalogs(MerchantStore, Language, Optional, Integer,
   * Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList CatalogApi.getCatalogs(MerchantStore, Language, Optional, Integer, Integer)"
  })
  public void testGetCatalogs_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(catalogFacade.getListCatalogs(
            Mockito.<Optional<String>>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/catalogs");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link CatalogApi#exists(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link CatalogFacade} {@link CatalogFacade#uniqueCatalog(String, MerchantStore)}
   *       return {@code true}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#exists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity CatalogApi.exists(String, MerchantStore, Language)"
  })
  public void testExists_givenCatalogFacadeUniqueCatalogReturnTrue_thenStatusIsOk()
      throws Exception {
    // Arrange
    when(catalogFacade.uniqueCatalog(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/catalog/unique").param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link CatalogApi#exists(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#exists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity CatalogApi.exists(String, MerchantStore, Language)"
  })
  public void testExists_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    when(catalogFacade.uniqueCatalog(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(true);
    MockHttpServletRequestBuilder getResult =
        MockMvcRequestBuilders.get("/api/v1/private/catalog/unique");
    getResult.accept("https://example.org/example");
    MockHttpServletRequestBuilder requestBuilder = getResult.param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError());
  }

  /**
   * Test {@link CatalogApi#exists(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#exists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity CatalogApi.exists(String, MerchantStore, Language)"
  })
  public void testExists_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(catalogFacade.uniqueCatalog(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/catalog/unique").param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link CatalogApi#createCatalog(PersistableCatalog, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ReadableImage} (default constructor) Name is {@code Name}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#createCatalog(PersistableCatalog, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCatalog CatalogApi.createCatalog(PersistableCatalog, MerchantStore, Language)"
  })
  public void testCreateCatalog_givenReadableImageNameIsName_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");

    ReadableImage logo2 = new ReadableImage();
    logo2.setName("Name");
    logo2.setPath("Path");

    ReadableImage logo3 = new ReadableImage();
    logo3.setName("Name");
    logo3.setPath("Path");

    ReadableMerchantStore parent = new ReadableMerchantStore();
    parent.setAddress(new ReadableAddress());
    parent.setCode("Code");
    parent.setCurrency("GBP");
    parent.setCurrencyFormatNational(true);
    parent.setCurrentUserLanguage("en");
    parent.setDefaultLanguage("en");
    parent.setDimension(MeasureUnit.CM);
    parent.setEmail("jane.doe@example.org");
    parent.setId(1);
    parent.setInBusinessSince("In Business Since");
    parent.setLogo(new ReadableImage());
    parent.setName("Name");
    parent.setParent(new ReadableMerchantStore());
    parent.setPhone("6625550144");
    parent.setReadableAudit(new ReadableAudit());
    parent.setRetailer(true);
    parent.setSupportedLanguages(new ArrayList<>());
    parent.setTemplate("Template");
    parent.setUseCache(true);
    parent.setWeight(WeightUnit.LB);

    ReadableAudit audit = new ReadableAudit();
    audit.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit.setUser("User");

    ReadableMerchantStore parent2 = new ReadableMerchantStore();
    parent2.setAddress(new ReadableAddress());
    parent2.setCode("Code");
    parent2.setCurrency("GBP");
    parent2.setCurrencyFormatNational(true);
    parent2.setCurrentUserLanguage("en");
    parent2.setDefaultLanguage("en");
    parent2.setDimension(MeasureUnit.CM);
    parent2.setEmail("jane.doe@example.org");
    parent2.setId(1);
    parent2.setInBusinessSince("In Business Since");
    parent2.setLogo(logo3);
    parent2.setName("Name");
    parent2.setParent(parent);
    parent2.setPhone("6625550144");
    parent2.setReadableAudit(audit);
    parent2.setRetailer(true);
    parent2.setSupportedLanguages(new ArrayList<>());
    parent2.setTemplate("Template");
    parent2.setUseCache(true);
    parent2.setWeight(WeightUnit.LB);

    ReadableAudit audit2 = new ReadableAudit();
    audit2.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit2.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit2.setUser("User");

    ReadableMerchantStore parent3 = new ReadableMerchantStore();
    parent3.setAddress(new ReadableAddress());
    parent3.setCode("Code");
    parent3.setCurrency("GBP");
    parent3.setCurrencyFormatNational(true);
    parent3.setCurrentUserLanguage("en");
    parent3.setDefaultLanguage("en");
    parent3.setDimension(MeasureUnit.CM);
    parent3.setEmail("jane.doe@example.org");
    parent3.setId(1);
    parent3.setInBusinessSince("In Business Since");
    parent3.setLogo(logo2);
    parent3.setName("Name");
    parent3.setParent(parent2);
    parent3.setPhone("6625550144");
    parent3.setReadableAudit(audit2);
    parent3.setRetailer(true);
    parent3.setSupportedLanguages(new ArrayList<>());
    parent3.setTemplate("Template");
    parent3.setUseCache(true);
    parent3.setWeight(WeightUnit.LB);

    ReadableAudit audit3 = new ReadableAudit();
    audit3.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit3.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit3.setUser("User");

    ReadableMerchantStore store = new ReadableMerchantStore();
    store.setAddress(new ReadableAddress());
    store.setCode("Code");
    store.setCurrency("GBP");
    store.setCurrencyFormatNational(true);
    store.setCurrentUserLanguage("en");
    store.setDefaultLanguage("en");
    store.setDimension(MeasureUnit.CM);
    store.setEmail("jane.doe@example.org");
    store.setId(1);
    store.setInBusinessSince("In Business Since");
    store.setLogo(logo);
    store.setName("Name");
    store.setParent(parent3);
    store.setPhone("6625550144");
    store.setReadableAudit(audit3);
    store.setRetailer(true);
    store.setSupportedLanguages(new ArrayList<>());
    store.setTemplate("Template");
    store.setUseCache(true);
    store.setWeight(WeightUnit.LB);

    ReadableCatalog readableCatalog = new ReadableCatalog();
    readableCatalog.setCategory(new ArrayList<>());
    readableCatalog.setCode("Code");
    readableCatalog.setCreationDate("2020-03-01");
    readableCatalog.setDefaultCatalog(true);
    readableCatalog.setId(1L);
    readableCatalog.setStore(store);
    readableCatalog.setVisible(true);
    when(catalogFacade.saveCatalog(
            Mockito.<PersistableCatalog>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableCatalog);

    PersistableCatalog persistableCatalog = new PersistableCatalog();
    persistableCatalog.setCode("Code");
    persistableCatalog.setDefaultCatalog(true);
    persistableCatalog.setId(1L);
    persistableCatalog.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCatalog);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/catalog")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"visible\":true,\"defaultCatalog\":true,\"code\":\"Code\",\"creationDate\":\"2020-03-01\",\"store\":{\"id\""
                        + ":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business"
                        + " Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,"
                        + "\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":"
                        + "\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,"
                        + "\"active\":true},\"logo\":{\"name\":\"Name\",\"path\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\","
                        + "\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example"
                        + ".org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer"
                        + "\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,"
                        + "\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name\",\"path"
                        + "\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\","
                        + "\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\""
                        + ":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":"
                        + "\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode"
                        + "\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name\",\"path\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code"
                        + "\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business Since\",\"email"
                        + "\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,\"currencyFormatNational"
                        + "\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince"
                        + "\":null,\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":null"
                        + ",\"path\":null},\"parent\":{\"id\":0,\"code\":null,\"name\":null,\"defaultLanguage\":null,\"currency\":null,"
                        + "\"inBusinessSince\":null,\"email\":null,\"phone\":null,\"template\":null,\"useCache\":false,\"currencyFormatNational"
                        + "\":false,\"retailer\":false,\"dimension\":null,\"weight\":null,\"currentUserLanguage\":null,\"address\":null,"
                        + "\"logo\":null,\"parent\":null,\"supportedLanguages\":null,\"readableAudit\":null},\"supportedLanguages\":[],"
                        + "\"readableAudit\":{\"created\":null,\"modified\":null,\"user\":null}},\"supportedLanguages\":[],\"readableAudit"
                        + "\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},"
                        + "\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\",\"modified\":\"Jan 1,"
                        + " 2020 9:00am GMT+0100\",\"user\":\"User\"}},\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020"
                        + " 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},\"category\":[]}"));
  }

  /**
   * Test {@link CatalogApi#createCatalog(PersistableCatalog, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#createCatalog(PersistableCatalog, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCatalog CatalogApi.createCatalog(PersistableCatalog, MerchantStore, Language)"
  })
  public void testCreateCatalog_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(catalogFacade.saveCatalog(
            Mockito.<PersistableCatalog>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    PersistableCatalog persistableCatalog = new PersistableCatalog();
    persistableCatalog.setCode("Code");
    persistableCatalog.setDefaultCatalog(true);
    persistableCatalog.setId(1L);
    persistableCatalog.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCatalog);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/catalog")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link CatalogApi#updateCatalog(Long, PersistableCatalog, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link CatalogFacade} {@link CatalogFacade#updateCatalog(Long, PersistableCatalog,
   *       MerchantStore, Language)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#updateCatalog(Long, PersistableCatalog, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CatalogApi.updateCatalog(Long, PersistableCatalog, MerchantStore, Language)"
  })
  public void testUpdateCatalog_givenCatalogFacadeUpdateCatalogDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(catalogFacade)
        .updateCatalog(
            Mockito.<Long>any(),
            Mockito.<PersistableCatalog>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableCatalog persistableCatalog = new PersistableCatalog();
    persistableCatalog.setCode("Code");
    persistableCatalog.setDefaultCatalog(true);
    persistableCatalog.setId(1L);
    persistableCatalog.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCatalog);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/catalog/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link CatalogApi#updateCatalog(Long, PersistableCatalog, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#updateCatalog(Long, PersistableCatalog, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CatalogApi.updateCatalog(Long, PersistableCatalog, MerchantStore, Language)"
  })
  public void testUpdateCatalog_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    doNothing()
        .when(catalogFacade)
        .updateCatalog(
            Mockito.<Long>any(),
            Mockito.<PersistableCatalog>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableCatalog persistableCatalog = new PersistableCatalog();
    persistableCatalog.setCode("Code");
    persistableCatalog.setDefaultCatalog(true);
    persistableCatalog.setId(1L);
    persistableCatalog.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCatalog);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/catalog/{id}", "Uri Vars", "Uri Vars")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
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
   * Test {@link CatalogApi#updateCatalog(Long, PersistableCatalog, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#updateCatalog(Long, PersistableCatalog, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CatalogApi.updateCatalog(Long, PersistableCatalog, MerchantStore, Language)"
  })
  public void testUpdateCatalog_thenStatusIsNotFound() throws Exception {
    // Arrange
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(catalogFacade)
        .updateCatalog(
            Mockito.<Long>any(),
            Mockito.<PersistableCatalog>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableCatalog persistableCatalog = new PersistableCatalog();
    persistableCatalog.setCode("Code");
    persistableCatalog.setDefaultCatalog(true);
    persistableCatalog.setId(1L);
    persistableCatalog.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCatalog);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/catalog/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link CatalogApi#getCatalog(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ReadableImage} (default constructor) Name is {@code Name}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#getCatalog(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableCatalog CatalogApi.getCatalog(Long, MerchantStore, Language)"})
  public void testGetCatalog_givenReadableImageNameIsName_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");

    ReadableImage logo2 = new ReadableImage();
    logo2.setName("Name");
    logo2.setPath("Path");

    ReadableImage logo3 = new ReadableImage();
    logo3.setName("Name");
    logo3.setPath("Path");

    ReadableMerchantStore parent = new ReadableMerchantStore();
    parent.setAddress(new ReadableAddress());
    parent.setCode("Code");
    parent.setCurrency("GBP");
    parent.setCurrencyFormatNational(true);
    parent.setCurrentUserLanguage("en");
    parent.setDefaultLanguage("en");
    parent.setDimension(MeasureUnit.CM);
    parent.setEmail("jane.doe@example.org");
    parent.setId(1);
    parent.setInBusinessSince("In Business Since");
    parent.setLogo(new ReadableImage());
    parent.setName("Name");
    parent.setParent(new ReadableMerchantStore());
    parent.setPhone("6625550144");
    parent.setReadableAudit(new ReadableAudit());
    parent.setRetailer(true);
    parent.setSupportedLanguages(new ArrayList<>());
    parent.setTemplate("Template");
    parent.setUseCache(true);
    parent.setWeight(WeightUnit.LB);

    ReadableAudit audit = new ReadableAudit();
    audit.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit.setUser("User");

    ReadableMerchantStore parent2 = new ReadableMerchantStore();
    parent2.setAddress(new ReadableAddress());
    parent2.setCode("Code");
    parent2.setCurrency("GBP");
    parent2.setCurrencyFormatNational(true);
    parent2.setCurrentUserLanguage("en");
    parent2.setDefaultLanguage("en");
    parent2.setDimension(MeasureUnit.CM);
    parent2.setEmail("jane.doe@example.org");
    parent2.setId(1);
    parent2.setInBusinessSince("In Business Since");
    parent2.setLogo(logo3);
    parent2.setName("Name");
    parent2.setParent(parent);
    parent2.setPhone("6625550144");
    parent2.setReadableAudit(audit);
    parent2.setRetailer(true);
    parent2.setSupportedLanguages(new ArrayList<>());
    parent2.setTemplate("Template");
    parent2.setUseCache(true);
    parent2.setWeight(WeightUnit.LB);

    ReadableAudit audit2 = new ReadableAudit();
    audit2.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit2.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit2.setUser("User");

    ReadableMerchantStore parent3 = new ReadableMerchantStore();
    parent3.setAddress(new ReadableAddress());
    parent3.setCode("Code");
    parent3.setCurrency("GBP");
    parent3.setCurrencyFormatNational(true);
    parent3.setCurrentUserLanguage("en");
    parent3.setDefaultLanguage("en");
    parent3.setDimension(MeasureUnit.CM);
    parent3.setEmail("jane.doe@example.org");
    parent3.setId(1);
    parent3.setInBusinessSince("In Business Since");
    parent3.setLogo(logo2);
    parent3.setName("Name");
    parent3.setParent(parent2);
    parent3.setPhone("6625550144");
    parent3.setReadableAudit(audit2);
    parent3.setRetailer(true);
    parent3.setSupportedLanguages(new ArrayList<>());
    parent3.setTemplate("Template");
    parent3.setUseCache(true);
    parent3.setWeight(WeightUnit.LB);

    ReadableAudit audit3 = new ReadableAudit();
    audit3.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit3.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit3.setUser("User");

    ReadableMerchantStore store = new ReadableMerchantStore();
    store.setAddress(new ReadableAddress());
    store.setCode("Code");
    store.setCurrency("GBP");
    store.setCurrencyFormatNational(true);
    store.setCurrentUserLanguage("en");
    store.setDefaultLanguage("en");
    store.setDimension(MeasureUnit.CM);
    store.setEmail("jane.doe@example.org");
    store.setId(1);
    store.setInBusinessSince("In Business Since");
    store.setLogo(logo);
    store.setName("Name");
    store.setParent(parent3);
    store.setPhone("6625550144");
    store.setReadableAudit(audit3);
    store.setRetailer(true);
    store.setSupportedLanguages(new ArrayList<>());
    store.setTemplate("Template");
    store.setUseCache(true);
    store.setWeight(WeightUnit.LB);

    ReadableCatalog readableCatalog = new ReadableCatalog();
    readableCatalog.setCategory(new ArrayList<>());
    readableCatalog.setCode("Code");
    readableCatalog.setCreationDate("2020-03-01");
    readableCatalog.setDefaultCatalog(true);
    readableCatalog.setId(1L);
    readableCatalog.setStore(store);
    readableCatalog.setVisible(true);
    when(catalogFacade.getCatalog(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableCatalog);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/catalog/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"visible\":true,\"defaultCatalog\":true,\"code\":\"Code\",\"creationDate\":\"2020-03-01\",\"store\":{\"id\""
                        + ":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business"
                        + " Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,"
                        + "\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":"
                        + "\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,"
                        + "\"active\":true},\"logo\":{\"name\":\"Name\",\"path\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\","
                        + "\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example"
                        + ".org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer"
                        + "\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,"
                        + "\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name\",\"path"
                        + "\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\","
                        + "\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\""
                        + ":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":"
                        + "\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode"
                        + "\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name\",\"path\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code"
                        + "\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business Since\",\"email"
                        + "\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,\"currencyFormatNational"
                        + "\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince"
                        + "\":null,\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":null"
                        + ",\"path\":null},\"parent\":{\"id\":0,\"code\":null,\"name\":null,\"defaultLanguage\":null,\"currency\":null,"
                        + "\"inBusinessSince\":null,\"email\":null,\"phone\":null,\"template\":null,\"useCache\":false,\"currencyFormatNational"
                        + "\":false,\"retailer\":false,\"dimension\":null,\"weight\":null,\"currentUserLanguage\":null,\"address\":null,"
                        + "\"logo\":null,\"parent\":null,\"supportedLanguages\":null,\"readableAudit\":null},\"supportedLanguages\":[],"
                        + "\"readableAudit\":{\"created\":null,\"modified\":null,\"user\":null}},\"supportedLanguages\":[],\"readableAudit"
                        + "\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},"
                        + "\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\",\"modified\":\"Jan 1,"
                        + " 2020 9:00am GMT+0100\",\"user\":\"User\"}},\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020"
                        + " 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},\"category\":[]}"));
  }

  /**
   * Test {@link CatalogApi#getCatalog(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#getCatalog(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableCatalog CatalogApi.getCatalog(Long, MerchantStore, Language)"})
  public void testGetCatalog_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(catalogFacade.getCatalog(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/catalog/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link CatalogApi#deleteCatalog(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link CatalogFacade} {@link CatalogFacade#deleteCatalog(Long, MerchantStore,
   *       Language)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#deleteCatalog(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CatalogApi.deleteCatalog(Long, MerchantStore, Language)"})
  public void testDeleteCatalog_givenCatalogFacadeDeleteCatalogDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(catalogFacade)
        .deleteCatalog(Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/catalog/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link CatalogApi#deleteCatalog(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#deleteCatalog(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CatalogApi.deleteCatalog(Long, MerchantStore, Language)"})
  public void testDeleteCatalog_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    doNothing()
        .when(catalogFacade)
        .deleteCatalog(Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/catalog/{id}", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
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
   * Test {@link CatalogApi#deleteCatalog(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#deleteCatalog(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CatalogApi.deleteCatalog(Long, MerchantStore, Language)"})
  public void testDeleteCatalog_thenStatusIsNotFound() throws Exception {
    // Arrange
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(catalogFacade)
        .deleteCatalog(Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/catalog/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link CatalogApi#addCatalogEntry(Long, PersistableCatalogCategoryEntry, MerchantStore,
   * Language)}.
   *
   * <p>Method under test: {@link CatalogApi#addCatalogEntry(Long, PersistableCatalogCategoryEntry,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCatalogCategoryEntry CatalogApi.addCatalogEntry(Long, PersistableCatalogCategoryEntry, MerchantStore, Language)"
  })
  public void testAddCatalogEntry() throws Exception {
    // Arrange
    when(catalogFacade.getCatalog(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    PersistableCatalogCategoryEntry persistableCatalogCategoryEntry =
        new PersistableCatalogCategoryEntry();
    persistableCatalogCategoryEntry.setCatalog("Catalog");
    persistableCatalogCategoryEntry.setCategoryCode("Category Code");
    persistableCatalogCategoryEntry.setId(1L);
    persistableCatalogCategoryEntry.setProductCode("Product Code");
    persistableCatalogCategoryEntry.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCatalogCategoryEntry);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/catalog/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link CatalogApi#addCatalogEntry(Long, PersistableCatalogCategoryEntry, MerchantStore,
   * Language)}.
   *
   * <p>Method under test: {@link CatalogApi#addCatalogEntry(Long, PersistableCatalogCategoryEntry,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCatalogCategoryEntry CatalogApi.addCatalogEntry(Long, PersistableCatalogCategoryEntry, MerchantStore, Language)"
  })
  public void testAddCatalogEntry2() throws Exception {
    // Arrange
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");

    ReadableImage logo2 = new ReadableImage();
    logo2.setName("Name");
    logo2.setPath("Path");

    ReadableImage logo3 = new ReadableImage();
    logo3.setName("Name");
    logo3.setPath("Path");

    ReadableMerchantStore parent = new ReadableMerchantStore();
    parent.setAddress(new ReadableAddress());
    parent.setCode("Code");
    parent.setCurrency("GBP");
    parent.setCurrencyFormatNational(true);
    parent.setCurrentUserLanguage("en");
    parent.setDefaultLanguage("en");
    parent.setDimension(MeasureUnit.CM);
    parent.setEmail("jane.doe@example.org");
    parent.setId(1);
    parent.setInBusinessSince("In Business Since");
    parent.setLogo(new ReadableImage());
    parent.setName("Name");
    parent.setParent(new ReadableMerchantStore());
    parent.setPhone("6625550144");
    parent.setReadableAudit(new ReadableAudit());
    parent.setRetailer(true);
    parent.setSupportedLanguages(new ArrayList<>());
    parent.setTemplate("Template");
    parent.setUseCache(true);
    parent.setWeight(WeightUnit.LB);

    ReadableAudit audit = new ReadableAudit();
    audit.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit.setUser("User");

    ReadableMerchantStore parent2 = new ReadableMerchantStore();
    parent2.setAddress(new ReadableAddress());
    parent2.setCode("Code");
    parent2.setCurrency("GBP");
    parent2.setCurrencyFormatNational(true);
    parent2.setCurrentUserLanguage("en");
    parent2.setDefaultLanguage("en");
    parent2.setDimension(MeasureUnit.CM);
    parent2.setEmail("jane.doe@example.org");
    parent2.setId(1);
    parent2.setInBusinessSince("In Business Since");
    parent2.setLogo(logo3);
    parent2.setName("Name");
    parent2.setParent(parent);
    parent2.setPhone("6625550144");
    parent2.setReadableAudit(audit);
    parent2.setRetailer(true);
    parent2.setSupportedLanguages(new ArrayList<>());
    parent2.setTemplate("Template");
    parent2.setUseCache(true);
    parent2.setWeight(WeightUnit.LB);

    ReadableAudit audit2 = new ReadableAudit();
    audit2.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit2.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit2.setUser("User");

    ReadableMerchantStore parent3 = new ReadableMerchantStore();
    parent3.setAddress(new ReadableAddress());
    parent3.setCode("Code");
    parent3.setCurrency("GBP");
    parent3.setCurrencyFormatNational(true);
    parent3.setCurrentUserLanguage("en");
    parent3.setDefaultLanguage("en");
    parent3.setDimension(MeasureUnit.CM);
    parent3.setEmail("jane.doe@example.org");
    parent3.setId(1);
    parent3.setInBusinessSince("In Business Since");
    parent3.setLogo(logo2);
    parent3.setName("Name");
    parent3.setParent(parent2);
    parent3.setPhone("6625550144");
    parent3.setReadableAudit(audit2);
    parent3.setRetailer(true);
    parent3.setSupportedLanguages(new ArrayList<>());
    parent3.setTemplate("Template");
    parent3.setUseCache(true);
    parent3.setWeight(WeightUnit.LB);

    ReadableAudit audit3 = new ReadableAudit();
    audit3.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit3.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit3.setUser("User");

    ReadableMerchantStore store = new ReadableMerchantStore();
    store.setAddress(new ReadableAddress());
    store.setCode("Code");
    store.setCurrency("GBP");
    store.setCurrencyFormatNational(true);
    store.setCurrentUserLanguage("en");
    store.setDefaultLanguage("en");
    store.setDimension(MeasureUnit.CM);
    store.setEmail("jane.doe@example.org");
    store.setId(1);
    store.setInBusinessSince("In Business Since");
    store.setLogo(logo);
    store.setName("Name");
    store.setParent(parent3);
    store.setPhone("6625550144");
    store.setReadableAudit(audit3);
    store.setRetailer(true);
    store.setSupportedLanguages(new ArrayList<>());
    store.setTemplate("Template");
    store.setUseCache(true);
    store.setWeight(WeightUnit.LB);

    ReadableCatalog readableCatalog = new ReadableCatalog();
    readableCatalog.setCategory(new ArrayList<>());
    readableCatalog.setCode("Code");
    readableCatalog.setCreationDate("2020-03-01");
    readableCatalog.setDefaultCatalog(true);
    readableCatalog.setId(1L);
    readableCatalog.setStore(store);
    readableCatalog.setVisible(true);
    when(catalogFacade.addCatalogEntry(
            Mockito.<PersistableCatalogCategoryEntry>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    when(catalogFacade.getCatalog(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableCatalog);

    PersistableCatalogCategoryEntry persistableCatalogCategoryEntry =
        new PersistableCatalogCategoryEntry();
    persistableCatalogCategoryEntry.setCatalog("Catalog");
    persistableCatalogCategoryEntry.setCategoryCode("Category Code");
    persistableCatalogCategoryEntry.setId(1L);
    persistableCatalogCategoryEntry.setProductCode("Product Code");
    persistableCatalogCategoryEntry.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCatalogCategoryEntry);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/catalog/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link CatalogApi#addCatalogEntry(Long, PersistableCatalogCategoryEntry, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link com.salesmanager.shop.model.catalog.category.Category} (default constructor)
   *       Code is {@code Code}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#addCatalogEntry(Long, PersistableCatalogCategoryEntry,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCatalogCategoryEntry CatalogApi.addCatalogEntry(Long, PersistableCatalogCategoryEntry, MerchantStore, Language)"
  })
  public void testAddCatalogEntry_givenCategoryCodeIsCode_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");

    ReadableImage logo2 = new ReadableImage();
    logo2.setName("Name");
    logo2.setPath("Path");

    ReadableImage logo3 = new ReadableImage();
    logo3.setName("Name");
    logo3.setPath("Path");

    ReadableMerchantStore parent = new ReadableMerchantStore();
    parent.setAddress(new ReadableAddress());
    parent.setCode("Code");
    parent.setCurrency("GBP");
    parent.setCurrencyFormatNational(true);
    parent.setCurrentUserLanguage("en");
    parent.setDefaultLanguage("en");
    parent.setDimension(MeasureUnit.CM);
    parent.setEmail("jane.doe@example.org");
    parent.setId(1);
    parent.setInBusinessSince("In Business Since");
    parent.setLogo(new ReadableImage());
    parent.setName("Name");
    parent.setParent(new ReadableMerchantStore());
    parent.setPhone("6625550144");
    parent.setReadableAudit(new ReadableAudit());
    parent.setRetailer(true);
    parent.setSupportedLanguages(new ArrayList<>());
    parent.setTemplate("Template");
    parent.setUseCache(true);
    parent.setWeight(WeightUnit.LB);

    ReadableAudit audit = new ReadableAudit();
    audit.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit.setUser("User");

    ReadableMerchantStore parent2 = new ReadableMerchantStore();
    parent2.setAddress(new ReadableAddress());
    parent2.setCode("Code");
    parent2.setCurrency("GBP");
    parent2.setCurrencyFormatNational(true);
    parent2.setCurrentUserLanguage("en");
    parent2.setDefaultLanguage("en");
    parent2.setDimension(MeasureUnit.CM);
    parent2.setEmail("jane.doe@example.org");
    parent2.setId(1);
    parent2.setInBusinessSince("In Business Since");
    parent2.setLogo(logo3);
    parent2.setName("Name");
    parent2.setParent(parent);
    parent2.setPhone("6625550144");
    parent2.setReadableAudit(audit);
    parent2.setRetailer(true);
    parent2.setSupportedLanguages(new ArrayList<>());
    parent2.setTemplate("Template");
    parent2.setUseCache(true);
    parent2.setWeight(WeightUnit.LB);

    ReadableAudit audit2 = new ReadableAudit();
    audit2.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit2.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit2.setUser("User");

    ReadableMerchantStore parent3 = new ReadableMerchantStore();
    parent3.setAddress(new ReadableAddress());
    parent3.setCode("Code");
    parent3.setCurrency("GBP");
    parent3.setCurrencyFormatNational(true);
    parent3.setCurrentUserLanguage("en");
    parent3.setDefaultLanguage("en");
    parent3.setDimension(MeasureUnit.CM);
    parent3.setEmail("jane.doe@example.org");
    parent3.setId(1);
    parent3.setInBusinessSince("In Business Since");
    parent3.setLogo(logo2);
    parent3.setName("Name");
    parent3.setParent(parent2);
    parent3.setPhone("6625550144");
    parent3.setReadableAudit(audit2);
    parent3.setRetailer(true);
    parent3.setSupportedLanguages(new ArrayList<>());
    parent3.setTemplate("Template");
    parent3.setUseCache(true);
    parent3.setWeight(WeightUnit.LB);

    ReadableAudit audit3 = new ReadableAudit();
    audit3.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit3.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit3.setUser("User");

    ReadableMerchantStore store = new ReadableMerchantStore();
    store.setAddress(new ReadableAddress());
    store.setCode("Code");
    store.setCurrency("GBP");
    store.setCurrencyFormatNational(true);
    store.setCurrentUserLanguage("en");
    store.setDefaultLanguage("en");
    store.setDimension(MeasureUnit.CM);
    store.setEmail("jane.doe@example.org");
    store.setId(1);
    store.setInBusinessSince("In Business Since");
    store.setLogo(logo);
    store.setName("Name");
    store.setParent(parent3);
    store.setPhone("6625550144");
    store.setReadableAudit(audit3);
    store.setRetailer(true);
    store.setSupportedLanguages(new ArrayList<>());
    store.setTemplate("Template");
    store.setUseCache(true);
    store.setWeight(WeightUnit.LB);

    ReadableCatalog readableCatalog = new ReadableCatalog();
    readableCatalog.setCategory(new ArrayList<>());
    readableCatalog.setCode("Code");
    readableCatalog.setCreationDate("2020-03-01");
    readableCatalog.setDefaultCatalog(true);
    readableCatalog.setId(1L);
    readableCatalog.setStore(store);
    readableCatalog.setVisible(true);

    com.salesmanager.shop.model.catalog.category.Category parent4 =
        new com.salesmanager.shop.model.catalog.category.Category();
    parent4.setCode("Code");
    parent4.setId(1L);

    ReadableCategory category = new ReadableCategory();
    category.setChildren(new ArrayList<>());
    category.setCode("Code");
    category.setDepth(2);
    category.setDescription(new CategoryDescription());
    category.setFeatured(true);
    category.setId(1L);
    category.setLineage("Lineage");
    category.setParent(parent4);
    category.setProductCount(3);
    category.setSortOrder(1);
    category.setStore("Store");
    category.setVisible(true);

    ReadableCatalogCategoryEntry readableCatalogCategoryEntry = new ReadableCatalogCategoryEntry();
    readableCatalogCategoryEntry.setCatalog("Catalog");
    readableCatalogCategoryEntry.setCategory(category);
    readableCatalogCategoryEntry.setCreationDate("2020-03-01");
    readableCatalogCategoryEntry.setId(1L);
    readableCatalogCategoryEntry.setVisible(true);
    when(catalogFacade.addCatalogEntry(
            Mockito.<PersistableCatalogCategoryEntry>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableCatalogCategoryEntry);
    when(catalogFacade.getCatalog(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableCatalog);

    PersistableCatalogCategoryEntry persistableCatalogCategoryEntry =
        new PersistableCatalogCategoryEntry();
    persistableCatalogCategoryEntry.setCatalog("Catalog");
    persistableCatalogCategoryEntry.setCategoryCode("Category Code");
    persistableCatalogCategoryEntry.setId(1L);
    persistableCatalogCategoryEntry.setProductCode("Product Code");
    persistableCatalogCategoryEntry.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCatalogCategoryEntry);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/catalog/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"catalog\":\"Catalog\",\"visible\":true,\"creationDate\":\"2020-03-01\",\"category\":{\"id\":1,\"code\":\"Code"
                        + "\",\"sortOrder\":1,\"visible\":true,\"featured\":true,\"lineage\":\"Lineage\",\"depth\":2,\"parent\":{\"id\":1,\"code\""
                        + ":\"Code\"},\"description\":{\"id\":0,\"language\":null,\"name\":null,\"description\":null,\"friendlyUrl\":null,"
                        + "\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title\":null},\"productCount\":3,\"store\":\"Store"
                        + "\",\"children\":[]}}"));
  }

  /**
   * Test {@link CatalogApi#removeCatalogEntry(Long, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#removeCatalogEntry(Long, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CatalogApi.removeCatalogEntry(Long, Long, MerchantStore, Language)"})
  public void testRemoveCatalogEntry_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    doNothing()
        .when(catalogFacade)
        .removeCatalogEntry(
            Mockito.<Long>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete(
            "/api/v1/private/catalog/{id}/entry/{entryId}", "Uri Vars", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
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
   * Test {@link CatalogApi#removeCatalogEntry(Long, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#removeCatalogEntry(Long, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CatalogApi.removeCatalogEntry(Long, Long, MerchantStore, Language)"})
  public void testRemoveCatalogEntry_thenStatusIsNotFound() throws Exception {
    // Arrange
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(catalogFacade)
        .removeCatalogEntry(
            Mockito.<Long>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/catalog/{id}/entry/{entryId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link CatalogApi#removeCatalogEntry(Long, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#removeCatalogEntry(Long, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CatalogApi.removeCatalogEntry(Long, Long, MerchantStore, Language)"})
  public void testRemoveCatalogEntry_thenStatusIsOk() throws Exception {
    // Arrange
    doNothing()
        .when(catalogFacade)
        .removeCatalogEntry(
            Mockito.<Long>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/catalog/{id}/entry/{entryId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link CatalogApi#getCatalogEntry(Long, MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#getCatalogEntry(Long, MerchantStore, Language, Integer,
   * Integer, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList CatalogApi.getCatalogEntry(Long, MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testGetCatalogEntry_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    ReadableEntityList<ReadableCatalogCategoryEntry> readableEntityList =
        new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(catalogFacade.listCatalogEntry(
            Mockito.<Optional<String>>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableEntityList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/catalog/{id}/entry", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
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
   * Test {@link CatalogApi#getCatalogEntry(Long, MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link ReadableEntityList} (default constructor) Items is {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#getCatalogEntry(Long, MerchantStore, Language, Integer,
   * Integer, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList CatalogApi.getCatalogEntry(Long, MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testGetCatalogEntry_givenReadableEntityListItemsIsArrayList_thenStatusIsOk()
      throws Exception {
    // Arrange
    ReadableEntityList<ReadableCatalogCategoryEntry> readableEntityList =
        new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(catalogFacade.listCatalogEntry(
            Mockito.<Optional<String>>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableEntityList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/catalog/{id}/entry", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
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
   * Test {@link CatalogApi#getCatalogEntry(Long, MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogApi#getCatalogEntry(Long, MerchantStore, Language, Integer,
   * Integer, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList CatalogApi.getCatalogEntry(Long, MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testGetCatalogEntry_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(catalogFacade.listCatalogEntry(
            Mockito.<Optional<String>>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/catalog/{id}/entry", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(catalogApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }
}
