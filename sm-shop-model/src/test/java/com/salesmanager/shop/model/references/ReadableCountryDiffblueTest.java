package com.salesmanager.shop.model.references;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCountryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCountry}
   *   <li>{@link ReadableCountry#setName(String)}
   *   <li>{@link ReadableCountry#setZones(List)}
   *   <li>{@link ReadableCountry#getName()}
   *   <li>{@link ReadableCountry#getZones()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCountry.<init>()",
    "String ReadableCountry.getName()",
    "List ReadableCountry.getZones()",
    "void ReadableCountry.setName(String)",
    "void ReadableCountry.setZones(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCountry actualReadableCountry = new ReadableCountry();
    actualReadableCountry.setName("Name");
    ArrayList<ReadableZone> zones = new ArrayList<>();
    actualReadableCountry.setZones(zones);
    String actualName = actualReadableCountry.getName();
    List<ReadableZone> actualZones = actualReadableCountry.getZones();

    // Assert
    assertEquals("Name", actualName);
    assertNull(actualReadableCountry.getCode());
    assertEquals(0L, actualReadableCountry.getId().longValue());
    assertFalse(actualReadableCountry.isSupported());
    assertTrue(actualZones.isEmpty());
    assertSame(zones, actualZones);
  }
}
