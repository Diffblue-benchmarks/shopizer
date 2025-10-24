package com.salesmanager.core.model.reference.country;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CountryDescriptionDiffblueTest {
  /**
   * Test {@link CountryDescription#CountryDescription()}.
   *
   * <p>Method under test: {@link CountryDescription#CountryDescription()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CountryDescription.<init>()"})
  public void testNewCountryDescription() {
    // Arrange and Act
    CountryDescription actualCountryDescription = new CountryDescription();

    // Assert
    assertNull(actualCountryDescription.getCountry());
    assertNull(actualCountryDescription.getLanguage());
    assertNull(actualCountryDescription.getId());
    AuditSection auditSection = actualCountryDescription.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(actualCountryDescription.getDescription());
    assertNull(actualCountryDescription.getName());
    assertNull(actualCountryDescription.getTitle());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
  }

  /**
   * Test {@link CountryDescription#CountryDescription(Language, String)}.
   *
   * <p>Method under test: {@link CountryDescription#CountryDescription(Language, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CountryDescription.<init>(Language, String)"})
  public void testNewCountryDescription2() {
    // Arrange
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
    CountryDescription actualCountryDescription = new CountryDescription(language, "Name");

    // Assert
    assertEquals("Name", actualCountryDescription.getName());
    assertNull(actualCountryDescription.getCountry());
    assertNull(actualCountryDescription.getId());
    AuditSection auditSection2 = actualCountryDescription.getAuditSection();
    assertNull(auditSection2.getModifiedBy());
    assertNull(actualCountryDescription.getDescription());
    assertNull(actualCountryDescription.getTitle());
    assertNull(auditSection2.getDateCreated());
    assertNull(auditSection2.getDateModified());
    assertSame(language, actualCountryDescription.getLanguage());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link CountryDescription#setCountry(Country)}
   *   <li>{@link CountryDescription#getCountry()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Country CountryDescription.getCountry()",
    "void CountryDescription.setCountry(Country)"
  })
  public void testGettersAndSetters() {
    // Arrange
    CountryDescription countryDescription = new CountryDescription();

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
    countryDescription.setCountry(country);

    // Assert
    assertSame(country, countryDescription.getCountry());
  }
}
