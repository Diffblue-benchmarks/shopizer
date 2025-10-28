package com.salesmanager.shop.store.security.customer;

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
import org.springframework.dao.DataAccessException;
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
public class JWTCustomerAuthenticationProviderDiffblueTest {
  @InjectMocks private JWTCustomerAuthenticationProvider jWTCustomerAuthenticationProvider;

  @Mock private UserDetailsService userDetailsService;

  /**
   * Test {@link JWTCustomerAuthenticationProvider#authenticate(Authentication)}.
   *
   * <ul>
   *   <li>Then calls {@link JWTCustomerServicesImpl#loadUserByUsername(String)}.
   * </ul>
   *
   * <p>Method under test: {@link JWTCustomerAuthenticationProvider#authenticate(Authentication)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Authentication JWTCustomerAuthenticationProvider.authenticate(Authentication)"
  })
  public void testAuthenticate_thenCallsLoadUserByUsername()
      throws DataAccessException, AuthenticationException {
    // Arrange
    JWTCustomerServicesImpl jwtCustomerDetailsService = mock(JWTCustomerServicesImpl.class);
    when(jwtCustomerDetailsService.loadUserByUsername(Mockito.<String>any())).thenReturn(null);

    JWTCustomerAuthenticationProvider jwtCustomerAuthenticationProvider =
        new JWTCustomerAuthenticationProvider();
    jwtCustomerAuthenticationProvider.setJwtCustomerDetailsService(jwtCustomerDetailsService);

    // Act and Assert
    assertThrows(
        BadCredentialsException.class,
        () ->
            jwtCustomerAuthenticationProvider.authenticate(
                new UsernamePasswordAuthenticationToken("Principal", "Credentials")));
    verify(jwtCustomerDetailsService).loadUserByUsername("Principal");
  }

  /**
   * Test {@link JWTCustomerAuthenticationProvider#authenticate(Authentication)}.
   *
   * <ul>
   *   <li>Then calls {@link UserDetailsService#loadUserByUsername(String)}.
   * </ul>
   *
   * <p>Method under test: {@link JWTCustomerAuthenticationProvider#authenticate(Authentication)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Authentication JWTCustomerAuthenticationProvider.authenticate(Authentication)"
  })
  public void testAuthenticate_thenCallsLoadUserByUsername2() throws AuthenticationException {
    // Arrange
    when(userDetailsService.loadUserByUsername(Mockito.<String>any()))
        .thenThrow(new BadCredentialsException("Msg"));

    // Act and Assert
    assertThrows(
        BadCredentialsException.class,
        () ->
            jWTCustomerAuthenticationProvider.authenticate(
                new UsernamePasswordAuthenticationToken("Principal", "Credentials")));
    verify(userDetailsService).loadUserByUsername("Principal");
  }

  /**
   * Test {@link JWTCustomerAuthenticationProvider#supports(Class)}.
   *
   * <p>Method under test: {@link JWTCustomerAuthenticationProvider#supports(Class)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean JWTCustomerAuthenticationProvider.supports(Class)"})
  public void testSupports() {
    // Arrange
    JWTCustomerAuthenticationProvider jwtCustomerAuthenticationProvider =
        new JWTCustomerAuthenticationProvider();
    Class<Object> authentication = Object.class;

    // Act and Assert
    assertTrue(jwtCustomerAuthenticationProvider.supports(authentication));
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link
   *       JWTCustomerAuthenticationProvider#setJwtCustomerDetailsService(UserDetailsService)}
   *   <li>{@link JWTCustomerAuthenticationProvider#getJwtCustomerDetailsService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "UserDetailsService JWTCustomerAuthenticationProvider.getJwtCustomerDetailsService()",
    "void JWTCustomerAuthenticationProvider.setJwtCustomerDetailsService(UserDetailsService)"
  })
  public void testGettersAndSetters() {
    // Arrange
    JWTCustomerAuthenticationProvider jwtCustomerAuthenticationProvider =
        new JWTCustomerAuthenticationProvider();
    UserServicesImpl jwtCustomerDetailsService = new UserServicesImpl();

    // Act
    jwtCustomerAuthenticationProvider.setJwtCustomerDetailsService(jwtCustomerDetailsService);
    UserDetailsService actualJwtCustomerDetailsService =
        jwtCustomerAuthenticationProvider.getJwtCustomerDetailsService();

    // Assert
    assertTrue(actualJwtCustomerDetailsService instanceof UserServicesImpl);
    assertSame(jwtCustomerDetailsService, actualJwtCustomerDetailsService);
  }

  /**
   * Test new {@link JWTCustomerAuthenticationProvider} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * JWTCustomerAuthenticationProvider}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void JWTCustomerAuthenticationProvider.<init>()"})
  public void testNewJWTCustomerAuthenticationProvider() {
    // Arrange and Act
    JWTCustomerAuthenticationProvider actualJwtCustomerAuthenticationProvider =
        new JWTCustomerAuthenticationProvider();

    // Assert
    assertTrue(actualJwtCustomerAuthenticationProvider.getUserCache() instanceof NullUserCache);
    assertNull(actualJwtCustomerAuthenticationProvider.getJwtCustomerDetailsService());
    assertFalse(actualJwtCustomerAuthenticationProvider.isForcePrincipalAsString());
    assertTrue(actualJwtCustomerAuthenticationProvider.isHideUserNotFoundExceptions());
  }
}
