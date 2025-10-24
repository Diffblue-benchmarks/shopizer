package com.salesmanager.core.model.customer.connection;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AbstractUserConnectionWithCompositeKeyDiffblueTest {
  /**
   * Test {@link AbstractUserConnectionWithCompositeKey#getProviderId()}.
   *
   * <p>Method under test: {@link AbstractUserConnectionWithCompositeKey#getProviderId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AbstractUserConnectionWithCompositeKey.getProviderId()"})
  public void testGetProviderId() {
    // Arrange, Act and Assert
    assertNull(new UserConnection().getProviderId());
  }

  /**
   * Test {@link AbstractUserConnectionWithCompositeKey#setProviderId(String)}.
   *
   * <p>Method under test: {@link AbstractUserConnectionWithCompositeKey#setProviderId(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AbstractUserConnectionWithCompositeKey.setProviderId(String)"})
  public void testSetProviderId() {
    // Arrange
    UserConnection userConnection = new UserConnection();

    // Act
    userConnection.setProviderId("42");

    // Assert
    assertEquals("42", userConnection.getProviderId());
    assertEquals("42", userConnection.getId().getProviderId());
  }

  /**
   * Test {@link AbstractUserConnectionWithCompositeKey#getProviderUserId()}.
   *
   * <p>Method under test: {@link AbstractUserConnectionWithCompositeKey#getProviderUserId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AbstractUserConnectionWithCompositeKey.getProviderUserId()"})
  public void testGetProviderUserId() {
    // Arrange, Act and Assert
    assertNull(new UserConnection().getProviderUserId());
  }

  /**
   * Test {@link AbstractUserConnectionWithCompositeKey#setProviderUserId(String)}.
   *
   * <p>Method under test: {@link AbstractUserConnectionWithCompositeKey#setProviderUserId(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AbstractUserConnectionWithCompositeKey.setProviderUserId(String)"})
  public void testSetProviderUserId() {
    // Arrange
    UserConnection userConnection = new UserConnection();

    // Act
    userConnection.setProviderUserId("42");

    // Assert
    assertEquals("42", userConnection.getProviderUserId());
    assertEquals("42", userConnection.getId().getProviderUserId());
  }

  /**
   * Test {@link AbstractUserConnectionWithCompositeKey#getUserId()}.
   *
   * <p>Method under test: {@link AbstractUserConnectionWithCompositeKey#getUserId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AbstractUserConnectionWithCompositeKey.getUserId()"})
  public void testGetUserId() {
    // Arrange, Act and Assert
    assertNull(new UserConnection().getUserId());
  }

  /**
   * Test {@link AbstractUserConnectionWithCompositeKey#setUserId(String)}.
   *
   * <p>Method under test: {@link AbstractUserConnectionWithCompositeKey#setUserId(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AbstractUserConnectionWithCompositeKey.setUserId(String)"})
  public void testSetUserId() {
    // Arrange
    UserConnection userConnection = new UserConnection();

    // Act
    userConnection.setUserId("42");

    // Assert
    assertEquals("42", userConnection.getUserId());
    assertEquals("42", userConnection.getId().getUserId());
  }

  /**
   * Test {@link AbstractUserConnectionWithCompositeKey#getId()}.
   *
   * <p>Method under test: {@link AbstractUserConnectionWithCompositeKey#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"UserConnectionPK AbstractUserConnectionWithCompositeKey.getId()"})
  public void testGetId() {
    // Arrange and Act
    UserConnectionPK actualId = new UserConnection().getId();

    // Assert
    assertNull(actualId.getProviderId());
    assertNull(actualId.getProviderUserId());
    assertNull(actualId.getUserId());
  }
}
