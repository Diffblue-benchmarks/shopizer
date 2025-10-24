package com.salesmanager.shop.store.api.v1.order;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.order.facade.OrderFacade;
import com.salesmanager.shop.utils.AuthorizationUtils;
import java.util.ArrayList;
import java.util.List;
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
      OrderStatusHistoryApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class OrderStatusHistoryApiDiffblueTest {
  @MockBean private AuthorizationUtils authorizationUtils;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean private OrderFacade orderFacade;

  @Autowired private OrderStatusHistoryApi orderStatusHistoryApi;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link OrderStatusHistoryApi#list(Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link OrderStatusHistoryApi#list(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List OrderStatusHistoryApi.list(Long, MerchantStore, Language)"})
  public void testList() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(orderFacade.getReadableOrderHistory(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/orders/{id}/history", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderStatusHistoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }
}
