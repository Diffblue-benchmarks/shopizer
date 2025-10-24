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

public class ReadableProductPropertyValueDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductPropertyValue}
   *   <li>{@link ReadableProductPropertyValue#setValues(List)}
   *   <li>{@link ReadableProductPropertyValue#getValues()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductPropertyValue.<init>()",
    "List ReadableProductPropertyValue.getValues()",
    "void ReadableProductPropertyValue.setValues(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductPropertyValue actualReadableProductPropertyValue =
        new ReadableProductPropertyValue();
    ArrayList<ProductOptionValueDescription> values = new ArrayList<>();
    actualReadableProductPropertyValue.setValues(values);
    List<ProductOptionValueDescription> actualValues =
        actualReadableProductPropertyValue.getValues();

    // Assert
    assertNull(actualReadableProductPropertyValue.getCode());
    assertNull(actualReadableProductPropertyValue.getImage());
    assertNull(actualReadableProductPropertyValue.getName());
    assertEquals(0, actualReadableProductPropertyValue.getSortOrder());
    assertEquals(0L, actualReadableProductPropertyValue.getId().longValue());
    assertFalse(actualReadableProductPropertyValue.isDefaultValue());
    assertTrue(actualValues.isEmpty());
    assertSame(values, actualValues);
  }
}
