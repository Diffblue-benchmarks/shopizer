package com.salesmanager.core.model.reference.zone;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ZoneDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link Zone#Zone()}
   *   <li>{@link Zone#setCode(String)}
   *   <li>{@link Zone#setCountry(Country)}
   *   <li>{@link Zone#setDescriptons(List)}
   *   <li>{@link Zone#setId(Long)}
   *   <li>{@link Zone#setName(String)}
   *   <li>{@link Zone#getCode()}
   *   <li>{@link Zone#getCountry()}
   *   <li>{@link Zone#getDescriptions()}
   *   <li>{@link Zone#getName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Zone.<init>()",
    "String Zone.getCode()",
    "Country Zone.getCountry()",
    "List Zone.getDescriptions()",
    "String Zone.getName()",
    "void Zone.setCode(String)",
    "void Zone.setCountry(Country)",
    "void Zone.setDescriptons(List)",
    "void Zone.setId(Long)",
    "void Zone.setName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Zone actualZone = new Zone();
    actualZone.setCode("Code");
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
    actualZone.setCountry(country);
    ArrayList<ZoneDescription> descriptions = new ArrayList<>();
    actualZone.setDescriptons(descriptions);
    actualZone.setId(1L);
    actualZone.setName("Name");
    String actualCode = actualZone.getCode();
    Country actualCountry = actualZone.getCountry();
    List<ZoneDescription> actualDescriptions = actualZone.getDescriptions();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Name", actualZone.getName());
    assertEquals(1L, actualZone.getId().longValue());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(country, actualCountry);
    assertSame(descriptions, actualDescriptions);
  }

  /**
   * Test {@link Zone#Zone(Country, String, String)}.
   *
   * <p>Method under test: {@link Zone#Zone(Country, String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Zone.<init>(Country, String, String)"})
  public void testNewZone() {
    // Arrange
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

    // Act
    Zone actualZone = new Zone(country, "Name", "Code");

    // Assert
    assertEquals("Name", actualZone.getCode());
    assertNull(actualZone.getId());
    assertNull(actualZone.getName());
    assertTrue(actualZone.isNew());
    assertTrue(actualZone.getDescriptions().isEmpty());
    assertSame(country, actualZone.getCountry());
  }

  /**
   * Test {@link Zone#getId()}.
   *
   * <p>Method under test: {@link Zone#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Long Zone.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new Zone().getId());
  }
}
