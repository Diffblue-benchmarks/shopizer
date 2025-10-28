package com.salesmanager.shop.store.api.v1.customer;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.salesmanager.core.business.services.customer.CustomerService;
import com.salesmanager.core.business.services.customer.review.CustomerReviewService;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.customer.PersistableCustomerReview;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.customer.facade.CustomerFacade;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.store.facade.StoreFacade;
import com.salesmanager.shop.utils.LanguageUtils;
import java.util.ArrayList;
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
      CustomerReviewApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class CustomerReviewApiDiffblueTest {
  @MockBean private CustomerFacade customerFacade;

  @Autowired private CustomerReviewApi customerReviewApi;

  @MockBean private CustomerReviewService customerReviewService;

  @MockBean private CustomerService customerService;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean private LanguageUtils languageUtils;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private StoreFacade storeFacade;

  /**
   * Test {@link CustomerReviewApi#create(Long, PersistableCustomerReview, MerchantStore,
   * Language)}.
   *
   * <p>Method under test: {@link CustomerReviewApi#create(Long, PersistableCustomerReview,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCustomerReview CustomerReviewApi.create(Long, PersistableCustomerReview, MerchantStore, Language)"
  })
  public void testCreate() throws Exception {
    // Arrange
    PersistableCustomerReview persistableCustomerReview = new PersistableCustomerReview();
    persistableCustomerReview.setCustomerId(1L);
    persistableCustomerReview.setDate("2020-03-01");
    persistableCustomerReview.setDescription("The characteristics of someone or something");
    persistableCustomerReview.setId(1L);
    persistableCustomerReview.setLanguage("en");
    persistableCustomerReview.setRating(10.0d);
    persistableCustomerReview.setReviewedCustomer(1L);
    when(customerFacade.createCustomerReview(
            Mockito.<Long>any(),
            Mockito.<PersistableCustomerReview>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(persistableCustomerReview);

    PersistableCustomerReview persistableCustomerReview2 = new PersistableCustomerReview();
    persistableCustomerReview2.setCustomerId(1L);
    persistableCustomerReview2.setDate("2020-03-01");
    persistableCustomerReview2.setDescription("The characteristics of someone or something");
    persistableCustomerReview2.setId(1L);
    persistableCustomerReview2.setLanguage("en");
    persistableCustomerReview2.setRating(10.0d);
    persistableCustomerReview2.setReviewedCustomer(1L);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/customers/{id}/reviews", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableCustomerReview2));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerReviewApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isCreated())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"id\":1,\"language\":\"en\",\"description\":\"The characteristics of someone or something\",\"customerId\":1,"
                        + "\"date\":\"2020-03-01\",\"rating\":10.0,\"reviewedCustomer\":1}"));
  }

  /**
   * Test {@link CustomerReviewApi#getAll(Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link CustomerReviewApi#getAll(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List CustomerReviewApi.getAll(Long, MerchantStore, Language)"})
  public void testGetAll() throws Exception {
    // Arrange
    when(customerFacade.getAllCustomerReviewsByReviewed(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/customers/{id}/reviews", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerReviewApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("[]"));
  }

  /**
   * Test {@link CustomerReviewApi#update(Long, Long, PersistableCustomerReview, MerchantStore,
   * Language)}.
   *
   * <p>Method under test: {@link CustomerReviewApi#update(Long, Long, PersistableCustomerReview,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PersistableCustomerReview CustomerReviewApi.update(Long, Long, PersistableCustomerReview, MerchantStore, Language)"
  })
  public void testUpdate() throws Exception {
    // Arrange
    PersistableCustomerReview persistableCustomerReview = new PersistableCustomerReview();
    persistableCustomerReview.setCustomerId(1L);
    persistableCustomerReview.setDate("2020-03-01");
    persistableCustomerReview.setDescription("The characteristics of someone or something");
    persistableCustomerReview.setId(1L);
    persistableCustomerReview.setLanguage("en");
    persistableCustomerReview.setRating(10.0d);
    persistableCustomerReview.setReviewedCustomer(1L);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/customers/{id}/reviews/42", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableCustomerReview));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerReviewApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isInternalServerError());
  }

  /**
   * Test {@link CustomerReviewApi#delete(Long, Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link CustomerReviewApi#delete(Long, Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerReviewApi.delete(Long, Long, MerchantStore, Language)"})
  public void testDelete() throws Exception {
    // Arrange
    doNothing()
        .when(customerFacade)
        .deleteCustomerReview(
            Mockito.<Long>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/customers/{id}/reviews/{reviewId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(customerReviewApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk());
  }
}
