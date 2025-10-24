package com.salesmanager.core.business.modules.cms.content;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.modules.cms.content.aws.S3StaticContentAssetsManagerImpl;
import com.salesmanager.core.business.modules.cms.impl.DownloadCacheManagerImpl;
import com.salesmanager.core.model.content.FileContentType;
import com.salesmanager.core.model.content.OutputContentFile;
import java.io.UnsupportedEncodingException;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentAssetsManagerDiffblueTest {
  /**
   * Test {@link ContentAssetsManager#bucketName()}.
   *
   * <p>Method under test: {@link ContentAssetsManager#bucketName()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ContentAssetsManager.bucketName()"})
  public void testBucketName() {
    // Arrange
    S3StaticContentAssetsManagerImpl instance = S3StaticContentAssetsManagerImpl.getInstance();
    instance.setCmsManager(new DownloadCacheManagerImpl("Location", null));

    // Act and Assert
    assertEquals(ContentAssetsManager.DEFAULT_BUCKET_NAME, instance.bucketName());
  }

  /**
   * Test {@link ContentAssetsManager#bucketName()}.
   *
   * <p>Method under test: {@link ContentAssetsManager#bucketName()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ContentAssetsManager.bucketName()"})
  public void testBucketName2() {
    // Arrange
    S3StaticContentAssetsManagerImpl s3StaticContentAssetsManagerImpl =
        new S3StaticContentAssetsManagerImpl();
    s3StaticContentAssetsManagerImpl.setCmsManager(new DownloadCacheManagerImpl("Location", " "));

    // Act and Assert
    assertEquals(
        ContentAssetsManager.DEFAULT_BUCKET_NAME, s3StaticContentAssetsManagerImpl.bucketName());
  }

  /**
   * Test {@link ContentAssetsManager#bucketName()}.
   *
   * <p>Method under test: {@link ContentAssetsManager#bucketName()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ContentAssetsManager.bucketName()"})
  public void testBucketName3() {
    // Arrange
    S3StaticContentAssetsManagerImpl instance = S3StaticContentAssetsManagerImpl.getInstance();
    instance.setCmsManager(new DownloadCacheManagerImpl("Location", ""));

    // Act and Assert
    assertEquals(ContentAssetsManager.DEFAULT_BUCKET_NAME, instance.bucketName());
  }

  /**
   * Test {@link ContentAssetsManager#bucketName()}.
   *
   * <ul>
   *   <li>Then return {@code Root}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAssetsManager#bucketName()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ContentAssetsManager.bucketName()"})
  public void testBucketName_thenReturnRoot() {
    // Arrange
    S3StaticContentAssetsManagerImpl instance = S3StaticContentAssetsManagerImpl.getInstance();
    instance.setCmsManager(new DownloadCacheManagerImpl("Location", "Root"));

    // Act and Assert
    assertEquals("Root", instance.bucketName());
  }

  /**
   * Test {@link ContentAssetsManager#nodePath(String)} with {@code store}.
   *
   * <p>Method under test: {@link ContentAssetsManager#nodePath(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ContentAssetsManager.nodePath(String)"})
  public void testNodePathWithStore() {
    // Arrange, Act and Assert
    assertEquals("files/Store/", new StaticContentFileManagerImpl().nodePath("Store"));
  }

  /**
   * Test {@link ContentAssetsManager#nodePath(String, FileContentType)} with {@code store}, {@code
   * type}.
   *
   * <ul>
   *   <li>When {@code IMAGE}.
   *   <li>Then return {@code files/Store/}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAssetsManager#nodePath(String, FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ContentAssetsManager.nodePath(String, FileContentType)"})
  public void testNodePathWithStoreType_whenImage_thenReturnFilesStore() {
    // Arrange, Act and Assert
    assertEquals(
        "files/Store/",
        new StaticContentFileManagerImpl().nodePath("Store", FileContentType.IMAGE));
  }

  /**
   * Test {@link ContentAssetsManager#nodePath(String, FileContentType)} with {@code store}, {@code
   * type}.
   *
   * <ul>
   *   <li>When {@code LOGO}.
   *   <li>Then return {@code files/Store/LOGO/}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAssetsManager#nodePath(String, FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ContentAssetsManager.nodePath(String, FileContentType)"})
  public void testNodePathWithStoreType_whenLogo_thenReturnFilesStoreLogo() {
    // Arrange, Act and Assert
    assertEquals(
        "files/Store/LOGO/",
        new StaticContentFileManagerImpl().nodePath("Store", FileContentType.LOGO));
  }

  /**
   * Test {@link ContentAssetsManager#nodePath(String, FileContentType)} with {@code store}, {@code
   * type}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@code files/Store/}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAssetsManager#nodePath(String, FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ContentAssetsManager.nodePath(String, FileContentType)"})
  public void testNodePathWithStoreType_whenNull_thenReturnFilesStore() {
    // Arrange, Act and Assert
    assertEquals("files/Store/", new StaticContentFileManagerImpl().nodePath("Store", null));
  }

  /**
   * Test {@link ContentAssetsManager#nodePath(String, FileContentType)} with {@code store}, {@code
   * type}.
   *
   * <ul>
   *   <li>When {@code STATIC_FILE}.
   *   <li>Then return {@code files/Store/}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAssetsManager#nodePath(String, FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ContentAssetsManager.nodePath(String, FileContentType)"})
  public void testNodePathWithStoreType_whenStaticFile_thenReturnFilesStore() {
    // Arrange, Act and Assert
    assertEquals(
        "files/Store/",
        new StaticContentFileManagerImpl().nodePath("Store", FileContentType.STATIC_FILE));
  }

  /**
   * Test {@link ContentAssetsManager#getOutputContentFile(byte[])}.
   *
   * <p>Method under test: {@link ContentAssetsManager#getOutputContentFile(byte[])}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"OutputContentFile ContentAssetsManager.getOutputContentFile(byte[])"})
  public void testGetOutputContentFile() throws UnsupportedEncodingException {
    // Arrange
    StaticContentFileManagerImpl staticContentFileManagerImpl = new StaticContentFileManagerImpl();

    // Act
    OutputContentFile actualOutputContentFile =
        staticContentFileManagerImpl.getOutputContentFile("AXAXAXAX".getBytes("UTF-8"));

    // Assert
    assertNull(actualOutputContentFile.getFileContentType());
    assertNull(actualOutputContentFile.getFileName());
    assertNull(actualOutputContentFile.getMimeType());
    byte[] expectedToByteArrayResult = "AXAXAXAX".getBytes("UTF-8");
    assertArrayEquals(expectedToByteArrayResult, actualOutputContentFile.getFile().toByteArray());
  }

  /**
   * Test {@link ContentAssetsManager#isInsideSubFolder(String)}.
   *
   * <ul>
   *   <li>When empty string.
   * </ul>
   *
   * <p>Method under test: {@link ContentAssetsManager#isInsideSubFolder(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean ContentAssetsManager.isInsideSubFolder(String)"})
  public void testIsInsideSubFolder_whenEmptyString() {
    // Arrange, Act and Assert
    assertFalse(new StaticContentFileManagerImpl().isInsideSubFolder(""));
  }

  /**
   * Test {@link ContentAssetsManager#isInsideSubFolder(String)}.
   *
   * <ul>
   *   <li>When {@code Key}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAssetsManager#isInsideSubFolder(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean ContentAssetsManager.isInsideSubFolder(String)"})
  public void testIsInsideSubFolder_whenKey() {
    // Arrange, Act and Assert
    assertFalse(new StaticContentFileManagerImpl().isInsideSubFolder("Key"));
  }

  /**
   * Test {@link ContentAssetsManager#isInsideSubFolder(String)}.
   *
   * <ul>
   *   <li>When {@code /}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAssetsManager#isInsideSubFolder(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean ContentAssetsManager.isInsideSubFolder(String)"})
  public void testIsInsideSubFolder_whenSlash() {
    // Arrange, Act and Assert
    assertFalse(new StaticContentFileManagerImpl().isInsideSubFolder("/"));
  }

  /**
   * Test {@link ContentAssetsManager#getName(String)}.
   *
   * <ul>
   *   <li>When {@code foo.txt}.
   *   <li>Then return {@code foo.txt}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAssetsManager#getName(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ContentAssetsManager.getName(String)"})
  public void testGetName_whenFooTxt_thenReturnFooTxt() {
    // Arrange, Act and Assert
    assertEquals("foo.txt", new StaticContentFileManagerImpl().getName("foo.txt"));
  }

  /**
   * Test {@link ContentAssetsManager#getName(String)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAssetsManager#getName(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ContentAssetsManager.getName(String)"})
  public void testGetName_whenNull_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(new StaticContentFileManagerImpl().getName(null));
  }

  /**
   * Test {@link ContentAssetsManager#indexOfLastSeparator(String)}.
   *
   * <ul>
   *   <li>When {@code foo.txt}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAssetsManager#indexOfLastSeparator(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int ContentAssetsManager.indexOfLastSeparator(String)"})
  public void testIndexOfLastSeparator_whenFooTxt() {
    // Arrange, Act and Assert
    assertEquals(-1, new StaticContentFileManagerImpl().indexOfLastSeparator("foo.txt"));
  }

  /**
   * Test {@link ContentAssetsManager#indexOfLastSeparator(String)}.
   *
   * <ul>
   *   <li>When {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ContentAssetsManager#indexOfLastSeparator(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int ContentAssetsManager.indexOfLastSeparator(String)"})
  public void testIndexOfLastSeparator_whenNull() {
    // Arrange, Act and Assert
    assertEquals(-1, new StaticContentFileManagerImpl().indexOfLastSeparator(null));
  }
}
