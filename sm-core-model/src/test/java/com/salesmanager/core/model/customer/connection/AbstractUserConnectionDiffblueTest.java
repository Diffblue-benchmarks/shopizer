package com.salesmanager.core.model.customer.connection;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AbstractUserConnectionDiffblueTest {
  /**
   * Test {@link AbstractUserConnection#getAccessToken()}.
   *
   * <p>Method under test: {@link AbstractUserConnection#getAccessToken()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AbstractUserConnection.getAccessToken()"})
  public void testGetAccessToken() {
    // Arrange, Act and Assert
    assertNull(new UserConnection().getAccessToken());
  }

  /**
   * Test {@link AbstractUserConnection#setAccessToken(String)}.
   *
   * <p>Method under test: {@link AbstractUserConnection#setAccessToken(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AbstractUserConnection.setAccessToken(String)"})
  public void testSetAccessToken() {
    // Arrange
    UserConnection userConnection = new UserConnection();

    // Act
    userConnection.setAccessToken("ABC123");

    // Assert
    assertEquals("ABC123", userConnection.getAccessToken());
  }

  /**
   * Test {@link AbstractUserConnection#getDisplayName()}.
   *
   * <p>Method under test: {@link AbstractUserConnection#getDisplayName()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AbstractUserConnection.getDisplayName()"})
  public void testGetDisplayName() {
    // Arrange, Act and Assert
    assertNull(new UserConnection().getDisplayName());
  }

  /**
   * Test {@link AbstractUserConnection#setDisplayName(String)}.
   *
   * <p>Method under test: {@link AbstractUserConnection#setDisplayName(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AbstractUserConnection.setDisplayName(String)"})
  public void testSetDisplayName() {
    // Arrange
    UserConnection userConnection = new UserConnection();

    // Act
    userConnection.setDisplayName("Display Name");

    // Assert
    assertEquals("Display Name", userConnection.getDisplayName());
  }

  /**
   * Test {@link AbstractUserConnection#getExpireTime()}.
   *
   * <p>Method under test: {@link AbstractUserConnection#getExpireTime()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Long AbstractUserConnection.getExpireTime()"})
  public void testGetExpireTime() {
    // Arrange, Act and Assert
    assertNull(new UserConnection().getExpireTime());
  }

  /**
   * Test {@link AbstractUserConnection#setExpireTime(Long)}.
   *
   * <p>Method under test: {@link AbstractUserConnection#setExpireTime(Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AbstractUserConnection.setExpireTime(Long)"})
  public void testSetExpireTime() {
    // Arrange
    UserConnection userConnection = new UserConnection();

    // Act
    userConnection.setExpireTime(1L);

    // Assert
    assertEquals(1L, userConnection.getExpireTime().longValue());
  }

  /**
   * Test {@link AbstractUserConnection#getImageUrl()}.
   *
   * <p>Method under test: {@link AbstractUserConnection#getImageUrl()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AbstractUserConnection.getImageUrl()"})
  public void testGetImageUrl() {
    // Arrange, Act and Assert
    assertNull(new UserConnection().getImageUrl());
  }

  /**
   * Test {@link AbstractUserConnection#setImageUrl(String)}.
   *
   * <p>Method under test: {@link AbstractUserConnection#setImageUrl(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AbstractUserConnection.setImageUrl(String)"})
  public void testSetImageUrl() {
    // Arrange
    UserConnection userConnection = new UserConnection();

    // Act
    userConnection.setImageUrl("https://example.org/example");

    // Assert
    assertEquals("https://example.org/example", userConnection.getImageUrl());
  }

  /**
   * Test {@link AbstractUserConnection#getProfileUrl()}.
   *
   * <p>Method under test: {@link AbstractUserConnection#getProfileUrl()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AbstractUserConnection.getProfileUrl()"})
  public void testGetProfileUrl() {
    // Arrange, Act and Assert
    assertNull(new UserConnection().getProfileUrl());
  }

  /**
   * Test {@link AbstractUserConnection#setProfileUrl(String)}.
   *
   * <p>Method under test: {@link AbstractUserConnection#setProfileUrl(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AbstractUserConnection.setProfileUrl(String)"})
  public void testSetProfileUrl() {
    // Arrange
    UserConnection userConnection = new UserConnection();

    // Act
    userConnection.setProfileUrl("https://example.org/example");

    // Assert
    assertEquals("https://example.org/example", userConnection.getProfileUrl());
  }

  /**
   * Test {@link AbstractUserConnection#getRank()}.
   *
   * <p>Method under test: {@link AbstractUserConnection#getRank()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int AbstractUserConnection.getRank()"})
  public void testGetRank() {
    // Arrange, Act and Assert
    assertEquals(0, new UserConnection().getRank());
  }

  /**
   * Test {@link AbstractUserConnection#setRank(int)}.
   *
   * <p>Method under test: {@link AbstractUserConnection#setRank(int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AbstractUserConnection.setRank(int)"})
  public void testSetRank() {
    // Arrange
    UserConnection userConnection = new UserConnection();

    // Act
    userConnection.setRank(1);

    // Assert
    assertEquals(1, userConnection.getRank());
  }

  /**
   * Test {@link AbstractUserConnection#getRefreshToken()}.
   *
   * <p>Method under test: {@link AbstractUserConnection#getRefreshToken()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AbstractUserConnection.getRefreshToken()"})
  public void testGetRefreshToken() {
    // Arrange, Act and Assert
    assertNull(new UserConnection().getRefreshToken());
  }

  /**
   * Test {@link AbstractUserConnection#setRefreshToken(String)}.
   *
   * <p>Method under test: {@link AbstractUserConnection#setRefreshToken(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AbstractUserConnection.setRefreshToken(String)"})
  public void testSetRefreshToken() {
    // Arrange
    UserConnection userConnection = new UserConnection();

    // Act
    userConnection.setRefreshToken("ABC123");

    // Assert
    assertEquals("ABC123", userConnection.getRefreshToken());
  }

  /**
   * Test {@link AbstractUserConnection#getSecret()}.
   *
   * <p>Method under test: {@link AbstractUserConnection#getSecret()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AbstractUserConnection.getSecret()"})
  public void testGetSecret() {
    // Arrange, Act and Assert
    assertNull(new UserConnection().getSecret());
  }

  /**
   * Test {@link AbstractUserConnection#setSecret(String)}.
   *
   * <p>Method under test: {@link AbstractUserConnection#setSecret(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AbstractUserConnection.setSecret(String)"})
  public void testSetSecret() {
    // Arrange
    UserConnection userConnection = new UserConnection();

    // Act
    userConnection.setSecret("Secret");

    // Assert
    assertEquals("Secret", userConnection.getSecret());
  }
}
