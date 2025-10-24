package com.salesmanager.shop.model.references;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ZoneEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ZoneEntity}
   *   <li>{@link ZoneEntity#setCode(String)}
   *   <li>{@link ZoneEntity#setCountryCode(String)}
   *   <li>{@link ZoneEntity#getCode()}
   *   <li>{@link ZoneEntity#getCountryCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ZoneEntity.<init>()",
    "String ZoneEntity.getCode()",
    "String ZoneEntity.getCountryCode()",
    "void ZoneEntity.setCode(String)",
    "void ZoneEntity.setCountryCode(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ZoneEntity actualZoneEntity = new ZoneEntity();
    actualZoneEntity.setCode("Code");
    actualZoneEntity.setCountryCode("GB");
    String actualCode = actualZoneEntity.getCode();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("GB", actualZoneEntity.getCountryCode());
    assertEquals(0L, actualZoneEntity.getId().longValue());
  }
}
