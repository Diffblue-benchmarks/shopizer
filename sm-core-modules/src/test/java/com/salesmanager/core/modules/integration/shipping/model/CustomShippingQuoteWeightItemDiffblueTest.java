package com.salesmanager.core.modules.integration.shipping.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomShippingQuoteWeightItemDiffblueTest {
  /**
   * Test {@link CustomShippingQuoteWeightItem#toJSONString()}.
   *
   * <p>Method under test: {@link CustomShippingQuoteWeightItem#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuoteWeightItem.toJSONString()"})
  public void testToJSONString() {
    // Arrange, Act and Assert
    assertEquals(
        "{\"price\":null,\"maximumWeight\":0}", new CustomShippingQuoteWeightItem().toJSONString());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CustomShippingQuoteWeightItem}
   *   <li>{@link CustomShippingQuoteWeightItem#setMaximumWeight(int)}
   *   <li>{@link CustomShippingQuoteWeightItem#setPriceText(String)}
   *   <li>{@link CustomShippingQuoteWeightItem#getMaximumWeight()}
   *   <li>{@link CustomShippingQuoteWeightItem#getPriceText()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomShippingQuoteWeightItem.<init>()",
    "int CustomShippingQuoteWeightItem.getMaximumWeight()",
    "String CustomShippingQuoteWeightItem.getPriceText()",
    "void CustomShippingQuoteWeightItem.setMaximumWeight(int)",
    "void CustomShippingQuoteWeightItem.setPriceText(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CustomShippingQuoteWeightItem actualCustomShippingQuoteWeightItem =
        new CustomShippingQuoteWeightItem();
    actualCustomShippingQuoteWeightItem.setMaximumWeight(3);
    actualCustomShippingQuoteWeightItem.setPriceText("Price Text");
    int actualMaximumWeight = actualCustomShippingQuoteWeightItem.getMaximumWeight();

    // Assert
    assertEquals("Price Text", actualCustomShippingQuoteWeightItem.getPriceText());
    assertNull(actualCustomShippingQuoteWeightItem.getPrice());
    assertEquals(3, actualMaximumWeight);
  }
}
