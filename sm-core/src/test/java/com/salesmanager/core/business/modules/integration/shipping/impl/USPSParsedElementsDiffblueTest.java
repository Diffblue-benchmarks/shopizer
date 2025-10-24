package com.salesmanager.core.business.modules.integration.shipping.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.shipping.ShippingOption;
import java.math.BigDecimal;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class USPSParsedElementsDiffblueTest {
  /**
   * Test {@link USPSParsedElements#addOption(ShippingOption)}.
   *
   * <p>Method under test: {@link USPSParsedElements#addOption(ShippingOption)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void USPSParsedElements.addOption(ShippingOption)"})
  public void testAddOption() {
    // Arrange
    USPSParsedElements uspsParsedElements = new USPSParsedElements();

    ShippingOption option = new ShippingOption();
    option.setDescription("The characteristics of someone or something");
    option.setEstimatedNumberOfDays("42");
    option.setNote("Note");
    option.setOptionCode("Option Code");
    option.setOptionDeliveryDate("2020-03-01");
    option.setOptionId("42");
    option.setOptionName("Option Name");
    option.setOptionPrice(new BigDecimal("2.3"));
    option.setOptionPriceText("Option Price Text");
    option.setOptionShippingDate("2020-03-01");
    option.setShippingModuleCode("Shipping Module Code");
    option.setShippingQuoteOptionId(1L);

    // Act
    uspsParsedElements.addOption(option);

    // Assert
    List options = uspsParsedElements.getOptions();
    assertEquals(1, options.size());
    assertSame(option, options.get(0));
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link USPSParsedElements}
   *   <li>{@link USPSParsedElements#setError(String)}
   *   <li>{@link USPSParsedElements#setErrorCode(String)}
   *   <li>{@link USPSParsedElements#setStatusCode(String)}
   *   <li>{@link USPSParsedElements#setStatusMessage(String)}
   *   <li>{@link USPSParsedElements#getError()}
   *   <li>{@link USPSParsedElements#getErrorCode()}
   *   <li>{@link USPSParsedElements#getOptions()}
   *   <li>{@link USPSParsedElements#getStatusCode()}
   *   <li>{@link USPSParsedElements#getStatusMessage()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void USPSParsedElements.<init>()",
    "String USPSParsedElements.getError()",
    "String USPSParsedElements.getErrorCode()",
    "List USPSParsedElements.getOptions()",
    "String USPSParsedElements.getStatusCode()",
    "String USPSParsedElements.getStatusMessage()",
    "void USPSParsedElements.setError(String)",
    "void USPSParsedElements.setErrorCode(String)",
    "void USPSParsedElements.setStatusCode(String)",
    "void USPSParsedElements.setStatusMessage(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    USPSParsedElements actualUspsParsedElements = new USPSParsedElements();
    actualUspsParsedElements.setError("An error occurred");
    actualUspsParsedElements.setErrorCode("An error occurred");
    actualUspsParsedElements.setStatusCode("Status Code");
    actualUspsParsedElements.setStatusMessage("Status Message");
    String actualError = actualUspsParsedElements.getError();
    String actualErrorCode = actualUspsParsedElements.getErrorCode();
    List actualOptions = actualUspsParsedElements.getOptions();
    String actualStatusCode = actualUspsParsedElements.getStatusCode();

    // Assert
    assertEquals("An error occurred", actualError);
    assertEquals("An error occurred", actualErrorCode);
    assertEquals("Status Code", actualStatusCode);
    assertEquals("Status Message", actualUspsParsedElements.getStatusMessage());
    assertTrue(actualOptions.isEmpty());
  }
}
