package com.salesmanager.shop.model.references;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableZoneDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableZone}
   *   <li>{@link ReadableZone#setName(String)}
   *   <li>{@link ReadableZone#getName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableZone.<init>()",
    "String ReadableZone.getName()",
    "void ReadableZone.setName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableZone actualReadableZone = new ReadableZone();
    actualReadableZone.setName("Name");

    // Assert
    assertEquals("Name", actualReadableZone.getName());
    assertNull(actualReadableZone.getCode());
    assertNull(actualReadableZone.getCountryCode());
    assertEquals(0L, actualReadableZone.getId().longValue());
  }
}
