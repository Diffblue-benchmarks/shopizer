package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.api.ReadableProductOptionValue;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductOptionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductOption}
   *   <li>{@link ReadableProductOption#setLang(String)}
   *   <li>{@link ReadableProductOption#setName(String)}
   *   <li>{@link ReadableProductOption#setOptionValues(List)}
   *   <li>{@link ReadableProductOption#setVariant(boolean)}
   *   <li>{@link ReadableProductOption#getLang()}
   *   <li>{@link ReadableProductOption#getName()}
   *   <li>{@link ReadableProductOption#getOptionValues()}
   *   <li>{@link ReadableProductOption#isVariant()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductOption.<init>()",
    "String ReadableProductOption.getLang()",
    "String ReadableProductOption.getName()",
    "List ReadableProductOption.getOptionValues()",
    "boolean ReadableProductOption.isVariant()",
    "void ReadableProductOption.setLang(String)",
    "void ReadableProductOption.setName(String)",
    "void ReadableProductOption.setOptionValues(List)",
    "void ReadableProductOption.setVariant(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductOption actualReadableProductOption = new ReadableProductOption();
    actualReadableProductOption.setLang("Lang");
    actualReadableProductOption.setName("Name");
    ArrayList<ReadableProductOptionValue> optionValues = new ArrayList<>();
    actualReadableProductOption.setOptionValues(optionValues);
    actualReadableProductOption.setVariant(true);
    String actualLang = actualReadableProductOption.getLang();
    String actualName = actualReadableProductOption.getName();
    List<ReadableProductOptionValue> actualOptionValues =
        actualReadableProductOption.getOptionValues();
    boolean actualIsVariantResult = actualReadableProductOption.isVariant();

    // Assert
    assertEquals("Lang", actualLang);
    assertEquals("Name", actualName);
    assertNull(actualReadableProductOption.getCode());
    assertNull(actualReadableProductOption.getType());
    assertEquals(0L, actualReadableProductOption.getId().longValue());
    assertFalse(actualReadableProductOption.isReadOnly());
    assertTrue(actualIsVariantResult);
    assertTrue(actualOptionValues.isEmpty());
    assertSame(optionValues, actualOptionValues);
  }
}
