package com.salesmanager.core.business.modules.order.total;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PromoCodeCalculatorModuleDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link PromoCodeCalculatorModule#setCode(String)}
   *   <li>{@link PromoCodeCalculatorModule#setName(String)}
   *   <li>{@link PromoCodeCalculatorModule#getCode()}
   *   <li>{@link PromoCodeCalculatorModule#getName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String PromoCodeCalculatorModule.getCode()",
    "String PromoCodeCalculatorModule.getName()",
    "void PromoCodeCalculatorModule.setCode(String)",
    "void PromoCodeCalculatorModule.setName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    PromoCodeCalculatorModule promoCodeCalculatorModule = new PromoCodeCalculatorModule();

    // Act
    promoCodeCalculatorModule.setCode("Code");
    promoCodeCalculatorModule.setName("Name");
    String actualCode = promoCodeCalculatorModule.getCode();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Name", promoCodeCalculatorModule.getName());
  }
}
