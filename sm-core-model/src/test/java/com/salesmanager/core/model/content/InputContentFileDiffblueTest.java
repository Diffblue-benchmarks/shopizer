package com.salesmanager.core.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class InputContentFileDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link InputContentFile}
   *   <li>{@link InputContentFile#setFile(InputStream)}
   *   <li>{@link InputContentFile#setPath(String)}
   *   <li>{@link InputContentFile#getFile()}
   *   <li>{@link InputContentFile#getPath()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void InputContentFile.<init>()",
    "InputStream InputContentFile.getFile()",
    "String InputContentFile.getPath()",
    "void InputContentFile.setFile(InputStream)",
    "void InputContentFile.setPath(String)"
  })
  public void testGettersAndSetters() throws IOException {
    // Arrange and Act
    InputContentFile actualInputContentFile = new InputContentFile();
    ByteArrayInputStream file = new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8"));
    actualInputContentFile.setFile(file);
    actualInputContentFile.setPath("Path");
    InputStream actualFile = actualInputContentFile.getFile();

    // Assert
    assertEquals("Path", actualInputContentFile.getPath());
    assertNull(actualInputContentFile.getFileContentType());
    assertNull(actualInputContentFile.getFileName());
    assertNull(actualInputContentFile.getMimeType());
    assertEquals(8, actualFile.read(new byte[8]));
    assertSame(file, actualFile);
  }
}
