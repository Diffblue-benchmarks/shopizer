package com.salesmanager.core.model.reference.geozone;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.reference.country.Country;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class GeoZoneDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link GeoZone}
   *   <li>{@link GeoZone#setCode(String)}
   *   <li>{@link GeoZone#setCountries(List)}
   *   <li>{@link GeoZone#setDescriptions(List)}
   *   <li>{@link GeoZone#setId(Long)}
   *   <li>{@link GeoZone#setName(String)}
   *   <li>{@link GeoZone#getCode()}
   *   <li>{@link GeoZone#getCountries()}
   *   <li>{@link GeoZone#getDescriptions()}
   *   <li>{@link GeoZone#getName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void GeoZone.<init>()",
    "String GeoZone.getCode()",
    "List GeoZone.getCountries()",
    "List GeoZone.getDescriptions()",
    "String GeoZone.getName()",
    "void GeoZone.setCode(String)",
    "void GeoZone.setCountries(List)",
    "void GeoZone.setDescriptions(List)",
    "void GeoZone.setId(Long)",
    "void GeoZone.setName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    GeoZone actualGeoZone = new GeoZone();
    actualGeoZone.setCode("Code");
    ArrayList<Country> countries = new ArrayList<>();
    actualGeoZone.setCountries(countries);
    ArrayList<GeoZoneDescription> descriptions = new ArrayList<>();
    actualGeoZone.setDescriptions(descriptions);
    actualGeoZone.setId(1L);
    actualGeoZone.setName("Name");
    String actualCode = actualGeoZone.getCode();
    List<Country> actualCountries = actualGeoZone.getCountries();
    List<GeoZoneDescription> actualDescriptions = actualGeoZone.getDescriptions();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Name", actualGeoZone.getName());
    assertEquals(1L, actualGeoZone.getId().longValue());
    assertTrue(actualCountries.isEmpty());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(countries, actualCountries);
    assertSame(descriptions, actualDescriptions);
  }

  /**
   * Test {@link GeoZone#getId()}.
   *
   * <p>Method under test: {@link GeoZone#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Long GeoZone.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new GeoZone().getId());
  }
}
