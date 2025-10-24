package com.salesmanager.shop.model.security;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableGroupDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableGroup}
   *   <li>{@link ReadableGroup#setId(Long)}
   *   <li>{@link ReadableGroup#getId()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableGroup.<init>()",
    "Long ReadableGroup.getId()",
    "void ReadableGroup.setId(Long)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableGroup actualReadableGroup = new ReadableGroup();
    actualReadableGroup.setId(1L);
    Long actualId = actualReadableGroup.getId();

    // Assert
    assertNull(actualReadableGroup.getName());
    assertNull(actualReadableGroup.getType());
    assertEquals(1L, actualId.longValue());
  }
}
