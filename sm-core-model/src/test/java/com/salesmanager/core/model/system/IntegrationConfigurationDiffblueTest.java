package com.salesmanager.core.model.system;

import static org.junit.Assert.assertEquals;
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

public class IntegrationConfigurationDiffblueTest {
  /**
   * Test {@link IntegrationConfiguration#getJsonInfo()}.
   *
   * <p>Method under test: {@link IntegrationConfiguration#getJsonInfo()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String IntegrationConfiguration.getJsonInfo()"})
  public void testGetJsonInfo() {
    // Arrange, Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":false,\"defaultSelected\":false,\"environment\":\"null\"",
        new IntegrationConfiguration().getJsonInfo());
  }

  /**
   * Test {@link IntegrationConfiguration#getJsonInfo()}.
   *
   * <p>Method under test: {@link IntegrationConfiguration#getJsonInfo()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String IntegrationConfiguration.getJsonInfo()"})
  public void testGetJsonInfo2() {
    // Arrange
    IntegrationConfiguration integrationConfiguration = new IntegrationConfiguration();
    integrationConfiguration.setActive(true);

    // Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":true,\"defaultSelected\":false,\"environment\":\"null\"",
        integrationConfiguration.getJsonInfo());
  }

  /**
   * Test {@link IntegrationConfiguration#toJSONString()}.
   *
   * <p>Method under test: {@link IntegrationConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String IntegrationConfiguration.toJSONString()"})
  public void testToJSONString() {
    // Arrange, Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":false,\"defaultSelected\":false,\"environment\":\"null\"}",
        new IntegrationConfiguration().toJSONString());
  }

  /**
   * Test {@link IntegrationConfiguration#toJSONString()}.
   *
   * <p>Method under test: {@link IntegrationConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String IntegrationConfiguration.toJSONString()"})
  public void testToJSONString2() {
    // Arrange
    IntegrationConfiguration integrationConfiguration = new IntegrationConfiguration();
    integrationConfiguration.setActive(true);

    // Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":true,\"defaultSelected\":false,\"environment\":\"null\"}",
        integrationConfiguration.toJSONString());
  }

  /**
   * Test {@link IntegrationConfiguration#toJSONString()}.
   * <ul>
   *   <li>Given {@link ArrayList#ArrayList()} add {@code {}.</li>
   *   <li>Then return a string.</li>
   * </ul>
   * <p>
   * Method under test: {@link IntegrationConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String IntegrationConfiguration.toJSONString()"})
  public void testToJSONString_givenArrayListAddLeftCurlyBracket_thenReturnAString() {
    // Arrange
    ArrayList<String> stringList = new ArrayList<>();
    stringList.add("{");

    HashMap<String, List<String>> integrationOptions = new HashMap<>();
    integrationOptions.put("foo", stringList);

    IntegrationConfiguration integrationConfiguration = new IntegrationConfiguration();
    integrationConfiguration.setIntegrationOptions(integrationOptions);

    // Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":false,\"defaultSelected\":false,\"environment\":\"null\",\"integrationOptions"
            + "\":{\"foo\":[\"{\"]}}",
        integrationConfiguration.toJSONString());
  }

  /**
   * Test {@link IntegrationConfiguration#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link ArrayList#ArrayList()} add {@code "moduleCode"}.
   *   <li>Then return a string.
   * </ul>
   *
   * <p>Method under test: {@link IntegrationConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String IntegrationConfiguration.toJSONString()"})
  public void testToJSONString_givenArrayListAddModuleCode_thenReturnAString() {
    // Arrange
    ArrayList<String> stringList = new ArrayList<>();
    stringList.add("\"moduleCode\"");
    stringList.add("{");

    HashMap<String, List<String>> integrationOptions = new HashMap<>();
    integrationOptions.put("foo", stringList);

    IntegrationConfiguration integrationConfiguration = new IntegrationConfiguration();
    integrationConfiguration.setIntegrationOptions(integrationOptions);

    // Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":false,\"defaultSelected\":false,\"environment\":\"null\",\"integrationOptions"
            + "\":{\"foo\":[\"\"moduleCode\"\",\"{\"]}}",
        integrationConfiguration.toJSONString());
  }

  /**
   * Test {@link IntegrationConfiguration#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link HashMap#HashMap()} {@code foo} is {@link ArrayList#ArrayList()}.
   *   <li>Then return a string.
   * </ul>
   *
   * <p>Method under test: {@link IntegrationConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String IntegrationConfiguration.toJSONString()"})
  public void testToJSONString_givenHashMapFooIsArrayList_thenReturnAString() {
    // Arrange
    HashMap<String, List<String>> integrationOptions = new HashMap<>();
    integrationOptions.put("foo", new ArrayList<>());

    IntegrationConfiguration integrationConfiguration = new IntegrationConfiguration();
    integrationConfiguration.setIntegrationOptions(integrationOptions);

    // Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":false,\"defaultSelected\":false,\"environment\":\"null\",\"integrationOptions"
            + "\":{\"foo\":[]}}",
        integrationConfiguration.toJSONString());
  }

  /**
   * Test {@link IntegrationConfiguration#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link HashMap#HashMap()} {@code foo} is {@code foo}.
   *   <li>Then return a string.
   * </ul>
   *
   * <p>Method under test: {@link IntegrationConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String IntegrationConfiguration.toJSONString()"})
  public void testToJSONString_givenHashMapFooIsFoo_thenReturnAString() {
    // Arrange
    HashMap<String, String> integrationKeys = new HashMap<>();
    integrationKeys.put("foo", "foo");

    IntegrationConfiguration integrationConfiguration = new IntegrationConfiguration();
    integrationConfiguration.setIntegrationKeys(integrationKeys);

    // Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":false,\"defaultSelected\":false,\"environment\":\"null\",\"integrationKeys\":{"
            + "\"foo\":\"foo\"}}",
        integrationConfiguration.toJSONString());
  }

  /**
   * Test {@link IntegrationConfiguration#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link HashMap#HashMap()} {@code "moduleCode"} is {@link ArrayList#ArrayList()}.
   *   <li>Then return a string.
   * </ul>
   *
   * <p>Method under test: {@link IntegrationConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String IntegrationConfiguration.toJSONString()"})
  public void testToJSONString_givenHashMapModuleCodeIsArrayList_thenReturnAString() {
    // Arrange
    HashMap<String, List<String>> integrationOptions = new HashMap<>();
    integrationOptions.put("\"moduleCode\"", new ArrayList<>());
    integrationOptions.put("foo", new ArrayList<>());

    IntegrationConfiguration integrationConfiguration = new IntegrationConfiguration();
    integrationConfiguration.setIntegrationOptions(integrationOptions);

    // Act and Assert
    assertEquals(
        "{\"moduleCode\":\"null\",\"active\":false,\"defaultSelected\":false,\"environment\":\"null\",\"integrationOptions"
            + "\":{\"\"moduleCode\"\":[],\"foo\":[]}}",
        integrationConfiguration.toJSONString());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link IntegrationConfiguration}
   *   <li>{@link IntegrationConfiguration#setActive(boolean)}
   *   <li>{@link IntegrationConfiguration#setDefaultSelected(boolean)}
   *   <li>{@link IntegrationConfiguration#setEnvironment(String)}
   *   <li>{@link IntegrationConfiguration#setIntegrationKeys(Map)}
   *   <li>{@link IntegrationConfiguration#setIntegrationOptions(Map)}
   *   <li>{@link IntegrationConfiguration#setModuleCode(String)}
   *   <li>{@link IntegrationConfiguration#getEnvironment()}
   *   <li>{@link IntegrationConfiguration#getIntegrationKeys()}
   *   <li>{@link IntegrationConfiguration#getIntegrationOptions()}
   *   <li>{@link IntegrationConfiguration#getModuleCode()}
   *   <li>{@link IntegrationConfiguration#isActive()}
   *   <li>{@link IntegrationConfiguration#isDefaultSelected()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void IntegrationConfiguration.<init>()",
    "String IntegrationConfiguration.getEnvironment()",
    "Map IntegrationConfiguration.getIntegrationKeys()",
    "Map IntegrationConfiguration.getIntegrationOptions()",
    "String IntegrationConfiguration.getModuleCode()",
    "boolean IntegrationConfiguration.isActive()",
    "boolean IntegrationConfiguration.isDefaultSelected()",
    "void IntegrationConfiguration.setActive(boolean)",
    "void IntegrationConfiguration.setDefaultSelected(boolean)",
    "void IntegrationConfiguration.setEnvironment(String)",
    "void IntegrationConfiguration.setIntegrationKeys(Map)",
    "void IntegrationConfiguration.setIntegrationOptions(Map)",
    "void IntegrationConfiguration.setModuleCode(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    IntegrationConfiguration actualIntegrationConfiguration = new IntegrationConfiguration();
    actualIntegrationConfiguration.setActive(true);
    actualIntegrationConfiguration.setDefaultSelected(true);
    actualIntegrationConfiguration.setEnvironment("Environment");
    HashMap<String, String> integrationKeys = new HashMap<>();
    actualIntegrationConfiguration.setIntegrationKeys(integrationKeys);
    HashMap<String, List<String>> integrationOptions = new HashMap<>();
    actualIntegrationConfiguration.setIntegrationOptions(integrationOptions);
    actualIntegrationConfiguration.setModuleCode("Module Code");
    String actualEnvironment = actualIntegrationConfiguration.getEnvironment();
    Map<String, String> actualIntegrationKeys = actualIntegrationConfiguration.getIntegrationKeys();
    Map<String, List<String>> actualIntegrationOptions =
        actualIntegrationConfiguration.getIntegrationOptions();
    String actualModuleCode = actualIntegrationConfiguration.getModuleCode();
    boolean actualIsActiveResult = actualIntegrationConfiguration.isActive();

    // Assert
    assertEquals("Environment", actualEnvironment);
    assertEquals("Module Code", actualModuleCode);
    assertTrue(actualIsActiveResult);
    assertTrue(actualIntegrationConfiguration.isDefaultSelected());
    assertTrue(actualIntegrationKeys.isEmpty());
    assertTrue(actualIntegrationOptions.isEmpty());
    assertSame(integrationKeys, actualIntegrationKeys);
    assertSame(integrationOptions, actualIntegrationOptions);
  }
}
