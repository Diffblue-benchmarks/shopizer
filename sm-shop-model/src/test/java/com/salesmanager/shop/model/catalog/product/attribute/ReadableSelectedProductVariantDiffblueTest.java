package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableSelectedProductVariantDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableSelectedProductVariant}
   *   <li>{@link ReadableSelectedProductVariant#setOptions(List)}
   *   <li>{@link ReadableSelectedProductVariant#getOptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableSelectedProductVariant.<init>()",
    "List ReadableSelectedProductVariant.getOptions()",
    "void ReadableSelectedProductVariant.setOptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableSelectedProductVariant actualReadableSelectedProductVariant =
        new ReadableSelectedProductVariant();
    ArrayList<ReadableProductVariantValue> options = new ArrayList<>();
    actualReadableSelectedProductVariant.setOptions(options);
    List<ReadableProductVariantValue> actualOptions =
        actualReadableSelectedProductVariant.getOptions();

    // Assert
    assertTrue(actualOptions.isEmpty());
    assertSame(options, actualOptions);
  }
}
