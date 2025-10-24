package com.salesmanager.core.model.system;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ModuleConfigDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ModuleConfig}
   *   <li>{@link ModuleConfig#setConfig1(String)}
   *   <li>{@link ModuleConfig#setConfig2(String)}
   *   <li>{@link ModuleConfig#setEnv(String)}
   *   <li>{@link ModuleConfig#setHost(String)}
   *   <li>{@link ModuleConfig#setPort(String)}
   *   <li>{@link ModuleConfig#setScheme(String)}
   *   <li>{@link ModuleConfig#setUri(String)}
   *   <li>{@link ModuleConfig#getConfig1()}
   *   <li>{@link ModuleConfig#getConfig2()}
   *   <li>{@link ModuleConfig#getEnv()}
   *   <li>{@link ModuleConfig#getHost()}
   *   <li>{@link ModuleConfig#getPort()}
   *   <li>{@link ModuleConfig#getScheme()}
   *   <li>{@link ModuleConfig#getUri()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ModuleConfig.<init>()",
    "String ModuleConfig.getConfig1()",
    "String ModuleConfig.getConfig2()",
    "String ModuleConfig.getEnv()",
    "String ModuleConfig.getHost()",
    "String ModuleConfig.getPort()",
    "String ModuleConfig.getScheme()",
    "String ModuleConfig.getUri()",
    "void ModuleConfig.setConfig1(String)",
    "void ModuleConfig.setConfig2(String)",
    "void ModuleConfig.setEnv(String)",
    "void ModuleConfig.setHost(String)",
    "void ModuleConfig.setPort(String)",
    "void ModuleConfig.setScheme(String)",
    "void ModuleConfig.setUri(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ModuleConfig actualModuleConfig = new ModuleConfig();
    actualModuleConfig.setConfig1("Config1");
    actualModuleConfig.setConfig2("Config2");
    actualModuleConfig.setEnv("Env");
    actualModuleConfig.setHost("localhost");
    actualModuleConfig.setPort("Port");
    actualModuleConfig.setScheme("Scheme");
    actualModuleConfig.setUri("Uri");
    String actualConfig1 = actualModuleConfig.getConfig1();
    String actualConfig2 = actualModuleConfig.getConfig2();
    String actualEnv = actualModuleConfig.getEnv();
    String actualHost = actualModuleConfig.getHost();
    String actualPort = actualModuleConfig.getPort();
    String actualScheme = actualModuleConfig.getScheme();

    // Assert
    assertEquals("Config1", actualConfig1);
    assertEquals("Config2", actualConfig2);
    assertEquals("Env", actualEnv);
    assertEquals("Port", actualPort);
    assertEquals("Scheme", actualScheme);
    assertEquals("Uri", actualModuleConfig.getUri());
    assertEquals("localhost", actualHost);
  }
}
