package com.salesmanager.shop.model.catalog.manufacturer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ManufacturerEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ManufacturerEntity}
   *   <li>{@link ManufacturerEntity#setOrder(int)}
   *   <li>{@link ManufacturerEntity#getOrder()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ManufacturerEntity.<init>()",
    "int ManufacturerEntity.getOrder()",
    "void ManufacturerEntity.setOrder(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ManufacturerEntity actualManufacturerEntity = new ManufacturerEntity();
    actualManufacturerEntity.setOrder(1);
    int actualOrder = actualManufacturerEntity.getOrder();

    // Assert
    assertNull(actualManufacturerEntity.getCode());
    assertEquals(0L, actualManufacturerEntity.getId().longValue());
    assertEquals(1, actualOrder);
  }
}
