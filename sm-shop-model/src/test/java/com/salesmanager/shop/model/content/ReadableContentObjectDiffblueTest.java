package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableContentObjectDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableContentObject}
   *   <li>{@link ReadableContentObject#setCode(String)}
   *   <li>{@link ReadableContentObject#setDisplayedInMenu(boolean)}
   *   <li>{@link ReadableContentObject#setId(Long)}
   *   <li>{@link ReadableContentObject#getCode()}
   *   <li>{@link ReadableContentObject#getId()}
   *   <li>{@link ReadableContentObject#isDisplayedInMenu()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableContentObject.<init>()",
    "String ReadableContentObject.getCode()",
    "Long ReadableContentObject.getId()",
    "boolean ReadableContentObject.isDisplayedInMenu()",
    "void ReadableContentObject.setCode(String)",
    "void ReadableContentObject.setDisplayedInMenu(boolean)",
    "void ReadableContentObject.setId(Long)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableContentObject actualReadableContentObject = new ReadableContentObject();
    actualReadableContentObject.setCode("Code");
    actualReadableContentObject.setDisplayedInMenu(true);
    actualReadableContentObject.setId(1L);
    String actualCode = actualReadableContentObject.getCode();
    Long actualId = actualReadableContentObject.getId();
    boolean actualIsDisplayedInMenuResult = actualReadableContentObject.isDisplayedInMenu();

    // Assert
    assertEquals("Code", actualCode);
    assertNull(actualReadableContentObject.getContentType());
    assertNull(actualReadableContentObject.getName());
    assertNull(actualReadableContentObject.getPath());
    assertNull(actualReadableContentObject.getLanguage());
    assertNull(actualReadableContentObject.getMetaDetails());
    assertNull(actualReadableContentObject.getPageContent());
    assertNull(actualReadableContentObject.getSlug());
    assertNull(actualReadableContentObject.getTitle());
    assertEquals(1L, actualId.longValue());
    assertTrue(actualIsDisplayedInMenuResult);
  }
}
