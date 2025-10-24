package com.salesmanager.shop.admin.security;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.anyBoolean;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.user.UserService;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.apache.catalina.connector.Response;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.web.multipart.support.DefaultMultipartHttpServletRequest;

@ContextConfiguration(classes = {UserAuthenticationSuccessHandler.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class AbstractAuthenticatinSuccessHandlerDiffblueTest {
  @Autowired private AbstractAuthenticatinSuccessHandler abstractAuthenticatinSuccessHandler;

  @MockBean private UserService userService;

  /**
   * Test {@link AbstractAuthenticatinSuccessHandler#onAuthenticationSuccess(HttpServletRequest,
   * HttpServletResponse, Authentication)} with {@code request}, {@code response}, {@code
   * authentication}.
   *
   * <p>Method under test: {@link
   * AbstractAuthenticatinSuccessHandler#onAuthenticationSuccess(HttpServletRequest,
   * HttpServletResponse, Authentication)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AbstractAuthenticatinSuccessHandler.onAuthenticationSuccess(HttpServletRequest, HttpServletResponse, Authentication)"
  })
  public void testOnAuthenticationSuccessWithRequestResponseAuthentication()
      throws ServiceException {
    // Arrange
    when(userService.getByUserName(Mockito.<String>any())).thenThrow(new RuntimeException());
    XssHttpServletRequestWrapper request =
        new XssHttpServletRequestWrapper(new MockHttpServletRequest());
    Response response = new Response();

    // Act
    abstractAuthenticatinSuccessHandler.onAuthenticationSuccess(
        request, response, new TestingAuthenticationToken("Principal", "Credentials"));

    // Assert
    verify(userService).getByUserName("Principal");
    HttpSession session = request.getSession();
    assertTrue(session instanceof MockHttpSession);
    assertArrayEquals(new String[] {"SPRING_SECURITY_CONTEXT"}, session.getValueNames());
  }

  /**
   * Test {@link AbstractAuthenticatinSuccessHandler#onAuthenticationSuccess(HttpServletRequest,
   * HttpServletResponse, Authentication)} with {@code request}, {@code response}, {@code
   * authentication}.
   *
   * <p>Method under test: {@link
   * AbstractAuthenticatinSuccessHandler#onAuthenticationSuccess(HttpServletRequest,
   * HttpServletResponse, Authentication)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AbstractAuthenticatinSuccessHandler.onAuthenticationSuccess(HttpServletRequest, HttpServletResponse, Authentication)"
  })
  public void testOnAuthenticationSuccessWithRequestResponseAuthentication2() {
    // Arrange
    UserAuthenticationSuccessHandler userAuthenticationSuccessHandler =
        new UserAuthenticationSuccessHandler();
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getSession(anyBoolean())).thenThrow(new RuntimeException());
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);
    Response response = new Response();

    // Act and Assert
    assertThrows(
        RuntimeException.class,
        () ->
            userAuthenticationSuccessHandler.onAuthenticationSuccess(
                request2, response, new TestingAuthenticationToken("Principal", "Credentials")));
    verify(request).getSession(true);
  }
}
