package com.salesmanager.shop.store.api.v2.product;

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
import com.salesmanager.shop.model.catalog.product.PersistableProductPrice;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOption;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOptionValue;
import com.salesmanager.shop.model.catalog.product.product.PersistableProductInventory;
import com.salesmanager.shop.model.catalog.product.product.variant.PersistableProductVariant;
import com.salesmanager.shop.model.catalog.product.product.variant.ReadableProductVariant;
import com.salesmanager.shop.model.catalog.product.variation.ReadableProductVariation;
import com.salesmanager.shop.model.entity.ReadableEntityList;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.api.exception.UnauthorizedException;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.product.facade.ProductVariantFacade;
import com.salesmanager.shop.store.controller.user.facade.UserFacade;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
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
      ProductVariantApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductVariantApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private ProductVariantApi productVariantApi;

  @MockBean private ProductVariantFacade productVariantFacade;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private UserFacade userFacade;

  /**
   * Test {@link ProductVariantApi#create(PersistableProductVariant, Long, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantFacade} {@link
   *       ProductVariantFacade#create(PersistableProductVariant, Long, MerchantStore, Language)}
   *       return one.
   *   <li>Then status {@link StatusResultMatchers#isCreated()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#create(PersistableProductVariant, Long,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductVariantApi.create(PersistableProductVariant, Long, MerchantStore, Language)"
  })
  public void testCreate_givenProductVariantFacadeCreateReturnOne_thenStatusIsCreated()
      throws Exception {
    // Arrange
    when(productVariantFacade.create(
            Mockito.<PersistableProductVariant>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    PersistableProductVariant persistableProductVariant = new PersistableProductVariant();
    persistableProductVariant.setAvailable(true);
    persistableProductVariant.setCreationDate("2020-03-01");
    persistableProductVariant.setDateAvailable("2020-03-01");
    persistableProductVariant.setDefaultSelection(true);
    persistableProductVariant.setId(1L);
    persistableProductVariant.setInventory(inventory);
    persistableProductVariant.setProductId(1L);
    persistableProductVariant.setProductShipeable(true);
    persistableProductVariant.setSku("Sku");
    persistableProductVariant.setSortOrder(1);
    persistableProductVariant.setStore("Store");
    persistableProductVariant.setVariation(1L);
    persistableProductVariant.setVariationCode("Variation Code");
    persistableProductVariant.setVariationValue(42L);
    persistableProductVariant.setVariationValueCode("42");
    persistableProductVariant.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductVariant);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v2/private/product/{productId}/variant", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"id\":1}"));
  }

  /**
   * Test {@link ProductVariantApi#create(PersistableProductVariant, Long, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantFacade} {@link
   *       ProductVariantFacade#create(PersistableProductVariant, Long, MerchantStore, Language)}
   *       throw {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#create(PersistableProductVariant, Long,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductVariantApi.create(PersistableProductVariant, Long, MerchantStore, Language)"
  })
  public void testCreate_givenProductVariantFacadeCreateThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(productVariantFacade.create(
            Mockito.<PersistableProductVariant>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    PersistableProductVariant persistableProductVariant = new PersistableProductVariant();
    persistableProductVariant.setAvailable(true);
    persistableProductVariant.setCreationDate("2020-03-01");
    persistableProductVariant.setDateAvailable("2020-03-01");
    persistableProductVariant.setDefaultSelection(true);
    persistableProductVariant.setId(1L);
    persistableProductVariant.setInventory(inventory);
    persistableProductVariant.setProductId(1L);
    persistableProductVariant.setProductShipeable(true);
    persistableProductVariant.setSku("Sku");
    persistableProductVariant.setSortOrder(1);
    persistableProductVariant.setStore("Store");
    persistableProductVariant.setVariation(1L);
    persistableProductVariant.setVariationCode("Variation Code");
    persistableProductVariant.setVariationValue(42L);
    persistableProductVariant.setVariationValueCode("42");
    persistableProductVariant.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductVariant);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v2/private/product/{productId}/variant", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#create(PersistableProductVariant, Long, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#create(PersistableProductVariant, Long,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductVariantApi.create(PersistableProductVariant, Long, MerchantStore, Language)"
  })
  public void testCreate_givenProductVariantFacade_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    PersistableProductVariant persistableProductVariant = new PersistableProductVariant();
    persistableProductVariant.setAvailable(true);
    persistableProductVariant.setCreationDate("2020-03-01");
    persistableProductVariant.setDateAvailable("2020-03-01");
    persistableProductVariant.setDefaultSelection(true);
    persistableProductVariant.setId(1L);
    persistableProductVariant.setInventory(inventory);
    persistableProductVariant.setProductId(1L);
    persistableProductVariant.setProductShipeable(true);
    persistableProductVariant.setSku("Sku");
    persistableProductVariant.setSortOrder(1);
    persistableProductVariant.setStore("Store");
    persistableProductVariant.setVariation(1L);
    persistableProductVariant.setVariationCode("Variation Code");
    persistableProductVariant.setVariationValue(42L);
    persistableProductVariant.setVariationValueCode("42");
    persistableProductVariant.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductVariant);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v2/private/product/{productId}/variant", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#create(PersistableProductVariant, Long, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#create(PersistableProductVariant, Long,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductVariantApi.create(PersistableProductVariant, Long, MerchantStore, Language)"
  })
  public void testCreate_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    when(productVariantFacade.create(
            Mockito.<PersistableProductVariant>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    PersistableProductVariant persistableProductVariant = new PersistableProductVariant();
    persistableProductVariant.setAvailable(true);
    persistableProductVariant.setCreationDate("2020-03-01");
    persistableProductVariant.setDateAvailable("2020-03-01");
    persistableProductVariant.setDefaultSelection(true);
    persistableProductVariant.setId(1L);
    persistableProductVariant.setInventory(inventory);
    persistableProductVariant.setProductId(1L);
    persistableProductVariant.setProductShipeable(true);
    persistableProductVariant.setSku("Sku");
    persistableProductVariant.setSortOrder(1);
    persistableProductVariant.setStore("Store");
    persistableProductVariant.setVariation(1L);
    persistableProductVariant.setVariationCode("Variation Code");
    persistableProductVariant.setVariationValue(42L);
    persistableProductVariant.setVariationValueCode("42");
    persistableProductVariant.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductVariant);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v2/private/product/{productId}/variant", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#create(PersistableProductVariant, Long, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#create(PersistableProductVariant, Long,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductVariantApi.create(PersistableProductVariant, Long, MerchantStore, Language)"
  })
  public void testCreate_givenUserFacadeAuthorizedGroupThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(productVariantFacade.create(
            Mockito.<PersistableProductVariant>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    PersistableProductVariant persistableProductVariant = new PersistableProductVariant();
    persistableProductVariant.setAvailable(true);
    persistableProductVariant.setCreationDate("2020-03-01");
    persistableProductVariant.setDateAvailable("2020-03-01");
    persistableProductVariant.setDefaultSelection(true);
    persistableProductVariant.setId(1L);
    persistableProductVariant.setInventory(inventory);
    persistableProductVariant.setProductId(1L);
    persistableProductVariant.setProductShipeable(true);
    persistableProductVariant.setSku("Sku");
    persistableProductVariant.setSortOrder(1);
    persistableProductVariant.setStore("Store");
    persistableProductVariant.setVariation(1L);
    persistableProductVariant.setVariationCode("Variation Code");
    persistableProductVariant.setVariationValue(42L);
    persistableProductVariant.setVariationValueCode("42");
    persistableProductVariant.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductVariant);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v2/private/product/{productId}/variant", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#update(Long, Long, PersistableProductVariant, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantFacade} {@link ProductVariantFacade#update(Long,
   *       PersistableProductVariant, Long, MerchantStore, Language)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#update(Long, Long, PersistableProductVariant,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantApi.update(Long, Long, PersistableProductVariant, MerchantStore, Language)"
  })
  public void testUpdate_givenProductVariantFacadeUpdateDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(productVariantFacade)
        .update(
            Mockito.<Long>any(),
            Mockito.<PersistableProductVariant>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    PersistableProductVariant persistableProductVariant = new PersistableProductVariant();
    persistableProductVariant.setAvailable(true);
    persistableProductVariant.setCreationDate("2020-03-01");
    persistableProductVariant.setDateAvailable("2020-03-01");
    persistableProductVariant.setDefaultSelection(true);
    persistableProductVariant.setId(1L);
    persistableProductVariant.setInventory(inventory);
    persistableProductVariant.setProductId(1L);
    persistableProductVariant.setProductShipeable(true);
    persistableProductVariant.setSku("Sku");
    persistableProductVariant.setSortOrder(1);
    persistableProductVariant.setStore("Store");
    persistableProductVariant.setVariation(1L);
    persistableProductVariant.setVariationCode("Variation Code");
    persistableProductVariant.setVariationValue(42L);
    persistableProductVariant.setVariationValueCode("42");
    persistableProductVariant.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductVariant);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v2/private/product/{id}/variant/{variantId}", 1L, 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductVariantApi#update(Long, Long, PersistableProductVariant, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantFacade} {@link ProductVariantFacade#update(Long,
   *       PersistableProductVariant, Long, MerchantStore, Language)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#update(Long, Long, PersistableProductVariant,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantApi.update(Long, Long, PersistableProductVariant, MerchantStore, Language)"
  })
  public void testUpdate_givenProductVariantFacadeUpdateThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doThrow(new UnauthorizedException())
        .when(productVariantFacade)
        .update(
            Mockito.<Long>any(),
            Mockito.<PersistableProductVariant>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    PersistableProductVariant persistableProductVariant = new PersistableProductVariant();
    persistableProductVariant.setAvailable(true);
    persistableProductVariant.setCreationDate("2020-03-01");
    persistableProductVariant.setDateAvailable("2020-03-01");
    persistableProductVariant.setDefaultSelection(true);
    persistableProductVariant.setId(1L);
    persistableProductVariant.setInventory(inventory);
    persistableProductVariant.setProductId(1L);
    persistableProductVariant.setProductShipeable(true);
    persistableProductVariant.setSku("Sku");
    persistableProductVariant.setSortOrder(1);
    persistableProductVariant.setStore("Store");
    persistableProductVariant.setVariation(1L);
    persistableProductVariant.setVariationCode("Variation Code");
    persistableProductVariant.setVariationValue(42L);
    persistableProductVariant.setVariationValueCode("42");
    persistableProductVariant.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductVariant);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v2/private/product/{id}/variant/{variantId}", 1L, 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#update(Long, Long, PersistableProductVariant, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#update(Long, Long, PersistableProductVariant,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantApi.update(Long, Long, PersistableProductVariant, MerchantStore, Language)"
  })
  public void testUpdate_givenProductVariantFacade_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    PersistableProductVariant persistableProductVariant = new PersistableProductVariant();
    persistableProductVariant.setAvailable(true);
    persistableProductVariant.setCreationDate("2020-03-01");
    persistableProductVariant.setDateAvailable("2020-03-01");
    persistableProductVariant.setDefaultSelection(true);
    persistableProductVariant.setId(1L);
    persistableProductVariant.setInventory(inventory);
    persistableProductVariant.setProductId(1L);
    persistableProductVariant.setProductShipeable(true);
    persistableProductVariant.setSku("Sku");
    persistableProductVariant.setSortOrder(1);
    persistableProductVariant.setStore("Store");
    persistableProductVariant.setVariation(1L);
    persistableProductVariant.setVariationCode("Variation Code");
    persistableProductVariant.setVariationValue(42L);
    persistableProductVariant.setVariationValueCode("42");
    persistableProductVariant.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductVariant);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v2/private/product/{id}/variant/{variantId}", 1L, 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#update(Long, Long, PersistableProductVariant, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#update(Long, Long, PersistableProductVariant,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantApi.update(Long, Long, PersistableProductVariant, MerchantStore, Language)"
  })
  public void testUpdate_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    doNothing()
        .when(productVariantFacade)
        .update(
            Mockito.<Long>any(),
            Mockito.<PersistableProductVariant>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    PersistableProductVariant persistableProductVariant = new PersistableProductVariant();
    persistableProductVariant.setAvailable(true);
    persistableProductVariant.setCreationDate("2020-03-01");
    persistableProductVariant.setDateAvailable("2020-03-01");
    persistableProductVariant.setDefaultSelection(true);
    persistableProductVariant.setId(1L);
    persistableProductVariant.setInventory(inventory);
    persistableProductVariant.setProductId(1L);
    persistableProductVariant.setProductShipeable(true);
    persistableProductVariant.setSku("Sku");
    persistableProductVariant.setSortOrder(1);
    persistableProductVariant.setStore("Store");
    persistableProductVariant.setVariation(1L);
    persistableProductVariant.setVariationCode("Variation Code");
    persistableProductVariant.setVariationValue(42L);
    persistableProductVariant.setVariationValueCode("42");
    persistableProductVariant.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductVariant);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v2/private/product/{id}/variant/{variantId}", 1L, 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#update(Long, Long, PersistableProductVariant, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#update(Long, Long, PersistableProductVariant,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariantApi.update(Long, Long, PersistableProductVariant, MerchantStore, Language)"
  })
  public void testUpdate_givenUserFacadeAuthorizedGroupThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doNothing()
        .when(productVariantFacade)
        .update(
            Mockito.<Long>any(),
            Mockito.<PersistableProductVariant>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    PersistableProductVariant persistableProductVariant = new PersistableProductVariant();
    persistableProductVariant.setAvailable(true);
    persistableProductVariant.setCreationDate("2020-03-01");
    persistableProductVariant.setDateAvailable("2020-03-01");
    persistableProductVariant.setDefaultSelection(true);
    persistableProductVariant.setId(1L);
    persistableProductVariant.setInventory(inventory);
    persistableProductVariant.setProductId(1L);
    persistableProductVariant.setProductShipeable(true);
    persistableProductVariant.setSku("Sku");
    persistableProductVariant.setSortOrder(1);
    persistableProductVariant.setStore("Store");
    persistableProductVariant.setVariation(1L);
    persistableProductVariant.setVariationCode("Variation Code");
    persistableProductVariant.setVariationValue(42L);
    persistableProductVariant.setVariationValueCode("42");
    persistableProductVariant.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductVariant);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v2/private/product/{id}/variant/{variantId}", 1L, 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#exists(Long, String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantFacade} {@link ProductVariantFacade#exists(String,
   *       MerchantStore, Long, Language)} return {@code true}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#exists(Long, String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ProductVariantApi.exists(Long, String, MerchantStore, Language)"
  })
  public void testExists_givenProductVariantFacadeExistsReturnTrue_thenStatusIsOk()
      throws Exception {
    // Arrange
    when(productVariantFacade.exists(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Long>any(),
            Mockito.<Language>any()))
        .thenReturn(true);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}/variant/{sku}/unique", 1L, "Sku");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link ProductVariantApi#exists(Long, String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantFacade} {@link ProductVariantFacade#exists(String,
   *       MerchantStore, Long, Language)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#exists(Long, String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ProductVariantApi.exists(Long, String, MerchantStore, Language)"
  })
  public void testExists_givenProductVariantFacadeExistsThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(productVariantFacade.exists(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Long>any(),
            Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}/variant/{sku}/unique", 1L, "Sku");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#exists(Long, String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#exists(Long, String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ProductVariantApi.exists(Long, String, MerchantStore, Language)"
  })
  public void testExists_givenProductVariantFacade_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}/variant/{sku}/unique", 1L, "Sku");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#exists(Long, String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#exists(Long, String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ProductVariantApi.exists(Long, String, MerchantStore, Language)"
  })
  public void testExists_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    when(productVariantFacade.exists(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Long>any(),
            Mockito.<Language>any()))
        .thenReturn(true);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}/variant/{sku}/unique", 1L, "Sku");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#exists(Long, String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#exists(Long, String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ProductVariantApi.exists(Long, String, MerchantStore, Language)"
  })
  public void testExists_givenUserFacadeAuthorizedGroupThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(productVariantFacade.exists(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Long>any(),
            Mockito.<Language>any()))
        .thenReturn(true);
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}/variant/{sku}/unique", 1L, "Sku");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#get(Long, Long, String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ReadableProductOption} (default constructor) Code is {@code Code}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#get(Long, Long, String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductVariant ProductVariantApi.get(Long, Long, String, MerchantStore, Language)"
  })
  public void testGet_givenReadableProductOptionCodeIsCode_thenStatusIsOk() throws Exception {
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

    ReadableProductOptionValue optionValue = new ReadableProductOptionValue();
    optionValue.setCode("Code");
    optionValue.setDefaultValue(true);
    optionValue.setDescription("The characteristics of someone or something");
    optionValue.setId(1L);
    optionValue.setImage("Image");
    optionValue.setName("Name");
    optionValue.setPrice("Price");
    optionValue.setSortOrder(1);

    ReadableProductVariation variation = new ReadableProductVariation();
    variation.setCode("Code");
    variation.setDate("2020-03-01");
    variation.setDefaultValue(true);
    variation.setId(1L);
    variation.setOption(option);
    variation.setOptionValue(optionValue);
    variation.setSortOrder(1);

    ReadableProductOption option2 = new ReadableProductOption();
    option2.setCode("Code");
    option2.setId(1L);
    option2.setLang("Lang");
    option2.setName("Name");
    option2.setOptionValues(new ArrayList<>());
    option2.setReadOnly(true);
    option2.setType("Type");
    option2.setVariant(true);

    ReadableProductOptionValue optionValue2 = new ReadableProductOptionValue();
    optionValue2.setCode("Code");
    optionValue2.setDefaultValue(true);
    optionValue2.setDescription("The characteristics of someone or something");
    optionValue2.setId(1L);
    optionValue2.setImage("Image");
    optionValue2.setName("Name");
    optionValue2.setPrice("Price");
    optionValue2.setSortOrder(1);

    ReadableProductVariation variationValue = new ReadableProductVariation();
    variationValue.setCode("Code");
    variationValue.setDate("2020-03-01");
    variationValue.setDefaultValue(true);
    variationValue.setId(1L);
    variationValue.setOption(option2);
    variationValue.setOptionValue(optionValue2);
    variationValue.setSortOrder(1);

    ReadableProductVariant readableProductVariant = new ReadableProductVariant();
    readableProductVariant.setAvailable(true);
    readableProductVariant.setCode("Code");
    readableProductVariant.setCreationDate("2020-03-01");
    readableProductVariant.setDateAvailable("2020-03-01");
    readableProductVariant.setDefaultSelection(true);
    readableProductVariant.setId(1L);
    readableProductVariant.setImages(new ArrayList<>());
    readableProductVariant.setInventory(new ArrayList<>());
    readableProductVariant.setProductId(1L);
    readableProductVariant.setProductShipeable(true);
    readableProductVariant.setSku("Sku");
    readableProductVariant.setSortOrder(1);
    readableProductVariant.setStore("Store");
    readableProductVariant.setVariation(variation);
    readableProductVariant.setVariationValue(variationValue);
    readableProductVariant.setVisible(true);
    when(productVariantFacade.get(
            Mockito.<Long>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableProductVariant);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}/variant/{variantId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"productShipeable\":true,\"available\":true,\"visible\":true,\"sortOrder\":1,\"dateAvailable\":\"2020"
                        + "-03-01\",\"creationDate\":\"2020-03-01\",\"store\":\"Store\",\"productId\":1,\"sku\":\"Sku\",\"defaultSelection\":true"
                        + ",\"variation\":{\"id\":1,\"code\":\"Code\",\"date\":\"2020-03-01\",\"sortOrder\":1,\"defaultValue\":true,\"option\":{"
                        + "\"id\":1,\"code\":\"Code\",\"type\":\"Type\",\"readOnly\":true,\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,"
                        + "\"optionValues\":[]},\"optionValue\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\""
                        + ":1,\"image\":\"Image\",\"price\":\"Price\",\"description\":\"The characteristics of someone or something\"}},"
                        + "\"variationValue\":{\"id\":1,\"code\":\"Code\",\"date\":\"2020-03-01\",\"sortOrder\":1,\"defaultValue\":true,\"option"
                        + "\":{\"id\":1,\"code\":\"Code\",\"type\":\"Type\",\"readOnly\":true,\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,"
                        + "\"optionValues\":[]},\"optionValue\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\""
                        + ":1,\"image\":\"Image\",\"price\":\"Price\",\"description\":\"The characteristics of someone or something\"}},\"code"
                        + "\":\"Code\",\"images\":[],\"inventory\":[]}"));
  }

  /**
   * Test {@link ProductVariantApi#get(Long, Long, String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#get(Long, Long, String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductVariant ProductVariantApi.get(Long, Long, String, MerchantStore, Language)"
  })
  public void testGet_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(productVariantFacade.get(
            Mockito.<Long>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}/variant/{variantId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#list(Long, MerchantStore, Language, Integer, Integer)}.
   *
   * <ul>
   *   <li>Given {@link ReadableEntityList} (default constructor) Items is {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#list(Long, MerchantStore, Language, Integer,
   * Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList ProductVariantApi.list(Long, MerchantStore, Language, Integer, Integer)"
  })
  public void testList_givenReadableEntityListItemsIsArrayList_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableEntityList<ReadableProductVariant> readableEntityList = new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(productVariantFacade.list(
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableEntityList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}/variants", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#list(Long, MerchantStore, Language, Integer, Integer)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#list(Long, MerchantStore, Language, Integer,
   * Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList ProductVariantApi.list(Long, MerchantStore, Language, Integer, Integer)"
  })
  public void testList_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(productVariantFacade.list(
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}/variants", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
   * Test {@link ProductVariantApi#delete(Long, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductVariantFacade} {@link ProductVariantFacade#delete(Long, Long,
   *       MerchantStore)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#delete(Long, Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductVariantApi.delete(Long, Long, MerchantStore, Language)"})
  public void testDelete_givenProductVariantFacadeDeleteDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(productVariantFacade)
        .delete(Mockito.<Long>any(), Mockito.<Long>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v2/private/product/{id}/variant/{variantId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductVariantApi#delete(Long, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantApi#delete(Long, Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductVariantApi.delete(Long, Long, MerchantStore, Language)"})
  public void testDelete_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    doThrow(new UnauthorizedException())
        .when(productVariantFacade)
        .delete(Mockito.<Long>any(), Mockito.<Long>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v2/private/product/{id}/variant/{variantId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productVariantApi)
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
