package com.salesmanager.shop.store.security.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import com.salesmanager.shop.store.security.JWTTokenUtil;
import com.salesmanager.shop.store.security.admin.JWTAdminAuthenticationManager;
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
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.web.multipart.support.DefaultMultipartHttpServletRequest;

@ContextConfiguration(classes = {JWTAdminAuthenticationManager.class})
@DirtiesContext(classMode = ClassMode.AFTER_EACH_TEST_METHOD)
@EnableConfigurationProperties
@PropertySource("classpath:application-test.properties")
@RunWith(SpringJUnit4ClassRunner.class)
public class CustomAuthenticationManagerDiffblueTest {
  @Autowired private CustomAuthenticationManager customAuthenticationManager;

  @MockBean private JWTTokenUtil jWTTokenUtil;

  @MockBean private UserDetailsService userDetailsService;

  /**
   * Test {@link CustomAuthenticationManager#getTokenHeader()}.
   *
   * <p>Method under test: {@link CustomAuthenticationManager#getTokenHeader()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomAuthenticationManager.getTokenHeader()"})
  public void testGetTokenHeader() {
    // Arrange, Act and Assert
    assertEquals("${authToken.header}", customAuthenticationManager.getTokenHeader());
  }

  /**
   * Test {@link CustomAuthenticationManager#setTokenHeader(String)}.
   *
   * <p>Method under test: {@link CustomAuthenticationManager#setTokenHeader(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomAuthenticationManager.setTokenHeader(String)"})
  public void testSetTokenHeader() {
    // Arrange and Act
    customAuthenticationManager.setTokenHeader("ABC123");

    // Assert
    assertTrue(customAuthenticationManager instanceof JWTAdminAuthenticationManager);
    assertEquals("ABC123", customAuthenticationManager.getTokenHeader());
  }

  /**
   * Test {@link CustomAuthenticationManager#authenticateRequest(HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then calls {@link JWTTokenUtil#getUsernameFromToken(String)}.
   * </ul>
   *
   * <p>Method under test: {@link
   * CustomAuthenticationManager#authenticateRequest(HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomAuthenticationManager.authenticateRequest(HttpServletRequest, HttpServletResponse)"
  })
  public void testAuthenticateRequest_thenCallsGetUsernameFromToken() throws Exception {
    // Arrange
    when(jWTTokenUtil.getUsernameFromToken(Mockito.<String>any())).thenReturn("janedoe");
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getHeader(Mockito.<String>any())).thenReturn("https://example.org/example");
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);

    // Act
    customAuthenticationManager.authenticateRequest(request2, new Response());

    // Assert
    verify(jWTTokenUtil).getUsernameFromToken("https://example.org/example");
    verify(request).getHeader("${authToken.header}");
  }
}
