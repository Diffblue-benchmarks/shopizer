package com.salesmanager.shop.store.api.v1.user;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.security.AuthenticationRequest;
import com.salesmanager.shop.store.security.JWTTokenUtil;
import com.salesmanager.shop.store.security.user.CustomerDetails;
import com.salesmanager.shop.store.security.user.JWTUser;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.PropertySource;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      AuthenticateUserApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@EnableConfigurationProperties
@PropertySource("classpath:application-test.properties")
@RunWith(SpringJUnit4ClassRunner.class)
public class AuthenticateUserApiDiffblueTest {
  @Autowired private AuthenticateUserApi authenticateUserApi;

  @MockBean private AuthenticationManager authenticationManager;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean private JWTTokenUtil jWTTokenUtil;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private UserDetailsService userDetailsService;

  /**
   * Test {@link AuthenticateUserApi#authenticate(AuthenticationRequest)}.
   *
   * <ul>
   *   <li>Given {@link AuthenticationManager} {@link
   *       AuthenticationManager#authenticate(Authentication)} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticateUserApi#authenticate(AuthenticationRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateUserApi.authenticate(AuthenticationRequest)"
  })
  public void testAuthenticate_givenAuthenticationManagerAuthenticateReturnNull() throws Exception {
    // Arrange
    when(jWTTokenUtil.generateToken(Mockito.<UserDetails>any())).thenReturn("ABC123");
    when(authenticationManager.authenticate(Mockito.<Authentication>any())).thenReturn(null);
    CustomerDetails customerDetails = new CustomerDetails("janedoe", "iloveyou", new ArrayList<>());
    when(userDetailsService.loadUserByUsername(Mockito.<String>any())).thenReturn(customerDetails);

    AuthenticationRequest authenticationRequest = new AuthenticationRequest();
    authenticationRequest.setPassword("iloveyou");
    authenticationRequest.setUsername("janedoe");

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(authenticationRequest));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateUserApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound());
  }

  /**
   * Test {@link AuthenticateUserApi#authenticate(AuthenticationRequest)}.
   *
   * <ul>
   *   <li>Given {@link AuthenticationManager} {@link
   *       AuthenticationManager#authenticate(Authentication)} throw {@link
   *       RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticateUserApi#authenticate(AuthenticationRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateUserApi.authenticate(AuthenticationRequest)"
  })
  public void testAuthenticate_givenAuthenticationManagerAuthenticateThrowRuntimeException()
      throws Exception {
    // Arrange
    when(authenticationManager.authenticate(Mockito.<Authentication>any()))
        .thenThrow(new RuntimeException());

    AuthenticationRequest authenticationRequest = new AuthenticationRequest();
    authenticationRequest.setPassword("iloveyou");
    authenticationRequest.setUsername("janedoe");

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(authenticationRequest));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateUserApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound());
  }

  /**
   * Test {@link AuthenticateUserApi#authenticate(AuthenticationRequest)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticateUserApi#authenticate(AuthenticationRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateUserApi.authenticate(AuthenticationRequest)"
  })
  public void testAuthenticate_thenStatusIsOk() throws Exception {
    // Arrange
    when(jWTTokenUtil.generateToken(Mockito.<UserDetails>any())).thenReturn("ABC123");
    when(authenticationManager.authenticate(Mockito.<Authentication>any()))
        .thenReturn(new TestingAuthenticationToken("Principal", "Credentials"));
    ArrayList<GrantedAuthority> authorities = new ArrayList<>();
    Date lastPasswordResetDate =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());

    JWTUser jwtUser =
        new JWTUser(
            1L,
            "janedoe",
            "Jane",
            "Doe",
            "jane.doe@example.org",
            "iloveyou",
            authorities,
            true,
            lastPasswordResetDate);
    when(userDetailsService.loadUserByUsername(Mockito.<String>any())).thenReturn(jwtUser);

    AuthenticationRequest authenticationRequest = new AuthenticationRequest();
    authenticationRequest.setPassword("iloveyou");
    authenticationRequest.setUsername("janedoe");

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(authenticationRequest));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateUserApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"id\":1,\"token\":\"ABC123\"}"));
  }

  /**
   * Test {@link AuthenticateUserApi#authenticate(AuthenticationRequest)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticateUserApi#authenticate(AuthenticationRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateUserApi.authenticate(AuthenticationRequest)"
  })
  public void testAuthenticate_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(authenticationManager.authenticate(Mockito.<Authentication>any()))
        .thenThrow(new BadCredentialsException("?"));

    AuthenticationRequest authenticationRequest = new AuthenticationRequest();
    authenticationRequest.setPassword("iloveyou");
    authenticationRequest.setUsername("janedoe");

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(authenticationRequest));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateUserApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isUnauthorized())
        .andExpect(content().contentType("text/plain;charset=ISO-8859-1"))
        .andExpect(content().string("{\"message\":\"Bad credentials\"}"));
  }

  /**
   * Test {@link AuthenticateUserApi#refreshAndGetAuthenticationToken(HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link
   * AuthenticateUserApi#refreshAndGetAuthenticationToken(HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateUserApi.refreshAndGetAuthenticationToken(HttpServletRequest)"
  })
  public void testRefreshAndGetAuthenticationToken_thenStatusFourHundred() throws Exception {
    // Arrange
    when(jWTTokenUtil.refreshToken(Mockito.<String>any())).thenReturn("ABC123");
    when(jWTTokenUtil.canTokenBeRefreshedWithGrace(Mockito.<String>any(), Mockito.<Date>any()))
        .thenReturn(false);
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any())).thenReturn("janedoe");
    ArrayList<GrantedAuthority> authorities = new ArrayList<>();
    Date lastPasswordResetDate =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());

    JWTUser jwtUser =
        new JWTUser(
            1L,
            "janedoe",
            "Jane",
            "Doe",
            "jane.doe@example.org",
            "iloveyou",
            authorities,
            true,
            lastPasswordResetDate);
    when(userDetailsService.loadUserByUsername(Mockito.<String>any())).thenReturn(jwtUser);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/refresh");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateUserApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400));
  }

  /**
   * Test {@link AuthenticateUserApi#refreshAndGetAuthenticationToken(HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link
   * AuthenticateUserApi#refreshAndGetAuthenticationToken(HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateUserApi.refreshAndGetAuthenticationToken(HttpServletRequest)"
  })
  public void testRefreshAndGetAuthenticationToken_thenStatusIsOk() throws Exception {
    // Arrange
    when(jWTTokenUtil.refreshToken(Mockito.<String>any())).thenReturn("ABC123");
    when(jWTTokenUtil.canTokenBeRefreshedWithGrace(Mockito.<String>any(), Mockito.<Date>any()))
        .thenReturn(true);
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any())).thenReturn("janedoe");
    ArrayList<GrantedAuthority> authorities = new ArrayList<>();
    Date lastPasswordResetDate =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());

    JWTUser jwtUser =
        new JWTUser(
            1L,
            "janedoe",
            "Jane",
            "Doe",
            "jane.doe@example.org",
            "iloveyou",
            authorities,
            true,
            lastPasswordResetDate);
    when(userDetailsService.loadUserByUsername(Mockito.<String>any())).thenReturn(jwtUser);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/refresh");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateUserApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"id\":1,\"token\":\"ABC123\"}"));
  }
}
