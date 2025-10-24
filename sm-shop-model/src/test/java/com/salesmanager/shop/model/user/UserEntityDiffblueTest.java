package com.salesmanager.shop.model.user;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class UserEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link UserEntity}
   *   <li>{@link UserEntity#setActive(boolean)}
   *   <li>{@link UserEntity#setDefaultLanguage(String)}
   *   <li>{@link UserEntity#setEmailAddress(String)}
   *   <li>{@link UserEntity#setFirstName(String)}
   *   <li>{@link UserEntity#setLastName(String)}
   *   <li>{@link UserEntity#setUserName(String)}
   *   <li>{@link UserEntity#getDefaultLanguage()}
   *   <li>{@link UserEntity#getEmailAddress()}
   *   <li>{@link UserEntity#getFirstName()}
   *   <li>{@link UserEntity#getLastName()}
   *   <li>{@link UserEntity#getUserName()}
   *   <li>{@link UserEntity#isActive()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void UserEntity.<init>()",
    "String UserEntity.getDefaultLanguage()",
    "String UserEntity.getEmailAddress()",
    "String UserEntity.getFirstName()",
    "String UserEntity.getLastName()",
    "String UserEntity.getUserName()",
    "boolean UserEntity.isActive()",
    "void UserEntity.setActive(boolean)",
    "void UserEntity.setDefaultLanguage(String)",
    "void UserEntity.setEmailAddress(String)",
    "void UserEntity.setFirstName(String)",
    "void UserEntity.setLastName(String)",
    "void UserEntity.setUserName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    UserEntity actualUserEntity = new UserEntity();
    actualUserEntity.setActive(true);
    actualUserEntity.setDefaultLanguage("en");
    actualUserEntity.setEmailAddress("42 Main St");
    actualUserEntity.setFirstName("Jane");
    actualUserEntity.setLastName("Doe");
    actualUserEntity.setUserName("janedoe");
    String actualDefaultLanguage = actualUserEntity.getDefaultLanguage();
    String actualEmailAddress = actualUserEntity.getEmailAddress();
    String actualFirstName = actualUserEntity.getFirstName();
    String actualLastName = actualUserEntity.getLastName();
    String actualUserName = actualUserEntity.getUserName();
    boolean actualIsActiveResult = actualUserEntity.isActive();

    // Assert
    assertEquals("42 Main St", actualEmailAddress);
    assertEquals("Doe", actualLastName);
    assertEquals("Jane", actualFirstName);
    assertEquals("en", actualDefaultLanguage);
    assertEquals("janedoe", actualUserName);
    assertEquals(0L, actualUserEntity.getId().longValue());
    assertTrue(actualIsActiveResult);
  }
}
