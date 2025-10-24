package com.salesmanager.core.model.content;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.io.ByteArrayOutputStream;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OutputContentFileDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OutputContentFile}
   *   <li>{@link OutputContentFile#setFile(ByteArrayOutputStream)}
   *   <li>{@link OutputContentFile#getFile()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OutputContentFile.<init>()",
    "ByteArrayOutputStream OutputContentFile.getFile()",
    "void OutputContentFile.setFile(ByteArrayOutputStream)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OutputContentFile actualOutputContentFile = new OutputContentFile();
    ByteArrayOutputStream file = new ByteArrayOutputStream();
    actualOutputContentFile.setFile(file);
    ByteArrayOutputStream actualFile = actualOutputContentFile.getFile();

    // Assert
    assertNull(actualOutputContentFile.getFileContentType());
    assertNull(actualOutputContentFile.getFileName());
    assertNull(actualOutputContentFile.getMimeType());
    assertSame(file, actualFile);
    assertArrayEquals(new byte[] {}, actualFile.toByteArray());
  }
}
