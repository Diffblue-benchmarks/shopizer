package com.salesmanager.shop.model.catalog.product.inventory;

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

public class ReadableInventoryListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableInventoryList}
   *   <li>{@link ReadableInventoryList#setInventory(List)}
   *   <li>{@link ReadableInventoryList#getInventory()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableInventoryList.<init>()",
    "List ReadableInventoryList.getInventory()",
    "void ReadableInventoryList.setInventory(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableInventoryList actualReadableInventoryList = new ReadableInventoryList();
    ArrayList<ReadableInventory> inventory = new ArrayList<>();
    actualReadableInventoryList.setInventory(inventory);
    List<ReadableInventory> actualInventory = actualReadableInventoryList.getInventory();

    // Assert
    assertEquals(0, actualReadableInventoryList.getNumber());
    assertEquals(0, actualReadableInventoryList.getRecordsFiltered());
    assertEquals(0, actualReadableInventoryList.getTotalPages());
    assertEquals(0L, actualReadableInventoryList.getRecordsTotal());
    assertTrue(actualInventory.isEmpty());
    assertSame(inventory, actualInventory);
  }
}
