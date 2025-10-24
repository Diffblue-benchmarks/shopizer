package com.salesmanager.shop.store.api.v0.store;

import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.business.services.merchant.MerchantStoreService;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.shop.model.shop.ContactForm;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.utils.EmailTemplatesUtils;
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
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      StoreContactRESTController.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class StoreContactRESTControllerDiffblueTest {
  @MockBean private EmailTemplatesUtils emailTemplatesUtils;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean private LanguageService languageService;

  @MockBean private MerchantStoreService merchantStoreService;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @Autowired private StoreContactRESTController storeContactRESTController;

  /**
   * Test {@link StoreContactRESTController#store(String, HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link StoreContactRESTController#store(String, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.business.utils.ajax.AjaxResponse StoreContactRESTController.store(String, HttpServletRequest, HttpServletResponse)"
  })
  public void testStore() throws Exception {
    // Arrange
    when(merchantStoreService.getByCode(Mockito.<String>any())).thenThrow(new RuntimeException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/services/public/{store}", "Store");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(storeContactRESTController)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }

  /**
   * Test {@link StoreContactRESTController#contact(String, ContactForm, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link StoreContactRESTController#contact(String, ContactForm,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.business.utils.ajax.AjaxResponse StoreContactRESTController.contact(String, ContactForm, HttpServletRequest, HttpServletResponse)"
  })
  public void testContact() throws Exception {
    // Arrange
    when(merchantStoreService.getByCode(Mockito.<String>any())).thenThrow(new RuntimeException());

    ContactForm contactForm = new ContactForm();
    contactForm.setComment("Comment");
    contactForm.setEmail("jane.doe@example.org");
    contactForm.setName("Name");
    contactForm.setSubject("Hello from the Dreaming Spires");
    String content = new ObjectMapper().writeValueAsString(contactForm);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/services/public/{store}/contact", "Store")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(storeContactRESTController)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }
}
