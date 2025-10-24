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

public class PersistableConfigurationDiffblueTest {
  /**
   * Test new {@link PersistableConfiguration} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link PersistableConfiguration}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PersistableConfiguration.<init>()"})
  public void testNewPersistableConfiguration() {
    // Arrange and Act
    PersistableConfiguration actualPersistableConfiguration = new PersistableConfiguration();

    // Assert
    assertNull(actualPersistableConfiguration.getCode());
    assertNull(actualPersistableConfiguration.getKey());
    assertNull(actualPersistableConfiguration.getType());
    assertNull(actualPersistableConfiguration.getValue());
    assertEquals(0L, actualPersistableConfiguration.getId().longValue());
    assertFalse(actualPersistableConfiguration.isActive());
    assertTrue(actualPersistableConfiguration.getIntegrationOptions().isEmpty());
    assertTrue(actualPersistableConfiguration.getKeys().isEmpty());
  }
}
