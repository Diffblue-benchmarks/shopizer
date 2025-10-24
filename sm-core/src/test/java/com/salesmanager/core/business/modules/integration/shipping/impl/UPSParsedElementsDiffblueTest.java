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

public class UPSParsedElementsDiffblueTest {
  /**
   * Test {@link UPSParsedElements#addOption(ShippingOption)}.
   *
   * <p>Method under test: {@link UPSParsedElements#addOption(ShippingOption)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UPSParsedElements.addOption(ShippingOption)"})
  public void testAddOption() {
    // Arrange
    UPSParsedElements upsParsedElements = new UPSParsedElements();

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
    upsParsedElements.addOption(option);

    // Assert
    List<ShippingOption> options = upsParsedElements.getOptions();
    assertEquals(1, options.size());
    assertSame(option, options.get(0));
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link UPSParsedElements}
   *   <li>{@link UPSParsedElements#setError(String)}
   *   <li>{@link UPSParsedElements#setErrorCode(String)}
   *   <li>{@link UPSParsedElements#setStatusCode(String)}
   *   <li>{@link UPSParsedElements#setStatusMessage(String)}
   *   <li>{@link UPSParsedElements#getError()}
   *   <li>{@link UPSParsedElements#getErrorCode()}
   *   <li>{@link UPSParsedElements#getOptions()}
   *   <li>{@link UPSParsedElements#getStatusCode()}
   *   <li>{@link UPSParsedElements#getStatusMessage()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void UPSParsedElements.<init>()",
    "String UPSParsedElements.getError()",
    "String UPSParsedElements.getErrorCode()",
    "List UPSParsedElements.getOptions()",
    "String UPSParsedElements.getStatusCode()",
    "String UPSParsedElements.getStatusMessage()",
    "void UPSParsedElements.setError(String)",
    "void UPSParsedElements.setErrorCode(String)",
    "void UPSParsedElements.setStatusCode(String)",
    "void UPSParsedElements.setStatusMessage(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    UPSParsedElements actualUpsParsedElements = new UPSParsedElements();
    actualUpsParsedElements.setError("An error occurred");
    actualUpsParsedElements.setErrorCode("An error occurred");
    actualUpsParsedElements.setStatusCode("Status Code");
    actualUpsParsedElements.setStatusMessage("Status Message");
    String actualError = actualUpsParsedElements.getError();
    String actualErrorCode = actualUpsParsedElements.getErrorCode();
    List<ShippingOption> actualOptions = actualUpsParsedElements.getOptions();
    String actualStatusCode = actualUpsParsedElements.getStatusCode();

    // Assert
    assertEquals("An error occurred", actualError);
    assertEquals("An error occurred", actualErrorCode);
    assertEquals("Status Code", actualStatusCode);
    assertEquals("Status Message", actualUpsParsedElements.getStatusMessage());
    assertTrue(actualOptions.isEmpty());
  }
}
