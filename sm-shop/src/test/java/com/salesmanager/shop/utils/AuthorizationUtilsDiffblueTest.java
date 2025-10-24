package com.salesmanager.shop.utils;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.store.api.exception.UnauthorizedException;
import com.salesmanager.shop.store.controller.user.facade.UserFacade;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {AuthorizationUtils.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class AuthorizationUtilsDiffblueTest {
  @Autowired private AuthorizationUtils authorizationUtils;

  @MockBean private UserFacade userFacade;

  /**
   * Test {@link AuthorizationUtils#authenticatedUser()}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link AuthorizationUtils#authenticatedUser()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AuthorizationUtils.authenticatedUser()"})
  public void testAuthenticatedUser_givenUserFacadeAuthenticatedUserReturnNull() {
    // Arrange
    when(userFacade.authenticatedUser()).thenReturn(null);

    // Act and Assert
    assertThrows(UnauthorizedException.class, () -> authorizationUtils.authenticatedUser());
    verify(userFacade).authenticatedUser();
  }

  /**
   * Test {@link AuthorizationUtils#authenticatedUser()}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link AuthorizationUtils#authenticatedUser()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AuthorizationUtils.authenticatedUser()"})
  public void testAuthenticatedUser_givenUserFacadeAuthenticatedUserThrowUnauthorizedException() {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());

    // Act and Assert
    assertThrows(UnauthorizedException.class, () -> authorizationUtils.authenticatedUser());
    verify(userFacade).authenticatedUser();
  }

  /**
   * Test {@link AuthorizationUtils#authenticatedUser()}.
   *
   * <ul>
   *   <li>Then return {@code Authenticated User}.
   * </ul>
   *
   * <p>Method under test: {@link AuthorizationUtils#authenticatedUser()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AuthorizationUtils.authenticatedUser()"})
  public void testAuthenticatedUser_thenReturnAuthenticatedUser() {
    // Arrange
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    // Act
    String actualAuthenticatedUserResult = authorizationUtils.authenticatedUser();

    // Assert
    verify(userFacade).authenticatedUser();
    assertEquals("Authenticated User", actualAuthenticatedUserResult);
  }
}
