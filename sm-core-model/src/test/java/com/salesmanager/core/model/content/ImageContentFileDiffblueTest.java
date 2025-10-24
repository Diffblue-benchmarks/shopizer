package com.salesmanager.core.model.content;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ImageContentFileDiffblueTest {
  /**
   * Test new {@link ImageContentFile} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ImageContentFile}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ImageContentFile.<init>()"})
  public void testNewImageContentFile() {
    // Arrange and Act
    ImageContentFile actualImageContentFile = new ImageContentFile();

    // Assert
    assertNull(actualImageContentFile.getFileContentType());
    assertNull(actualImageContentFile.getFile());
    assertNull(actualImageContentFile.getFileName());
    assertNull(actualImageContentFile.getMimeType());
    assertNull(actualImageContentFile.getPath());
  }
}
