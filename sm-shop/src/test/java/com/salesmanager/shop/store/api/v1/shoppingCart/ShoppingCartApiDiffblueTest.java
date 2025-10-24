package com.salesmanager.shop.store.api.v1.shoppingCart;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.anyBoolean;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.business.services.customer.CustomerService;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOption;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOptionValue;
import com.salesmanager.shop.model.catalog.product.product.variant.ReadableProductVariant;
import com.salesmanager.shop.model.catalog.product.variation.ReadableProductVariation;
import com.salesmanager.shop.model.shoppingcart.PersistableShoppingCartItem;
import com.salesmanager.shop.model.shoppingcart.ReadableShoppingCart;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import com.salesmanager.shop.store.controller.customer.facade.CustomerFacade;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.shoppingCart.facade.ShoppingCartFacade;
import com.sun.security.auth.UserPrincipal;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.catalina.connector.Response;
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
import org.springframework.web.multipart.support.DefaultMultipartHttpServletRequest;

@ContextConfiguration(
    classes = {
      ShoppingCartApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ShoppingCartApiDiffblueTest {
  @MockBean private CustomerFacade customerFacade;

  @MockBean
  private com.salesmanager.shop.store.controller.customer.facade.v1.CustomerFacade customerFacade2;

  @MockBean private CustomerService customerService;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @Autowired private ShoppingCartApi shoppingCartApi;

  @MockBean private ShoppingCartFacade shoppingCartFacade;

  @MockBean
  private com.salesmanager.shop.store.controller.shoppingCart.facade.v1.ShoppingCartFacade
      shoppingCartFacade2;

  /**
   * Test {@link ShoppingCartApi#addToCart(Long, PersistableShoppingCartItem, MerchantStore,
   * Language, HttpServletResponse)} with {@code id}, {@code shoppingCartItem}, {@code
   * merchantStore}, {@code language}, {@code response}.
   *
   * <p>Method under test: {@link ShoppingCartApi#addToCart(Long, PersistableShoppingCartItem,
   * MerchantStore, Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ShoppingCartApi.addToCart(Long, PersistableShoppingCartItem, MerchantStore, Language, HttpServletResponse)"
  })
  public void testAddToCartWithIdShoppingCartItemMerchantStoreLanguageResponse() throws Exception {
    // Arrange
    PersistableShoppingCartItem persistableShoppingCartItem = new PersistableShoppingCartItem();
    persistableShoppingCartItem.setAttributes(new ArrayList<>());
    persistableShoppingCartItem.setProduct("Product");
    persistableShoppingCartItem.setPromoCode("Promo Code");
    persistableShoppingCartItem.setQuantity(1);
    String content = new ObjectMapper().writeValueAsString(persistableShoppingCartItem);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/customers/{id}/cart", "Uri Vars", "Uri Vars")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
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
   * Test {@link ShoppingCartApi#addToCart(PersistableShoppingCartItem, MerchantStore, Language)}
   * with {@code shoppingCartItem}, {@code merchantStore}, {@code language}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isCreated()}.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartApi#addToCart(PersistableShoppingCartItem,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ShoppingCartApi.addToCart(PersistableShoppingCartItem, MerchantStore, Language)"
  })
  public void testAddToCartWithShoppingCartItemMerchantStoreLanguage_thenStatusIsCreated()
      throws Exception {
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

    ReadableProductVariant variant = new ReadableProductVariant();
    variant.setAvailable(true);
    variant.setCode("Code");
    variant.setCreationDate("2020-03-01");
    variant.setDateAvailable("2020-03-01");
    variant.setDefaultSelection(true);
    variant.setId(1L);
    variant.setImages(new ArrayList<>());
    variant.setInventory(new ArrayList<>());
    variant.setProductId(1L);
    variant.setProductShipeable(true);
    variant.setSku("Sku");
    variant.setSortOrder(1);
    variant.setStore("Store");
    variant.setVariation(variation);
    variant.setVariationValue(variationValue);
    variant.setVisible(true);

    ReadableShoppingCart readableShoppingCart = new ReadableShoppingCart();
    readableShoppingCart.setCode("Code");
    readableShoppingCart.setCustomer(1L);
    readableShoppingCart.setDisplaySubTotal("Display Sub Total");
    readableShoppingCart.setDisplayTotal("Display Total");
    readableShoppingCart.setId(1L);
    readableShoppingCart.setLanguage("en");
    readableShoppingCart.setOrder(1L);
    readableShoppingCart.setProducts(new ArrayList<>());
    readableShoppingCart.setPromoCode("Promo Code");
    readableShoppingCart.setQuantity(1);
    readableShoppingCart.setSubtotal(new BigDecimal("2.3"));
    readableShoppingCart.setTotal(new BigDecimal("2.3"));
    readableShoppingCart.setTotals(new ArrayList<>());
    readableShoppingCart.setVariant(variant);
    when(shoppingCartFacade.addToCart(
            Mockito.<PersistableShoppingCartItem>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableShoppingCart);

    PersistableShoppingCartItem persistableShoppingCartItem = new PersistableShoppingCartItem();
    persistableShoppingCartItem.setAttributes(new ArrayList<>());
    persistableShoppingCartItem.setProduct("Product");
    persistableShoppingCartItem.setPromoCode("Promo Code");
    persistableShoppingCartItem.setQuantity(1);
    String content = new ObjectMapper().writeValueAsString(persistableShoppingCartItem);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/cart")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"language\":\"en\",\"code\":\"Code\",\"subtotal\":2.3,\"displaySubTotal\":\"Display Sub Total\",\"total\":2"
                        + ".3,\"displayTotal\":\"Display Total\",\"quantity\":1,\"order\":1,\"promoCode\":\"Promo Code\",\"variant\":{\"id\":1,"
                        + "\"productShipeable\":true,\"available\":true,\"visible\":true,\"sortOrder\":1,\"dateAvailable\":\"2020-03-01\","
                        + "\"creationDate\":\"2020-03-01\",\"store\":\"Store\",\"productId\":1,\"sku\":\"Sku\",\"defaultSelection\":true,\"variation"
                        + "\":{\"id\":1,\"code\":\"Code\",\"date\":\"2020-03-01\",\"sortOrder\":1,\"defaultValue\":true,\"option\":{\"id\":1,\"code"
                        + "\":\"Code\",\"type\":\"Type\",\"readOnly\":true,\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,\"optionValues\":[]}"
                        + ",\"optionValue\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\""
                        + ",\"price\":\"Price\",\"description\":\"The characteristics of someone or something\"}},\"variationValue\":{\"id"
                        + "\":1,\"code\":\"Code\",\"date\":\"2020-03-01\",\"sortOrder\":1,\"defaultValue\":true,\"option\":{\"id\":1,\"code\":\"Code"
                        + "\",\"type\":\"Type\",\"readOnly\":true,\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,\"optionValues\":[]},\"optionValue"
                        + "\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\",\"price\":\"Price"
                        + "\",\"description\":\"The characteristics of someone or something\"}},\"code\":\"Code\",\"images\":[],\"inventory"
                        + "\":[]},\"products\":[],\"totals\":[],\"customer\":1}"));
  }

  /**
   * Test {@link ShoppingCartApi#addToCart(PersistableShoppingCartItem, MerchantStore, Language)}
   * with {@code shoppingCartItem}, {@code merchantStore}, {@code language}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartApi#addToCart(PersistableShoppingCartItem,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ShoppingCartApi.addToCart(PersistableShoppingCartItem, MerchantStore, Language)"
  })
  public void testAddToCartWithShoppingCartItemMerchantStoreLanguage_thenStatusIsNotFound()
      throws Exception {
    // Arrange
    when(shoppingCartFacade.addToCart(
            Mockito.<PersistableShoppingCartItem>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    PersistableShoppingCartItem persistableShoppingCartItem = new PersistableShoppingCartItem();
    persistableShoppingCartItem.setAttributes(new ArrayList<>());
    persistableShoppingCartItem.setProduct("Product");
    persistableShoppingCartItem.setPromoCode("Promo Code");
    persistableShoppingCartItem.setQuantity(1);
    String content = new ObjectMapper().writeValueAsString(persistableShoppingCartItem);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/cart")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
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
   * Test {@link ShoppingCartApi#modifyCart(String, String, MerchantStore, Language,
   * HttpServletResponse)} with {@code code}, {@code promo}, {@code merchantStore}, {@code
   * language}, {@code response}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartApi#modifyCart(String, String, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ShoppingCartApi.modifyCart(String, String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testModifyCartWithCodePromoMerchantStoreLanguageResponse_thenStatusFourHundred()
      throws Exception {
    // Arrange
    when(shoppingCartFacade.modifyCart(
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new Exception());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/cart/{code}/promo/{promo}", "Code", "Promo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content().string("{\"errorCode\":\"500\",\"message\":null}"));
  }

  /**
   * Test {@link ShoppingCartApi#modifyCart(String, String, MerchantStore, Language,
   * HttpServletResponse)} with {@code code}, {@code promo}, {@code merchantStore}, {@code
   * language}, {@code response}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isCreated()}.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartApi#modifyCart(String, String, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ShoppingCartApi.modifyCart(String, String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testModifyCartWithCodePromoMerchantStoreLanguageResponse_thenStatusIsCreated()
      throws Exception {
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

    ReadableProductVariant variant = new ReadableProductVariant();
    variant.setAvailable(true);
    variant.setCode("Code");
    variant.setCreationDate("2020-03-01");
    variant.setDateAvailable("2020-03-01");
    variant.setDefaultSelection(true);
    variant.setId(1L);
    variant.setImages(new ArrayList<>());
    variant.setInventory(new ArrayList<>());
    variant.setProductId(1L);
    variant.setProductShipeable(true);
    variant.setSku("Sku");
    variant.setSortOrder(1);
    variant.setStore("Store");
    variant.setVariation(variation);
    variant.setVariationValue(variationValue);
    variant.setVisible(true);

    ReadableShoppingCart readableShoppingCart = new ReadableShoppingCart();
    readableShoppingCart.setCode("Code");
    readableShoppingCart.setCustomer(1L);
    readableShoppingCart.setDisplaySubTotal("Display Sub Total");
    readableShoppingCart.setDisplayTotal("Display Total");
    readableShoppingCart.setId(1L);
    readableShoppingCart.setLanguage("en");
    readableShoppingCart.setOrder(1L);
    readableShoppingCart.setProducts(new ArrayList<>());
    readableShoppingCart.setPromoCode("Promo Code");
    readableShoppingCart.setQuantity(1);
    readableShoppingCart.setSubtotal(new BigDecimal("2.3"));
    readableShoppingCart.setTotal(new BigDecimal("2.3"));
    readableShoppingCart.setTotals(new ArrayList<>());
    readableShoppingCart.setVariant(variant);
    when(shoppingCartFacade.modifyCart(
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableShoppingCart);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/cart/{code}/promo/{promo}", "Code", "Promo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"language\":\"en\",\"code\":\"Code\",\"subtotal\":2.3,\"displaySubTotal\":\"Display Sub Total\",\"total\":2"
                        + ".3,\"displayTotal\":\"Display Total\",\"quantity\":1,\"order\":1,\"promoCode\":\"Promo Code\",\"variant\":{\"id\":1,"
                        + "\"productShipeable\":true,\"available\":true,\"visible\":true,\"sortOrder\":1,\"dateAvailable\":\"2020-03-01\","
                        + "\"creationDate\":\"2020-03-01\",\"store\":\"Store\",\"productId\":1,\"sku\":\"Sku\",\"defaultSelection\":true,\"variation"
                        + "\":{\"id\":1,\"code\":\"Code\",\"date\":\"2020-03-01\",\"sortOrder\":1,\"defaultValue\":true,\"option\":{\"id\":1,\"code"
                        + "\":\"Code\",\"type\":\"Type\",\"readOnly\":true,\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,\"optionValues\":[]}"
                        + ",\"optionValue\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\""
                        + ",\"price\":\"Price\",\"description\":\"The characteristics of someone or something\"}},\"variationValue\":{\"id"
                        + "\":1,\"code\":\"Code\",\"date\":\"2020-03-01\",\"sortOrder\":1,\"defaultValue\":true,\"option\":{\"id\":1,\"code\":\"Code"
                        + "\",\"type\":\"Type\",\"readOnly\":true,\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,\"optionValues\":[]},\"optionValue"
                        + "\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\",\"price\":\"Price"
                        + "\",\"description\":\"The characteristics of someone or something\"}},\"code\":\"Code\",\"images\":[],\"inventory"
                        + "\":[]},\"products\":[],\"totals\":[],\"customer\":1}"));
  }

  /**
   * Test {@link ShoppingCartApi#modifyCart(String, String, MerchantStore, Language,
   * HttpServletResponse)} with {@code code}, {@code promo}, {@code merchantStore}, {@code
   * language}, {@code response}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartApi#modifyCart(String, String, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ShoppingCartApi.modifyCart(String, String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testModifyCartWithCodePromoMerchantStoreLanguageResponse_thenStatusIsNotFound()
      throws Exception {
    // Arrange
    when(shoppingCartFacade.modifyCart(
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/cart/{code}/promo/{promo}", "Code", "Promo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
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
   * Test {@link ShoppingCartApi#modifyCart(String, PersistableShoppingCartItem, MerchantStore,
   * Language, HttpServletResponse)} with {@code code}, {@code shoppingCartItem}, {@code
   * merchantStore}, {@code language}, {@code response}.
   *
   * <p>Method under test: {@link ShoppingCartApi#modifyCart(String, PersistableShoppingCartItem,
   * MerchantStore, Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ShoppingCartApi.modifyCart(String, PersistableShoppingCartItem, MerchantStore, Language, HttpServletResponse)"
  })
  public void testModifyCartWithCodeShoppingCartItemMerchantStoreLanguageResponse()
      throws Exception {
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

    ReadableProductVariant variant = new ReadableProductVariant();
    variant.setAvailable(true);
    variant.setCode("Code");
    variant.setCreationDate("2020-03-01");
    variant.setDateAvailable("2020-03-01");
    variant.setDefaultSelection(true);
    variant.setId(1L);
    variant.setImages(new ArrayList<>());
    variant.setInventory(new ArrayList<>());
    variant.setProductId(1L);
    variant.setProductShipeable(true);
    variant.setSku("Sku");
    variant.setSortOrder(1);
    variant.setStore("Store");
    variant.setVariation(variation);
    variant.setVariationValue(variationValue);
    variant.setVisible(true);

    ReadableShoppingCart readableShoppingCart = new ReadableShoppingCart();
    readableShoppingCart.setCode("Code");
    readableShoppingCart.setCustomer(1L);
    readableShoppingCart.setDisplaySubTotal("Display Sub Total");
    readableShoppingCart.setDisplayTotal("Display Total");
    readableShoppingCart.setId(1L);
    readableShoppingCart.setLanguage("en");
    readableShoppingCart.setOrder(1L);
    readableShoppingCart.setProducts(new ArrayList<>());
    readableShoppingCart.setPromoCode("Promo Code");
    readableShoppingCart.setQuantity(1);
    readableShoppingCart.setSubtotal(new BigDecimal("2.3"));
    readableShoppingCart.setTotal(new BigDecimal("2.3"));
    readableShoppingCart.setTotals(new ArrayList<>());
    readableShoppingCart.setVariant(variant);
    when(shoppingCartFacade.modifyCart(
            Mockito.<String>any(),
            Mockito.<PersistableShoppingCartItem>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableShoppingCart);

    PersistableShoppingCartItem persistableShoppingCartItem = new PersistableShoppingCartItem();
    persistableShoppingCartItem.setAttributes(new ArrayList<>());
    persistableShoppingCartItem.setProduct("Product");
    persistableShoppingCartItem.setPromoCode("Promo Code");
    persistableShoppingCartItem.setQuantity(1);
    String content = new ObjectMapper().writeValueAsString(persistableShoppingCartItem);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/cart/{code}", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"language\":\"en\",\"code\":\"Code\",\"subtotal\":2.3,\"displaySubTotal\":\"Display Sub Total\",\"total\":2"
                        + ".3,\"displayTotal\":\"Display Total\",\"quantity\":1,\"order\":1,\"promoCode\":\"Promo Code\",\"variant\":{\"id\":1,"
                        + "\"productShipeable\":true,\"available\":true,\"visible\":true,\"sortOrder\":1,\"dateAvailable\":\"2020-03-01\","
                        + "\"creationDate\":\"2020-03-01\",\"store\":\"Store\",\"productId\":1,\"sku\":\"Sku\",\"defaultSelection\":true,\"variation"
                        + "\":{\"id\":1,\"code\":\"Code\",\"date\":\"2020-03-01\",\"sortOrder\":1,\"defaultValue\":true,\"option\":{\"id\":1,\"code"
                        + "\":\"Code\",\"type\":\"Type\",\"readOnly\":true,\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,\"optionValues\":[]}"
                        + ",\"optionValue\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\""
                        + ",\"price\":\"Price\",\"description\":\"The characteristics of someone or something\"}},\"variationValue\":{\"id"
                        + "\":1,\"code\":\"Code\",\"date\":\"2020-03-01\",\"sortOrder\":1,\"defaultValue\":true,\"option\":{\"id\":1,\"code\":\"Code"
                        + "\",\"type\":\"Type\",\"readOnly\":true,\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,\"optionValues\":[]},\"optionValue"
                        + "\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\",\"price\":\"Price"
                        + "\",\"description\":\"The characteristics of someone or something\"}},\"code\":\"Code\",\"images\":[],\"inventory"
                        + "\":[]},\"products\":[],\"totals\":[],\"customer\":1}"));
  }

  /**
   * Test {@link ShoppingCartApi#modifyCart(String, PersistableShoppingCartItem, MerchantStore,
   * Language, HttpServletResponse)} with {@code code}, {@code shoppingCartItem}, {@code
   * merchantStore}, {@code language}, {@code response}.
   *
   * <p>Method under test: {@link ShoppingCartApi#modifyCart(String, PersistableShoppingCartItem,
   * MerchantStore, Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ShoppingCartApi.modifyCart(String, PersistableShoppingCartItem, MerchantStore, Language, HttpServletResponse)"
  })
  public void testModifyCartWithCodeShoppingCartItemMerchantStoreLanguageResponse2()
      throws Exception {
    // Arrange
    when(shoppingCartFacade.modifyCart(
            Mockito.<String>any(),
            Mockito.<PersistableShoppingCartItem>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new Exception());

    PersistableShoppingCartItem persistableShoppingCartItem = new PersistableShoppingCartItem();
    persistableShoppingCartItem.setAttributes(new ArrayList<>());
    persistableShoppingCartItem.setProduct("Product");
    persistableShoppingCartItem.setPromoCode("Promo Code");
    persistableShoppingCartItem.setQuantity(1);
    String content = new ObjectMapper().writeValueAsString(persistableShoppingCartItem);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/cart/{code}", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content().string("{\"errorCode\":\"500\",\"message\":null}"));
  }

  /**
   * Test {@link ShoppingCartApi#modifyCart(String, PersistableShoppingCartItem, MerchantStore,
   * Language, HttpServletResponse)} with {@code code}, {@code shoppingCartItem}, {@code
   * merchantStore}, {@code language}, {@code response}.
   *
   * <p>Method under test: {@link ShoppingCartApi#modifyCart(String, PersistableShoppingCartItem,
   * MerchantStore, Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ShoppingCartApi.modifyCart(String, PersistableShoppingCartItem, MerchantStore, Language, HttpServletResponse)"
  })
  public void testModifyCartWithCodeShoppingCartItemMerchantStoreLanguageResponse3()
      throws Exception {
    // Arrange
    when(shoppingCartFacade.modifyCart(
            Mockito.<String>any(),
            Mockito.<PersistableShoppingCartItem>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    PersistableShoppingCartItem persistableShoppingCartItem = new PersistableShoppingCartItem();
    persistableShoppingCartItem.setAttributes(new ArrayList<>());
    persistableShoppingCartItem.setProduct("Product");
    persistableShoppingCartItem.setPromoCode("Promo Code");
    persistableShoppingCartItem.setQuantity(1);
    String content = new ObjectMapper().writeValueAsString(persistableShoppingCartItem);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/cart/{code}", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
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
   * Test {@link ShoppingCartApi#modifyCart(String, PersistableShoppingCartItem[], MerchantStore,
   * Language)} with {@code code}, {@code shoppingCartItems}, {@code merchantStore}, {@code
   * language}.
   *
   * <p>Method under test: {@link ShoppingCartApi#modifyCart(String, PersistableShoppingCartItem[],
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ShoppingCartApi.modifyCart(String, PersistableShoppingCartItem[], MerchantStore, Language)"
  })
  public void testModifyCartWithCodeShoppingCartItemsMerchantStoreLanguage() throws Exception {
    // Arrange
    when(shoppingCartFacade.modifyCartMulti(
            Mockito.<String>any(),
            Mockito.<List<PersistableShoppingCartItem>>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new Exception());

    PersistableShoppingCartItem persistableShoppingCartItem = new PersistableShoppingCartItem();
    persistableShoppingCartItem.setAttributes(new ArrayList<>());
    persistableShoppingCartItem.setProduct("Product");
    persistableShoppingCartItem.setPromoCode("Promo Code");
    persistableShoppingCartItem.setQuantity(1);
    String content =
        new ObjectMapper()
            .writeValueAsString(new PersistableShoppingCartItem[] {persistableShoppingCartItem});
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/cart/{code}/multi", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content().string("{\"errorCode\":\"500\",\"message\":null}"));
  }

  /**
   * Test {@link ShoppingCartApi#modifyCart(String, PersistableShoppingCartItem[], MerchantStore,
   * Language)} with {@code code}, {@code shoppingCartItems}, {@code merchantStore}, {@code
   * language}.
   *
   * <p>Method under test: {@link ShoppingCartApi#modifyCart(String, PersistableShoppingCartItem[],
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ShoppingCartApi.modifyCart(String, PersistableShoppingCartItem[], MerchantStore, Language)"
  })
  public void testModifyCartWithCodeShoppingCartItemsMerchantStoreLanguage2() throws Exception {
    // Arrange
    when(shoppingCartFacade.modifyCartMulti(
            Mockito.<String>any(),
            Mockito.<List<PersistableShoppingCartItem>>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    PersistableShoppingCartItem persistableShoppingCartItem = new PersistableShoppingCartItem();
    persistableShoppingCartItem.setAttributes(new ArrayList<>());
    persistableShoppingCartItem.setProduct("Product");
    persistableShoppingCartItem.setPromoCode("Promo Code");
    persistableShoppingCartItem.setQuantity(1);
    String content =
        new ObjectMapper()
            .writeValueAsString(new PersistableShoppingCartItem[] {persistableShoppingCartItem});
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/cart/{code}/multi", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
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
   * Test {@link ShoppingCartApi#modifyCart(String, PersistableShoppingCartItem[], MerchantStore,
   * Language)} with {@code code}, {@code shoppingCartItems}, {@code merchantStore}, {@code
   * language}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isCreated()}.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartApi#modifyCart(String, PersistableShoppingCartItem[],
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ShoppingCartApi.modifyCart(String, PersistableShoppingCartItem[], MerchantStore, Language)"
  })
  public void testModifyCartWithCodeShoppingCartItemsMerchantStoreLanguage_thenStatusIsCreated()
      throws Exception {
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

    ReadableProductVariant variant = new ReadableProductVariant();
    variant.setAvailable(true);
    variant.setCode("Code");
    variant.setCreationDate("2020-03-01");
    variant.setDateAvailable("2020-03-01");
    variant.setDefaultSelection(true);
    variant.setId(1L);
    variant.setImages(new ArrayList<>());
    variant.setInventory(new ArrayList<>());
    variant.setProductId(1L);
    variant.setProductShipeable(true);
    variant.setSku("Sku");
    variant.setSortOrder(1);
    variant.setStore("Store");
    variant.setVariation(variation);
    variant.setVariationValue(variationValue);
    variant.setVisible(true);

    ReadableShoppingCart readableShoppingCart = new ReadableShoppingCart();
    readableShoppingCart.setCode("Code");
    readableShoppingCart.setCustomer(1L);
    readableShoppingCart.setDisplaySubTotal("Display Sub Total");
    readableShoppingCart.setDisplayTotal("Display Total");
    readableShoppingCart.setId(1L);
    readableShoppingCart.setLanguage("en");
    readableShoppingCart.setOrder(1L);
    readableShoppingCart.setProducts(new ArrayList<>());
    readableShoppingCart.setPromoCode("Promo Code");
    readableShoppingCart.setQuantity(1);
    readableShoppingCart.setSubtotal(new BigDecimal("2.3"));
    readableShoppingCart.setTotal(new BigDecimal("2.3"));
    readableShoppingCart.setTotals(new ArrayList<>());
    readableShoppingCart.setVariant(variant);
    when(shoppingCartFacade.modifyCartMulti(
            Mockito.<String>any(),
            Mockito.<List<PersistableShoppingCartItem>>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableShoppingCart);

    PersistableShoppingCartItem persistableShoppingCartItem = new PersistableShoppingCartItem();
    persistableShoppingCartItem.setAttributes(new ArrayList<>());
    persistableShoppingCartItem.setProduct("Product");
    persistableShoppingCartItem.setPromoCode("Promo Code");
    persistableShoppingCartItem.setQuantity(1);
    String content =
        new ObjectMapper()
            .writeValueAsString(new PersistableShoppingCartItem[] {persistableShoppingCartItem});
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/cart/{code}/multi", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"language\":\"en\",\"code\":\"Code\",\"subtotal\":2.3,\"displaySubTotal\":\"Display Sub Total\",\"total\":2"
                        + ".3,\"displayTotal\":\"Display Total\",\"quantity\":1,\"order\":1,\"promoCode\":\"Promo Code\",\"variant\":{\"id\":1,"
                        + "\"productShipeable\":true,\"available\":true,\"visible\":true,\"sortOrder\":1,\"dateAvailable\":\"2020-03-01\","
                        + "\"creationDate\":\"2020-03-01\",\"store\":\"Store\",\"productId\":1,\"sku\":\"Sku\",\"defaultSelection\":true,\"variation"
                        + "\":{\"id\":1,\"code\":\"Code\",\"date\":\"2020-03-01\",\"sortOrder\":1,\"defaultValue\":true,\"option\":{\"id\":1,\"code"
                        + "\":\"Code\",\"type\":\"Type\",\"readOnly\":true,\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,\"optionValues\":[]}"
                        + ",\"optionValue\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\""
                        + ",\"price\":\"Price\",\"description\":\"The characteristics of someone or something\"}},\"variationValue\":{\"id"
                        + "\":1,\"code\":\"Code\",\"date\":\"2020-03-01\",\"sortOrder\":1,\"defaultValue\":true,\"option\":{\"id\":1,\"code\":\"Code"
                        + "\",\"type\":\"Type\",\"readOnly\":true,\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,\"optionValues\":[]},\"optionValue"
                        + "\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\",\"price\":\"Price"
                        + "\",\"description\":\"The characteristics of someone or something\"}},\"code\":\"Code\",\"images\":[],\"inventory"
                        + "\":[]},\"products\":[],\"totals\":[],\"customer\":1}"));
  }

  /**
   * Test {@link ShoppingCartApi#getByCustomer(Optional, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)} with {@code cart}, {@code merchantStore}, {@code
   * language}, {@code request}, {@code response}.
   *
   * <p>Method under test: {@link ShoppingCartApi#getByCustomer(Optional, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ShoppingCartApi.getByCustomer(Optional, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testGetByCustomerWithCartMerchantStoreLanguageRequestResponse() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ShoppingCartApi shoppingCartApi = new ShoppingCartApi();
    Optional<String> cart = Optional.of("foo");
    MerchantStore merchantStore = mock(MerchantStore.class);
    Language language = mock(Language.class);
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getUserPrincipal()).thenReturn(new UserPrincipal("userPrincipal"));
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () ->
            shoppingCartApi.getByCustomer(cart, merchantStore, language, request2, new Response()));
    verify(request).getUserPrincipal();
  }

  /**
   * Test {@link ShoppingCartApi#getByCustomer(Optional, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)} with {@code cart}, {@code merchantStore}, {@code
   * language}, {@code request}, {@code response}.
   *
   * <p>Method under test: {@link ShoppingCartApi#getByCustomer(Optional, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ShoppingCartApi.getByCustomer(Optional, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testGetByCustomerWithCartMerchantStoreLanguageRequestResponse2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ShoppingCartApi shoppingCartApi = new ShoppingCartApi();
    Optional<String> cart = Optional.of("foo");
    MerchantStore merchantStore = mock(MerchantStore.class);
    Language language = mock(Language.class);
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getUserPrincipal()).thenThrow(new ResourceNotFoundException("An error occurred"));
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () ->
            shoppingCartApi.getByCustomer(cart, merchantStore, language, request2, new Response()));
    verify(request).getUserPrincipal();
  }

  /**
   * Test {@link ShoppingCartApi#getByCustomer(Long, Optional, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)} with {@code id}, {@code cart}, {@code merchantStore},
   * {@code language}, {@code request}, {@code response}.
   *
   * <p>Method under test: {@link ShoppingCartApi#getByCustomer(Long, Optional, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ShoppingCartApi.getByCustomer(Long, Optional, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testGetByCustomerWithIdCartMerchantStoreLanguageRequestResponse() throws Exception {
    // Arrange
    when(customerService.getById(Mockito.<Long>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/customer/{id}/cart", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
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
   * Test {@link ShoppingCartApi#getByCode(String, MerchantStore, Language, HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link ReadableProductOption} (default constructor) Code is {@code Code}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartApi#getByCode(String, MerchantStore, Language,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ShoppingCartApi.getByCode(String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testGetByCode_givenReadableProductOptionCodeIsCode_thenStatusIsOk() throws Exception {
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

    ReadableProductVariant variant = new ReadableProductVariant();
    variant.setAvailable(true);
    variant.setCode("Code");
    variant.setCreationDate("2020-03-01");
    variant.setDateAvailable("2020-03-01");
    variant.setDefaultSelection(true);
    variant.setId(1L);
    variant.setImages(new ArrayList<>());
    variant.setInventory(new ArrayList<>());
    variant.setProductId(1L);
    variant.setProductShipeable(true);
    variant.setSku("Sku");
    variant.setSortOrder(1);
    variant.setStore("Store");
    variant.setVariation(variation);
    variant.setVariationValue(variationValue);
    variant.setVisible(true);

    ReadableShoppingCart readableShoppingCart = new ReadableShoppingCart();
    readableShoppingCart.setCode("Code");
    readableShoppingCart.setCustomer(1L);
    readableShoppingCart.setDisplaySubTotal("Display Sub Total");
    readableShoppingCart.setDisplayTotal("Display Total");
    readableShoppingCart.setId(1L);
    readableShoppingCart.setLanguage("en");
    readableShoppingCart.setOrder(1L);
    readableShoppingCart.setProducts(new ArrayList<>());
    readableShoppingCart.setPromoCode("Promo Code");
    readableShoppingCart.setQuantity(1);
    readableShoppingCart.setSubtotal(new BigDecimal("2.3"));
    readableShoppingCart.setTotal(new BigDecimal("2.3"));
    readableShoppingCart.setTotals(new ArrayList<>());
    readableShoppingCart.setVariant(variant);
    when(shoppingCartFacade.getByCode(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableShoppingCart);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/cart/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"language\":\"en\",\"code\":\"Code\",\"subtotal\":2.3,\"displaySubTotal\":\"Display Sub Total\",\"total\":2"
                        + ".3,\"displayTotal\":\"Display Total\",\"quantity\":1,\"order\":1,\"promoCode\":\"Promo Code\",\"variant\":{\"id\":1,"
                        + "\"productShipeable\":true,\"available\":true,\"visible\":true,\"sortOrder\":1,\"dateAvailable\":\"2020-03-01\","
                        + "\"creationDate\":\"2020-03-01\",\"store\":\"Store\",\"productId\":1,\"sku\":\"Sku\",\"defaultSelection\":true,\"variation"
                        + "\":{\"id\":1,\"code\":\"Code\",\"date\":\"2020-03-01\",\"sortOrder\":1,\"defaultValue\":true,\"option\":{\"id\":1,\"code"
                        + "\":\"Code\",\"type\":\"Type\",\"readOnly\":true,\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,\"optionValues\":[]}"
                        + ",\"optionValue\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\""
                        + ",\"price\":\"Price\",\"description\":\"The characteristics of someone or something\"}},\"variationValue\":{\"id"
                        + "\":1,\"code\":\"Code\",\"date\":\"2020-03-01\",\"sortOrder\":1,\"defaultValue\":true,\"option\":{\"id\":1,\"code\":\"Code"
                        + "\",\"type\":\"Type\",\"readOnly\":true,\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,\"optionValues\":[]},\"optionValue"
                        + "\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\",\"price\":\"Price"
                        + "\",\"description\":\"The characteristics of someone or something\"}},\"code\":\"Code\",\"images\":[],\"inventory"
                        + "\":[]},\"products\":[],\"totals\":[],\"customer\":1}"));
  }

  /**
   * Test {@link ShoppingCartApi#getByCode(String, MerchantStore, Language, HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartApi#getByCode(String, MerchantStore, Language,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ShoppingCartApi.getByCode(String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testGetByCode_thenStatusFourHundred() throws Exception {
    // Arrange
    when(shoppingCartFacade.getByCode(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new Exception());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/cart/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content().string("{\"errorCode\":\"500\",\"message\":null}"));
  }

  /**
   * Test {@link ShoppingCartApi#getByCode(String, MerchantStore, Language, HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartApi#getByCode(String, MerchantStore, Language,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ShoppingCartApi.getByCode(String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testGetByCode_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(shoppingCartFacade.getByCode(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/cart/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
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
   * Test {@link ShoppingCartApi#deleteCartItem(String, String, MerchantStore, Language, boolean)}.
   *
   * <ul>
   *   <li>Given {@link ReadableProductOption} (default constructor) Code is {@code Code}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartApi#deleteCartItem(String, String, MerchantStore,
   * Language, boolean)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ShoppingCartApi.deleteCartItem(String, String, MerchantStore, Language, boolean)"
  })
  public void testDeleteCartItem_givenReadableProductOptionCodeIsCode_thenStatusIsOk()
      throws Exception {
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

    ReadableProductVariant variant = new ReadableProductVariant();
    variant.setAvailable(true);
    variant.setCode("Code");
    variant.setCreationDate("2020-03-01");
    variant.setDateAvailable("2020-03-01");
    variant.setDefaultSelection(true);
    variant.setId(1L);
    variant.setImages(new ArrayList<>());
    variant.setInventory(new ArrayList<>());
    variant.setProductId(1L);
    variant.setProductShipeable(true);
    variant.setSku("Sku");
    variant.setSortOrder(1);
    variant.setStore("Store");
    variant.setVariation(variation);
    variant.setVariationValue(variationValue);
    variant.setVisible(true);

    ReadableShoppingCart readableShoppingCart = new ReadableShoppingCart();
    readableShoppingCart.setCode("Code");
    readableShoppingCart.setCustomer(1L);
    readableShoppingCart.setDisplaySubTotal("Display Sub Total");
    readableShoppingCart.setDisplayTotal("Display Total");
    readableShoppingCart.setId(1L);
    readableShoppingCart.setLanguage("en");
    readableShoppingCart.setOrder(1L);
    readableShoppingCart.setProducts(new ArrayList<>());
    readableShoppingCart.setPromoCode("Promo Code");
    readableShoppingCart.setQuantity(1);
    readableShoppingCart.setSubtotal(new BigDecimal("2.3"));
    readableShoppingCart.setTotal(new BigDecimal("2.3"));
    readableShoppingCart.setTotals(new ArrayList<>());
    readableShoppingCart.setVariant(variant);
    when(shoppingCartFacade.removeShoppingCartItem(
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyBoolean()))
        .thenReturn(readableShoppingCart);
    MockHttpServletRequestBuilder deleteResult =
        MockMvcRequestBuilders.delete("/api/v1/cart/{code}/product/{sku}", "Code", "Sku");
    MockHttpServletRequestBuilder requestBuilder = deleteResult.param("body", String.valueOf(true));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"language\":\"en\",\"code\":\"Code\",\"subtotal\":2.3,\"displaySubTotal\":\"Display Sub Total\",\"total\":2"
                        + ".3,\"displayTotal\":\"Display Total\",\"quantity\":1,\"order\":1,\"promoCode\":\"Promo Code\",\"variant\":{\"id\":1,"
                        + "\"productShipeable\":true,\"available\":true,\"visible\":true,\"sortOrder\":1,\"dateAvailable\":\"2020-03-01\","
                        + "\"creationDate\":\"2020-03-01\",\"store\":\"Store\",\"productId\":1,\"sku\":\"Sku\",\"defaultSelection\":true,\"variation"
                        + "\":{\"id\":1,\"code\":\"Code\",\"date\":\"2020-03-01\",\"sortOrder\":1,\"defaultValue\":true,\"option\":{\"id\":1,\"code"
                        + "\":\"Code\",\"type\":\"Type\",\"readOnly\":true,\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,\"optionValues\":[]}"
                        + ",\"optionValue\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\""
                        + ",\"price\":\"Price\",\"description\":\"The characteristics of someone or something\"}},\"variationValue\":{\"id"
                        + "\":1,\"code\":\"Code\",\"date\":\"2020-03-01\",\"sortOrder\":1,\"defaultValue\":true,\"option\":{\"id\":1,\"code\":\"Code"
                        + "\",\"type\":\"Type\",\"readOnly\":true,\"name\":\"Name\",\"lang\":\"Lang\",\"variant\":true,\"optionValues\":[]},\"optionValue"
                        + "\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\",\"price\":\"Price"
                        + "\",\"description\":\"The characteristics of someone or something\"}},\"code\":\"Code\",\"images\":[],\"inventory"
                        + "\":[]},\"products\":[],\"totals\":[],\"customer\":1}"));
  }

  /**
   * Test {@link ShoppingCartApi#deleteCartItem(String, String, MerchantStore, Language, boolean)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartApi#deleteCartItem(String, String, MerchantStore,
   * Language, boolean)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ShoppingCartApi.deleteCartItem(String, String, MerchantStore, Language, boolean)"
  })
  public void testDeleteCartItem_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(shoppingCartFacade.removeShoppingCartItem(
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyBoolean()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder deleteResult =
        MockMvcRequestBuilders.delete("/api/v1/cart/{code}/product/{sku}", "Code", "Sku");
    MockHttpServletRequestBuilder requestBuilder = deleteResult.param("body", String.valueOf(true));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shoppingCartApi)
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
