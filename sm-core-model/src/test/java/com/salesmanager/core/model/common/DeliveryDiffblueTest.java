package com.salesmanager.core.model.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.zone.Zone;
import java.util.ArrayList;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class DeliveryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Delivery}
   *   <li>{@link Delivery#setAddress(String)}
   *   <li>{@link Delivery#setCity(String)}
   *   <li>{@link Delivery#setCompany(String)}
   *   <li>{@link Delivery#setCountry(Country)}
   *   <li>{@link Delivery#setFirstName(String)}
   *   <li>{@link Delivery#setLastName(String)}
   *   <li>{@link Delivery#setLatitude(String)}
   *   <li>{@link Delivery#setLongitude(String)}
   *   <li>{@link Delivery#setPostalCode(String)}
   *   <li>{@link Delivery#setState(String)}
   *   <li>{@link Delivery#setTelephone(String)}
   *   <li>{@link Delivery#setZone(Zone)}
   *   <li>{@link Delivery#getAddress()}
   *   <li>{@link Delivery#getCity()}
   *   <li>{@link Delivery#getCompany()}
   *   <li>{@link Delivery#getCountry()}
   *   <li>{@link Delivery#getFirstName()}
   *   <li>{@link Delivery#getLastName()}
   *   <li>{@link Delivery#getLatitude()}
   *   <li>{@link Delivery#getLongitude()}
   *   <li>{@link Delivery#getPostalCode()}
   *   <li>{@link Delivery#getState()}
   *   <li>{@link Delivery#getTelephone()}
   *   <li>{@link Delivery#getZone()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Delivery.<init>()",
    "String Delivery.getAddress()",
    "String Delivery.getCity()",
    "String Delivery.getCompany()",
    "Country Delivery.getCountry()",
    "String Delivery.getFirstName()",
    "String Delivery.getLastName()",
    "String Delivery.getLatitude()",
    "String Delivery.getLongitude()",
    "String Delivery.getPostalCode()",
    "String Delivery.getState()",
    "String Delivery.getTelephone()",
    "Zone Delivery.getZone()",
    "void Delivery.setAddress(String)",
    "void Delivery.setCity(String)",
    "void Delivery.setCompany(String)",
    "void Delivery.setCountry(Country)",
    "void Delivery.setFirstName(String)",
    "void Delivery.setLastName(String)",
    "void Delivery.setLatitude(String)",
    "void Delivery.setLongitude(String)",
    "void Delivery.setPostalCode(String)",
    "void Delivery.setState(String)",
    "void Delivery.setTelephone(String)",
    "void Delivery.setZone(Zone)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Delivery actualDelivery = new Delivery();
    actualDelivery.setAddress("42 Main St");
    actualDelivery.setCity("Oxford");
    actualDelivery.setCompany("Company");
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
    actualDelivery.setCountry(country);
    actualDelivery.setFirstName("Jane");
    actualDelivery.setLastName("Doe");
    actualDelivery.setLatitude("Latitude");
    actualDelivery.setLongitude("Longitude");
    actualDelivery.setPostalCode("Postal Code");
    actualDelivery.setState("MD");
    actualDelivery.setTelephone("6625550144");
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
    actualDelivery.setZone(zone);
    String actualAddress = actualDelivery.getAddress();
    String actualCity = actualDelivery.getCity();
    String actualCompany = actualDelivery.getCompany();
    Country actualCountry = actualDelivery.getCountry();
    String actualFirstName = actualDelivery.getFirstName();
    String actualLastName = actualDelivery.getLastName();
    String actualLatitude = actualDelivery.getLatitude();
    String actualLongitude = actualDelivery.getLongitude();
    String actualPostalCode = actualDelivery.getPostalCode();
    String actualState = actualDelivery.getState();
    String actualTelephone = actualDelivery.getTelephone();

    // Assert
    assertEquals("42 Main St", actualAddress);
    assertEquals("6625550144", actualTelephone);
    assertEquals("Company", actualCompany);
    assertEquals("Doe", actualLastName);
    assertEquals("Jane", actualFirstName);
    assertEquals("Latitude", actualLatitude);
    assertEquals("Longitude", actualLongitude);
    assertEquals("MD", actualState);
    assertEquals("Oxford", actualCity);
    assertEquals("Postal Code", actualPostalCode);
    assertSame(country, actualCountry);
    assertSame(zone, actualDelivery.getZone());
  }
}
