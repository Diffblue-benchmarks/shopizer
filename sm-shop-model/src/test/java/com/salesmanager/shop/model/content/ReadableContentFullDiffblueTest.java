package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableContentFullDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableContentFull}
   *   <li>{@link ReadableContentFull#setCode(String)}
   *   <li>{@link ReadableContentFull#setContentType(String)}
   *   <li>{@link ReadableContentFull#setDescriptions(List)}
   *   <li>{@link ReadableContentFull#setDisplayedInMenu(boolean)}
   *   <li>{@link ReadableContentFull#setVisible(boolean)}
   *   <li>{@link ReadableContentFull#getCode()}
   *   <li>{@link ReadableContentFull#getContentType()}
   *   <li>{@link ReadableContentFull#getDescriptions()}
   *   <li>{@link ReadableContentFull#isDisplayedInMenu()}
   *   <li>{@link ReadableContentFull#isVisible()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableContentFull.<init>()",
    "String ReadableContentFull.getCode()",
    "String ReadableContentFull.getContentType()",
    "List ReadableContentFull.getDescriptions()",
    "boolean ReadableContentFull.isDisplayedInMenu()",
    "boolean ReadableContentFull.isVisible()",
    "void ReadableContentFull.setCode(String)",
    "void ReadableContentFull.setContentType(String)",
    "void ReadableContentFull.setDescriptions(List)",
    "void ReadableContentFull.setDisplayedInMenu(boolean)",
    "void ReadableContentFull.setVisible(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableContentFull actualReadableContentFull = new ReadableContentFull();
    actualReadableContentFull.setCode("Code");
    actualReadableContentFull.setContentType("text/plain");
    ArrayList<ContentDescriptionEntity> descriptions = new ArrayList<>();
    actualReadableContentFull.setDescriptions(descriptions);
    actualReadableContentFull.setDisplayedInMenu(true);
    actualReadableContentFull.setVisible(true);
    String actualCode = actualReadableContentFull.getCode();
    String actualContentType = actualReadableContentFull.getContentType();
    List<ContentDescriptionEntity> actualDescriptions = actualReadableContentFull.getDescriptions();
    boolean actualIsDisplayedInMenuResult = actualReadableContentFull.isDisplayedInMenu();
    boolean actualIsVisibleResult = actualReadableContentFull.isVisible();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("text/plain", actualContentType);
    assertEquals(0L, actualReadableContentFull.getId().longValue());
    assertTrue(actualIsDisplayedInMenuResult);
    assertTrue(actualIsVisibleResult);
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
