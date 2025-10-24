package com.salesmanager.shop.store.api.v1.order;

import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.customer.CustomerService;
import com.salesmanager.core.business.services.order.OrderService;
import com.salesmanager.core.business.services.shipping.ShippingQuoteService;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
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
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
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
    "com.salesmanager.shop.model.order.ReadableOrderTotalSummary OrderTotalApi.payment(Long, Long, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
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
        .andExpect(MockMvcResultMatchers.status().is(503));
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
    "com.salesmanager.shop.model.order.ReadableOrderTotalSummary OrderTotalApi.payment(Long, Long, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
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
        .andExpect(MockMvcResultMatchers.status().is(503));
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
    "com.salesmanager.shop.model.order.ReadableOrderTotalSummary OrderTotalApi.calculateTotal(String, Long, MerchantStore, Language, HttpServletResponse)"
  })
  public void testCalculateTotal() throws Exception {
    // Arrange
    when(shoppingCartFacade.getShoppingCartModel(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new Exception());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/cart/{code}/total", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderTotalApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }
}
