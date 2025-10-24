package com.salesmanager.shop.model.catalog.product.attribute.optionset;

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

public class PersistableProductOptionSetDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductOptionSet}
   *   <li>{@link PersistableProductOptionSet#setOption(Long)}
   *   <li>{@link PersistableProductOptionSet#setOptionValues(List)}
   *   <li>{@link PersistableProductOptionSet#setProductTypes(List)}
   *   <li>{@link PersistableProductOptionSet#getOption()}
   *   <li>{@link PersistableProductOptionSet#getOptionValues()}
   *   <li>{@link PersistableProductOptionSet#getProductTypes()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductOptionSet.<init>()",
    "Long PersistableProductOptionSet.getOption()",
    "List PersistableProductOptionSet.getOptionValues()",
    "List PersistableProductOptionSet.getProductTypes()",
    "void PersistableProductOptionSet.setOption(Long)",
    "void PersistableProductOptionSet.setOptionValues(List)",
    "void PersistableProductOptionSet.setProductTypes(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductOptionSet actualPersistableProductOptionSet =
        new PersistableProductOptionSet();
    actualPersistableProductOptionSet.setOption(1L);
    ArrayList<Long> optionValues = new ArrayList<>();
    actualPersistableProductOptionSet.setOptionValues(optionValues);
    ArrayList<Long> productTypes = new ArrayList<>();
    actualPersistableProductOptionSet.setProductTypes(productTypes);
    Long actualOption = actualPersistableProductOptionSet.getOption();
    List<Long> actualOptionValues = actualPersistableProductOptionSet.getOptionValues();
    List<Long> actualProductTypes = actualPersistableProductOptionSet.getProductTypes();

    // Assert
    assertNull(actualPersistableProductOptionSet.getId());
    assertNull(actualPersistableProductOptionSet.getCode());
    assertEquals(1L, actualOption.longValue());
    assertFalse(actualPersistableProductOptionSet.isReadOnly());
    assertTrue(actualOptionValues.isEmpty());
    assertTrue(actualProductTypes.isEmpty());
    assertSame(optionValues, actualOptionValues);
    assertSame(productTypes, actualProductTypes);
  }
}
