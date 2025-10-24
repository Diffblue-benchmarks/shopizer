package com.salesmanager.core.business.configuration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.modules.order.total.PromoCodeCalculatorModule;
import com.salesmanager.core.modules.order.total.OrderTotalPostProcessorModule;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ProcessorsConfiguration.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ProcessorsConfigurationDiffblueTest {
  @Autowired private ProcessorsConfiguration processorsConfiguration;

  @MockBean private PromoCodeCalculatorModule promoCodeCalculatorModule;

  /**
   * Test {@link ProcessorsConfiguration#orderTotalsPostProcessors()}.
   *
   * <ul>
   *   <li>Given {@link ProcessorsConfiguration} (default constructor).
   *   <li>Then return first is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProcessorsConfiguration#orderTotalsPostProcessors()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ProcessorsConfiguration.orderTotalsPostProcessors()"})
  public void testOrderTotalsPostProcessors_givenProcessorsConfiguration_thenReturnFirstIsNull() {
    // Arrange and Act
    List<OrderTotalPostProcessorModule> actualOrderTotalsPostProcessorsResult =
        new ProcessorsConfiguration().orderTotalsPostProcessors();

    // Assert
    assertEquals(1, actualOrderTotalsPostProcessorsResult.size());
    assertNull(actualOrderTotalsPostProcessorsResult.get(0));
  }

  /**
   * Test {@link ProcessorsConfiguration#orderTotalsPostProcessors()}.
   *
   * <ul>
   *   <li>Given {@link PromoCodeCalculatorModule}.
   * </ul>
   *
   * <p>Method under test: {@link ProcessorsConfiguration#orderTotalsPostProcessors()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ProcessorsConfiguration.orderTotalsPostProcessors()"})
  public void testOrderTotalsPostProcessors_givenPromoCodeCalculatorModule() {
    // Arrange, Act and Assert
    assertEquals(1, processorsConfiguration.orderTotalsPostProcessors().size());
  }
}
