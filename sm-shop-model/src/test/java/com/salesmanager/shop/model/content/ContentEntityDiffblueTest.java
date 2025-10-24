package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ContentEntity}
   *   <li>{@link ContentEntity#setCode(String)}
   *   <li>{@link ContentEntity#setContentType(String)}
   *   <li>{@link ContentEntity#setDisplayedInMenu(boolean)}
   *   <li>{@link ContentEntity#setVisible(boolean)}
   *   <li>{@link ContentEntity#getSerialversionuid()}
   *   <li>{@link ContentEntity#getCode()}
   *   <li>{@link ContentEntity#getContentType()}
   *   <li>{@link ContentEntity#isDisplayedInMenu()}
   *   <li>{@link ContentEntity#isVisible()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentEntity.<init>()",
    "String ContentEntity.getCode()",
    "String ContentEntity.getContentType()",
    "long ContentEntity.getSerialversionuid()",
    "boolean ContentEntity.isDisplayedInMenu()",
    "boolean ContentEntity.isVisible()",
    "void ContentEntity.setCode(String)",
    "void ContentEntity.setContentType(String)",
    "void ContentEntity.setDisplayedInMenu(boolean)",
    "void ContentEntity.setVisible(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ContentEntity actualContentEntity = new ContentEntity();
    actualContentEntity.setCode("Code");
    actualContentEntity.setContentType("text/plain");
    actualContentEntity.setDisplayedInMenu(true);
    actualContentEntity.setVisible(true);
    long actualSerialversionuid = actualContentEntity.getSerialversionuid();
    String actualCode = actualContentEntity.getCode();
    String actualContentType = actualContentEntity.getContentType();
    boolean actualIsDisplayedInMenuResult = actualContentEntity.isDisplayedInMenu();
    boolean actualIsVisibleResult = actualContentEntity.isVisible();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("text/plain", actualContentType);
    assertEquals(0L, actualContentEntity.getId().longValue());
    assertEquals(1L, actualSerialversionuid);
    assertTrue(actualIsDisplayedInMenuResult);
    assertTrue(actualIsVisibleResult);
  }
}
