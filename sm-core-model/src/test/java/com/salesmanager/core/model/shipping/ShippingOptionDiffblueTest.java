package com.salesmanager.core.model.shipping;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.math.BigDecimal;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShippingOptionDiffblueTest {
  /**
   * Test {@link ShippingOption#getOptionPrice()}.
   *
   * <ul>
   *   <li>Given {@link ShippingOption} (default constructor) OptionPriceText is empty string.
   * </ul>
   *
   * <p>Method under test: {@link ShippingOption#getOptionPrice()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"BigDecimal ShippingOption.getOptionPrice()"})
  public void testGetOptionPrice_givenShippingOptionOptionPriceTextIsEmptyString() {
    // Arrange
    ShippingOption shippingOption = new ShippingOption();
    shippingOption.setDescription("The characteristics of someone or something");
    shippingOption.setEstimatedNumberOfDays("42");
    shippingOption.setNote("Note");
    shippingOption.setOptionCode("Option Code");
    shippingOption.setOptionDeliveryDate("2020-03-01");
    shippingOption.setOptionId("42");
    shippingOption.setOptionName("Option Name");
    shippingOption.setOptionShippingDate("2020-03-01");
    shippingOption.setShippingModuleCode("Shipping Module Code");
    shippingOption.setShippingQuoteOptionId(1L);
    shippingOption.setOptionPrice(null);
    shippingOption.setOptionPriceText("");

    // Act and Assert
    assertNull(shippingOption.getOptionPrice());
  }

  /**
   * Test {@link ShippingOption#getOptionPrice()}.
   *
   * <ul>
   *   <li>Given {@link ShippingOption} (default constructor) OptionPriceText is {@code foo}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingOption#getOptionPrice()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"BigDecimal ShippingOption.getOptionPrice()"})
  public void testGetOptionPrice_givenShippingOptionOptionPriceTextIsFoo_thenReturnNull() {
    // Arrange
    ShippingOption shippingOption = new ShippingOption();
    shippingOption.setDescription("The characteristics of someone or something");
    shippingOption.setEstimatedNumberOfDays("42");
    shippingOption.setNote("Note");
    shippingOption.setOptionCode("Option Code");
    shippingOption.setOptionDeliveryDate("2020-03-01");
    shippingOption.setOptionId("42");
    shippingOption.setOptionName("Option Name");
    shippingOption.setOptionShippingDate("2020-03-01");
    shippingOption.setShippingModuleCode("Shipping Module Code");
    shippingOption.setShippingQuoteOptionId(1L);
    shippingOption.setOptionPrice(null);
    shippingOption.setOptionPriceText("foo");

    // Act and Assert
    assertNull(shippingOption.getOptionPrice());
  }

  /**
   * Test {@link ShippingOption#getOptionPrice()}.
   *
   * <ul>
   *   <li>Given {@link ShippingOption} (default constructor) OptionPriceText is space.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingOption#getOptionPrice()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"BigDecimal ShippingOption.getOptionPrice()"})
  public void testGetOptionPrice_givenShippingOptionOptionPriceTextIsSpace_thenReturnNull() {
    // Arrange
    ShippingOption shippingOption = new ShippingOption();
    shippingOption.setDescription("The characteristics of someone or something");
    shippingOption.setEstimatedNumberOfDays("42");
    shippingOption.setNote("Note");
    shippingOption.setOptionCode("Option Code");
    shippingOption.setOptionDeliveryDate("2020-03-01");
    shippingOption.setOptionId("42");
    shippingOption.setOptionName("Option Name");
    shippingOption.setOptionShippingDate("2020-03-01");
    shippingOption.setShippingModuleCode("Shipping Module Code");
    shippingOption.setShippingQuoteOptionId(1L);
    shippingOption.setOptionPrice(null);
    shippingOption.setOptionPriceText(" ");

    // Act and Assert
    assertNull(shippingOption.getOptionPrice());
  }

  /**
   * Test {@link ShippingOption#getOptionPrice()}.
   *
   * <ul>
   *   <li>Given {@link ShippingOption} (default constructor).
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingOption#getOptionPrice()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"BigDecimal ShippingOption.getOptionPrice()"})
  public void testGetOptionPrice_givenShippingOption_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(new ShippingOption().getOptionPrice());
  }

  /**
   * Test {@link ShippingOption#getOptionPrice()}.
   *
   * <ul>
   *   <li>Then return {@link BigDecimal#BigDecimal(String)} with {@code 2.3}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingOption#getOptionPrice()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"BigDecimal ShippingOption.getOptionPrice()"})
  public void testGetOptionPrice_thenReturnBigDecimalWith23() {
    // Arrange
    ShippingOption shippingOption = new ShippingOption();
    shippingOption.setDescription("The characteristics of someone or something");
    shippingOption.setEstimatedNumberOfDays("42");
    shippingOption.setNote("Note");
    shippingOption.setOptionCode("Option Code");
    shippingOption.setOptionDeliveryDate("2020-03-01");
    shippingOption.setOptionId("42");
    shippingOption.setOptionName("Option Name");
    shippingOption.setOptionShippingDate("2020-03-01");
    shippingOption.setShippingModuleCode("Shipping Module Code");
    shippingOption.setShippingQuoteOptionId(1L);
    shippingOption.setOptionPrice(new BigDecimal("2.3"));
    shippingOption.setOptionPriceText(" ");

    // Act
    BigDecimal actualOptionPrice = shippingOption.getOptionPrice();

    // Assert
    assertEquals(new BigDecimal("2.3"), actualOptionPrice);
  }

  /**
   * Test {@link ShippingOption#getOptionPrice()}.
   *
   * <ul>
   *   <li>Then return {@link BigDecimal#BigDecimal(String)} with {@code 42}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingOption#getOptionPrice()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"BigDecimal ShippingOption.getOptionPrice()"})
  public void testGetOptionPrice_thenReturnBigDecimalWith42() {
    // Arrange
    ShippingOption shippingOption = new ShippingOption();
    shippingOption.setDescription("The characteristics of someone or something");
    shippingOption.setEstimatedNumberOfDays("42");
    shippingOption.setNote("Note");
    shippingOption.setOptionCode("Option Code");
    shippingOption.setOptionDeliveryDate("2020-03-01");
    shippingOption.setOptionId("42");
    shippingOption.setOptionName("Option Name");
    shippingOption.setOptionShippingDate("2020-03-01");
    shippingOption.setShippingModuleCode("Shipping Module Code");
    shippingOption.setShippingQuoteOptionId(1L);
    shippingOption.setOptionPrice(null);
    shippingOption.setOptionPriceText("42");

    // Act
    BigDecimal actualOptionPrice = shippingOption.getOptionPrice();

    // Assert
    assertEquals(new BigDecimal("42"), actualOptionPrice);
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ShippingOption}
   *   <li>{@link ShippingOption#setDescription(String)}
   *   <li>{@link ShippingOption#setEstimatedNumberOfDays(String)}
   *   <li>{@link ShippingOption#setNote(String)}
   *   <li>{@link ShippingOption#setOptionCode(String)}
   *   <li>{@link ShippingOption#setOptionDeliveryDate(String)}
   *   <li>{@link ShippingOption#setOptionId(String)}
   *   <li>{@link ShippingOption#setOptionName(String)}
   *   <li>{@link ShippingOption#setOptionPrice(BigDecimal)}
   *   <li>{@link ShippingOption#setOptionPriceText(String)}
   *   <li>{@link ShippingOption#setOptionShippingDate(String)}
   *   <li>{@link ShippingOption#setShippingModuleCode(String)}
   *   <li>{@link ShippingOption#setShippingQuoteOptionId(Long)}
   *   <li>{@link ShippingOption#getDescription()}
   *   <li>{@link ShippingOption#getEstimatedNumberOfDays()}
   *   <li>{@link ShippingOption#getNote()}
   *   <li>{@link ShippingOption#getOptionCode()}
   *   <li>{@link ShippingOption#getOptionDeliveryDate()}
   *   <li>{@link ShippingOption#getOptionId()}
   *   <li>{@link ShippingOption#getOptionName()}
   *   <li>{@link ShippingOption#getOptionPriceText()}
   *   <li>{@link ShippingOption#getOptionShippingDate()}
   *   <li>{@link ShippingOption#getShippingModuleCode()}
   *   <li>{@link ShippingOption#getShippingQuoteOptionId()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingOption.<init>()",
    "String ShippingOption.getDescription()",
    "String ShippingOption.getEstimatedNumberOfDays()",
    "String ShippingOption.getNote()",
    "String ShippingOption.getOptionCode()",
    "String ShippingOption.getOptionDeliveryDate()",
    "String ShippingOption.getOptionId()",
    "String ShippingOption.getOptionName()",
    "String ShippingOption.getOptionPriceText()",
    "String ShippingOption.getOptionShippingDate()",
    "String ShippingOption.getShippingModuleCode()",
    "Long ShippingOption.getShippingQuoteOptionId()",
    "void ShippingOption.setDescription(String)",
    "void ShippingOption.setEstimatedNumberOfDays(String)",
    "void ShippingOption.setNote(String)",
    "void ShippingOption.setOptionCode(String)",
    "void ShippingOption.setOptionDeliveryDate(String)",
    "void ShippingOption.setOptionId(String)",
    "void ShippingOption.setOptionName(String)",
    "void ShippingOption.setOptionPrice(BigDecimal)",
    "void ShippingOption.setOptionPriceText(String)",
    "void ShippingOption.setOptionShippingDate(String)",
    "void ShippingOption.setShippingModuleCode(String)",
    "void ShippingOption.setShippingQuoteOptionId(Long)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ShippingOption actualShippingOption = new ShippingOption();
    actualShippingOption.setDescription("The characteristics of someone or something");
    actualShippingOption.setEstimatedNumberOfDays("42");
    actualShippingOption.setNote("Note");
    actualShippingOption.setOptionCode("Option Code");
    actualShippingOption.setOptionDeliveryDate("2020-03-01");
    actualShippingOption.setOptionId("42");
    actualShippingOption.setOptionName("Option Name");
    actualShippingOption.setOptionPrice(new BigDecimal("2.3"));
    actualShippingOption.setOptionPriceText("Option Price Text");
    actualShippingOption.setOptionShippingDate("2020-03-01");
    actualShippingOption.setShippingModuleCode("Shipping Module Code");
    actualShippingOption.setShippingQuoteOptionId(1L);
    String actualDescription = actualShippingOption.getDescription();
    String actualEstimatedNumberOfDays = actualShippingOption.getEstimatedNumberOfDays();
    String actualNote = actualShippingOption.getNote();
    String actualOptionCode = actualShippingOption.getOptionCode();
    String actualOptionDeliveryDate = actualShippingOption.getOptionDeliveryDate();
    String actualOptionId = actualShippingOption.getOptionId();
    String actualOptionName = actualShippingOption.getOptionName();
    String actualOptionPriceText = actualShippingOption.getOptionPriceText();
    String actualOptionShippingDate = actualShippingOption.getOptionShippingDate();
    String actualShippingModuleCode = actualShippingOption.getShippingModuleCode();

    // Assert
    assertEquals("2020-03-01", actualOptionDeliveryDate);
    assertEquals("2020-03-01", actualOptionShippingDate);
    assertEquals("42", actualEstimatedNumberOfDays);
    assertEquals("42", actualOptionId);
    assertEquals("Note", actualNote);
    assertEquals("Option Code", actualOptionCode);
    assertEquals("Option Name", actualOptionName);
    assertEquals("Option Price Text", actualOptionPriceText);
    assertEquals("Shipping Module Code", actualShippingModuleCode);
    assertEquals("The characteristics of someone or something", actualDescription);
    assertEquals(1L, actualShippingOption.getShippingQuoteOptionId().longValue());
  }
}
