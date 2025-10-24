package com.salesmanager.shop.store.security.user;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.security.core.GrantedAuthority;

public class JWTUserDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link JWTUser#JWTUser(Long, String, String, String, String, String, Collection, boolean,
   *       Date)}
   *   <li>{@link JWTUser#getAuthorities()}
   *   <li>{@link JWTUser#getEmail()}
   *   <li>{@link JWTUser#getFirstname()}
   *   <li>{@link JWTUser#getId()}
   *   <li>{@link JWTUser#getLastPasswordResetDate()}
   *   <li>{@link JWTUser#getLastname()}
   *   <li>{@link JWTUser#getPassword()}
   *   <li>{@link JWTUser#getUsername()}
   *   <li>{@link JWTUser#isAccountNonExpired()}
   *   <li>{@link JWTUser#isAccountNonLocked()}
   *   <li>{@link JWTUser#isCredentialsNonExpired()}
   *   <li>{@link JWTUser#isEnabled()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void JWTUser.<init>(Long, String, String, String, String, String, Collection, boolean, Date)",
    "Collection JWTUser.getAuthorities()",
    "String JWTUser.getEmail()",
    "String JWTUser.getFirstname()",
    "Long JWTUser.getId()",
    "Date JWTUser.getLastPasswordResetDate()",
    "String JWTUser.getLastname()",
    "String JWTUser.getPassword()",
    "String JWTUser.getUsername()",
    "boolean JWTUser.isAccountNonExpired()",
    "boolean JWTUser.isAccountNonLocked()",
    "boolean JWTUser.isCredentialsNonExpired()",
    "boolean JWTUser.isEnabled()"
  })
  public void testGettersAndSetters() {
    // Arrange
    ArrayList<GrantedAuthority> authorities = new ArrayList<>();
    Date lastPasswordResetDate =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());

    // Act
    JWTUser actualJwtUser =
        new JWTUser(
            1L,
            "janedoe",
            "Jane",
            "Doe",
            "jane.doe@example.org",
            "iloveyou",
            authorities,
            true,
            lastPasswordResetDate);
    Collection<? extends GrantedAuthority> actualAuthorities = actualJwtUser.getAuthorities();
    String actualEmail = actualJwtUser.getEmail();
    String actualFirstname = actualJwtUser.getFirstname();
    Long actualId = actualJwtUser.getId();
    Date actualLastPasswordResetDate = actualJwtUser.getLastPasswordResetDate();
    String actualLastname = actualJwtUser.getLastname();
    String actualPassword = actualJwtUser.getPassword();
    String actualUsername = actualJwtUser.getUsername();
    boolean actualIsAccountNonExpiredResult = actualJwtUser.isAccountNonExpired();
    boolean actualIsAccountNonLockedResult = actualJwtUser.isAccountNonLocked();
    boolean actualIsCredentialsNonExpiredResult = actualJwtUser.isCredentialsNonExpired();
    boolean actualIsEnabledResult = actualJwtUser.isEnabled();

    // Assert
    assertTrue(actualAuthorities instanceof List);
    assertEquals("Doe", actualLastname);
    assertEquals("Jane", actualFirstname);
    assertEquals("iloveyou", actualPassword);
    assertEquals("jane.doe@example.org", actualEmail);
    assertEquals("janedoe", actualUsername);
    assertEquals(1L, actualId.longValue());
    assertTrue(actualIsAccountNonExpiredResult);
    assertTrue(actualIsAccountNonLockedResult);
    assertTrue(actualIsCredentialsNonExpiredResult);
    assertTrue(actualIsEnabledResult);
    assertSame(authorities, actualAuthorities);
    assertSame(lastPasswordResetDate, actualLastPasswordResetDate);
  }
}
