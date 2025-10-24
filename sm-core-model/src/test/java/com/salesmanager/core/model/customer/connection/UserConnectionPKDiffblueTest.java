package com.salesmanager.core.model.customer.connection;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class UserConnectionPKDiffblueTest {
  /**
   * Test {@link UserConnectionPK#equals(Object)}, and {@link UserConnectionPK#hashCode()}.
   *
   * <ul>
   *   <li>When other is equal.
   *   <li>Then return equal.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link UserConnectionPK#equals(Object)}
   *   <li>{@link UserConnectionPK#hashCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean UserConnectionPK.equals(Object)", "int UserConnectionPK.hashCode()"})
  public void testEqualsAndHashCode_whenOtherIsEqual_thenReturnEqual() {
    // Arrange
    UserConnectionPK userConnectionPK = new UserConnectionPK();
    userConnectionPK.setProviderId("42");
    userConnectionPK.setProviderUserId("42");
    userConnectionPK.setUserId("42");

    UserConnectionPK userConnectionPK2 = new UserConnectionPK();
    userConnectionPK2.setProviderId("42");
    userConnectionPK2.setProviderUserId("42");
    userConnectionPK2.setUserId("42");

    // Act and Assert
    assertEquals(userConnectionPK, userConnectionPK2);
    int expectedHashCodeResult = userConnectionPK.hashCode();
    assertEquals(expectedHashCodeResult, userConnectionPK2.hashCode());
  }

  /**
   * Test {@link UserConnectionPK#equals(Object)}, and {@link UserConnectionPK#hashCode()}.
   *
   * <ul>
   *   <li>When other is same.
   *   <li>Then return equal.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link UserConnectionPK#equals(Object)}
   *   <li>{@link UserConnectionPK#hashCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean UserConnectionPK.equals(Object)", "int UserConnectionPK.hashCode()"})
  public void testEqualsAndHashCode_whenOtherIsSame_thenReturnEqual() {
    // Arrange
    UserConnectionPK userConnectionPK = new UserConnectionPK();
    userConnectionPK.setProviderId("42");
    userConnectionPK.setProviderUserId("42");
    userConnectionPK.setUserId("42");

    // Act and Assert
    assertEquals(userConnectionPK, userConnectionPK);
    int expectedHashCodeResult = userConnectionPK.hashCode();
    assertEquals(expectedHashCodeResult, userConnectionPK.hashCode());
  }

  /**
   * Test {@link UserConnectionPK#equals(Object)}.
   *
   * <ul>
   *   <li>When other is different.
   *   <li>Then return not equal.
   * </ul>
   *
   * <p>Method under test: {@link UserConnectionPK#equals(Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean UserConnectionPK.equals(Object)", "int UserConnectionPK.hashCode()"})
  public void testEquals_whenOtherIsDifferent_thenReturnNotEqual() {
    // Arrange
    UserConnectionPK userConnectionPK = new UserConnectionPK();
    userConnectionPK.setProviderId("Provider Id");
    userConnectionPK.setProviderUserId("42");
    userConnectionPK.setUserId("42");

    UserConnectionPK userConnectionPK2 = new UserConnectionPK();
    userConnectionPK2.setProviderId("42");
    userConnectionPK2.setProviderUserId("42");
    userConnectionPK2.setUserId("42");

    // Act and Assert
    assertNotEquals(userConnectionPK, userConnectionPK2);
  }

  /**
   * Test {@link UserConnectionPK#equals(Object)}.
   *
   * <ul>
   *   <li>When other is different.
   *   <li>Then return not equal.
   * </ul>
   *
   * <p>Method under test: {@link UserConnectionPK#equals(Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean UserConnectionPK.equals(Object)", "int UserConnectionPK.hashCode()"})
  public void testEquals_whenOtherIsDifferent_thenReturnNotEqual2() {
    // Arrange
    UserConnectionPK userConnectionPK = new UserConnectionPK();
    userConnectionPK.setProviderId("42");
    userConnectionPK.setProviderUserId("Provider User Id");
    userConnectionPK.setUserId("42");

    UserConnectionPK userConnectionPK2 = new UserConnectionPK();
    userConnectionPK2.setProviderId("42");
    userConnectionPK2.setProviderUserId("42");
    userConnectionPK2.setUserId("42");

    // Act and Assert
    assertNotEquals(userConnectionPK, userConnectionPK2);
  }

  /**
   * Test {@link UserConnectionPK#equals(Object)}.
   *
   * <ul>
   *   <li>When other is different.
   *   <li>Then return not equal.
   * </ul>
   *
   * <p>Method under test: {@link UserConnectionPK#equals(Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean UserConnectionPK.equals(Object)", "int UserConnectionPK.hashCode()"})
  public void testEquals_whenOtherIsDifferent_thenReturnNotEqual3() {
    // Arrange
    UserConnectionPK userConnectionPK = new UserConnectionPK();
    userConnectionPK.setProviderId("42");
    userConnectionPK.setProviderUserId("42");
    userConnectionPK.setUserId("User Id");

    UserConnectionPK userConnectionPK2 = new UserConnectionPK();
    userConnectionPK2.setProviderId("42");
    userConnectionPK2.setProviderUserId("42");
    userConnectionPK2.setUserId("42");

    // Act and Assert
    assertNotEquals(userConnectionPK, userConnectionPK2);
  }

  /**
   * Test {@link UserConnectionPK#equals(Object)}.
   *
   * <ul>
   *   <li>When other is {@code null}.
   *   <li>Then return not equal.
   * </ul>
   *
   * <p>Method under test: {@link UserConnectionPK#equals(Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean UserConnectionPK.equals(Object)", "int UserConnectionPK.hashCode()"})
  public void testEquals_whenOtherIsNull_thenReturnNotEqual() {
    // Arrange
    UserConnectionPK userConnectionPK = new UserConnectionPK();
    userConnectionPK.setProviderId("42");
    userConnectionPK.setProviderUserId("42");
    userConnectionPK.setUserId("42");

    // Act and Assert
    assertNotEquals(userConnectionPK, null);
  }

  /**
   * Test {@link UserConnectionPK#equals(Object)}.
   *
   * <ul>
   *   <li>When other is wrong type.
   *   <li>Then return not equal.
   * </ul>
   *
   * <p>Method under test: {@link UserConnectionPK#equals(Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean UserConnectionPK.equals(Object)", "int UserConnectionPK.hashCode()"})
  public void testEquals_whenOtherIsWrongType_thenReturnNotEqual() {
    // Arrange
    UserConnectionPK userConnectionPK = new UserConnectionPK();
    userConnectionPK.setProviderId("42");
    userConnectionPK.setProviderUserId("42");
    userConnectionPK.setUserId("42");

    // Act and Assert
    assertNotEquals(userConnectionPK, "Different type to UserConnectionPK");
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link UserConnectionPK}
   *   <li>{@link UserConnectionPK#setProviderId(String)}
   *   <li>{@link UserConnectionPK#setProviderUserId(String)}
   *   <li>{@link UserConnectionPK#setUserId(String)}
   *   <li>{@link UserConnectionPK#getProviderId()}
   *   <li>{@link UserConnectionPK#getProviderUserId()}
   *   <li>{@link UserConnectionPK#getUserId()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void UserConnectionPK.<init>()",
    "String UserConnectionPK.getProviderId()",
    "String UserConnectionPK.getProviderUserId()",
    "String UserConnectionPK.getUserId()",
    "void UserConnectionPK.setProviderId(String)",
    "void UserConnectionPK.setProviderUserId(String)",
    "void UserConnectionPK.setUserId(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    UserConnectionPK actualUserConnectionPK = new UserConnectionPK();
    actualUserConnectionPK.setProviderId("42");
    actualUserConnectionPK.setProviderUserId("42");
    actualUserConnectionPK.setUserId("42");
    String actualProviderId = actualUserConnectionPK.getProviderId();
    String actualProviderUserId = actualUserConnectionPK.getProviderUserId();

    // Assert
    assertEquals("42", actualProviderId);
    assertEquals("42", actualProviderUserId);
    assertEquals("42", actualUserConnectionPK.getUserId());
  }
}
