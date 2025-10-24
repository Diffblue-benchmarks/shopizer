package com.salesmanager.core.model.order;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.shipping.ShippingSummary;
import com.salesmanager.core.model.shoppingcart.ShoppingCartItem;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderSummaryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link OrderSummary#setOrderSummaryType(OrderSummaryType)}
   *   <li>{@link OrderSummary#setProducts(List)}
   *   <li>{@link OrderSummary#setPromoCode(String)}
   *   <li>{@link OrderSummary#setShippingSummary(ShippingSummary)}
   *   <li>{@link OrderSummary#getOrderSummaryType()}
   *   <li>{@link OrderSummary#getProducts()}
   *   <li>{@link OrderSummary#getPromoCode()}
   *   <li>{@link OrderSummary#getShippingSummary()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "OrderSummaryType OrderSummary.getOrderSummaryType()",
    "List OrderSummary.getProducts()",
    "String OrderSummary.getPromoCode()",
    "ShippingSummary OrderSummary.getShippingSummary()",
    "void OrderSummary.setOrderSummaryType(OrderSummaryType)",
    "void OrderSummary.setProducts(List)",
    "void OrderSummary.setPromoCode(String)",
    "void OrderSummary.setShippingSummary(ShippingSummary)"
  })
  public void testGettersAndSetters() {
    // Arrange
    OrderSummary orderSummary = new OrderSummary();

    // Act
    orderSummary.setOrderSummaryType(OrderSummaryType.SHOPPINGCART);
    ArrayList<ShoppingCartItem> products = new ArrayList<>();
    orderSummary.setProducts(products);
    orderSummary.setPromoCode("Promo Code");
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
    orderSummary.setShippingSummary(shippingSummary);
    OrderSummaryType actualOrderSummaryType = orderSummary.getOrderSummaryType();
    List<ShoppingCartItem> actualProducts = orderSummary.getProducts();
    String actualPromoCode = orderSummary.getPromoCode();
    ShippingSummary actualShippingSummary = orderSummary.getShippingSummary();

    // Assert
    assertEquals("Promo Code", actualPromoCode);
    assertEquals(OrderSummaryType.SHOPPINGCART, actualOrderSummaryType);
    assertTrue(actualProducts.isEmpty());
    assertSame(shippingSummary, actualShippingSummary);
    assertSame(products, actualProducts);
  }

  /**
   * Test new {@link OrderSummary} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link OrderSummary}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void OrderSummary.<init>()"})
  public void testNewOrderSummary() {
    // Arrange and Act
    OrderSummary actualOrderSummary = new OrderSummary();

    // Assert
    assertNull(actualOrderSummary.getShippingSummary());
    assertNull(actualOrderSummary.getPromoCode());
    assertEquals(OrderSummaryType.ORDERTOTAL, actualOrderSummary.getOrderSummaryType());
    assertTrue(actualOrderSummary.getProducts().isEmpty());
  }
}
