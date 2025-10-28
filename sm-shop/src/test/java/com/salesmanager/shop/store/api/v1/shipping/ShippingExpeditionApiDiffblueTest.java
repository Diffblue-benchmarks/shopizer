package com.salesmanager.shop.store.api.v1.shipping;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.shipping.ExpeditionConfiguration;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.shipping.facade.ShippingFacade;
import com.salesmanager.shop.utils.AuthorizationUtils;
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
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      ShippingExpeditionApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ShippingExpeditionApiDiffblueTest {
  @MockBean private AuthorizationUtils authorizationUtils;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShippingExpeditionApi shippingExpeditionApi;

  @MockBean private ShippingFacade shippingFacade;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ShippingExpeditionApi#expedition(MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ShippingExpeditionApi#expedition(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ExpeditionConfiguration ShippingExpeditionApi.expedition(MerchantStore, Language)"
  })
  public void testExpedition() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());

    ExpeditionConfiguration expeditionConfiguration = new ExpeditionConfiguration();
    expeditionConfiguration.setIternationalShipping(true);
    expeditionConfiguration.setShipToCountry(new ArrayList<>());
    expeditionConfiguration.setTaxOnShipping(true);
    when(shippingFacade.getExpeditionConfiguration(
            Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(expeditionConfiguration);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/shipping/expedition");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingExpeditionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"iternationalShipping\":true,\"taxOnShipping\":true,\"shipToCountry\":[]}"));
  }

  /**
   * Test {@link ShippingExpeditionApi#getCountry(MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ShippingExpeditionApi#getCountry(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingExpeditionApi.getCountry(MerchantStore, Language)"})
  public void testGetCountry() throws Exception {
    // Arrange
    when(shippingFacade.shipToCountry(Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/shipping/country");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingExpeditionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("[]"));
  }

  /**
   * Test {@link ShippingExpeditionApi#saveExpedition(ExpeditionConfiguration, MerchantStore,
   * Language)}.
   *
   * <p>Method under test: {@link ShippingExpeditionApi#saveExpedition(ExpeditionConfiguration,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingExpeditionApi.saveExpedition(ExpeditionConfiguration, MerchantStore, Language)"
  })
  public void testSaveExpedition() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(shippingFacade)
        .saveExpeditionConfiguration(
            Mockito.<ExpeditionConfiguration>any(), Mockito.<MerchantStore>any());

    ExpeditionConfiguration expeditionConfiguration = new ExpeditionConfiguration();
    expeditionConfiguration.setIternationalShipping(true);
    expeditionConfiguration.setShipToCountry(new ArrayList<>());
    expeditionConfiguration.setTaxOnShipping(true);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/shipping/expedition")
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(expeditionConfiguration));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingExpeditionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk());
  }
}
