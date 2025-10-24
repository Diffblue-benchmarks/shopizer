package com.salesmanager.core.business.modules.cms.impl;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class StaticContentCacheManagerImplDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link StaticContentCacheManagerImpl#getLocation()}
   *   <li>{@link StaticContentCacheManagerImpl#getRootName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String StaticContentCacheManagerImpl.getLocation()",
    "String StaticContentCacheManagerImpl.getRootName()"
  })
  public void testGettersAndSetters() {
    // Arrange
    StaticContentCacheManagerImpl staticContentCacheManagerImpl =
        new StaticContentCacheManagerImpl("Location", "Root");

    // Act
    String actualLocation = staticContentCacheManagerImpl.getLocation();

    // Assert
    assertEquals("Location", actualLocation);
    assertEquals("Root", staticContentCacheManagerImpl.getRootName());
  }
}
