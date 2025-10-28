package com.salesmanager.shop.store.security.customer;

import static org.junit.Assert.assertThrows;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.store.security.JWTTokenUtil;
import com.salesmanager.shop.store.security.common.CustomAuthenticationException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.PropertySource;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {JWTCustomerAuthenticationManager.class})
@EnableConfigurationProperties
@PropertySource("classpath:application-test.properties")
@RunWith(SpringJUnit4ClassRunner.class)
public class JWTCustomerAuthenticationManagerDiffblueTest {
  @Autowired private JWTCustomerAuthenticationManager jWTCustomerAuthenticationManager;

  @MockBean private JWTTokenUtil jWTTokenUtil;

  @MockBean private UserDetailsService userDetailsService;

  /**
   * Test {@link JWTCustomerAuthenticationManager#attemptAuthentication(HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link
   * JWTCustomerAuthenticationManager#attemptAuthentication(HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.security.core.Authentication JWTCustomerAuthenticationManager.attemptAuthentication(HttpServletRequest, HttpServletResponse)"
  })
  public void testAttemptAuthentication() throws AuthenticationException {
    // Arrange
    MockHttpServletRequest request = new MockHttpServletRequest();

    // Act and Assert
    assertThrows(
        CustomAuthenticationException.class,
        () ->
            jWTCustomerAuthenticationManager.attemptAuthentication(
                request, new MockHttpServletResponse()));
  }
}
