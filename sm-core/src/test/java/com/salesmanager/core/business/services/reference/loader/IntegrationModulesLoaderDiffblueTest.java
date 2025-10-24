package com.salesmanager.core.business.services.reference.loader;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.model.system.IntegrationModule;
import java.util.HashMap;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {IntegrationModulesLoader.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class IntegrationModulesLoaderDiffblueTest {
  @Autowired private IntegrationModulesLoader integrationModulesLoader;

  /**
   * Test {@link IntegrationModulesLoader#loadIntegrationModules(String)}.
   *
   * <ul>
   *   <li>When {@code /directory/foo.txt}.
   * </ul>
   *
   * <p>Method under test: {@link IntegrationModulesLoader#loadIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List IntegrationModulesLoader.loadIntegrationModules(String)"})
  public void testLoadIntegrationModules_whenDirectoryFooTxt() throws Exception {
    // Arrange, Act and Assert
    assertThrows(
        ServiceException.class,
        () -> integrationModulesLoader.loadIntegrationModules("/directory/foo.txt"));
  }

  /**
   * Test {@link IntegrationModulesLoader#loadIntegrationModules(String)}.
   *
   * <ul>
   *   <li>When empty string.
   * </ul>
   *
   * <p>Method under test: {@link IntegrationModulesLoader#loadIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List IntegrationModulesLoader.loadIntegrationModules(String)"})
  public void testLoadIntegrationModules_whenEmptyString() throws Exception {
    // Arrange, Act and Assert
    assertThrows(ServiceException.class, () -> integrationModulesLoader.loadIntegrationModules(""));
  }

  /**
   * Test {@link IntegrationModulesLoader#loadModule(Map)}.
   *
   * <p>Method under test: {@link IntegrationModulesLoader#loadModule(Map)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"IntegrationModule IntegrationModulesLoader.loadModule(Map)"})
  public void testLoadModule() throws Exception {
    // Arrange
    HashMap<Object, Object> object = new HashMap<>();
    object.put("module", "Object");
    object.put("code", "Object");
    object.put("image", "Object");
    object.put("type", null);
    object.put("customModule", null);
    object.put("details", null);
    object.put("configuration", null);
    object.put("regions", null);

    // Act
    IntegrationModule actualLoadModuleResult = integrationModulesLoader.loadModule(object);

    // Assert
    assertEquals("Object", actualLoadModuleResult.getCode());
    assertEquals("Object", actualLoadModuleResult.getImage());
    assertEquals("Object", actualLoadModuleResult.getModule());
    assertNull(actualLoadModuleResult.getId());
    assertNull(actualLoadModuleResult.getBinaryImage());
    assertNull(actualLoadModuleResult.getConfigDetails());
    assertNull(actualLoadModuleResult.getConfigurable());
    assertNull(actualLoadModuleResult.getConfiguration());
    assertNull(actualLoadModuleResult.getRegions());
    assertNull(actualLoadModuleResult.getType());
    assertFalse(actualLoadModuleResult.isCustomModule());
    assertTrue(actualLoadModuleResult.isNew());
    assertTrue(actualLoadModuleResult.getDetails().isEmpty());
    assertTrue(actualLoadModuleResult.getModuleConfigs().isEmpty());
    assertTrue(actualLoadModuleResult.getRegionsSet().isEmpty());
  }
}
