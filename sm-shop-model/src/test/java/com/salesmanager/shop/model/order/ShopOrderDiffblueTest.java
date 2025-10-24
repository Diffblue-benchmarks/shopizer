package com.salesmanager.shop.model.order;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.order.OrderTotalSummary;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.shipping.ShippingOption;
import com.salesmanager.core.model.shipping.ShippingSummary;
import com.salesmanager.core.model.shoppingcart.ShoppingCartItem;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShopOrderDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ShopOrder}
   *   <li>{@link ShopOrder#setCartCode(String)}
   *   <li>{@link ShopOrder#setDefaultPaymentMethodCode(String)}
   *   <li>{@link ShopOrder#setErrorMessage(String)}
   *   <li>{@link ShopOrder#setOrderTotalSummary(OrderTotalSummary)}
   *   <li>{@link ShopOrder#setPayment(Map)}
   *   <li>{@link ShopOrder#setPaymentMethodType(String)}
   *   <li>{@link ShopOrder#setSelectedShippingOption(ShippingOption)}
   *   <li>{@link ShopOrder#setShippingSummary(ShippingSummary)}
   *   <li>{@link ShopOrder#setShoppingCartItems(List)}
   *   <li>{@link ShopOrder#getCartCode()}
   *   <li>{@link ShopOrder#getDefaultPaymentMethodCode()}
   *   <li>{@link ShopOrder#getErrorMessage()}
   *   <li>{@link ShopOrder#getOrderTotalSummary()}
   *   <li>{@link ShopOrder#getPayment()}
   *   <li>{@link ShopOrder#getPaymentMethodType()}
   *   <li>{@link ShopOrder#getSelectedShippingOption()}
   *   <li>{@link ShopOrder#getShippingSummary()}
   *   <li>{@link ShopOrder#getShoppingCartItems()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShopOrder.<init>()",
    "String ShopOrder.getCartCode()",
    "String ShopOrder.getDefaultPaymentMethodCode()",
    "String ShopOrder.getErrorMessage()",
    "OrderTotalSummary ShopOrder.getOrderTotalSummary()",
    "Map ShopOrder.getPayment()",
    "String ShopOrder.getPaymentMethodType()",
    "ShippingOption ShopOrder.getSelectedShippingOption()",
    "ShippingSummary ShopOrder.getShippingSummary()",
    "List ShopOrder.getShoppingCartItems()",
    "void ShopOrder.setCartCode(String)",
    "void ShopOrder.setDefaultPaymentMethodCode(String)",
    "void ShopOrder.setErrorMessage(String)",
    "void ShopOrder.setOrderTotalSummary(OrderTotalSummary)",
    "void ShopOrder.setPayment(Map)",
    "void ShopOrder.setPaymentMethodType(String)",
    "void ShopOrder.setSelectedShippingOption(ShippingOption)",
    "void ShopOrder.setShippingSummary(ShippingSummary)",
    "void ShopOrder.setShoppingCartItems(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ShopOrder actualShopOrder = new ShopOrder();
    actualShopOrder.setCartCode("Cart Code");
    actualShopOrder.setDefaultPaymentMethodCode("Default Payment Method Code");
    actualShopOrder.setErrorMessage("An error occurred");
    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    actualShopOrder.setOrderTotalSummary(orderTotalSummary);
    HashMap<String, String> payment = new HashMap<>();
    actualShopOrder.setPayment(payment);
    actualShopOrder.setPaymentMethodType("Payment Method Type");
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
    actualShopOrder.setSelectedShippingOption(selectedShippingOption);
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");
    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());
    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());
    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    Delivery deliveryAddress = new Delivery();
    deliveryAddress.setAddress("42 Main St");
    deliveryAddress.setCity("Oxford");
    deliveryAddress.setCompany("Company");
    deliveryAddress.setCountry(country);
    deliveryAddress.setFirstName("Jane");
    deliveryAddress.setLastName("Doe");
    deliveryAddress.setLatitude("Latitude");
    deliveryAddress.setLongitude("Longitude");
    deliveryAddress.setPostalCode("Postal Code");
    deliveryAddress.setState("MD");
    deliveryAddress.setTelephone("6625550144");
    deliveryAddress.setZone(zone);
    ShippingSummary shippingSummary = new ShippingSummary();
    shippingSummary.setDeliveryAddress(deliveryAddress);
    shippingSummary.setFreeShipping(true);
    shippingSummary.setHandling(new BigDecimal("2.3"));
    shippingSummary.setShipping(new BigDecimal("2.3"));
    shippingSummary.setShippingModule("Shipping Module");
    shippingSummary.setShippingOption("Shipping Option");
    shippingSummary.setShippingOptionCode("Shipping Option Code");
    shippingSummary.setShippingQuote(true);
    shippingSummary.setTaxOnShipping(true);
    actualShopOrder.setShippingSummary(shippingSummary);
    ArrayList<ShoppingCartItem> shoppingCartItems = new ArrayList<>();
    actualShopOrder.setShoppingCartItems(shoppingCartItems);
    String actualCartCode = actualShopOrder.getCartCode();
    String actualDefaultPaymentMethodCode = actualShopOrder.getDefaultPaymentMethodCode();
    String actualErrorMessage = actualShopOrder.getErrorMessage();
    OrderTotalSummary actualOrderTotalSummary = actualShopOrder.getOrderTotalSummary();
    Map<String, String> actualPayment = actualShopOrder.getPayment();
    String actualPaymentMethodType = actualShopOrder.getPaymentMethodType();
    ShippingOption actualSelectedShippingOption = actualShopOrder.getSelectedShippingOption();
    ShippingSummary actualShippingSummary = actualShopOrder.getShippingSummary();
    List<ShoppingCartItem> actualShoppingCartItems = actualShopOrder.getShoppingCartItems();

    // Assert
    assertEquals("An error occurred", actualErrorMessage);
    assertEquals("Cart Code", actualCartCode);
    assertEquals("Default Payment Method Code", actualDefaultPaymentMethodCode);
    assertEquals("Payment Method Type", actualPaymentMethodType);
    assertNull(actualShopOrder.getOrderStatus());
    assertNull(actualShopOrder.getCreditCard());
    assertNull(actualShopOrder.getPaymentType());
    assertNull(actualShopOrder.getCustomer());
    assertNull(actualShopOrder.getComments());
    assertNull(actualShopOrder.getCurrency());
    assertNull(actualShopOrder.getPaymentModule());
    assertNull(actualShopOrder.getShippingModule());
    assertNull(actualShopOrder.getDatePurchased());
    assertNull(actualShopOrder.getPreviousOrderStatus());
    assertNull(actualShopOrder.getOrderProductItems());
    assertNull(actualShopOrder.getTotals());
    assertEquals(0L, actualShopOrder.getId().longValue());
    assertFalse(actualShopOrder.isConfirmedAddress());
    assertFalse(actualShopOrder.isCustomerAgreed());
    assertFalse(actualShopOrder.isShipToDeliveryAddress());
    assertTrue(actualShopOrder.isShipToBillingAdress());
    assertTrue(actualShopOrder.getAttributes().isEmpty());
    assertTrue(actualShoppingCartItems.isEmpty());
    assertTrue(actualPayment.isEmpty());
    assertSame(orderTotalSummary, actualOrderTotalSummary);
    assertSame(selectedShippingOption, actualSelectedShippingOption);
    assertSame(shippingSummary, actualShippingSummary);
    assertSame(shoppingCartItems, actualShoppingCartItems);
    assertSame(payment, actualPayment);
  }
}
