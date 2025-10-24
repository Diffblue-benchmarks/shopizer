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
import com.salesmanager.shop.model.tax.PersistableTaxRate;
import com.salesmanager.shop.model.tax.ReadableTaxClass;
import com.salesmanager.shop.model.tax.ReadableTaxRate;
import com.salesmanager.shop.model.tax.ReadableTaxRateDescription;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.tax.facade.TaxFacade;
import java.math.BigDecimal;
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
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      TaxRatesApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class TaxRatesApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private TaxFacade taxFacade;

  @Autowired private TaxRatesApi taxRatesApi;

  /**
   * Test {@link TaxRatesApi#create(MerchantStore, Language, PersistableTaxRate)}.
   *
   * <p>Method under test: {@link TaxRatesApi#create(MerchantStore, Language, PersistableTaxRate)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Entity TaxRatesApi.create(MerchantStore, Language, PersistableTaxRate)"})
  public void testCreate() throws Exception {
    // Arrange
    when(taxFacade.createTaxRate(
            Mockito.<PersistableTaxRate>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(new Entity());

    PersistableTaxRate persistableTaxRate = new PersistableTaxRate();
    persistableTaxRate.setCode("Code");
    persistableTaxRate.setCountry("GB");
    persistableTaxRate.setDescriptions(new ArrayList<>());
    persistableTaxRate.setId(1L);
    persistableTaxRate.setPriority(1);
    persistableTaxRate.setRate(new BigDecimal("2.3"));
    persistableTaxRate.setStore("Store");
    persistableTaxRate.setTaxClass("Tax Class");
    persistableTaxRate.setZone("Zone");
    String content = new ObjectMapper().writeValueAsString(persistableTaxRate);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/tax/rate")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(taxRatesApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"id\":0}"));
  }

  /**
   * Test {@link TaxRatesApi#exists(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link TaxRatesApi#exists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity TaxRatesApi.exists(String, MerchantStore, Language)"
  })
  public void testExists() throws Exception {
    // Arrange
    when(taxFacade.existsTaxRate(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/tax/rate/unique").param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(taxRatesApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link TaxRatesApi#update(MerchantStore, Long, Language, PersistableTaxRate)}.
   *
   * <p>Method under test: {@link TaxRatesApi#update(MerchantStore, Long, Language,
   * PersistableTaxRate)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void TaxRatesApi.update(MerchantStore, Long, Language, PersistableTaxRate)"})
  public void testUpdate() throws Exception {
    // Arrange
    doNothing()
        .when(taxFacade)
        .updateTaxRate(
            Mockito.<Long>any(),
            Mockito.<PersistableTaxRate>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableTaxRate persistableTaxRate = new PersistableTaxRate();
    persistableTaxRate.setCode("Code");
    persistableTaxRate.setCountry("GB");
    persistableTaxRate.setDescriptions(new ArrayList<>());
    persistableTaxRate.setId(1L);
    persistableTaxRate.setPriority(1);
    persistableTaxRate.setRate(new BigDecimal("2.3"));
    persistableTaxRate.setStore("Store");
    persistableTaxRate.setTaxClass("Tax Class");
    persistableTaxRate.setZone("Zone");
    String content = new ObjectMapper().writeValueAsString(persistableTaxRate);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/tax/rate/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(taxRatesApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link TaxRatesApi#list(int, int, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link TaxRatesApi#list(int, int, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableEntityList TaxRatesApi.list(int, int, MerchantStore, Language)"})
  public void testList() throws Exception {
    // Arrange
    ReadableEntityList<ReadableTaxRate> readableEntityList = new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(taxFacade.taxRates(Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableEntityList);
    MockHttpServletRequestBuilder getResult =
        MockMvcRequestBuilders.get("/api/v1/private/tax/rates");
    MockHttpServletRequestBuilder paramResult = getResult.param("count", String.valueOf(1));
    MockHttpServletRequestBuilder requestBuilder = paramResult.param("page", String.valueOf(1));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(taxRatesApi)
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
   * Test {@link TaxRatesApi#get(MerchantStore, Long, Language)}.
   *
   * <p>Method under test: {@link TaxRatesApi#get(MerchantStore, Long, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableTaxRate TaxRatesApi.get(MerchantStore, Long, Language)"})
  public void testGet() throws Exception {
    // Arrange
    ReadableTaxRate readableTaxRate = new ReadableTaxRate();
    readableTaxRate.setCode("Code");
    readableTaxRate.setCountry("GB");
    readableTaxRate.setDescription(new ReadableTaxRateDescription());
    readableTaxRate.setId(1L);
    readableTaxRate.setPriority(1);
    readableTaxRate.setRate("Rate");
    readableTaxRate.setStore("Store");
    readableTaxRate.setTaxClass(new ReadableTaxClass());
    readableTaxRate.setZone("Zone");
    when(taxFacade.taxRate(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableTaxRate);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/tax/rate/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(taxRatesApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"priority\":1,\"code\":\"Code\",\"rate\":\"Rate\",\"store\":\"Store\",\"zone\":\"Zone\",\"country\":\"GB\",\"description"
                        + "\":{\"id\":0,\"language\":null,\"name\":null,\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights"
                        + "\":null,\"metaDescription\":null,\"title\":null},\"taxClass\":{\"id\":0,\"code\":null,\"name\":null,\"store\":null}"
                        + "}"));
  }

  /**
   * Test {@link TaxRatesApi#delete(Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link TaxRatesApi#delete(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void TaxRatesApi.delete(Long, MerchantStore, Language)"})
  public void testDelete() throws Exception {
    // Arrange
    doNothing()
        .when(taxFacade)
        .deleteTaxRate(Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/tax/rate/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(taxRatesApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }
}
