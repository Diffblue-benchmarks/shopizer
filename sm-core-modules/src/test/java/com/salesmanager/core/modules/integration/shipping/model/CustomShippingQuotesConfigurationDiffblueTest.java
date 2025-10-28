package com.salesmanager.core.modules.integration.shipping.model;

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

public class CustomShippingQuotesConfigurationDiffblueTest {
  /**
   * Test {@link CustomShippingQuotesConfiguration#toJSONString()}.
   *
   * <ul>
   *   <li>Then return a string.
   * </ul>
   *
   * <p>Method under test: {@link CustomShippingQuotesConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesConfiguration.toJSONString()"})
  public void testToJSONString_thenReturnAString() {
    // Arrange
    ArrayList<String> countries = new ArrayList<>();
    countries.add("foo");

    ArrayList<CustomShippingQuoteWeightItem> quoteItems = new ArrayList<>();
    quoteItems.add(new CustomShippingQuoteWeightItem());

    CustomShippingQuotesRegion customShippingQuotesRegion = new CustomShippingQuotesRegion();
    customShippingQuotesRegion.setCountries(countries);
    customShippingQuotesRegion.setQuoteItems(quoteItems);

    ArrayList<CustomShippingQuotesRegion> regions = new ArrayList<>();
    regions.add(customShippingQuotesRegion);

    CustomShippingQuotesConfiguration customShippingQuotesConfiguration =
        new CustomShippingQuotesConfiguration();
    customShippingQuotesConfiguration.setRegions(regions);

    // Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":false,\"regions\":[{\"customRegionName\":\"null\",\"countries\":[\"foo\"],\"quoteItems"
            + "\":[{\"price\":null,\"maximumWeight\":0}]}]}",
        customShippingQuotesConfiguration.toJSONString());
  }

  /**
   * Test {@link CustomShippingQuotesConfiguration#toJSONString()}.
   *
   * <ul>
   *   <li>Then return a string.
   * </ul>
   *
   * <p>Method under test: {@link CustomShippingQuotesConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesConfiguration.toJSONString()"})
  public void testToJSONString_thenReturnAString2() {
    // Arrange
    ArrayList<String> countries = new ArrayList<>();
    countries.add("foo");

    ArrayList<CustomShippingQuoteWeightItem> quoteItems = new ArrayList<>();
    quoteItems.add(new CustomShippingQuoteWeightItem());

    CustomShippingQuotesRegion customShippingQuotesRegion = new CustomShippingQuotesRegion();
    customShippingQuotesRegion.setCountries(countries);
    customShippingQuotesRegion.setQuoteItems(quoteItems);

    ArrayList<CustomShippingQuotesRegion> regions = new ArrayList<>();
    regions.add(new CustomShippingQuotesRegion());
    regions.add(customShippingQuotesRegion);

    CustomShippingQuotesConfiguration customShippingQuotesConfiguration =
        new CustomShippingQuotesConfiguration();
    customShippingQuotesConfiguration.setRegions(regions);

    // Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":false,\"regions\":[{\"customRegionName\":\"null\"},{\"customRegionName\":\"null"
            + "\",\"countries\":[\"foo\"],\"quoteItems\":[{\"price\":null,\"maximumWeight\":0}]}]}",
        customShippingQuotesConfiguration.toJSONString());
  }

  /**
   * Test {@link CustomShippingQuotesConfiguration#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code {"moduleCode":"null","active":false}}.
   * </ul>
   *
   * <p>Method under test: {@link CustomShippingQuotesConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesConfiguration.toJSONString()"})
  public void testToJSONString_thenReturnModuleCodeNullActiveFalse() {
    // Arrange, Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":false}",
        new CustomShippingQuotesConfiguration().toJSONString());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CustomShippingQuotesConfiguration}
   *   <li>{@link CustomShippingQuotesConfiguration#setModuleCode(String)}
   *   <li>{@link CustomShippingQuotesConfiguration#setRegions(List)}
   *   <li>{@link CustomShippingQuotesConfiguration#getModuleCode()}
   *   <li>{@link CustomShippingQuotesConfiguration#getRegions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomShippingQuotesConfiguration.<init>()",
    "String CustomShippingQuotesConfiguration.getModuleCode()",
    "List CustomShippingQuotesConfiguration.getRegions()",
    "void CustomShippingQuotesConfiguration.setModuleCode(String)",
    "void CustomShippingQuotesConfiguration.setRegions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CustomShippingQuotesConfiguration actualCustomShippingQuotesConfiguration =
        new CustomShippingQuotesConfiguration();
    actualCustomShippingQuotesConfiguration.setModuleCode("Module Code");
    ArrayList<CustomShippingQuotesRegion> regions = new ArrayList<>();
    actualCustomShippingQuotesConfiguration.setRegions(regions);
    String actualModuleCode = actualCustomShippingQuotesConfiguration.getModuleCode();
    List<CustomShippingQuotesRegion> actualRegions =
        actualCustomShippingQuotesConfiguration.getRegions();

    // Assert
    assertEquals("Module Code", actualModuleCode);
    assertNull(actualCustomShippingQuotesConfiguration.getEnvironment());
    assertFalse(actualCustomShippingQuotesConfiguration.isActive());
    assertFalse(actualCustomShippingQuotesConfiguration.isDefaultSelected());
    assertTrue(actualRegions.isEmpty());
    assertTrue(actualCustomShippingQuotesConfiguration.getIntegrationKeys().isEmpty());
    assertTrue(actualCustomShippingQuotesConfiguration.getIntegrationOptions().isEmpty());
    assertSame(regions, actualRegions);
  }
}
