package com.salesmanager.core.business.modules.cms.impl;

import static org.junit.Assert.assertEquals;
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
   *   <li>{@link DownloadCacheManagerImpl#getLocation()}
   *   <li>{@link DownloadCacheManagerImpl#getRootName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String DownloadCacheManagerImpl.getLocation()",
    "String DownloadCacheManagerImpl.getRootName()"
  })
  public void testGettersAndSetters() {
    // Arrange
    DownloadCacheManagerImpl downloadCacheManagerImpl =
        new DownloadCacheManagerImpl("Location", "Root");

    // Act
    String actualLocation = downloadCacheManagerImpl.getLocation();

    // Assert
    assertEquals("Location", actualLocation);
    assertEquals("Root", downloadCacheManagerImpl.getRootName());
  }
}
