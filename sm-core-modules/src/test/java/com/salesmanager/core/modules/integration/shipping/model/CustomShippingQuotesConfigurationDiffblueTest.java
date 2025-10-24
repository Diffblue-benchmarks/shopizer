package com.salesmanager.core.modules.integration.shipping.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import ch.qos.logback.core.util.COWArrayList;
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
   *   <li>Given {@link CustomShippingQuotesConfiguration} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link CustomShippingQuotesConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesConfiguration.toJSONString()"})
  public void testToJSONString_givenCustomShippingQuotesConfiguration() {
    // Arrange, Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":false}",
        new CustomShippingQuotesConfiguration().toJSONString());
  }

  /**
   * Test {@link CustomShippingQuotesConfiguration#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link CustomShippingQuotesConfiguration} (default constructor) Regions is {@code
   *       null}.
   * </ul>
   *
   * <p>Method under test: {@link CustomShippingQuotesConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesConfiguration.toJSONString()"})
  public void testToJSONString_givenCustomShippingQuotesConfigurationRegionsIsNull() {
    // Arrange
    CustomShippingQuotesConfiguration customShippingQuotesConfiguration =
        new CustomShippingQuotesConfiguration();
    customShippingQuotesConfiguration.setRegions(null);

    // Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":false}",
        customShippingQuotesConfiguration.toJSONString());
  }

  /**
   * Test {@link CustomShippingQuotesConfiguration#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code
   *       {"moduleCode":"null","active":false,"regions":[{"customRegionName":"null"}]}}.
   * </ul>
   *
   * <p>Method under test: {@link CustomShippingQuotesConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesConfiguration.toJSONString()"})
  public void testToJSONString_thenReturnModuleCodeNullActiveFalseRegionsCustomRegionNameNull() {
    // Arrange
    CustomShippingQuotesRegion customShippingQuotesRegion = new CustomShippingQuotesRegion();
    customShippingQuotesRegion.setCountries(null);
    customShippingQuotesRegion.setQuoteItems(null);

    ArrayList<CustomShippingQuotesRegion> regions = new ArrayList<>();
    regions.add(customShippingQuotesRegion);

    CustomShippingQuotesConfiguration customShippingQuotesConfiguration =
        new CustomShippingQuotesConfiguration();
    customShippingQuotesConfiguration.setRegions(regions);

    // Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":false,\"regions\":[{\"customRegionName\":\"null\"}]}",
        customShippingQuotesConfiguration.toJSONString());
  }

  /**
   * Test {@link CustomShippingQuotesConfiguration#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code
   *       {"moduleCode":"null","active":false,"regions":[{"customRegionName":"null"},]}}.
   * </ul>
   *
   * <p>Method under test: {@link CustomShippingQuotesConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesConfiguration.toJSONString()"})
  public void testToJSONString_thenReturnModuleCodeNullActiveFalseRegionsCustomRegionNameNull2() {
    // Arrange
    ArrayList<CustomShippingQuotesRegion> customShippingQuotesRegionList = new ArrayList<>();
    customShippingQuotesRegionList.add(new CustomShippingQuotesRegion());
    COWArrayList<CustomShippingQuotesRegion> regions = mock(COWArrayList.class);
    when(regions.iterator()).thenReturn(customShippingQuotesRegionList.iterator());
    when(regions.size()).thenReturn(3);

    CustomShippingQuotesConfiguration customShippingQuotesConfiguration =
        new CustomShippingQuotesConfiguration();
    customShippingQuotesConfiguration.setRegions(regions);

    // Act
    String actualToJSONStringResult = customShippingQuotesConfiguration.toJSONString();

    // Assert
    verify(regions).iterator();
    verify(regions, atLeast(1)).size();
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":false,\"regions\":[{\"customRegionName\":\"null\"},]}",
        actualToJSONStringResult);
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
