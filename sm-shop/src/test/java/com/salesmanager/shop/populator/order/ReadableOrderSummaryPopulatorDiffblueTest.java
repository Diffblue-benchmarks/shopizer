package com.salesmanager.shop.populator.order;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.catalog.pricing.PricingServiceImpl;
import com.salesmanager.shop.utils.LabelUtils;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.beans.BeansException;
import org.springframework.boot.web.reactive.context.AnnotationConfigReactiveWebApplicationContext;

public class ReadableOrderSummaryPopulatorDiffblueTest {
  /**
   * Test {@link ReadableOrderSummaryPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableOrderSummaryPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.ReadableOrderTotalSummary ReadableOrderSummaryPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadableOrderSummaryPopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableOrderSummaryPopulator}
   *   <li>{@link ReadableOrderSummaryPopulator#setMessages(LabelUtils)}
   *   <li>{@link ReadableOrderSummaryPopulator#setPricingService(PricingService)}
   *   <li>{@link ReadableOrderSummaryPopulator#getMessages()}
   *   <li>{@link ReadableOrderSummaryPopulator#getPricingService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableOrderSummaryPopulator.<init>()",
    "LabelUtils ReadableOrderSummaryPopulator.getMessages()",
    "PricingService ReadableOrderSummaryPopulator.getPricingService()",
    "void ReadableOrderSummaryPopulator.setMessages(LabelUtils)",
    "void ReadableOrderSummaryPopulator.setPricingService(PricingService)"
  })
  public void testGettersAndSetters() throws BeansException {
    // Arrange and Act
    ReadableOrderSummaryPopulator actualReadableOrderSummaryPopulator =
        new ReadableOrderSummaryPopulator();
    LabelUtils messages = new LabelUtils();
    messages.setApplicationContext(new AnnotationConfigReactiveWebApplicationContext());
    actualReadableOrderSummaryPopulator.setMessages(messages);
    PricingServiceImpl pricingService = new PricingServiceImpl();
    actualReadableOrderSummaryPopulator.setPricingService(pricingService);
    LabelUtils actualMessages = actualReadableOrderSummaryPopulator.getMessages();
    PricingService actualPricingService = actualReadableOrderSummaryPopulator.getPricingService();

    // Assert
    assertTrue(actualPricingService instanceof PricingServiceImpl);
    assertNull(actualReadableOrderSummaryPopulator.getLocale());
    assertSame(pricingService, actualPricingService);
    assertSame(messages, actualMessages);
  }
}
