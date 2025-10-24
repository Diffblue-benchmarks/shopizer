package com.salesmanager.shop.utils;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ServerConfigDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ServerConfig#setApplicationHost(String)}
   *   <li>{@link ServerConfig#getApplicationHost()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String ServerConfig.getApplicationHost()",
    "void ServerConfig.setApplicationHost(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    ServerConfig serverConfig = new ServerConfig();

    // Act
    serverConfig.setApplicationHost("localhost");

    // Assert
    assertEquals("localhost", serverConfig.getApplicationHost());
  }
}
