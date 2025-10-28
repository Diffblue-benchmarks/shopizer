package com.salesmanager.core.business.services.reference.loader;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.model.system.IntegrationConfiguration;
import com.salesmanager.core.modules.integration.shipping.model.CustomShippingQuotesConfiguration;
import java.util.HashMap;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ConfigurationModulesLoaderDiffblueTest {
  /**
   * Test {@link ConfigurationModulesLoader#toJSONString(Map)}.
   *
   * <p>Method under test: {@link ConfigurationModulesLoader#toJSONString(Map)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ConfigurationModulesLoader.toJSONString(Map)"})
  public void testToJSONString() throws Exception {
    // Arrange
    HashMap<String, IntegrationConfiguration> configurations = new HashMap<>();
    configurations.put("[", new IntegrationConfiguration());

    // Act and Assert
    assertEquals(
        "[{\"moduleCode\":\"null\",\"active\":false,\"defaultSelected\":false,\"environment\":\"null\"}]",
        ConfigurationModulesLoader.toJSONString(configurations));
  }

  /**
   * Test {@link ConfigurationModulesLoader#toJSONString(Map)}.
   *
   * <p>Method under test: {@link ConfigurationModulesLoader#toJSONString(Map)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ConfigurationModulesLoader.toJSONString(Map)"})
  public void testToJSONString2() throws Exception {
    // Arrange
    IntegrationConfiguration integrationConfiguration = new IntegrationConfiguration();
    integrationConfiguration.setActive(true);

    HashMap<String, IntegrationConfiguration> configurations = new HashMap<>();
    configurations.put("[", integrationConfiguration);

    // Act and Assert
    assertEquals(
        "[{\"moduleCode\":\"null\",\"active\":true,\"defaultSelected\":false,\"environment\":\"null\"}]",
        ConfigurationModulesLoader.toJSONString(configurations));
  }

  /**
   * Test {@link ConfigurationModulesLoader#toJSONString(Map)}.
   * <ul>
   *   <li>Given {@code {}.</li>
   *   <li>Then return a string.</li>
   * </ul>
   * <p>
   * Method under test: {@link ConfigurationModulesLoader#toJSONString(Map)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ConfigurationModulesLoader.toJSONString(Map)"})
  public void testToJSONString_givenLeftCurlyBracket_thenReturnAString() throws Exception {
    // Arrange
    HashMap<String, IntegrationConfiguration> configurations = new HashMap<>();
    configurations.put("{", new IntegrationConfiguration());
    configurations.put("[", new IntegrationConfiguration());

    // Act and Assert
    assertEquals(
        "[{\"moduleCode\":\"null\",\"active\":false,\"defaultSelected\":false,\"environment\":\"null\"},{\"moduleCode\":\"null"
            + "\",\"active\":false,\"defaultSelected\":false,\"environment\":\"null\"}]",
        ConfigurationModulesLoader.toJSONString(configurations));
  }

  /**
   * Test {@link ConfigurationModulesLoader#toJSONString(Map)}.
   *
   * <ul>
   *   <li>Then return {@code [{"moduleCode":"null","active":false}]}.
   * </ul>
   *
   * <p>Method under test: {@link ConfigurationModulesLoader#toJSONString(Map)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ConfigurationModulesLoader.toJSONString(Map)"})
  public void testToJSONString_thenReturnModuleCodeNullActiveFalse() throws Exception {
    // Arrange
    HashMap<String, IntegrationConfiguration> configurations = new HashMap<>();
    configurations.put("[", new CustomShippingQuotesConfiguration());

    // Act and Assert
    assertEquals(
        "[{\"moduleCode\":\"null\",\"active\":false}]",
        ConfigurationModulesLoader.toJSONString(configurations));
  }

  /**
   * Test {@link ConfigurationModulesLoader#toJSONString(Map)}.
   *
   * <ul>
   *   <li>When {@link HashMap#HashMap()}.
   *   <li>Then return {@code []}.
   * </ul>
   *
   * <p>Method under test: {@link ConfigurationModulesLoader#toJSONString(Map)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ConfigurationModulesLoader.toJSONString(Map)"})
  public void testToJSONString_whenHashMap_thenReturnLeftSquareBracketRightSquareBracket()
      throws Exception {
    // Arrange, Act and Assert
    assertEquals("[]", ConfigurationModulesLoader.toJSONString(new HashMap<>()));
  }

  /**
   * Test {@link ConfigurationModulesLoader#loadIntegrationConfigurations(String)}.
   *
   * <p>Method under test: {@link ConfigurationModulesLoader#loadIntegrationConfigurations(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ConfigurationModulesLoader.loadIntegrationConfigurations(String)"})
  public void testLoadIntegrationConfigurations() throws Exception {
    // Arrange, Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            ConfigurationModulesLoader.loadIntegrationConfigurations(
                JsonMapper.builder().findAndAddModules().build().writeValueAsString("42")));
  }

  /**
   * Test {@link ConfigurationModulesLoader#loadIntegrationConfigurations(String)}.
   *
   * <p>Method under test: {@link ConfigurationModulesLoader#loadIntegrationConfigurations(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ConfigurationModulesLoader.loadIntegrationConfigurations(String)"})
  public void testLoadIntegrationConfigurations2() throws Exception {
    // Arrange, Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            ConfigurationModulesLoader.loadIntegrationConfigurations(
                JsonMapper.builder().findAndAddModules().build().writeValueAsString("")));
  }

  /**
   * Test {@link ConfigurationModulesLoader#loadIntegrationConfigurations(String)}.
   *
   * <ul>
   *   <li>Given {@code Key}.
   *   <li>When {@link HashMap#HashMap()} {@code Key} is forty-two.
   * </ul>
   *
   * <p>Method under test: {@link ConfigurationModulesLoader#loadIntegrationConfigurations(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ConfigurationModulesLoader.loadIntegrationConfigurations(String)"})
  public void testLoadIntegrationConfigurations_givenKey_whenHashMapKeyIsFortyTwo()
      throws Exception {
    // Arrange
    HashMap<Object, Object> objectObjectMap = new HashMap<>();
    objectObjectMap.put("Key", 42);
    String value =
        JsonMapper.builder()
            .findAndAddModules()
            .build()
            .writeValueAsString(new Map[] {objectObjectMap});

    // Act
    Map<String, IntegrationConfiguration> actualLoadIntegrationConfigurationsResult =
        ConfigurationModulesLoader.loadIntegrationConfigurations(value);

    // Assert
    assertEquals(1, actualLoadIntegrationConfigurationsResult.size());
    IntegrationConfiguration getResult = actualLoadIntegrationConfigurationsResult.get(null);
    assertNull(getResult.getEnvironment());
    assertNull(getResult.getModuleCode());
    assertFalse(getResult.isActive());
    assertFalse(getResult.isDefaultSelected());
    assertTrue(getResult.getIntegrationKeys().isEmpty());
    assertTrue(getResult.getIntegrationOptions().isEmpty());
  }

  /**
   * Test {@link ConfigurationModulesLoader#loadIntegrationConfigurations(String)}.
   *
   * <ul>
   *   <li>Then return size is one.
   * </ul>
   *
   * <p>Method under test: {@link ConfigurationModulesLoader#loadIntegrationConfigurations(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ConfigurationModulesLoader.loadIntegrationConfigurations(String)"})
  public void testLoadIntegrationConfigurations_thenReturnSizeIsOne() throws Exception {
    // Arrange
    JsonMapper jsonMapper = JsonMapper.builder().findAndAddModules().build();
    String value = jsonMapper.writeValueAsString(new Map[] {new HashMap<>()});

    // Act
    Map<String, IntegrationConfiguration> actualLoadIntegrationConfigurationsResult =
        ConfigurationModulesLoader.loadIntegrationConfigurations(value);

    // Assert
    assertEquals(1, actualLoadIntegrationConfigurationsResult.size());
    IntegrationConfiguration getResult = actualLoadIntegrationConfigurationsResult.get(null);
    assertNull(getResult.getEnvironment());
    assertNull(getResult.getModuleCode());
    assertFalse(getResult.isActive());
    assertFalse(getResult.isDefaultSelected());
    assertTrue(getResult.getIntegrationKeys().isEmpty());
    assertTrue(getResult.getIntegrationOptions().isEmpty());
  }

  /**
   * Test {@link ConfigurationModulesLoader#loadIntegrationConfigurations(String)}.
   *
   * <ul>
   *   <li>When {@code 42}.
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ConfigurationModulesLoader#loadIntegrationConfigurations(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ConfigurationModulesLoader.loadIntegrationConfigurations(String)"})
  public void testLoadIntegrationConfigurations_when42_thenThrowServiceException()
      throws Exception {
    // Arrange, Act and Assert
    assertThrows(
        ServiceException.class,
        () -> ConfigurationModulesLoader.loadIntegrationConfigurations("42"));
  }

  /**
   * Test {@link ConfigurationModulesLoader#loadIntegrationConfigurations(String)}.
   *
   * <ul>
   *   <li>When empty string.
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ConfigurationModulesLoader#loadIntegrationConfigurations(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ConfigurationModulesLoader.loadIntegrationConfigurations(String)"})
  public void testLoadIntegrationConfigurations_whenEmptyString_thenThrowServiceException()
      throws Exception {
    // Arrange, Act and Assert
    assertThrows(
        ServiceException.class, () -> ConfigurationModulesLoader.loadIntegrationConfigurations(""));
  }

  /**
   * Test {@link ConfigurationModulesLoader#loadIntegrationConfigurations(String)}.
   *
   * <ul>
   *   <li>When {@code Value}.
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ConfigurationModulesLoader#loadIntegrationConfigurations(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ConfigurationModulesLoader.loadIntegrationConfigurations(String)"})
  public void testLoadIntegrationConfigurations_whenValue_thenThrowServiceException()
      throws Exception {
    // Arrange, Act and Assert
    assertThrows(
        ServiceException.class,
        () -> ConfigurationModulesLoader.loadIntegrationConfigurations("Value"));
  }
}
