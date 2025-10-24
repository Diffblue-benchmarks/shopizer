package com.salesmanager.shop.store.api.v1.tax;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.entity.Entity;
import com.salesmanager.shop.model.entity.ReadableEntityList;
import com.salesmanager.shop.model.tax.PersistableTaxClass;
import com.salesmanager.shop.model.tax.ReadableTaxClass;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.tax.facade.TaxFacade;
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
      TaxClassApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class TaxClassApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @Autowired private TaxClassApi taxClassApi;

  @MockBean private TaxFacade taxFacade;

  /**
   * Test {@link TaxClassApi#create(MerchantStore, Language, PersistableTaxClass)}.
   *
   * <p>Method under test: {@link TaxClassApi#create(MerchantStore, Language, PersistableTaxClass)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Entity TaxClassApi.create(MerchantStore, Language, PersistableTaxClass)"})
  public void testCreate() throws Exception {
    // Arrange
    when(taxFacade.createTaxClass(
            Mockito.<PersistableTaxClass>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(new Entity());

    PersistableTaxClass persistableTaxClass = new PersistableTaxClass();
    persistableTaxClass.setCode("Code");
    persistableTaxClass.setId(1L);
    persistableTaxClass.setName("Name");
    persistableTaxClass.setStore("Store");
    String content = new ObjectMapper().writeValueAsString(persistableTaxClass);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/tax/class")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(taxClassApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"id\":0}"));
  }

  /**
   * Test {@link TaxClassApi#exists(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link TaxFacade} {@link TaxFacade#taxClass(String, MerchantStore, Language)}
   *       return {@link ReadableTaxClass} (default constructor).
   *   <li>Then status four hundred six.
   * </ul>
   *
   * <p>Method under test: {@link TaxClassApi#exists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity TaxClassApi.exists(String, MerchantStore, Language)"
  })
  public void testExists_givenTaxFacadeTaxClassReturnReadableTaxClass_thenStatusFourHundredSix()
      throws Exception {
    // Arrange
    when(taxFacade.taxClass(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(new ReadableTaxClass());
    when(taxFacade.existsTaxClass(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(true);
    MockHttpServletRequestBuilder getResult =
        MockMvcRequestBuilders.get("/api/v1/private/tax/class/unique");
    getResult.accept("https://example.org/example");
    MockHttpServletRequestBuilder requestBuilder = getResult.param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(taxClassApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(406));
  }

  /**
   * Test {@link TaxClassApi#exists(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When {@link MockMvcRequestBuilders#get(String, Object[])} {@code
   *       /api/v1/private/tax/class/unique}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link TaxClassApi#exists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity TaxClassApi.exists(String, MerchantStore, Language)"
  })
  public void testExists_whenGetApiV1PrivateTaxClassUnique_thenStatusIsOk() throws Exception {
    // Arrange
    when(taxFacade.existsTaxClass(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/tax/class/unique").param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(taxClassApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link TaxClassApi#update(MerchantStore, Long, Language, PersistableTaxClass)}.
   *
   * <p>Method under test: {@link TaxClassApi#update(MerchantStore, Long, Language,
   * PersistableTaxClass)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void TaxClassApi.update(MerchantStore, Long, Language, PersistableTaxClass)"})
  public void testUpdate() throws Exception {
    // Arrange
    doNothing()
        .when(taxFacade)
        .updateTaxClass(
            Mockito.<Long>any(),
            Mockito.<PersistableTaxClass>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableTaxClass persistableTaxClass = new PersistableTaxClass();
    persistableTaxClass.setCode("Code");
    persistableTaxClass.setId(1L);
    persistableTaxClass.setName("Name");
    persistableTaxClass.setStore("Store");
    String content = new ObjectMapper().writeValueAsString(persistableTaxClass);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/tax/class/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(taxClassApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link TaxClassApi#list(int, int, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link TaxClassApi#list(int, int, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableEntityList TaxClassApi.list(int, int, MerchantStore, Language)"})
  public void testList() throws Exception {
    // Arrange
    ReadableEntityList<ReadableTaxClass> readableEntityList = new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(taxFacade.taxClasses(Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableEntityList);
    MockHttpServletRequestBuilder getResult =
        MockMvcRequestBuilders.get("/api/v1/private/tax/class");
    MockHttpServletRequestBuilder paramResult = getResult.param("count", String.valueOf(1));
    MockHttpServletRequestBuilder requestBuilder = paramResult.param("page", String.valueOf(1));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(taxClassApi)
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
   * Test {@link TaxClassApi#get(MerchantStore, String, Language)}.
   *
   * <ul>
   *   <li>Then content string {@code
   *       {"totalPages":3,"number":10,"recordsTotal":1,"recordsFiltered":1,"items":[]}}.
   * </ul>
   *
   * <p>Method under test: {@link TaxClassApi#get(MerchantStore, String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableTaxClass TaxClassApi.get(MerchantStore, String, Language)"})
  public void testGet_thenContentStringTotalPages3Number10RecordsTotal1RecordsFiltered1Items()
      throws Exception {
    // Arrange
    ReadableEntityList<ReadableTaxClass> readableEntityList = new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(taxFacade.taxClasses(Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableEntityList);
    when(taxFacade.taxClass(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(new ReadableTaxClass());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/tax/class/{code}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(taxClassApi)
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
   * Test {@link TaxClassApi#get(MerchantStore, String, Language)}.
   *
   * <ul>
   *   <li>When {@code Code}.
   *   <li>Then content string {@code {"id":0,"code":null,"name":null,"store":null}}.
   * </ul>
   *
   * <p>Method under test: {@link TaxClassApi#get(MerchantStore, String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableTaxClass TaxClassApi.get(MerchantStore, String, Language)"})
  public void testGet_whenCode_thenContentStringId0CodeNullNameNullStoreNull() throws Exception {
    // Arrange
    when(taxFacade.taxClass(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(new ReadableTaxClass());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/tax/class/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(taxClassApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"id\":0,\"code\":null,\"name\":null,\"store\":null}"));
  }

  /**
   * Test {@link TaxClassApi#delete(Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link TaxClassApi#delete(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void TaxClassApi.delete(Long, MerchantStore, Language)"})
  public void testDelete() throws Exception {
    // Arrange
    doNothing()
        .when(taxFacade)
        .deleteTaxClass(Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/tax/class/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(taxClassApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }
}
