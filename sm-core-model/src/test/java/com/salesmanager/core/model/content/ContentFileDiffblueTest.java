package com.salesmanager.core.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentFileDiffblueTest {
  /**
   * Test {@link ContentFile#setMimeType(String)}.
   *
   * <p>Method under test: {@link ContentFile#setMimeType(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentFile.setMimeType(String)"})
  public void testSetMimeType() {
    // Arrange
    ImageContentFile imageContentFile = new ImageContentFile();

    // Act
    imageContentFile.setMimeType("text/plain");

    // Assert
    assertEquals("text/plain", imageContentFile.getMimeType());
  }

  /**
   * Test {@link ContentFile#getMimeType()}.
   *
   * <p>Method under test: {@link ContentFile#getMimeType()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ContentFile.getMimeType()"})
  public void testGetMimeType() {
    // Arrange, Act and Assert
    assertNull(new ImageContentFile().getMimeType());
  }

  /**
   * Test {@link ContentFile#setFileName(String)}.
   *
   * <p>Method under test: {@link ContentFile#setFileName(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentFile.setFileName(String)"})
  public void testSetFileName() {
    // Arrange
    ImageContentFile imageContentFile = new ImageContentFile();

    // Act
    imageContentFile.setFileName("foo.txt");

    // Assert
    assertEquals("foo.txt", imageContentFile.getFileName());
  }

  /**
   * Test {@link ContentFile#getFileName()}.
   *
   * <p>Method under test: {@link ContentFile#getFileName()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ContentFile.getFileName()"})
  public void testGetFileName() {
    // Arrange, Act and Assert
    assertNull(new ImageContentFile().getFileName());
  }
}
