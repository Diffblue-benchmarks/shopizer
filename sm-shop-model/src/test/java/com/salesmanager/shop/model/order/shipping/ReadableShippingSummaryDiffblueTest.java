package com.salesmanager.shop.model.order.shipping;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.shipping.ShippingOption;
import com.salesmanager.shop.model.customer.ReadableDelivery;
import com.salesmanager.shop.model.customer.address.Address;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableShippingSummaryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableShippingSummary}
   *   <li>{@link ReadableShippingSummary#setDelivery(ReadableDelivery)}
   *   <li>{@link ReadableShippingSummary#setFreeShipping(boolean)}
   *   <li>{@link ReadableShippingSummary#setHandling(BigDecimal)}
   *   <li>{@link ReadableShippingSummary#setHandlingText(String)}
   *   <li>{@link ReadableShippingSummary#setQuoteInformations(Map)}
   *   <li>{@link ReadableShippingSummary#setSelectedShippingOption(ShippingOption)}
   *   <li>{@link ReadableShippingSummary#setShipping(BigDecimal)}
   *   <li>{@link ReadableShippingSummary#setShippingModule(String)}
   *   <li>{@link ReadableShippingSummary#setShippingOption(String)}
   *   <li>{@link ReadableShippingSummary#setShippingOptions(List)}
   *   <li>{@link ReadableShippingSummary#setShippingQuote(boolean)}
   *   <li>{@link ReadableShippingSummary#setShippingText(String)}
   *   <li>{@link ReadableShippingSummary#setTaxOnShipping(boolean)}
   *   <li>{@link ReadableShippingSummary#getSerialversionuid()}
   *   <li>{@link ReadableShippingSummary#getDelivery()}
   *   <li>{@link ReadableShippingSummary#getHandling()}
   *   <li>{@link ReadableShippingSummary#getHandlingText()}
   *   <li>{@link ReadableShippingSummary#getQuoteInformations()}
   *   <li>{@link ReadableShippingSummary#getSelectedShippingOption()}
   *   <li>{@link ReadableShippingSummary#getShipping()}
   *   <li>{@link ReadableShippingSummary#getShippingModule()}
   *   <li>{@link ReadableShippingSummary#getShippingOption()}
   *   <li>{@link ReadableShippingSummary#getShippingOptions()}
   *   <li>{@link ReadableShippingSummary#getShippingText()}
   *   <li>{@link ReadableShippingSummary#isFreeShipping()}
   *   <li>{@link ReadableShippingSummary#isShippingQuote()}
   *   <li>{@link ReadableShippingSummary#isTaxOnShipping()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableShippingSummary.<init>()",
    "Address ReadableShippingSummary.getDelivery()",
    "BigDecimal ReadableShippingSummary.getHandling()",
    "String ReadableShippingSummary.getHandlingText()",
    "Map ReadableShippingSummary.getQuoteInformations()",
    "ShippingOption ReadableShippingSummary.getSelectedShippingOption()",
    "long ReadableShippingSummary.getSerialversionuid()",
    "BigDecimal ReadableShippingSummary.getShipping()",
    "String ReadableShippingSummary.getShippingModule()",
    "String ReadableShippingSummary.getShippingOption()",
    "List ReadableShippingSummary.getShippingOptions()",
    "String ReadableShippingSummary.getShippingText()",
    "boolean ReadableShippingSummary.isFreeShipping()",
    "boolean ReadableShippingSummary.isShippingQuote()",
    "boolean ReadableShippingSummary.isTaxOnShipping()",
    "void ReadableShippingSummary.setDelivery(ReadableDelivery)",
    "void ReadableShippingSummary.setFreeShipping(boolean)",
    "void ReadableShippingSummary.setHandling(BigDecimal)",
    "void ReadableShippingSummary.setHandlingText(String)",
    "void ReadableShippingSummary.setQuoteInformations(Map)",
    "void ReadableShippingSummary.setSelectedShippingOption(ShippingOption)",
    "void ReadableShippingSummary.setShipping(BigDecimal)",
    "void ReadableShippingSummary.setShippingModule(String)",
    "void ReadableShippingSummary.setShippingOption(String)",
    "void ReadableShippingSummary.setShippingOptions(List)",
    "void ReadableShippingSummary.setShippingQuote(boolean)",
    "void ReadableShippingSummary.setShippingText(String)",
    "void ReadableShippingSummary.setTaxOnShipping(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableShippingSummary actualReadableShippingSummary = new ReadableShippingSummary();
    ReadableDelivery delivery = new ReadableDelivery();
    actualReadableShippingSummary.setDelivery(delivery);
    actualReadableShippingSummary.setFreeShipping(true);
    BigDecimal handling = new BigDecimal("2.3");
    actualReadableShippingSummary.setHandling(handling);
    actualReadableShippingSummary.setHandlingText("Handling Text");
    HashMap<String, String> quoteInformations = new HashMap<>();
    actualReadableShippingSummary.setQuoteInformations(quoteInformations);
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
    actualReadableShippingSummary.setSelectedShippingOption(selectedShippingOption);
    BigDecimal shipping = new BigDecimal("2.3");
    actualReadableShippingSummary.setShipping(shipping);
    actualReadableShippingSummary.setShippingModule("Shipping Module");
    actualReadableShippingSummary.setShippingOption("Shipping Option");
    ArrayList<ShippingOption> shippingOptions = new ArrayList<>();
    actualReadableShippingSummary.setShippingOptions(shippingOptions);
    actualReadableShippingSummary.setShippingQuote(true);
    actualReadableShippingSummary.setShippingText("Shipping Text");
    actualReadableShippingSummary.setTaxOnShipping(true);
    long actualSerialversionuid = actualReadableShippingSummary.getSerialversionuid();
    Address actualDelivery = actualReadableShippingSummary.getDelivery();
    BigDecimal actualHandling = actualReadableShippingSummary.getHandling();
    String actualHandlingText = actualReadableShippingSummary.getHandlingText();
    Map<String, String> actualQuoteInformations =
        actualReadableShippingSummary.getQuoteInformations();
    ShippingOption actualSelectedShippingOption =
        actualReadableShippingSummary.getSelectedShippingOption();
    BigDecimal actualShipping = actualReadableShippingSummary.getShipping();
    String actualShippingModule = actualReadableShippingSummary.getShippingModule();
    String actualShippingOption = actualReadableShippingSummary.getShippingOption();
    List<ShippingOption> actualShippingOptions = actualReadableShippingSummary.getShippingOptions();
    String actualShippingText = actualReadableShippingSummary.getShippingText();
    boolean actualIsFreeShippingResult = actualReadableShippingSummary.isFreeShipping();
    boolean actualIsShippingQuoteResult = actualReadableShippingSummary.isShippingQuote();

    // Assert
    assertEquals("Handling Text", actualHandlingText);
    assertEquals("Shipping Module", actualShippingModule);
    assertEquals("Shipping Option", actualShippingOption);
    assertEquals("Shipping Text", actualShippingText);
    assertEquals(1L, actualSerialversionuid);
    assertTrue(actualIsFreeShippingResult);
    assertTrue(actualIsShippingQuoteResult);
    assertTrue(actualReadableShippingSummary.isTaxOnShipping());
    assertTrue(actualShippingOptions.isEmpty());
    assertTrue(actualQuoteInformations.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualHandling);
    assertEquals(new BigDecimal("2.3"), actualShipping);
    assertSame(selectedShippingOption, actualSelectedShippingOption);
    assertSame(delivery, actualDelivery);
    assertSame(handling, actualHandling);
    assertSame(shipping, actualShipping);
    assertSame(shippingOptions, actualShippingOptions);
    assertSame(quoteInformations, actualQuoteInformations);
  }
}
