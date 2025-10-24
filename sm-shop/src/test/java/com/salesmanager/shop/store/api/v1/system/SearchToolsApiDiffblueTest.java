package com.salesmanager.shop.store.api.v1.system;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.user.ReadableUser;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.api.exception.UnauthorizedException;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.search.facade.SearchFacade;
import com.salesmanager.shop.store.controller.user.facade.UserFacade;
import com.sun.security.auth.UserPrincipal;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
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
      SearchToolsApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class SearchToolsApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private RestErrorHandler restErrorHandler;

  @MockBean private SearchFacade searchFacade;

  @Autowired private SearchToolsApi searchToolsApi;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private UserFacade userFacade;

  /**
   * Test {@link SearchToolsApi#contact(MerchantStore, Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link SearchToolsApi#contact(MerchantStore, Language,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity SearchToolsApi.contact(MerchantStore, Language, HttpServletRequest)"
  })
  public void testContact_givenUserFacadeAuthenticatedUserReturnNull() throws Exception {
    // Arrange
    ReadableUser readableUser = new ReadableUser();
    readableUser.setActive(true);
    readableUser.setDefaultLanguage("en");
    readableUser.setEmailAddress("42 Main St");
    readableUser.setFirstName("Jane");
    readableUser.setGroups(new ArrayList<>());
    readableUser.setId(1L);
    readableUser.setLastAccess("Last Access");
    readableUser.setLastName("Doe");
    readableUser.setLoginTime("Login Time");
    readableUser.setMerchant("Merchant");
    readableUser.setPermissions(new ArrayList<>());
    readableUser.setUserName("janedoe");
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.findByUserName(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableUser);
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/system/search/index");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(searchToolsApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link SearchToolsApi#contact(MerchantStore, Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link SearchToolsApi#contact(MerchantStore, Language,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity SearchToolsApi.contact(MerchantStore, Language, HttpServletRequest)"
  })
  public void testContact_givenUserFacadeAuthenticatedUserThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/system/search/index");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(searchToolsApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link SearchToolsApi#contact(MerchantStore, Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} does nothing.
   * </ul>
   *
   * <p>Method under test: {@link SearchToolsApi#contact(MerchantStore, Language,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity SearchToolsApi.contact(MerchantStore, Language, HttpServletRequest)"
  })
  public void testContact_givenUserFacadeAuthorizedGroupDoesNothing() throws Exception {
    // Arrange
    ReadableUser readableUser = new ReadableUser();
    readableUser.setActive(true);
    readableUser.setDefaultLanguage("en");
    readableUser.setEmailAddress("42 Main St");
    readableUser.setFirstName("Jane");
    readableUser.setGroups(new ArrayList<>());
    readableUser.setId(1L);
    readableUser.setLastAccess("Last Access");
    readableUser.setLastName("Doe");
    readableUser.setLoginTime("Login Time");
    readableUser.setMerchant("Merchant");
    readableUser.setPermissions(new ArrayList<>());
    readableUser.setUserName("janedoe");
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.findByUserName(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableUser);
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/system/search/index");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(searchToolsApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link SearchToolsApi#contact(MerchantStore, Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link SearchToolsApi#contact(MerchantStore, Language,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity SearchToolsApi.contact(MerchantStore, Language, HttpServletRequest)"
  })
  public void testContact_givenUserFacadeAuthorizedGroupThrowUnauthorizedException()
      throws Exception {
    // Arrange
    ReadableUser readableUser = new ReadableUser();
    readableUser.setActive(true);
    readableUser.setDefaultLanguage("en");
    readableUser.setEmailAddress("42 Main St");
    readableUser.setFirstName("Jane");
    readableUser.setGroups(new ArrayList<>());
    readableUser.setId(1L);
    readableUser.setLastAccess("Last Access");
    readableUser.setLastName("Doe");
    readableUser.setLoginTime("Login Time");
    readableUser.setMerchant("Merchant");
    readableUser.setPermissions(new ArrayList<>());
    readableUser.setUserName("janedoe");
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.findByUserName(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableUser);
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/system/search/index");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(searchToolsApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link SearchToolsApi#contact(MerchantStore, Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#findByUserName(String, String, Language)}
   *       throw {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link SearchToolsApi#contact(MerchantStore, Language,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity SearchToolsApi.contact(MerchantStore, Language, HttpServletRequest)"
  })
  public void testContact_givenUserFacadeFindByUserNameThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(userFacade.findByUserName(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/system/search/index");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(searchToolsApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }
}
