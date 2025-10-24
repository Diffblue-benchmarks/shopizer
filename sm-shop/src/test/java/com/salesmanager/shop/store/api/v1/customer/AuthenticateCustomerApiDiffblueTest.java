package com.salesmanager.shop.store.api.v1.customer;

import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.GenericRuntimeException;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.customer.facade.CustomerFacade;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.store.facade.StoreFacade;
import com.salesmanager.shop.store.controller.user.facade.UserFacade;
import com.salesmanager.shop.store.security.AuthenticationRequest;
import com.salesmanager.shop.store.security.JWTTokenUtil;
import com.salesmanager.shop.store.security.PasswordRequest;
import com.salesmanager.shop.store.security.user.CustomerDetails;
import com.salesmanager.shop.store.security.user.JWTUser;
import com.salesmanager.shop.utils.AuthorizationUtils;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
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
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      AuthenticateCustomerApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@EnableConfigurationProperties
@PropertySource("classpath:application-test.properties")
@RunWith(SpringJUnit4ClassRunner.class)
public class AuthenticateCustomerApiDiffblueTest {
  @Autowired private AuthenticateCustomerApi authenticateCustomerApi;

  @MockBean private AuthenticationManager authenticationManager;

  @MockBean private AuthorizationUtils authorizationUtils;

  @MockBean private CustomerFacade customerFacade;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean private JWTTokenUtil jWTTokenUtil;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private StoreFacade storeFacade;

  @MockBean private UserDetailsService userDetailsService;

  @MockBean private UserFacade userFacade;

