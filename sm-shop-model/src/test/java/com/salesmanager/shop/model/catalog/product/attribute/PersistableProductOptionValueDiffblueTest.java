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

public class PersistableProductOptionValueDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductOptionValue}
   *   <li>{@link PersistableProductOptionValue#setDescriptions(List)}
   *   <li>{@link PersistableProductOptionValue#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductOptionValue.<init>()",
    "List PersistableProductOptionValue.getDescriptions()",
    "void PersistableProductOptionValue.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductOptionValue actualPersistableProductOptionValue =
        new PersistableProductOptionValue();
    ArrayList<ProductOptionValueDescription> descriptions = new ArrayList<>();
    actualPersistableProductOptionValue.setDescriptions(descriptions);
    List<ProductOptionValueDescription> actualDescriptions =
        actualPersistableProductOptionValue.getDescriptions();

    // Assert
    assertNull(actualPersistableProductOptionValue.getCode());
    assertNull(actualPersistableProductOptionValue.getImage());
    assertNull(actualPersistableProductOptionValue.getName());
    assertEquals(0, actualPersistableProductOptionValue.getSortOrder());
    assertEquals(0, actualPersistableProductOptionValue.getOrder());
    assertEquals(0L, actualPersistableProductOptionValue.getId().longValue());
    assertFalse(actualPersistableProductOptionValue.isDefaultValue());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
