package com.salesmanager.shop.model.catalog.manufacturer;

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

public class ReadableManufacturerListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableManufacturerList}
   *   <li>{@link ReadableManufacturerList#setManufacturers(List)}
   *   <li>{@link ReadableManufacturerList#getManufacturers()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableManufacturerList.<init>()",
    "List ReadableManufacturerList.getManufacturers()",
    "void ReadableManufacturerList.setManufacturers(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableManufacturerList actualReadableManufacturerList = new ReadableManufacturerList();
    ArrayList<ReadableManufacturer> manufacturers = new ArrayList<>();
    actualReadableManufacturerList.setManufacturers(manufacturers);
    List<ReadableManufacturer> actualManufacturers =
        actualReadableManufacturerList.getManufacturers();

    // Assert
    assertEquals(0, actualReadableManufacturerList.getNumber());
    assertEquals(0, actualReadableManufacturerList.getRecordsFiltered());
    assertEquals(0, actualReadableManufacturerList.getTotalPages());
    assertEquals(0L, actualReadableManufacturerList.getRecordsTotal());
    assertTrue(actualManufacturers.isEmpty());
    assertSame(manufacturers, actualManufacturers);
  }
}
