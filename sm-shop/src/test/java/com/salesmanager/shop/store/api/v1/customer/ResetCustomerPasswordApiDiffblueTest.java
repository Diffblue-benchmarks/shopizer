package com.salesmanager.shop.store.api.v1.customer;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestApiException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.customer.facade.v1.CustomerFacade;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.security.PasswordRequest;
import com.salesmanager.shop.store.security.ResetPasswordRequest;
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
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      ResetCustomerPasswordApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ResetCustomerPasswordApiDiffblueTest {
  @MockBean private CustomerFacade customerFacade;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private ResetCustomerPasswordApi resetCustomerPasswordApi;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ResetCustomerPasswordApi#passwordResetRequest(MerchantStore, Language,
   * ResetPasswordRequest)}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link ResetCustomerPasswordApi#passwordResetRequest(MerchantStore,
   * Language, ResetPasswordRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ResetCustomerPasswordApi.passwordResetRequest(MerchantStore, Language, ResetPasswordRequest)"
  })
  public void testPasswordResetRequest_thenStatusFourHundred() throws Exception {
    // Arrange
    doThrow(new RestApiException("An error occurred"))
        .when(customerFacade)
        .requestPasswordReset(
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    ResetPasswordRequest resetPasswordRequest = new ResetPasswordRequest();
    resetPasswordRequest.setReturnUrl("https://example.org/example");
    resetPasswordRequest.setUsername("janedoe");

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/customer/password/reset/request")
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(resetPasswordRequest));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(resetCustomerPasswordApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400))
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":null,\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ResetCustomerPasswordApi#passwordResetRequest(MerchantStore, Language,
   * ResetPasswordRequest)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ResetCustomerPasswordApi#passwordResetRequest(MerchantStore,
   * Language, ResetPasswordRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ResetCustomerPasswordApi.passwordResetRequest(MerchantStore, Language, ResetPasswordRequest)"
  })
  public void testPasswordResetRequest_thenStatusIsOk() throws Exception {
    // Arrange
    doNothing()
        .when(customerFacade)
        .requestPasswordReset(
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    ResetPasswordRequest resetPasswordRequest = new ResetPasswordRequest();
    resetPasswordRequest.setReturnUrl("https://example.org/example");
    resetPasswordRequest.setUsername("janedoe");

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/customer/password/reset/request")
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(resetPasswordRequest));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(resetCustomerPasswordApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk());
  }

  /**
   * Test {@link ResetCustomerPasswordApi#passwordResetVerify(String, String, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link ResetCustomerPasswordApi#passwordResetVerify(String, String,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ResetCustomerPasswordApi.passwordResetVerify(String, String, MerchantStore, Language)"
  })
  public void testPasswordResetVerify_thenStatusFourHundred() throws Exception {
    // Arrange
    doThrow(new RestApiException("An error occurred"))
        .when(customerFacade)
        .verifyPasswordRequestToken(Mockito.<String>any(), Mockito.<String>any());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/customer/{store}/reset/{token}", "Store", "ABC123");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(resetCustomerPasswordApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400))
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":null,\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ResetCustomerPasswordApi#passwordResetVerify(String, String, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ResetCustomerPasswordApi#passwordResetVerify(String, String,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ResetCustomerPasswordApi.passwordResetVerify(String, String, MerchantStore, Language)"
  })
  public void testPasswordResetVerify_thenStatusIsOk() throws Exception {
    // Arrange
    doNothing()
        .when(customerFacade)
        .verifyPasswordRequestToken(Mockito.<String>any(), Mockito.<String>any());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/customer/{store}/reset/{token}", "Store", "ABC123");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(resetCustomerPasswordApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk());
  }

  /**
   * Test {@link ResetCustomerPasswordApi#changePassword(PasswordRequest, String, String,
   * MerchantStore, Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given empty string.
   *   <li>When {@link PasswordRequest} (default constructor) Password is empty string.
   * </ul>
   *
   * <p>Method under test: {@link ResetCustomerPasswordApi#changePassword(PasswordRequest, String,
   * String, MerchantStore, Language, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ResetCustomerPasswordApi.changePassword(PasswordRequest, String, String, MerchantStore, Language, HttpServletRequest)"
  })
  public void testChangePassword_givenEmptyString_whenPasswordRequestPasswordIsEmptyString()
      throws Exception {
    // Arrange
    doNothing()
        .when(customerFacade)
        .resetPassword(Mockito.<String>any(), Mockito.<String>any(), Mockito.<String>any());

    PasswordRequest passwordRequest = new PasswordRequest();
    passwordRequest.setCurrent("Current");
    passwordRequest.setPassword("");
    passwordRequest.setRepeatPassword("iloveyou");
    passwordRequest.setUsername("janedoe");

    MockHttpServletRequestBuilder postResult =
        MockMvcRequestBuilders.post("/api/v1/customer/{store}/password/{token}", "Store", "ABC123");

    MockHttpServletRequestBuilder requestBuilder =
        postResult
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(passwordRequest));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(resetCustomerPasswordApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400))
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content().string("{\"errorCode\":\"400\",\"message\":\"Password don't match\"}"));
  }

  /**
   * Test {@link ResetCustomerPasswordApi#changePassword(PasswordRequest, String, String,
   * MerchantStore, Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@code ?}.
   *   <li>When {@link PasswordRequest} (default constructor) Password is {@code ?}.
   * </ul>
   *
   * <p>Method under test: {@link ResetCustomerPasswordApi#changePassword(PasswordRequest, String,
   * String, MerchantStore, Language, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ResetCustomerPasswordApi.changePassword(PasswordRequest, String, String, MerchantStore, Language, HttpServletRequest)"
  })
  public void testChangePassword_givenQuestionMark_whenPasswordRequestPasswordIsQuestionMark()
      throws Exception {
    // Arrange
    doNothing()
        .when(customerFacade)
        .resetPassword(Mockito.<String>any(), Mockito.<String>any(), Mockito.<String>any());

    PasswordRequest passwordRequest = new PasswordRequest();
    passwordRequest.setCurrent("Current");
    passwordRequest.setPassword("?");
    passwordRequest.setRepeatPassword("iloveyou");
    passwordRequest.setUsername("janedoe");

    MockHttpServletRequestBuilder postResult =
        MockMvcRequestBuilders.post("/api/v1/customer/{store}/password/{token}", "Store", "ABC123");

    MockHttpServletRequestBuilder requestBuilder =
        postResult
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(passwordRequest));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(resetCustomerPasswordApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400))
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content().string("{\"errorCode\":\"400\",\"message\":\"Password don't match\"}"));
  }

  /**
   * Test {@link ResetCustomerPasswordApi#changePassword(PasswordRequest, String, String,
   * MerchantStore, Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":null,"message":"An error occurred"}}.
   * </ul>
   *
   * <p>Method under test: {@link ResetCustomerPasswordApi#changePassword(PasswordRequest, String,
   * String, MerchantStore, Language, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ResetCustomerPasswordApi.changePassword(PasswordRequest, String, String, MerchantStore, Language, HttpServletRequest)"
  })
  public void testChangePassword_thenContentStringErrorCodeNullMessageAnErrorOccurred()
      throws Exception {
    // Arrange
    doThrow(new RestApiException("An error occurred"))
        .when(customerFacade)
        .resetPassword(Mockito.<String>any(), Mockito.<String>any(), Mockito.<String>any());

    PasswordRequest passwordRequest = new PasswordRequest();
    passwordRequest.setCurrent("Current");
    passwordRequest.setPassword("iloveyou");
    passwordRequest.setRepeatPassword("iloveyou");
    passwordRequest.setUsername("janedoe");

    MockHttpServletRequestBuilder postResult =
        MockMvcRequestBuilders.post("/api/v1/customer/{store}/password/{token}", "Store", "ABC123");

    MockHttpServletRequestBuilder requestBuilder =
        postResult
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(passwordRequest));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(resetCustomerPasswordApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400))
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":null,\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ResetCustomerPasswordApi#changePassword(PasswordRequest, String, String,
   * MerchantStore, Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>When {@link PasswordRequest} (default constructor) Password is {@code iloveyou}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ResetCustomerPasswordApi#changePassword(PasswordRequest, String,
   * String, MerchantStore, Language, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ResetCustomerPasswordApi.changePassword(PasswordRequest, String, String, MerchantStore, Language, HttpServletRequest)"
  })
  public void testChangePassword_whenPasswordRequestPasswordIsIloveyou_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(customerFacade)
        .resetPassword(Mockito.<String>any(), Mockito.<String>any(), Mockito.<String>any());

    PasswordRequest passwordRequest = new PasswordRequest();
    passwordRequest.setCurrent("Current");
    passwordRequest.setPassword("iloveyou");
    passwordRequest.setRepeatPassword("iloveyou");
    passwordRequest.setUsername("janedoe");

    MockHttpServletRequestBuilder postResult =
        MockMvcRequestBuilders.post("/api/v1/customer/{store}/password/{token}", "Store", "ABC123");

    MockHttpServletRequestBuilder requestBuilder =
        postResult
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(passwordRequest));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(resetCustomerPasswordApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk());
  }

  /**
   * Test {@link ResetCustomerPasswordApi#changePassword(PasswordRequest, String, String,
   * MerchantStore, Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>When {@link PasswordRequest} (default constructor) RepeatPassword is empty string.
   * </ul>
   *
   * <p>Method under test: {@link ResetCustomerPasswordApi#changePassword(PasswordRequest, String,
   * String, MerchantStore, Language, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ResetCustomerPasswordApi.changePassword(PasswordRequest, String, String, MerchantStore, Language, HttpServletRequest)"
  })
  public void testChangePassword_whenPasswordRequestRepeatPasswordIsEmptyString() throws Exception {
    // Arrange
    doNothing()
        .when(customerFacade)
        .resetPassword(Mockito.<String>any(), Mockito.<String>any(), Mockito.<String>any());

    PasswordRequest passwordRequest = new PasswordRequest();
    passwordRequest.setCurrent("Current");
    passwordRequest.setPassword("iloveyou");
    passwordRequest.setRepeatPassword("");
    passwordRequest.setUsername("janedoe");

    MockHttpServletRequestBuilder postResult =
        MockMvcRequestBuilders.post("/api/v1/customer/{store}/password/{token}", "Store", "ABC123");

    MockHttpServletRequestBuilder requestBuilder =
        postResult
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(passwordRequest));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(resetCustomerPasswordApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400))
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content().string("{\"errorCode\":\"400\",\"message\":\"Password don't match\"}"));
  }
}
