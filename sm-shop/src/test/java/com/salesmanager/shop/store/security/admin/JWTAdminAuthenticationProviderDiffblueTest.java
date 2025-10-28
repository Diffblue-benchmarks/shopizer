package com.salesmanager.shop.store.security.admin;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.admin.security.UserServicesImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.cache.NullUserCache;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;

@DirtiesContext(classMode = ClassMode.AFTER_EACH_TEST_METHOD)
@RunWith(MockitoJUnitRunner.class)
public class JWTAdminAuthenticationProviderDiffblueTest {
  @InjectMocks private JWTAdminAuthenticationProvider jWTAdminAuthenticationProvider;

  @Mock private UserDetailsService userDetailsService;

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link JWTAdminAuthenticationProvider#setJwtAdminDetailsService(UserDetailsService)}
   *   <li>{@link JWTAdminAuthenticationProvider#getJwtAdminDetailsService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "UserDetailsService JWTAdminAuthenticationProvider.getJwtAdminDetailsService()",
    "void JWTAdminAuthenticationProvider.setJwtAdminDetailsService(UserDetailsService)"
  })
  public void testGettersAndSetters() {
    // Arrange
    JWTAdminAuthenticationProvider jwtAdminAuthenticationProvider =
        new JWTAdminAuthenticationProvider();
    UserServicesImpl jwtAdminDetailsService = new UserServicesImpl();

    // Act
    jwtAdminAuthenticationProvider.setJwtAdminDetailsService(jwtAdminDetailsService);
    UserDetailsService actualJwtAdminDetailsService =
        jwtAdminAuthenticationProvider.getJwtAdminDetailsService();

    // Assert
    assertTrue(actualJwtAdminDetailsService instanceof UserServicesImpl);
    assertSame(jwtAdminDetailsService, actualJwtAdminDetailsService);
  }

  /**
   * Test {@link JWTAdminAuthenticationProvider#authenticate(Authentication)}.
   *
   * <ul>
   *   <li>Then calls {@link JWTAdminServicesImpl#loadUserByUsername(String)}.
   * </ul>
   *
   * <p>Method under test: {@link JWTAdminAuthenticationProvider#authenticate(Authentication)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Authentication JWTAdminAuthenticationProvider.authenticate(Authentication)"})
  public void testAuthenticate_thenCallsLoadUserByUsername() throws AuthenticationException {
    // Arrange
    JWTAdminServicesImpl jwtAdminDetailsService = mock(JWTAdminServicesImpl.class);
    when(jwtAdminDetailsService.loadUserByUsername(Mockito.<String>any())).thenReturn(null);

    JWTAdminAuthenticationProvider jwtAdminAuthenticationProvider =
        new JWTAdminAuthenticationProvider();
    jwtAdminAuthenticationProvider.setJwtAdminDetailsService(jwtAdminDetailsService);

    // Act and Assert
    assertThrows(
        BadCredentialsException.class,
        () ->
            jwtAdminAuthenticationProvider.authenticate(
                new UsernamePasswordAuthenticationToken("Principal", "Credentials")));
    verify(jwtAdminDetailsService).loadUserByUsername("Principal");
  }

  /**
   * Test {@link JWTAdminAuthenticationProvider#authenticate(Authentication)}.
   *
   * <ul>
   *   <li>Then calls {@link UserDetailsService#loadUserByUsername(String)}.
   * </ul>
   *
   * <p>Method under test: {@link JWTAdminAuthenticationProvider#authenticate(Authentication)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Authentication JWTAdminAuthenticationProvider.authenticate(Authentication)"})
  public void testAuthenticate_thenCallsLoadUserByUsername2() throws AuthenticationException {
    // Arrange
    when(userDetailsService.loadUserByUsername(Mockito.<String>any()))
        .thenThrow(new BadCredentialsException("Msg"));

    // Act and Assert
    assertThrows(
        BadCredentialsException.class,
        () ->
            jWTAdminAuthenticationProvider.authenticate(
                new UsernamePasswordAuthenticationToken("Principal", "Credentials")));
    verify(userDetailsService).loadUserByUsername("Principal");
  }

  /**
   * Test {@link JWTAdminAuthenticationProvider#supports(Class)}.
   *
   * <p>Method under test: {@link JWTAdminAuthenticationProvider#supports(Class)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean JWTAdminAuthenticationProvider.supports(Class)"})
  public void testSupports() {
    // Arrange
    JWTAdminAuthenticationProvider jwtAdminAuthenticationProvider =
        new JWTAdminAuthenticationProvider();
    Class<Object> authentication = Object.class;

    // Act and Assert
    assertTrue(jwtAdminAuthenticationProvider.supports(authentication));
  }

  /**
   * Test new {@link JWTAdminAuthenticationProvider} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * JWTAdminAuthenticationProvider}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void JWTAdminAuthenticationProvider.<init>()"})
  public void testNewJWTAdminAuthenticationProvider() {
    // Arrange and Act
    JWTAdminAuthenticationProvider actualJwtAdminAuthenticationProvider =
        new JWTAdminAuthenticationProvider();

    // Assert
    assertTrue(actualJwtAdminAuthenticationProvider.getUserCache() instanceof NullUserCache);
    assertNull(actualJwtAdminAuthenticationProvider.getJwtAdminDetailsService());
    assertFalse(actualJwtAdminAuthenticationProvider.isForcePrincipalAsString());
    assertTrue(actualJwtAdminAuthenticationProvider.isHideUserNotFoundExceptions());
  }
}
