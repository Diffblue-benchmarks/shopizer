package com.salesmanager.core.business.modules.cms.impl;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class S3CacheManagerImplDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link S3CacheManagerImpl#S3CacheManagerImpl(String, String)}
   *   <li>{@link S3CacheManagerImpl#getBucketName()}
   *   <li>{@link S3CacheManagerImpl#getLocation()}
   *   <li>{@link S3CacheManagerImpl#getRegionName()}
   *   <li>{@link S3CacheManagerImpl#getRootName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void S3CacheManagerImpl.<init>(String, String)",
    "String S3CacheManagerImpl.getBucketName()",
    "String S3CacheManagerImpl.getLocation()",
    "String S3CacheManagerImpl.getRegionName()",
    "String S3CacheManagerImpl.getRootName()"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    S3CacheManagerImpl actualS3CacheManagerImpl =
        new S3CacheManagerImpl("s3://bucket-name/object-key", "us-east-2");
    String actualBucketName = actualS3CacheManagerImpl.getBucketName();
    String actualLocation = actualS3CacheManagerImpl.getLocation();
    String actualRegionName = actualS3CacheManagerImpl.getRegionName();

    // Assert
    assertEquals("s3://bucket-name/object-key", actualBucketName);
    assertEquals("s3://bucket-name/object-key", actualS3CacheManagerImpl.getRootName());
    assertEquals("us-east-2", actualLocation);
    assertEquals("us-east-2", actualRegionName);
  }
}
