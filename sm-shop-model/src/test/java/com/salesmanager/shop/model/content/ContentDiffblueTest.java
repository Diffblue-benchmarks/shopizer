package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentDiffblueTest {
  /**
   * Test {@link Content#setName(String)}.
   *
   * <p>Method under test: {@link Content#setName(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Content.setName(String)"})
  public void testSetName() {
    // Arrange
    ContentFile contentFile = new ContentFile();

    // Act
    contentFile.setName("Name");

    // Assert
    assertEquals("Name", contentFile.getName());
  }

  /**
   * Test {@link Content#getName()}.
   *
   * <p>Method under test: {@link Content#getName()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String Content.getName()"})
  public void testGetName() {
    // Arrange, Act and Assert
    assertNull(new ContentFile().getName());
  }

  /**
   * Test {@link Content#getContentType()}.
   *
   * <p>Method under test: {@link Content#getContentType()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String Content.getContentType()"})
  public void testGetContentType() {
    // Arrange, Act and Assert
    assertNull(new ContentFile().getContentType());
  }

  /**
   * Test {@link Content#setContentType(String)}.
   *
   * <p>Method under test: {@link Content#setContentType(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Content.setContentType(String)"})
  public void testSetContentType() {
    // Arrange
    ContentFile contentFile = new ContentFile();

    // Act
    contentFile.setContentType("text/plain");

    // Assert
    assertEquals("text/plain", contentFile.getContentType());
  }
}
