package com.salesmanager.shop.store.security;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.store.security.user.CustomerDetails;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@RunWith(MockitoJUnitRunner.class)
public class SocialCustomerServicesImplDiffblueTest {
  @InjectMocks private SocialCustomerServicesImpl socialCustomerServicesImpl;

  @Mock private UserDetailsService userDetailsService;

  /**
   * Test {@link SocialCustomerServicesImpl#loadUserByUsername(String)}.
   *
   * <p>Method under test: {@link SocialCustomerServicesImpl#loadUserByUsername(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"UserDetails SocialCustomerServicesImpl.loadUserByUsername(String)"})
  public void testLoadUserByUsername() throws UsernameNotFoundException {
    // Arrange
    CustomerDetails customerDetails = new CustomerDetails("janedoe", "iloveyou", new ArrayList<>());

    when(userDetailsService.loadUserByUsername(Mockito.<String>any())).thenReturn(customerDetails);

    // Act
    UserDetails actualLoadUserByUsernameResult =
        socialCustomerServicesImpl.loadUserByUsername("janedoe");

    // Assert
    verify(userDetailsService).loadUserByUsername("janedoe");
    assertSame(customerDetails, actualLoadUserByUsernameResult);
  }

  /**
   * Test {@link SocialCustomerServicesImpl#loadUserByUsername(String)}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link SocialCustomerServicesImpl#loadUserByUsername(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"UserDetails SocialCustomerServicesImpl.loadUserByUsername(String)"})
  public void testLoadUserByUsername_thenReturnNull() throws UsernameNotFoundException {
    // Arrange
    when(userDetailsService.loadUserByUsername(Mockito.<String>any())).thenReturn(null);

    // Act
    UserDetails actualLoadUserByUsernameResult =
        socialCustomerServicesImpl.loadUserByUsername("janedoe");

    // Assert
    verify(userDetailsService).loadUserByUsername("janedoe");
    assertNull(actualLoadUserByUsernameResult);
  }

  /**
   * Test {@link SocialCustomerServicesImpl#loadUserByUsername(String)}.
   *
   * <ul>
   *   <li>Then throw {@link UsernameNotFoundException}.
   * </ul>
   *
   * <p>Method under test: {@link SocialCustomerServicesImpl#loadUserByUsername(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"UserDetails SocialCustomerServicesImpl.loadUserByUsername(String)"})
  public void testLoadUserByUsername_thenThrowUsernameNotFoundException()
      throws UsernameNotFoundException {
    // Arrange
    when(userDetailsService.loadUserByUsername(Mockito.<String>any()))
        .thenThrow(new UsernameNotFoundException("Msg"));

    // Act and Assert
    assertThrows(
        UsernameNotFoundException.class,
        () -> socialCustomerServicesImpl.loadUserByUsername("janedoe"));
    verify(userDetailsService).loadUserByUsername("janedoe");
  }
}
