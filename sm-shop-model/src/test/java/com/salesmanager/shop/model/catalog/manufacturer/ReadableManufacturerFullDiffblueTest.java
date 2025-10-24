package com.salesmanager.shop.model.catalog.manufacturer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableManufacturerFullDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableManufacturerFull}
   *   <li>{@link ReadableManufacturerFull#setDescriptions(List)}
   *   <li>{@link ReadableManufacturerFull#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableManufacturerFull.<init>()",
    "List ReadableManufacturerFull.getDescriptions()",
    "void ReadableManufacturerFull.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableManufacturerFull actualReadableManufacturerFull = new ReadableManufacturerFull();
    ArrayList<ManufacturerDescription> descriptions = new ArrayList<>();
    actualReadableManufacturerFull.setDescriptions(descriptions);
    List<ManufacturerDescription> actualDescriptions =
        actualReadableManufacturerFull.getDescriptions();

    // Assert
    assertNull(actualReadableManufacturerFull.getDescription());
    assertNull(actualReadableManufacturerFull.getCode());
    assertEquals(0, actualReadableManufacturerFull.getOrder());
    assertEquals(0L, actualReadableManufacturerFull.getId().longValue());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
