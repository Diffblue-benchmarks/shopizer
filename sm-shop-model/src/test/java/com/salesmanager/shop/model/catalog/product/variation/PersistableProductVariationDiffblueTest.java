package com.salesmanager.shop.model.catalog.product.variation;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableProductVariationDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductVariation}
   *   <li>{@link PersistableProductVariation#setOption(Long)}
   *   <li>{@link PersistableProductVariation#setOptionValue(Long)}
   *   <li>{@link PersistableProductVariation#getOption()}
   *   <li>{@link PersistableProductVariation#getOptionValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductVariation.<init>()",
    "Long PersistableProductVariation.getOption()",
    "Long PersistableProductVariation.getOptionValue()",
    "void PersistableProductVariation.setOption(Long)",
    "void PersistableProductVariation.setOptionValue(Long)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductVariation actualPersistableProductVariation =
        new PersistableProductVariation();
    actualPersistableProductVariation.setOption(1L);
    actualPersistableProductVariation.setOptionValue(42L);
    Long actualOption = actualPersistableProductVariation.getOption();
    Long actualOptionValue = actualPersistableProductVariation.getOptionValue();

    // Assert
    assertNull(actualPersistableProductVariation.getCode());
    assertNull(actualPersistableProductVariation.getDate());
    assertEquals(0, actualPersistableProductVariation.getSortOrder());
    assertEquals(0L, actualPersistableProductVariation.getId().longValue());
    assertEquals(1L, actualOption.longValue());
    assertEquals(42L, actualOptionValue.longValue());
    assertFalse(actualPersistableProductVariation.isDefaultValue());
  }
}
