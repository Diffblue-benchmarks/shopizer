package com.salesmanager.shop.model.references;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CountryEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CountryEntity}
   *   <li>{@link CountryEntity#setCode(String)}
   *   <li>{@link CountryEntity#setSupported(boolean)}
   *   <li>{@link CountryEntity#getCode()}
   *   <li>{@link CountryEntity#isSupported()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CountryEntity.<init>()",
    "String CountryEntity.getCode()",
    "boolean CountryEntity.isSupported()",
    "void CountryEntity.setCode(String)",
    "void CountryEntity.setSupported(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CountryEntity actualCountryEntity = new CountryEntity();
    actualCountryEntity.setCode("Code");
    actualCountryEntity.setSupported(true);
    String actualCode = actualCountryEntity.getCode();
    boolean actualIsSupportedResult = actualCountryEntity.isSupported();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals(0L, actualCountryEntity.getId().longValue());
    assertTrue(actualIsSupportedResult);
  }
}
