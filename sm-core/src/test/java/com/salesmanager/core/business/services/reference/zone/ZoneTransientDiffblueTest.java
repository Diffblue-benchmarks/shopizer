package com.salesmanager.core.business.services.reference.zone;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ZoneTransientDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ZoneTransient}
   *   <li>{@link ZoneTransient#setCountryCode(String)}
   *   <li>{@link ZoneTransient#setZoneCode(String)}
   *   <li>{@link ZoneTransient#setZoneName(String)}
   *   <li>{@link ZoneTransient#getCountryCode()}
   *   <li>{@link ZoneTransient#getZoneCode()}
   *   <li>{@link ZoneTransient#getZoneName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ZoneTransient.<init>()",
    "String ZoneTransient.getCountryCode()",
    "String ZoneTransient.getZoneCode()",
    "String ZoneTransient.getZoneName()",
    "void ZoneTransient.setCountryCode(String)",
    "void ZoneTransient.setZoneCode(String)",
    "void ZoneTransient.setZoneName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ZoneTransient actualZoneTransient = new ZoneTransient();
    actualZoneTransient.setCountryCode("GB");
    actualZoneTransient.setZoneCode("Zone Code");
    actualZoneTransient.setZoneName("Zone Name");
    String actualCountryCode = actualZoneTransient.getCountryCode();
    String actualZoneCode = actualZoneTransient.getZoneCode();

    // Assert
    assertEquals("GB", actualCountryCode);
    assertEquals("Zone Code", actualZoneCode);
    assertEquals("Zone Name", actualZoneTransient.getZoneName());
  }
}
