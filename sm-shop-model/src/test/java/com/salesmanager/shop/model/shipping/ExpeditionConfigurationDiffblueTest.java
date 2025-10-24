package com.salesmanager.shop.model.shipping;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ExpeditionConfigurationDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ExpeditionConfiguration}
   *   <li>{@link ExpeditionConfiguration#setIternationalShipping(boolean)}
   *   <li>{@link ExpeditionConfiguration#setShipToCountry(List)}
   *   <li>{@link ExpeditionConfiguration#setTaxOnShipping(boolean)}
   *   <li>{@link ExpeditionConfiguration#getShipToCountry()}
   *   <li>{@link ExpeditionConfiguration#isIternationalShipping()}
   *   <li>{@link ExpeditionConfiguration#isTaxOnShipping()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ExpeditionConfiguration.<init>()",
    "List ExpeditionConfiguration.getShipToCountry()",
    "boolean ExpeditionConfiguration.isIternationalShipping()",
    "boolean ExpeditionConfiguration.isTaxOnShipping()",
    "void ExpeditionConfiguration.setIternationalShipping(boolean)",
    "void ExpeditionConfiguration.setShipToCountry(List)",
    "void ExpeditionConfiguration.setTaxOnShipping(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ExpeditionConfiguration actualExpeditionConfiguration = new ExpeditionConfiguration();
    actualExpeditionConfiguration.setIternationalShipping(true);
    ArrayList<String> shipToCountry = new ArrayList<>();
    actualExpeditionConfiguration.setShipToCountry(shipToCountry);
    actualExpeditionConfiguration.setTaxOnShipping(true);
    List<String> actualShipToCountry = actualExpeditionConfiguration.getShipToCountry();
    boolean actualIsIternationalShippingResult =
        actualExpeditionConfiguration.isIternationalShipping();

    // Assert
    assertTrue(actualIsIternationalShippingResult);
    assertTrue(actualExpeditionConfiguration.isTaxOnShipping());
    assertTrue(actualShipToCountry.isEmpty());
    assertSame(shipToCountry, actualShipToCountry);
  }
}
