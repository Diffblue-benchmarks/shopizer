package com.salesmanager.shop.model.order;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.shipping.ShippingOption;
import com.salesmanager.shop.model.customer.ReadableDelivery;
import com.salesmanager.shop.model.order.shipping.ReadableShippingSummary;
import com.salesmanager.shop.model.order.total.ReadableOrderTotal;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableShopOrderDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableShopOrder}
   *   <li>{@link ReadableShopOrder#setErrorMessage(String)}
   *   <li>{@link ReadableShopOrder#setGrandTotal(String)}
   *   <li>{@link ReadableShopOrder#setShippingSummary(ReadableShippingSummary)}
   *   <li>{@link ReadableShopOrder#setSubTotals(List)}
   *   <li>{@link ReadableShopOrder#getErrorMessage()}
   *   <li>{@link ReadableShopOrder#getGrandTotal()}
   *   <li>{@link ReadableShopOrder#getShippingSummary()}
   *   <li>{@link ReadableShopOrder#getSubTotals()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableShopOrder.<init>()",
    "String ReadableShopOrder.getErrorMessage()",
    "String ReadableShopOrder.getGrandTotal()",
    "ReadableShippingSummary ReadableShopOrder.getShippingSummary()",
    "List ReadableShopOrder.getSubTotals()",
    "void ReadableShopOrder.setErrorMessage(String)",
    "void ReadableShopOrder.setGrandTotal(String)",
    "void ReadableShopOrder.setShippingSummary(ReadableShippingSummary)",
    "void ReadableShopOrder.setSubTotals(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableShopOrder actualReadableShopOrder = new ReadableShopOrder();
    actualReadableShopOrder.setErrorMessage("An error occurred");
    actualReadableShopOrder.setGrandTotal("Grand Total");
    ShippingOption selectedShippingOption = new ShippingOption();
    selectedShippingOption.setDescription("The characteristics of someone or something");
    selectedShippingOption.setEstimatedNumberOfDays("42");
    selectedShippingOption.setNote("Note");
    selectedShippingOption.setOptionCode("Option Code");
    selectedShippingOption.setOptionDeliveryDate("2020-03-01");
    selectedShippingOption.setOptionId("42");
    selectedShippingOption.setOptionName("Option Name");
    selectedShippingOption.setOptionPrice(new BigDecimal("2.3"));
    selectedShippingOption.setOptionPriceText("Option Price Text");
    selectedShippingOption.setOptionShippingDate("2020-03-01");
    selectedShippingOption.setShippingModuleCode("Shipping Module Code");
    selectedShippingOption.setShippingQuoteOptionId(1L);
    ReadableShippingSummary shippingSummary = new ReadableShippingSummary();
    shippingSummary.setDelivery(new ReadableDelivery());
    shippingSummary.setFreeShipping(true);
    shippingSummary.setHandling(new BigDecimal("2.3"));
    shippingSummary.setHandlingText("Handling Text");
    shippingSummary.setQuoteInformations(new HashMap<>());
    shippingSummary.setSelectedShippingOption(selectedShippingOption);
    shippingSummary.setShipping(new BigDecimal("2.3"));
    shippingSummary.setShippingModule("Shipping Module");
    shippingSummary.setShippingOption("Shipping Option");
    shippingSummary.setShippingOptions(new ArrayList<>());
    shippingSummary.setShippingQuote(true);
    shippingSummary.setShippingText("Shipping Text");
    shippingSummary.setTaxOnShipping(true);
    actualReadableShopOrder.setShippingSummary(shippingSummary);
    ArrayList<ReadableOrderTotal> subTotals = new ArrayList<>();
    actualReadableShopOrder.setSubTotals(subTotals);
    String actualErrorMessage = actualReadableShopOrder.getErrorMessage();
    String actualGrandTotal = actualReadableShopOrder.getGrandTotal();
    ReadableShippingSummary actualShippingSummary = actualReadableShopOrder.getShippingSummary();
    List<ReadableOrderTotal> actualSubTotals = actualReadableShopOrder.getSubTotals();

    // Assert
    assertEquals("An error occurred", actualErrorMessage);
    assertEquals("Grand Total", actualGrandTotal);
    assertNull(actualReadableShopOrder.getOrderStatus());
    assertNull(actualReadableShopOrder.getCreditCard());
    assertNull(actualReadableShopOrder.getPaymentType());
    assertNull(actualReadableShopOrder.getBilling());
    assertNull(actualReadableShopOrder.getCustomer());
    assertNull(actualReadableShopOrder.getDelivery());
    assertNull(actualReadableShopOrder.getShipping());
    assertNull(actualReadableShopOrder.getTax());
    assertNull(actualReadableShopOrder.getTotal());
    assertNull(actualReadableShopOrder.getStore());
    assertNull(actualReadableShopOrder.getComments());
    assertNull(actualReadableShopOrder.getCurrency());
    assertNull(actualReadableShopOrder.getPaymentModule());
    assertNull(actualReadableShopOrder.getShippingModule());
    assertNull(actualReadableShopOrder.getDatePurchased());
    assertNull(actualReadableShopOrder.getPreviousOrderStatus());
    assertNull(actualReadableShopOrder.getProducts());
    assertNull(actualReadableShopOrder.getTotals());
    assertEquals(0L, actualReadableShopOrder.getId().longValue());
    assertFalse(actualReadableShopOrder.isConfirmedAddress());
    assertFalse(actualReadableShopOrder.isCustomerAgreed());
    assertTrue(actualReadableShopOrder.getAttributes().isEmpty());
    assertTrue(actualSubTotals.isEmpty());
    assertSame(shippingSummary, actualShippingSummary);
    assertSame(subTotals, actualSubTotals);
  }
}
