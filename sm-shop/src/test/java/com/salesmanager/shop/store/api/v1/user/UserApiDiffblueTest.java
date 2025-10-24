package com.salesmanager.shop.store.api.v1.user;

import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.user.UserCriteria;
import com.salesmanager.shop.model.entity.UniqueEntity;
import com.salesmanager.shop.model.user.PersistableUser;
import com.salesmanager.shop.model.user.ReadableUser;
import com.salesmanager.shop.model.user.ReadableUserList;
import com.salesmanager.shop.model.user.UserPassword;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.api.exception.UnauthorizedException;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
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
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      UserApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class UserApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @Autowired private UserApi userApi;

  @MockBean private UserFacade userFacade;

  /**
   * Test {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link ReadableUser} (default constructor) Active is {@code true}.
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableUser UserApi.get(MerchantStore, Language, Long, HttpServletRequest)"})
  public void testGet_givenReadableUserActiveIsTrue_whenOne_thenStatusIsOk() throws Exception {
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
    when(userFacade.findById(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableUser);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"emailAddress\":\"42 Main St\",\"defaultLanguage\":\"en\",\"userName"
                        + "\":\"janedoe\",\"active\":true,\"lastAccess\":\"Last Access\",\"loginTime\":\"Login Time\",\"merchant\":\"Merchant\","
                        + "\"permissions\":[],\"groups\":[]}"));
  }

  /**
   * Test {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code
   *       Authenticated User}.
   *   <li>When one.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableUser UserApi.get(MerchantStore, Language, Long, HttpServletRequest)"})
  public void testGet_givenUserFacadeAuthenticatedUserReturnAuthenticatedUser_whenOne()
      throws Exception {
    // Arrange
    when(userFacade.findById(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>When one.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableUser UserApi.get(MerchantStore, Language, Long, HttpServletRequest)"})
  public void testGet_givenUserFacadeAuthenticatedUserReturnNull_whenOne() throws Exception {
    // Arrange
    when(userFacade.findById(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   *   <li>When one.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableUser UserApi.get(MerchantStore, Language, Long, HttpServletRequest)"})
  public void testGet_givenUserFacadeAuthenticatedUserThrowUnauthorizedException_whenOne()
      throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedStore(String, String)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   *   <li>When empty string.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableUser UserApi.get(MerchantStore, Language, Long, HttpServletRequest)"})
  public void testGet_givenUserFacadeAuthorizedStoreThrowUnauthorizedException_whenEmptyString()
      throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.findById(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users/{id}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedStore(String, String)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   *   <li>When empty string.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableUser UserApi.get(MerchantStore, Language, Long, HttpServletRequest)"})
  public void testGet_givenUserFacadeAuthorizedStoreThrowUnauthorizedException_whenEmptyString2()
      throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.findById(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users/{id}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#userInRoles(String, List)} return {@code
   *       false}.
   *   <li>When empty string.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableUser UserApi.get(MerchantStore, Language, Long, HttpServletRequest)"})
  public void testGet_givenUserFacadeUserInRolesReturnFalse_whenEmptyString() throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(false);
    when(userFacade.findById(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users/{id}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#userInRoles(String, List)} return {@code
   *       true}.
   *   <li>When empty string.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#get(MerchantStore, Language, Long, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableUser UserApi.get(MerchantStore, Language, Long, HttpServletRequest)"})
  public void testGet_givenUserFacadeUserInRolesReturnTrue_whenEmptyString() throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(true);
    when(userFacade.findById(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users/{id}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#create(MerchantStore, Language, PersistableUser, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link ReadableUser} (default constructor) Active is {@code true}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#create(MerchantStore, Language, PersistableUser,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUser UserApi.create(MerchantStore, Language, PersistableUser, HttpServletRequest)"
  })
  public void testCreate_givenReadableUserActiveIsTrue_thenStatusIsOk() throws Exception {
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
    when(userFacade.create(Mockito.<PersistableUser>any(), Mockito.<MerchantStore>any()))
        .thenReturn(readableUser);
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(true);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableUser persistableUser = new PersistableUser();
    persistableUser.setActive(true);
    persistableUser.setDefaultLanguage("en");
    persistableUser.setEmailAddress("42 Main St");
    persistableUser.setFirstName("Jane");
    persistableUser.setGroups(new ArrayList<>());
    persistableUser.setId(1L);
    persistableUser.setLastName("Doe");
    persistableUser.setPassword("iloveyou");
    persistableUser.setRepeatPassword("iloveyou");
    persistableUser.setStore("Store");
    persistableUser.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/user/")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"emailAddress\":\"42 Main St\",\"defaultLanguage\":\"en\",\"userName"
                        + "\":\"janedoe\",\"active\":true,\"lastAccess\":\"Last Access\",\"loginTime\":\"Login Time\",\"merchant\":\"Merchant\","
                        + "\"permissions\":[],\"groups\":[]}"));
  }

  /**
   * Test {@link UserApi#create(MerchantStore, Language, PersistableUser, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#create(MerchantStore, Language, PersistableUser,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUser UserApi.create(MerchantStore, Language, PersistableUser, HttpServletRequest)"
  })
  public void testCreate_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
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
    when(userFacade.create(Mockito.<PersistableUser>any(), Mockito.<MerchantStore>any()))
        .thenReturn(readableUser);
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(true);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);

    PersistableUser persistableUser = new PersistableUser();
    persistableUser.setActive(true);
    persistableUser.setDefaultLanguage("en");
    persistableUser.setEmailAddress("42 Main St");
    persistableUser.setFirstName("Jane");
    persistableUser.setGroups(new ArrayList<>());
    persistableUser.setId(1L);
    persistableUser.setLastName("Doe");
    persistableUser.setPassword("iloveyou");
    persistableUser.setRepeatPassword("iloveyou");
    persistableUser.setStore("Store");
    persistableUser.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/user/")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#create(MerchantStore, Language, PersistableUser, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#create(MerchantStore, Language, PersistableUser,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUser UserApi.create(MerchantStore, Language, PersistableUser, HttpServletRequest)"
  })
  public void testCreate_givenUserFacadeAuthenticatedUserThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());

    PersistableUser persistableUser = new PersistableUser();
    persistableUser.setActive(true);
    persistableUser.setDefaultLanguage("en");
    persistableUser.setEmailAddress("42 Main St");
    persistableUser.setFirstName("Jane");
    persistableUser.setGroups(new ArrayList<>());
    persistableUser.setId(1L);
    persistableUser.setLastName("Doe");
    persistableUser.setPassword("iloveyou");
    persistableUser.setRepeatPassword("iloveyou");
    persistableUser.setStore("Store");
    persistableUser.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/user/")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#create(MerchantStore, Language, PersistableUser, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedStore(String, String)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#create(MerchantStore, Language, PersistableUser,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUser UserApi.create(MerchantStore, Language, PersistableUser, HttpServletRequest)"
  })
  public void testCreate_givenUserFacadeAuthorizedStoreThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableUser persistableUser = new PersistableUser();
    persistableUser.setActive(true);
    persistableUser.setDefaultLanguage("en");
    persistableUser.setEmailAddress("42 Main St");
    persistableUser.setFirstName("Jane");
    persistableUser.setGroups(new ArrayList<>());
    persistableUser.setId(1L);
    persistableUser.setLastName("Doe");
    persistableUser.setPassword("iloveyou");
    persistableUser.setRepeatPassword("iloveyou");
    persistableUser.setStore("Store");
    persistableUser.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/user/")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#create(MerchantStore, Language, PersistableUser, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#create(PersistableUser, MerchantStore)} throw
   *       {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#create(MerchantStore, Language, PersistableUser,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUser UserApi.create(MerchantStore, Language, PersistableUser, HttpServletRequest)"
  })
  public void testCreate_givenUserFacadeCreateThrowUnauthorizedException() throws Exception {
    // Arrange
    when(userFacade.create(Mockito.<PersistableUser>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(true);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableUser persistableUser = new PersistableUser();
    persistableUser.setActive(true);
    persistableUser.setDefaultLanguage("en");
    persistableUser.setEmailAddress("42 Main St");
    persistableUser.setFirstName("Jane");
    persistableUser.setGroups(new ArrayList<>());
    persistableUser.setId(1L);
    persistableUser.setLastName("Doe");
    persistableUser.setPassword("iloveyou");
    persistableUser.setRepeatPassword("iloveyou");
    persistableUser.setStore("Store");
    persistableUser.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/user/")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#create(MerchantStore, Language, PersistableUser, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#userInRoles(String, List)} return {@code
   *       false}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#create(MerchantStore, Language, PersistableUser,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUser UserApi.create(MerchantStore, Language, PersistableUser, HttpServletRequest)"
  })
  public void testCreate_givenUserFacadeUserInRolesReturnFalse_thenStatusIsOk() throws Exception {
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
    when(userFacade.create(Mockito.<PersistableUser>any(), Mockito.<MerchantStore>any()))
        .thenReturn(readableUser);
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(false);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableUser persistableUser = new PersistableUser();
    persistableUser.setActive(true);
    persistableUser.setDefaultLanguage("en");
    persistableUser.setEmailAddress("42 Main St");
    persistableUser.setFirstName("Jane");
    persistableUser.setGroups(new ArrayList<>());
    persistableUser.setId(1L);
    persistableUser.setLastName("Doe");
    persistableUser.setPassword("iloveyou");
    persistableUser.setRepeatPassword("iloveyou");
    persistableUser.setStore("Store");
    persistableUser.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/user/")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"emailAddress\":\"42 Main St\",\"defaultLanguage\":\"en\",\"userName"
                        + "\":\"janedoe\",\"active\":true,\"lastAccess\":\"Last Access\",\"loginTime\":\"Login Time\",\"merchant\":\"Merchant\","
                        + "\"permissions\":[],\"groups\":[]}"));
  }

  /**
   * Test {@link UserApi#update(PersistableUser, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ReadableUser} (default constructor) Active is {@code true}.
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#update(PersistableUser, Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableUser UserApi.update(PersistableUser, Long, MerchantStore, Language)"})
  public void testUpdate_givenReadableUserActiveIsTrue_whenOne_thenStatusIsOk() throws Exception {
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
    when(userFacade.update(
            Mockito.<Long>any(),
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<PersistableUser>any()))
        .thenReturn(readableUser);
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(userFacade)
        .authorizedGroups(Mockito.<String>any(), Mockito.<PersistableUser>any());

    PersistableUser persistableUser = new PersistableUser();
    persistableUser.setActive(true);
    persistableUser.setDefaultLanguage("en");
    persistableUser.setEmailAddress("42 Main St");
    persistableUser.setFirstName("Jane");
    persistableUser.setGroups(new ArrayList<>());
    persistableUser.setId(1L);
    persistableUser.setLastName("Doe");
    persistableUser.setPassword("iloveyou");
    persistableUser.setRepeatPassword("iloveyou");
    persistableUser.setStore("Store");
    persistableUser.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/user/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"emailAddress\":\"42 Main St\",\"defaultLanguage\":\"en\",\"userName"
                        + "\":\"janedoe\",\"active\":true,\"lastAccess\":\"Last Access\",\"loginTime\":\"Login Time\",\"merchant\":\"Merchant\","
                        + "\"permissions\":[],\"groups\":[]}"));
  }

  /**
   * Test {@link UserApi#update(PersistableUser, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#update(PersistableUser, Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableUser UserApi.update(PersistableUser, Long, MerchantStore, Language)"})
  public void testUpdate_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    when(userFacade.update(
            Mockito.<Long>any(),
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<PersistableUser>any()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroups(Mockito.<String>any(), Mockito.<PersistableUser>any());

    PersistableUser persistableUser = new PersistableUser();
    persistableUser.setActive(true);
    persistableUser.setDefaultLanguage("en");
    persistableUser.setEmailAddress("42 Main St");
    persistableUser.setFirstName("Jane");
    persistableUser.setGroups(new ArrayList<>());
    persistableUser.setId(1L);
    persistableUser.setLastName("Doe");
    persistableUser.setPassword("iloveyou");
    persistableUser.setRepeatPassword("iloveyou");
    persistableUser.setStore("Store");
    persistableUser.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/user/{id}", "Uri Vars", "Uri Vars")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"UriVars\\\","
                        + " For input string: \\\"UriVars\\\"\"}"));
  }

  /**
   * Test {@link UserApi#update(PersistableUser, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#update(PersistableUser, Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableUser UserApi.update(PersistableUser, Long, MerchantStore, Language)"})
  public void testUpdate_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(userFacade.update(
            Mockito.<Long>any(),
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<PersistableUser>any()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroups(Mockito.<String>any(), Mockito.<PersistableUser>any());

    PersistableUser persistableUser = new PersistableUser();
    persistableUser.setActive(true);
    persistableUser.setDefaultLanguage("en");
    persistableUser.setEmailAddress("42 Main St");
    persistableUser.setFirstName("Jane");
    persistableUser.setGroups(new ArrayList<>());
    persistableUser.setId(1L);
    persistableUser.setLastName("Doe");
    persistableUser.setPassword("iloveyou");
    persistableUser.setRepeatPassword("iloveyou");
    persistableUser.setStore("Store");
    persistableUser.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/user/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#password(UserPassword, Long)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#password(UserPassword, Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.password(UserPassword, Long)"})
  public void testPassword_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    doNothing()
        .when(userFacade)
        .changePassword(Mockito.<Long>any(), Mockito.<String>any(), Mockito.<UserPassword>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    UserPassword userPassword = new UserPassword();
    userPassword.setChangePassword("iloveyou");
    userPassword.setPassword("iloveyou");
    String content = new ObjectMapper().writeValueAsString(userPassword);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/user/{id}/password", "Uri Vars", "Uri Vars")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"UriVars\\\","
                        + " For input string: \\\"UriVars\\\"\"}"));
  }

  /**
   * Test {@link UserApi#password(UserPassword, Long)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#password(UserPassword, Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.password(UserPassword, Long)"})
  public void testPassword_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    doNothing()
        .when(userFacade)
        .changePassword(Mockito.<Long>any(), Mockito.<String>any(), Mockito.<UserPassword>any());
    when(userFacade.authenticatedUser()).thenReturn(null);

    UserPassword userPassword = new UserPassword();
    userPassword.setChangePassword("iloveyou");
    userPassword.setPassword("iloveyou");
    String content = new ObjectMapper().writeValueAsString(userPassword);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/user/{id}/password", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#password(UserPassword, Long)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#password(UserPassword, Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.password(UserPassword, Long)"})
  public void testPassword_givenUserFacadeAuthenticatedUserThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());

    UserPassword userPassword = new UserPassword();
    userPassword.setChangePassword("iloveyou");
    userPassword.setPassword("iloveyou");
    String content = new ObjectMapper().writeValueAsString(userPassword);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/user/{id}/password", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#password(UserPassword, Long)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#changePassword(Long, String, UserPassword)}
   *       does nothing.
   *   <li>When one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#password(UserPassword, Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.password(UserPassword, Long)"})
  public void testPassword_givenUserFacadeChangePasswordDoesNothing_whenOne_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(userFacade)
        .changePassword(Mockito.<Long>any(), Mockito.<String>any(), Mockito.<UserPassword>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    UserPassword userPassword = new UserPassword();
    userPassword.setChangePassword("iloveyou");
    userPassword.setPassword("iloveyou");
    String content = new ObjectMapper().writeValueAsString(userPassword);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/user/{id}/password", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link UserApi#password(UserPassword, Long)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#changePassword(Long, String, UserPassword)}
   *       throw {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#password(UserPassword, Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.password(UserPassword, Long)"})
  public void testPassword_givenUserFacadeChangePasswordThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .changePassword(Mockito.<Long>any(), Mockito.<String>any(), Mockito.<UserPassword>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    UserPassword userPassword = new UserPassword();
    userPassword.setChangePassword("iloveyou");
    userPassword.setPassword("iloveyou");
    String content = new ObjectMapper().writeValueAsString(userPassword);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/user/{id}/password", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}.
   *
   * <ul>
   *   <li>Given {@link ReadableUserList} (default constructor) Data is {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUserList UserApi.list(MerchantStore, Language, Integer, Integer, String)"
  })
  public void testList_givenReadableUserListDataIsArrayList_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableUserList readableUserList = new ReadableUserList();
    readableUserList.setData(new ArrayList<>());
    readableUserList.setNumber(10);
    readableUserList.setRecordsFiltered(1);
    readableUserList.setRecordsTotal(1L);
    readableUserList.setTotalPages(3);
    when(userFacade.listByCriteria(
            Mockito.<UserCriteria>any(), anyInt(), anyInt(), Mockito.<Language>any()))
        .thenReturn(readableUserList);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(true);
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"data\":[]}"));
  }

  /**
   * Test {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUserList UserApi.list(MerchantStore, Language, Integer, Integer, String)"
  })
  public void testList_givenUserFacadeAuthenticatedUserReturnNull() throws Exception {
    // Arrange
    when(userFacade.listByCriteria(
            Mockito.<UserCriteria>any(), anyInt(), anyInt(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(true);
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUserList UserApi.list(MerchantStore, Language, Integer, Integer, String)"
  })
  public void testList_givenUserFacadeAuthenticatedUserThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedStore(String, String)} return {@code
   *       false}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUserList UserApi.list(MerchantStore, Language, Integer, Integer, String)"
  })
  public void testList_givenUserFacadeAuthorizedStoreReturnFalse_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    when(userFacade.listByCriteria(
            Mockito.<UserCriteria>any(), anyInt(), anyInt(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenReturn(false);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(false);
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"));
  }

  /**
   * Test {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedStore(String, String)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUserList UserApi.list(MerchantStore, Language, Integer, Integer, String)"
  })
  public void testList_givenUserFacadeAuthorizedStoreThrowUnauthorizedException() throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#userInRoles(String, List)} return {@code
   *       false}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUserList UserApi.list(MerchantStore, Language, Integer, Integer, String)"
  })
  public void testList_givenUserFacadeUserInRolesReturnFalse() throws Exception {
    // Arrange
    when(userFacade.listByCriteria(
            Mockito.<UserCriteria>any(), anyInt(), anyInt(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(false);
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#userInRoles(String, List)} return {@code
   *       true}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUserList UserApi.list(MerchantStore, Language, Integer, Integer, String)"
  })
  public void testList_givenUserFacadeUserInRolesReturnTrue() throws Exception {
    // Arrange
    when(userFacade.listByCriteria(
            Mockito.<UserCriteria>any(), anyInt(), anyInt(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(true);
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#userInRoles(String, List)} return {@code
   *       true}.
   *   <li>When empty string.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUserList UserApi.list(MerchantStore, Language, Integer, Integer, String)"
  })
  public void testList_givenUserFacadeUserInRolesReturnTrue_whenEmptyString() throws Exception {
    // Arrange
    when(userFacade.listByCriteria(
            Mockito.<UserCriteria>any(), anyInt(), anyInt(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(true);
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users").param("emailAddress", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#userInRoles(String, List)} return {@code
   *       true}.
   *   <li>When {@code foo}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#list(MerchantStore, Language, Integer, Integer, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableUserList UserApi.list(MerchantStore, Language, Integer, Integer, String)"
  })
  public void testList_givenUserFacadeUserInRolesReturnTrue_whenFoo() throws Exception {
    // Arrange
    when(userFacade.listByCriteria(
            Mockito.<UserCriteria>any(), anyInt(), anyInt(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(true);
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/users").param("emailAddress", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#updateEnabled(Long, PersistableUser, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#updateEnabled(Long, PersistableUser, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.updateEnabled(Long, PersistableUser, MerchantStore)"})
  public void testUpdateEnabled_givenUserFacadeAuthenticatedUserReturnNull() throws Exception {
    // Arrange
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .updateEnabled(Mockito.<MerchantStore>any(), Mockito.<PersistableUser>any());
    when(userFacade.authenticatedUser()).thenReturn(null);

    PersistableUser persistableUser = new PersistableUser();
    persistableUser.setActive(true);
    persistableUser.setDefaultLanguage("en");
    persistableUser.setEmailAddress("42 Main St");
    persistableUser.setFirstName("Jane");
    persistableUser.setGroups(new ArrayList<>());
    persistableUser.setId(1L);
    persistableUser.setLastName("Doe");
    persistableUser.setPassword("iloveyou");
    persistableUser.setRepeatPassword("iloveyou");
    persistableUser.setStore("Store");
    persistableUser.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/user/{id}/enabled", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#updateEnabled(Long, PersistableUser, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#updateEnabled(Long, PersistableUser, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.updateEnabled(Long, PersistableUser, MerchantStore)"})
  public void testUpdateEnabled_givenUserFacadeAuthenticatedUserThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());

    PersistableUser persistableUser = new PersistableUser();
    persistableUser.setActive(true);
    persistableUser.setDefaultLanguage("en");
    persistableUser.setEmailAddress("42 Main St");
    persistableUser.setFirstName("Jane");
    persistableUser.setGroups(new ArrayList<>());
    persistableUser.setId(1L);
    persistableUser.setLastName("Doe");
    persistableUser.setPassword("iloveyou");
    persistableUser.setRepeatPassword("iloveyou");
    persistableUser.setStore("Store");
    persistableUser.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/user/{id}/enabled", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#updateEnabled(Long, PersistableUser, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#updateEnabled(Long, PersistableUser, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.updateEnabled(Long, PersistableUser, MerchantStore)"})
  public void testUpdateEnabled_givenUserFacadeAuthorizedGroupDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    doNothing()
        .when(userFacade)
        .updateEnabled(Mockito.<MerchantStore>any(), Mockito.<PersistableUser>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableUser persistableUser = new PersistableUser();
    persistableUser.setActive(true);
    persistableUser.setDefaultLanguage("en");
    persistableUser.setEmailAddress("42 Main St");
    persistableUser.setFirstName("Jane");
    persistableUser.setGroups(new ArrayList<>());
    persistableUser.setId(1L);
    persistableUser.setLastName("Doe");
    persistableUser.setPassword("iloveyou");
    persistableUser.setRepeatPassword("iloveyou");
    persistableUser.setStore("Store");
    persistableUser.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/user/{id}/enabled", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link UserApi#updateEnabled(Long, PersistableUser, MerchantStore)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#updateEnabled(Long, PersistableUser, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.updateEnabled(Long, PersistableUser, MerchantStore)"})
  public void testUpdateEnabled_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .updateEnabled(Mockito.<MerchantStore>any(), Mockito.<PersistableUser>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableUser persistableUser = new PersistableUser();
    persistableUser.setActive(true);
    persistableUser.setDefaultLanguage("en");
    persistableUser.setEmailAddress("42 Main St");
    persistableUser.setFirstName("Jane");
    persistableUser.setGroups(new ArrayList<>());
    persistableUser.setId(1L);
    persistableUser.setLastName("Doe");
    persistableUser.setPassword("iloveyou");
    persistableUser.setRepeatPassword("iloveyou");
    persistableUser.setStore("Store");
    persistableUser.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/user/{id}/enabled", "Uri Vars", "Uri Vars")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"UriVars\\\","
                        + " For input string: \\\"UriVars\\\"\"}"));
  }

  /**
   * Test {@link UserApi#updateEnabled(Long, PersistableUser, MerchantStore)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#updateEnabled(Long, PersistableUser, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.updateEnabled(Long, PersistableUser, MerchantStore)"})
  public void testUpdateEnabled_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .updateEnabled(Mockito.<MerchantStore>any(), Mockito.<PersistableUser>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableUser persistableUser = new PersistableUser();
    persistableUser.setActive(true);
    persistableUser.setDefaultLanguage("en");
    persistableUser.setEmailAddress("42 Main St");
    persistableUser.setFirstName("Jane");
    persistableUser.setGroups(new ArrayList<>());
    persistableUser.setId(1L);
    persistableUser.setLastName("Doe");
    persistableUser.setPassword("iloveyou");
    persistableUser.setRepeatPassword("iloveyou");
    persistableUser.setStore("Store");
    persistableUser.setUserName("janedoe");
    String content = new ObjectMapper().writeValueAsString(persistableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/user/{id}/enabled", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#delete(MerchantStore, Language, Long, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#delete(MerchantStore, Language, Long, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.delete(MerchantStore, Language, Long, HttpServletRequest)"})
  public void testDelete_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .delete(Mockito.<Long>any(), Mockito.<String>any());
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/user/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#delete(MerchantStore, Language, Long, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#delete(MerchantStore, Language, Long, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.delete(MerchantStore, Language, Long, HttpServletRequest)"})
  public void testDelete_givenUserFacadeAuthenticatedUserThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/user/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#delete(MerchantStore, Language, Long, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedStore(String, String)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#delete(MerchantStore, Language, Long, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.delete(MerchantStore, Language, Long, HttpServletRequest)"})
  public void testDelete_givenUserFacadeAuthorizedStoreThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .delete(Mockito.<Long>any(), Mockito.<String>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/user/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#delete(MerchantStore, Language, Long, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#userInRoles(String, List)} return {@code
   *       false}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#delete(MerchantStore, Language, Long, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.delete(MerchantStore, Language, Long, HttpServletRequest)"})
  public void testDelete_givenUserFacadeUserInRolesReturnFalse_thenStatusIsOk() throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(false);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    doNothing().when(userFacade).delete(Mockito.<Long>any(), Mockito.<String>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/user/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link UserApi#delete(MerchantStore, Language, Long, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#userInRoles(String, List)} return {@code
   *       true}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#delete(MerchantStore, Language, Long, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserApi.delete(MerchantStore, Language, Long, HttpServletRequest)"})
  public void testDelete_givenUserFacadeUserInRolesReturnTrue_thenStatusIsOk() throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(true);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    doNothing().when(userFacade).delete(Mockito.<Long>any(), Mockito.<String>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/user/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link UserApi#exists(MerchantStore, Language, UniqueEntity)}.
   *
   * <ul>
   *   <li>Given {@link ReadableUser} (default constructor) Active is {@code true}.
   *   <li>Then content string {@code {"exists":true}}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#exists(MerchantStore, Language, UniqueEntity)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity UserApi.exists(MerchantStore, Language, UniqueEntity)"
  })
  public void testExists_givenReadableUserActiveIsTrue_thenContentStringExistsTrue()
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
    when(userFacade.findByUserName(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableUser);

    UniqueEntity uniqueEntity = new UniqueEntity();
    uniqueEntity.setMerchant("Merchant");
    uniqueEntity.setUnique("Unique");
    String content = new ObjectMapper().writeValueAsString(uniqueEntity);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/user/unique")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link UserApi#exists(MerchantStore, Language, UniqueEntity)}.
   *
   * <ul>
   *   <li>Then content string {@code {"exists":false}}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#exists(MerchantStore, Language, UniqueEntity)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity UserApi.exists(MerchantStore, Language, UniqueEntity)"
  })
  public void testExists_thenContentStringExistsFalse() throws Exception {
    // Arrange
    when(userFacade.findByUserName(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    UniqueEntity uniqueEntity = new UniqueEntity();
    uniqueEntity.setMerchant("Merchant");
    uniqueEntity.setUnique("Unique");
    String content = new ObjectMapper().writeValueAsString(uniqueEntity);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/user/unique")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":false}"));
  }

  /**
   * Test {@link UserApi#exists(MerchantStore, Language, UniqueEntity)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#exists(MerchantStore, Language, UniqueEntity)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity UserApi.exists(MerchantStore, Language, UniqueEntity)"
  })
  public void testExists_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(userFacade.findByUserName(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());

    UniqueEntity uniqueEntity = new UniqueEntity();
    uniqueEntity.setMerchant("Merchant");
    uniqueEntity.setUnique("Unique");
    String content = new ObjectMapper().writeValueAsString(uniqueEntity);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/user/unique")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
   * Test {@link UserApi#getAuthUser(Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link ReadableUser} (default constructor) Active is {@code true}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#getAuthUser(Language, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableUser UserApi.getAuthUser(Language, HttpServletRequest)"})
  public void testGetAuthUser_givenReadableUserActiveIsTrue_thenStatusIsOk() throws Exception {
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
    when(userFacade.findByUserName(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/user/profile");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"emailAddress\":\"42 Main St\",\"defaultLanguage\":\"en\",\"userName"
                        + "\":\"janedoe\",\"active\":true,\"lastAccess\":\"Last Access\",\"loginTime\":\"Login Time\",\"merchant\":\"Merchant\","
                        + "\"permissions\":[],\"groups\":[]}"));
  }

  /**
   * Test {@link UserApi#getAuthUser(Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"401","message":"User principal not not
   *       active"}}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#getAuthUser(Language, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableUser UserApi.getAuthUser(Language, HttpServletRequest)"})
  public void testGetAuthUser_thenContentStringErrorCode401MessageUserPrincipalNotNotActive()
      throws Exception {
    // Arrange
    ReadableUser readableUser = new ReadableUser();
    readableUser.setActive(false);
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
    when(userFacade.findByUserName(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableUser);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/user/profile");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"401\",\"message\":\"User principal not not active\"}"));
  }

  /**
   * Test {@link UserApi#getAuthUser(Language, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":null,"message":"Not authorized"}}.
   * </ul>
   *
   * <p>Method under test: {@link UserApi#getAuthUser(Language, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableUser UserApi.getAuthUser(Language, HttpServletRequest)"})
  public void testGetAuthUser_thenContentStringErrorCodeNullMessageNotAuthorized()
      throws Exception {
    // Arrange
    when(userFacade.findByUserName(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/user/profile");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(userApi)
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
