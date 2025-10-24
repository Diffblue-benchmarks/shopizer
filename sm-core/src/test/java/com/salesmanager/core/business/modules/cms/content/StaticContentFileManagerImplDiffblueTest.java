package com.salesmanager.core.business.modules.cms.content;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.modules.cms.content.aws.S3StaticContentAssetsManagerImpl;
import com.salesmanager.core.business.modules.cms.content.local.CmsStaticContentFileManagerImpl;
import com.salesmanager.core.business.modules.cms.impl.CMSManager;
import com.salesmanager.core.model.content.FileContentType;
import com.salesmanager.core.model.content.InputContentFile;
import com.salesmanager.core.model.content.OutputContentFile;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class StaticContentFileManagerImplDiffblueTest {
  /**
   * Test {@link StaticContentFileManagerImpl#addFile(String, Optional, InputContentFile)}.
   *
   * <ul>
   *   <li>Then calls {@link S3StaticContentAssetsManagerImpl#addFile(String, Optional,
   *       InputContentFile)}.
   * </ul>
   *
   * <p>Method under test: {@link StaticContentFileManagerImpl#addFile(String, Optional,
   * InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void StaticContentFileManagerImpl.addFile(String, Optional, InputContentFile)"
  })
  public void testAddFile_thenCallsAddFile() throws ServiceException, UnsupportedEncodingException {
    // Arrange
    S3StaticContentAssetsManagerImpl uploadFile = mock(S3StaticContentAssetsManagerImpl.class);
    doNothing()
        .when(uploadFile)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    StaticContentFileManagerImpl staticContentFileManagerImpl = new StaticContentFileManagerImpl();
    staticContentFileManagerImpl.setUploadFile(uploadFile);
    Optional<String> path = Optional.of("foo");

    InputContentFile inputContentFile = new InputContentFile();
    inputContentFile.setFile(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    inputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    inputContentFile.setFileName("foo.txt");
    inputContentFile.setMimeType("Mime Type");
    inputContentFile.setPath("Path");

    // Act
    staticContentFileManagerImpl.addFile("Merchant Store Code", path, inputContentFile);

    // Assert
    verify(uploadFile)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
  }

  /**
   * Test {@link StaticContentFileManagerImpl#removeFile(String, FileContentType, String,
   * Optional)}.
   *
   * <ul>
   *   <li>Then calls {@link S3StaticContentAssetsManagerImpl#removeFile(String, FileContentType,
   *       String, Optional)}.
   * </ul>
   *
   * <p>Method under test: {@link StaticContentFileManagerImpl#removeFile(String, FileContentType,
   * String, Optional)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void StaticContentFileManagerImpl.removeFile(String, FileContentType, String, Optional)"
  })
  public void testRemoveFile_thenCallsRemoveFile() throws ServiceException {
    // Arrange
    S3StaticContentAssetsManagerImpl removeFile = mock(S3StaticContentAssetsManagerImpl.class);
    doNothing()
        .when(removeFile)
        .removeFile(
            Mockito.<String>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any(),
            Mockito.<Optional<String>>any());

    StaticContentFileManagerImpl staticContentFileManagerImpl = new StaticContentFileManagerImpl();
    staticContentFileManagerImpl.setRemoveFile(removeFile);
    Optional<String> path = Optional.of("foo");

    // Act
    staticContentFileManagerImpl.removeFile(
        "Merchant Store Code", FileContentType.STATIC_FILE, "foo.txt", path);

    // Assert
    verify(removeFile)
        .removeFile(
            eq("Merchant Store Code"),
            eq(FileContentType.STATIC_FILE),
            eq("foo.txt"),
            isA(Optional.class));
  }

  /**
   * Test {@link StaticContentFileManagerImpl#getFile(String, Optional, FileContentType, String)}.
   *
   * <ul>
   *   <li>Then return {@link OutputContentFile} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link StaticContentFileManagerImpl#getFile(String, Optional,
   * FileContentType, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "OutputContentFile StaticContentFileManagerImpl.getFile(String, Optional, FileContentType, String)"
  })
  public void testGetFile_thenReturnOutputContentFile() throws ServiceException {
    // Arrange
    OutputContentFile outputContentFile = new OutputContentFile();
    outputContentFile.setFile(new ByteArrayOutputStream());
    outputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    outputContentFile.setFileName("foo.txt");
    outputContentFile.setMimeType("Mime Type");
    S3StaticContentAssetsManagerImpl getFile = mock(S3StaticContentAssetsManagerImpl.class);
    when(getFile.getFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any()))
        .thenReturn(outputContentFile);

    StaticContentFileManagerImpl staticContentFileManagerImpl = new StaticContentFileManagerImpl();
    staticContentFileManagerImpl.setGetFile(getFile);
    Optional<String> path = Optional.of("foo");

    // Act
    OutputContentFile actualFile =
        staticContentFileManagerImpl.getFile(
            "Merchant Store Code",
            path,
            FileContentType.STATIC_FILE,
            "Not all who wander are lost");

    // Assert
    verify(getFile)
        .getFile(
            eq("Merchant Store Code"),
            isA(Optional.class),
            eq(FileContentType.STATIC_FILE),
            eq("Not all who wander are lost"));
    assertSame(outputContentFile, actualFile);
  }

  /**
   * Test {@link StaticContentFileManagerImpl#getFileNames(String, Optional, FileContentType)}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link StaticContentFileManagerImpl#getFileNames(String, Optional,
   * FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List StaticContentFileManagerImpl.getFileNames(String, Optional, FileContentType)"
  })
  public void testGetFileNames_thenReturnEmpty() throws ServiceException {
    // Arrange
    StaticContentFileManagerImpl staticContentFileManagerImpl = new StaticContentFileManagerImpl();
    staticContentFileManagerImpl.setGetFile(CmsStaticContentFileManagerImpl.getInstance());
    Optional<String> path = Optional.of("foo");

    // Act and Assert
    assertTrue(
        staticContentFileManagerImpl
            .getFileNames("Merchant Store Code", path, FileContentType.STATIC_FILE)
            .isEmpty());
  }

  /**
   * Test {@link StaticContentFileManagerImpl#getFiles(String, Optional, FileContentType)}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link StaticContentFileManagerImpl#getFiles(String, Optional,
   * FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List StaticContentFileManagerImpl.getFiles(String, Optional, FileContentType)"
  })
  public void testGetFiles_thenReturnEmpty() throws ServiceException {
    // Arrange
    S3StaticContentAssetsManagerImpl getFile = mock(S3StaticContentAssetsManagerImpl.class);
    when(getFile.getFiles(
            Mockito.<String>any(), Mockito.<Optional<String>>any(), Mockito.<FileContentType>any()))
        .thenReturn(new ArrayList<>());

    StaticContentFileManagerImpl staticContentFileManagerImpl = new StaticContentFileManagerImpl();
    staticContentFileManagerImpl.setGetFile(getFile);
    Optional<String> path = Optional.of("foo");

    // Act
    List<OutputContentFile> actualFiles =
        staticContentFileManagerImpl.getFiles(
            "Merchant Store Code", path, FileContentType.STATIC_FILE);

    // Assert
    verify(getFile)
        .getFiles(eq("Merchant Store Code"), isA(Optional.class), eq(FileContentType.STATIC_FILE));
    assertTrue(actualFiles.isEmpty());
  }

  /**
   * Test {@link StaticContentFileManagerImpl#removeFiles(String, Optional)}.
   *
   * <ul>
   *   <li>Then calls {@link S3StaticContentAssetsManagerImpl#removeFiles(String, Optional)}.
   * </ul>
   *
   * <p>Method under test: {@link StaticContentFileManagerImpl#removeFiles(String, Optional)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void StaticContentFileManagerImpl.removeFiles(String, Optional)"})
  public void testRemoveFiles_thenCallsRemoveFiles() throws ServiceException {
    // Arrange
    S3StaticContentAssetsManagerImpl removeFile = mock(S3StaticContentAssetsManagerImpl.class);
    doNothing()
        .when(removeFile)
        .removeFiles(Mockito.<String>any(), Mockito.<Optional<String>>any());

    StaticContentFileManagerImpl staticContentFileManagerImpl = new StaticContentFileManagerImpl();
    staticContentFileManagerImpl.setRemoveFile(removeFile);
    Optional<String> path = Optional.of("foo");

    // Act
    staticContentFileManagerImpl.removeFiles("Merchant Store Code", path);

    // Assert
    verify(removeFile).removeFiles(eq("Merchant Store Code"), isA(Optional.class));
  }

  /**
   * Test {@link StaticContentFileManagerImpl#removeFolder(String, String, Optional)}.
   *
   * <ul>
   *   <li>Given {@link FolderRemove} {@link FolderRemove#removeFolder(String, String, Optional)}
   *       does nothing.
   *   <li>Then calls {@link FolderRemove#removeFolder(String, String, Optional)}.
   * </ul>
   *
   * <p>Method under test: {@link StaticContentFileManagerImpl#removeFolder(String, String,
   * Optional)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void StaticContentFileManagerImpl.removeFolder(String, String, Optional)"})
  public void testRemoveFolder_givenFolderRemoveRemoveFolderDoesNothing_thenCallsRemoveFolder()
      throws ServiceException {
    // Arrange
    FolderRemove removeFolder = mock(FolderRemove.class);
    doNothing()
        .when(removeFolder)
        .removeFolder(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<Optional<String>>any());

    StaticContentFileManagerImpl staticContentFileManagerImpl = new StaticContentFileManagerImpl();
    staticContentFileManagerImpl.setRemoveFolder(removeFolder);
    Optional<String> path = Optional.of("foo");

    // Act
    staticContentFileManagerImpl.removeFolder("Merchant Store Code", "Folder Name", path);

    // Assert
    verify(removeFolder)
        .removeFolder(eq("Merchant Store Code"), eq("Folder Name"), isA(Optional.class));
  }

  /**
   * Test {@link StaticContentFileManagerImpl#addFolder(String, String, Optional)}.
   *
   * <ul>
   *   <li>Given {@link FolderPut} {@link FolderPut#addFolder(String, String, Optional)} does
   *       nothing.
   *   <li>Then calls {@link FolderPut#addFolder(String, String, Optional)}.
   * </ul>
   *
   * <p>Method under test: {@link StaticContentFileManagerImpl#addFolder(String, String, Optional)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void StaticContentFileManagerImpl.addFolder(String, String, Optional)"})
  public void testAddFolder_givenFolderPutAddFolderDoesNothing_thenCallsAddFolder()
      throws ServiceException {
    // Arrange
    FolderPut addFolder = mock(FolderPut.class);
    doNothing()
        .when(addFolder)
        .addFolder(Mockito.<String>any(), Mockito.<String>any(), Mockito.<Optional<String>>any());

    StaticContentFileManagerImpl staticContentFileManagerImpl = new StaticContentFileManagerImpl();
    staticContentFileManagerImpl.setAddFolder(addFolder);
    Optional<String> path = Optional.of("foo");

    // Act
    staticContentFileManagerImpl.addFolder("Merchant Store Code", "Folder Name", path);

    // Assert
    verify(addFolder).addFolder(eq("Merchant Store Code"), eq("Folder Name"), isA(Optional.class));
  }

  /**
   * Test {@link StaticContentFileManagerImpl#listFolders(String, Optional)}.
   *
   * <ul>
   *   <li>Given {@link FolderList} {@link FolderList#listFolders(String, Optional)} return {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link StaticContentFileManagerImpl#listFolders(String, Optional)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List StaticContentFileManagerImpl.listFolders(String, Optional)"})
  public void testListFolders_givenFolderListListFoldersReturnArrayList_thenReturnEmpty()
      throws ServiceException {
    // Arrange
    FolderList listFolder = mock(FolderList.class);
    when(listFolder.listFolders(Mockito.<String>any(), Mockito.<Optional<String>>any()))
        .thenReturn(new ArrayList<>());

    StaticContentFileManagerImpl staticContentFileManagerImpl = new StaticContentFileManagerImpl();
    staticContentFileManagerImpl.setListFolder(listFolder);
    Optional<String> path = Optional.of("foo");

    // Act
    List<String> actualListFoldersResult =
        staticContentFileManagerImpl.listFolders("Merchant Store Code", path);

    // Assert
    verify(listFolder).listFolders(eq("Merchant Store Code"), isA(Optional.class));
    assertTrue(actualListFoldersResult.isEmpty());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link StaticContentFileManagerImpl}
   *   <li>{@link StaticContentFileManagerImpl#setAddFolder(FolderPut)}
   *   <li>{@link StaticContentFileManagerImpl#setGetFile(FileGet)}
   *   <li>{@link StaticContentFileManagerImpl#setListFolder(FolderList)}
   *   <li>{@link StaticContentFileManagerImpl#setRemoveFile(FileRemove)}
   *   <li>{@link StaticContentFileManagerImpl#setRemoveFolder(FolderRemove)}
   *   <li>{@link StaticContentFileManagerImpl#setUploadFile(FilePut)}
   *   <li>{@link StaticContentFileManagerImpl#getAddFolder()}
   *   <li>{@link StaticContentFileManagerImpl#getCmsManager()}
   *   <li>{@link StaticContentFileManagerImpl#getGetFile()}
   *   <li>{@link StaticContentFileManagerImpl#getListFolder()}
   *   <li>{@link StaticContentFileManagerImpl#getRemoveFile()}
   *   <li>{@link StaticContentFileManagerImpl#getRemoveFolder()}
   *   <li>{@link StaticContentFileManagerImpl#getUploadFile()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void StaticContentFileManagerImpl.<init>()",
    "FolderPut StaticContentFileManagerImpl.getAddFolder()",
    "CMSManager StaticContentFileManagerImpl.getCmsManager()",
    "FileGet StaticContentFileManagerImpl.getGetFile()",
    "FolderList StaticContentFileManagerImpl.getListFolder()",
    "FileRemove StaticContentFileManagerImpl.getRemoveFile()",
    "FolderRemove StaticContentFileManagerImpl.getRemoveFolder()",
    "FilePut StaticContentFileManagerImpl.getUploadFile()",
    "void StaticContentFileManagerImpl.setAddFolder(FolderPut)",
    "void StaticContentFileManagerImpl.setGetFile(FileGet)",
    "void StaticContentFileManagerImpl.setListFolder(FolderList)",
    "void StaticContentFileManagerImpl.setRemoveFile(FileRemove)",
    "void StaticContentFileManagerImpl.setRemoveFolder(FolderRemove)",
    "void StaticContentFileManagerImpl.setUploadFile(FilePut)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    StaticContentFileManagerImpl actualStaticContentFileManagerImpl =
        new StaticContentFileManagerImpl();
    FolderPut addFolder = mock(FolderPut.class);
    actualStaticContentFileManagerImpl.setAddFolder(addFolder);
    StaticContentFileManagerImpl getFile = new StaticContentFileManagerImpl();
    actualStaticContentFileManagerImpl.setGetFile(getFile);
    FolderList listFolder = mock(FolderList.class);
    actualStaticContentFileManagerImpl.setListFolder(listFolder);
    StaticContentFileManagerImpl removeFile = new StaticContentFileManagerImpl();
    actualStaticContentFileManagerImpl.setRemoveFile(removeFile);
    FolderRemove removeFolder = mock(FolderRemove.class);
    actualStaticContentFileManagerImpl.setRemoveFolder(removeFolder);
    StaticContentFileManagerImpl uploadFile = new StaticContentFileManagerImpl();
    actualStaticContentFileManagerImpl.setUploadFile(uploadFile);
    FolderPut actualAddFolder = actualStaticContentFileManagerImpl.getAddFolder();
    CMSManager actualCmsManager = actualStaticContentFileManagerImpl.getCmsManager();
    FileGet actualGetFile = actualStaticContentFileManagerImpl.getGetFile();
    FolderList actualListFolder = actualStaticContentFileManagerImpl.getListFolder();
    FileRemove actualRemoveFile = actualStaticContentFileManagerImpl.getRemoveFile();
    FolderRemove actualRemoveFolder = actualStaticContentFileManagerImpl.getRemoveFolder();
    FilePut actualUploadFile = actualStaticContentFileManagerImpl.getUploadFile();

    // Assert
    assertTrue(actualGetFile instanceof StaticContentFileManagerImpl);
    assertTrue(actualRemoveFile instanceof StaticContentFileManagerImpl);
    assertTrue(actualUploadFile instanceof StaticContentFileManagerImpl);
    assertNull(actualCmsManager);
    assertSame(getFile, actualGetFile);
    assertSame(removeFile, actualRemoveFile);
    assertSame(uploadFile, actualUploadFile);
    assertSame(listFolder, actualListFolder);
    assertSame(addFolder, actualAddFolder);
    assertSame(removeFolder, actualRemoveFolder);
  }
}
