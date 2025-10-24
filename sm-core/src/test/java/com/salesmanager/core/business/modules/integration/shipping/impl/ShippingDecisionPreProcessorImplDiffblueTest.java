package com.salesmanager.core.business.modules.integration.shipping.impl;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShippingDecisionPreProcessorImplDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ShippingDecisionPreProcessorImpl}
   *   <li>{@link ShippingDecisionPreProcessorImpl#getModuleCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingDecisionPreProcessorImpl.<init>()",
    "java.lang.String ShippingDecisionPreProcessorImpl.getModuleCode()"
  })
  public void testGettersAndSetters() {
    // Arrange, Act and Assert
    assertEquals("shippingDecisionModule", new ShippingDecisionPreProcessorImpl().getModuleCode());
  }
}
