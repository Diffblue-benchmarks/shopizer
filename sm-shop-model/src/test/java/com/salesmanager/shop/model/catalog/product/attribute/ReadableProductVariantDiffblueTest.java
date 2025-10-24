package com.salesmanager.shop.model.catalog.product.attribute;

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

public class ReadableProductVariantDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductVariant}
   *   <li>{@link ReadableProductVariant#setCode(String)}
   *   <li>{@link ReadableProductVariant#setName(String)}
   *   <li>{@link ReadableProductVariant#setOptions(List)}
   *   <li>{@link ReadableProductVariant#getCode()}
   *   <li>{@link ReadableProductVariant#getName()}
   *   <li>{@link ReadableProductVariant#getOptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductVariant.<init>()",
    "String ReadableProductVariant.getCode()",
    "String ReadableProductVariant.getName()",
    "List ReadableProductVariant.getOptions()",
    "void ReadableProductVariant.setCode(String)",
    "void ReadableProductVariant.setName(String)",
    "void ReadableProductVariant.setOptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductVariant actualReadableProductVariant = new ReadableProductVariant();
    actualReadableProductVariant.setCode("Code");
    actualReadableProductVariant.setName("Name");
    ArrayList<ReadableProductVariantValue> options = new ArrayList<>();
    actualReadableProductVariant.setOptions(options);
    String actualCode = actualReadableProductVariant.getCode();
    String actualName = actualReadableProductVariant.getName();
    List<ReadableProductVariantValue> actualOptions = actualReadableProductVariant.getOptions();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Name", actualName);
    assertEquals(0L, actualReadableProductVariant.getId().longValue());
    assertTrue(actualOptions.isEmpty());
    assertSame(options, actualOptions);
  }
}
