package com.salesmanager.shop.store.api.v1.system;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.system.Configs;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.store.facade.StoreFacade;
import com.salesmanager.shop.store.controller.system.MerchantConfigurationFacade;
import com.salesmanager.shop.utils.LanguageUtils;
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
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      PublicConfigsApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class PublicConfigsApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean private LanguageUtils languageUtils;

  @MockBean private MerchantConfigurationFacade merchantConfigurationFacade;

  @Autowired private PublicConfigsApi publicConfigsApi;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private StoreFacade storeFacade;

  /**
   * Test {@link PublicConfigsApi#getConfig(MerchantStore, Language)}.
   *
   * <p>Method under test: {@link PublicConfigsApi#getConfig(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Configs PublicConfigsApi.getConfig(MerchantStore, Language)"})
  public void testGetConfig() throws Exception {
    // Arrange
    Configs configs = new Configs();
    configs.setAllowOnlinePurchase(true);
    configs.setDisplayAddToCartOnFeaturedItems(true);
    configs.setDisplayContactUs(true);
    configs.setDisplayCustomerAgreement(true);
    configs.setDisplayCustomerSection(true);
    configs.setDisplayPagesMenu(true);
    configs.setDisplaySearchBox(true);
    configs.setDisplayShipping(true);
    configs.setFacebook("Facebook");
    configs.setGa("Ga");
    configs.setInstagram("Instagram");
    configs.setPinterest("Pinterest");
    when(merchantConfigurationFacade.getMerchantConfig(
            Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(configs);

    MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v1/config");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(publicConfigsApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"facebook\":\"Facebook\",\"pinterest\":\"Pinterest\",\"ga\":\"Ga\",\"instagram\":\"Instagram\",\"allowOnlinePurchase"
                        + "\":true,\"displaySearchBox\":true,\"displayContactUs\":true,\"displayShipping\":true,\"displayCustomerSection"
                        + "\":true,\"displayAddToCartOnFeaturedItems\":true,\"displayCustomerAgreement\":true,\"displayPagesMenu\""
                        + ":true}"));
  }
}
