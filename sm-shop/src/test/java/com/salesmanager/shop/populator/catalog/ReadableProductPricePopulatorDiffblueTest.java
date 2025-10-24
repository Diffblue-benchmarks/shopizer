package com.salesmanager.shop.populator.catalog;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.catalog.pricing.PricingServiceImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductPricePopulatorDiffblueTest {
  /**
   * Test {@link ReadableProductPricePopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableProductPricePopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.catalog.product.ReadableProductPrice ReadableProductPricePopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadableProductPricePopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductPricePopulator}
   *   <li>{@link ReadableProductPricePopulator#setPricingService(PricingService)}
   *   <li>{@link ReadableProductPricePopulator#getPricingService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductPricePopulator.<init>()",
    "PricingService ReadableProductPricePopulator.getPricingService()",
    "void ReadableProductPricePopulator.setPricingService(PricingService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductPricePopulator actualReadableProductPricePopulator =
        new ReadableProductPricePopulator();
    PricingServiceImpl pricingService = new PricingServiceImpl();
    actualReadableProductPricePopulator.setPricingService(pricingService);
    PricingService actualPricingService = actualReadableProductPricePopulator.getPricingService();

    // Assert
    assertTrue(actualPricingService instanceof PricingServiceImpl);
    assertNull(actualReadableProductPricePopulator.getLocale());
    assertSame(pricingService, actualPricingService);
  }
}
