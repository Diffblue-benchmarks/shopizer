package com.salesmanager.core.business.modules.cms.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class GCPCacheManagerImplDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link GCPCacheManagerImpl#setBucketName(String)}
   *   <li>{@link GCPCacheManagerImpl#getBucketName()}
   *   <li>{@link GCPCacheManagerImpl#getLocation()}
   *   <li>{@link GCPCacheManagerImpl#getRootName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String GCPCacheManagerImpl.getBucketName()",
    "String GCPCacheManagerImpl.getLocation()",
    "String GCPCacheManagerImpl.getRootName()",
    "void GCPCacheManagerImpl.setBucketName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    GCPCacheManagerImpl gcpCacheManagerImpl = new GCPCacheManagerImpl();

    // Act
    gcpCacheManagerImpl.setBucketName("bucket-name");
    String actualBucketName = gcpCacheManagerImpl.getBucketName();
    String actualLocation = gcpCacheManagerImpl.getLocation();

    // Assert
    assertEquals("bucket-name", actualBucketName);
    assertEquals("bucket-name", gcpCacheManagerImpl.getRootName());
    assertNull(actualLocation);
  }
}
