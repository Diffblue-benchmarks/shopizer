package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.io.UnsupportedEncodingException;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentFileDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ContentFile}
   *   <li>{@link ContentFile#setFile(byte[])}
   *   <li>{@link ContentFile#getFile()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentFile.<init>()",
    "byte[] ContentFile.getFile()",
    "void ContentFile.setFile(byte[])"
  })
  public void testGettersAndSetters() throws UnsupportedEncodingException {
    // Arrange and Act
    ContentFile actualContentFile = new ContentFile();
    byte[] file = "AXAXAXAX".getBytes("UTF-8");
    actualContentFile.setFile(file);
    byte[] actualFile = actualContentFile.getFile();

    // Assert
    assertNull(actualContentFile.getContentType());
    assertNull(actualContentFile.getName());
    assertNull(actualContentFile.getPath());
    assertSame(file, actualFile);
    assertArrayEquals("AXAXAXAX".getBytes("UTF-8"), actualFile);
  }
}
