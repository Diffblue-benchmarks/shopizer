package com.salesmanager.core.business.services.catalog.pricing;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.utils.ProductPriceUtils;
import java.math.BigDecimal;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {PricingServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class PricingServiceImplDiffblueTest {
  @Autowired private PricingServiceImpl pricingServiceImpl;

  @MockBean(name = "priceUtil")
  private ProductPriceUtils productPriceUtils;

  /**
   * Test {@link PricingServiceImpl#calculatePriceQuantity(BigDecimal, int)}.
   *
   * <ul>
   *   <li>When {@link BigDecimal#BigDecimal(String)} with {@code 2.3}.
   *   <li>Then return {@link BigDecimal#BigDecimal(String)} with {@code 6.9}.
   * </ul>
   *
   * <p>Method under test: {@link PricingServiceImpl#calculatePriceQuantity(BigDecimal, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"BigDecimal PricingServiceImpl.calculatePriceQuantity(BigDecimal, int)"})
  public void testCalculatePriceQuantity_whenBigDecimalWith23_thenReturnBigDecimalWith69() {
    // Arrange and Act
    BigDecimal actualCalculatePriceQuantityResult =
        pricingServiceImpl.calculatePriceQuantity(new BigDecimal("2.3"), 3);

    // Assert
    assertEquals(new BigDecimal("6.9"), actualCalculatePriceQuantityResult);
  }

  /**
   * Test {@link PricingServiceImpl#calculatePriceQuantity(BigDecimal, int)}.
   *
   * <ul>
   *   <li>When {@link BigDecimal#BigDecimal(String)} with {@code -2.3}.
   *   <li>Then return {@link BigDecimal#BigDecimal(String)} with {@code -6.9}.
   * </ul>
   *
   * <p>Method under test: {@link PricingServiceImpl#calculatePriceQuantity(BigDecimal, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"BigDecimal PricingServiceImpl.calculatePriceQuantity(BigDecimal, int)"})
  public void testCalculatePriceQuantity_whenBigDecimalWith23_thenReturnBigDecimalWith692() {
    // Arrange and Act
    BigDecimal actualCalculatePriceQuantityResult =
        pricingServiceImpl.calculatePriceQuantity(new BigDecimal("-2.3"), 3);

    // Assert
    assertEquals(new BigDecimal("-6.9"), actualCalculatePriceQuantityResult);
  }

  /**
   * Test {@link PricingServiceImpl#calculatePriceQuantity(BigDecimal, int)}.
   *
   * <ul>
   *   <li>When {@link BigDecimal#BigDecimal(String)} with {@code 4.5}.
   *   <li>Then return {@link BigDecimal#BigDecimal(String)} with {@code 13.5}.
   * </ul>
   *
   * <p>Method under test: {@link PricingServiceImpl#calculatePriceQuantity(BigDecimal, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"BigDecimal PricingServiceImpl.calculatePriceQuantity(BigDecimal, int)"})
  public void testCalculatePriceQuantity_whenBigDecimalWith45_thenReturnBigDecimalWith135() {
    // Arrange and Act
    BigDecimal actualCalculatePriceQuantityResult =
        pricingServiceImpl.calculatePriceQuantity(new BigDecimal("4.5"), 3);

    // Assert
    assertEquals(new BigDecimal("13.5"), actualCalculatePriceQuantityResult);
  }

  /**
   * Test {@link PricingServiceImpl#calculatePriceQuantity(BigDecimal, int)}.
   *
   * <ul>
   *   <li>When {@link BigDecimal#BigDecimal(String)} with {@code 5.6}.
   *   <li>Then return {@link BigDecimal#BigDecimal(String)} with {@code 16.8}.
   * </ul>
   *
   * <p>Method under test: {@link PricingServiceImpl#calculatePriceQuantity(BigDecimal, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"BigDecimal PricingServiceImpl.calculatePriceQuantity(BigDecimal, int)"})
  public void testCalculatePriceQuantity_whenBigDecimalWith56_thenReturnBigDecimalWith168() {
    // Arrange and Act
    BigDecimal actualCalculatePriceQuantityResult =
        pricingServiceImpl.calculatePriceQuantity(new BigDecimal("5.6"), 3);

    // Assert
    assertEquals(new BigDecimal("16.8"), actualCalculatePriceQuantityResult);
  }
}
