package com.salesmanager.shop.populator.order.transaction;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.order.OrderRepository;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.catalog.pricing.PricingServiceImpl;
import com.salesmanager.core.business.services.order.OrderService;
import com.salesmanager.core.business.services.order.OrderServiceImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableTransactionPopulatorDiffblueTest {
  /**
   * Test {@link PersistableTransactionPopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistableTransactionPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.payments.Transaction PersistableTransactionPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new PersistableTransactionPopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableTransactionPopulator}
   *   <li>{@link PersistableTransactionPopulator#setOrderService(OrderService)}
   *   <li>{@link PersistableTransactionPopulator#setPricingService(PricingService)}
   *   <li>{@link PersistableTransactionPopulator#getOrderService()}
   *   <li>{@link PersistableTransactionPopulator#getPricingService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableTransactionPopulator.<init>()",
    "OrderService PersistableTransactionPopulator.getOrderService()",
    "PricingService PersistableTransactionPopulator.getPricingService()",
    "void PersistableTransactionPopulator.setOrderService(OrderService)",
    "void PersistableTransactionPopulator.setPricingService(PricingService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableTransactionPopulator actualPersistableTransactionPopulator =
        new PersistableTransactionPopulator();
    OrderServiceImpl orderService = new OrderServiceImpl(mock(OrderRepository.class));
    actualPersistableTransactionPopulator.setOrderService(orderService);
    PricingServiceImpl pricingService = new PricingServiceImpl();
    actualPersistableTransactionPopulator.setPricingService(pricingService);
    OrderService actualOrderService = actualPersistableTransactionPopulator.getOrderService();
    PricingService actualPricingService = actualPersistableTransactionPopulator.getPricingService();

    // Assert
    assertTrue(actualPricingService instanceof PricingServiceImpl);
    assertTrue(actualOrderService instanceof OrderServiceImpl);
    assertNull(actualPersistableTransactionPopulator.getLocale());
    assertSame(pricingService, actualPricingService);
    assertSame(orderService, actualOrderService);
  }
}
