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

public class BillingDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Billing}
   *   <li>{@link Billing#setAddress(String)}
   *   <li>{@link Billing#setCity(String)}
   *   <li>{@link Billing#setCompany(String)}
   *   <li>{@link Billing#setCountry(Country)}
   *   <li>{@link Billing#setFirstName(String)}
   *   <li>{@link Billing#setLastName(String)}
   *   <li>{@link Billing#setLatitude(String)}
   *   <li>{@link Billing#setLongitude(String)}
   *   <li>{@link Billing#setPostalCode(String)}
   *   <li>{@link Billing#setState(String)}
   *   <li>{@link Billing#setTelephone(String)}
   *   <li>{@link Billing#setZone(Zone)}
   *   <li>{@link Billing#getAddress()}
   *   <li>{@link Billing#getCity()}
   *   <li>{@link Billing#getCompany()}
   *   <li>{@link Billing#getCountry()}
   *   <li>{@link Billing#getFirstName()}
   *   <li>{@link Billing#getLastName()}
   *   <li>{@link Billing#getLatitude()}
   *   <li>{@link Billing#getLongitude()}
   *   <li>{@link Billing#getPostalCode()}
   *   <li>{@link Billing#getState()}
   *   <li>{@link Billing#getTelephone()}
   *   <li>{@link Billing#getZone()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Billing.<init>()",
    "String Billing.getAddress()",
    "String Billing.getCity()",
    "String Billing.getCompany()",
    "Country Billing.getCountry()",
    "String Billing.getFirstName()",
    "String Billing.getLastName()",
    "String Billing.getLatitude()",
    "String Billing.getLongitude()",
    "String Billing.getPostalCode()",
    "String Billing.getState()",
    "String Billing.getTelephone()",
    "Zone Billing.getZone()",
    "void Billing.setAddress(String)",
    "void Billing.setCity(String)",
    "void Billing.setCompany(String)",
    "void Billing.setCountry(Country)",
    "void Billing.setFirstName(String)",
    "void Billing.setLastName(String)",
    "void Billing.setLatitude(String)",
    "void Billing.setLongitude(String)",
    "void Billing.setPostalCode(String)",
    "void Billing.setState(String)",
    "void Billing.setTelephone(String)",
    "void Billing.setZone(Zone)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Billing actualBilling = new Billing();
    actualBilling.setAddress("42 Main St");
    actualBilling.setCity("Oxford");
    actualBilling.setCompany("Company");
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
    actualBilling.setCountry(country);
    actualBilling.setFirstName("Jane");
    actualBilling.setLastName("Doe");
    actualBilling.setLatitude("Latitude");
    actualBilling.setLongitude("Longitude");
    actualBilling.setPostalCode("Postal Code");
    actualBilling.setState("MD");
    actualBilling.setTelephone("6625550144");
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
    actualBilling.setZone(zone);
    String actualAddress = actualBilling.getAddress();
    String actualCity = actualBilling.getCity();
    String actualCompany = actualBilling.getCompany();
    Country actualCountry = actualBilling.getCountry();
    String actualFirstName = actualBilling.getFirstName();
    String actualLastName = actualBilling.getLastName();
    String actualLatitude = actualBilling.getLatitude();
    String actualLongitude = actualBilling.getLongitude();
    String actualPostalCode = actualBilling.getPostalCode();
    String actualState = actualBilling.getState();
    String actualTelephone = actualBilling.getTelephone();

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
    assertSame(zone, actualBilling.getZone());
  }
}
