package com.salesmanager.shop.admin.security;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.user.UserService;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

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
    MockHttpServletRequest request = new MockHttpServletRequest();
    MockHttpServletResponse response = new MockHttpServletResponse();

    // Act
    abstractAuthenticatinSuccessHandler.onAuthenticationSuccess(
        request, response, new TestingAuthenticationToken("Principal", "Credentials"));

    // Assert
    verify(userService).getByUserName("Principal");
  }
}
