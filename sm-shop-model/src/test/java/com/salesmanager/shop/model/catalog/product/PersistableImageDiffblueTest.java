package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

public class PersistableImageDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableImage}
   *   <li>{@link PersistableImage#setBytes(byte[])}
   *   <li>{@link PersistableImage#setContentType(String)}
   *   <li>{@link PersistableImage#setDefaultImage(boolean)}
   *   <li>{@link PersistableImage#setFiles(MultipartFile[])}
   *   <li>{@link PersistableImage#setImageType(int)}
   *   <li>{@link PersistableImage#setImageUrl(String)}
   *   <li>{@link PersistableImage#setName(String)}
   *   <li>{@link PersistableImage#setPath(String)}
   *   <li>{@link PersistableImage#getBytes()}
   *   <li>{@link PersistableImage#getContentType()}
   *   <li>{@link PersistableImage#getFiles()}
   *   <li>{@link PersistableImage#getImageType()}
   *   <li>{@link PersistableImage#getImageUrl()}
   *   <li>{@link PersistableImage#getName()}
   *   <li>{@link PersistableImage#getPath()}
   *   <li>{@link PersistableImage#isDefaultImage()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableImage.<init>()",
    "byte[] PersistableImage.getBytes()",
    "String PersistableImage.getContentType()",
    "MultipartFile[] PersistableImage.getFiles()",
    "int PersistableImage.getImageType()",
    "String PersistableImage.getImageUrl()",
    "String PersistableImage.getName()",
    "String PersistableImage.getPath()",
    "boolean PersistableImage.isDefaultImage()",
    "void PersistableImage.setBytes(byte[])",
    "void PersistableImage.setContentType(String)",
    "void PersistableImage.setDefaultImage(boolean)",
    "void PersistableImage.setFiles(MultipartFile[])",
    "void PersistableImage.setImageType(int)",
    "void PersistableImage.setImageUrl(String)",
    "void PersistableImage.setName(String)",
    "void PersistableImage.setPath(String)"
  })
  public void testGettersAndSetters() throws IOException {
    // Arrange and Act
    PersistableImage actualPersistableImage = new PersistableImage();
    byte[] bytes = "AXAXAXAX".getBytes("UTF-8");
    actualPersistableImage.setBytes(bytes);
    actualPersistableImage.setContentType("text/plain");
    actualPersistableImage.setDefaultImage(true);
    MockMultipartFile mockMultipartFile =
        new MockMultipartFile("Name", new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    MultipartFile[] files = new MultipartFile[] {mockMultipartFile};
    actualPersistableImage.setFiles(files);
    actualPersistableImage.setImageType(1);
    actualPersistableImage.setImageUrl("https://example.org/example");
    actualPersistableImage.setName("Name");
    actualPersistableImage.setPath("Path");
    byte[] actualBytes = actualPersistableImage.getBytes();
    String actualContentType = actualPersistableImage.getContentType();
    MultipartFile[] actualFiles = actualPersistableImage.getFiles();
    int actualImageType = actualPersistableImage.getImageType();
    String actualImageUrl = actualPersistableImage.getImageUrl();
    String actualName = actualPersistableImage.getName();
    String actualPath = actualPersistableImage.getPath();
    boolean actualIsDefaultImageResult = actualPersistableImage.isDefaultImage();

    // Assert
    assertEquals("Name", actualName);
    assertEquals("Path", actualPath);
    assertEquals("https://example.org/example", actualImageUrl);
    assertEquals("text/plain", actualContentType);
    assertEquals(0L, actualPersistableImage.getId().longValue());
    assertEquals(1, actualImageType);
    assertTrue(actualIsDefaultImageResult);
    assertSame(bytes, actualBytes);
    assertSame(files, actualFiles);
    assertArrayEquals("AXAXAXAX".getBytes("UTF-8"), actualBytes);
  }
}
