package com.salesmanager.core.model.shipping;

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
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class QuoteDiffblueTest {
  /**
   * Test {@link Quote#getId()}.
   *
   * <p>Method under test: {@link Quote#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Long Quote.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new Quote().getId());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Quote}
   *   <li>{@link Quote#setCartId(Long)}
   *   <li>{@link Quote#setCustomerId(Long)}
   *   <li>{@link Quote#setDelivery(Delivery)}
   *   <li>{@link Quote#setEstimatedNumberOfDays(Integer)}
   *   <li>{@link Quote#setFreeShipping(boolean)}
   *   <li>{@link Quote#setHandling(BigDecimal)}
   *   <li>{@link Quote#setId(Long)}
   *   <li>{@link Quote#setIpAddress(String)}
   *   <li>{@link Quote#setModule(String)}
   *   <li>{@link Quote#setOptionCode(String)}
   *   <li>{@link Quote#setOptionDeliveryDate(Date)}
   *   <li>{@link Quote#setOptionName(String)}
   *   <li>{@link Quote#setOptionShippingDate(Date)}
   *   <li>{@link Quote#setOrderId(Long)}
   *   <li>{@link Quote#setPrice(BigDecimal)}
   *   <li>{@link Quote#setQuoteDate(Date)}
   *   <li>{@link Quote#getCartId()}
   *   <li>{@link Quote#getCustomerId()}
   *   <li>{@link Quote#getDelivery()}
   *   <li>{@link Quote#getEstimatedNumberOfDays()}
   *   <li>{@link Quote#getHandling()}
   *   <li>{@link Quote#getIpAddress()}
   *   <li>{@link Quote#getModule()}
   *   <li>{@link Quote#getOptionCode()}
   *   <li>{@link Quote#getOptionDeliveryDate()}
   *   <li>{@link Quote#getOptionName()}
   *   <li>{@link Quote#getOptionShippingDate()}
   *   <li>{@link Quote#getOrderId()}
   *   <li>{@link Quote#getPrice()}
   *   <li>{@link Quote#getQuoteDate()}
   *   <li>{@link Quote#isFreeShipping()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Quote.<init>()",
    "Long Quote.getCartId()",
    "Long Quote.getCustomerId()",
    "Delivery Quote.getDelivery()",
    "Integer Quote.getEstimatedNumberOfDays()",
    "BigDecimal Quote.getHandling()",
    "String Quote.getIpAddress()",
    "String Quote.getModule()",
    "String Quote.getOptionCode()",
    "Date Quote.getOptionDeliveryDate()",
    "String Quote.getOptionName()",
    "Date Quote.getOptionShippingDate()",
    "Long Quote.getOrderId()",
    "BigDecimal Quote.getPrice()",
    "Date Quote.getQuoteDate()",
    "boolean Quote.isFreeShipping()",
    "void Quote.setCartId(Long)",
    "void Quote.setCustomerId(Long)",
    "void Quote.setDelivery(Delivery)",
    "void Quote.setEstimatedNumberOfDays(Integer)",
    "void Quote.setFreeShipping(boolean)",
    "void Quote.setHandling(BigDecimal)",
    "void Quote.setId(Long)",
    "void Quote.setIpAddress(String)",
    "void Quote.setModule(String)",
    "void Quote.setOptionCode(String)",
    "void Quote.setOptionDeliveryDate(Date)",
    "void Quote.setOptionName(String)",
    "void Quote.setOptionShippingDate(Date)",
    "void Quote.setOrderId(Long)",
    "void Quote.setPrice(BigDecimal)",
    "void Quote.setQuoteDate(Date)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Quote actualQuote = new Quote();
    actualQuote.setCartId(1L);
    actualQuote.setCustomerId(1L);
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
    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(country);
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(zone);
    actualQuote.setDelivery(delivery);
    actualQuote.setEstimatedNumberOfDays(10);
    actualQuote.setFreeShipping(true);
    BigDecimal handling = new BigDecimal("2.3");
    actualQuote.setHandling(handling);
    actualQuote.setId(1L);
    actualQuote.setIpAddress("42 Main St");
    actualQuote.setModule("Module");
    actualQuote.setOptionCode("Option Code");
    Date optionDeliveryDate =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());
    actualQuote.setOptionDeliveryDate(optionDeliveryDate);
    actualQuote.setOptionName("Option Name");
    Date optionShippingDate =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());
    actualQuote.setOptionShippingDate(optionShippingDate);
    actualQuote.setOrderId(1L);
    BigDecimal price = new BigDecimal("2.3");
    actualQuote.setPrice(price);
    Date quoteDate =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());
    actualQuote.setQuoteDate(quoteDate);
    Long actualCartId = actualQuote.getCartId();
    Long actualCustomerId = actualQuote.getCustomerId();
    Delivery actualDelivery = actualQuote.getDelivery();
    Integer actualEstimatedNumberOfDays = actualQuote.getEstimatedNumberOfDays();
    BigDecimal actualHandling = actualQuote.getHandling();
    String actualIpAddress = actualQuote.getIpAddress();
    String actualModule = actualQuote.getModule();
    String actualOptionCode = actualQuote.getOptionCode();
    Date actualOptionDeliveryDate = actualQuote.getOptionDeliveryDate();
    String actualOptionName = actualQuote.getOptionName();
    Date actualOptionShippingDate = actualQuote.getOptionShippingDate();
    Long actualOrderId = actualQuote.getOrderId();
    BigDecimal actualPrice = actualQuote.getPrice();
    Date actualQuoteDate = actualQuote.getQuoteDate();
    boolean actualIsFreeShippingResult = actualQuote.isFreeShipping();

    // Assert
    assertEquals("42 Main St", actualIpAddress);
    assertEquals("Module", actualModule);
    assertEquals("Option Code", actualOptionCode);
    assertEquals("Option Name", actualOptionName);
    assertEquals(10, actualEstimatedNumberOfDays.intValue());
    assertEquals(1L, actualCartId.longValue());
    assertEquals(1L, actualCustomerId.longValue());
    assertEquals(1L, actualQuote.getId().longValue());
    assertEquals(1L, actualOrderId.longValue());
    assertTrue(actualIsFreeShippingResult);
    assertEquals(new BigDecimal("2.3"), actualHandling);
    assertEquals(new BigDecimal("2.3"), actualPrice);
    assertSame(delivery, actualDelivery);
    assertSame(handling, actualHandling);
    assertSame(price, actualPrice);
    assertSame(optionDeliveryDate, actualOptionDeliveryDate);
    assertSame(optionShippingDate, actualOptionShippingDate);
    assertSame(quoteDate, actualQuoteDate);
  }
}
