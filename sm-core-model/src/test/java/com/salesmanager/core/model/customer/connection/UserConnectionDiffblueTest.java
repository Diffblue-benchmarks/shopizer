package com.salesmanager.core.model.customer.connection;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class UserConnectionDiffblueTest {
  /**
   * Test new {@link UserConnection} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link UserConnection}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserConnection.<init>()"})
  public void testNewUserConnection() {
    // Arrange and Act
    UserConnection actualUserConnection = new UserConnection();

    // Assert
    assertNull(actualUserConnection.getExpireTime());
    assertNull(actualUserConnection.getAccessToken());
    assertNull(actualUserConnection.getDisplayName());
    assertNull(actualUserConnection.getImageUrl());
    assertNull(actualUserConnection.getProfileUrl());
    assertNull(actualUserConnection.getRefreshToken());
    assertNull(actualUserConnection.getSecret());
    assertNull(actualUserConnection.getProviderId());
    assertNull(actualUserConnection.getProviderUserId());
    assertNull(actualUserConnection.getUserId());
    assertEquals(0, actualUserConnection.getRank());
  }
}
