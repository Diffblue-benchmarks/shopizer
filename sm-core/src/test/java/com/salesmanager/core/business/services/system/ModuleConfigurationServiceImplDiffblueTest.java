package com.salesmanager.core.business.services.system;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.anyBoolean;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.system.ModuleConfigurationRepository;
import com.salesmanager.core.business.services.reference.loader.IntegrationModulesLoader;
import com.salesmanager.core.business.utils.CacheUtils;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.system.IntegrationModule;
import com.salesmanager.core.model.system.ModuleConfig;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import modules.commons.ModuleStarter;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ModuleConfigurationServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ModuleConfigurationServiceImplDiffblueTest {
  @MockBean(name = "cache")
  private CacheUtils cacheUtils;

  @MockBean private IntegrationModulesLoader integrationModulesLoader;

  @Autowired private List<ModuleStarter> list;

  @MockBean private ModuleConfigurationRepository moduleConfigurationRepository;

  @Autowired private ModuleConfigurationServiceImpl moduleConfigurationServiceImpl;

  @MockBean private ModuleStarter moduleStarter;

  /**
   * Test {@link ModuleConfigurationServiceImpl#getByCode(String)}.
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#getByCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"IntegrationModule ModuleConfigurationServiceImpl.getByCode(String)"})
  public void testGetByCode() {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("Binary Image");
    integrationModule.setCode("Code");
    integrationModule.setConfigDetails("Config Details");
    integrationModule.setConfigurable("Configurable");
    integrationModule.setConfiguration("Configuration");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("Image");
    integrationModule.setModule("Module");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("Type");
    when(moduleConfigurationRepository.findByCode(Mockito.<String>any()))
        .thenReturn(integrationModule);

    // Act
    IntegrationModule actualByCode = moduleConfigurationServiceImpl.getByCode("Module Code");

    // Assert
    verify(moduleConfigurationRepository).findByCode("Module Code");
    assertSame(integrationModule, actualByCode);
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}.
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ModuleConfigurationServiceImpl.getIntegrationModules(String)"})
  public void testGetIntegrationModules() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    when(moduleConfigurationRepository.findByModule(Mockito.<String>any()))
        .thenThrow(new RuntimeException());

    // Act
    List<IntegrationModule> actualIntegrationModules =
        moduleConfigurationServiceImpl.getIntegrationModules("Module");

    // Assert
    verify(moduleConfigurationRepository).findByModule("Module");
    verify(cacheUtils).getFromCache("INTEGRATION_MModule");
    assertNull(actualIntegrationModules);
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@link
   *       ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ModuleConfigurationServiceImpl.getIntegrationModules(String)"})
  public void testGetIntegrationModules_givenBeanNameCacheGetFromCacheReturnArrayList()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(new ArrayList<>());

    // Act
    List<IntegrationModule> actualIntegrationModules =
        moduleConfigurationServiceImpl.getIntegrationModules("Module");

    // Assert
    verify(cacheUtils).getFromCache("INTEGRATION_MModule");
    assertTrue(actualIntegrationModules.isEmpty());
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@code From Cache}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ModuleConfigurationServiceImpl.getIntegrationModules(String)"})
  public void testGetIntegrationModules_givenBeanNameCacheGetFromCacheReturnFromCache()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn("From Cache");

    // Act
    List<IntegrationModule> actualIntegrationModules =
        moduleConfigurationServiceImpl.getIntegrationModules("Module");

    // Assert
    verify(cacheUtils).getFromCache("INTEGRATION_MModule");
    assertNull(actualIntegrationModules);
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} throw {@link
   *       Exception#Exception()}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ModuleConfigurationServiceImpl.getIntegrationModules(String)"})
  public void testGetIntegrationModules_givenBeanNameCacheGetFromCacheThrowException()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenThrow(new Exception());

    // Act
    List<IntegrationModule> actualIntegrationModules =
        moduleConfigurationServiceImpl.getIntegrationModules("Module");

    // Assert
    verify(cacheUtils).getFromCache("INTEGRATION_MModule");
    assertNull(actualIntegrationModules);
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}.
   *
   * <ul>
   *   <li>Given {@link ModuleStarter} {@link ModuleStarter#getConfigurable()} return empty string.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ModuleConfigurationServiceImpl.getIntegrationModules(String)"})
  public void testGetIntegrationModules_givenModuleStarterGetConfigurableReturnEmptyString()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());
    when(moduleStarter.getConfigurable()).thenReturn("");
    when(moduleStarter.getLogo()).thenReturn("Logo");
    when(moduleStarter.getUniqueCode()).thenReturn("Unique Code");
    when(moduleStarter.getSupportedCountry()).thenReturn(new ArrayList<>());
    when(moduleConfigurationRepository.findByModule(Mockito.<String>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<IntegrationModule> actualIntegrationModules =
        moduleConfigurationServiceImpl.getIntegrationModules("Module");

    // Assert
    verify(moduleConfigurationRepository).findByModule("Module");
    verify(cacheUtils).getFromCache("INTEGRATION_MModule");
    verify(cacheUtils).putInCache(isA(Object.class), eq("INTEGRATION_MModule"));
    verify(moduleStarter).getConfigurable();
    verify(moduleStarter, atLeast(1)).getLogo();
    verify(moduleStarter).getSupportedCountry();
    verify(moduleStarter).getUniqueCode();
    assertEquals(1, actualIntegrationModules.size());
    IntegrationModule getResult = actualIntegrationModules.get(0);
    assertEquals("Logo", getResult.getBinaryImage());
    assertEquals("PAYMENT", getResult.getModule());
    assertEquals("Unique Code", getResult.getCode());
    assertNull(getResult.getId());
    assertNull(getResult.getConfigDetails());
    assertNull(getResult.getConfigurable());
    assertNull(getResult.getConfiguration());
    assertNull(getResult.getImage());
    assertNull(getResult.getRegions());
    assertNull(getResult.getType());
    assertFalse(getResult.isCustomModule());
    assertTrue(getResult.isNew());
    assertTrue(getResult.getRegionsSet().isEmpty());
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}.
   *
   * <ul>
   *   <li>Given {@link ModuleStarter} {@link ModuleStarter#getConfigurable()} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ModuleConfigurationServiceImpl.getIntegrationModules(String)"})
  public void testGetIntegrationModules_givenModuleStarterGetConfigurableReturnNull()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());
    when(moduleStarter.getConfigurable()).thenReturn(null);
    when(moduleStarter.getLogo()).thenReturn("Logo");
    when(moduleStarter.getUniqueCode()).thenReturn("Unique Code");
    when(moduleStarter.getSupportedCountry()).thenReturn(new ArrayList<>());
    when(moduleConfigurationRepository.findByModule(Mockito.<String>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<IntegrationModule> actualIntegrationModules =
        moduleConfigurationServiceImpl.getIntegrationModules("Module");

    // Assert
    verify(moduleConfigurationRepository).findByModule("Module");
    verify(cacheUtils).getFromCache("INTEGRATION_MModule");
    verify(cacheUtils).putInCache(isA(Object.class), eq("INTEGRATION_MModule"));
    verify(moduleStarter).getConfigurable();
    verify(moduleStarter, atLeast(1)).getLogo();
    verify(moduleStarter).getSupportedCountry();
    verify(moduleStarter).getUniqueCode();
    assertEquals(1, actualIntegrationModules.size());
    IntegrationModule getResult = actualIntegrationModules.get(0);
    assertEquals("Logo", getResult.getBinaryImage());
    assertEquals("PAYMENT", getResult.getModule());
    assertEquals("Unique Code", getResult.getCode());
    assertNull(getResult.getId());
    assertNull(getResult.getConfigDetails());
    assertNull(getResult.getConfigurable());
    assertNull(getResult.getConfiguration());
    assertNull(getResult.getImage());
    assertNull(getResult.getRegions());
    assertNull(getResult.getType());
    assertFalse(getResult.isCustomModule());
    assertTrue(getResult.isNew());
    assertTrue(getResult.getRegionsSet().isEmpty());
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}.
   *
   * <ul>
   *   <li>Given {@link ModuleStarter} {@link ModuleStarter#getConfigurable()} return space.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ModuleConfigurationServiceImpl.getIntegrationModules(String)"})
  public void testGetIntegrationModules_givenModuleStarterGetConfigurableReturnSpace()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());
    when(moduleStarter.getConfigurable()).thenReturn(" ");
    when(moduleStarter.getLogo()).thenReturn("Logo");
    when(moduleStarter.getUniqueCode()).thenReturn("Unique Code");
    when(moduleStarter.getSupportedCountry()).thenReturn(new ArrayList<>());
    when(moduleConfigurationRepository.findByModule(Mockito.<String>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<IntegrationModule> actualIntegrationModules =
        moduleConfigurationServiceImpl.getIntegrationModules("Module");

    // Assert
    verify(moduleConfigurationRepository).findByModule("Module");
    verify(cacheUtils).getFromCache("INTEGRATION_MModule");
    verify(cacheUtils).putInCache(isA(Object.class), eq("INTEGRATION_MModule"));
    verify(moduleStarter).getConfigurable();
    verify(moduleStarter, atLeast(1)).getLogo();
    verify(moduleStarter).getSupportedCountry();
    verify(moduleStarter).getUniqueCode();
    assertEquals(1, actualIntegrationModules.size());
    IntegrationModule getResult = actualIntegrationModules.get(0);
    assertEquals("Logo", getResult.getBinaryImage());
    assertEquals("PAYMENT", getResult.getModule());
    assertEquals("Unique Code", getResult.getCode());
    assertNull(getResult.getId());
    assertNull(getResult.getConfigDetails());
    assertNull(getResult.getConfigurable());
    assertNull(getResult.getConfiguration());
    assertNull(getResult.getImage());
    assertNull(getResult.getRegions());
    assertNull(getResult.getType());
    assertFalse(getResult.isCustomModule());
    assertTrue(getResult.isNew());
    assertTrue(getResult.getRegionsSet().isEmpty());
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}.
   *
   * <ul>
   *   <li>Given {@link ModuleStarter} {@link ModuleStarter#getUniqueCode()} throw {@link
   *       RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ModuleConfigurationServiceImpl.getIntegrationModules(String)"})
  public void testGetIntegrationModules_givenModuleStarterGetUniqueCodeThrowRuntimeException()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    when(moduleStarter.getUniqueCode()).thenThrow(new RuntimeException());
    when(moduleConfigurationRepository.findByModule(Mockito.<String>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<IntegrationModule> actualIntegrationModules =
        moduleConfigurationServiceImpl.getIntegrationModules("Module");

    // Assert
    verify(moduleConfigurationRepository).findByModule("Module");
    verify(cacheUtils).getFromCache("INTEGRATION_MModule");
    verify(moduleStarter).getUniqueCode();
    assertTrue(actualIntegrationModules.isEmpty());
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}.
   *
   * <ul>
   *   <li>Then return {@link ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ModuleConfigurationServiceImpl.getIntegrationModules(String)"})
  public void testGetIntegrationModules_thenReturnArrayList() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");
    IntegrationModule integrationModule = mock(IntegrationModule.class);
    when(integrationModule.getRegions()).thenReturn("us-east-2");
    doNothing().when(integrationModule).setAuditSection(Mockito.<AuditSection>any());
    doNothing().when(integrationModule).setBinaryImage(Mockito.<String>any());
    doNothing().when(integrationModule).setCode(Mockito.<String>any());
    doNothing().when(integrationModule).setConfigDetails(Mockito.<String>any());
    doNothing().when(integrationModule).setConfigurable(Mockito.<String>any());
    doNothing().when(integrationModule).setConfiguration(Mockito.<String>any());
    doNothing().when(integrationModule).setCustomModule(anyBoolean());
    doNothing().when(integrationModule).setDetails(Mockito.<Map<String, String>>any());
    doNothing().when(integrationModule).setId(Mockito.<Long>any());
    doNothing().when(integrationModule).setImage(Mockito.<String>any());
    doNothing().when(integrationModule).setModule(Mockito.<String>any());
    doNothing().when(integrationModule).setModuleConfigs(Mockito.<Map<String, ModuleConfig>>any());
    doNothing().when(integrationModule).setRegions(Mockito.<String>any());
    doNothing().when(integrationModule).setRegionsSet(Mockito.<Set<String>>any());
    doNothing().when(integrationModule).setType(Mockito.<String>any());
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("getIntegrationModules()");
    integrationModule.setCode("getIntegrationModules()");
    integrationModule.setConfigDetails("getIntegrationModules()");
    integrationModule.setConfigurable("getIntegrationModules()");
    integrationModule.setConfiguration("getIntegrationModules()");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("getIntegrationModules()");
    integrationModule.setModule("getIntegrationModules()");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("getIntegrationModules()");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(moduleConfigurationRepository.findByModule(Mockito.<String>any()))
        .thenReturn(integrationModuleList);

    // Act
    List<IntegrationModule> actualIntegrationModules =
        moduleConfigurationServiceImpl.getIntegrationModules("Module");

    // Assert
    verify(moduleConfigurationRepository).findByModule("Module");
    verify(cacheUtils).getFromCache("INTEGRATION_MModule");
    verify(integrationModule).getRegions();
    verify(integrationModule).setAuditSection(isA(AuditSection.class));
    verify(integrationModule).setBinaryImage("getIntegrationModules()");
    verify(integrationModule).setCode("getIntegrationModules()");
    verify(integrationModule).setConfigDetails("getIntegrationModules()");
    verify(integrationModule).setConfigurable("getIntegrationModules()");
    verify(integrationModule).setConfiguration("getIntegrationModules()");
    verify(integrationModule).setCustomModule(true);
    verify(integrationModule).setDetails(isA(Map.class));
    verify(integrationModule).setId(1L);
    verify(integrationModule).setImage("getIntegrationModules()");
    verify(integrationModule).setModule("getIntegrationModules()");
    verify(integrationModule).setModuleConfigs(isA(Map.class));
    verify(integrationModule).setRegions("us-east-2");
    verify(integrationModule).setRegionsSet(isA(Set.class));
    verify(integrationModule).setType("getIntegrationModules()");
    assertEquals(1, actualIntegrationModules.size());
    assertSame(integrationModuleList, actualIntegrationModules);
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}.
   *
   * <ul>
   *   <li>Then return first BinaryImage is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ModuleConfigurationServiceImpl.getIntegrationModules(String)"})
  public void testGetIntegrationModules_thenReturnFirstBinaryImageIsNull() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());
    when(moduleStarter.getConfigurable()).thenReturn("Configurable");
    when(moduleStarter.getLogo()).thenReturn(null);
    when(moduleStarter.getUniqueCode()).thenReturn("Unique Code");
    when(moduleStarter.getSupportedCountry()).thenReturn(new ArrayList<>());
    when(moduleConfigurationRepository.findByModule(Mockito.<String>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<IntegrationModule> actualIntegrationModules =
        moduleConfigurationServiceImpl.getIntegrationModules("Module");

    // Assert
    verify(moduleConfigurationRepository).findByModule("Module");
    verify(cacheUtils).getFromCache("INTEGRATION_MModule");
    verify(cacheUtils).putInCache(isA(Object.class), eq("INTEGRATION_MModule"));
    verify(moduleStarter, atLeast(1)).getConfigurable();
    verify(moduleStarter).getLogo();
    verify(moduleStarter).getSupportedCountry();
    verify(moduleStarter).getUniqueCode();
    assertEquals(1, actualIntegrationModules.size());
    IntegrationModule getResult = actualIntegrationModules.get(0);
    assertEquals("Configurable", getResult.getConfigurable());
    assertEquals("PAYMENT", getResult.getModule());
    assertEquals("Unique Code", getResult.getCode());
    assertNull(getResult.getId());
    assertNull(getResult.getBinaryImage());
    assertNull(getResult.getConfigDetails());
    assertNull(getResult.getConfiguration());
    assertNull(getResult.getImage());
    assertNull(getResult.getRegions());
    assertNull(getResult.getType());
    assertFalse(getResult.isCustomModule());
    assertTrue(getResult.isNew());
    assertTrue(getResult.getRegionsSet().isEmpty());
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}.
   *
   * <ul>
   *   <li>Then return first Configurable is {@code Configurable}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ModuleConfigurationServiceImpl.getIntegrationModules(String)"})
  public void testGetIntegrationModules_thenReturnFirstConfigurableIsConfigurable()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());
    when(moduleStarter.getConfigurable()).thenReturn("Configurable");
    when(moduleStarter.getLogo()).thenReturn("Logo");
    when(moduleStarter.getUniqueCode()).thenReturn("Unique Code");
    when(moduleStarter.getSupportedCountry()).thenReturn(new ArrayList<>());
    when(moduleConfigurationRepository.findByModule(Mockito.<String>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<IntegrationModule> actualIntegrationModules =
        moduleConfigurationServiceImpl.getIntegrationModules("Module");

    // Assert
    verify(moduleConfigurationRepository).findByModule("Module");
    verify(cacheUtils).getFromCache("INTEGRATION_MModule");
    verify(cacheUtils).putInCache(isA(Object.class), eq("INTEGRATION_MModule"));
    verify(moduleStarter, atLeast(1)).getConfigurable();
    verify(moduleStarter, atLeast(1)).getLogo();
    verify(moduleStarter).getSupportedCountry();
    verify(moduleStarter).getUniqueCode();
    assertEquals(1, actualIntegrationModules.size());
    IntegrationModule getResult = actualIntegrationModules.get(0);
    assertEquals("Configurable", getResult.getConfigurable());
    assertEquals("Logo", getResult.getBinaryImage());
    assertEquals("PAYMENT", getResult.getModule());
    assertEquals("Unique Code", getResult.getCode());
    assertNull(getResult.getId());
    assertNull(getResult.getConfigDetails());
    assertNull(getResult.getConfiguration());
    assertNull(getResult.getImage());
    assertNull(getResult.getRegions());
    assertNull(getResult.getType());
    assertFalse(getResult.isCustomModule());
    assertTrue(getResult.isNew());
    assertTrue(getResult.getRegionsSet().isEmpty());
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}.
   *
   * <ul>
   *   <li>Then return first is {@link IntegrationModule} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ModuleConfigurationServiceImpl.getIntegrationModules(String)"})
  public void testGetIntegrationModules_thenReturnFirstIsIntegrationModule() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("getIntegrationModules()");
    integrationModule.setCode("getIntegrationModules()");
    integrationModule.setConfigDetails("getIntegrationModules()");
    integrationModule.setConfigurable("getIntegrationModules()");
    integrationModule.setConfiguration("getIntegrationModules()");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("getIntegrationModules()");
    integrationModule.setModule("getIntegrationModules()");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("getIntegrationModules()");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(moduleConfigurationRepository.findByModule(Mockito.<String>any()))
        .thenReturn(integrationModuleList);

    // Act
    List<IntegrationModule> actualIntegrationModules =
        moduleConfigurationServiceImpl.getIntegrationModules("Module");

    // Assert
    verify(moduleConfigurationRepository).findByModule("Module");
    verify(cacheUtils).getFromCache("INTEGRATION_MModule");
    assertEquals(1, actualIntegrationModules.size());
    assertSame(integrationModule, actualIntegrationModules.get(0));
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}.
   *
   * <ul>
   *   <li>Then return first Regions is {@code [PAYMENT]}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#getIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ModuleConfigurationServiceImpl.getIntegrationModules(String)"})
  public void testGetIntegrationModules_thenReturnFirstRegionsIsPayment() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());

    ArrayList<String> stringList = new ArrayList<>();
    stringList.add("PAYMENT");
    when(moduleStarter.getConfigurable()).thenReturn("Configurable");
    when(moduleStarter.getLogo()).thenReturn("Logo");
    when(moduleStarter.getUniqueCode()).thenReturn("Unique Code");
    when(moduleStarter.getSupportedCountry()).thenReturn(stringList);
    when(moduleConfigurationRepository.findByModule(Mockito.<String>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<IntegrationModule> actualIntegrationModules =
        moduleConfigurationServiceImpl.getIntegrationModules("Module");

    // Assert
    verify(moduleConfigurationRepository).findByModule("Module");
    verify(cacheUtils).getFromCache("INTEGRATION_MModule");
    verify(cacheUtils).putInCache(isA(Object.class), eq("INTEGRATION_MModule"));
    verify(moduleStarter, atLeast(1)).getConfigurable();
    verify(moduleStarter, atLeast(1)).getLogo();
    verify(moduleStarter, atLeast(1)).getSupportedCountry();
    verify(moduleStarter).getUniqueCode();
    assertEquals(1, actualIntegrationModules.size());
    IntegrationModule getResult = actualIntegrationModules.get(0);
    assertEquals("Configurable", getResult.getConfigurable());
    assertEquals("[PAYMENT]", getResult.getRegions());
    Set<String> regionsSet = getResult.getRegionsSet();
    assertEquals(1, regionsSet.size());
    assertTrue(regionsSet.contains("PAYMENT"));
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}.
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ModuleConfigurationServiceImpl.createOrUpdateModule(String)"})
  public void testCreateOrUpdateModule() throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("Binary Image");
    integrationModule.setCode("Code");
    integrationModule.setConfigDetails("Config Details");
    integrationModule.setConfigurable("Configurable");
    integrationModule.setConfiguration("Configuration");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("Image");
    integrationModule.setModule("Module");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("Type");
    when(integrationModulesLoader.loadModule(Mockito.<Map<Object, Object>>any()))
        .thenReturn(integrationModule);
    when(moduleConfigurationRepository.findByCode(Mockito.<String>any()))
        .thenThrow(new RuntimeException());
    JsonMapper buildResult = JsonMapper.builder().findAndAddModules().build();

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            moduleConfigurationServiceImpl.createOrUpdateModule(
                buildResult.writeValueAsString(new HashMap<>())));
    verify(moduleConfigurationRepository).findByCode("Code");
    verify(integrationModulesLoader).loadModule(isA(Map.class));
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}.
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ModuleConfigurationServiceImpl.createOrUpdateModule(String)"})
  public void testCreateOrUpdateModule2() throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("Binary Image");
    integrationModule.setCode("Code");
    integrationModule.setConfigDetails("Config Details");
    integrationModule.setConfigurable("Configurable");
    integrationModule.setConfiguration("Configuration");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("Image");
    integrationModule.setModule("Module");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("Type");
    when(integrationModulesLoader.loadModule(Mockito.<Map<Object, Object>>any()))
        .thenReturn(integrationModule);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule2 = new IntegrationModule();
    integrationModule2.setAuditSection(audit2);
    integrationModule2.setBinaryImage("Binary Image");
    integrationModule2.setCode("Code");
    integrationModule2.setConfigDetails("Config Details");
    integrationModule2.setConfigurable("Configurable");
    integrationModule2.setConfiguration("Configuration");
    integrationModule2.setCustomModule(true);
    integrationModule2.setDetails(new HashMap<>());
    integrationModule2.setId(1L);
    integrationModule2.setImage("Image");
    integrationModule2.setModule("Module");
    integrationModule2.setModuleConfigs(new HashMap<>());
    integrationModule2.setRegions("us-east-2");
    integrationModule2.setRegionsSet(new HashSet<>());
    integrationModule2.setType("Type");
    doThrow(new RuntimeException())
        .when(moduleConfigurationRepository)
        .delete(Mockito.<IntegrationModule>any());
    when(moduleConfigurationRepository.findByCode(Mockito.<String>any()))
        .thenReturn(integrationModule2);
    JsonMapper buildResult = JsonMapper.builder().findAndAddModules().build();

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            moduleConfigurationServiceImpl.createOrUpdateModule(
                buildResult.writeValueAsString(new HashMap<>())));
    verify(moduleConfigurationRepository).findByCode("Code");
    verify(integrationModulesLoader).loadModule(isA(Map.class));
    verify(moduleConfigurationRepository).delete(isA(IntegrationModule.class));
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}.
   *
   * <ul>
   *   <li>Given {@link IntegrationModulesLoader} {@link IntegrationModulesLoader#loadModule(Map)}
   *       throw {@link Exception#Exception()}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ModuleConfigurationServiceImpl.createOrUpdateModule(String)"})
  public void testCreateOrUpdateModule_givenIntegrationModulesLoaderLoadModuleThrowException()
      throws Exception {
    // Arrange
    when(integrationModulesLoader.loadModule(Mockito.<Map<Object, Object>>any()))
        .thenThrow(new Exception());
    JsonMapper buildResult = JsonMapper.builder().findAndAddModules().build();

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            moduleConfigurationServiceImpl.createOrUpdateModule(
                buildResult.writeValueAsString(new HashMap<>())));
    verify(integrationModulesLoader).loadModule(isA(Map.class));
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}.
   *
   * <ul>
   *   <li>Given {@link IntegrationModulesLoader}.
   *   <li>When {@code Json}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ModuleConfigurationServiceImpl.createOrUpdateModule(String)"})
  public void testCreateOrUpdateModule_givenIntegrationModulesLoader_whenJson()
      throws ServiceException {
    // Arrange, Act and Assert
    assertThrows(
        ServiceException.class, () -> moduleConfigurationServiceImpl.createOrUpdateModule("Json"));
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}.
   *
   * <ul>
   *   <li>Given {@link IntegrationModulesLoader}.
   *   <li>When {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ModuleConfigurationServiceImpl.createOrUpdateModule(String)"})
  public void testCreateOrUpdateModule_givenIntegrationModulesLoader_whenNull()
      throws ServiceException {
    // Arrange, Act and Assert
    assertThrows(
        ServiceException.class, () -> moduleConfigurationServiceImpl.createOrUpdateModule(null));
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}.
   *
   * <ul>
   *   <li>Then calls {@link IntegrationModule#getCode()}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ModuleConfigurationServiceImpl.createOrUpdateModule(String)"})
  public void testCreateOrUpdateModule_thenCallsGetCode() throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");
    IntegrationModule integrationModule = mock(IntegrationModule.class);
    when(integrationModule.getCode()).thenReturn("Code");
    doNothing().when(integrationModule).setAuditSection(Mockito.<AuditSection>any());
    doNothing().when(integrationModule).setBinaryImage(Mockito.<String>any());
    doNothing().when(integrationModule).setCode(Mockito.<String>any());
    doNothing().when(integrationModule).setConfigDetails(Mockito.<String>any());
    doNothing().when(integrationModule).setConfigurable(Mockito.<String>any());
    doNothing().when(integrationModule).setConfiguration(Mockito.<String>any());
    doNothing().when(integrationModule).setCustomModule(anyBoolean());
    doNothing().when(integrationModule).setDetails(Mockito.<Map<String, String>>any());
    doNothing().when(integrationModule).setId(Mockito.<Long>any());
    doNothing().when(integrationModule).setImage(Mockito.<String>any());
    doNothing().when(integrationModule).setModule(Mockito.<String>any());
    doNothing().when(integrationModule).setModuleConfigs(Mockito.<Map<String, ModuleConfig>>any());
    doNothing().when(integrationModule).setRegions(Mockito.<String>any());
    doNothing().when(integrationModule).setRegionsSet(Mockito.<Set<String>>any());
    doNothing().when(integrationModule).setType(Mockito.<String>any());
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("Binary Image");
    integrationModule.setCode("Code");
    integrationModule.setConfigDetails("Config Details");
    integrationModule.setConfigurable("Configurable");
    integrationModule.setConfiguration("Configuration");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("Image");
    integrationModule.setModule("Module");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("Type");
    when(integrationModulesLoader.loadModule(Mockito.<Map<Object, Object>>any()))
        .thenReturn(integrationModule);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule2 = new IntegrationModule();
    integrationModule2.setAuditSection(audit2);
    integrationModule2.setBinaryImage("Binary Image");
    integrationModule2.setCode("Code");
    integrationModule2.setConfigDetails("Config Details");
    integrationModule2.setConfigurable("Configurable");
    integrationModule2.setConfiguration("Configuration");
    integrationModule2.setCustomModule(true);
    integrationModule2.setDetails(new HashMap<>());
    integrationModule2.setId(1L);
    integrationModule2.setImage("Image");
    integrationModule2.setModule("Module");
    integrationModule2.setModuleConfigs(new HashMap<>());
    integrationModule2.setRegions("us-east-2");
    integrationModule2.setRegionsSet(new HashSet<>());
    integrationModule2.setType("Type");

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule3 = new IntegrationModule();
    integrationModule3.setAuditSection(audit3);
    integrationModule3.setBinaryImage("Binary Image");
    integrationModule3.setCode("Code");
    integrationModule3.setConfigDetails("Config Details");
    integrationModule3.setConfigurable("Configurable");
    integrationModule3.setConfiguration("Configuration");
    integrationModule3.setCustomModule(true);
    integrationModule3.setDetails(new HashMap<>());
    integrationModule3.setId(1L);
    integrationModule3.setImage("Image");
    integrationModule3.setModule("Module");
    integrationModule3.setModuleConfigs(new HashMap<>());
    integrationModule3.setRegions("us-east-2");
    integrationModule3.setRegionsSet(new HashSet<>());
    integrationModule3.setType("Type");
    doNothing().when(moduleConfigurationRepository).delete(Mockito.<IntegrationModule>any());
    when(moduleConfigurationRepository.findByCode(Mockito.<String>any()))
        .thenReturn(integrationModule2);
    when(moduleConfigurationRepository.saveAndFlush(Mockito.<IntegrationModule>any()))
        .thenReturn(integrationModule3);
    JsonMapper buildResult = JsonMapper.builder().findAndAddModules().build();

    // Act
    moduleConfigurationServiceImpl.createOrUpdateModule(
        buildResult.writeValueAsString(new HashMap<>()));

    // Assert
    verify(moduleConfigurationRepository).findByCode("Code");
    verify(integrationModulesLoader).loadModule(isA(Map.class));
    verify(integrationModule).getCode();
    verify(integrationModule).setAuditSection(isA(AuditSection.class));
    verify(integrationModule).setBinaryImage("Binary Image");
    verify(integrationModule).setCode("Code");
    verify(integrationModule).setConfigDetails("Config Details");
    verify(integrationModule).setConfigurable("Configurable");
    verify(integrationModule).setConfiguration("Configuration");
    verify(integrationModule).setCustomModule(true);
    verify(integrationModule).setDetails(isA(Map.class));
    verify(integrationModule).setId(1L);
    verify(integrationModule).setImage("Image");
    verify(integrationModule).setModule("Module");
    verify(integrationModule).setModuleConfigs(isA(Map.class));
    verify(integrationModule).setRegions("us-east-2");
    verify(integrationModule).setRegionsSet(isA(Set.class));
    verify(integrationModule).setType("Type");
    verify(moduleConfigurationRepository).saveAndFlush(isA(IntegrationModule.class));
    verify(moduleConfigurationRepository).delete(isA(IntegrationModule.class));
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}.
   *
   * <ul>
   *   <li>Then calls {@link ModuleConfigurationRepository#saveAndFlush(Object)}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ModuleConfigurationServiceImpl.createOrUpdateModule(String)"})
  public void testCreateOrUpdateModule_thenCallsSaveAndFlush() throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("Binary Image");
    integrationModule.setCode("Code");
    integrationModule.setConfigDetails("Config Details");
    integrationModule.setConfigurable("Configurable");
    integrationModule.setConfiguration("Configuration");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("Image");
    integrationModule.setModule("Module");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("Type");
    when(integrationModulesLoader.loadModule(Mockito.<Map<Object, Object>>any()))
        .thenReturn(integrationModule);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule2 = new IntegrationModule();
    integrationModule2.setAuditSection(audit2);
    integrationModule2.setBinaryImage("Binary Image");
    integrationModule2.setCode("Code");
    integrationModule2.setConfigDetails("Config Details");
    integrationModule2.setConfigurable("Configurable");
    integrationModule2.setConfiguration("Configuration");
    integrationModule2.setCustomModule(true);
    integrationModule2.setDetails(new HashMap<>());
    integrationModule2.setId(1L);
    integrationModule2.setImage("Image");
    integrationModule2.setModule("Module");
    integrationModule2.setModuleConfigs(new HashMap<>());
    integrationModule2.setRegions("us-east-2");
    integrationModule2.setRegionsSet(new HashSet<>());
    integrationModule2.setType("Type");

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule3 = new IntegrationModule();
    integrationModule3.setAuditSection(audit3);
    integrationModule3.setBinaryImage("Binary Image");
    integrationModule3.setCode("Code");
    integrationModule3.setConfigDetails("Config Details");
    integrationModule3.setConfigurable("Configurable");
    integrationModule3.setConfiguration("Configuration");
    integrationModule3.setCustomModule(true);
    integrationModule3.setDetails(new HashMap<>());
    integrationModule3.setId(1L);
    integrationModule3.setImage("Image");
    integrationModule3.setModule("Module");
    integrationModule3.setModuleConfigs(new HashMap<>());
    integrationModule3.setRegions("us-east-2");
    integrationModule3.setRegionsSet(new HashSet<>());
    integrationModule3.setType("Type");
    doNothing().when(moduleConfigurationRepository).delete(Mockito.<IntegrationModule>any());
    when(moduleConfigurationRepository.findByCode(Mockito.<String>any()))
        .thenReturn(integrationModule2);
    when(moduleConfigurationRepository.saveAndFlush(Mockito.<IntegrationModule>any()))
        .thenReturn(integrationModule3);
    JsonMapper buildResult = JsonMapper.builder().findAndAddModules().build();

    // Act
    moduleConfigurationServiceImpl.createOrUpdateModule(
        buildResult.writeValueAsString(new HashMap<>()));

    // Assert
    verify(moduleConfigurationRepository).findByCode("Code");
    verify(integrationModulesLoader).loadModule(isA(Map.class));
    verify(moduleConfigurationRepository).saveAndFlush(isA(IntegrationModule.class));
    verify(moduleConfigurationRepository).delete(isA(IntegrationModule.class));
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}.
   *
   * <ul>
   *   <li>When {@code 42}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ModuleConfigurationServiceImpl.createOrUpdateModule(String)"})
  public void testCreateOrUpdateModule_when42() throws ServiceException {
    // Arrange, Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            new ModuleConfigurationServiceImpl(mock(ModuleConfigurationRepository.class))
                .createOrUpdateModule("42"));
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}.
   *
   * <ul>
   *   <li>When {@code 42Json}.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ModuleConfigurationServiceImpl.createOrUpdateModule(String)"})
  public void testCreateOrUpdateModule_when42Json() throws ServiceException {
    // Arrange, Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            new ModuleConfigurationServiceImpl(mock(ModuleConfigurationRepository.class))
                .createOrUpdateModule("42Json"));
  }

  /**
   * Test {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}.
   *
   * <ul>
   *   <li>When empty string.
   * </ul>
   *
   * <p>Method under test: {@link ModuleConfigurationServiceImpl#createOrUpdateModule(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ModuleConfigurationServiceImpl.createOrUpdateModule(String)"})
  public void testCreateOrUpdateModule_whenEmptyString() throws ServiceException {
    // Arrange, Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            new ModuleConfigurationServiceImpl(mock(ModuleConfigurationRepository.class))
                .createOrUpdateModule(""));
  }
}
