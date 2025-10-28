package com.salesmanager.shop.store.api.v1.product;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.forwardedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.product.PersistableProductPrice;
import com.salesmanager.shop.model.catalog.product.ProductPriceDescription;
import com.salesmanager.shop.model.catalog.product.ReadableProductPrice;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.product.facade.ProductPriceFacade;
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
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      ProductPriceApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductPriceApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private ProductPriceApi productPriceApi;

  @MockBean private ProductPriceFacade productPriceFacade;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ProductPriceApi#save(String, Long, PersistableProductPrice, MerchantStore,
   * Language)} with {@code sku}, {@code inventoryId}, {@code price}, {@code merchantStore}, {@code
   * language}.
   *
   * <p>Method under test: {@link ProductPriceApi#save(String, Long, PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductPriceApi.save(String, Long, PersistableProductPrice, MerchantStore, Language)"
  })
  public void testSaveWithSkuInventoryIdPriceMerchantStoreLanguage() throws Exception {
    // Arrange
    when(productPriceFacade.save(
            Mockito.<PersistableProductPrice>any(), Mockito.<MerchantStore>any()))
        .thenReturn(1L);

    PersistableProductPrice persistableProductPrice = new PersistableProductPrice();
    persistableProductPrice.setCode("Code");
    persistableProductPrice.setDefaultPrice(true);
    persistableProductPrice.setDescriptions(new ArrayList<>());
    persistableProductPrice.setDiscountEndDate("2020-03-01");
    persistableProductPrice.setDiscountStartDate("2020-03-01");
    persistableProductPrice.setDiscounted(true);
    persistableProductPrice.setDiscountedPrice(new BigDecimal("2.3"));
    persistableProductPrice.setId(1L);
    persistableProductPrice.setPrice(new BigDecimal("2.3"));
    persistableProductPrice.setProductAvailabilityId(1L);
    persistableProductPrice.setSku("Sku");

    MockHttpServletRequestBuilder postResult =
        MockMvcRequestBuilders.post(
            "/api/v1/private/product/{sku}/inventory/{inventoryId}/price", "Sku", 1L);

    MockHttpServletRequestBuilder requestBuilder =
        postResult
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableProductPrice));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPriceApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"id\":1}"));
  }

  /**
   * Test {@link ProductPriceApi#save(String, PersistableProductPrice, MerchantStore, Language)}
   * with {@code sku}, {@code price}, {@code merchantStore}, {@code language}.
   *
   * <p>Method under test: {@link ProductPriceApi#save(String, PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductPriceApi.save(String, PersistableProductPrice, MerchantStore, Language)"
  })
  public void testSaveWithSkuPriceMerchantStoreLanguage() throws Exception {
    // Arrange
    when(productPriceFacade.save(
            Mockito.<PersistableProductPrice>any(), Mockito.<MerchantStore>any()))
        .thenReturn(1L);

    PersistableProductPrice persistableProductPrice = new PersistableProductPrice();
    persistableProductPrice.setCode("Code");
    persistableProductPrice.setDefaultPrice(true);
    persistableProductPrice.setDescriptions(new ArrayList<>());
    persistableProductPrice.setDiscountEndDate("2020-03-01");
    persistableProductPrice.setDiscountStartDate("2020-03-01");
    persistableProductPrice.setDiscounted(true);
    persistableProductPrice.setDiscountedPrice(new BigDecimal("2.3"));
    persistableProductPrice.setId(1L);
    persistableProductPrice.setPrice(new BigDecimal("2.3"));
    persistableProductPrice.setProductAvailabilityId(1L);
    persistableProductPrice.setSku("Sku");

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/product/{sku}/price", "Sku")
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableProductPrice));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPriceApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isCreated())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"id\":1}"));
  }

  /**
   * Test {@link ProductPriceApi#edit(String, Long, Long, PersistableProductPrice, MerchantStore,
   * Language)}.
   *
   * <p>Method under test: {@link ProductPriceApi#edit(String, Long, Long, PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductPriceApi.edit(String, Long, Long, PersistableProductPrice, MerchantStore, Language)"
  })
  public void testEdit() throws Exception {
    // Arrange
    when(productPriceFacade.save(
            Mockito.<PersistableProductPrice>any(), Mockito.<MerchantStore>any()))
        .thenReturn(1L);

    PersistableProductPrice persistableProductPrice = new PersistableProductPrice();
    persistableProductPrice.setCode("Code");
    persistableProductPrice.setDefaultPrice(true);
    persistableProductPrice.setDescriptions(new ArrayList<>());
    persistableProductPrice.setDiscountEndDate("2020-03-01");
    persistableProductPrice.setDiscountStartDate("2020-03-01");
    persistableProductPrice.setDiscounted(true);
    persistableProductPrice.setDiscountedPrice(new BigDecimal("2.3"));
    persistableProductPrice.setId(1L);
    persistableProductPrice.setPrice(new BigDecimal("2.3"));
    persistableProductPrice.setProductAvailabilityId(1L);
    persistableProductPrice.setSku("Sku");

    MockHttpServletRequestBuilder putResult =
        MockMvcRequestBuilders.put(
            "/api/v1/private/product/{sku}/inventory/{inventoryId}/price/{priceId}", "Sku", 1L, 1L);

    MockHttpServletRequestBuilder requestBuilder =
        putResult
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableProductPrice));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPriceApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk());
  }

  /**
   * Test {@link ProductPriceApi#get(String, Long, PersistableProductPrice, MerchantStore,
   * Language)}.
   *
   * <p>Method under test: {@link ProductPriceApi#get(String, Long, PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductPrice ProductPriceApi.get(String, Long, PersistableProductPrice, MerchantStore, Language)"
  })
  public void testGet() throws Exception {
    // Arrange
    ProductPriceDescription description = new ProductPriceDescription();
    description.setDescription("The characteristics of someone or something");
    description.setFriendlyUrl("https://example.org/example");
    description.setHighlights("Highlights");
    description.setId(1L);
    description.setKeyWords("Key Words");
    description.setLanguage("en");
    description.setMetaDescription("Meta Description");
    description.setName("Name");
    description.setPriceAppender("Price Appender");
    description.setTitle("Dr");

    ReadableProductPrice readableProductPrice = new ReadableProductPrice();
    readableProductPrice.setDefaultPrice(true);
    readableProductPrice.setDescription(description);
    readableProductPrice.setDiscounted(true);
    readableProductPrice.setFinalPrice("Final Price");
    readableProductPrice.setId(1L);
    readableProductPrice.setOriginalPrice("Original Price");
    when(productPriceFacade.get(
            Mockito.<String>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableProductPrice);

    PersistableProductPrice persistableProductPrice = new PersistableProductPrice();
    persistableProductPrice.setCode("Code");
    persistableProductPrice.setDefaultPrice(true);
    persistableProductPrice.setDescriptions(new ArrayList<>());
    persistableProductPrice.setDiscountEndDate("2020-03-01");
    persistableProductPrice.setDiscountStartDate("2020-03-01");
    persistableProductPrice.setDiscounted(true);
    persistableProductPrice.setDiscountedPrice(new BigDecimal("2.3"));
    persistableProductPrice.setId(1L);
    persistableProductPrice.setPrice(new BigDecimal("2.3"));
    persistableProductPrice.setProductAvailabilityId(1L);
    persistableProductPrice.setSku("Sku");

    MockHttpServletRequestBuilder getResult =
        MockMvcRequestBuilders.get("/api/v1/private/product/{sku}/price/{priceId}", "Sku", 1L);

    MockHttpServletRequestBuilder requestBuilder =
        getResult
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableProductPrice));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPriceApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(model().size(3))
        .andExpect(model().attributeExists("language", "merchantStore", "readableProductPrice"))
        .andExpect(view().name("api/v1/private/product/Sku/price/1"))
        .andExpect(forwardedUrl("api/v1/private/product/Sku/price/1"));
  }

  /**
   * Test {@link ProductPriceApi#list(String, Long, MerchantStore, Language)} with {@code sku},
   * {@code inventoryId}, {@code merchantStore}, {@code language}.
   *
   * <p>Method under test: {@link ProductPriceApi#list(String, Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductPriceApi.list(String, Long, MerchantStore, Language)"})
  public void testListWithSkuInventoryIdMerchantStoreLanguage() throws Exception {
    // Arrange
    when(productPriceFacade.list(
            Mockito.<String>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/api/v1/private/product/{sku}/inventory/{inventoryId}/price", "Sku", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPriceApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(model().size(3))
        .andExpect(model().attributeExists("language", "merchantStore", "readableProductPriceList"))
        .andExpect(view().name("api/v1/private/product/Sku/inventory/1/price"))
        .andExpect(forwardedUrl("api/v1/private/product/Sku/inventory/1/price"));
  }

  /**
   * Test {@link ProductPriceApi#list(String, MerchantStore, Language)} with {@code sku}, {@code
   * merchantStore}, {@code language}.
   *
   * <p>Method under test: {@link ProductPriceApi#list(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductPriceApi.list(String, MerchantStore, Language)"})
  public void testListWithSkuMerchantStoreLanguage() throws Exception {
    // Arrange
    when(productPriceFacade.list(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/{sku}/prices", "Sku");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPriceApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(model().size(3))
        .andExpect(model().attributeExists("language", "merchantStore", "readableProductPriceList"))
        .andExpect(view().name("api/v1/private/product/Sku/prices"))
        .andExpect(forwardedUrl("api/v1/private/product/Sku/prices"));
  }

  /**
   * Test {@link ProductPriceApi#delete(String, Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductPriceApi#delete(String, Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductPriceApi.delete(String, Long, MerchantStore, Language)"})
  public void testDelete() throws Exception {
    // Arrange
    doNothing()
        .when(productPriceFacade)
        .delete(Mockito.<Long>any(), Mockito.<String>any(), Mockito.<MerchantStore>any());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/product/{sku}/price/{priceId}", "Sku", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productPriceApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk());
  }
}
