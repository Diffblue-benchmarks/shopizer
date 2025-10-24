package com.salesmanager.shop.store.security;

import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import com.salesmanager.shop.store.security.common.CustomAuthenticationManager;
import java.io.IOException;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.catalina.filters.AddDefaultCharsetFilter;
import org.apache.catalina.filters.AddDefaultCharsetFilter.ResponseWrapper;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.PropertySource;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.web.multipart.support.DefaultMultipartHttpServletRequest;

@ContextConfiguration(classes = {AuthenticationTokenFilter.class})
@EnableConfigurationProperties
@PropertySource("classpath:application-test.properties")
@RunWith(SpringJUnit4ClassRunner.class)
@WebAppConfiguration
public class AuthenticationTokenFilterDiffblueTest {
  @Autowired private AuthenticationTokenFilter authenticationTokenFilter;

  @MockBean private CustomAuthenticationManager customAuthenticationManager;

  /**
   * Test {@link AuthenticationTokenFilter#doFilterInternal(HttpServletRequest, HttpServletResponse,
   * FilterChain)}.
   *
   * <p>Method under test: {@link AuthenticationTokenFilter#doFilterInternal(HttpServletRequest,
   * HttpServletResponse, FilterChain)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AuthenticationTokenFilter.doFilterInternal(HttpServletRequest, HttpServletResponse, FilterChain)"
  })
  public void testDoFilterInternal() throws IOException, ServletException {
    // Arrange
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getRemoteAddr()).thenThrow(new RuntimeException());
    when(request.getRequestURL()).thenReturn(new StringBuffer("foo"));
    when(request.getHeader(Mockito.<String>any())).thenReturn(null);
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);
    ResponseWrapper response = mock(ResponseWrapper.class);
    doNothing().when(response).setHeader(Mockito.<String>any(), Mockito.<String>any());
    FilterChain chain = mock(FilterChain.class);
    doNothing().when(chain).doFilter(Mockito.<ServletRequest>any(), Mockito.<ServletResponse>any());

    // Act
    authenticationTokenFilter.doFilterInternal(request2, response, chain);

    // Assert
    verify(chain).doFilter(isA(ServletRequest.class), isA(ServletResponse.class));
    verify(request).getRemoteAddr();
    verify(request, atLeast(1)).getHeader(Mockito.<String>any());
    verify(request).getRequestURL();
    verify(response, atLeast(1)).setHeader(Mockito.<String>any(), Mockito.<String>any());
  }

  /**
   * Test {@link AuthenticationTokenFilter#doFilterInternal(HttpServletRequest, HttpServletResponse,
   * FilterChain)}.
   *
   * <ul>
   *   <li>Given {@code 42 Main St}.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticationTokenFilter#doFilterInternal(HttpServletRequest,
   * HttpServletResponse, FilterChain)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AuthenticationTokenFilter.doFilterInternal(HttpServletRequest, HttpServletResponse, FilterChain)"
  })
  public void testDoFilterInternal_given42MainSt() throws IOException, ServletException {
    // Arrange
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getRemoteAddr()).thenReturn("42 Main St");
    when(request.getRequestURL()).thenReturn(new StringBuffer("foo"));
    when(request.getHeader(Mockito.<String>any())).thenReturn(null);
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);
    ResponseWrapper response = mock(ResponseWrapper.class);
    doNothing().when(response).setHeader(Mockito.<String>any(), Mockito.<String>any());
    FilterChain chain = mock(FilterChain.class);
    doNothing().when(chain).doFilter(Mockito.<ServletRequest>any(), Mockito.<ServletResponse>any());

    // Act
    authenticationTokenFilter.doFilterInternal(request2, response, chain);

    // Assert
    verify(chain).doFilter(isA(ServletRequest.class), isA(ServletResponse.class));
    verify(request).getRemoteAddr();
    verify(request, atLeast(1)).getHeader(Mockito.<String>any());
    verify(request).getRequestURL();
    verify(response, atLeast(1)).setHeader(Mockito.<String>any(), Mockito.<String>any());
  }

  /**
   * Test {@link AuthenticationTokenFilter#doFilterInternal(HttpServletRequest, HttpServletResponse,
   * FilterChain)}.
   *
   * <ul>
   *   <li>Given {@link AuthenticationTokenFilter} (default constructor).
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticationTokenFilter#doFilterInternal(HttpServletRequest,
   * HttpServletResponse, FilterChain)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AuthenticationTokenFilter.doFilterInternal(HttpServletRequest, HttpServletResponse, FilterChain)"
  })
  public void testDoFilterInternal_givenAuthenticationTokenFilter_thenThrowRuntimeException()
      throws IOException, ServletException {
    // Arrange
    AuthenticationTokenFilter authenticationTokenFilter = new AuthenticationTokenFilter();
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getHeaderNames()).thenThrow(new RuntimeException());
    when(request.getRemoteAddr()).thenReturn("42 Main St");
    when(request.getRequestURL()).thenReturn(new StringBuffer("/api/v1/private"));
    when(request.getHeader(Mockito.<String>any())).thenReturn(null);
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);
    ResponseWrapper response = mock(ResponseWrapper.class);
    doNothing().when(response).setHeader(Mockito.<String>any(), Mockito.<String>any());

    // Act and Assert
    assertThrows(
        RuntimeException.class,
        () ->
            authenticationTokenFilter.doFilterInternal(
                request2, response, mock(FilterChain.class)));
    verify(request).getRemoteAddr();
    verify(request, atLeast(1)).getHeader(Mockito.<String>any());
    verify(request).getHeaderNames();
    verify(request).getRequestURL();
    verify(response, atLeast(1)).setHeader(Mockito.<String>any(), Mockito.<String>any());
  }

  /**
   * Test {@link AuthenticationTokenFilter#doFilterInternal(HttpServletRequest, HttpServletResponse,
   * FilterChain)}.
   *
   * <ul>
   *   <li>Given empty string.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticationTokenFilter#doFilterInternal(HttpServletRequest,
   * HttpServletResponse, FilterChain)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AuthenticationTokenFilter.doFilterInternal(HttpServletRequest, HttpServletResponse, FilterChain)"
  })
  public void testDoFilterInternal_givenEmptyString() throws IOException, ServletException {
    // Arrange
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getRemoteAddr()).thenReturn("42 Main St");
    when(request.getRequestURL()).thenReturn(new StringBuffer("foo"));
    when(request.getHeader(Mockito.<String>any())).thenReturn("");
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);
    ResponseWrapper response = mock(ResponseWrapper.class);
    doNothing().when(response).setHeader(Mockito.<String>any(), Mockito.<String>any());
    FilterChain chain = mock(FilterChain.class);
    doNothing().when(chain).doFilter(Mockito.<ServletRequest>any(), Mockito.<ServletResponse>any());

    // Act
    authenticationTokenFilter.doFilterInternal(request2, response, chain);

    // Assert
    verify(chain).doFilter(isA(ServletRequest.class), isA(ServletResponse.class));
    verify(request).getRemoteAddr();
    verify(request, atLeast(1)).getHeader(Mockito.<String>any());
    verify(request).getRequestURL();
    verify(response, atLeast(1)).setHeader(Mockito.<String>any(), Mockito.<String>any());
  }

  /**
   * Test {@link AuthenticationTokenFilter#doFilterInternal(HttpServletRequest, HttpServletResponse,
   * FilterChain)}.
   *
   * <ul>
   *   <li>Given {@code https://example.org/example}.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticationTokenFilter#doFilterInternal(HttpServletRequest,
   * HttpServletResponse, FilterChain)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AuthenticationTokenFilter.doFilterInternal(HttpServletRequest, HttpServletResponse, FilterChain)"
  })
  public void testDoFilterInternal_givenHttpsExampleOrgExample()
      throws IOException, ServletException {
    // Arrange
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getRequestURL()).thenReturn(new StringBuffer("foo"));
    when(request.getHeader(Mockito.<String>any())).thenReturn("https://example.org/example");
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);
    ResponseWrapper response = mock(ResponseWrapper.class);
    doNothing().when(response).setHeader(Mockito.<String>any(), Mockito.<String>any());
    FilterChain chain = mock(FilterChain.class);
    doNothing().when(chain).doFilter(Mockito.<ServletRequest>any(), Mockito.<ServletResponse>any());

    // Act
    authenticationTokenFilter.doFilterInternal(request2, response, chain);

    // Assert
    verify(chain).doFilter(isA(ServletRequest.class), isA(ServletResponse.class));
    verify(request, atLeast(1)).getHeader(Mockito.<String>any());
    verify(request).getRequestURL();
    verify(response, atLeast(1)).setHeader(Mockito.<String>any(), Mockito.<String>any());
  }

  /**
   * Test {@link AuthenticationTokenFilter#doFilterInternal(HttpServletRequest, HttpServletResponse,
   * FilterChain)}.
   *
   * <ul>
   *   <li>Given {@link StringBuffer#StringBuffer(String)} with {@code /api/v1/auth}.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticationTokenFilter#doFilterInternal(HttpServletRequest,
   * HttpServletResponse, FilterChain)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AuthenticationTokenFilter.doFilterInternal(HttpServletRequest, HttpServletResponse, FilterChain)"
  })
  public void testDoFilterInternal_givenStringBufferWithApiV1Auth()
      throws IOException, ServletException {
    // Arrange
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getRemoteAddr()).thenReturn("42 Main St");
    when(request.getRequestURL()).thenReturn(new StringBuffer("/api/v1/auth"));
    when(request.getHeader(Mockito.<String>any())).thenReturn(null);
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);
    ResponseWrapper response = mock(ResponseWrapper.class);
    doNothing().when(response).setHeader(Mockito.<String>any(), Mockito.<String>any());
    FilterChain chain = mock(FilterChain.class);
    doNothing().when(chain).doFilter(Mockito.<ServletRequest>any(), Mockito.<ServletResponse>any());

    // Act
    authenticationTokenFilter.doFilterInternal(request2, response, chain);

    // Assert
    verify(chain).doFilter(isA(ServletRequest.class), isA(ServletResponse.class));
    verify(request).getRemoteAddr();
    verify(request, atLeast(1)).getHeader(Mockito.<String>any());
    verify(request).getRequestURL();
    verify(response, atLeast(1)).setHeader(Mockito.<String>any(), Mockito.<String>any());
  }

  /**
   * Test {@link AuthenticationTokenFilter#doFilterInternal(HttpServletRequest, HttpServletResponse,
   * FilterChain)}.
   *
   * <ul>
   *   <li>Then throw {@link ServletException}.
   * </ul>
   *
   * <p>Method under test: {@link AuthenticationTokenFilter#doFilterInternal(HttpServletRequest,
   * HttpServletResponse, FilterChain)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AuthenticationTokenFilter.doFilterInternal(HttpServletRequest, HttpServletResponse, FilterChain)"
  })
  public void testDoFilterInternal_thenThrowServletException()
      throws IOException, ServletException {
    // Arrange
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getRequestURL()).thenReturn(new StringBuffer("foo"));
    when(request.getHeader(Mockito.<String>any())).thenReturn("https://example.org/example");
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);
    ResponseWrapper response = mock(ResponseWrapper.class);
    doNothing().when(response).setHeader(Mockito.<String>any(), Mockito.<String>any());
    FilterChain chain = mock(FilterChain.class);
    doThrow(new ServletException("An error occurred"))
        .when(chain)
        .doFilter(Mockito.<ServletRequest>any(), Mockito.<ServletResponse>any());

    // Act and Assert
    assertThrows(
        ServletException.class,
        () -> authenticationTokenFilter.doFilterInternal(request2, response, chain));
    verify(chain).doFilter(isA(ServletRequest.class), isA(ServletResponse.class));
    verify(request, atLeast(1)).getHeader(Mockito.<String>any());
    verify(request).getRequestURL();
    verify(response, atLeast(1)).setHeader(Mockito.<String>any(), Mockito.<String>any());
  }
}
