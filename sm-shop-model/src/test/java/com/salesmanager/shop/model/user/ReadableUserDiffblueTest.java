package com.salesmanager.shop.model.user;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.security.ReadableGroup;
import com.salesmanager.shop.model.security.ReadablePermission;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableUserDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableUser}
   *   <li>{@link ReadableUser#setActive(boolean)}
   *   <li>{@link ReadableUser#setGroups(List)}
   *   <li>{@link ReadableUser#setLastAccess(String)}
   *   <li>{@link ReadableUser#setLoginTime(String)}
   *   <li>{@link ReadableUser#setMerchant(String)}
   *   <li>{@link ReadableUser#setPermissions(List)}
   *   <li>{@link ReadableUser#setUserName(String)}
   *   <li>{@link ReadableUser#getGroups()}
   *   <li>{@link ReadableUser#getLastAccess()}
   *   <li>{@link ReadableUser#getLoginTime()}
   *   <li>{@link ReadableUser#getMerchant()}
   *   <li>{@link ReadableUser#getPermissions()}
   *   <li>{@link ReadableUser#getUserName()}
   *   <li>{@link ReadableUser#isActive()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableUser.<init>()",
    "List ReadableUser.getGroups()",
    "String ReadableUser.getLastAccess()",
    "String ReadableUser.getLoginTime()",
    "String ReadableUser.getMerchant()",
    "List ReadableUser.getPermissions()",
    "String ReadableUser.getUserName()",
    "boolean ReadableUser.isActive()",
    "void ReadableUser.setActive(boolean)",
    "void ReadableUser.setGroups(List)",
    "void ReadableUser.setLastAccess(String)",
    "void ReadableUser.setLoginTime(String)",
    "void ReadableUser.setMerchant(String)",
    "void ReadableUser.setPermissions(List)",
    "void ReadableUser.setUserName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableUser actualReadableUser = new ReadableUser();
    actualReadableUser.setActive(true);
    ArrayList<ReadableGroup> groups = new ArrayList<>();
    actualReadableUser.setGroups(groups);
    actualReadableUser.setLastAccess("Last Access");
    actualReadableUser.setLoginTime("Login Time");
    actualReadableUser.setMerchant("Merchant");
    ArrayList<ReadablePermission> permissions = new ArrayList<>();
    actualReadableUser.setPermissions(permissions);
    actualReadableUser.setUserName("janedoe");
    List<ReadableGroup> actualGroups = actualReadableUser.getGroups();
    String actualLastAccess = actualReadableUser.getLastAccess();
    String actualLoginTime = actualReadableUser.getLoginTime();
    String actualMerchant = actualReadableUser.getMerchant();
    List<ReadablePermission> actualPermissions = actualReadableUser.getPermissions();
    String actualUserName = actualReadableUser.getUserName();
    boolean actualIsActiveResult = actualReadableUser.isActive();

    // Assert
    assertEquals("Last Access", actualLastAccess);
    assertEquals("Login Time", actualLoginTime);
    assertEquals("Merchant", actualMerchant);
    assertEquals("janedoe", actualUserName);
    assertNull(actualReadableUser.getDefaultLanguage());
    assertNull(actualReadableUser.getEmailAddress());
    assertNull(actualReadableUser.getFirstName());
    assertNull(actualReadableUser.getLastName());
    assertEquals(0L, actualReadableUser.getId().longValue());
    assertTrue(actualIsActiveResult);
    assertTrue(actualGroups.isEmpty());
    assertTrue(actualPermissions.isEmpty());
    assertSame(groups, actualGroups);
    assertSame(permissions, actualPermissions);
  }
}
