package com.salesmanager.core.business.modules.cms.impl;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class StoreCacheManagerImplDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link StoreCacheManagerImpl#getLocation()}
   *   <li>{@link StoreCacheManagerImpl#getRootName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String StoreCacheManagerImpl.getLocation()",
    "String StoreCacheManagerImpl.getRootName()"
  })
  public void testGettersAndSetters() {
    // Arrange
    StoreCacheManagerImpl storeCacheManagerImpl = new StoreCacheManagerImpl("Location", "Root");

    // Act
    String actualLocation = storeCacheManagerImpl.getLocation();

    // Assert
    assertEquals("Location", actualLocation);
    assertEquals("Root", storeCacheManagerImpl.getRootName());
  }
}
