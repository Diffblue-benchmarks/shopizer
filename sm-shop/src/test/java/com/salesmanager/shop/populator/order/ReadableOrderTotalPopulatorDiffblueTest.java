package com.salesmanager.shop.populator.order;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ConversionException;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.catalog.pricing.PricingServiceImpl;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.order.OrderTotal;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.order.total.ReadableOrderTotal;
import com.salesmanager.shop.utils.LabelUtils;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;

public class ReadableOrderTotalPopulatorDiffblueTest {
  /**
   * Test {@link ReadableOrderTotalPopulator#populate(OrderTotal, ReadableOrderTotal, MerchantStore,
   * Language)} with {@code OrderTotal}, {@code ReadableOrderTotal}, {@code MerchantStore}, {@code
   * Language}.
   *
   * <p>Method under test: {@link ReadableOrderTotalPopulator#populate(OrderTotal,
   * ReadableOrderTotal, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderTotal ReadableOrderTotalPopulator.populate(OrderTotal, ReadableOrderTotal, MerchantStore, Language)"
  })
  public void testPopulateWithOrderTotalReadableOrderTotalMerchantStoreLanguage()
      throws ConversionException, BeansException {
    // Arrange
    LabelUtils messages = new LabelUtils();
    messages.setApplicationContext(mock(ApplicationContext.class));

    ReadableOrderTotalPopulator readableOrderTotalPopulator = new ReadableOrderTotalPopulator();
    readableOrderTotalPopulator.setMessages(messages);
    readableOrderTotalPopulator.setPricingService(new PricingServiceImpl());

    OrderTotal source = mock(OrderTotal.class);
    when(source.getOrderTotalCode()).thenThrow(new RuntimeException());
    ReadableOrderTotal target = mock(ReadableOrderTotal.class);
    MerchantStore store = mock(MerchantStore.class);

    Language language = mock(Language.class);
    when(language.getCode()).thenReturn("Code");

    // Act and Assert
    assertThrows(
        ConversionException.class,
        () -> readableOrderTotalPopulator.populate(source, target, store, language));
    verify(source).getOrderTotalCode();
    verify(language).getCode();
  }

  /**
   * Test {@link ReadableOrderTotalPopulator#populate(OrderTotal, ReadableOrderTotal, MerchantStore,
   * Language)} with {@code OrderTotal}, {@code ReadableOrderTotal}, {@code MerchantStore}, {@code
   * Language}.
   *
   * <p>Method under test: {@link ReadableOrderTotalPopulator#populate(OrderTotal,
   * ReadableOrderTotal, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableOrderTotal ReadableOrderTotalPopulator.populate(OrderTotal, ReadableOrderTotal, MerchantStore, Language)"
  })
  public void testPopulateWithOrderTotalReadableOrderTotalMerchantStoreLanguage2()
      throws ConversionException, BeansException {
    // Arrange
    LabelUtils messages = new LabelUtils();
    messages.setApplicationContext(mock(ApplicationContext.class));

    ReadableOrderTotalPopulator readableOrderTotalPopulator = new ReadableOrderTotalPopulator();
    readableOrderTotalPopulator.setMessages(messages);
    readableOrderTotalPopulator.setPricingService(new PricingServiceImpl());

    OrderTotal source = mock(OrderTotal.class);
    when(source.getOrderTotalCode()).thenReturn(" ");

    ReadableOrderTotal target = mock(ReadableOrderTotal.class);
    doThrow(new RuntimeException()).when(target).setCode(Mockito.<String>any());
    MerchantStore store = mock(MerchantStore.class);

    Language language = mock(Language.class);
    when(language.getCode()).thenReturn("Code");

    // Act and Assert
    assertThrows(
        ConversionException.class,
        () -> readableOrderTotalPopulator.populate(source, target, store, language));
    verify(source).getOrderTotalCode();
    verify(language).getCode();
    verify(target).setCode(" ");
  }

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
    messages.setApplicationContext(mock(ApplicationContext.class));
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
