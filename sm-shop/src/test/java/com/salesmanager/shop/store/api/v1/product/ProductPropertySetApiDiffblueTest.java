package com.salesmanager.shop.store.api.v1.product;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOption;
import com.salesmanager.shop.model.catalog.product.attribute.optionset.PersistableProductOptionSet;
import com.salesmanager.shop.model.catalog.product.attribute.optionset.ReadableProductOptionSet;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.product.facade.ProductOptionSetFacade;
import java.util.ArrayList;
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
      ProductPropertySetApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductPropertySetApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean private ProductOptionSetFacade productOptionSetFacade;

  @Autowired private ProductPropertySetApi productPropertySetApi;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ProductPropertySetApi#create(PersistableProductOptionSet, MerchantStore,
   * Language)}.
   *
   * <p>Method under test: {@link ProductPropertySetApi#create(PersistableProductOptionSet,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductPropertySetApi.create(PersistableProductOptionSet, MerchantStore, Language)"
  })
  public void testCreate() throws Exception {
    // Arrange
    doNothing()
        .when(productOptionSetFacade)
        .create(
            Mockito.<PersistableProductOptionSet>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableProductOptionSet persistableProductOptionSet = new PersistableProductOptionSet();
    persistableProductOptionSet.setCode("Code");
    persistableProductOptionSet.setId(1L);
    persistableProductOptionSet.setOption(1L);
    persistableProductOptionSet.setOptionValues(new ArrayList<>());
    persistableProductOptionSet.setProductTypes(new ArrayList<>());
    persistableProductOptionSet.setReadOnly(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductOptionSet);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/product/property/set")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPropertySetApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated());
  }

  /**
   * Test {@link ProductPropertySetApi#exists(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPropertySetApi#exists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ProductPropertySetApi.exists(String, MerchantStore, Language)"
  })
  public void testExists_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    when(productOptionSetFacade.exists(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(true);
    MockHttpServletRequestBuilder getResult =
        MockMvcRequestBuilders.get("/api/v1/private/product/property/set/unique");
    getResult.accept("https://example.org/example");
    MockHttpServletRequestBuilder requestBuilder = getResult.param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPropertySetApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError());
  }

  /**
   * Test {@link ProductPropertySetApi#exists(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When {@link MockMvcRequestBuilders#get(String, Object[])} {@code
   *       /api/v1/private/product/property/set/unique}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPropertySetApi#exists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ProductPropertySetApi.exists(String, MerchantStore, Language)"
  })
  public void testExists_whenGetApiV1PrivateProductPropertySetUnique_thenStatusIsOk()
      throws Exception {
    // Arrange
    when(productOptionSetFacade.exists(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/property/set/unique")
            .param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPropertySetApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link ProductPropertySetApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPropertySetApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductOptionSet ProductPropertySetApi.get(Long, MerchantStore, Language)"
  })
  public void testGet_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    ReadableProductOption option = new ReadableProductOption();
    option.setCode("Code");
    option.setId(1L);
    option.setLang("Lang");
    option.setName("Name");
    option.setOptionValues(new ArrayList<>());
    option.setReadOnly(true);
    option.setType("Type");
    option.setVariant(true);

    ReadableProductOptionSet readableProductOptionSet = new ReadableProductOptionSet();
    readableProductOptionSet.setCode("Code");
    readableProductOptionSet.setId(1L);
    readableProductOptionSet.setOption(option);
    readableProductOptionSet.setProductTypes(new ArrayList<>());
    readableProductOptionSet.setReadOnly(true);
    readableProductOptionSet.setValues(new ArrayList<>());
    when(productOptionSetFacade.get(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableProductOptionSet);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/api/v1/private/product/property/set/{id}", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPropertySetApi)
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
   * Test {@link ProductPropertySetApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string {@code []}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPropertySetApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductOptionSet ProductPropertySetApi.get(Long, MerchantStore, Language)"
  })
  public void testGet_thenContentStringLeftSquareBracketRightSquareBracket() throws Exception {
    // Arrange
    ReadableProductOption option = new ReadableProductOption();
    option.setCode("Code");
    option.setId(1L);
    option.setLang("Lang");
    option.setName("Name");
    option.setOptionValues(new ArrayList<>());
    option.setReadOnly(true);
    option.setType("Type");
    option.setVariant(true);

    ReadableProductOptionSet readableProductOptionSet = new ReadableProductOptionSet();
    readableProductOptionSet.setCode("Code");
    readableProductOptionSet.setId(1L);
    readableProductOptionSet.setOption(option);
    readableProductOptionSet.setProductTypes(new ArrayList<>());
    readableProductOptionSet.setReadOnly(true);
    readableProductOptionSet.setValues(new ArrayList<>());
    when(productOptionSetFacade.list(Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());
    when(productOptionSetFacade.get(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableProductOptionSet);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/property/set/{id}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPropertySetApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link ProductPropertySetApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPropertySetApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductOptionSet ProductPropertySetApi.get(Long, MerchantStore, Language)"
  })
  public void testGet_whenOne_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableProductOption option = new ReadableProductOption();
    option.setCode("Code");
    option.setId(1L);
    option.setLang("Lang");
    option.setName("Name");
    option.setOptionValues(new ArrayList<>());
    option.setReadOnly(true);
    option.setType("Type");
    option.setVariant(true);

    ReadableProductOptionSet readableProductOptionSet = new ReadableProductOptionSet();
    readableProductOptionSet.setCode("Code");
    readableProductOptionSet.setId(1L);
    readableProductOptionSet.setOption(option);
    readableProductOptionSet.setProductTypes(new ArrayList<>());
    readableProductOptionSet.setReadOnly(true);
    readableProductOptionSet.setValues(new ArrayList<>());
    when(productOptionSetFacade.get(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableProductOptionSet);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/property/set/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPropertySetApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"readOnly\":true,\"option\":{\"id\":1,\"code\":\"Code\",\"type\":\"Type\",\"readOnly\":true,"
                        + "\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,\"optionValues\":[]},\"values\":[],\"productTypes\":[]}"));
  }

  /**
   * Test {@link ProductPropertySetApi#update(PersistableProductOptionSet, Long, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPropertySetApi#update(PersistableProductOptionSet, Long,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductPropertySetApi.update(PersistableProductOptionSet, Long, MerchantStore, Language)"
  })
  public void testUpdate_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    doNothing()
        .when(productOptionSetFacade)
        .update(
            Mockito.<Long>any(),
            Mockito.<PersistableProductOptionSet>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableProductOptionSet persistableProductOptionSet = new PersistableProductOptionSet();
    persistableProductOptionSet.setCode("Code");
    persistableProductOptionSet.setId(1L);
    persistableProductOptionSet.setOption(1L);
    persistableProductOptionSet.setOptionValues(new ArrayList<>());
    persistableProductOptionSet.setProductTypes(new ArrayList<>());
    persistableProductOptionSet.setReadOnly(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductOptionSet);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put(
                "/api/v1/private/product/property/set/{id}", "Uri Vars", "Uri Vars")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPropertySetApi)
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
   * Test {@link ProductPropertySetApi#update(PersistableProductOptionSet, Long, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPropertySetApi#update(PersistableProductOptionSet, Long,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductPropertySetApi.update(PersistableProductOptionSet, Long, MerchantStore, Language)"
  })
  public void testUpdate_whenOne_thenStatusIsOk() throws Exception {
    // Arrange
    doNothing()
        .when(productOptionSetFacade)
        .update(
            Mockito.<Long>any(),
            Mockito.<PersistableProductOptionSet>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableProductOptionSet persistableProductOptionSet = new PersistableProductOptionSet();
    persistableProductOptionSet.setCode("Code");
    persistableProductOptionSet.setId(1L);
    persistableProductOptionSet.setOption(1L);
    persistableProductOptionSet.setOptionValues(new ArrayList<>());
    persistableProductOptionSet.setProductTypes(new ArrayList<>());
    persistableProductOptionSet.setReadOnly(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductOptionSet);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/product/property/set/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPropertySetApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductPropertySetApi#delete(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPropertySetApi#delete(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductPropertySetApi.delete(Long, MerchantStore, Language)"})
  public void testDelete_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    doNothing()
        .when(productOptionSetFacade)
        .delete(Mockito.<Long>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete(
            "/api/v1/private/product/property/set/{id}", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPropertySetApi)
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
   * Test {@link ProductPropertySetApi#delete(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPropertySetApi#delete(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductPropertySetApi.delete(Long, MerchantStore, Language)"})
  public void testDelete_whenOne_thenStatusIsOk() throws Exception {
    // Arrange
    doNothing()
        .when(productOptionSetFacade)
        .delete(Mockito.<Long>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/product/property/set/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPropertySetApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductPropertySetApi#list(MerchantStore, Language, String)}.
   *
   * <ul>
   *   <li>Given {@link ProductOptionSetFacade} {@link ProductOptionSetFacade#list(MerchantStore,
   *       Language, String)} return {@link ArrayList#ArrayList()}.
   *   <li>When empty string.
   * </ul>
   *
   * <p>Method under test: {@link ProductPropertySetApi#list(MerchantStore, Language, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductPropertySetApi.list(MerchantStore, Language, String)"})
  public void testList_givenProductOptionSetFacadeListReturnArrayList_whenEmptyString()
      throws Exception {
    // Arrange
    when(productOptionSetFacade.list(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<String>any()))
        .thenReturn(new ArrayList<>());
    when(productOptionSetFacade.list(Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/property/set").param("productType", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPropertySetApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link ProductPropertySetApi#list(MerchantStore, Language, String)}.
   *
   * <ul>
   *   <li>Given {@link ProductOptionSetFacade} {@link ProductOptionSetFacade#list(MerchantStore,
   *       Language, String)} return {@link ArrayList#ArrayList()}.
   *   <li>When {@code foo}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPropertySetApi#list(MerchantStore, Language, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductPropertySetApi.list(MerchantStore, Language, String)"})
  public void testList_givenProductOptionSetFacadeListReturnArrayList_whenFoo() throws Exception {
    // Arrange
    when(productOptionSetFacade.list(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<String>any()))
        .thenReturn(new ArrayList<>());
    when(productOptionSetFacade.list(Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/property/set")
            .param("productType", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPropertySetApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link ProductPropertySetApi#list(MerchantStore, Language, String)}.
   *
   * <ul>
   *   <li>When {@link MockMvcRequestBuilders#get(String, Object[])} {@code
   *       /api/v1/private/product/property/set}.
   * </ul>
   *
   * <p>Method under test: {@link ProductPropertySetApi#list(MerchantStore, Language, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductPropertySetApi.list(MerchantStore, Language, String)"})
  public void testList_whenGetApiV1PrivateProductPropertySet() throws Exception {
    // Arrange
    when(productOptionSetFacade.list(Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/property/set");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPropertySetApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }
}
