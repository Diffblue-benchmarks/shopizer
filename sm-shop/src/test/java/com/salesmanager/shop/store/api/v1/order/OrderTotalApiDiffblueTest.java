package com.salesmanager.shop.store.api.v1.order;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.customer.CustomerService;
import com.salesmanager.core.business.services.order.OrderService;
import com.salesmanager.core.business.services.shipping.ShippingQuoteService;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.order.ReadableOrderTotalSummary;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.shoppingCart.facade.ShoppingCartFacade;
import com.salesmanager.shop.utils.LabelUtils;
import com.sun.security.auth.UserPrincipal;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      OrderTotalApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class OrderTotalApiDiffblueTest {
  @MockBean private CustomerService customerService;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean private LabelUtils labelUtils;

  @MockBean private OrderService orderService;

  @Autowired private OrderTotalApi orderTotalApi;

  @MockBean private PricingService pricingService;

  @Autowired private RestErrorHandler restErrorHandler;

  @MockBean private ShippingQuoteService shippingQuoteService;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private ShoppingCartFacade shoppingCartFacade;

  /**
   * Test {@link OrderTotalApi#payment(Long, Long, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link CustomerService} {@link CustomerService#getByNick(String)} throw {@link
   *       RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderTotalApi#payment(Long, Long, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderTotalSummary OrderTotalApi.payment(Long, Long, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testPayment_givenCustomerServiceGetByNickThrowRuntimeException() throws Exception {
    // Arrange
    when(customerService.getByNick(Mockito.<String>any())).thenThrow(new RuntimeException());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/cart/{id}/total", 1L);
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderTotalApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(503));
  }

  /**
   * Test {@link OrderTotalApi#payment(Long, Long, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link CustomerService}.
   *   <li>When {@link MockMvcRequestBuilders#get(String, Object[])} {@code
   *       /api/v1/auth/cart/{id}/total} one.
   * </ul>
   *
   * <p>Method under test: {@link OrderTotalApi#payment(Long, Long, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderTotalSummary OrderTotalApi.payment(Long, Long, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testPayment_givenCustomerService_whenGetApiV1AuthCartIdTotalOne() throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/cart/{id}/total", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderTotalApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(503));
  }

  /**
   * Test {@link OrderTotalApi#calculateTotal(String, Long, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link OrderTotalApi#calculateTotal(String, Long, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderTotalSummary OrderTotalApi.calculateTotal(String, Long, MerchantStore, Language, HttpServletResponse)"
  })
  public void testCalculateTotal() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    OrderTotalApi orderTotalApi = new OrderTotalApi();
    MerchantStore merchantStore = mock(MerchantStore.class);
    Language language = mock(Language.class);
    MockHttpServletResponse response = new MockHttpServletResponse();

    // Act
    ReadableOrderTotalSummary actualCalculateTotalResult =
        orderTotalApi.calculateTotal("Code", 1L, merchantStore, language, response);

    // Assert
    assertEquals(
        "Error while calculating order summary Cannot invoke \"com.salesmanager.shop.store.controller.shoppingCart"
            + ".facade.ShoppingCartFacade.getShoppingCartModel(String, com.salesmanager.core.model.merchant.MerchantStore)\""
            + " because \"this.shoppingCartFacade\" is null",
        response.getErrorMessage());
    assertNull(actualCalculateTotalResult);
    assertEquals(503, response.getStatus());
    assertTrue(response.isCommitted());
  }
}
