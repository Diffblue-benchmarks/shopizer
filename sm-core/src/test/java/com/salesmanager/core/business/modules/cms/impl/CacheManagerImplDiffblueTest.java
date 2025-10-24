package com.salesmanager.core.business.modules.cms.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CacheManagerImplDiffblueTest {
  /**
   * Test {@link CacheManagerImpl#init(String, String)}.
   *
   * <p>Method under test: {@link CacheManagerImpl#init(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CacheManagerImpl.init(String, String)"})
  public void testInit() {
    // Arrange
    DownloadCacheManagerImpl downloadCacheManagerImpl =
        new DownloadCacheManagerImpl("Location", "Root");

    // Act
    downloadCacheManagerImpl.init("Named Cache", "Location Folder");

    // Assert
    assertEquals("Location Folder", downloadCacheManagerImpl.getLocation());
  }

  /**
   * Test {@link CacheManagerImpl#getTreeCache()}.
   *
   * <p>Method under test: {@link CacheManagerImpl#getTreeCache()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"org.infinispan.tree.TreeCache CacheManagerImpl.getTreeCache()"})
  public void testGetTreeCache() {
    // Arrange, Act and Assert
    assertNull(new DownloadCacheManagerImpl("Location", "Root").getTreeCache());
  }
}
