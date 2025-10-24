package com.salesmanager.core.model.system;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.audit.AuditSection;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class IntegrationModuleDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link IntegrationModule#setAuditSection(AuditSection)}
   *   <li>{@link IntegrationModule#setBinaryImage(String)}
   *   <li>{@link IntegrationModule#setCode(String)}
   *   <li>{@link IntegrationModule#setConfigDetails(String)}
   *   <li>{@link IntegrationModule#setConfigurable(String)}
   *   <li>{@link IntegrationModule#setConfiguration(String)}
   *   <li>{@link IntegrationModule#setCustomModule(boolean)}
   *   <li>{@link IntegrationModule#setDetails(Map)}
   *   <li>{@link IntegrationModule#setId(Long)}
   *   <li>{@link IntegrationModule#setImage(String)}
   *   <li>{@link IntegrationModule#setModule(String)}
   *   <li>{@link IntegrationModule#setModuleConfigs(Map)}
   *   <li>{@link IntegrationModule#setRegions(String)}
   *   <li>{@link IntegrationModule#setRegionsSet(Set)}
   *   <li>{@link IntegrationModule#setType(String)}
   *   <li>{@link IntegrationModule#getAuditSection()}
   *   <li>{@link IntegrationModule#getBinaryImage()}
   *   <li>{@link IntegrationModule#getCode()}
   *   <li>{@link IntegrationModule#getConfigDetails()}
   *   <li>{@link IntegrationModule#getConfigurable()}
   *   <li>{@link IntegrationModule#getConfiguration()}
   *   <li>{@link IntegrationModule#getDetails()}
   *   <li>{@link IntegrationModule#getImage()}
   *   <li>{@link IntegrationModule#getModule()}
   *   <li>{@link IntegrationModule#getModuleConfigs()}
   *   <li>{@link IntegrationModule#getRegions()}
   *   <li>{@link IntegrationModule#getRegionsSet()}
   *   <li>{@link IntegrationModule#getType()}
   *   <li>{@link IntegrationModule#isCustomModule()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "AuditSection IntegrationModule.getAuditSection()",
    "String IntegrationModule.getBinaryImage()",
    "String IntegrationModule.getCode()",
    "String IntegrationModule.getConfigDetails()",
    "String IntegrationModule.getConfigurable()",
    "String IntegrationModule.getConfiguration()",
    "Map IntegrationModule.getDetails()",
    "String IntegrationModule.getImage()",
    "String IntegrationModule.getModule()",
    "Map IntegrationModule.getModuleConfigs()",
    "String IntegrationModule.getRegions()",
    "Set IntegrationModule.getRegionsSet()",
    "String IntegrationModule.getType()",
    "boolean IntegrationModule.isCustomModule()",
    "void IntegrationModule.setAuditSection(AuditSection)",
    "void IntegrationModule.setBinaryImage(String)",
    "void IntegrationModule.setCode(String)",
    "void IntegrationModule.setConfigDetails(String)",
    "void IntegrationModule.setConfigurable(String)",
    "void IntegrationModule.setConfiguration(String)",
    "void IntegrationModule.setCustomModule(boolean)",
    "void IntegrationModule.setDetails(Map)",
    "void IntegrationModule.setId(Long)",
    "void IntegrationModule.setImage(String)",
    "void IntegrationModule.setModule(String)",
    "void IntegrationModule.setModuleConfigs(Map)",
    "void IntegrationModule.setRegions(String)",
    "void IntegrationModule.setRegionsSet(Set)",
    "void IntegrationModule.setType(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    IntegrationModule integrationModule = new IntegrationModule();

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    // Act
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("Binary Image");
    integrationModule.setCode("Code");
    integrationModule.setConfigDetails("Config Details");
    integrationModule.setConfigurable("Configurable");
    integrationModule.setConfiguration("Configuration");
    integrationModule.setCustomModule(true);
    HashMap<String, String> details = new HashMap<>();
    integrationModule.setDetails(details);
    integrationModule.setId(1L);
    integrationModule.setImage("Image");
    integrationModule.setModule("Module");
    HashMap<String, ModuleConfig> moduleConfigs = new HashMap<>();
    integrationModule.setModuleConfigs(moduleConfigs);
    integrationModule.setRegions("us-east-2");
    HashSet<String> regionsSet = new HashSet<>();
    integrationModule.setRegionsSet(regionsSet);
    integrationModule.setType("Type");
    AuditSection actualAuditSection = integrationModule.getAuditSection();
    String actualBinaryImage = integrationModule.getBinaryImage();
    String actualCode = integrationModule.getCode();
    String actualConfigDetails = integrationModule.getConfigDetails();
    String actualConfigurable = integrationModule.getConfigurable();
    String actualConfiguration = integrationModule.getConfiguration();
    Map<String, String> actualDetails = integrationModule.getDetails();
    String actualImage = integrationModule.getImage();
    String actualModule = integrationModule.getModule();
    Map<String, ModuleConfig> actualModuleConfigs = integrationModule.getModuleConfigs();
    String actualRegions = integrationModule.getRegions();
    Set<String> actualRegionsSet = integrationModule.getRegionsSet();
    String actualType = integrationModule.getType();

    // Assert
    assertEquals("Binary Image", actualBinaryImage);
    assertEquals("Code", actualCode);
    assertEquals("Config Details", actualConfigDetails);
    assertEquals("Configurable", actualConfigurable);
    assertEquals("Configuration", actualConfiguration);
    assertEquals("Image", actualImage);
    assertEquals("Module", actualModule);
    assertEquals("Type", actualType);
    assertEquals("us-east-2", actualRegions);
    assertTrue(integrationModule.isCustomModule());
    assertTrue(actualDetails.isEmpty());
    assertTrue(actualModuleConfigs.isEmpty());
    assertTrue(actualRegionsSet.isEmpty());
    assertSame(audit, actualAuditSection);
    assertSame(details, actualDetails);
    assertSame(moduleConfigs, actualModuleConfigs);
    assertSame(regionsSet, actualRegionsSet);
  }

  /**
   * Test {@link IntegrationModule#getId()}.
   *
   * <p>Method under test: {@link IntegrationModule#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Long IntegrationModule.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new IntegrationModule().getId());
  }

  /**
   * Test new {@link IntegrationModule} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link IntegrationModule}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IntegrationModule.<init>()"})
  public void testNewIntegrationModule() {
    // Arrange and Act
    IntegrationModule actualIntegrationModule = new IntegrationModule();

    // Assert
    assertNull(actualIntegrationModule.getId());
    assertNull(actualIntegrationModule.getBinaryImage());
    assertNull(actualIntegrationModule.getCode());
    assertNull(actualIntegrationModule.getConfigDetails());
    assertNull(actualIntegrationModule.getConfigurable());
    assertNull(actualIntegrationModule.getConfiguration());
    assertNull(actualIntegrationModule.getImage());
    assertNull(actualIntegrationModule.getModule());
    assertNull(actualIntegrationModule.getRegions());
    assertNull(actualIntegrationModule.getType());
    assertFalse(actualIntegrationModule.isCustomModule());
    assertTrue(actualIntegrationModule.isNew());
    assertTrue(actualIntegrationModule.getDetails().isEmpty());
    assertTrue(actualIntegrationModule.getModuleConfigs().isEmpty());
    assertTrue(actualIntegrationModule.getRegionsSet().isEmpty());
  }
}
