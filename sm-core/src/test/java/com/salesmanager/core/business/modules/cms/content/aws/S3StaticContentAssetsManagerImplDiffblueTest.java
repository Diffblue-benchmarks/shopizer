package com.salesmanager.core.business.modules.cms.content.aws;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import ch.qos.logback.core.util.COWArrayList;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.modules.cms.impl.CMSManager;
import com.salesmanager.core.business.modules.cms.impl.GCPCacheManagerImpl;
import com.salesmanager.core.model.content.InputContentFile;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {S3StaticContentAssetsManagerImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class S3StaticContentAssetsManagerImplDiffblueTest {
  @Autowired private S3StaticContentAssetsManagerImpl s3StaticContentAssetsManagerImpl;

  /**
   * Test {@link S3StaticContentAssetsManagerImpl#addFiles(String, Optional, List)}.
   *
   * <ul>
   *   <li>Given {@code false}.
   *   <li>When {@link COWArrayList} {@link COWArrayList#isEmpty()} return {@code false}.
   *   <li>Then calls {@link COWArrayList#isEmpty()}.
   * </ul>
   *
   * <p>Method under test: {@link S3StaticContentAssetsManagerImpl#addFiles(String, Optional, List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void S3StaticContentAssetsManagerImpl.addFiles(String, Optional, List)"})
  public void testAddFiles_givenFalse_whenCOWArrayListIsEmptyReturnFalse_thenCallsIsEmpty()
      throws ServiceException {
    // Arrange
    Optional<String> folderPath = Optional.of("foo");
    COWArrayList<InputContentFile> inputStaticContentDataList = mock(COWArrayList.class);
    when(inputStaticContentDataList.isEmpty()).thenReturn(false);

    ArrayList<InputContentFile> inputContentFileList = new ArrayList<>();
    when(inputStaticContentDataList.iterator()).thenReturn(inputContentFileList.iterator());

    // Act
    s3StaticContentAssetsManagerImpl.addFiles(
        "Merchant Store Code", folderPath, inputStaticContentDataList);

    // Assert
    verify(inputStaticContentDataList).isEmpty();
    verify(inputStaticContentDataList).iterator();
  }

  /**
   * Test {@link S3StaticContentAssetsManagerImpl#listFolders(String, Optional)}.
   *
   * <p>Method under test: {@link S3StaticContentAssetsManagerImpl#listFolders(String, Optional)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List S3StaticContentAssetsManagerImpl.listFolders(String, Optional)"})
  public void testListFolders() throws ServiceException {
    // Arrange
    S3StaticContentAssetsManagerImpl instance = S3StaticContentAssetsManagerImpl.getInstance();
    Optional<String> path = Optional.of("foo");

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
    Optional<String> folderPath = Optional.of("foo");
    actualS3StaticContentAssetsManagerImpl.addFolder(
        "Merchant Store Code", "Folder Name", folderPath);
    Optional<String> folderPath2 = Optional.of("foo");
    actualS3StaticContentAssetsManagerImpl.removeFolder(
        "Merchant Store Code", "Folder Name", folderPath2);

    // Assert
    assertSame(cmsManager, actualS3StaticContentAssetsManagerImpl.getCmsManager());
  }
}
