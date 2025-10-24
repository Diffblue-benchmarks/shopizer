package com.salesmanager.shop.model.entity;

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

public class ReadableEntityListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableEntityList}
   *   <li>{@link ReadableEntityList#setItems(List)}
   *   <li>{@link ReadableEntityList#getItems()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableEntityList.<init>()",
    "List ReadableEntityList.getItems()",
    "void ReadableEntityList.setItems(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableEntityList<Object> actualReadableEntityList = new ReadableEntityList<>();
    ArrayList<Object> items = new ArrayList<>();
    actualReadableEntityList.setItems(items);
    List<Object> actualItems = actualReadableEntityList.getItems();

    // Assert
    assertEquals(0, actualReadableEntityList.getNumber());
    assertEquals(0, actualReadableEntityList.getRecordsFiltered());
    assertEquals(0, actualReadableEntityList.getTotalPages());
    assertEquals(0L, actualReadableEntityList.getRecordsTotal());
    assertTrue(actualItems.isEmpty());
    assertSame(items, actualItems);
  }
}
