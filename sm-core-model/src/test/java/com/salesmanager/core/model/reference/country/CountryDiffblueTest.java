package com.salesmanager.core.model.reference.country;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.zone.Zone;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CountryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link Country#Country()}
   *   <li>{@link Country#setDescriptions(Set)}
   *   <li>{@link Country#setGeoZone(GeoZone)}
   *   <li>{@link Country#setId(Integer)}
   *   <li>{@link Country#setIsoCode(String)}
   *   <li>{@link Country#setName(String)}
   *   <li>{@link Country#setSupported(boolean)}
   *   <li>{@link Country#setZones(Set)}
   *   <li>{@link Country#getDescriptions()}
   *   <li>{@link Country#getGeoZone()}
   *   <li>{@link Country#getIsoCode()}
   *   <li>{@link Country#getName()}
   *   <li>{@link Country#getSupported()}
   *   <li>{@link Country#getZones()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Country.<init>()",
    "Set Country.getDescriptions()",
    "GeoZone Country.getGeoZone()",
    "String Country.getIsoCode()",
    "String Country.getName()",
    "boolean Country.getSupported()",
    "Set Country.getZones()",
    "void Country.setDescriptions(Set)",
    "void Country.setGeoZone(GeoZone)",
    "void Country.setId(Integer)",
    "void Country.setIsoCode(String)",
    "void Country.setName(String)",
    "void Country.setSupported(boolean)",
    "void Country.setZones(Set)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Country actualCountry = new Country();
    HashSet<CountryDescription> descriptions = new HashSet<>();
    actualCountry.setDescriptions(descriptions);
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");
    actualCountry.setGeoZone(geoZone);
    actualCountry.setId(1);
    actualCountry.setIsoCode("Iso Code");
    actualCountry.setName("Name");
    actualCountry.setSupported(true);
    HashSet<Zone> zones = new HashSet<>();
    actualCountry.setZones(zones);
    Set<CountryDescription> actualDescriptions = actualCountry.getDescriptions();
    GeoZone actualGeoZone = actualCountry.getGeoZone();
    String actualIsoCode = actualCountry.getIsoCode();
    String actualName = actualCountry.getName();
    boolean actualSupported = actualCountry.getSupported();
    Set<Zone> actualZones = actualCountry.getZones();

    // Assert
    assertEquals("Iso Code", actualIsoCode);
    assertEquals("Name", actualName);
    assertEquals(1, actualCountry.getId().intValue());
    assertTrue(actualSupported);
    assertTrue(actualDescriptions.isEmpty());
    assertTrue(actualZones.isEmpty());
    assertSame(geoZone, actualGeoZone);
    assertSame(descriptions, actualDescriptions);
    assertSame(zones, actualZones);
  }

  /**
   * Test {@link Country#Country(String)}.
   *
   * <p>Method under test: {@link Country#Country(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Country.<init>(String)"})
  public void testNewCountry() {
    // Arrange and Act
    Country actualCountry = new Country("Iso Code");

    // Assert
    assertEquals("Iso Code", actualCountry.getIsoCode());
    assertNull(actualCountry.getGeoZone());
    assertNull(actualCountry.getId());
    assertNull(actualCountry.getName());
    assertTrue(actualCountry.isNew());
    assertTrue(actualCountry.getSupported());
    assertTrue(actualCountry.getDescriptions().isEmpty());
    assertTrue(actualCountry.getZones().isEmpty());
  }

  /**
   * Test {@link Country#getId()}.
   *
   * <p>Method under test: {@link Country#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Integer Country.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new Country().getId());
  }
}
