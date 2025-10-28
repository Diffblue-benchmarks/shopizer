package com.salesmanager.core.business.modules.cms.content.infinispan;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.modules.cms.impl.CMSManager;
import com.salesmanager.core.business.modules.cms.impl.CacheManager;
import com.salesmanager.core.business.modules.cms.impl.DownloadCacheManagerImpl;
import com.salesmanager.core.model.content.FileContentType;
import com.salesmanager.core.model.content.InputContentFile;
import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CmsStaticContentFileManagerImplDiffblueTest {
  /**
   * Test {@link CmsStaticContentFileManagerImpl#addFile(String, Optional, InputContentFile)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link CmsStaticContentFileManagerImpl#addFile(String, Optional,
   * InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CmsStaticContentFileManagerImpl.addFile(String, Optional, InputContentFile)"
  })
  public void testAddFile_thenThrowServiceException()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    CmsStaticContentFileManagerImpl instance = CmsStaticContentFileManagerImpl.getInstance();
    instance.setCacheManager(new DownloadCacheManagerImpl("Location", "Root"));
    Optional<String> path = Optional.of("42");

    InputContentFile inputStaticContentData = new InputContentFile();
    inputStaticContentData.setFile(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    inputStaticContentData.setFileContentType(FileContentType.STATIC_FILE);
    inputStaticContentData.setFileName("foo.txt");
    inputStaticContentData.setMimeType("text/plain");
    inputStaticContentData.setPath("Path");

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> instance.addFile("Merchant Store Code", path, inputStaticContentData));
  }

  /**
   * Test {@link CmsStaticContentFileManagerImpl#addFiles(String, Optional, List)}.
   *
   * <ul>
   *   <li>Given {@link InputContentFile} (default constructor) Path is {@code Path}.
   *   <li>When {@link ArrayList#ArrayList()} add {@link InputContentFile} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link CmsStaticContentFileManagerImpl#addFiles(String, Optional, List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CmsStaticContentFileManagerImpl.addFiles(String, Optional, List)"})
  public void testAddFiles_givenInputContentFilePathIsPath_whenArrayListAddInputContentFile()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    CmsStaticContentFileManagerImpl instance = CmsStaticContentFileManagerImpl.getInstance();
    Optional<String> path = Optional.of("42");

    InputContentFile inputContentFile = new InputContentFile();
    inputContentFile.setFile(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    inputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    inputContentFile.setFileName("foo.txt");
    inputContentFile.setMimeType("text/plain");
    inputContentFile.setPath("Path");

    ArrayList<InputContentFile> inputStaticContentDataList = new ArrayList<>();
    inputStaticContentDataList.add(inputContentFile);

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> instance.addFiles("Merchant Store Code", path, inputStaticContentDataList));
  }

  /**
   * Test {@link CmsStaticContentFileManagerImpl#addFiles(String, Optional, List)}.
   *
   * <ul>
   *   <li>Given Instance.
   *   <li>When {@link ArrayList#ArrayList()}.
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link CmsStaticContentFileManagerImpl#addFiles(String, Optional, List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CmsStaticContentFileManagerImpl.addFiles(String, Optional, List)"})
  public void testAddFiles_givenInstance_whenArrayList_thenThrowServiceException()
      throws ServiceException {
    // Arrange
    CmsStaticContentFileManagerImpl instance = CmsStaticContentFileManagerImpl.getInstance();
    Optional<String> path = Optional.of("42");

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> instance.addFiles("Merchant Store Code", path, new ArrayList<>()));
  }

  /**
   * Test {@link CmsStaticContentFileManagerImpl#removeFiles(String, Optional)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link CmsStaticContentFileManagerImpl#removeFiles(String, Optional)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CmsStaticContentFileManagerImpl.removeFiles(String, Optional)"})
  public void testRemoveFiles_thenThrowServiceException() throws ServiceException {
    // Arrange
    CmsStaticContentFileManagerImpl instance = CmsStaticContentFileManagerImpl.getInstance();
    instance.setCacheManager(
        new DownloadCacheManagerImpl(
            "Removing all images for {} merchant ", "Removing all images for {} merchant "));
    Optional<String> path = Optional.of("42");

    // Act and Assert
    assertThrows(ServiceException.class, () -> instance.removeFiles("Merchant Store Code", path));
  }

  /**
   * Test {@link CmsStaticContentFileManagerImpl#getFileNames(String, Optional, FileContentType)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link CmsStaticContentFileManagerImpl#getFileNames(String, Optional,
   * FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List CmsStaticContentFileManagerImpl.getFileNames(String, Optional, FileContentType)"
  })
  public void testGetFileNames_thenThrowServiceException() throws ServiceException {
    // Arrange
    CmsStaticContentFileManagerImpl instance = CmsStaticContentFileManagerImpl.getInstance();
    instance.setCacheManager(new DownloadCacheManagerImpl("Location", "Root"));
    Optional<String> path = Optional.of("42");

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> instance.getFileNames("Merchant Store Code", path, FileContentType.STATIC_FILE));
  }

  /**
   * Test {@link CmsStaticContentFileManagerImpl#listFolders(String, Optional)}.
   *
   * <p>Method under test: {@link CmsStaticContentFileManagerImpl#listFolders(String, Optional)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CmsStaticContentFileManagerImpl.listFolders(String, Optional)"})
  public void testListFolders() throws ServiceException {
    // Arrange
    CmsStaticContentFileManagerImpl instance = CmsStaticContentFileManagerImpl.getInstance();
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
   *   <li>default or parameterless constructor of {@link CmsStaticContentFileManagerImpl}
   *   <li>{@link CmsStaticContentFileManagerImpl#setCacheManager(CacheManager)}
   *   <li>{@link CmsStaticContentFileManagerImpl#setRootName(String)}
   *   <li>{@link CmsStaticContentFileManagerImpl#removeFolder(String, String, Optional)}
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
    "CacheManager CmsStaticContentFileManagerImpl.getCacheManager()",
    "CMSManager CmsStaticContentFileManagerImpl.getCmsManager()",
    "String CmsStaticContentFileManagerImpl.getRootName()",
    "void CmsStaticContentFileManagerImpl.removeFolder(String, String, Optional)",
    "void CmsStaticContentFileManagerImpl.setCacheManager(CacheManager)",
    "void CmsStaticContentFileManagerImpl.setRootName(String)"
  })
  public void testGettersAndSetters() throws ServiceException {
    // Arrange and Act
    CmsStaticContentFileManagerImpl actualCmsStaticContentFileManagerImpl =
        new CmsStaticContentFileManagerImpl();
    DownloadCacheManagerImpl cacheManager = new DownloadCacheManagerImpl("Location", "Root");
    actualCmsStaticContentFileManagerImpl.setCacheManager(cacheManager);
    actualCmsStaticContentFileManagerImpl.setRootName("Root Name");
    Optional<String> path = Optional.of("42");
    actualCmsStaticContentFileManagerImpl.removeFolder("Merchant Store Code", "Folder Name", path);
    CacheManager actualCacheManager = actualCmsStaticContentFileManagerImpl.getCacheManager();
    CMSManager actualCmsManager = actualCmsStaticContentFileManagerImpl.getCmsManager();

    // Assert
    assertEquals("Root Name", actualCmsStaticContentFileManagerImpl.getRootName());
    assertNull(actualCmsManager);
    assertSame(cacheManager, actualCacheManager);
  }
}
