package com.salesmanager.core.model.reference.zone;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ZoneDescriptionDiffblueTest {
  /**
   * Test {@link ZoneDescription#ZoneDescription()}.
   *
   * <p>Method under test: {@link ZoneDescription#ZoneDescription()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ZoneDescription.<init>()"})
  public void testNewZoneDescription() {
    // Arrange and Act
    ZoneDescription actualZoneDescription = new ZoneDescription();

    // Assert
    assertNull(actualZoneDescription.getLanguage());
    assertNull(actualZoneDescription.getZone());
    assertNull(actualZoneDescription.getId());
    AuditSection auditSection = actualZoneDescription.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(actualZoneDescription.getDescription());
    assertNull(actualZoneDescription.getName());
    assertNull(actualZoneDescription.getTitle());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
  }

  /**
   * Test {@link ZoneDescription#ZoneDescription(Zone, Language, String)}.
   *
   * <p>Method under test: {@link ZoneDescription#ZoneDescription(Zone, Language, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ZoneDescription.<init>(Zone, Language, String)"})
  public void testNewZoneDescription2() {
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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    ZoneDescription actualZoneDescription = new ZoneDescription(zone, language, "Name");

    // Assert
    assertEquals("Name", actualZoneDescription.getName());
    assertNull(actualZoneDescription.getId());
    assertNull(actualZoneDescription.getDescription());
    assertNull(actualZoneDescription.getTitle());
    assertSame(language, actualZoneDescription.getLanguage());
    assertSame(zone, actualZoneDescription.getZone());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ZoneDescription#setZone(Zone)}
   *   <li>{@link ZoneDescription#getZone()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Zone ZoneDescription.getZone()", "void ZoneDescription.setZone(Zone)"})
  public void testGettersAndSetters() {
    // Arrange
    ZoneDescription zoneDescription = new ZoneDescription();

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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    // Act
    zoneDescription.setZone(zone);

    // Assert
    assertSame(zone, zoneDescription.getZone());
  }
}
