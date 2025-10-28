package com.salesmanager.shop.store.api.v1.order;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.salesmanager.core.business.services.customer.CustomerService;
import com.salesmanager.core.business.services.order.OrderService;
import com.salesmanager.core.business.services.shoppingcart.ShoppingCartService;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.order.OrderCriteria;
import com.salesmanager.core.model.order.orderstatus.OrderStatus;
import com.salesmanager.core.model.order.payment.CreditCard;
import com.salesmanager.core.model.payments.CreditCardType;
import com.salesmanager.core.model.payments.PaymentType;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.content.ReadableImage;
import com.salesmanager.shop.model.customer.PersistableCustomer;
import com.salesmanager.shop.model.customer.ReadableBilling;
import com.salesmanager.shop.model.customer.ReadableCustomer;
import com.salesmanager.shop.model.customer.ReadableDelivery;
import com.salesmanager.shop.model.customer.address.Address;
import com.salesmanager.shop.model.entity.ReadableAudit;
import com.salesmanager.shop.model.order.total.OrderTotal;
import com.salesmanager.shop.model.order.transaction.PersistablePayment;
import com.salesmanager.shop.model.order.v0.ReadableOrder;
import com.salesmanager.shop.model.order.v0.ReadableOrderList;
import com.salesmanager.shop.model.order.v1.PersistableAnonymousOrder;
import com.salesmanager.shop.model.order.v1.PersistableOrder;
import com.salesmanager.shop.model.references.MeasureUnit;
import com.salesmanager.shop.model.references.ReadableAddress;
import com.salesmanager.shop.model.references.WeightUnit;
import com.salesmanager.shop.model.store.ReadableMerchantStore;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.customer.facade.CustomerFacade;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.order.facade.OrderFacade;
import com.salesmanager.shop.store.security.services.CredentialsService;
import com.salesmanager.shop.utils.AuthorizationUtils;
import com.sun.security.auth.UserPrincipal;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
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
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      OrderApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class OrderApiDiffblueTest {
  @MockBean private AuthorizationUtils authorizationUtils;

  @MockBean private CredentialsService credentialsService;

  @MockBean private CustomerFacade customerFacade;

  @MockBean private CustomerService customerService;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private OrderApi orderApi;

  @MockBean private OrderFacade orderFacade;

  @MockBean private com.salesmanager.shop.store.controller.order.facade.v1.OrderFacade orderFacade2;

  @MockBean private OrderService orderService;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private ShoppingCartService shoppingCartService;

  /**
   * Test {@link OrderApi#list(Integer, Integer, String, Long, String, String, String,
   * MerchantStore, Language)} with {@code count}, {@code page}, {@code name}, {@code id}, {@code
   * status}, {@code phone}, {@code email}, {@code merchantStore}, {@code language}.
   *
   * <p>Method under test: {@link OrderApi#list(Integer, Integer, String, Long, String, String,
   * String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderList OrderApi.list(Integer, Integer, String, Long, String, String, String, MerchantStore, Language)"
  })
  public void testListWithCountPageNameIdStatusPhoneEmailMerchantStoreLanguage() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser())
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link OrderApi#list(Integer, Integer, String, Long, String, String, String,
   * MerchantStore, Language)} with {@code count}, {@code page}, {@code name}, {@code id}, {@code
   * status}, {@code phone}, {@code email}, {@code merchantStore}, {@code language}.
   *
   * <p>Method under test: {@link OrderApi#list(Integer, Integer, String, Long, String, String,
   * String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderList OrderApi.list(Integer, Integer, String, Long, String, String, String, MerchantStore, Language)"
  })
  public void testListWithCountPageNameIdStatusPhoneEmailMerchantStoreLanguage2() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(orderFacade.getReadableOrderList(
            Mockito.<OrderCriteria>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link OrderApi#list(Integer, Integer, String, Long, String, String, String,
   * MerchantStore, Language)} with {@code count}, {@code page}, {@code name}, {@code id}, {@code
   * status}, {@code phone}, {@code email}, {@code merchantStore}, {@code language}.
   *
   * <p>Method under test: {@link OrderApi#list(Integer, Integer, String, Long, String, String,
   * String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderList OrderApi.list(Integer, Integer, String, Long, String, String, String, MerchantStore, Language)"
  })
  public void testListWithCountPageNameIdStatusPhoneEmailMerchantStoreLanguage3() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());

    ReadableOrderList readableOrderList = new ReadableOrderList();
    readableOrderList.setNumber(10);
    readableOrderList.setOrders(new ArrayList<>());
    readableOrderList.setRecordsFiltered(1);
    readableOrderList.setRecordsTotal(1L);
    readableOrderList.setTotalPages(3);
    when(orderFacade.getReadableOrderList(
            Mockito.<OrderCriteria>any(), Mockito.<MerchantStore>any()))
        .thenReturn(readableOrderList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders")
            .param("inBusinessSince", "In Business Since");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400));
  }

  /**
   * Test {@link OrderApi#list(Integer, Integer, String, Long, String, String, String,
   * MerchantStore, Language)} with {@code count}, {@code page}, {@code name}, {@code id}, {@code
   * status}, {@code phone}, {@code email}, {@code merchantStore}, {@code language}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderApi#list(Integer, Integer, String, Long, String, String,
   * String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderList OrderApi.list(Integer, Integer, String, Long, String, String, String, MerchantStore, Language)"
  })
  public void testListWithCountPageNameIdStatusPhoneEmailMerchantStoreLanguage_thenStatusIsOk()
      throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());

    ReadableOrderList readableOrderList = new ReadableOrderList();
    readableOrderList.setNumber(10);
    readableOrderList.setOrders(new ArrayList<>());
    readableOrderList.setRecordsFiltered(1);
    readableOrderList.setRecordsTotal(1L);
    readableOrderList.setTotalPages(3);
    when(orderFacade.getReadableOrderList(
            Mockito.<OrderCriteria>any(), Mockito.<MerchantStore>any()))
        .thenReturn(readableOrderList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"orders\":[]}"));
  }

  /**
   * Test {@link OrderApi#list(Long, Integer, Integer, MerchantStore, Language,
   * HttpServletResponse)} with {@code id}, {@code start}, {@code count}, {@code merchantStore},
   * {@code language}, {@code response}.
   *
   * <p>Method under test: {@link OrderApi#list(Long, Integer, Integer, MerchantStore, Language,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderList OrderApi.list(Long, Integer, Integer, MerchantStore, Language, HttpServletResponse)"
  })
  public void testListWithIdStartCountMerchantStoreLanguageResponse() throws Exception {
    // Arrange
    when(customerService.getById(Mockito.<Long>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/customers/{id}", "Id");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isInternalServerError())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"Id\\\", For"
                        + " input string: \\\"Id\\\"\"}"));
  }

  /**
   * Test {@link OrderApi#list(Long, Integer, Integer, MerchantStore, Language,
   * HttpServletResponse)} with {@code id}, {@code start}, {@code count}, {@code merchantStore},
   * {@code language}, {@code response}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link OrderApi#list(Long, Integer, Integer, MerchantStore, Language,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderList OrderApi.list(Long, Integer, Integer, MerchantStore, Language, HttpServletResponse)"
  })
  public void testListWithIdStartCountMerchantStoreLanguageResponse_thenStatusFourHundred()
      throws Exception {
    // Arrange
    when(customerService.getById(Mockito.<Long>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/customers/{id}", 1L)
            .param("inBusinessSince", "In Business Since");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400));
  }

  /**
   * Test {@link OrderApi#list(Long, Integer, Integer, MerchantStore, Language,
   * HttpServletResponse)} with {@code id}, {@code start}, {@code count}, {@code merchantStore},
   * {@code language}, {@code response}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderApi#list(Long, Integer, Integer, MerchantStore, Language,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderList OrderApi.list(Long, Integer, Integer, MerchantStore, Language, HttpServletResponse)"
  })
  public void testListWithIdStartCountMerchantStoreLanguageResponse_thenStatusIsNotFound()
      throws Exception {
    // Arrange
    when(customerService.getById(Mockito.<Long>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/customers/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link OrderApi#list(Integer, Integer, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)} with {@code page}, {@code count}, {@code merchantStore}, {@code
   * language}, {@code request}, {@code response}.
   *
   * <p>Method under test: {@link OrderApi#list(Integer, Integer, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderList OrderApi.list(Integer, Integer, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testListWithPageCountMerchantStoreLanguageRequestResponse() throws Exception {
    // Arrange
    when(customerService.getByNick(Mockito.<String>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/orders");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link OrderApi#get(Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link OrderApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableOrder OrderApi.get(Long, MerchantStore, Language)"})
  public void testGet() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser())
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link OrderApi#get(Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link OrderApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableOrder OrderApi.get(Long, MerchantStore, Language)"})
  public void testGet2() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(orderFacade.getReadableOrderList(
            Mockito.<OrderCriteria>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    when(orderFacade.getReadableOrder(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/{id}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link OrderApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given array of {@link Object} with one.
   *   <li>When {@code Id}.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableOrder OrderApi.get(Long, MerchantStore, Language)"})
  public void testGet_givenArrayOfObjectWithOne_whenId_thenStatusIsInternalServerError()
      throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(orderFacade.getReadableOrder(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/{id}", "Id");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isInternalServerError())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"Id\\\", For"
                        + " input string: \\\"Id\\\"\"}"));
  }

  /**
   * Test {@link OrderApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link CreditCard} (default constructor) CardType is {@code AMEX}.
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableOrder OrderApi.get(Long, MerchantStore, Language)"})
  public void testGet_givenCreditCardCardTypeIsAmex_whenOne_thenStatusIsOk() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("Cc Cvv");
    creditCard.setCcExpires("Cc Expires");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("Cc Owner");

    Currency currencyModel = new Currency();
    currencyModel.setId(1L);
    currencyModel.setName("Name");
    currencyModel.setSupported(true);

    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    ReadableCustomer customer = new ReadableCustomer();
    customer.setAttributes(new ArrayList<>());
    customer.setBilling(billing);
    customer.setDelivery(delivery);
    customer.setEmailAddress("42 Main St");
    customer.setFirstName("Jane");
    customer.setGender("Gender");
    customer.setGroups(new ArrayList<>());
    customer.setId(1L);
    customer.setLanguage("en");
    customer.setLastName("Doe");
    customer.setProvider("Provider");
    customer.setRating(10.0d);
    customer.setRatingCount(3);
    customer.setStoreCode("Store Code");
    customer.setUserName("janedoe");

    OrderTotal shipping = new OrderTotal();
    shipping.setCode("Code");
    shipping.setId(1L);
    shipping.setModule("Module");
    shipping.setOrder(1);
    shipping.setText("Text");
    shipping.setTitle("Dr");
    shipping.setValue(new BigDecimal("2.3"));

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

    OrderTotal tax = new OrderTotal();
    tax.setCode("Code");
    tax.setId(1L);
    tax.setModule("Module");
    tax.setOrder(1);
    tax.setText("Text");
    tax.setTitle("Dr");
    tax.setValue(new BigDecimal("2.3"));

    OrderTotal total = new OrderTotal();
    total.setCode("Code");
    total.setId(1L);
    total.setModule("Module");
    total.setOrder(1);
    total.setText("Text");
    total.setTitle("Dr");
    total.setValue(new BigDecimal("2.3"));

    ReadableOrder readableOrder = new ReadableOrder();
    readableOrder.setAttributes(new ArrayList<>());
    readableOrder.setBilling(new ReadableBilling());
    readableOrder.setComments("Comments");
    readableOrder.setConfirmedAddress(true);
    readableOrder.setCreditCard(creditCard);
    readableOrder.setCurrency("GBP");
    readableOrder.setCurrencyModel(currencyModel);
    readableOrder.setCustomer(customer);
    readableOrder.setCustomerAgreed(true);
    readableOrder.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    readableOrder.setDelivery(new ReadableDelivery());
    readableOrder.setId(1L);
    readableOrder.setOrderStatus(OrderStatus.ORDERED);
    readableOrder.setPaymentModule("Payment Module");
    readableOrder.setPaymentType(PaymentType.CREDITCARD);
    readableOrder.setPreviousOrderStatus(new ArrayList<>());
    readableOrder.setProducts(new ArrayList<>());
    readableOrder.setShipping(shipping);
    readableOrder.setShippingModule("Shipping Module");
    readableOrder.setStore(store);
    readableOrder.setTax(tax);
    readableOrder.setTotal(total);
    readableOrder.setTotals(new ArrayList<>());
    when(orderFacade.getReadableOrder(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableOrder);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"id\":1,\"totals\":[],\"attributes\":[],\"paymentType\":\"CREDITCARD\",\"paymentModule\":\"Payment Module\","
                        + "\"shippingModule\":\"Shipping Module\",\"previousOrderStatus\":[],\"orderStatus\":\"ORDERED\",\"creditCard\":{"
                        + "\"cardType\":\"AMEX\",\"ccOwner\":\"Cc Owner\",\"ccNumber\":\"42\",\"ccExpires\":\"Cc Expires\",\"ccCvv\":\"Cc"
                        + " Cvv\"},\"datePurchased\":0,\"currency\":\"GBP\",\"customerAgreed\":true,\"confirmedAddress\":true,\"comments\":"
                        + "\"Comments\",\"customer\":{\"id\":1,\"emailAddress\":\"42 Main St\",\"billing\":{\"postalCode\":\"Postal Code\","
                        + "\"countryCode\":\"GB\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"bilstateOther\":\"Bilstate Other\",\"company\":"
                        + "\"Company\",\"phone\":\"6625550144\",\"address\":\"42 Main St\",\"city\":\"Oxford\",\"stateProvince\":\"MD\",\"billingAddress"
                        + "\":true,\"latitude\":\"Latitude\",\"longitude\":\"Longitude\",\"zone\":\"Zone\",\"country\":\"GB\"},\"delivery\":{"
                        + "\"postalCode\":\"Postal Code\",\"countryCode\":\"GB\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"bilstateOther\":\"Bilstate"
                        + " Other\",\"company\":\"Company\",\"phone\":\"6625550144\",\"address\":\"42 Main St\",\"city\":\"Oxford\",\"stateProvince"
                        + "\":\"MD\",\"billingAddress\":true,\"latitude\":\"Latitude\",\"longitude\":\"Longitude\",\"zone\":\"Zone\",\"country\":"
                        + "\"GB\"},\"gender\":\"Gender\",\"language\":\"en\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"provider\":\"Provider\","
                        + "\"storeCode\":\"Store Code\",\"userName\":\"janedoe\",\"rating\":10.0,\"ratingCount\":3,\"attributes\":[],\"groups\""
                        + ":[]},\"products\":[],\"billing\":{\"postalCode\":null,\"countryCode\":null,\"firstName\":null,\"lastName\":null,"
                        + "\"bilstateOther\":null,\"company\":null,\"phone\":null,\"address\":null,\"city\":null,\"stateProvince\":null,"
                        + "\"billingAddress\":false,\"latitude\":null,\"longitude\":null,\"zone\":null,\"country\":null,\"email\":null,"
                        + "\"countryName\":null,\"provinceName\":null},\"delivery\":{\"postalCode\":null,\"countryCode\":null,\"firstName\""
                        + ":null,\"lastName\":null,\"bilstateOther\":null,\"company\":null,\"phone\":null,\"address\":null,\"city\":null,"
                        + "\"stateProvince\":null,\"billingAddress\":false,\"latitude\":null,\"longitude\":null,\"zone\":null,\"country\""
                        + ":null,\"countryName\":null,\"provinceName\":null},\"store\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage"
                        + "\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example.org\",\"phone\""
                        + ":\"6625550144\",\"template\":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer\":true,"
                        + "\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,\"country\""
                        + ":null,\"address\":null,\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name\",\"path\":\"Path"
                        + "\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In"
                        + " Business Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache"
                        + "\":true,\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage"
                        + "\":\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,"
                        + "\"active\":true},\"logo\":{\"name\":\"Name\",\"path\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\","
                        + "\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example"
                        + ".org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer"
                        + "\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,"
                        + "\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name\",\"path"
                        + "\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\","
                        + "\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\""
                        + ":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":"
                        + "\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode"
                        + "\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":null,\"path\":null},\"parent\":{\"id\":0,\"code\":null,\"name"
                        + "\":null,\"defaultLanguage\":null,\"currency\":null,\"inBusinessSince\":null,\"email\":null,\"phone\":null,\"template"
                        + "\":null,\"useCache\":false,\"currencyFormatNational\":false,\"retailer\":false,\"dimension\":null,\"weight\":null"
                        + ",\"currentUserLanguage\":null,\"address\":null,\"logo\":null,\"parent\":null,\"supportedLanguages\":null,"
                        + "\"readableAudit\":null},\"supportedLanguages\":[],\"readableAudit\":{\"created\":null,\"modified\":null,\"user\""
                        + ":null}},\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\",\"modified\":\"Jan"
                        + " 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1,"
                        + " 2020 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},\"supportedLanguages\""
                        + ":[],\"readableAudit\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am"
                        + " GMT+0100\",\"user\":\"User\"}},\"total\":{\"id\":1,\"title\":\"Dr\",\"text\":\"Text\",\"code\":\"Code\",\"order\":1,\"module"
                        + "\":\"Module\",\"value\":2.3},\"tax\":{\"id\":1,\"title\":\"Dr\",\"text\":\"Text\",\"code\":\"Code\",\"order\":1,\"module\":"
                        + "\"Module\",\"value\":2.3},\"shipping\":{\"id\":1,\"title\":\"Dr\",\"text\":\"Text\",\"code\":\"Code\",\"order\":1,\"module\""
                        + ":\"Module\",\"value\":2.3}}"));
  }

  /**
   * Test {@link OrderApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string {@code
   *       {"totalPages":3,"number":10,"recordsTotal":1,"recordsFiltered":1,"orders":[]}}.
   * </ul>
   *
   * <p>Method under test: {@link OrderApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableOrder OrderApi.get(Long, MerchantStore, Language)"})
  public void testGet_thenContentStringTotalPages3Number10RecordsTotal1RecordsFiltered1Orders()
      throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());

    ReadableOrderList readableOrderList = new ReadableOrderList();
    readableOrderList.setNumber(10);
    readableOrderList.setOrders(new ArrayList<>());
    readableOrderList.setRecordsFiltered(1);
    readableOrderList.setRecordsTotal(1L);
    readableOrderList.setTotalPages(3);
    when(orderFacade.getReadableOrderList(
            Mockito.<OrderCriteria>any(), Mockito.<MerchantStore>any()))
        .thenReturn(readableOrderList);
    when(orderFacade.getReadableOrder(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/{id}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"orders\":[]}"));
  }

  /**
   * Test {@link OrderApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When {@code In Business Since}.
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link OrderApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableOrder OrderApi.get(Long, MerchantStore, Language)"})
  public void testGet_whenInBusinessSince_thenStatusFourHundred() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(orderFacade.getReadableOrder(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/{id}", 1L)
            .param("inBusinessSince", "In Business Since");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400));
  }

  /**
   * Test {@link OrderApi#get(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderApi#get(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableOrder OrderApi.get(Long, MerchantStore, Language)"})
  public void testGet_whenOne_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(orderFacade.getReadableOrder(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link OrderApi#getOrder(Long, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link OrderApi#getOrder(Long, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrder OrderApi.getOrder(Long, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testGetOrder() throws Exception {
    // Arrange
    when(customerService.getByNick(Mockito.<String>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/orders/{id}", 1L);
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link OrderApi#checkout(String, PersistableAnonymousOrder, MerchantStore, Language)} with
   * {@code code}, {@code order}, {@code merchantStore}, {@code language}.
   *
   * <p>Method under test: {@link OrderApi#checkout(String, PersistableAnonymousOrder,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.v1.ReadableOrderConfirmation OrderApi.checkout(String, PersistableAnonymousOrder, MerchantStore, Language)"
  })
  public void testCheckoutWithCodeOrderMerchantStoreLanguage() throws Exception {
    // Arrange
    when(shoppingCartService.getByCode(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    PersistableCustomer customer = new PersistableCustomer();
    customer.setAttributes(new ArrayList<>());
    customer.setBilling(billing);
    customer.setDelivery(delivery);
    customer.setEmailAddress("42 Main St");
    customer.setFirstName("Jane");
    customer.setGender("Gender");
    customer.setGroups(new ArrayList<>());
    customer.setId(1L);
    customer.setLanguage("en");
    customer.setLastName("Doe");
    customer.setPassword("iloveyou");
    customer.setProvider("Provider");
    customer.setRating(10.0d);
    customer.setRatingCount(3);
    customer.setRepeatPassword("iloveyou");
    customer.setStoreCode("Store Code");
    customer.setUserName("janedoe");

    PersistablePayment payment = new PersistablePayment();
    payment.setAmount("10");
    payment.setPaymentModule("Payment Module");
    payment.setPaymentToken("ABC123");
    payment.setPaymentType("Payment Type");
    payment.setTransactionType("Transaction Type");

    PersistableAnonymousOrder persistableAnonymousOrder = new PersistableAnonymousOrder();
    persistableAnonymousOrder.setAttributes(new ArrayList<>());
    persistableAnonymousOrder.setComments("Comments");
    persistableAnonymousOrder.setCurrency("GBP");
    persistableAnonymousOrder.setCustomer(customer);
    persistableAnonymousOrder.setCustomerAgreement(true);
    persistableAnonymousOrder.setCustomerId(1L);
    persistableAnonymousOrder.setId(1L);
    persistableAnonymousOrder.setPayment(payment);
    persistableAnonymousOrder.setShippingQuote(1L);
    persistableAnonymousOrder.setShoppingCartId(1L);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/cart/{code}/checkout", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableAnonymousOrder));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400))
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Error during checkout [APP-BACKEND]\"}"));
  }

  /**
   * Test {@link OrderApi#checkout(String, PersistableOrder, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse, Locale)} with {@code code}, {@code order}, {@code
   * merchantStore}, {@code language}, {@code request}, {@code response}, {@code locale}.
   *
   * <p>Method under test: {@link OrderApi#checkout(String, PersistableOrder, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.v1.ReadableOrderConfirmation OrderApi.checkout(String, PersistableOrder, MerchantStore, Language, HttpServletRequest, HttpServletResponse, Locale)"
  })
  public void testCheckoutWithCodeOrderMerchantStoreLanguageRequestResponseLocale()
      throws Exception {
    // Arrange
    PersistablePayment payment = new PersistablePayment();
    payment.setAmount("10");
    payment.setPaymentModule("Payment Module");
    payment.setPaymentToken("ABC123");
    payment.setPaymentType("Payment Type");
    payment.setTransactionType("Transaction Type");

    PersistableOrder persistableOrder = new PersistableOrder();
    persistableOrder.setAttributes(new ArrayList<>());
    persistableOrder.setComments("Comments");
    persistableOrder.setCurrency("GBP");
    persistableOrder.setCustomerAgreement(true);
    persistableOrder.setCustomerId(1L);
    persistableOrder.setId(1L);
    persistableOrder.setPayment(payment);
    persistableOrder.setShippingQuote(1L);
    persistableOrder.setShoppingCartId(1L);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/auth/cart/{code}/checkout", "Code")
            .param("locale", String.valueOf(Locale.getDefault()))
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableOrder));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(503));
  }

  /**
   * Test {@link OrderApi#checkout(String, PersistableOrder, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse, Locale)} with {@code code}, {@code order}, {@code
   * merchantStore}, {@code language}, {@code request}, {@code response}, {@code locale}.
   *
   * <p>Method under test: {@link OrderApi#checkout(String, PersistableOrder, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.v1.ReadableOrderConfirmation OrderApi.checkout(String, PersistableOrder, MerchantStore, Language, HttpServletRequest, HttpServletResponse, Locale)"
  })
  public void testCheckoutWithCodeOrderMerchantStoreLanguageRequestResponseLocale2()
      throws Exception {
    // Arrange
    when(customerService.getByNick(Mockito.<String>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder postResult =
        MockMvcRequestBuilders.post("/api/v1/auth/cart/{code}/checkout", "Code");
    postResult.principal(new UserPrincipal("principal"));

    MockHttpServletRequestBuilder paramResult =
        postResult.param("locale", String.valueOf(Locale.getDefault()));

    PersistablePayment payment = new PersistablePayment();
    payment.setAmount("10");
    payment.setPaymentModule("Payment Module");
    payment.setPaymentToken("ABC123");
    payment.setPaymentType("Payment Type");
    payment.setTransactionType("Transaction Type");

    PersistableOrder persistableOrder = new PersistableOrder();
    persistableOrder.setAttributes(new ArrayList<>());
    persistableOrder.setComments("Comments");
    persistableOrder.setCurrency("GBP");
    persistableOrder.setCustomerAgreement(true);
    persistableOrder.setCustomerId(1L);
    persistableOrder.setId(1L);
    persistableOrder.setPayment(payment);
    persistableOrder.setShippingQuote(1L);
    persistableOrder.setShoppingCartId(1L);

    MockHttpServletRequestBuilder requestBuilder =
        paramResult
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableOrder));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(503));
  }

  /**
   * Test {@link OrderApi#updateOrderCustomer(Long, PersistableCustomer, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link OrderApi#updateOrderCustomer(Long, PersistableCustomer,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderApi.updateOrderCustomer(Long, PersistableCustomer, MerchantStore, Language)"
  })
  public void testUpdateOrderCustomer() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser())
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());

    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    PersistableCustomer persistableCustomer = new PersistableCustomer();
    persistableCustomer.setAttributes(new ArrayList<>());
    persistableCustomer.setBilling(billing);
    persistableCustomer.setDelivery(delivery);
    persistableCustomer.setEmailAddress("42 Main St");
    persistableCustomer.setFirstName("Jane");
    persistableCustomer.setGender("Gender");
    persistableCustomer.setGroups(new ArrayList<>());
    persistableCustomer.setId(1L);
    persistableCustomer.setLanguage("en");
    persistableCustomer.setLastName("Doe");
    persistableCustomer.setPassword("iloveyou");
    persistableCustomer.setProvider("Provider");
    persistableCustomer.setRating(10.0d);
    persistableCustomer.setRatingCount(3);
    persistableCustomer.setRepeatPassword("iloveyou");
    persistableCustomer.setStoreCode("Store Code");
    persistableCustomer.setUserName("janedoe");

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/orders/{id}/customer", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableCustomer));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link OrderApi#updateOrderCustomer(Long, PersistableCustomer, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link OrderApi#updateOrderCustomer(Long, PersistableCustomer,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderApi.updateOrderCustomer(Long, PersistableCustomer, MerchantStore, Language)"
  })
  public void testUpdateOrderCustomer2() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(orderFacade)
        .updateOrderCustomre(
            Mockito.<Long>any(), Mockito.<PersistableCustomer>any(), Mockito.<MerchantStore>any());

    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    PersistableCustomer persistableCustomer = new PersistableCustomer();
    persistableCustomer.setAttributes(new ArrayList<>());
    persistableCustomer.setBilling(billing);
    persistableCustomer.setDelivery(delivery);
    persistableCustomer.setEmailAddress("42 Main St");
    persistableCustomer.setFirstName("Jane");
    persistableCustomer.setGender("Gender");
    persistableCustomer.setGroups(new ArrayList<>());
    persistableCustomer.setId(1L);
    persistableCustomer.setLanguage("en");
    persistableCustomer.setLastName("Doe");
    persistableCustomer.setPassword("iloveyou");
    persistableCustomer.setProvider("Provider");
    persistableCustomer.setRating(10.0d);
    persistableCustomer.setRatingCount(3);
    persistableCustomer.setRepeatPassword("iloveyou");
    persistableCustomer.setStoreCode("Store Code");
    persistableCustomer.setUserName("janedoe");

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/orders/{id}/customer", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableCustomer));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link OrderApi#updateOrderCustomer(Long, PersistableCustomer, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderApi#updateOrderCustomer(Long, PersistableCustomer,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderApi.updateOrderCustomer(Long, PersistableCustomer, MerchantStore, Language)"
  })
  public void testUpdateOrderCustomer_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(orderFacade)
        .updateOrderCustomre(
            Mockito.<Long>any(), Mockito.<PersistableCustomer>any(), Mockito.<MerchantStore>any());

    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    PersistableCustomer persistableCustomer = new PersistableCustomer();
    persistableCustomer.setAttributes(new ArrayList<>());
    persistableCustomer.setBilling(billing);
    persistableCustomer.setDelivery(delivery);
    persistableCustomer.setEmailAddress("42 Main St");
    persistableCustomer.setFirstName("Jane");
    persistableCustomer.setGender("Gender");
    persistableCustomer.setGroups(new ArrayList<>());
    persistableCustomer.setId(1L);
    persistableCustomer.setLanguage("en");
    persistableCustomer.setLastName("Doe");
    persistableCustomer.setPassword("iloveyou");
    persistableCustomer.setProvider("Provider");
    persistableCustomer.setRating(10.0d);
    persistableCustomer.setRatingCount(3);
    persistableCustomer.setRepeatPassword("iloveyou");
    persistableCustomer.setStoreCode("Store Code");
    persistableCustomer.setUserName("janedoe");

    MockHttpServletRequestBuilder patchResult =
        MockMvcRequestBuilders.patch(
            "/api/v1/private/orders/{id}/customer", "Uri Vars", "Uri Vars");

    MockHttpServletRequestBuilder requestBuilder =
        patchResult
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableCustomer));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isInternalServerError())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"UriVars\\\","
                        + " For input string: \\\"UriVars\\\"\"}"));
  }

  /**
   * Test {@link OrderApi#updateOrderCustomer(Long, PersistableCustomer, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderApi#updateOrderCustomer(Long, PersistableCustomer,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderApi.updateOrderCustomer(Long, PersistableCustomer, MerchantStore, Language)"
  })
  public void testUpdateOrderCustomer_thenStatusIsOk() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(orderFacade)
        .updateOrderCustomre(
            Mockito.<Long>any(), Mockito.<PersistableCustomer>any(), Mockito.<MerchantStore>any());

    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    PersistableCustomer persistableCustomer = new PersistableCustomer();
    persistableCustomer.setAttributes(new ArrayList<>());
    persistableCustomer.setBilling(billing);
    persistableCustomer.setDelivery(delivery);
    persistableCustomer.setEmailAddress("42 Main St");
    persistableCustomer.setFirstName("Jane");
    persistableCustomer.setGender("Gender");
    persistableCustomer.setGroups(new ArrayList<>());
    persistableCustomer.setId(1L);
    persistableCustomer.setLanguage("en");
    persistableCustomer.setLastName("Doe");
    persistableCustomer.setPassword("iloveyou");
    persistableCustomer.setProvider("Provider");
    persistableCustomer.setRating(10.0d);
    persistableCustomer.setRatingCount(3);
    persistableCustomer.setRepeatPassword("iloveyou");
    persistableCustomer.setStoreCode("Store Code");
    persistableCustomer.setUserName("janedoe");

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/orders/{id}/customer", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableCustomer));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk());
  }

  /**
   * Test {@link OrderApi#updateOrderStatus(Long, String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link OrderApi#updateOrderStatus(Long, String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void OrderApi.updateOrderStatus(Long, String, MerchantStore, Language)"})
  public void testUpdateOrderStatus() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser())
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());

    MockHttpServletRequestBuilder contentTypeResult =
        MockMvcRequestBuilders.put("/api/v1/private/orders/{id}/status", 1L)
            .contentType(MediaType.APPLICATION_JSON);

    MockHttpServletRequestBuilder requestBuilder =
        contentTypeResult.content(
            JsonMapper.builder().findAndAddModules().build().writeValueAsString("foo"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link OrderApi#updateOrderStatus(Long, String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link OrderApi#updateOrderStatus(Long, String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void OrderApi.updateOrderStatus(Long, String, MerchantStore, Language)"})
  public void testUpdateOrderStatus2() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(orderService.getOrder(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder contentTypeResult =
        MockMvcRequestBuilders.put("/api/v1/private/orders/{id}/status", 1L)
            .contentType(MediaType.APPLICATION_JSON);

    MockHttpServletRequestBuilder requestBuilder =
        contentTypeResult.content(
            JsonMapper.builder().findAndAddModules().build().writeValueAsString("foo"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }
}
