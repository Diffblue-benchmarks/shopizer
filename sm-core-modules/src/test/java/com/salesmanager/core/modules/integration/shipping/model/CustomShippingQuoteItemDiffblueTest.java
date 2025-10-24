package com.salesmanager.core.modules.integration.shipping.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.math.BigDecimal;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomShippingQuoteItemDiffblueTest {
  /**
   * Test {@link CustomShippingQuoteItem#setPriceText(String)}.
   *
   * <p>Method under test: {@link CustomShippingQuoteItem#setPriceText(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomShippingQuoteItem.setPriceText(String)"})
  public void testSetPriceText() {
    // Arrange
    CustomShippingQuoteWeightItem customShippingQuoteWeightItem =
        new CustomShippingQuoteWeightItem();

    // Act
    customShippingQuoteWeightItem.setPriceText("Price Text");

    // Assert
    assertEquals("Price Text", customShippingQuoteWeightItem.getPriceText());
  }

  /**
   * Test {@link CustomShippingQuoteItem#getPriceText()}.
   *
   * <p>Method under test: {@link CustomShippingQuoteItem#getPriceText()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuoteItem.getPriceText()"})
  public void testGetPriceText() {
    // Arrange, Act and Assert
    assertNull(new CustomShippingQuoteWeightItem().getPriceText());
  }

  /**
   * Test {@link CustomShippingQuoteItem#setPrice(BigDecimal)}.
   *
   * <p>Method under test: {@link CustomShippingQuoteItem#setPrice(BigDecimal)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomShippingQuoteItem.setPrice(BigDecimal)"})
  public void testSetPrice() {
    // Arrange
    CustomShippingQuoteWeightItem customShippingQuoteWeightItem =
        new CustomShippingQuoteWeightItem();
    BigDecimal price = new BigDecimal("2.3");

    // Act
    customShippingQuoteWeightItem.setPrice(price);

    // Assert
    assertSame(price, customShippingQuoteWeightItem.getPrice());
  }

  /**
   * Test {@link CustomShippingQuoteItem#getPrice()}.
   *
   * <p>Method under test: {@link CustomShippingQuoteItem#getPrice()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"BigDecimal CustomShippingQuoteItem.getPrice()"})
  public void testGetPrice() {
    // Arrange, Act and Assert
    assertNull(new CustomShippingQuoteWeightItem().getPrice());
  }
}
