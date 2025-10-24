package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentNameDiffblueTest {
  /**
   * Test {@link ContentName#ContentName()}.
   *
   * <ul>
   *   <li>Then return Name is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ContentName#ContentName()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentName.<init>()",
    "void ContentName.<init>(String)",
    "void ContentName.<init>(String, String)"
  })
  public void testNewContentName_thenReturnNameIsNull() {
    // Arrange and Act
    ContentName actualContentName = new ContentName();

    // Assert
    assertNull(actualContentName.getContentType());
    assertNull(actualContentName.getName());
  }

  /**
   * Test {@link ContentName#ContentName(String)}.
   *
   * <ul>
   *   <li>When {@code Name}.
   *   <li>Then return {@code Name}.
   * </ul>
   *
   * <p>Method under test: {@link ContentName#ContentName(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentName.<init>()",
    "void ContentName.<init>(String)",
    "void ContentName.<init>(String, String)"
  })
  public void testNewContentName_whenName_thenReturnName() {
    // Arrange and Act
    ContentName actualContentName = new ContentName("Name");

    // Assert
    assertEquals("Name", actualContentName.getName());
    assertNull(actualContentName.getContentType());
  }

  /**
   * Test {@link ContentName#ContentName(String, String)}.
   *
   * <ul>
   *   <li>When {@code text/plain}.
   *   <li>Then return {@code Name}.
   * </ul>
   *
   * <p>Method under test: {@link ContentName#ContentName(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentName.<init>()",
    "void ContentName.<init>(String)",
    "void ContentName.<init>(String, String)"
  })
  public void testNewContentName_whenTextPlain_thenReturnName() {
    // Arrange and Act
    ContentName actualContentName = new ContentName("Name", "text/plain");

    // Assert
    assertEquals("Name", actualContentName.getName());
    assertNull(actualContentName.getContentType());
  }
}
