package com.salesmanager.core.business.modules.integration.shipping.impl;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class DecisionResponseDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link DecisionResponse}
   *   <li>{@link DecisionResponse#setCustomPrice(String)}
   *   <li>{@link DecisionResponse#setModuleName(String)}
   *   <li>{@link DecisionResponse#getCustomPrice()}
   *   <li>{@link DecisionResponse#getModuleName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void DecisionResponse.<init>()",
    "String DecisionResponse.getCustomPrice()",
    "String DecisionResponse.getModuleName()",
    "void DecisionResponse.setCustomPrice(String)",
    "void DecisionResponse.setModuleName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    DecisionResponse actualDecisionResponse = new DecisionResponse();
    actualDecisionResponse.setCustomPrice("Custom Price");
    actualDecisionResponse.setModuleName("Module Name");
    String actualCustomPrice = actualDecisionResponse.getCustomPrice();

    // Assert
    assertEquals("Custom Price", actualCustomPrice);
    assertEquals("Module Name", actualDecisionResponse.getModuleName());
  }
}
