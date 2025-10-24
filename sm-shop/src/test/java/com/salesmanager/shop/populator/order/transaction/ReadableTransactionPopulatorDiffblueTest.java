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

public class ReadableTransactionPopulatorDiffblueTest {
  /**
   * Test {@link ReadableTransactionPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableTransactionPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.transaction.ReadableTransaction ReadableTransactionPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadableTransactionPopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableTransactionPopulator}
   *   <li>{@link ReadableTransactionPopulator#setOrderService(OrderService)}
   *   <li>{@link ReadableTransactionPopulator#setPricingService(PricingService)}
   *   <li>{@link ReadableTransactionPopulator#getOrderService()}
   *   <li>{@link ReadableTransactionPopulator#getPricingService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableTransactionPopulator.<init>()",
    "OrderService ReadableTransactionPopulator.getOrderService()",
    "PricingService ReadableTransactionPopulator.getPricingService()",
    "void ReadableTransactionPopulator.setOrderService(OrderService)",
    "void ReadableTransactionPopulator.setPricingService(PricingService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableTransactionPopulator actualReadableTransactionPopulator =
        new ReadableTransactionPopulator();
    OrderServiceImpl orderService = new OrderServiceImpl(mock(OrderRepository.class));
    actualReadableTransactionPopulator.setOrderService(orderService);
    PricingServiceImpl pricingService = new PricingServiceImpl();
    actualReadableTransactionPopulator.setPricingService(pricingService);
    OrderService actualOrderService = actualReadableTransactionPopulator.getOrderService();
    PricingService actualPricingService = actualReadableTransactionPopulator.getPricingService();

    // Assert
    assertTrue(actualPricingService instanceof PricingServiceImpl);
    assertTrue(actualOrderService instanceof OrderServiceImpl);
    assertNull(actualReadableTransactionPopulator.getLocale());
    assertSame(pricingService, actualPricingService);
    assertSame(orderService, actualOrderService);
  }
}
