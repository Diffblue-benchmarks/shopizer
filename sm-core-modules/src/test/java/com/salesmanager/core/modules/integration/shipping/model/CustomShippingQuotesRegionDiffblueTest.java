package com.salesmanager.core.modules.integration.shipping.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import ch.qos.logback.core.util.COWArrayList;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomShippingQuotesRegionDiffblueTest {
  /**
   * Test {@link CustomShippingQuotesRegion#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link ArrayList#ArrayList()} add {@code foo}.
   *   <li>Then return {@code {"customRegionName":"null","countries":["foo"]}}.
   * </ul>
   *
   * <p>Method under test: {@link CustomShippingQuotesRegion#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesRegion.toJSONString()"})
  public void testToJSONString_givenArrayListAddFoo_thenReturnCustomRegionNameNullCountriesFoo() {
    // Arrange
    ArrayList<String> countries = new ArrayList<>();
    countries.add("foo");

    CustomShippingQuotesRegion customShippingQuotesRegion = new CustomShippingQuotesRegion();
    customShippingQuotesRegion.setCountries(countries);
    customShippingQuotesRegion.setQuoteItems(null);

    // Act and Assert
    assertEquals(
        "{\"customRegionName\":\"null\",\"countries\":[\"foo\"]}",
        customShippingQuotesRegion.toJSONString());
  }

  /**
   * Test {@link CustomShippingQuotesRegion#toJSONString()}.
   * <ul>
   *   <li>Given {@link ArrayList#ArrayList()} add {@code {}.</li>
   *   <li>Then calls {@link COWArrayList#size()}.</li>
   * </ul>
   * <p>
   * Method under test: {@link CustomShippingQuotesRegion#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesRegion.toJSONString()"})
  public void testToJSONString_givenArrayListAddLeftCurlyBracket_thenCallsSize() {
    // Arrange
    ArrayList<String> stringList = new ArrayList<>();
    stringList.add("{");
    Iterator<String> iteratorResult = stringList.iterator();
    COWArrayList<String> countries = mock(COWArrayList.class);
    when(countries.size()).thenReturn(3);
    when(countries.iterator()).thenReturn(iteratorResult);

    ArrayList<CustomShippingQuoteWeightItem> quoteItems = new ArrayList<>();
    quoteItems.add(new CustomShippingQuoteWeightItem());
    quoteItems.add(new CustomShippingQuoteWeightItem());

    CustomShippingQuotesRegion customShippingQuotesRegion = new CustomShippingQuotesRegion();
    customShippingQuotesRegion.setCustomRegionName("{");
    customShippingQuotesRegion.setCountries(countries);
    customShippingQuotesRegion.setQuoteItems(quoteItems);

    // Act
    String actualToJSONStringResult = customShippingQuotesRegion.toJSONString();

    // Assert
    verify(countries).iterator();
    verify(countries).size();
    assertEquals(
        "{\"customRegionName\":\"{\",\"countries\":[\"{\",],\"quoteItems\":[{\"price\":null,\"maximumWeight\":0},{\"price\""
            + ":null,\"maximumWeight\":0}]}",
        actualToJSONStringResult);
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
    COWArrayList<String> countries = mock(COWArrayList.class);

    ArrayList<String> stringList = new ArrayList<>();
    when(countries.iterator()).thenReturn(stringList.iterator());

    ArrayList<CustomShippingQuoteWeightItem> quoteItems = new ArrayList<>();
    quoteItems.add(new CustomShippingQuoteWeightItem());
    quoteItems.add(new CustomShippingQuoteWeightItem());

    CustomShippingQuotesRegion customShippingQuotesRegion = new CustomShippingQuotesRegion();
    customShippingQuotesRegion.setCustomRegionName("{");
    customShippingQuotesRegion.setCountries(countries);
    customShippingQuotesRegion.setQuoteItems(quoteItems);

    // Act
    String actualToJSONStringResult = customShippingQuotesRegion.toJSONString();

    // Assert
    verify(countries).iterator();
    assertEquals(
        "{\"customRegionName\":\"{\",\"countries\":[],\"quoteItems\":[{\"price\":null,\"maximumWeight\":0},{\"price\":null,"
            + "\"maximumWeight\":0}]}",
        actualToJSONStringResult);
  }

  /**
   * Test {@link CustomShippingQuotesRegion#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code {"customRegionName":"null","countries":[]}}.
   * </ul>
   *
   * <p>Method under test: {@link CustomShippingQuotesRegion#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesRegion.toJSONString()"})
  public void testToJSONString_thenReturnCustomRegionNameNullCountries() {
    // Arrange
    CustomShippingQuotesRegion customShippingQuotesRegion = new CustomShippingQuotesRegion();
    customShippingQuotesRegion.setCountries(new ArrayList<>());
    customShippingQuotesRegion.setQuoteItems(null);

    // Act and Assert
    assertEquals(
        "{\"customRegionName\":\"null\",\"countries\":[]}",
        customShippingQuotesRegion.toJSONString());
  }

  /**
   * Test {@link CustomShippingQuotesRegion#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code {"customRegionName":"null","quoteItems":[]}}.
   * </ul>
   *
   * <p>Method under test: {@link CustomShippingQuotesRegion#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesRegion.toJSONString()"})
  public void testToJSONString_thenReturnCustomRegionNameNullQuoteItems() {
    // Arrange
    CustomShippingQuotesRegion customShippingQuotesRegion = new CustomShippingQuotesRegion();
    customShippingQuotesRegion.setCountries(null);
    customShippingQuotesRegion.setQuoteItems(new ArrayList<>());

    // Act and Assert
    assertEquals(
        "{\"customRegionName\":\"null\",\"quoteItems\":[]}",
        customShippingQuotesRegion.toJSONString());
  }

  /**
   * Test {@link CustomShippingQuotesRegion#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code
   *       {"customRegionName":"null","quoteItems":[{"price":null,"maximumWeight":0}]}}.
   * </ul>
   *
   * <p>Method under test: {@link CustomShippingQuotesRegion#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomShippingQuotesRegion.toJSONString()"})
  public void testToJSONString_thenReturnCustomRegionNameNullQuoteItemsPriceNullMaximumWeight0() {
    // Arrange
    ArrayList<CustomShippingQuoteWeightItem> quoteItems = new ArrayList<>();
    quoteItems.add(new CustomShippingQuoteWeightItem());

    CustomShippingQuotesRegion customShippingQuotesRegion = new CustomShippingQuotesRegion();
    customShippingQuotesRegion.setCountries(null);
    customShippingQuotesRegion.setQuoteItems(quoteItems);

    // Act and Assert
    assertEquals(
        "{\"customRegionName\":\"null\",\"quoteItems\":[{\"price\":null,\"maximumWeight\":0}]}",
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
