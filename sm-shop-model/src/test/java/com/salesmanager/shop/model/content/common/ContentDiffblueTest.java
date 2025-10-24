package com.salesmanager.shop.model.content.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Content}
   *   <li>{@link Content#setCode(String)}
   *   <li>{@link Content#setContentType(String)}
   *   <li>{@link Content#setVisible(boolean)}
   *   <li>{@link Content#getCode()}
   *   <li>{@link Content#getContentType()}
   *   <li>{@link Content#isVisible()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Content.<init>()",
    "String Content.getCode()",
    "String Content.getContentType()",
    "boolean Content.isVisible()",
    "void Content.setCode(String)",
    "void Content.setContentType(String)",
    "void Content.setVisible(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Content actualContent = new Content();
    actualContent.setCode("Code");
    actualContent.setContentType("text/plain");
    actualContent.setVisible(true);
    String actualCode = actualContent.getCode();
    String actualContentType = actualContent.getContentType();
    boolean actualIsVisibleResult = actualContent.isVisible();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("text/plain", actualContentType);
    assertEquals(0L, actualContent.getId().longValue());
    assertTrue(actualIsVisibleResult);
  }
}
