package com.salesmanager.shop.model.catalog.manufacturer;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ManufacturerDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Manufacturer}
   *   <li>{@link Manufacturer#setCode(String)}
   *   <li>{@link Manufacturer#getCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Manufacturer.<init>()",
    "String Manufacturer.getCode()",
    "void Manufacturer.setCode(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Manufacturer actualManufacturer = new Manufacturer();
    actualManufacturer.setCode("Code");

    // Assert
    assertEquals("Code", actualManufacturer.getCode());
    assertEquals(0L, actualManufacturer.getId().longValue());
  }
}
