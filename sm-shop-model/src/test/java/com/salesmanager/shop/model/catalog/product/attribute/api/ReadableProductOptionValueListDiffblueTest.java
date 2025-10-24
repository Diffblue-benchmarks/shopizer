package com.salesmanager.shop.model.catalog.product.attribute.api;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductOptionValueListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductOptionValueList}
   *   <li>{@link ReadableProductOptionValueList#setOptionValues(List)}
   *   <li>{@link ReadableProductOptionValueList#getOptionValues()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductOptionValueList.<init>()",
    "List ReadableProductOptionValueList.getOptionValues()",
    "void ReadableProductOptionValueList.setOptionValues(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductOptionValueList actualReadableProductOptionValueList =
        new ReadableProductOptionValueList();
    ArrayList<ReadableProductOptionValue> optionValues = new ArrayList<>();
    actualReadableProductOptionValueList.setOptionValues(optionValues);
    List<ReadableProductOptionValue> actualOptionValues =
        actualReadableProductOptionValueList.getOptionValues();

    // Assert
    assertEquals(0, actualReadableProductOptionValueList.getNumber());
    assertEquals(0, actualReadableProductOptionValueList.getRecordsFiltered());
    assertEquals(0, actualReadableProductOptionValueList.getTotalPages());
    assertEquals(0L, actualReadableProductOptionValueList.getRecordsTotal());
    assertTrue(actualOptionValues.isEmpty());
    assertSame(optionValues, actualOptionValues);
  }
}
