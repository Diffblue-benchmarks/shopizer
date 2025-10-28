package com.salesmanager.core.business.modules.cms.content.gcp;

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
    Optional<String> folderPath = Optional.of("42");
    gcpStaticContentAssetsManagerImpl.addFolder("Merchant Store Code", "Folder Name", folderPath);
    Optional<String> folderPath2 = Optional.of("42");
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
  @MethodsUnderTest({
    "java.util.List GCPStaticContentAssetsManagerImpl.listFolders(String, Optional)"
  })
  public void testListFolders() throws ServiceException {
    // Arrange
    Optional<String> folderPath = Optional.of("42");

    // Act and Assert
    assertNull(gCPStaticContentAssetsManagerImpl.listFolders("Merchant Store Code", folderPath));
  }
}
