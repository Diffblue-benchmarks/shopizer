package com.salesmanager.core.business.modules.cms.impl;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class LocalCacheManagerImplDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link LocalCacheManagerImpl#LocalCacheManagerImpl(String)}
   *   <li>{@link LocalCacheManagerImpl#getLocation()}
   *   <li>{@link LocalCacheManagerImpl#getRootName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void LocalCacheManagerImpl.<init>(String)",
    "String LocalCacheManagerImpl.getLocation()",
    "String LocalCacheManagerImpl.getRootName()"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    LocalCacheManagerImpl actualLocalCacheManagerImpl = new LocalCacheManagerImpl("Root Name");
    String actualLocation = actualLocalCacheManagerImpl.getLocation();

    // Assert
    assertEquals("", actualLocation);
    assertEquals("Root Name", actualLocalCacheManagerImpl.getRootName());
  }
}
