package com.salesmanager.shop.model.system;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class IntegrationModuleConfigurationDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link IntegrationModuleConfiguration}
   *   <li>{@link IntegrationModuleConfiguration#setConfigurable(String)}
   *   <li>{@link IntegrationModuleConfiguration#setDefaultSelected(boolean)}
   *   <li>{@link IntegrationModuleConfiguration#setIntegrationKeys(Map)}
   *   <li>{@link IntegrationModuleConfiguration#setIntegrationOptions(Map)}
   *   <li>{@link IntegrationModuleConfiguration#setRequiredKeys(List)}
   *   <li>{@link IntegrationModuleConfiguration#getConfigurable()}
   *   <li>{@link IntegrationModuleConfiguration#getIntegrationKeys()}
   *   <li>{@link IntegrationModuleConfiguration#getIntegrationOptions()}
   *   <li>{@link IntegrationModuleConfiguration#getRequiredKeys()}
   *   <li>{@link IntegrationModuleConfiguration#isDefaultSelected()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void IntegrationModuleConfiguration.<init>()",
    "String IntegrationModuleConfiguration.getConfigurable()",
    "Map IntegrationModuleConfiguration.getIntegrationKeys()",
    "Map IntegrationModuleConfiguration.getIntegrationOptions()",
    "List IntegrationModuleConfiguration.getRequiredKeys()",
    "boolean IntegrationModuleConfiguration.isDefaultSelected()",
    "void IntegrationModuleConfiguration.setConfigurable(String)",
    "void IntegrationModuleConfiguration.setDefaultSelected(boolean)",
    "void IntegrationModuleConfiguration.setIntegrationKeys(Map)",
    "void IntegrationModuleConfiguration.setIntegrationOptions(Map)",
    "void IntegrationModuleConfiguration.setRequiredKeys(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    IntegrationModuleConfiguration actualIntegrationModuleConfiguration =
        new IntegrationModuleConfiguration();
    actualIntegrationModuleConfiguration.setConfigurable("Configurable");
    actualIntegrationModuleConfiguration.setDefaultSelected(true);
    HashMap<String, String> integrationKeys = new HashMap<>();
    actualIntegrationModuleConfiguration.setIntegrationKeys(integrationKeys);
    HashMap<String, List<String>> integrationOptions = new HashMap<>();
    actualIntegrationModuleConfiguration.setIntegrationOptions(integrationOptions);
    ArrayList<String> requiredKeys = new ArrayList<>();
    actualIntegrationModuleConfiguration.setRequiredKeys(requiredKeys);
    String actualConfigurable = actualIntegrationModuleConfiguration.getConfigurable();
    Map<String, String> actualIntegrationKeys =
        actualIntegrationModuleConfiguration.getIntegrationKeys();
    Map<String, List<String>> actualIntegrationOptions =
        actualIntegrationModuleConfiguration.getIntegrationOptions();
    List<String> actualRequiredKeys = actualIntegrationModuleConfiguration.getRequiredKeys();
    boolean actualIsDefaultSelectedResult =
        actualIntegrationModuleConfiguration.isDefaultSelected();

    // Assert
    assertEquals("Configurable", actualConfigurable);
    assertNull(actualIntegrationModuleConfiguration.getCode());
    assertFalse(actualIntegrationModuleConfiguration.isActive());
    assertTrue(actualIsDefaultSelectedResult);
    assertTrue(actualRequiredKeys.isEmpty());
    assertTrue(actualIntegrationKeys.isEmpty());
    assertTrue(actualIntegrationOptions.isEmpty());
    assertSame(requiredKeys, actualRequiredKeys);
    assertSame(integrationKeys, actualIntegrationKeys);
    assertSame(integrationOptions, actualIntegrationOptions);
  }
}
