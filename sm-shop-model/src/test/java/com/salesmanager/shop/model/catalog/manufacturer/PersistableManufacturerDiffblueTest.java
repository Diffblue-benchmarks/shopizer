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

public class PersistableManufacturerDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableManufacturer}
   *   <li>{@link PersistableManufacturer#setDescriptions(List)}
   *   <li>{@link PersistableManufacturer#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableManufacturer.<init>()",
    "List PersistableManufacturer.getDescriptions()",
    "void PersistableManufacturer.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableManufacturer actualPersistableManufacturer = new PersistableManufacturer();
    ArrayList<ManufacturerDescription> descriptions = new ArrayList<>();
    actualPersistableManufacturer.setDescriptions(descriptions);
    List<ManufacturerDescription> actualDescriptions =
        actualPersistableManufacturer.getDescriptions();

    // Assert
    assertNull(actualPersistableManufacturer.getCode());
    assertEquals(0, actualPersistableManufacturer.getOrder());
    assertEquals(0L, actualPersistableManufacturer.getId().longValue());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
