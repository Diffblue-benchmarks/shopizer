package com.salesmanager.core.model.reference.geozone;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.audit.AuditSection;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class GeoZoneDescriptionDiffblueTest {
  /**
   * Test new {@link GeoZoneDescription} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link GeoZoneDescription}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void GeoZoneDescription.<init>()"})
  public void testNewGeoZoneDescription() {
    // Arrange and Act
    GeoZoneDescription actualGeoZoneDescription = new GeoZoneDescription();

    // Assert
    assertNull(actualGeoZoneDescription.getGeoZone());
    assertNull(actualGeoZoneDescription.getLanguage());
    assertNull(actualGeoZoneDescription.getId());
    AuditSection auditSection = actualGeoZoneDescription.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(actualGeoZoneDescription.getDescription());
    assertNull(actualGeoZoneDescription.getName());
    assertNull(actualGeoZoneDescription.getTitle());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link GeoZoneDescription#setGeoZone(GeoZone)}
   *   <li>{@link GeoZoneDescription#getGeoZone()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "GeoZone GeoZoneDescription.getGeoZone()",
    "void GeoZoneDescription.setGeoZone(GeoZone)"
  })
  public void testGettersAndSetters() {
    // Arrange
    GeoZoneDescription geoZoneDescription = new GeoZoneDescription();

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    // Act
    geoZoneDescription.setGeoZone(geoZone);

    // Assert
    assertSame(geoZone, geoZoneDescription.getGeoZone());
  }
}
