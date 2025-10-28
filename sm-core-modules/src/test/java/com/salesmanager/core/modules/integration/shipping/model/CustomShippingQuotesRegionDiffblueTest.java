package com.salesmanager.core.modules.integration.shipping.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomShippingQuotesRegionDiffblueTest {
  /**
   * Test {@link CustomShippingQuotesRegion#toJSONString()}.
   *
   * <p>Method under test: {@link CustomShippingQuotesRegion#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesRegion.toJSONString()"})
  public void testToJSONString() {
    // Arrange
    ArrayList<String> countries = new ArrayList<>();
    countries.add("foo");

    ArrayList<CustomShippingQuoteWeightItem> quoteItems = new ArrayList<>();
    quoteItems.add(new CustomShippingQuoteWeightItem());

    CustomShippingQuotesRegion customShippingQuotesRegion = new CustomShippingQuotesRegion();
    customShippingQuotesRegion.setCountries(countries);
    customShippingQuotesRegion.setQuoteItems(quoteItems);

    // Act and Assert
    assertEquals(
        "{\"customRegionName\":\"null\",\"countries\":[\"foo\"],\"quoteItems\":[{\"price\":null,\"maximumWeight\":0}]}",
        customShippingQuotesRegion.toJSONString());
  }

  /**
   * Test {@link CustomShippingQuotesRegion#toJSONString()}.
   *
   * <p>Method under test: {@link CustomShippingQuotesRegion#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesRegion.toJSONString()"})
  public void testToJSONString2() {
    // Arrange
    ArrayList<String> countries = new ArrayList<>();
    countries.add("{");
    countries.add("foo");

    ArrayList<CustomShippingQuoteWeightItem> quoteItems = new ArrayList<>();
    quoteItems.add(new CustomShippingQuoteWeightItem());

    CustomShippingQuotesRegion customShippingQuotesRegion = new CustomShippingQuotesRegion();
    customShippingQuotesRegion.setCountries(countries);
    customShippingQuotesRegion.setQuoteItems(quoteItems);

    // Act and Assert
    assertEquals(
        "{\"customRegionName\":\"null\",\"countries\":[\"{\",\"foo\"],\"quoteItems\":[{\"price\":null,\"maximumWeight\":0}]}",
        customShippingQuotesRegion.toJSONString());
  }

  /**
   * Test {@link CustomShippingQuotesRegion#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link CustomShippingQuotesRegion} (default constructor).
   *   <li>Then return {@code {"customRegionName":"null"}}.
   * </ul>
   *
   * <p>Method under test: {@link CustomShippingQuotesRegion#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesRegion.toJSONString()"})
  public void testToJSONString_givenCustomShippingQuotesRegion_thenReturnCustomRegionNameNull() {
    // Arrange, Act and Assert
    assertEquals(
        "{\"customRegionName\":\"null\"}", new CustomShippingQuotesRegion().toJSONString());
  }

  /**
   * Test {@link CustomShippingQuotesRegion#toJSONString()}.
   *
   * <ul>
   *   <li>Then return a string.
   * </ul>
   *
   * <p>Method under test: {@link CustomShippingQuotesRegion#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesRegion.toJSONString()"})
  public void testToJSONString_thenReturnAString() {
    // Arrange
    ArrayList<String> countries = new ArrayList<>();
    countries.add("foo");

    ArrayList<CustomShippingQuoteWeightItem> quoteItems = new ArrayList<>();
    quoteItems.add(new CustomShippingQuoteWeightItem());
    quoteItems.add(new CustomShippingQuoteWeightItem());

    CustomShippingQuotesRegion customShippingQuotesRegion = new CustomShippingQuotesRegion();
    customShippingQuotesRegion.setCountries(countries);
    customShippingQuotesRegion.setQuoteItems(quoteItems);

    // Act and Assert
    assertEquals(
        "{\"customRegionName\":\"null\",\"countries\":[\"foo\"],\"quoteItems\":[{\"price\":null,\"maximumWeight\":0},{\"price"
            + "\":null,\"maximumWeight\":0}]}",
        customShippingQuotesRegion.toJSONString());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CustomShippingQuotesRegion}
   *   <li>{@link CustomShippingQuotesRegion#setCountries(List)}
   *   <li>{@link CustomShippingQuotesRegion#setCustomRegionName(String)}
   *   <li>{@link CustomShippingQuotesRegion#setQuoteItems(List)}
   *   <li>{@link CustomShippingQuotesRegion#getCountries()}
   *   <li>{@link CustomShippingQuotesRegion#getCustomRegionName()}
   *   <li>{@link CustomShippingQuotesRegion#getQuoteItems()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomShippingQuotesRegion.<init>()",
    "List CustomShippingQuotesRegion.getCountries()",
    "String CustomShippingQuotesRegion.getCustomRegionName()",
    "List CustomShippingQuotesRegion.getQuoteItems()",
    "void CustomShippingQuotesRegion.setCountries(List)",
    "void CustomShippingQuotesRegion.setCustomRegionName(String)",
    "void CustomShippingQuotesRegion.setQuoteItems(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CustomShippingQuotesRegion actualCustomShippingQuotesRegion = new CustomShippingQuotesRegion();
    ArrayList<String> countries = new ArrayList<>();
    actualCustomShippingQuotesRegion.setCountries(countries);
    actualCustomShippingQuotesRegion.setCustomRegionName("us-east-2");
    ArrayList<CustomShippingQuoteWeightItem> quoteItems = new ArrayList<>();
    actualCustomShippingQuotesRegion.setQuoteItems(quoteItems);
    List<String> actualCountries = actualCustomShippingQuotesRegion.getCountries();
    String actualCustomRegionName = actualCustomShippingQuotesRegion.getCustomRegionName();
    List<CustomShippingQuoteWeightItem> actualQuoteItems =
        actualCustomShippingQuotesRegion.getQuoteItems();

    // Assert
    assertEquals("us-east-2", actualCustomRegionName);
    assertTrue(actualCountries.isEmpty());
    assertTrue(actualQuoteItems.isEmpty());
    assertSame(countries, actualCountries);
    assertSame(quoteItems, actualQuoteItems);
  }
}
