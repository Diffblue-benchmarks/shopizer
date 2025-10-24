package com.salesmanager.shop.model.catalog.product.attribute.api;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.ProductOptionDescription;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableProductOptionEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductOptionEntity}
   *   <li>{@link PersistableProductOptionEntity#setDescriptions(List)}
   *   <li>{@link PersistableProductOptionEntity#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductOptionEntity.<init>()",
    "List PersistableProductOptionEntity.getDescriptions()",
    "void PersistableProductOptionEntity.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductOptionEntity actualPersistableProductOptionEntity =
        new PersistableProductOptionEntity();
    ArrayList<ProductOptionDescription> descriptions = new ArrayList<>();
    actualPersistableProductOptionEntity.setDescriptions(descriptions);
    List<ProductOptionDescription> actualDescriptions =
        actualPersistableProductOptionEntity.getDescriptions();

    // Assert
    assertNull(actualPersistableProductOptionEntity.getType());
    assertNull(actualPersistableProductOptionEntity.getCode());
    assertEquals(0, actualPersistableProductOptionEntity.getOrder());
    assertEquals(0L, actualPersistableProductOptionEntity.getId().longValue());
    assertFalse(actualPersistableProductOptionEntity.isReadOnly());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
