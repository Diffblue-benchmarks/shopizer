package com.salesmanager.shop.store.security.user;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

public class CustomerDetailsDiffblueTest {
  /**
   * Test {@link CustomerDetails#CustomerDetails(String, String, Collection)}.
   *
   * <ul>
   *   <li>Then return Authorities size is one.
   * </ul>
   *
   * <p>Method under test: {@link CustomerDetails#CustomerDetails(String, String, Collection)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerDetails.<init>(String, String, Collection)"})
  public void testNewCustomerDetails_thenReturnAuthoritiesSizeIsOne() {
    // Arrange
    ArrayList<GrantedAuthority> authorities = new ArrayList<>();
    authorities.add(new SimpleGrantedAuthority("Role"));
    authorities.add(new SimpleGrantedAuthority("Role"));

    // Act
    CustomerDetails actualCustomerDetails = new CustomerDetails("janedoe", "iloveyou", authorities);

    // Assert
    Collection<GrantedAuthority> authorities2 = actualCustomerDetails.getAuthorities();
    assertEquals(1, authorities2.size());
    assertTrue(authorities2 instanceof Set);
    assertEquals("iloveyou", actualCustomerDetails.getPassword());
    assertEquals("janedoe", actualCustomerDetails.getUsername());
    assertNull(actualCustomerDetails.getId());
    assertNull(actualCustomerDetails.getEmail());
    assertNull(actualCustomerDetails.getFirstName());
    assertNull(actualCustomerDetails.getLastName());
    assertTrue(actualCustomerDetails.isAccountNonExpired());
    assertTrue(actualCustomerDetails.isAccountNonLocked());
    assertTrue(actualCustomerDetails.isCredentialsNonExpired());
    assertTrue(actualCustomerDetails.isEnabled());
  }

  /**
   * Test {@link CustomerDetails#CustomerDetails(String, String, boolean, boolean, boolean, boolean,
   * Collection)}.
   *
   * <ul>
   *   <li>Then return Authorities size is one.
   * </ul>
   *
   * <p>Method under test: {@link CustomerDetails#CustomerDetails(String, String, boolean, boolean,
   * boolean, boolean, Collection)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomerDetails.<init>(String, String, boolean, boolean, boolean, boolean, Collection)"
  })
  public void testNewCustomerDetails_thenReturnAuthoritiesSizeIsOne2() {
    // Arrange
    ArrayList<GrantedAuthority> authorities = new ArrayList<>();
    authorities.add(new SimpleGrantedAuthority("Role"));
    authorities.add(new SimpleGrantedAuthority("Role"));

    // Act
    CustomerDetails actualCustomerDetails =
        new CustomerDetails("janedoe", "iloveyou", true, true, true, true, authorities);

    // Assert
    Collection<GrantedAuthority> authorities2 = actualCustomerDetails.getAuthorities();
    assertEquals(1, authorities2.size());
    assertTrue(authorities2 instanceof Set);
    assertEquals("iloveyou", actualCustomerDetails.getPassword());
    assertEquals("janedoe", actualCustomerDetails.getUsername());
    assertNull(actualCustomerDetails.getId());
    assertNull(actualCustomerDetails.getEmail());
    assertNull(actualCustomerDetails.getFirstName());
    assertNull(actualCustomerDetails.getLastName());
    assertTrue(actualCustomerDetails.isAccountNonExpired());
    assertTrue(actualCustomerDetails.isAccountNonLocked());
    assertTrue(actualCustomerDetails.isCredentialsNonExpired());
    assertTrue(actualCustomerDetails.isEnabled());
  }

  /**
   * Test {@link CustomerDetails#CustomerDetails(String, String, Collection)}.
   *
   * <ul>
   *   <li>When {@link ArrayList#ArrayList()}.
   *   <li>Then return Authorities Empty.
   * </ul>
   *
   * <p>Method under test: {@link CustomerDetails#CustomerDetails(String, String, Collection)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerDetails.<init>(String, String, Collection)"})
  public void testNewCustomerDetails_whenArrayList_thenReturnAuthoritiesEmpty() {
    // Arrange and Act
    CustomerDetails actualCustomerDetails =
        new CustomerDetails("janedoe", "iloveyou", new ArrayList<>());

    // Assert
    Collection<GrantedAuthority> authorities = actualCustomerDetails.getAuthorities();
    assertTrue(authorities instanceof Set);
    assertEquals("iloveyou", actualCustomerDetails.getPassword());
    assertEquals("janedoe", actualCustomerDetails.getUsername());
    assertNull(actualCustomerDetails.getId());
    assertNull(actualCustomerDetails.getEmail());
    assertNull(actualCustomerDetails.getFirstName());
    assertNull(actualCustomerDetails.getLastName());
    assertTrue(authorities.isEmpty());
    assertTrue(actualCustomerDetails.isAccountNonExpired());
    assertTrue(actualCustomerDetails.isAccountNonLocked());
    assertTrue(actualCustomerDetails.isCredentialsNonExpired());
    assertTrue(actualCustomerDetails.isEnabled());
  }

  /**
   * Test {@link CustomerDetails#CustomerDetails(String, String, boolean, boolean, boolean, boolean,
   * Collection)}.
   *
   * <ul>
   *   <li>When {@link ArrayList#ArrayList()}.
   *   <li>Then return Authorities Empty.
   * </ul>
   *
   * <p>Method under test: {@link CustomerDetails#CustomerDetails(String, String, boolean, boolean,
   * boolean, boolean, Collection)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomerDetails.<init>(String, String, boolean, boolean, boolean, boolean, Collection)"
  })
  public void testNewCustomerDetails_whenArrayList_thenReturnAuthoritiesEmpty2() {
    // Arrange and Act
    CustomerDetails actualCustomerDetails =
        new CustomerDetails("janedoe", "iloveyou", true, true, true, true, new ArrayList<>());

    // Assert
    Collection<GrantedAuthority> authorities = actualCustomerDetails.getAuthorities();
    assertTrue(authorities instanceof Set);
    assertEquals("iloveyou", actualCustomerDetails.getPassword());
    assertEquals("janedoe", actualCustomerDetails.getUsername());
    assertNull(actualCustomerDetails.getId());
    assertNull(actualCustomerDetails.getEmail());
    assertNull(actualCustomerDetails.getFirstName());
    assertNull(actualCustomerDetails.getLastName());
    assertTrue(authorities.isEmpty());
    assertTrue(actualCustomerDetails.isAccountNonExpired());
    assertTrue(actualCustomerDetails.isAccountNonLocked());
    assertTrue(actualCustomerDetails.isCredentialsNonExpired());
    assertTrue(actualCustomerDetails.isEnabled());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link CustomerDetails#setEmail(String)}
   *   <li>{@link CustomerDetails#setFirstName(String)}
   *   <li>{@link CustomerDetails#setId(Long)}
   *   <li>{@link CustomerDetails#setLastName(String)}
   *   <li>{@link CustomerDetails#getEmail()}
   *   <li>{@link CustomerDetails#getFirstName()}
   *   <li>{@link CustomerDetails#getId()}
   *   <li>{@link CustomerDetails#getLastName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String CustomerDetails.getEmail()",
    "String CustomerDetails.getFirstName()",
    "Long CustomerDetails.getId()",
    "String CustomerDetails.getLastName()",
    "void CustomerDetails.setEmail(String)",
    "void CustomerDetails.setFirstName(String)",
    "void CustomerDetails.setId(Long)",
    "void CustomerDetails.setLastName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    CustomerDetails customerDetails = new CustomerDetails("janedoe", "iloveyou", new ArrayList<>());

    // Act
    customerDetails.setEmail("jane.doe@example.org");
    customerDetails.setFirstName("Jane");
    customerDetails.setId(1L);
    customerDetails.setLastName("Doe");
    String actualEmail = customerDetails.getEmail();
    String actualFirstName = customerDetails.getFirstName();
    Long actualId = customerDetails.getId();

    // Assert
    assertEquals("Doe", customerDetails.getLastName());
    assertEquals("Jane", actualFirstName);
    assertEquals("jane.doe@example.org", actualEmail);
    assertEquals(1L, actualId.longValue());
  }
}
