package com.salesmanager.shop.model.catalog.product.type;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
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

public class PersistableProductTypeDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductType}
   *   <li>{@link PersistableProductType#setDescriptions(List)}
   *   <li>{@link PersistableProductType#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductType.<init>()",
    "List PersistableProductType.getDescriptions()",
    "void PersistableProductType.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductType actualPersistableProductType = new PersistableProductType();
    ArrayList<ProductTypeDescription> descriptions = new ArrayList<>();
    actualPersistableProductType.setDescriptions(descriptions);
    List<ProductTypeDescription> actualDescriptions =
        actualPersistableProductType.getDescriptions();

    // Assert
    assertNull(actualPersistableProductType.getCode());
    assertEquals(0L, actualPersistableProductType.getId().longValue());
    assertFalse(actualPersistableProductType.isAllowAddToCart());
    assertFalse(actualPersistableProductType.isVisible());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
