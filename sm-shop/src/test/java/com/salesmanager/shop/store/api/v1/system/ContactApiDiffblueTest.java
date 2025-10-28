package com.salesmanager.shop.store.api.v1.system;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.shop.ContactForm;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.utils.EmailTemplatesUtils;
import java.util.Locale;
import javax.servlet.http.HttpServletRequest;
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
      ContactApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ContactApiDiffblueTest {
  @Autowired private ContactApi contactApi;

  @MockBean private EmailTemplatesUtils emailTemplatesUtils;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean private LanguageService languageService;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ContactApi#contact(ContactForm, MerchantStore, Language, HttpServletRequest)}.
   *
   * <p>Method under test: {@link ContactApi#contact(ContactForm, MerchantStore, Language,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ContactApi.contact(ContactForm, MerchantStore, Language, HttpServletRequest)"
  })
  public void testContact() throws Exception {
    // Arrange
    doNothing()
        .when(emailTemplatesUtils)
        .sendContactEmail(
            Mockito.<ContactForm>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Locale>any(),
            Mockito.<String>any());
    when(languageService.toLocale(Mockito.<Language>any(), Mockito.<MerchantStore>any()))
        .thenReturn(Locale.getDefault());

    ContactForm contactForm = new ContactForm();
    contactForm.setComment("Comment");
    contactForm.setEmail("jane.doe@example.org");
    contactForm.setName("Name");
    contactForm.setSubject("Hello from the Dreaming Spires");

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/contact")
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder().findAndAddModules().build().writeValueAsString(contactForm));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(contactApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk());
  }
}
