package com.salesmanager.shop.model.configuration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ConfigurationEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ConfigurationEntity}
   *   <li>{@link ConfigurationEntity#setActive(boolean)}
   *   <li>{@link ConfigurationEntity#setCode(String)}
   *   <li>{@link ConfigurationEntity#setIntegrationOptions(Map)}
   *   <li>{@link ConfigurationEntity#setKey(String)}
   *   <li>{@link ConfigurationEntity#setKeys(Map)}
   *   <li>{@link ConfigurationEntity#setType(String)}
   *   <li>{@link ConfigurationEntity#setValue(String)}
   *   <li>{@link ConfigurationEntity#getCode()}
   *   <li>{@link ConfigurationEntity#getIntegrationOptions()}
   *   <li>{@link ConfigurationEntity#getKey()}
   *   <li>{@link ConfigurationEntity#getKeys()}
   *   <li>{@link ConfigurationEntity#getType()}
   *   <li>{@link ConfigurationEntity#getValue()}
   *   <li>{@link ConfigurationEntity#isActive()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ConfigurationEntity.<init>()",
    "String ConfigurationEntity.getCode()",
    "Map ConfigurationEntity.getIntegrationOptions()",
    "String ConfigurationEntity.getKey()",
    "Map ConfigurationEntity.getKeys()",
    "String ConfigurationEntity.getType()",
    "String ConfigurationEntity.getValue()",
    "boolean ConfigurationEntity.isActive()",
    "void ConfigurationEntity.setActive(boolean)",
    "void ConfigurationEntity.setCode(String)",
    "void ConfigurationEntity.setIntegrationOptions(Map)",
    "void ConfigurationEntity.setKey(String)",
    "void ConfigurationEntity.setKeys(Map)",
    "void ConfigurationEntity.setType(String)",
    "void ConfigurationEntity.setValue(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ConfigurationEntity actualConfigurationEntity = new ConfigurationEntity();
    actualConfigurationEntity.setActive(true);
    actualConfigurationEntity.setCode("Code");
    HashMap<String, List<String>> integrationOptions = new HashMap<>();
    actualConfigurationEntity.setIntegrationOptions(integrationOptions);
    actualConfigurationEntity.setKey("Key");
    HashMap<String, String> keys = new HashMap<>();
    actualConfigurationEntity.setKeys(keys);
    actualConfigurationEntity.setType("Type");
    actualConfigurationEntity.setValue("42");
    String actualCode = actualConfigurationEntity.getCode();
    Map<String, List<String>> actualIntegrationOptions =
        actualConfigurationEntity.getIntegrationOptions();
    String actualKey = actualConfigurationEntity.getKey();
    Map<String, String> actualKeys = actualConfigurationEntity.getKeys();
    String actualType = actualConfigurationEntity.getType();
    String actualValue = actualConfigurationEntity.getValue();
    boolean actualIsActiveResult = actualConfigurationEntity.isActive();

    // Assert
    assertEquals("42", actualValue);
    assertEquals("Code", actualCode);
    assertEquals("Key", actualKey);
    assertEquals("Type", actualType);
    assertEquals(0L, actualConfigurationEntity.getId().longValue());
    assertTrue(actualIsActiveResult);
    assertTrue(actualIntegrationOptions.isEmpty());
    assertTrue(actualKeys.isEmpty());
    assertSame(integrationOptions, actualIntegrationOptions);
    assertSame(keys, actualKeys);
  }
}
