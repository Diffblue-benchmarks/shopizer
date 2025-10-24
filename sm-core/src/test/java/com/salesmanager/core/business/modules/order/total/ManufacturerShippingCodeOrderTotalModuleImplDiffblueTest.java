package com.salesmanager.core.business.modules.order.total;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.catalog.pricing.PricingServiceImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ManufacturerShippingCodeOrderTotalModuleImplDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ManufacturerShippingCodeOrderTotalModuleImpl#setCode(String)}
   *   <li>{@link ManufacturerShippingCodeOrderTotalModuleImpl#setName(String)}
   *   <li>{@link ManufacturerShippingCodeOrderTotalModuleImpl#setPricingService(PricingService)}
   *   <li>{@link ManufacturerShippingCodeOrderTotalModuleImpl#getCode()}
   *   <li>{@link ManufacturerShippingCodeOrderTotalModuleImpl#getName()}
   *   <li>{@link ManufacturerShippingCodeOrderTotalModuleImpl#getPricingService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String ManufacturerShippingCodeOrderTotalModuleImpl.getCode()",
    "String ManufacturerShippingCodeOrderTotalModuleImpl.getName()",
    "PricingService ManufacturerShippingCodeOrderTotalModuleImpl.getPricingService()",
    "void ManufacturerShippingCodeOrderTotalModuleImpl.setCode(String)",
    "void ManufacturerShippingCodeOrderTotalModuleImpl.setName(String)",
    "void ManufacturerShippingCodeOrderTotalModuleImpl.setPricingService(PricingService)"
  })
  public void testGettersAndSetters() {
    // Arrange
    ManufacturerShippingCodeOrderTotalModuleImpl manufacturerShippingCodeOrderTotalModuleImpl =
        new ManufacturerShippingCodeOrderTotalModuleImpl();

    // Act
    manufacturerShippingCodeOrderTotalModuleImpl.setCode("Code");
    manufacturerShippingCodeOrderTotalModuleImpl.setName("Name");
    PricingServiceImpl pricingService = new PricingServiceImpl();
    manufacturerShippingCodeOrderTotalModuleImpl.setPricingService(pricingService);
    String actualCode = manufacturerShippingCodeOrderTotalModuleImpl.getCode();
    String actualName = manufacturerShippingCodeOrderTotalModuleImpl.getName();
    PricingService actualPricingService =
        manufacturerShippingCodeOrderTotalModuleImpl.getPricingService();

    // Assert
    assertTrue(actualPricingService instanceof PricingServiceImpl);
    assertEquals("Code", actualCode);
    assertEquals("Name", actualName);
    assertSame(pricingService, actualPricingService);
  }
}
