package com.salesmanager.core.business.modules.integration.shipping.impl;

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

public class ShippingDistancePreProcessorImplDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ShippingDistancePreProcessorImpl#setAllowedZonesCodes(List)}
   *   <li>{@link ShippingDistancePreProcessorImpl#getAllowedZonesCodes()}
   *   <li>{@link ShippingDistancePreProcessorImpl#getModuleCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List ShippingDistancePreProcessorImpl.getAllowedZonesCodes()",
    "String ShippingDistancePreProcessorImpl.getModuleCode()",
    "void ShippingDistancePreProcessorImpl.setAllowedZonesCodes(List)"
  })
  public void testGettersAndSetters() {
    // Arrange
    ShippingDistancePreProcessorImpl shippingDistancePreProcessorImpl =
        new ShippingDistancePreProcessorImpl();
    ArrayList<String> allowedZonesCodes = new ArrayList<>();

    // Act
    shippingDistancePreProcessorImpl.setAllowedZonesCodes(allowedZonesCodes);
    List<String> actualAllowedZonesCodes = shippingDistancePreProcessorImpl.getAllowedZonesCodes();

    // Assert
    assertEquals("shippingDistanceModule", shippingDistancePreProcessorImpl.getModuleCode());
    assertTrue(actualAllowedZonesCodes.isEmpty());
    assertSame(allowedZonesCodes, actualAllowedZonesCodes);
  }
}
