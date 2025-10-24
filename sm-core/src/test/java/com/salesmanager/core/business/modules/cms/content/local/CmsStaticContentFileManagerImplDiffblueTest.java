package com.salesmanager.core.business.modules.cms.content.local;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.modules.cms.impl.CMSManager;
import com.salesmanager.core.business.modules.cms.impl.LocalCacheManagerImpl;
import com.salesmanager.core.model.content.FileContentType;
import java.util.Optional;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CmsStaticContentFileManagerImplDiffblueTest {
  /**
   * Test {@link CmsStaticContentFileManagerImpl#getFile(String, Optional, FileContentType,
   * String)}.
   *
   * <p>Method under test: {@link CmsStaticContentFileManagerImpl#getFile(String, Optional,
   * FileContentType, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.content.OutputContentFile CmsStaticContentFileManagerImpl.getFile(String, Optional, FileContentType, String)"
  })
  public void testGetFile() throws ServiceException {
    // Arrange
    CmsStaticContentFileManagerImpl instance = CmsStaticContentFileManagerImpl.getInstance();
    Optional<String> folderPath = Optional.of("foo");

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            instance.getFile(
                "Merchant Store Code", folderPath, FileContentType.STATIC_FILE, "foo.txt"));
  }

  /**
   * Test {@link CmsStaticContentFileManagerImpl#getFiles(String, Optional, FileContentType)}.
   *
   * <p>Method under test: {@link CmsStaticContentFileManagerImpl#getFiles(String, Optional,
   * FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List CmsStaticContentFileManagerImpl.getFiles(String, Optional, FileContentType)"
  })
  public void testGetFiles() throws ServiceException {
    // Arrange
    CmsStaticContentFileManagerImpl instance = CmsStaticContentFileManagerImpl.getInstance();
    Optional<String> folderPath = Optional.of("foo");

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> instance.getFiles("Merchant Store Code", folderPath, FileContentType.STATIC_FILE));
  }

  /**
   * Test {@link CmsStaticContentFileManagerImpl#getFileNames(String, Optional, FileContentType)}.
   *
   * <p>Method under test: {@link CmsStaticContentFileManagerImpl#getFileNames(String, Optional,
   * FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List CmsStaticContentFileManagerImpl.getFileNames(String, Optional, FileContentType)"
  })
  public void testGetFileNames() throws ServiceException {
    // Arrange
    CmsStaticContentFileManagerImpl instance = CmsStaticContentFileManagerImpl.getInstance();
    Optional<String> folderPath = Optional.of("foo");

    // Act and Assert
    assertTrue(
        instance
            .getFileNames("Merchant Store Code", folderPath, FileContentType.STATIC_FILE)
            .isEmpty());
  }

  /**
   * Test {@link CmsStaticContentFileManagerImpl#listFolders(String, Optional)}.
   *
   * <p>Method under test: {@link CmsStaticContentFileManagerImpl#listFolders(String, Optional)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List CmsStaticContentFileManagerImpl.listFolders(String, Optional)"
  })
  public void testListFolders() throws ServiceException {
    // Arrange
    CmsStaticContentFileManagerImpl instance = CmsStaticContentFileManagerImpl.getInstance();
    Optional<String> folderPath = Optional.of("foo");

    // Act and Assert
    assertNull(instance.listFolders("Merchant Store Code", folderPath));
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CmsStaticContentFileManagerImpl}
   *   <li>{@link CmsStaticContentFileManagerImpl#setCacheManager(LocalCacheManagerImpl)}
   *   <li>{@link CmsStaticContentFileManagerImpl#setRootName(String)}
   *   <li>{@link CmsStaticContentFileManagerImpl#getCacheManager()}
   *   <li>{@link CmsStaticContentFileManagerImpl#getCmsManager()}
   *   <li>{@link CmsStaticContentFileManagerImpl#getRootName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CmsStaticContentFileManagerImpl.<init>()",
    "LocalCacheManagerImpl CmsStaticContentFileManagerImpl.getCacheManager()",
    "CMSManager CmsStaticContentFileManagerImpl.getCmsManager()",
    "String CmsStaticContentFileManagerImpl.getRootName()",
    "void CmsStaticContentFileManagerImpl.setCacheManager(LocalCacheManagerImpl)",
    "void CmsStaticContentFileManagerImpl.setRootName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CmsStaticContentFileManagerImpl actualCmsStaticContentFileManagerImpl =
        new CmsStaticContentFileManagerImpl();
    LocalCacheManagerImpl cacheManager = new LocalCacheManagerImpl("Root Name");
    actualCmsStaticContentFileManagerImpl.setCacheManager(cacheManager);
    actualCmsStaticContentFileManagerImpl.setRootName("Root Name");
    LocalCacheManagerImpl actualCacheManager =
        actualCmsStaticContentFileManagerImpl.getCacheManager();
    CMSManager actualCmsManager = actualCmsStaticContentFileManagerImpl.getCmsManager();

    // Assert
    assertEquals("Root Name", actualCmsStaticContentFileManagerImpl.getRootName());
    assertNull(actualCmsManager);
    assertSame(cacheManager, actualCacheManager);
  }
}
