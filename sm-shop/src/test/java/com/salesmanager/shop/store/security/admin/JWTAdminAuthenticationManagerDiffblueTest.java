package com.salesmanager.shop.store.security.admin;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import com.salesmanager.shop.store.security.JWTTokenUtil;
import com.salesmanager.shop.store.security.common.CustomAuthenticationException;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.impl.DefaultClaims;
import io.jsonwebtoken.impl.DefaultHeader;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.catalina.connector.Response;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.PropertySource;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.web.multipart.support.DefaultMultipartHttpServletRequest;

@ContextConfiguration(classes = {JWTAdminAuthenticationManager.class})
@EnableConfigurationProperties
@PropertySource("classpath:application-test.properties")
@RunWith(SpringJUnit4ClassRunner.class)
public class JWTAdminAuthenticationManagerDiffblueTest {
  @Autowired private JWTAdminAuthenticationManager jWTAdminAuthenticationManager;

  @MockBean private JWTTokenUtil jWTTokenUtil;

  @MockBean private UserDetailsService userDetailsService;

  /**
   * Test {@link JWTAdminAuthenticationManager#attemptAuthentication(HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link
   * JWTAdminAuthenticationManager#attemptAuthentication(HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Authentication JWTAdminAuthenticationManager.attemptAuthentication(HttpServletRequest, HttpServletResponse)"
  })
  public void testAttemptAuthentication() throws AuthenticationException {
    // Arrange
    XssHttpServletRequestWrapper request =
        new XssHttpServletRequestWrapper(new MockHttpServletRequest());

    // Act and Assert
    assertThrows(
        CustomAuthenticationException.class,
        () -> jWTAdminAuthenticationManager.attemptAuthentication(request, new Response()));
  }

  /**
   * Test {@link JWTAdminAuthenticationManager#attemptAuthentication(HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link
   * JWTAdminAuthenticationManager#attemptAuthentication(HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Authentication JWTAdminAuthenticationManager.attemptAuthentication(HttpServletRequest, HttpServletResponse)"
  })
  public void testAttemptAuthentication2() throws AuthenticationException {
    // Arrange
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any()))
        .thenThrow(new IllegalArgumentException());
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getHeader(Mockito.<String>any())).thenReturn("https://example.org/example");
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);

    // Act
    Authentication actualAttemptAuthenticationResult =
        jWTAdminAuthenticationManager.attemptAuthentication(request2, new Response());

    // Assert
    verify(jWTTokenUtil).getUsernameFromToken("https://example.org/example");
    verify(request).getHeader("${authToken.header}");
    assertNull(actualAttemptAuthenticationResult);
  }

  /**
   * Test {@link JWTAdminAuthenticationManager#attemptAuthentication(HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link
   * JWTAdminAuthenticationManager#attemptAuthentication(HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Authentication JWTAdminAuthenticationManager.attemptAuthentication(HttpServletRequest, HttpServletResponse)"
  })
  public void testAttemptAuthentication3() throws AuthenticationException {
    // Arrange
    DefaultHeader header = new DefaultHeader();
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any()))
        .thenThrow(new ExpiredJwtException(header, new DefaultClaims(), "An error occurred"));
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getHeader(Mockito.<String>any())).thenReturn("https://example.org/example");
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);

    // Act
    Authentication actualAttemptAuthenticationResult =
        jWTAdminAuthenticationManager.attemptAuthentication(request2, new Response());

    // Assert
    verify(jWTTokenUtil).getUsernameFromToken("https://example.org/example");
    verify(request).getHeader("${authToken.header}");
    assertNull(actualAttemptAuthenticationResult);
  }

  /**
   * Test {@link JWTAdminAuthenticationManager#attemptAuthentication(HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link
   * JWTAdminAuthenticationManager#attemptAuthentication(HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Authentication JWTAdminAuthenticationManager.attemptAuthentication(HttpServletRequest, HttpServletResponse)"
  })
  public void testAttemptAuthentication4() throws AuthenticationException {
    // Arrange
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any()))
        .thenThrow(new CustomAuthenticationException("&gt;"));
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getHeader(Mockito.<String>any())).thenReturn("https://example.org/example");
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);

    // Act and Assert
    assertThrows(
        CustomAuthenticationException.class,
        () -> jWTAdminAuthenticationManager.attemptAuthentication(request2, new Response()));
    verify(jWTTokenUtil).getUsernameFromToken("https://example.org/example");
    verify(request).getHeader("${authToken.header}");
  }

  /**
   * Test {@link JWTAdminAuthenticationManager#attemptAuthentication(HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@code Bearer}.
   * </ul>
   *
   * <p>Method under test: {@link
   * JWTAdminAuthenticationManager#attemptAuthentication(HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Authentication JWTAdminAuthenticationManager.attemptAuthentication(HttpServletRequest, HttpServletResponse)"
  })
  public void testAttemptAuthentication_givenBearer() throws AuthenticationException {
    // Arrange
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any())).thenReturn("janedoe");
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getHeader(Mockito.<String>any())).thenReturn("Bearer");
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);

    // Act
    Authentication actualAttemptAuthenticationResult =
        jWTAdminAuthenticationManager.attemptAuthentication(request2, new Response());

    // Assert
    verify(jWTTokenUtil).getUsernameFromToken("");
    verify(request).getHeader("${authToken.header}");
    assertNull(actualAttemptAuthenticationResult);
  }

  /**
   * Test {@link JWTAdminAuthenticationManager#attemptAuthentication(HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given empty string.
   * </ul>
   *
   * <p>Method under test: {@link
   * JWTAdminAuthenticationManager#attemptAuthentication(HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Authentication JWTAdminAuthenticationManager.attemptAuthentication(HttpServletRequest, HttpServletResponse)"
  })
  public void testAttemptAuthentication_givenEmptyString() throws AuthenticationException {
    // Arrange
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any())).thenReturn("janedoe");
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getHeader(Mockito.<String>any())).thenReturn("");
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);

    // Act
    Authentication actualAttemptAuthenticationResult =
        jWTAdminAuthenticationManager.attemptAuthentication(request2, new Response());

    // Assert
    verify(jWTTokenUtil).getUsernameFromToken("");
    verify(request).getHeader("${authToken.header}");
    assertNull(actualAttemptAuthenticationResult);
  }

  /**
   * Test {@link JWTAdminAuthenticationManager#attemptAuthentication(HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link JWTTokenUtil} {@link JWTTokenUtil#getUsernameFromToken(String)} return
   *       {@code janedoe}.
   * </ul>
   *
   * <p>Method under test: {@link
   * JWTAdminAuthenticationManager#attemptAuthentication(HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Authentication JWTAdminAuthenticationManager.attemptAuthentication(HttpServletRequest, HttpServletResponse)"
  })
  public void testAttemptAuthentication_givenJWTTokenUtilGetUsernameFromTokenReturnJanedoe()
      throws AuthenticationException {
    // Arrange
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any())).thenReturn("janedoe");
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getHeader(Mockito.<String>any())).thenReturn("https://example.org/example");
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);

    // Act
    Authentication actualAttemptAuthenticationResult =
        jWTAdminAuthenticationManager.attemptAuthentication(request2, new Response());

    // Assert
    verify(jWTTokenUtil).getUsernameFromToken("https://example.org/example");
    verify(request).getHeader("${authToken.header}");
    assertNull(actualAttemptAuthenticationResult);
  }
}
