package com.salesmanager.shop.store.api.v1.category;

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
import com.salesmanager.shop.model.catalog.category.Category;
import com.salesmanager.shop.model.catalog.category.PersistableCategory;
import com.salesmanager.shop.model.catalog.category.ReadableCategoryList;
import com.salesmanager.shop.model.entity.ListCriteria;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.api.exception.UnauthorizedException;
import com.salesmanager.shop.store.controller.category.facade.CategoryFacade;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.user.facade.UserFacade;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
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
      CategoryApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class CategoryApiDiffblueTest {
  @Autowired private CategoryApi categoryApi;

  @MockBean private CategoryFacade categoryFacade;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private UserFacade userFacade;

  /**
   * Test {@link CategoryApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ReadableCategoryList} (default constructor) Categories is {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.catalog.category.ReadableCategory CategoryApi.get(Long, MerchantStore, Language)"
  })
  public void testGet_givenReadableCategoryListCategoriesIsArrayList_thenStatusIsOk()
      throws Exception {
    // Arrange
    ReadableCategoryList readableCategoryList = new ReadableCategoryList();
    readableCategoryList.setCategories(new ArrayList<>());
    readableCategoryList.setNumber(10);
    readableCategoryList.setRecordsFiltered(1);
    readableCategoryList.setRecordsTotal(1L);
    readableCategoryList.setTotalPages(3);
    when(categoryFacade.getCategoryHierarchy(
            Mockito.<MerchantStore>any(),
            Mockito.<ListCriteria>any(),
            anyInt(),
            Mockito.<Language>any(),
            Mockito.<List<String>>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableCategoryList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/category/{id}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"categories\":[]}"));
  }

  /**
   * Test {@link CategoryApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.catalog.category.ReadableCategory CategoryApi.get(Long, MerchantStore, Language)"
  })
  public void testGet_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(categoryFacade.getCategoryHierarchy(
            Mockito.<MerchantStore>any(),
            Mockito.<ListCriteria>any(),
            anyInt(),
            Mockito.<Language>any(),
            Mockito.<List<String>>any(),
            anyInt(),
            anyInt()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/category/{id}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#getByfriendlyUrl(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link CategoryFacade}.
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#getByfriendlyUrl(String, MerchantStore, Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.catalog.category.ReadableCategory CategoryApi.getByfriendlyUrl(String, MerchantStore, Language)"
  })
  public void testGetByfriendlyUrl_givenCategoryFacade_thenStatusIsNotFound() throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/category/{friendlyUrl}", "https://example.org/example");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound());
  }

  /**
   * Test {@link CategoryApi#getByfriendlyUrl(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#getByfriendlyUrl(String, MerchantStore, Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.catalog.category.ReadableCategory CategoryApi.getByfriendlyUrl(String, MerchantStore, Language)"
  })
  public void testGetByfriendlyUrl_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableCategoryList readableCategoryList = new ReadableCategoryList();
    readableCategoryList.setCategories(new ArrayList<>());
    readableCategoryList.setNumber(10);
    readableCategoryList.setRecordsFiltered(1);
    readableCategoryList.setRecordsTotal(1L);
    readableCategoryList.setTotalPages(3);
    when(categoryFacade.getCategoryHierarchy(
            Mockito.<MerchantStore>any(),
            Mockito.<ListCriteria>any(),
            anyInt(),
            Mockito.<Language>any(),
            Mockito.<List<String>>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableCategoryList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/category/{friendlyUrl}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"categories\":[]}"));
  }

  /**
   * Test {@link CategoryApi#getByfriendlyUrl(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#getByfriendlyUrl(String, MerchantStore, Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.catalog.category.ReadableCategory CategoryApi.getByfriendlyUrl(String, MerchantStore, Language)"
  })
  public void testGetByfriendlyUrl_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(categoryFacade.getCategoryHierarchy(
            Mockito.<MerchantStore>any(),
            Mockito.<ListCriteria>any(),
            anyInt(),
            Mockito.<Language>any(),
            Mockito.<List<String>>any(),
            anyInt(),
            anyInt()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/category/{friendlyUrl}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#exists(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link CategoryFacade} {@link CategoryFacade#existByCode(MerchantStore, String)}
   *       return {@code true}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#exists(String, MerchantStore, Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity CategoryApi.exists(String, MerchantStore, Language)"
  })
  public void testExists_givenCategoryFacadeExistByCodeReturnTrue_thenStatusIsOk()
      throws Exception {
    // Arrange
    when(categoryFacade.existByCode(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/category/unique").param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link CategoryApi#exists(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#exists(String, MerchantStore, Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity CategoryApi.exists(String, MerchantStore, Language)"
  })
  public void testExists_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(categoryFacade.existByCode(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/category/unique").param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#list(List, String, MerchantStore, Language, Integer, Integer)} with
   * {@code filter}, {@code name}, {@code merchantStore}, {@code language}, {@code page}, {@code
   * count}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#list(List, String, MerchantStore, Language, Integer,
   * Integer)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCategoryList CategoryApi.list(List, String, MerchantStore, Language, Integer, Integer)"
  })
  public void testListWithFilterNameMerchantStoreLanguagePageCount_thenStatusIsOk()
      throws Exception {
    // Arrange
    ReadableCategoryList readableCategoryList = new ReadableCategoryList();
    readableCategoryList.setCategories(new ArrayList<>());
    readableCategoryList.setNumber(10);
    readableCategoryList.setRecordsFiltered(1);
    readableCategoryList.setRecordsTotal(1L);
    readableCategoryList.setTotalPages(3);
    when(categoryFacade.getCategoryHierarchy(
            Mockito.<MerchantStore>any(),
            Mockito.<ListCriteria>any(),
            anyInt(),
            Mockito.<Language>any(),
            Mockito.<List<String>>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableCategoryList);
    MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v1/category");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"categories\":[]}"));
  }

  /**
   * Test {@link CategoryApi#list(List, String, MerchantStore, Language, Integer, Integer)} with
   * {@code filter}, {@code name}, {@code merchantStore}, {@code language}, {@code page}, {@code
   * count}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#list(List, String, MerchantStore, Language, Integer,
   * Integer)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCategoryList CategoryApi.list(List, String, MerchantStore, Language, Integer, Integer)"
  })
  public void testListWithFilterNameMerchantStoreLanguagePageCount_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    when(categoryFacade.getCategoryHierarchy(
            Mockito.<MerchantStore>any(),
            Mockito.<ListCriteria>any(),
            anyInt(),
            Mockito.<Language>any(),
            Mockito.<List<String>>any(),
            anyInt(),
            anyInt()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v1/category");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#list(Long, MerchantStore, Language)} with {@code id}, {@code
   * merchantStore}, {@code lang}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#list(Long, MerchantStore, Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableCategoryList CategoryApi.list(Long, MerchantStore, Language)"})
  public void testListWithIdMerchantStoreLang_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableCategoryList readableCategoryList = new ReadableCategoryList();
    readableCategoryList.setCategories(new ArrayList<>());
    readableCategoryList.setNumber(10);
    readableCategoryList.setRecordsFiltered(1);
    readableCategoryList.setRecordsTotal(1L);
    readableCategoryList.setTotalPages(3);
    when(categoryFacade.listByProduct(
            Mockito.<MerchantStore>any(), Mockito.<Long>any(), Mockito.<Language>any()))
        .thenReturn(readableCategoryList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/category/product/{ProductId}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"categories\":[]}"));
  }

  /**
   * Test {@link CategoryApi#list(Long, MerchantStore, Language)} with {@code id}, {@code
   * merchantStore}, {@code lang}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#list(Long, MerchantStore, Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableCategoryList CategoryApi.list(Long, MerchantStore, Language)"})
  public void testListWithIdMerchantStoreLang_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(categoryFacade.listByProduct(
            Mockito.<MerchantStore>any(), Mockito.<Long>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/category/product/{ProductId}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#create(PersistableCategory, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link CategoryFacade} {@link CategoryFacade#saveCategory(MerchantStore,
   *       PersistableCategory)} throw {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#create(PersistableCategory, MerchantStore, Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCategory CategoryApi.create(PersistableCategory, MerchantStore, Language)"
  })
  public void testCreate_givenCategoryFacadeSaveCategoryThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(categoryFacade.saveCategory(
            Mockito.<MerchantStore>any(), Mockito.<PersistableCategory>any()))
        .thenThrow(new UnauthorizedException());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/category")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#create(PersistableCategory, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link CategoryFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#create(PersistableCategory, MerchantStore, Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCategory CategoryApi.create(PersistableCategory, MerchantStore, Language)"
  })
  public void testCreate_givenCategoryFacade_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());

    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/category")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#create(PersistableCategory, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link PersistableCategory} (default constructor) Children is {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isCreated()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#create(PersistableCategory, MerchantStore, Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCategory CategoryApi.create(PersistableCategory, MerchantStore, Language)"
  })
  public void testCreate_givenPersistableCategoryChildrenIsArrayList_thenStatusIsCreated()
      throws Exception {
    // Arrange
    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    when(categoryFacade.saveCategory(
            Mockito.<MerchantStore>any(), Mockito.<PersistableCategory>any()))
        .thenReturn(persistableCategory);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    Category parent2 = new Category();
    parent2.setCode("Code");
    parent2.setId(1L);

    PersistableCategory persistableCategory2 = new PersistableCategory();
    persistableCategory2.setChildren(new ArrayList<>());
    persistableCategory2.setCode("Code");
    persistableCategory2.setDepth(2);
    persistableCategory2.setDescriptions(new ArrayList<>());
    persistableCategory2.setFeatured(true);
    persistableCategory2.setId(1L);
    persistableCategory2.setLineage("Lineage");
    persistableCategory2.setParent(parent2);
    persistableCategory2.setSortOrder(1);
    persistableCategory2.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory2);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/category")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"sortOrder\":1,\"visible\":true,\"featured\":true,\"lineage\":\"Lineage\",\"depth\":2,"
                        + "\"parent\":{\"id\":1,\"code\":\"Code\"},\"descriptions\":[],\"children\":[]}"));
  }

  /**
   * Test {@link CategoryApi#create(PersistableCategory, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#create(PersistableCategory, MerchantStore, Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCategory CategoryApi.create(PersistableCategory, MerchantStore, Language)"
  })
  public void testCreate_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    when(categoryFacade.saveCategory(
            Mockito.<MerchantStore>any(), Mockito.<PersistableCategory>any()))
        .thenReturn(persistableCategory);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);

    Category parent2 = new Category();
    parent2.setCode("Code");
    parent2.setId(1L);

    PersistableCategory persistableCategory2 = new PersistableCategory();
    persistableCategory2.setChildren(new ArrayList<>());
    persistableCategory2.setCode("Code");
    persistableCategory2.setDepth(2);
    persistableCategory2.setDescriptions(new ArrayList<>());
    persistableCategory2.setFeatured(true);
    persistableCategory2.setId(1L);
    persistableCategory2.setLineage("Lineage");
    persistableCategory2.setParent(parent2);
    persistableCategory2.setSortOrder(1);
    persistableCategory2.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory2);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/category")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#create(PersistableCategory, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#create(PersistableCategory, MerchantStore, Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCategory CategoryApi.create(PersistableCategory, MerchantStore, Language)"
  })
  public void testCreate_givenUserFacadeAuthorizedGroupThrowUnauthorizedException()
      throws Exception {
    // Arrange
    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    when(categoryFacade.saveCategory(
            Mockito.<MerchantStore>any(), Mockito.<PersistableCategory>any()))
        .thenReturn(persistableCategory);
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    Category parent2 = new Category();
    parent2.setCode("Code");
    parent2.setId(1L);

    PersistableCategory persistableCategory2 = new PersistableCategory();
    persistableCategory2.setChildren(new ArrayList<>());
    persistableCategory2.setCode("Code");
    persistableCategory2.setDepth(2);
    persistableCategory2.setDescriptions(new ArrayList<>());
    persistableCategory2.setFeatured(true);
    persistableCategory2.setId(1L);
    persistableCategory2.setLineage("Lineage");
    persistableCategory2.setParent(parent2);
    persistableCategory2.setSortOrder(1);
    persistableCategory2.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory2);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/category")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#update(Long, PersistableCategory, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link CategoryFacade} {@link CategoryFacade#saveCategory(MerchantStore,
   *       PersistableCategory)} throw {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#update(Long, PersistableCategory, MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCategory CategoryApi.update(Long, PersistableCategory, MerchantStore)"
  })
  public void testUpdate_givenCategoryFacadeSaveCategoryThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(categoryFacade.saveCategory(
            Mockito.<MerchantStore>any(), Mockito.<PersistableCategory>any()))
        .thenThrow(new UnauthorizedException());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/category/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#update(Long, PersistableCategory, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link CategoryFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#update(Long, PersistableCategory, MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCategory CategoryApi.update(Long, PersistableCategory, MerchantStore)"
  })
  public void testUpdate_givenCategoryFacade_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());

    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/category/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#update(Long, PersistableCategory, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link PersistableCategory} (default constructor) Children is {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#update(Long, PersistableCategory, MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCategory CategoryApi.update(Long, PersistableCategory, MerchantStore)"
  })
  public void testUpdate_givenPersistableCategoryChildrenIsArrayList_thenStatusIsOk()
      throws Exception {
    // Arrange
    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    when(categoryFacade.saveCategory(
            Mockito.<MerchantStore>any(), Mockito.<PersistableCategory>any()))
        .thenReturn(persistableCategory);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    Category parent2 = new Category();
    parent2.setCode("Code");
    parent2.setId(1L);

    PersistableCategory persistableCategory2 = new PersistableCategory();
    persistableCategory2.setChildren(new ArrayList<>());
    persistableCategory2.setCode("Code");
    persistableCategory2.setDepth(2);
    persistableCategory2.setDescriptions(new ArrayList<>());
    persistableCategory2.setFeatured(true);
    persistableCategory2.setId(1L);
    persistableCategory2.setLineage("Lineage");
    persistableCategory2.setParent(parent2);
    persistableCategory2.setSortOrder(1);
    persistableCategory2.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory2);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/category/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"sortOrder\":1,\"visible\":true,\"featured\":true,\"lineage\":\"Lineage\",\"depth\":2,"
                        + "\"parent\":{\"id\":1,\"code\":\"Code\"},\"descriptions\":[],\"children\":[]}"));
  }

  /**
   * Test {@link CategoryApi#update(Long, PersistableCategory, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#update(Long, PersistableCategory, MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCategory CategoryApi.update(Long, PersistableCategory, MerchantStore)"
  })
  public void testUpdate_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    when(categoryFacade.saveCategory(
            Mockito.<MerchantStore>any(), Mockito.<PersistableCategory>any()))
        .thenReturn(persistableCategory);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);

    Category parent2 = new Category();
    parent2.setCode("Code");
    parent2.setId(1L);

    PersistableCategory persistableCategory2 = new PersistableCategory();
    persistableCategory2.setChildren(new ArrayList<>());
    persistableCategory2.setCode("Code");
    persistableCategory2.setDepth(2);
    persistableCategory2.setDescriptions(new ArrayList<>());
    persistableCategory2.setFeatured(true);
    persistableCategory2.setId(1L);
    persistableCategory2.setLineage("Lineage");
    persistableCategory2.setParent(parent2);
    persistableCategory2.setSortOrder(1);
    persistableCategory2.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory2);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/category/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#update(Long, PersistableCategory, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#update(Long, PersistableCategory, MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCategory CategoryApi.update(Long, PersistableCategory, MerchantStore)"
  })
  public void testUpdate_givenUserFacadeAuthorizedGroupThrowUnauthorizedException()
      throws Exception {
    // Arrange
    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    when(categoryFacade.saveCategory(
            Mockito.<MerchantStore>any(), Mockito.<PersistableCategory>any()))
        .thenReturn(persistableCategory);
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    Category parent2 = new Category();
    parent2.setCode("Code");
    parent2.setId(1L);

    PersistableCategory persistableCategory2 = new PersistableCategory();
    persistableCategory2.setChildren(new ArrayList<>());
    persistableCategory2.setCode("Code");
    persistableCategory2.setDepth(2);
    persistableCategory2.setDescriptions(new ArrayList<>());
    persistableCategory2.setFeatured(true);
    persistableCategory2.setId(1L);
    persistableCategory2.setLineage("Lineage");
    persistableCategory2.setParent(parent2);
    persistableCategory2.setSortOrder(1);
    persistableCategory2.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory2);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/category/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#updateVisible(Long, PersistableCategory, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link CategoryFacade} {@link CategoryFacade#setVisible(PersistableCategory,
   *       MerchantStore)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#updateVisible(Long, PersistableCategory,
   * MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CategoryApi.updateVisible(Long, PersistableCategory, MerchantStore)"})
  public void testUpdateVisible_givenCategoryFacadeSetVisibleDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(categoryFacade)
        .setVisible(Mockito.<PersistableCategory>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/category/{id}/visible", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link CategoryApi#updateVisible(Long, PersistableCategory, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link CategoryFacade} {@link CategoryFacade#setVisible(PersistableCategory,
   *       MerchantStore)} throw {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#updateVisible(Long, PersistableCategory,
   * MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CategoryApi.updateVisible(Long, PersistableCategory, MerchantStore)"})
  public void testUpdateVisible_givenCategoryFacadeSetVisibleThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doThrow(new UnauthorizedException())
        .when(categoryFacade)
        .setVisible(Mockito.<PersistableCategory>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/category/{id}/visible", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#updateVisible(Long, PersistableCategory, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link CategoryFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#updateVisible(Long, PersistableCategory,
   * MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CategoryApi.updateVisible(Long, PersistableCategory, MerchantStore)"})
  public void testUpdateVisible_givenCategoryFacade_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());

    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/category/{id}/visible", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#updateVisible(Long, PersistableCategory, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#updateVisible(Long, PersistableCategory,
   * MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CategoryApi.updateVisible(Long, PersistableCategory, MerchantStore)"})
  public void testUpdateVisible_givenUserFacadeAuthenticatedUserReturnNull() throws Exception {
    // Arrange
    doNothing()
        .when(categoryFacade)
        .setVisible(Mockito.<PersistableCategory>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);

    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/category/{id}/visible", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#updateVisible(Long, PersistableCategory, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#updateVisible(Long, PersistableCategory,
   * MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CategoryApi.updateVisible(Long, PersistableCategory, MerchantStore)"})
  public void testUpdateVisible_givenUserFacadeAuthorizedGroupThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doNothing()
        .when(categoryFacade)
        .setVisible(Mockito.<PersistableCategory>any(), Mockito.<MerchantStore>any());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory persistableCategory = new PersistableCategory();
    persistableCategory.setChildren(new ArrayList<>());
    persistableCategory.setCode("Code");
    persistableCategory.setDepth(2);
    persistableCategory.setDescriptions(new ArrayList<>());
    persistableCategory.setFeatured(true);
    persistableCategory.setId(1L);
    persistableCategory.setLineage("Lineage");
    persistableCategory.setParent(parent);
    persistableCategory.setSortOrder(1);
    persistableCategory.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableCategory);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/category/{id}/visible", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#move(Long, Long, MerchantStore)}.
   *
   * <p>Method under test: {@link CategoryApi#move(Long, Long, MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CategoryApi.move(Long, Long, MerchantStore)"})
  public void testMove() throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/category/{id}/move/{parent}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400));
  }

  /**
   * Test {@link CategoryApi#delete(Long, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link CategoryFacade} {@link CategoryFacade#deleteCategory(Long, MerchantStore)}
   *       does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#delete(Long, MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CategoryApi.delete(Long, MerchantStore)"})
  public void testDelete_givenCategoryFacadeDeleteCategoryDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(categoryFacade)
        .deleteCategory(Mockito.<Long>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/category/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link CategoryApi#delete(Long, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link CategoryFacade} {@link CategoryFacade#deleteCategory(Long, MerchantStore)}
   *       throw {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#delete(Long, MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CategoryApi.delete(Long, MerchantStore)"})
  public void testDelete_givenCategoryFacadeDeleteCategoryThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doThrow(new UnauthorizedException())
        .when(categoryFacade)
        .deleteCategory(Mockito.<Long>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/category/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#delete(Long, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link CategoryFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#delete(Long, MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CategoryApi.delete(Long, MerchantStore)"})
  public void testDelete_givenCategoryFacade_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/category/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#delete(Long, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#delete(Long, MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CategoryApi.delete(Long, MerchantStore)"})
  public void testDelete_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    doNothing()
        .when(categoryFacade)
        .deleteCategory(Mockito.<Long>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/category/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link CategoryApi#delete(Long, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryApi#delete(Long, MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CategoryApi.delete(Long, MerchantStore)"})
  public void testDelete_givenUserFacadeAuthorizedGroupThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doNothing()
        .when(categoryFacade)
        .deleteCategory(Mockito.<Long>any(), Mockito.<MerchantStore>any());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/category/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(categoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }
}
