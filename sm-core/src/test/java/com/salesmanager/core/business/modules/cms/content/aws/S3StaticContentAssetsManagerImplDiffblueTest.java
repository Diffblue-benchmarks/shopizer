package com.salesmanager.core.business.modules.cms.content.aws;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.modules.cms.impl.CMSManager;
import com.salesmanager.core.business.modules.cms.impl.GCPCacheManagerImpl;
import java.util.Optional;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class S3StaticContentAssetsManagerImplDiffblueTest {
  /**
   * Test {@link S3StaticContentAssetsManagerImpl#listFolders(String, Optional)}.
   *
   * <p>Method under test: {@link S3StaticContentAssetsManagerImpl#listFolders(String, Optional)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List S3StaticContentAssetsManagerImpl.listFolders(String, Optional)"
  })
  public void testListFolders() throws ServiceException {
    // Arrange
    S3StaticContentAssetsManagerImpl instance = S3StaticContentAssetsManagerImpl.getInstance();
    Optional<String> path = Optional.of("42");

    // Act and Assert
    assertNull(instance.listFolders("Merchant Store Code", path));
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link S3StaticContentAssetsManagerImpl}
   *   <li>{@link S3StaticContentAssetsManagerImpl#setCmsManager(CMSManager)}
   *   <li>{@link S3StaticContentAssetsManagerImpl#addFolder(String, String, Optional)}
   *   <li>{@link S3StaticContentAssetsManagerImpl#removeFolder(String, String, Optional)}
   *   <li>{@link S3StaticContentAssetsManagerImpl#getCmsManager()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void S3StaticContentAssetsManagerImpl.<init>()",
    "void S3StaticContentAssetsManagerImpl.addFolder(String, String, Optional)",
    "CMSManager S3StaticContentAssetsManagerImpl.getCmsManager()",
    "void S3StaticContentAssetsManagerImpl.removeFolder(String, String, Optional)",
    "void S3StaticContentAssetsManagerImpl.setCmsManager(CMSManager)"
  })
  public void testGettersAndSetters() throws ServiceException {
    // Arrange and Act
    S3StaticContentAssetsManagerImpl actualS3StaticContentAssetsManagerImpl =
        new S3StaticContentAssetsManagerImpl();
    GCPCacheManagerImpl cmsManager = new GCPCacheManagerImpl();
    actualS3StaticContentAssetsManagerImpl.setCmsManager(cmsManager);
    Optional<String> folderPath = Optional.of("42");
    actualS3StaticContentAssetsManagerImpl.addFolder(
        "Merchant Store Code", "Folder Name", folderPath);
    Optional<String> folderPath2 = Optional.of("42");
    actualS3StaticContentAssetsManagerImpl.removeFolder(
        "Merchant Store Code", "Folder Name", folderPath2);

    // Assert
    assertSame(cmsManager, actualS3StaticContentAssetsManagerImpl.getCmsManager());
  }
}
