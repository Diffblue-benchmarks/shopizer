package com.salesmanager.shop.store.api.v1.customer;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import com.salesmanager.shop.model.customer.PersistableCustomer;
import com.salesmanager.shop.model.customer.optin.PersistableCustomerOptin;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.customer.facade.CustomerFacade;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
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
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      CustomerNewsletterApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class CustomerNewsletterApiDiffblueTest {
  @MockBean private CustomerFacade customerFacade;

  @Autowired private CustomerNewsletterApi customerNewsletterApi;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link CustomerNewsletterApi#create(PersistableCustomerOptin, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link CustomerNewsletterApi#create(PersistableCustomerOptin,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomerNewsletterApi.create(PersistableCustomerOptin, MerchantStore, Language)"
  })
  public void testCreate() throws Exception {
    // Arrange
    doNothing()
        .when(customerFacade)
        .optinCustomer(Mockito.<PersistableCustomerOptin>any(), Mockito.<MerchantStore>any());

    PersistableCustomerOptin persistableCustomerOptin = new PersistableCustomerOptin();
    persistableCustomerOptin.setEmail("jane.doe@example.org");
    persistableCustomerOptin.setFirstName("Jane");
    persistableCustomerOptin.setId(1L);
    persistableCustomerOptin.setLastName("Doe");
    String content = new ObjectMapper().writeValueAsString(persistableCustomerOptin);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/newsletter")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerNewsletterApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link CustomerNewsletterApi#update(String, PersistableCustomer, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link CustomerNewsletterApi#update(String, PersistableCustomer,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomerNewsletterApi.update(String, PersistableCustomer, HttpServletRequest, HttpServletResponse)"
  })
  public void testUpdate() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    CustomerNewsletterApi customerNewsletterApi = new CustomerNewsletterApi();
    PersistableCustomer customer = mock(PersistableCustomer.class);
    XssHttpServletRequestWrapper request =
        new XssHttpServletRequestWrapper(new MockHttpServletRequest());

    // Act and Assert
    assertThrows(
        UnsupportedOperationException.class,
        () ->
            customerNewsletterApi.update(
                "jane.doe@example.org", customer, request, new Response()));
  }

  /**
   * Test {@link CustomerNewsletterApi#delete(String, HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link CustomerNewsletterApi#delete(String, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity CustomerNewsletterApi.delete(String, HttpServletRequest, HttpServletResponse)"
  })
  public void testDelete() throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/newsletter/{email}", "jane.doe@example.org");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerNewsletterApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(415));
  }
}