  /**
   * Test {@link AuthenticateCustomerApi#authenticate(AuthenticationRequest)}.
   *
   * <p>Method under test: {@link AuthenticateCustomerApi#authenticate(AuthenticationRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateCustomerApi.authenticate(AuthenticationRequest)"
  })
  public void testAuthenticate() throws Exception {
    // Arrange
    when(authenticationManager.authenticate(Mockito.<Authentication>any()))
        .thenThrow(new GenericRuntimeException("An error occurred"));

    AuthenticationRequest authenticationRequest = new AuthenticationRequest();
    authenticationRequest.setPassword("iloveyou");
    authenticationRequest.setUsername("janedoe");
    String content = new ObjectMapper().writeValueAsString(authenticationRequest);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/customer/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateCustomerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError());
  }

  /**
   * Test {@link AuthenticateCustomerApi#authenticate(AuthenticationRequest)}.
   *
   * <ul>
   *   <li>Given {@link AuthenticationManager} {@link
   *       AuthenticationManager#authenticate(Authentication)} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticateCustomerApi#authenticate(AuthenticationRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateCustomerApi.authenticate(AuthenticationRequest)"
  })
  public void testAuthenticate_givenAuthenticationManagerAuthenticateReturnNull() throws Exception {
    // Arrange
    when(jWTTokenUtil.generateToken(Mockito.<UserDetails>any())).thenReturn("ABC123");
    when(authenticationManager.authenticate(Mockito.<Authentication>any())).thenReturn(null);
    when(userDetailsService.loadUserByUsername(Mockito.<String>any()))
        .thenReturn(new CustomerDetails("janedoe", "iloveyou", new ArrayList<>()));

    AuthenticationRequest authenticationRequest = new AuthenticationRequest();
    authenticationRequest.setPassword("iloveyou");
    authenticationRequest.setUsername("janedoe");
    String content = new ObjectMapper().writeValueAsString(authenticationRequest);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/customer/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateCustomerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError());
  }

  /**
   * Test {@link AuthenticateCustomerApi#authenticate(AuthenticationRequest)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticateCustomerApi#authenticate(AuthenticationRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateCustomerApi.authenticate(AuthenticationRequest)"
  })
  public void testAuthenticate_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(jWTTokenUtil.generateToken(Mockito.<UserDetails>any())).thenReturn("ABC123");
    when(authenticationManager.authenticate(Mockito.<Authentication>any()))
        .thenReturn(new TestingAuthenticationToken("Principal", "Credentials"));
    when(userDetailsService.loadUserByUsername(Mockito.<String>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    AuthenticationRequest authenticationRequest = new AuthenticationRequest();
    authenticationRequest.setPassword("iloveyou");
    authenticationRequest.setUsername("janedoe");
    String content = new ObjectMapper().writeValueAsString(authenticationRequest);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/customer/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateCustomerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link AuthenticateCustomerApi#authenticate(AuthenticationRequest)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticateCustomerApi#authenticate(AuthenticationRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateCustomerApi.authenticate(AuthenticationRequest)"
  })
  public void testAuthenticate_thenStatusIsOk() throws Exception {
    // Arrange
    when(jWTTokenUtil.generateToken(Mockito.<UserDetails>any())).thenReturn("ABC123");
    when(authenticationManager.authenticate(Mockito.<Authentication>any()))
        .thenReturn(new TestingAuthenticationToken("Principal", "Credentials"));
    ArrayList<GrantedAuthority> authorities = new ArrayList<>();
    when(userDetailsService.loadUserByUsername(Mockito.<String>any()))
        .thenReturn(
            new JWTUser(
                1L,
                "janedoe",
                "Jane",
                "Doe",
                "jane.doe@example.org",
                "iloveyou",
                authorities,
                true,
                Date.from(
                    LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant())));

    AuthenticationRequest authenticationRequest = new AuthenticationRequest();
    authenticationRequest.setPassword("iloveyou");
    authenticationRequest.setUsername("janedoe");
    String content = new ObjectMapper().writeValueAsString(authenticationRequest);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/customer/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateCustomerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"id\":1,\"token\":\"ABC123\"}"));
  }

  /**
   * Test {@link AuthenticateCustomerApi#authenticate(AuthenticationRequest)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticateCustomerApi#authenticate(AuthenticationRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateCustomerApi.authenticate(AuthenticationRequest)"
  })
  public void testAuthenticate_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(authenticationManager.authenticate(Mockito.<Authentication>any()))
        .thenThrow(new BadCredentialsException("?"));

    AuthenticationRequest authenticationRequest = new AuthenticationRequest();
    authenticationRequest.setPassword("iloveyou");
    authenticationRequest.setUsername("janedoe");
    String content = new ObjectMapper().writeValueAsString(authenticationRequest);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/customer/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateCustomerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"message\":\"Bad credentials\"}"));
  }

  /**
   * Test {@link AuthenticateCustomerApi#refreshToken(HttpServletRequest)}.
   *
   * <p>Method under test: {@link AuthenticateCustomerApi#refreshToken(HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateCustomerApi.refreshToken(HttpServletRequest)"
  })
  public void testRefreshToken() throws Exception {
    // Arrange
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/customer/refresh");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateCustomerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link AuthenticateCustomerApi#refreshToken(HttpServletRequest)}.
   *
   * <p>Method under test: {@link AuthenticateCustomerApi#refreshToken(HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateCustomerApi.refreshToken(HttpServletRequest)"
  })
  public void testRefreshToken2() throws Exception {
    // Arrange
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any())).thenReturn("janedoe");
    when(userDetailsService.loadUserByUsername(Mockito.<String>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/customer/refresh");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateCustomerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link AuthenticateCustomerApi#refreshToken(HttpServletRequest)}.
   *
   * <p>Method under test: {@link AuthenticateCustomerApi#refreshToken(HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateCustomerApi.refreshToken(HttpServletRequest)"
  })
  public void testRefreshToken3() throws Exception {
    // Arrange
    when(jWTTokenUtil.canTokenBeRefreshed(Mockito.<String>any(), Mockito.<Date>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any())).thenReturn("janedoe");
    ArrayList<GrantedAuthority> authorities = new ArrayList<>();
    when(userDetailsService.loadUserByUsername(Mockito.<String>any()))
        .thenReturn(
            new JWTUser(
                1L,
                "janedoe",
                "Jane",
                "Doe",
                "jane.doe@example.org",
                "iloveyou",
                authorities,
                true,
                Date.from(
                    LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant())));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/customer/refresh");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateCustomerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link AuthenticateCustomerApi#refreshToken(HttpServletRequest)}.
   *
   * <p>Method under test: {@link AuthenticateCustomerApi#refreshToken(HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateCustomerApi.refreshToken(HttpServletRequest)"
  })
  public void testRefreshToken4() throws Exception {
    // Arrange
    when(jWTTokenUtil.refreshToken(Mockito.<String>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    when(jWTTokenUtil.canTokenBeRefreshed(Mockito.<String>any(), Mockito.<Date>any()))
        .thenReturn(true);
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any())).thenReturn("janedoe");
    ArrayList<GrantedAuthority> authorities = new ArrayList<>();
    when(userDetailsService.loadUserByUsername(Mockito.<String>any()))
        .thenReturn(
            new JWTUser(
                1L,
                "janedoe",
                "Jane",
                "Doe",
                "jane.doe@example.org",
                "iloveyou",
                authorities,
                true,
                Date.from(
                    LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant())));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/customer/refresh");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateCustomerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link AuthenticateCustomerApi#refreshToken(HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link JWTTokenUtil} {@link JWTTokenUtil#refreshToken(String)} return {@code
   *       ABC123}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticateCustomerApi#refreshToken(HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateCustomerApi.refreshToken(HttpServletRequest)"
  })
  public void testRefreshToken_givenJWTTokenUtilRefreshTokenReturnAbc123_thenStatusIsOk()
      throws Exception {
    // Arrange
    when(jWTTokenUtil.refreshToken(Mockito.<String>any())).thenReturn("ABC123");
    when(jWTTokenUtil.canTokenBeRefreshed(Mockito.<String>any(), Mockito.<Date>any()))
        .thenReturn(true);
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any())).thenReturn("janedoe");
    ArrayList<GrantedAuthority> authorities = new ArrayList<>();
    when(userDetailsService.loadUserByUsername(Mockito.<String>any()))
        .thenReturn(
            new JWTUser(
                1L,
                "janedoe",
                "Jane",
                "Doe",
                "jane.doe@example.org",
                "iloveyou",
                authorities,
                true,
                Date.from(
                    LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant())));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/customer/refresh");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateCustomerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"id\":1,\"token\":\"ABC123\"}"));
  }

  /**
   * Test {@link AuthenticateCustomerApi#refreshToken(HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticateCustomerApi#refreshToken(HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateCustomerApi.refreshToken(HttpServletRequest)"
  })
  public void testRefreshToken_thenStatusFourHundred() throws Exception {
    // Arrange
    when(jWTTokenUtil.refreshToken(Mockito.<String>any())).thenReturn("ABC123");
    when(jWTTokenUtil.canTokenBeRefreshed(Mockito.<String>any(), Mockito.<Date>any()))
        .thenReturn(false);
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any())).thenReturn("janedoe");
    ArrayList<GrantedAuthority> authorities = new ArrayList<>();
    when(userDetailsService.loadUserByUsername(Mockito.<String>any()))
        .thenReturn(
            new JWTUser(
                1L,
                "janedoe",
                "Jane",
                "Doe",
                "jane.doe@example.org",
                "iloveyou",
                authorities,
                true,
                Date.from(
                    LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant())));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/customer/refresh");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateCustomerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400));
  }

  /**
   * Test {@link AuthenticateCustomerApi#changePassword(PasswordRequest, HttpServletRequest)}.
   *
   * <p>Method under test: {@link AuthenticateCustomerApi#changePassword(PasswordRequest,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateCustomerApi.changePassword(PasswordRequest, HttpServletRequest)"
  })
  public void testChangePassword() throws Exception {
    // Arrange
    when(customerFacade.getCustomerByUserName(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new GenericRuntimeException("An error occurred"));

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection2);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone3);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(auditSection3);
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(new GeoZone());
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("Name");
    currency4.setSupported(true);

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("Code");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("Domain Name");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("Store Logo");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("Storecity");
    parent.setStorename("Storename");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("Storestateprovince");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit4);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country4);
    parent2.setCurrency(currency4);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage4);
    parent2.setDomainName("Domain Name");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Invoice Template");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(parent);
    parent2.setRetailer(true);
    parent2.setSeizeunitcode("42");
    parent2.setStoreEmailAddress("42 Main St");
    parent2.setStoreLogo("Store Logo");
    parent2.setStoreTemplate("Store Template");
    parent2.setStoreaddress("42 Main St");
    parent2.setStorecity("Storecity");
    parent2.setStorename("Storename");
    parent2.setStorephone("6625550144");
    parent2.setStorepostalcode("Storepostalcode");
    parent2.setStores(new HashSet<>());
    parent2.setStorestateprovince("Storestateprovince");
    parent2.setUseCache(true);
    parent2.setWeightunitcode("42");
    parent2.setZone(zone);

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country5);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit3);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country3);
    parent3.setCurrency(currency3);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage3);
    parent3.setDomainName("Domain Name");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(parent2);
    parent3.setRetailer(true);
    parent3.setSeizeunitcode("42");
    parent3.setStoreEmailAddress("42 Main St");
    parent3.setStoreLogo("Store Logo");
    parent3.setStoreTemplate("Store Template");
    parent3.setStoreaddress("42 Main St");
    parent3.setStorecity("Storecity");
    parent3.setStorename("Storename");
    parent3.setStorephone("6625550144");
    parent3.setStorepostalcode("Storepostalcode");
    parent3.setStores(new HashSet<>());
    parent3.setStorestateprovince("Storestateprovince");
    parent3.setUseCache(true);
    parent3.setWeightunitcode("42");
    parent3.setZone(zone2);

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(geoZone4);
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(country6);
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent4 = new MerchantStore();
    parent4.setAuditSection(audit2);
    parent4.setCode("Code");
    parent4.setContinueshoppingurl("https://example.org/example");
    parent4.setCountry(country2);
    parent4.setCurrency(currency2);
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(defaultLanguage2);
    parent4.setDomainName("Domain Name");
    parent4.setId(1);
    parent4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent4.setInvoiceTemplate("Invoice Template");
    parent4.setLanguages(new ArrayList<>());
    parent4.setParent(parent3);
    parent4.setRetailer(true);
    parent4.setSeizeunitcode("42");
    parent4.setStoreEmailAddress("42 Main St");
    parent4.setStoreLogo("Store Logo");
    parent4.setStoreTemplate("Store Template");
    parent4.setStoreaddress("42 Main St");
    parent4.setStorecity("Storecity");
    parent4.setStorename("Storename");
    parent4.setStorephone("6625550144");
    parent4.setStorepostalcode("Storepostalcode");
    parent4.setStores(new HashSet<>());
    parent4.setStorestateprovince("Storestateprovince");
    parent4.setUseCache(true);
    parent4.setWeightunitcode("42");
    parent4.setZone(zone3);

    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("Code");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("Name");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(geoZone5);
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country7);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit);
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country);
    merchantStore.setCurrency(currency);
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(defaultLanguage);
    merchantStore.setDomainName("Domain Name");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("Invoice Template");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(parent4);
    merchantStore.setRetailer(true);
    merchantStore.setSeizeunitcode("42");
    merchantStore.setStoreEmailAddress("42 Main St");
    merchantStore.setStoreLogo("Store Logo");
    merchantStore.setStoreTemplate("Store Template");
    merchantStore.setStoreaddress("42 Main St");
    merchantStore.setStorecity("Storecity");
    merchantStore.setStorename("Storename");
    merchantStore.setStorephone("6625550144");
    merchantStore.setStorepostalcode("Storepostalcode");
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("Storestateprovince");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("42");
    merchantStore.setZone(zone4);
    when(storeFacade.getByCode(Mockito.<HttpServletRequest>any())).thenReturn(merchantStore);

    PasswordRequest passwordRequest = new PasswordRequest();
    passwordRequest.setCurrent("Current");
    passwordRequest.setPassword("iloveyou");
    passwordRequest.setRepeatPassword("iloveyou");
    passwordRequest.setUsername("janedoe");
    String content = new ObjectMapper().writeValueAsString(passwordRequest);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/auth/customer/password")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateCustomerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("Exception when reseting password null"));
  }

  /**
   * Test {@link AuthenticateCustomerApi#changePassword(PasswordRequest, HttpServletRequest)}.
   *
   * <p>Method under test: {@link AuthenticateCustomerApi#changePassword(PasswordRequest,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity AuthenticateCustomerApi.changePassword(PasswordRequest, HttpServletRequest)"
  })
  public void testChangePassword2() throws Exception {
    // Arrange
    when(customerFacade.getCustomerByUserName(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new GenericRuntimeException("An error occurred"));
    when(storeFacade.getByCode(Mockito.<HttpServletRequest>any()))
        .thenThrow(new GenericRuntimeException("An error occurred"));

    PasswordRequest passwordRequest = new PasswordRequest();
    passwordRequest.setCurrent("Current");
    passwordRequest.setPassword("iloveyou");
    passwordRequest.setRepeatPassword("iloveyou");
    passwordRequest.setUsername("janedoe");
    String content = new ObjectMapper().writeValueAsString(passwordRequest);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/auth/customer/password")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authenticateCustomerApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("Exception when reseting password null"));
  }
}
