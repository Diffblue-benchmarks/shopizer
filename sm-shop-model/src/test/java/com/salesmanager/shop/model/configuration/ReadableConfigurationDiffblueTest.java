package com.salesmanager.shop.model.configuration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableConfigurationDiffblueTest {
  /**
   * Test new {@link ReadableConfiguration} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadableConfiguration}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableConfiguration.<init>()"})
  public void testNewReadableConfiguration() {
    // Arrange and Act
    ReadableConfiguration actualReadableConfiguration = new ReadableConfiguration();

    // Assert
    assertNull(actualReadableConfiguration.getCode());
    assertNull(actualReadableConfiguration.getKey());
    assertNull(actualReadableConfiguration.getType());
    assertNull(actualReadableConfiguration.getValue());
    assertEquals(0L, actualReadableConfiguration.getId().longValue());
    assertFalse(actualReadableConfiguration.isActive());
    assertTrue(actualReadableConfiguration.getIntegrationOptions().isEmpty());
    assertTrue(actualReadableConfiguration.getKeys().isEmpty());
  }
}
