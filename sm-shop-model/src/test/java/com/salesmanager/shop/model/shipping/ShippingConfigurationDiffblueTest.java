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

public class ShippingConfigurationDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ShippingConfiguration}
   *   <li>{@link ShippingConfiguration#setBoxConfigurations(List)}
   *   <li>{@link ShippingConfiguration#setTaxOnShipping(boolean)}
   *   <li>{@link ShippingConfiguration#getBoxConfigurations()}
   *   <li>{@link ShippingConfiguration#isTaxOnShipping()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfiguration.<init>()",
    "List ShippingConfiguration.getBoxConfigurations()",
    "boolean ShippingConfiguration.isTaxOnShipping()",
    "void ShippingConfiguration.setBoxConfigurations(List)",
    "void ShippingConfiguration.setTaxOnShipping(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ShippingConfiguration actualShippingConfiguration = new ShippingConfiguration();
    ArrayList<BoxConfiguration> boxConfigurations = new ArrayList<>();
    actualShippingConfiguration.setBoxConfigurations(boxConfigurations);
    actualShippingConfiguration.setTaxOnShipping(true);
    List<BoxConfiguration> actualBoxConfigurations =
        actualShippingConfiguration.getBoxConfigurations();

    // Assert
    assertTrue(actualShippingConfiguration.isTaxOnShipping());
    assertTrue(actualBoxConfigurations.isEmpty());
    assertSame(boxConfigurations, actualBoxConfigurations);
  }
}
