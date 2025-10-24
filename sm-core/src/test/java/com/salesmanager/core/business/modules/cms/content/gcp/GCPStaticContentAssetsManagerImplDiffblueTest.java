package com.salesmanager.core.business.modules.cms.content.gcp;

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
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {GCPStaticContentAssetsManagerImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class GCPStaticContentAssetsManagerImplDiffblueTest {
  @MockBean(name = "gcpAssetsManager")
  private CMSManager cMSManager;

  @Autowired private GCPStaticContentAssetsManagerImpl gCPStaticContentAssetsManagerImpl;

  /**
   * Test {@link GCPStaticContentAssetsManagerImpl#addFiles(String, Optional, List)}.
   *
   * <ul>
   *   <li>Given {@code false}.
   *   <li>When {@link COWArrayList} {@link COWArrayList#isEmpty()} return {@code false}.
   *   <li>Then calls {@link COWArrayList#isEmpty()}.
   * </ul>
   *
   * <p>Method under test: {@link GCPStaticContentAssetsManagerImpl#addFiles(String, Optional,
   * List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void GCPStaticContentAssetsManagerImpl.addFiles(String, Optional, List)"})
  public void testAddFiles_givenFalse_whenCOWArrayListIsEmptyReturnFalse_thenCallsIsEmpty()
      throws ServiceException {
    // Arrange
    Optional<String> folderPath = Optional.of("foo");
    COWArrayList<InputContentFile> inputStaticContentDataList = mock(COWArrayList.class);
    when(inputStaticContentDataList.isEmpty()).thenReturn(false);

    ArrayList<InputContentFile> inputContentFileList = new ArrayList<>();
    when(inputStaticContentDataList.iterator()).thenReturn(inputContentFileList.iterator());

    // Act
    gCPStaticContentAssetsManagerImpl.addFiles(
        "Merchant Store Code", folderPath, inputStaticContentDataList);

    // Assert
    verify(inputStaticContentDataList).isEmpty();
    verify(inputStaticContentDataList).iterator();
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link GCPStaticContentAssetsManagerImpl#setCmsManager(CMSManager)}
   *   <li>{@link GCPStaticContentAssetsManagerImpl#addFolder(String, String, Optional)}
   *   <li>{@link GCPStaticContentAssetsManagerImpl#removeFolder(String, String, Optional)}
   *   <li>{@link GCPStaticContentAssetsManagerImpl#getCmsManager()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void GCPStaticContentAssetsManagerImpl.addFolder(String, String, Optional)",
    "CMSManager GCPStaticContentAssetsManagerImpl.getCmsManager()",
    "void GCPStaticContentAssetsManagerImpl.removeFolder(String, String, Optional)",
    "void GCPStaticContentAssetsManagerImpl.setCmsManager(CMSManager)"
  })
  public void testGettersAndSetters() throws ServiceException {
    // Arrange
    GCPStaticContentAssetsManagerImpl gcpStaticContentAssetsManagerImpl =
        new GCPStaticContentAssetsManagerImpl();
    GCPCacheManagerImpl cmsManager = new GCPCacheManagerImpl();

    // Act
    gcpStaticContentAssetsManagerImpl.setCmsManager(cmsManager);
    Optional<String> folderPath = Optional.of("foo");
    gcpStaticContentAssetsManagerImpl.addFolder("Merchant Store Code", "Folder Name", folderPath);
    Optional<String> folderPath2 = Optional.of("foo");
    gcpStaticContentAssetsManagerImpl.removeFolder(
        "Merchant Store Code", "Folder Name", folderPath2);

    // Assert
    assertSame(cmsManager, gcpStaticContentAssetsManagerImpl.getCmsManager());
  }

  /**
   * Test {@link GCPStaticContentAssetsManagerImpl#listFolders(String, Optional)}.
   *
   * <p>Method under test: {@link GCPStaticContentAssetsManagerImpl#listFolders(String, Optional)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List GCPStaticContentAssetsManagerImpl.listFolders(String, Optional)"})
  public void testListFolders() throws ServiceException {
    // Arrange
    Optional<String> folderPath = Optional.of("foo");

    // Act and Assert
    assertNull(gCPStaticContentAssetsManagerImpl.listFolders("Merchant Store Code", folderPath));
  }
}
