package com.salesmanager.shop.model.catalog.manufacturer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableManufacturerDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableManufacturer}
   *   <li>{@link ReadableManufacturer#setDescription(ManufacturerDescription)}
   *   <li>{@link ReadableManufacturer#getDescription()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableManufacturer.<init>()",
    "ManufacturerDescription ReadableManufacturer.getDescription()",
    "void ReadableManufacturer.setDescription(ManufacturerDescription)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableManufacturer actualReadableManufacturer = new ReadableManufacturer();
    ManufacturerDescription description = new ManufacturerDescription();
    actualReadableManufacturer.setDescription(description);
    ManufacturerDescription actualDescription = actualReadableManufacturer.getDescription();

    // Assert
    assertNull(actualReadableManufacturer.getCode());
    assertEquals(0, actualReadableManufacturer.getOrder());
    assertEquals(0L, actualReadableManufacturer.getId().longValue());
    assertSame(description, actualDescription);
  }
}
