package com.salesmanager.shop.admin.security;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.user.UserService;
import java.util.Collection;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {UserAuthenticationSuccessHandler.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class UserAuthenticationSuccessHandlerDiffblueTest {
  @Autowired private UserAuthenticationSuccessHandler userAuthenticationSuccessHandler;

  @MockBean private UserService userService;

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link UserAuthenticationSuccessHandler#setRedirectStrategy(RedirectStrategy)}
   *   <li>{@link UserAuthenticationSuccessHandler#getRedirectStrategy()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "RedirectStrategy UserAuthenticationSuccessHandler.getRedirectStrategy()",
    "void UserAuthenticationSuccessHandler.setRedirectStrategy(RedirectStrategy)"
  })
  public void testGettersAndSetters() {
    // Arrange
    UserAuthenticationSuccessHandler userAuthenticationSuccessHandler =
        new UserAuthenticationSuccessHandler();
    DefaultRedirectStrategy redirectStrategy = new DefaultRedirectStrategy();

    // Act
    userAuthenticationSuccessHandler.setRedirectStrategy(redirectStrategy);
    RedirectStrategy actualRedirectStrategy =
        userAuthenticationSuccessHandler.getRedirectStrategy();

    // Assert
    assertTrue(actualRedirectStrategy instanceof DefaultRedirectStrategy);
    assertSame(redirectStrategy, actualRedirectStrategy);
  }

  /**
   * Test {@link UserAuthenticationSuccessHandler#redirectAfterSuccess(HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link
   * UserAuthenticationSuccessHandler#redirectAfterSuccess(HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void UserAuthenticationSuccessHandler.redirectAfterSuccess(HttpServletRequest, HttpServletResponse)"
  })
  public void testRedirectAfterSuccess() throws Exception {
    // Arrange
    MockHttpServletRequest request = new MockHttpServletRequest();
    MockHttpServletResponse response = new MockHttpServletResponse();

    // Act
    userAuthenticationSuccessHandler.redirectAfterSuccess(request, response);

    // Assert
    Collection<String> headerNames = response.getHeaderNames();
    assertEquals(1, headerNames.size());
    assertTrue(headerNames instanceof Set);
    assertEquals("/admin/home.html", response.getRedirectedUrl());
    assertEquals(302, response.getStatus());
    assertTrue(headerNames.contains("Location"));
    assertTrue(response.isCommitted());
  }

  /**
   * Test new {@link UserAuthenticationSuccessHandler} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * UserAuthenticationSuccessHandler}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserAuthenticationSuccessHandler.<init>()"})
  public void testNewUserAuthenticationSuccessHandler() {
    // Arrange, Act and Assert
    assertTrue(
        new UserAuthenticationSuccessHandler().getRedirectStrategy()
            instanceof DefaultRedirectStrategy);
  }
}
