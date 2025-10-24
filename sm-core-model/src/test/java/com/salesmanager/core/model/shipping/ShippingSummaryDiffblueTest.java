package com.salesmanager.core.model.shipping;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.zone.Zone;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShippingSummaryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ShippingSummary}
   *   <li>{@link ShippingSummary#setDeliveryAddress(Delivery)}
   *   <li>{@link ShippingSummary#setFreeShipping(boolean)}
   *   <li>{@link ShippingSummary#setHandling(BigDecimal)}
   *   <li>{@link ShippingSummary#setShipping(BigDecimal)}
   *   <li>{@link ShippingSummary#setShippingModule(String)}
   *   <li>{@link ShippingSummary#setShippingOption(String)}
   *   <li>{@link ShippingSummary#setShippingOptionCode(String)}
   *   <li>{@link ShippingSummary#setShippingQuote(boolean)}
   *   <li>{@link ShippingSummary#setTaxOnShipping(boolean)}
   *   <li>{@link ShippingSummary#getDeliveryAddress()}
   *   <li>{@link ShippingSummary#getHandling()}
   *   <li>{@link ShippingSummary#getShipping()}
   *   <li>{@link ShippingSummary#getShippingModule()}
   *   <li>{@link ShippingSummary#getShippingOption()}
   *   <li>{@link ShippingSummary#getShippingOptionCode()}
   *   <li>{@link ShippingSummary#isFreeShipping()}
   *   <li>{@link ShippingSummary#isShippingQuote()}
   *   <li>{@link ShippingSummary#isTaxOnShipping()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingSummary.<init>()",
    "Delivery ShippingSummary.getDeliveryAddress()",
    "BigDecimal ShippingSummary.getHandling()",
    "BigDecimal ShippingSummary.getShipping()",
    "String ShippingSummary.getShippingModule()",
    "String ShippingSummary.getShippingOption()",
    "String ShippingSummary.getShippingOptionCode()",
    "boolean ShippingSummary.isFreeShipping()",
    "boolean ShippingSummary.isShippingQuote()",
    "boolean ShippingSummary.isTaxOnShipping()",
    "void ShippingSummary.setDeliveryAddress(Delivery)",
    "void ShippingSummary.setFreeShipping(boolean)",
    "void ShippingSummary.setHandling(BigDecimal)",
    "void ShippingSummary.setShipping(BigDecimal)",
    "void ShippingSummary.setShippingModule(String)",
    "void ShippingSummary.setShippingOption(String)",
    "void ShippingSummary.setShippingOptionCode(String)",
    "void ShippingSummary.setShippingQuote(boolean)",
    "void ShippingSummary.setTaxOnShipping(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ShippingSummary actualShippingSummary = new ShippingSummary();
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
    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");
    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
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
    actualShippingSummary.setDeliveryAddress(deliveryAddress);
    actualShippingSummary.setFreeShipping(true);
    BigDecimal handling = new BigDecimal("2.3");
    actualShippingSummary.setHandling(handling);
    BigDecimal shipping = new BigDecimal("2.3");
    actualShippingSummary.setShipping(shipping);
    actualShippingSummary.setShippingModule("Shipping Module");
    actualShippingSummary.setShippingOption("Shipping Option");
    actualShippingSummary.setShippingOptionCode("Shipping Option Code");
    actualShippingSummary.setShippingQuote(true);
    actualShippingSummary.setTaxOnShipping(true);
    Delivery actualDeliveryAddress = actualShippingSummary.getDeliveryAddress();
    BigDecimal actualHandling = actualShippingSummary.getHandling();
    BigDecimal actualShipping = actualShippingSummary.getShipping();
    String actualShippingModule = actualShippingSummary.getShippingModule();
    String actualShippingOption = actualShippingSummary.getShippingOption();
    String actualShippingOptionCode = actualShippingSummary.getShippingOptionCode();
    boolean actualIsFreeShippingResult = actualShippingSummary.isFreeShipping();
    boolean actualIsShippingQuoteResult = actualShippingSummary.isShippingQuote();

    // Assert
    assertEquals("Shipping Module", actualShippingModule);
    assertEquals("Shipping Option Code", actualShippingOptionCode);
    assertEquals("Shipping Option", actualShippingOption);
    assertTrue(actualIsFreeShippingResult);
    assertTrue(actualIsShippingQuoteResult);
    assertTrue(actualShippingSummary.isTaxOnShipping());
    assertEquals(new BigDecimal("2.3"), actualHandling);
    assertEquals(new BigDecimal("2.3"), actualShipping);
    assertSame(deliveryAddress, actualDeliveryAddress);
    assertSame(handling, actualHandling);
    assertSame(shipping, actualShipping);
  }
}
