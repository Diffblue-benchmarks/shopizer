package com.salesmanager.core.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class StaticContentFileDiffblueTest {
  /**
   * Test {@link StaticContentFile#getFileContentType()}.
   *
   * <p>Method under test: {@link StaticContentFile#getFileContentType()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"FileContentType StaticContentFile.getFileContentType()"})
  public void testGetFileContentType() {
    // Arrange, Act and Assert
    assertNull(new ImageContentFile().getFileContentType());
  }

  /**
   * Test {@link StaticContentFile#setFileContentType(FileContentType)}.
   *
   * <p>Method under test: {@link StaticContentFile#setFileContentType(FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void StaticContentFile.setFileContentType(FileContentType)"})
  public void testSetFileContentType() {
    // Arrange
    ImageContentFile imageContentFile = new ImageContentFile();

    // Act
    imageContentFile.setFileContentType(FileContentType.STATIC_FILE);

    // Assert
    assertEquals(FileContentType.STATIC_FILE, imageContentFile.getFileContentType());
  }
}
