package com.salesmanager.shop.model.catalog.product.attribute.api;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.ProductOptionValueDescription;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableProductOptionValueEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductOptionValueEntity}
   *   <li>{@link PersistableProductOptionValueEntity#setDescriptions(List)}
   *   <li>{@link PersistableProductOptionValueEntity#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductOptionValueEntity.<init>()",
    "List PersistableProductOptionValueEntity.getDescriptions()",
    "void PersistableProductOptionValueEntity.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductOptionValueEntity actualPersistableProductOptionValueEntity =
        new PersistableProductOptionValueEntity();
    ArrayList<ProductOptionValueDescription> descriptions = new ArrayList<>();
    actualPersistableProductOptionValueEntity.setDescriptions(descriptions);
    List<ProductOptionValueDescription> actualDescriptions =
        actualPersistableProductOptionValueEntity.getDescriptions();

    // Assert
    assertNull(actualPersistableProductOptionValueEntity.getCode());
    assertNull(actualPersistableProductOptionValueEntity.getImage());
    assertNull(actualPersistableProductOptionValueEntity.getName());
    assertEquals(0, actualPersistableProductOptionValueEntity.getSortOrder());
    assertEquals(0, actualPersistableProductOptionValueEntity.getOrder());
    assertEquals(0L, actualPersistableProductOptionValueEntity.getId().longValue());
    assertFalse(actualPersistableProductOptionValueEntity.isDefaultValue());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
