package com.salesmanager.shop.model.references;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableLanguageDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableLanguage}
   *   <li>{@link ReadableLanguage#setCode(String)}
   *   <li>{@link ReadableLanguage#setId(int)}
   *   <li>{@link ReadableLanguage#getCode()}
   *   <li>{@link ReadableLanguage#getId()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableLanguage.<init>()",
    "String ReadableLanguage.getCode()",
    "int ReadableLanguage.getId()",
    "void ReadableLanguage.setCode(String)",
    "void ReadableLanguage.setId(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableLanguage actualReadableLanguage = new ReadableLanguage();
    actualReadableLanguage.setCode("Code");
    actualReadableLanguage.setId(1);
    String actualCode = actualReadableLanguage.getCode();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals(1, actualReadableLanguage.getId());
  }
}
