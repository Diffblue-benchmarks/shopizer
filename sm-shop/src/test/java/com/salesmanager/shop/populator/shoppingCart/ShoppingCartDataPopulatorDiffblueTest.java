package com.salesmanager.shop.populator.shoppingCart;

import static org.junit.Assert.assertEquals;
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
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.catalog.pricing.PricingServiceImpl;
import com.salesmanager.core.business.services.shoppingcart.ShoppingCartCalculationService;
import com.salesmanager.core.business.services.shoppingcart.ShoppingCartCalculationServiceImpl;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.shoppingcart.ShoppingCart;
import com.salesmanager.shop.model.shoppingcart.ShoppingCartData;
import com.salesmanager.shop.utils.CloudFilePathUtils;
import com.salesmanager.shop.utils.ImageFilePath;
import org.apache.commons.beanutils.ConversionException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class ShoppingCartDataPopulatorDiffblueTest {
  /**
   * Test {@link ShoppingCartDataPopulator#getimageUtils()}.
   *
   * <p>Method under test: {@link ShoppingCartDataPopulator#getimageUtils()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ImageFilePath ShoppingCartDataPopulator.getimageUtils()"})
  public void testGetimageUtils() {
    // Arrange, Act and Assert
    assertNull(new ShoppingCartDataPopulator().getimageUtils());
  }

  /**
   * Test {@link ShoppingCartDataPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ShoppingCartDataPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ShoppingCartData ShoppingCartDataPopulator.createTarget()"})
  public void testCreateTarget() {
    // Arrange and Act
    ShoppingCartData actualCreateTargetResult = new ShoppingCartDataPopulator().createTarget();

    // Assert
    assertNull(actualCreateTargetResult.getOrderId());
    assertNull(actualCreateTargetResult.getLanguage());
    assertNull(actualCreateTargetResult.getCode());
    assertNull(actualCreateTargetResult.getMessage());
    assertNull(actualCreateTargetResult.getSubTotal());
    assertNull(actualCreateTargetResult.getTotal());
    assertNull(actualCreateTargetResult.getTotals());
    assertNull(actualCreateTargetResult.getShoppingCartItems());
    assertNull(actualCreateTargetResult.getUnavailables());
    assertEquals(0, actualCreateTargetResult.getQuantity());
    assertEquals(0L, actualCreateTargetResult.getId().longValue());
  }

  /**
   * Test {@link ShoppingCartDataPopulator#populate(ShoppingCart, ShoppingCartData, MerchantStore,
   * Language)} with {@code ShoppingCart}, {@code ShoppingCartData}, {@code MerchantStore}, {@code
   * Language}.
   *
   * <p>Method under test: {@link ShoppingCartDataPopulator#populate(ShoppingCart, ShoppingCartData,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ShoppingCartData ShoppingCartDataPopulator.populate(ShoppingCart, ShoppingCartData, MerchantStore, Language)"
  })
  public void testPopulateWithShoppingCartShoppingCartDataMerchantStoreLanguage() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ShoppingCartDataPopulator shoppingCartDataPopulator = new ShoppingCartDataPopulator();

    ShoppingCart shoppingCart = mock(ShoppingCart.class);
    when(shoppingCart.getShoppingCartCode()).thenReturn("Shopping Cart Code");

    ShoppingCartData cart = mock(ShoppingCartData.class);
    doThrow(new ConversionException("An error occurred")).when(cart).setCode(Mockito.<String>any());

    // Act and Assert
    assertThrows(
        ConversionException.class,
        () ->
            shoppingCartDataPopulator.populate(
                shoppingCart, cart, mock(MerchantStore.class), mock(Language.class)));
    verify(shoppingCart).getShoppingCartCode();
    verify(cart).setCode("Shopping Cart Code");
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ShoppingCartDataPopulator}
   *   <li>{@link ShoppingCartDataPopulator#setPricingService(PricingService)}
   *   <li>{@link
   *       ShoppingCartDataPopulator#setShoppingCartCalculationService(ShoppingCartCalculationService)}
   *   <li>{@link ShoppingCartDataPopulator#setimageUtils(ImageFilePath)}
   *   <li>{@link ShoppingCartDataPopulator#getOrderService()}
   *   <li>{@link ShoppingCartDataPopulator#getPricingService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShoppingCartDataPopulator.<init>()",
    "ShoppingCartCalculationService ShoppingCartDataPopulator.getOrderService()",
    "PricingService ShoppingCartDataPopulator.getPricingService()",
    "void ShoppingCartDataPopulator.setPricingService(PricingService)",
    "void ShoppingCartDataPopulator.setShoppingCartCalculationService(ShoppingCartCalculationService)",
    "void ShoppingCartDataPopulator.setimageUtils(ImageFilePath)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ShoppingCartDataPopulator actualShoppingCartDataPopulator = new ShoppingCartDataPopulator();
    PricingServiceImpl pricingService = new PricingServiceImpl();
    actualShoppingCartDataPopulator.setPricingService(pricingService);
    ShoppingCartCalculationServiceImpl shoppingCartCalculationService =
        new ShoppingCartCalculationServiceImpl();
    actualShoppingCartDataPopulator.setShoppingCartCalculationService(
        shoppingCartCalculationService);
    actualShoppingCartDataPopulator.setimageUtils(new CloudFilePathUtils());
    ShoppingCartCalculationService actualOrderService =
        actualShoppingCartDataPopulator.getOrderService();
    PricingService actualPricingService = actualShoppingCartDataPopulator.getPricingService();

    // Assert
    assertTrue(actualPricingService instanceof PricingServiceImpl);
    assertTrue(actualOrderService instanceof ShoppingCartCalculationServiceImpl);
    assertNull(actualShoppingCartDataPopulator.getLocale());
    assertSame(pricingService, actualPricingService);
    assertSame(shoppingCartCalculationService, actualOrderService);
  }
}
