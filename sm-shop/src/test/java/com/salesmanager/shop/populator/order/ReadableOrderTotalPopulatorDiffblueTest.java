package com.salesmanager.shop.populator.order;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.catalog.pricing.PricingServiceImpl;
import com.salesmanager.shop.model.order.total.ReadableOrderTotal;
import com.salesmanager.shop.utils.LabelUtils;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.beans.BeansException;
import org.springframework.boot.web.reactive.context.AnnotationConfigReactiveWebApplicationContext;

public class ReadableOrderTotalPopulatorDiffblueTest {
  /**
   * Test {@link ReadableOrderTotalPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableOrderTotalPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableOrderTotal ReadableOrderTotalPopulator.createTarget()"})
  public void testCreateTarget() {
    // Arrange and Act
    ReadableOrderTotal actualCreateTargetResult = new ReadableOrderTotalPopulator().createTarget();

    // Assert
    assertNull(actualCreateTargetResult.getCode());
    assertNull(actualCreateTargetResult.getModule());
    assertNull(actualCreateTargetResult.getText());
    assertNull(actualCreateTargetResult.getTitle());
    assertNull(actualCreateTargetResult.getTotal());
    assertNull(actualCreateTargetResult.getValue());
    assertEquals(0, actualCreateTargetResult.getOrder());
    assertEquals(0L, actualCreateTargetResult.getId().longValue());
    assertFalse(actualCreateTargetResult.isDiscounted());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableOrderTotalPopulator}
   *   <li>{@link ReadableOrderTotalPopulator#setMessages(LabelUtils)}
   *   <li>{@link ReadableOrderTotalPopulator#setPricingService(PricingService)}
   *   <li>{@link ReadableOrderTotalPopulator#getMessages()}
   *   <li>{@link ReadableOrderTotalPopulator#getPricingService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableOrderTotalPopulator.<init>()",
    "LabelUtils ReadableOrderTotalPopulator.getMessages()",
    "PricingService ReadableOrderTotalPopulator.getPricingService()",
    "void ReadableOrderTotalPopulator.setMessages(LabelUtils)",
    "void ReadableOrderTotalPopulator.setPricingService(PricingService)"
  })
  public void testGettersAndSetters() throws BeansException {
    // Arrange and Act
    ReadableOrderTotalPopulator actualReadableOrderTotalPopulator =
        new ReadableOrderTotalPopulator();
    LabelUtils messages = new LabelUtils();
    messages.setApplicationContext(new AnnotationConfigReactiveWebApplicationContext());
    actualReadableOrderTotalPopulator.setMessages(messages);
    PricingServiceImpl pricingService = new PricingServiceImpl();
    actualReadableOrderTotalPopulator.setPricingService(pricingService);
    LabelUtils actualMessages = actualReadableOrderTotalPopulator.getMessages();
    PricingService actualPricingService = actualReadableOrderTotalPopulator.getPricingService();

    // Assert
    assertTrue(actualPricingService instanceof PricingServiceImpl);
    assertNull(actualReadableOrderTotalPopulator.getLocale());
    assertSame(pricingService, actualPricingService);
    assertSame(messages, actualMessages);
  }
}
