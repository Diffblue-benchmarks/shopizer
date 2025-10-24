package com.salesmanager.shop.model.catalog.product.attribute;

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

public class PersistableProductOptionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductOption}
   *   <li>{@link PersistableProductOption#setDescriptions(List)}
   *   <li>{@link PersistableProductOption#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductOption.<init>()",
    "List PersistableProductOption.getDescriptions()",
    "void PersistableProductOption.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductOption actualPersistableProductOption = new PersistableProductOption();
    ArrayList<ProductOptionDescription> descriptions = new ArrayList<>();
    actualPersistableProductOption.setDescriptions(descriptions);
    List<ProductOptionDescription> actualDescriptions =
        actualPersistableProductOption.getDescriptions();

    // Assert
    assertNull(actualPersistableProductOption.getType());
    assertNull(actualPersistableProductOption.getCode());
    assertEquals(0, actualPersistableProductOption.getOrder());
    assertEquals(0L, actualPersistableProductOption.getId().longValue());
    assertFalse(actualPersistableProductOption.isReadOnly());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
