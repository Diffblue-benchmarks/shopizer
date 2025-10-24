package com.salesmanager.shop.store.api.v1.order;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.customer.CustomerService;
import com.salesmanager.core.business.services.order.OrderService;
import com.salesmanager.core.business.services.payments.PaymentService;
import com.salesmanager.core.business.services.shoppingcart.ShoppingCartService;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.payments.TransactionType;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.order.transaction.PersistablePayment;
import com.salesmanager.shop.model.order.v0.ReadableOrderList;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.order.facade.OrderFacade;
import com.salesmanager.shop.utils.AuthorizationUtils;
import com.sun.security.auth.UserPrincipal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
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
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      OrderPaymentApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class OrderPaymentApiDiffblueTest {
  @MockBean private AuthorizationUtils authorizationUtils;

  @MockBean private CustomerService customerService;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean private OrderFacade orderFacade;

  @Autowired private OrderPaymentApi orderPaymentApi;

  @MockBean private OrderService orderService;

  @MockBean private PaymentService paymentService;

  @MockBean private PricingService pricingService;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private ShoppingCartService shoppingCartService;

  /**
   * Test {@link OrderPaymentApi#init(PersistablePayment, String, MerchantStore, Language)} with
   * {@code payment}, {@code code}, {@code merchantStore}, {@code language}.
   *
   * <p>Method under test: {@link OrderPaymentApi#init(PersistablePayment, String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.transaction.ReadableTransaction OrderPaymentApi.init(PersistablePayment, String, MerchantStore, Language)"
  })
  public void testInitWithPaymentCodeMerchantStoreLanguage() throws Exception {
    // Arrange
    when(shoppingCartService.getByCode(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    PersistablePayment persistablePayment = new PersistablePayment();
    persistablePayment.setAmount("10");
    persistablePayment.setPaymentModule("Payment Module");
    persistablePayment.setPaymentToken("ABC123");
    persistablePayment.setPaymentType("Payment Type");
    persistablePayment.setTransactionType("Transaction Type");
    String content = new ObjectMapper().writeValueAsString(persistablePayment);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/cart/{code}/payment/init", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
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
   * Test {@link OrderPaymentApi#init(PersistablePayment, String, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)} with {@code payment}, {@code code}, {@code
   * merchantStore}, {@code language}, {@code request}, {@code response}.
   *
   * <p>Method under test: {@link OrderPaymentApi#init(PersistablePayment, String, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.transaction.ReadableTransaction OrderPaymentApi.init(PersistablePayment, String, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testInitWithPaymentCodeMerchantStoreLanguageRequestResponse() throws Exception {
    // Arrange
    when(customerService.getByNick(Mockito.<String>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder postResult =
        MockMvcRequestBuilders.post("/api/v1/auth/cart/{code}/payment/init", "Code");
    postResult.principal(new UserPrincipal("principal"));

    PersistablePayment persistablePayment = new PersistablePayment();
    persistablePayment.setAmount("10");
    persistablePayment.setPaymentModule("Payment Module");
    persistablePayment.setPaymentToken("ABC123");
    persistablePayment.setPaymentType("Payment Type");
    persistablePayment.setTransactionType("Transaction Type");
    String content = new ObjectMapper().writeValueAsString(persistablePayment);
    MockHttpServletRequestBuilder requestBuilder =
        postResult.contentType(MediaType.APPLICATION_JSON).content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }

  /**
   * Test {@link OrderPaymentApi#init(PersistablePayment, String, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)} with {@code payment}, {@code code}, {@code
   * merchantStore}, {@code language}, {@code request}, {@code response}.
   *
   * <ul>
   *   <li>Given {@link CustomerService}.
   * </ul>
   *
   * <p>Method under test: {@link OrderPaymentApi#init(PersistablePayment, String, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.transaction.ReadableTransaction OrderPaymentApi.init(PersistablePayment, String, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testInitWithPaymentCodeMerchantStoreLanguageRequestResponse_givenCustomerService()
      throws Exception {
    // Arrange
    PersistablePayment persistablePayment = new PersistablePayment();
    persistablePayment.setAmount("10");
    persistablePayment.setPaymentModule("Payment Module");
    persistablePayment.setPaymentToken("ABC123");
    persistablePayment.setPaymentType("Payment Type");
    persistablePayment.setTransactionType("Transaction Type");
    String content = new ObjectMapper().writeValueAsString(persistablePayment);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/auth/cart/{code}/payment/init", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }

  /**
   * Test {@link OrderPaymentApi#nextTransaction(Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link OrderPaymentApi#nextTransaction(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String OrderPaymentApi.nextTransaction(Long, MerchantStore, Language)"})
  public void testNextTransaction() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser())
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/{id}/payment/nextTransaction", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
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
   * Test {@link OrderPaymentApi#nextTransaction(Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link OrderPaymentApi#nextTransaction(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String OrderPaymentApi.nextTransaction(Long, MerchantStore, Language)"})
  public void testNextTransaction2() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(orderFacade.nextTransaction(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/{id}/payment/nextTransaction", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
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
   * Test {@link OrderPaymentApi#nextTransaction(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderPaymentApi#nextTransaction(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String OrderPaymentApi.nextTransaction(Long, MerchantStore, Language)"})
  public void testNextTransaction_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(orderFacade.nextTransaction(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(TransactionType.INIT);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/api/v1/private/orders/{id}/payment/nextTransaction", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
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
   * Test {@link OrderPaymentApi#nextTransaction(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link OrderFacade} {@link OrderFacade#nextTransaction(Long, MerchantStore)} return
   *       {@code INIT}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderPaymentApi#nextTransaction(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String OrderPaymentApi.nextTransaction(Long, MerchantStore, Language)"})
  public void testNextTransaction_givenOrderFacadeNextTransactionReturnInit_thenStatusIsOk()
      throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(orderFacade.nextTransaction(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(TransactionType.INIT);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/{id}/payment/nextTransaction", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
        .andExpect(MockMvcResultMatchers.content().string("{\"transactionType\":\"INIT\"}"));
  }

  /**
   * Test {@link OrderPaymentApi#listTransactions(Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link OrderPaymentApi#listTransactions(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List OrderPaymentApi.listTransactions(Long, MerchantStore, Language)"})
  public void testListTransactions() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser())
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/{id}/payment/transactions", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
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
   * Test {@link OrderPaymentApi#listTransactions(Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link OrderPaymentApi#listTransactions(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List OrderPaymentApi.listTransactions(Long, MerchantStore, Language)"})
  public void testListTransactions2() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(orderFacade.listTransactions(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/{id}/payment/transactions", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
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
   * Test {@link OrderPaymentApi#listTransactions(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderPaymentApi#listTransactions(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List OrderPaymentApi.listTransactions(Long, MerchantStore, Language)"})
  public void testListTransactions_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(orderFacade.listTransactions(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/api/v1/private/orders/{id}/payment/transactions", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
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
   * Test {@link OrderPaymentApi#listTransactions(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderPaymentApi#listTransactions(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List OrderPaymentApi.listTransactions(Long, MerchantStore, Language)"})
  public void testListTransactions_thenStatusIsOk() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(orderFacade.listTransactions(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/{id}/payment/transactions", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link OrderPaymentApi#listCapturableOrders(LocalDate, LocalDate, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link ReadableOrderList} (default constructor) Number is ten.
   *   <li>Then status {@link StatusResultMatchers#isAccepted()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderPaymentApi#listCapturableOrders(LocalDate, LocalDate,
   * MerchantStore, Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderList OrderPaymentApi.listCapturableOrders(LocalDate, LocalDate, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testListCapturableOrders_givenReadableOrderListNumberIsTen_thenStatusIsAccepted()
      throws Exception {
    // Arrange
    ReadableOrderList readableOrderList = new ReadableOrderList();
    readableOrderList.setNumber(10);
    readableOrderList.setOrders(new ArrayList<>());
    readableOrderList.setRecordsFiltered(1);
    readableOrderList.setRecordsTotal(1L);
    readableOrderList.setTotalPages(3);
    when(orderFacade.getCapturableOrderList(
            Mockito.<MerchantStore>any(),
            Mockito.<Date>any(),
            Mockito.<Date>any(),
            Mockito.<Language>any()))
        .thenReturn(readableOrderList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/payment/capturable");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isAccepted())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"orders\":[]}"));
  }

  /**
   * Test {@link OrderPaymentApi#listCapturableOrders(LocalDate, LocalDate, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then status five hundred three.
   * </ul>
   *
   * <p>Method under test: {@link OrderPaymentApi#listCapturableOrders(LocalDate, LocalDate,
   * MerchantStore, Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderList OrderPaymentApi.listCapturableOrders(LocalDate, LocalDate, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testListCapturableOrders_thenStatusFiveHundredThree() throws Exception {
    // Arrange
    when(orderFacade.getCapturableOrderList(
            Mockito.<MerchantStore>any(),
            Mockito.<Date>any(),
            Mockito.<Date>any(),
            Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/payment/capturable");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }

  /**
   * Test {@link OrderPaymentApi#capturePayment(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderPaymentApi#capturePayment(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.transaction.ReadableTransaction OrderPaymentApi.capturePayment(Long, MerchantStore, Language)"
  })
  public void testCapturePayment_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/orders/{id}/capture", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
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
   * Test {@link OrderPaymentApi#capturePayment(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderPaymentApi#capturePayment(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.transaction.ReadableTransaction OrderPaymentApi.capturePayment(Long, MerchantStore, Language)"
  })
  public void testCapturePayment_whenOne_thenStatusIsOk() throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/orders/{id}/capture", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link OrderPaymentApi#refundPayment(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderPaymentApi#refundPayment(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.transaction.ReadableTransaction OrderPaymentApi.refundPayment(Long, MerchantStore, Language)"
  })
  public void testRefundPayment_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/orders/{id}/refund", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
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
   * Test {@link OrderPaymentApi#refundPayment(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderPaymentApi#refundPayment(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.transaction.ReadableTransaction OrderPaymentApi.refundPayment(Long, MerchantStore, Language)"
  })
  public void testRefundPayment_whenOne_thenStatusIsOk() throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/orders/{id}/refund", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link OrderPaymentApi#authorizePayment(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderPaymentApi#authorizePayment(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.transaction.ReadableTransaction OrderPaymentApi.authorizePayment(Long, MerchantStore, Language)"
  })
  public void testAuthorizePayment_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post(
            "/api/v1/private/orders/{id}/authorize", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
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
   * Test {@link OrderPaymentApi#authorizePayment(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderPaymentApi#authorizePayment(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.transaction.ReadableTransaction OrderPaymentApi.authorizePayment(Long, MerchantStore, Language)"
  })
  public void testAuthorizePayment_whenOne_thenStatusIsOk() throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/orders/{id}/authorize", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderPaymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }
}
