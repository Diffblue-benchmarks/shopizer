package com.salesmanager.core.business.modules.cms.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class DownloadCacheManagerImplDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link DownloadCacheManagerImpl#DownloadCacheManagerImpl(String, String)}
   *   <li>{@link DownloadCacheManagerImpl#getLocation()}
   *   <li>{@link DownloadCacheManagerImpl#getRootName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void DownloadCacheManagerImpl.<init>(String, String)",
    "String DownloadCacheManagerImpl.getLocation()",
    "String DownloadCacheManagerImpl.getRootName()"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    DownloadCacheManagerImpl actualDownloadCacheManagerImpl =
        new DownloadCacheManagerImpl("Location", "Root");
    String actualLocation = actualDownloadCacheManagerImpl.getLocation();

    // Assert
    assertEquals("Location", actualLocation);
    assertEquals("Root", actualDownloadCacheManagerImpl.getRootName());
    assertNull(actualDownloadCacheManagerImpl.getTreeCache());
  }
}
