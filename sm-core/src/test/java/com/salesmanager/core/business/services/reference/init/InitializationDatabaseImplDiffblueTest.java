package com.salesmanager.core.business.services.reference.init;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.catalog.product.manufacturer.ManufacturerService;
import com.salesmanager.core.business.services.catalog.product.type.ProductTypeService;
import com.salesmanager.core.business.services.merchant.MerchantStoreService;
import com.salesmanager.core.business.services.reference.country.CountryService;
import com.salesmanager.core.business.services.reference.currency.CurrencyService;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.business.services.reference.loader.IntegrationModulesLoader;
import com.salesmanager.core.business.services.reference.loader.ZonesLoader;
import com.salesmanager.core.business.services.reference.zone.ZoneService;
import com.salesmanager.core.business.services.system.ModuleConfigurationService;
import com.salesmanager.core.business.services.system.optin.OptinService;
import com.salesmanager.core.business.services.tax.TaxClassService;
import com.salesmanager.core.business.services.user.GroupService;
import com.salesmanager.core.business.services.user.PermissionService;
import com.salesmanager.core.model.catalog.product.manufacturer.Manufacturer;
import com.salesmanager.core.model.catalog.product.type.ProductType;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.country.CountryDescription;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.reference.zone.ZoneDescription;
import com.salesmanager.core.model.system.IntegrationModule;
import com.salesmanager.core.model.system.optin.Optin;
import com.salesmanager.core.model.tax.taxclass.TaxClass;
import com.salesmanager.core.model.user.Group;
import com.salesmanager.core.model.user.Permission;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {InitializationDatabaseImpl.class})
@DirtiesContext(classMode = ClassMode.AFTER_EACH_TEST_METHOD)
@RunWith(SpringJUnit4ClassRunner.class)
public class InitializationDatabaseImplDiffblueTest {
  @MockBean private CountryService countryService;

  @MockBean private CurrencyService currencyService;

  @MockBean private GroupService groupService;

  @Autowired private InitializationDatabaseImpl initializationDatabaseImpl;

  @MockBean private IntegrationModulesLoader integrationModulesLoader;

  @MockBean private LanguageService languageService;

  @MockBean private ManufacturerService manufacturerService;

  @MockBean private MerchantStoreService merchantStoreService;

  @MockBean private ModuleConfigurationService moduleConfigurationService;

  @MockBean private OptinService optinService;

  @MockBean private PermissionService permissionService;

  @MockBean private ProductTypeService productTypeService;

  @MockBean private TaxClassService taxClassService;

  @MockBean private ZoneService zoneService;

  @MockBean private ZonesLoader zonesLoader;

  /**
   * Test {@link InitializationDatabaseImpl#isEmpty()}.
   *
   * <ul>
   *   <li>Given {@link LanguageService} {@link LanguageService#count()} return three.
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#isEmpty()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean InitializationDatabaseImpl.isEmpty()"})
  public void testIsEmpty_givenLanguageServiceCountReturnThree_thenReturnFalse() {
    // Arrange
    when(languageService.count()).thenReturn(3L);

    // Act
    boolean actualIsEmptyResult = initializationDatabaseImpl.isEmpty();

    // Assert
    verify(languageService).count();
    assertFalse(actualIsEmptyResult);
  }

  /**
   * Test {@link InitializationDatabaseImpl#isEmpty()}.
   *
   * <ul>
   *   <li>Given {@link LanguageService} {@link LanguageService#count()} return zero.
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#isEmpty()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean InitializationDatabaseImpl.isEmpty()"})
  public void testIsEmpty_givenLanguageServiceCountReturnZero_thenReturnTrue() {
    // Arrange
    when(languageService.count()).thenReturn(0L);

    // Act
    boolean actualIsEmptyResult = initializationDatabaseImpl.isEmpty();

    // Assert
    verify(languageService).count();
    assertTrue(actualIsEmptyResult);
  }

  /**
   * Test {@link InitializationDatabaseImpl#isEmpty()}.
   *
   * <ul>
   *   <li>Then throw {@link IllegalArgumentException}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#isEmpty()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean InitializationDatabaseImpl.isEmpty()"})
  public void testIsEmpty_thenThrowIllegalArgumentException() {
    // Arrange
    when(languageService.count()).thenThrow(new IllegalArgumentException());

    // Act and Assert
    assertThrows(IllegalArgumentException.class, () -> initializationDatabaseImpl.isEmpty());
    verify(languageService).count();
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate() throws ServiceException {
    // Arrange
    doThrow(new IllegalArgumentException())
        .when(countryService)
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    doNothing().when(countryService).create(Mockito.<Country>any());
    doNothing().when(groupService).create(Mockito.<Group>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("AUTH");
    language.setId(1);
    language.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language);
    when(languageService.list()).thenReturn(languageList);
    doNothing().when(languageService).create(Mockito.<Language>any());
    doNothing().when(permissionService).create(Mockito.<Permission>any());

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class, () -> initializationDatabaseImpl.populate("Context Name"));
    verify(countryService).create(isA(Country.class));
    verify(languageService, atLeast(1)).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
    verify(languageService).list();
    verify(countryService).addCountryDescription(isA(Country.class), isA(CountryDescription.class));
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Given {@link ArrayList#ArrayList()} add {@link HashMap#HashMap()}.
   *   <li>Then calls {@link ModuleConfigurationService#create(SalesManagerEntity)}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_givenArrayListAddHashMap_thenCallsCreate() throws Exception {
    // Arrange
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());
    doNothing()
        .when(countryService)
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);
    doNothing().when(countryService).create(Mockito.<Country>any());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);
    when(currencyService.getByCode(Mockito.<String>any())).thenReturn(currency);
    doNothing().when(currencyService).create(Mockito.<Currency>any());
    doNothing().when(groupService).create(Mockito.<Group>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection2);
    language2.setCode("AUTH");
    language2.setId(1);
    language2.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language2);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);
    when(languageService.list()).thenReturn(languageList);
    doNothing().when(languageService).create(Mockito.<Language>any());
    doNothing().when(manufacturerService).create(Mockito.<Manufacturer>any());
    doNothing().when(merchantStoreService).create(Mockito.<MerchantStore>any());
    doNothing().when(moduleConfigurationService).create(Mockito.<IntegrationModule>any());

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("AUTH");
    integrationModule.setCode("AUTH");
    integrationModule.setConfigDetails("AUTH");
    integrationModule.setConfigurable("AUTH");
    integrationModule.setConfiguration("AUTH");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("AUTH");
    integrationModule.setModule("AUTH");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("AUTH");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(integrationModulesLoader.loadIntegrationModules(Mockito.<String>any()))
        .thenReturn(integrationModuleList);
    doNothing().when(optinService).create(Mockito.<Optin>any());
    doNothing().when(permissionService).create(Mockito.<Permission>any());
    doNothing().when(productTypeService).create(Mockito.<ProductType>any());
    doNothing().when(taxClassService).create(Mockito.<TaxClass>any());

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    when(zoneService.getByCode(Mockito.<String>any())).thenReturn(zone);

    ArrayList<Map<String, Zone>> mapList = new ArrayList<>();
    mapList.add(new HashMap<>());
    when(zonesLoader.loadIndividualZones()).thenReturn(mapList);
    when(zonesLoader.loadZones(Mockito.<String>any())).thenReturn(new HashMap<>());

    // Act
    initializationDatabaseImpl.populate("Context Name");

    // Assert
    verify(manufacturerService).create(isA(Manufacturer.class));
    verify(productTypeService).create(isA(ProductType.class));
    verify(merchantStoreService).create(isA(MerchantStore.class));
    verify(moduleConfigurationService).create(isA(IntegrationModule.class));
    verify(optinService).create(isA(Optin.class));
    verify(taxClassService).create(isA(TaxClass.class));
    verify(languageService, atLeast(1)).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
    verify(currencyService, atLeast(1)).create(Mockito.<Currency>any());
    verify(countryService, atLeast(1)).create(Mockito.<Country>any());
    verify(languageService).list();
    verify(countryService, atLeast(1))
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    verify(countryService).getByCode("CA");
    verify(currencyService).getByCode("CAD");
    verify(languageService).getByCode("en");
    verify(integrationModulesLoader).loadIntegrationModules("reference/integrationmodules.json");
    verify(zonesLoader).loadIndividualZones();
    verify(zonesLoader).loadZones("reference/zoneconfig.json");
    verify(zoneService).getByCode("QC");
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Given {@link ArrayList#ArrayList()} add {@link HashMap#HashMap()}.
   *   <li>Then calls {@link ModuleConfigurationService#create(SalesManagerEntity)}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_givenArrayListAddHashMap_thenCallsCreate2() throws Exception {
    // Arrange
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());
    doNothing()
        .when(countryService)
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);
    doNothing().when(countryService).create(Mockito.<Country>any());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);
    when(currencyService.getByCode(Mockito.<String>any())).thenReturn(currency);
    doNothing().when(currencyService).create(Mockito.<Currency>any());
    doNothing().when(groupService).create(Mockito.<Group>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection2);
    language2.setCode("AUTH");
    language2.setId(1);
    language2.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language2);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);
    when(languageService.list()).thenReturn(languageList);
    doNothing().when(languageService).create(Mockito.<Language>any());
    doNothing().when(manufacturerService).create(Mockito.<Manufacturer>any());
    doNothing().when(merchantStoreService).create(Mockito.<MerchantStore>any());
    doNothing().when(moduleConfigurationService).create(Mockito.<IntegrationModule>any());

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("AUTH");
    integrationModule.setCode("AUTH");
    integrationModule.setConfigDetails("AUTH");
    integrationModule.setConfigurable("AUTH");
    integrationModule.setConfiguration("AUTH");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("AUTH");
    integrationModule.setModule("AUTH");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("AUTH");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(integrationModulesLoader.loadIntegrationModules(Mockito.<String>any()))
        .thenReturn(integrationModuleList);
    doNothing().when(optinService).create(Mockito.<Optin>any());
    doNothing().when(permissionService).create(Mockito.<Permission>any());
    doNothing().when(productTypeService).create(Mockito.<ProductType>any());
    doNothing().when(taxClassService).create(Mockito.<TaxClass>any());

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    when(zoneService.getByCode(Mockito.<String>any())).thenReturn(zone);

    ArrayList<Map<String, Zone>> mapList = new ArrayList<>();
    mapList.add(new HashMap<>());
    mapList.add(new HashMap<>());
    when(zonesLoader.loadIndividualZones()).thenReturn(mapList);
    when(zonesLoader.loadZones(Mockito.<String>any())).thenReturn(new HashMap<>());

    // Act
    initializationDatabaseImpl.populate("Context Name");

    // Assert
    verify(manufacturerService).create(isA(Manufacturer.class));
    verify(productTypeService).create(isA(ProductType.class));
    verify(merchantStoreService).create(isA(MerchantStore.class));
    verify(moduleConfigurationService).create(isA(IntegrationModule.class));
    verify(optinService).create(isA(Optin.class));
    verify(taxClassService).create(isA(TaxClass.class));
    verify(languageService, atLeast(1)).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
    verify(currencyService, atLeast(1)).create(Mockito.<Currency>any());
    verify(countryService, atLeast(1)).create(Mockito.<Country>any());
    verify(languageService).list();
    verify(countryService, atLeast(1))
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    verify(countryService).getByCode("CA");
    verify(currencyService).getByCode("CAD");
    verify(languageService).getByCode("en");
    verify(integrationModulesLoader).loadIntegrationModules("reference/integrationmodules.json");
    verify(zonesLoader).loadIndividualZones();
    verify(zonesLoader).loadZones("reference/zoneconfig.json");
    verify(zoneService).getByCode("QC");
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Given {@link CountryService}.
   *   <li>Then throw {@link IllegalArgumentException}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_givenCountryService_thenThrowIllegalArgumentException()
      throws ServiceException {
    // Arrange
    doThrow(new IllegalArgumentException())
        .when(permissionService)
        .create(Mockito.<Permission>any());

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class, () -> initializationDatabaseImpl.populate("Context Name"));
    verify(permissionService).create(isA(Permission.class));
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Given {@link ModuleConfigurationService} {@link
   *       ModuleConfigurationService#create(SalesManagerEntity)} does nothing.
   *   <li>Then calls {@link ModuleConfigurationService#create(SalesManagerEntity)}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_givenModuleConfigurationServiceCreateDoesNothing_thenCallsCreate()
      throws Exception {
    // Arrange
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());
    doNothing()
        .when(countryService)
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);
    doNothing().when(countryService).create(Mockito.<Country>any());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);
    when(currencyService.getByCode(Mockito.<String>any())).thenReturn(currency);
    doNothing().when(currencyService).create(Mockito.<Currency>any());
    doNothing().when(groupService).create(Mockito.<Group>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection2);
    language2.setCode("AUTH");
    language2.setId(1);
    language2.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language2);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);
    when(languageService.list()).thenReturn(languageList);
    doNothing().when(languageService).create(Mockito.<Language>any());
    doNothing().when(manufacturerService).create(Mockito.<Manufacturer>any());
    doNothing().when(merchantStoreService).create(Mockito.<MerchantStore>any());
    doNothing().when(moduleConfigurationService).create(Mockito.<IntegrationModule>any());

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("AUTH");
    integrationModule.setCode("AUTH");
    integrationModule.setConfigDetails("AUTH");
    integrationModule.setConfigurable("AUTH");
    integrationModule.setConfiguration("AUTH");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("AUTH");
    integrationModule.setModule("AUTH");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("AUTH");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(integrationModulesLoader.loadIntegrationModules(Mockito.<String>any()))
        .thenReturn(integrationModuleList);
    doNothing().when(optinService).create(Mockito.<Optin>any());
    doNothing().when(permissionService).create(Mockito.<Permission>any());
    doNothing().when(productTypeService).create(Mockito.<ProductType>any());
    doNothing().when(taxClassService).create(Mockito.<TaxClass>any());

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    when(zoneService.getByCode(Mockito.<String>any())).thenReturn(zone);
    when(zonesLoader.loadIndividualZones()).thenReturn(new ArrayList<>());
    when(zonesLoader.loadZones(Mockito.<String>any())).thenReturn(new HashMap<>());

    // Act
    initializationDatabaseImpl.populate("Context Name");

    // Assert
    verify(manufacturerService).create(isA(Manufacturer.class));
    verify(productTypeService).create(isA(ProductType.class));
    verify(merchantStoreService).create(isA(MerchantStore.class));
    verify(moduleConfigurationService).create(isA(IntegrationModule.class));
    verify(optinService).create(isA(Optin.class));
    verify(taxClassService).create(isA(TaxClass.class));
    verify(languageService, atLeast(1)).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
    verify(currencyService, atLeast(1)).create(Mockito.<Currency>any());
    verify(countryService, atLeast(1)).create(Mockito.<Country>any());
    verify(languageService).list();
    verify(countryService, atLeast(1))
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    verify(countryService).getByCode("CA");
    verify(currencyService).getByCode("CAD");
    verify(languageService).getByCode("en");
    verify(integrationModulesLoader).loadIntegrationModules("reference/integrationmodules.json");
    verify(zonesLoader).loadIndividualZones();
    verify(zonesLoader).loadZones("reference/zoneconfig.json");
    verify(zoneService).getByCode("QC");
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Given {@link ModuleConfigurationService}.
   *   <li>Then calls {@link ManufacturerService#create(SalesManagerEntity)}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_givenModuleConfigurationService_thenCallsCreate() throws Exception {
    // Arrange
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);
    doNothing().when(countryService).create(Mockito.<Country>any());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);
    when(currencyService.getByCode(Mockito.<String>any())).thenReturn(currency);
    doNothing().when(currencyService).create(Mockito.<Currency>any());
    doNothing().when(groupService).create(Mockito.<Group>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);
    when(languageService.list()).thenReturn(new ArrayList<>());
    doNothing().when(languageService).create(Mockito.<Language>any());
    doNothing().when(manufacturerService).create(Mockito.<Manufacturer>any());
    doNothing().when(merchantStoreService).create(Mockito.<MerchantStore>any());
    when(integrationModulesLoader.loadIntegrationModules(Mockito.<String>any()))
        .thenReturn(new ArrayList<>());
    doNothing().when(optinService).create(Mockito.<Optin>any());
    doNothing().when(permissionService).create(Mockito.<Permission>any());
    doNothing().when(productTypeService).create(Mockito.<ProductType>any());
    doNothing().when(taxClassService).create(Mockito.<TaxClass>any());

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    when(zoneService.getByCode(Mockito.<String>any())).thenReturn(zone);
    when(zonesLoader.loadIndividualZones()).thenReturn(new ArrayList<>());
    when(zonesLoader.loadZones(Mockito.<String>any())).thenReturn(new HashMap<>());

    // Act
    initializationDatabaseImpl.populate("Context Name");

    // Assert
    verify(manufacturerService).create(isA(Manufacturer.class));
    verify(productTypeService).create(isA(ProductType.class));
    verify(merchantStoreService).create(isA(MerchantStore.class));
    verify(optinService).create(isA(Optin.class));
    verify(taxClassService).create(isA(TaxClass.class));
    verify(languageService, atLeast(1)).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
    verify(currencyService, atLeast(1)).create(Mockito.<Currency>any());
    verify(countryService, atLeast(1)).create(Mockito.<Country>any());
    verify(languageService).list();
    verify(countryService).getByCode("CA");
    verify(currencyService).getByCode("CAD");
    verify(languageService).getByCode("en");
    verify(integrationModulesLoader).loadIntegrationModules("reference/integrationmodules.json");
    verify(zonesLoader).loadIndividualZones();
    verify(zonesLoader).loadZones("reference/zoneconfig.json");
    verify(zoneService).getByCode("QC");
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Given {@link ModuleConfigurationService}.
   *   <li>Then calls {@link ManufacturerService#create(SalesManagerEntity)}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_givenModuleConfigurationService_thenCallsCreate2() throws Exception {
    // Arrange
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());
    doNothing()
        .when(countryService)
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);
    doNothing().when(countryService).create(Mockito.<Country>any());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);
    when(currencyService.getByCode(Mockito.<String>any())).thenReturn(currency);
    doNothing().when(currencyService).create(Mockito.<Currency>any());
    doNothing().when(groupService).create(Mockito.<Group>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection2);
    language2.setCode("AUTH");
    language2.setId(1);
    language2.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language2);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);
    when(languageService.list()).thenReturn(languageList);
    doNothing().when(languageService).create(Mockito.<Language>any());
    doNothing().when(manufacturerService).create(Mockito.<Manufacturer>any());
    doNothing().when(merchantStoreService).create(Mockito.<MerchantStore>any());
    when(integrationModulesLoader.loadIntegrationModules(Mockito.<String>any()))
        .thenReturn(new ArrayList<>());
    doNothing().when(optinService).create(Mockito.<Optin>any());
    doNothing().when(permissionService).create(Mockito.<Permission>any());
    doNothing().when(productTypeService).create(Mockito.<ProductType>any());
    doNothing().when(taxClassService).create(Mockito.<TaxClass>any());

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    when(zoneService.getByCode(Mockito.<String>any())).thenReturn(zone);
    when(zonesLoader.loadIndividualZones()).thenReturn(new ArrayList<>());
    when(zonesLoader.loadZones(Mockito.<String>any())).thenReturn(new HashMap<>());

    // Act
    initializationDatabaseImpl.populate("Context Name");

    // Assert
    verify(manufacturerService).create(isA(Manufacturer.class));
    verify(productTypeService).create(isA(ProductType.class));
    verify(merchantStoreService).create(isA(MerchantStore.class));
    verify(optinService).create(isA(Optin.class));
    verify(taxClassService).create(isA(TaxClass.class));
    verify(languageService, atLeast(1)).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
    verify(currencyService, atLeast(1)).create(Mockito.<Currency>any());
    verify(countryService, atLeast(1)).create(Mockito.<Country>any());
    verify(languageService).list();
    verify(countryService, atLeast(1))
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    verify(countryService).getByCode("CA");
    verify(currencyService).getByCode("CAD");
    verify(languageService).getByCode("en");
    verify(integrationModulesLoader).loadIntegrationModules("reference/integrationmodules.json");
    verify(zonesLoader).loadIndividualZones();
    verify(zonesLoader).loadZones("reference/zoneconfig.json");
    verify(zoneService).getByCode("QC");
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Given {@link ProductTypeService} {@link ProductTypeService#create(SalesManagerEntity)}
   *       throw {@link IllegalArgumentException#IllegalArgumentException()}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_givenProductTypeServiceCreateThrowIllegalArgumentException()
      throws Exception {
    // Arrange
    doNothing().when(countryService).create(Mockito.<Country>any());
    doNothing().when(currencyService).create(Mockito.<Currency>any());
    doNothing().when(groupService).create(Mockito.<Group>any());
    when(languageService.list()).thenReturn(new ArrayList<>());
    doNothing().when(languageService).create(Mockito.<Language>any());
    doNothing().when(permissionService).create(Mockito.<Permission>any());
    doThrow(new IllegalArgumentException())
        .when(productTypeService)
        .create(Mockito.<ProductType>any());
    when(zonesLoader.loadIndividualZones()).thenReturn(new ArrayList<>());
    when(zonesLoader.loadZones(Mockito.<String>any())).thenReturn(new HashMap<>());

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class, () -> initializationDatabaseImpl.populate("Context Name"));
    verify(productTypeService).create(isA(ProductType.class));
    verify(languageService, atLeast(1)).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
    verify(currencyService, atLeast(1)).create(Mockito.<Currency>any());
    verify(countryService, atLeast(1)).create(Mockito.<Country>any());
    verify(languageService).list();
    verify(zonesLoader).loadIndividualZones();
    verify(zonesLoader).loadZones("reference/zoneconfig.json");
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Given {@link ZoneService} {@link ZoneService#addDescription(Zone, ZoneDescription)} does
   *       nothing.
   *   <li>Then calls {@link ZoneService#addDescription(Zone, ZoneDescription)}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_givenZoneServiceAddDescriptionDoesNothing_thenCallsAddDescription()
      throws Exception {
    // Arrange
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());
    doNothing()
        .when(countryService)
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);
    doNothing().when(countryService).create(Mockito.<Country>any());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);
    when(currencyService.getByCode(Mockito.<String>any())).thenReturn(currency);
    doNothing().when(currencyService).create(Mockito.<Currency>any());
    doNothing().when(groupService).create(Mockito.<Group>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection2);
    language2.setCode("AUTH");
    language2.setId(1);
    language2.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language2);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);
    when(languageService.list()).thenReturn(languageList);
    doNothing().when(languageService).create(Mockito.<Language>any());
    doNothing().when(manufacturerService).create(Mockito.<Manufacturer>any());
    doNothing().when(merchantStoreService).create(Mockito.<MerchantStore>any());
    doNothing().when(moduleConfigurationService).create(Mockito.<IntegrationModule>any());

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("AUTH");
    integrationModule.setCode("AUTH");
    integrationModule.setConfigDetails("AUTH");
    integrationModule.setConfigurable("AUTH");
    integrationModule.setConfiguration("AUTH");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("AUTH");
    integrationModule.setModule("AUTH");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("AUTH");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(integrationModulesLoader.loadIntegrationModules(Mockito.<String>any()))
        .thenReturn(integrationModuleList);
    doNothing().when(optinService).create(Mockito.<Optin>any());
    doNothing().when(permissionService).create(Mockito.<Permission>any());
    doNothing().when(productTypeService).create(Mockito.<ProductType>any());
    doNothing().when(taxClassService).create(Mockito.<TaxClass>any());

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    doNothing()
        .when(zoneService)
        .addDescription(Mockito.<Zone>any(), Mockito.<ZoneDescription>any());
    doNothing().when(zoneService).create(Mockito.<Zone>any());
    when(zoneService.getByCode(Mockito.<String>any())).thenReturn(zone);

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("AUTH");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("AUTH");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone3);
    country3.setId(1);
    country3.setIsoCode("AUTH");
    country3.setName("AUTH");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language language3 = new Language();
    language3.setAuditSection(auditSection4);
    language3.setCode("AUTH");
    language3.setId(1);
    language3.setSortOrder(1);

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("AUTH");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("AUTH");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone4);
    country4.setId(1);
    country4.setIsoCode("AUTH");
    country4.setName("AUTH");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("AUTH");
    zone2.setCountry(country4);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("AUTH");

    ZoneDescription zoneDescription = new ZoneDescription();
    zoneDescription.setAuditSection(auditSection3);
    zoneDescription.setDescription("The characteristics of someone or something");
    zoneDescription.setId(1L);
    zoneDescription.setLanguage(language3);
    zoneDescription.setName("AUTH");
    zoneDescription.setTitle("Dr");
    zoneDescription.setZone(zone2);

    ArrayList<ZoneDescription> descriptions = new ArrayList<>();
    descriptions.add(zoneDescription);

    Zone zone3 = new Zone();
    zone3.setCode("AUTH");
    zone3.setCountry(country3);
    zone3.setDescriptons(descriptions);
    zone3.setId(1L);
    zone3.setName("AUTH");

    HashMap<String, Zone> stringZoneMap = new HashMap<>();
    stringZoneMap.put("AUTH", zone3);
    when(zonesLoader.loadIndividualZones()).thenReturn(new ArrayList<>());
    when(zonesLoader.loadZones(Mockito.<String>any())).thenReturn(stringZoneMap);

    // Act
    initializationDatabaseImpl.populate("Context Name");

    // Assert
    verify(manufacturerService).create(isA(Manufacturer.class));
    verify(productTypeService).create(isA(ProductType.class));
    verify(merchantStoreService).create(isA(MerchantStore.class));
    verify(zoneService).create(isA(Zone.class));
    verify(moduleConfigurationService).create(isA(IntegrationModule.class));
    verify(optinService).create(isA(Optin.class));
    verify(taxClassService).create(isA(TaxClass.class));
    verify(languageService, atLeast(1)).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
    verify(currencyService, atLeast(1)).create(Mockito.<Currency>any());
    verify(countryService, atLeast(1)).create(Mockito.<Country>any());
    verify(languageService).list();
    verify(countryService, atLeast(1))
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    verify(countryService).getByCode("CA");
    verify(currencyService).getByCode("CAD");
    verify(languageService).getByCode("en");
    verify(integrationModulesLoader).loadIntegrationModules("reference/integrationmodules.json");
    verify(zonesLoader).loadIndividualZones();
    verify(zonesLoader).loadZones("reference/zoneconfig.json");
    verify(zoneService).addDescription(isA(Zone.class), isA(ZoneDescription.class));
    verify(zoneService).getByCode("QC");
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Given {@link ZoneService} {@link ZoneService#addDescription(Zone, ZoneDescription)} throw
   *       {@link IllegalArgumentException#IllegalArgumentException()}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_givenZoneServiceAddDescriptionThrowIllegalArgumentException()
      throws Exception {
    // Arrange
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());
    doNothing()
        .when(countryService)
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);
    doNothing().when(countryService).create(Mockito.<Country>any());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);
    when(currencyService.getByCode(Mockito.<String>any())).thenReturn(currency);
    doNothing().when(currencyService).create(Mockito.<Currency>any());
    doNothing().when(groupService).create(Mockito.<Group>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection2);
    language2.setCode("AUTH");
    language2.setId(1);
    language2.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language2);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);
    when(languageService.list()).thenReturn(languageList);
    doNothing().when(languageService).create(Mockito.<Language>any());
    doNothing().when(manufacturerService).create(Mockito.<Manufacturer>any());
    doNothing().when(merchantStoreService).create(Mockito.<MerchantStore>any());
    doNothing().when(moduleConfigurationService).create(Mockito.<IntegrationModule>any());

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("AUTH");
    integrationModule.setCode("AUTH");
    integrationModule.setConfigDetails("AUTH");
    integrationModule.setConfigurable("AUTH");
    integrationModule.setConfiguration("AUTH");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("AUTH");
    integrationModule.setModule("AUTH");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("AUTH");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(integrationModulesLoader.loadIntegrationModules(Mockito.<String>any()))
        .thenReturn(integrationModuleList);
    doNothing().when(optinService).create(Mockito.<Optin>any());
    doNothing().when(permissionService).create(Mockito.<Permission>any());
    doNothing().when(productTypeService).create(Mockito.<ProductType>any());
    doNothing().when(taxClassService).create(Mockito.<TaxClass>any());

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    doThrow(new IllegalArgumentException())
        .when(zoneService)
        .addDescription(Mockito.<Zone>any(), Mockito.<ZoneDescription>any());
    doNothing().when(zoneService).create(Mockito.<Zone>any());
    when(zoneService.getByCode(Mockito.<String>any())).thenReturn(zone);

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("AUTH");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("AUTH");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone3);
    country3.setId(1);
    country3.setIsoCode("AUTH");
    country3.setName("AUTH");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language language3 = new Language();
    language3.setAuditSection(auditSection4);
    language3.setCode("AUTH");
    language3.setId(1);
    language3.setSortOrder(1);

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("AUTH");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("AUTH");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone4);
    country4.setId(1);
    country4.setIsoCode("AUTH");
    country4.setName("AUTH");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("AUTH");
    zone2.setCountry(country4);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("AUTH");

    ZoneDescription zoneDescription = new ZoneDescription();
    zoneDescription.setAuditSection(auditSection3);
    zoneDescription.setDescription("The characteristics of someone or something");
    zoneDescription.setId(1L);
    zoneDescription.setLanguage(language3);
    zoneDescription.setName("AUTH");
    zoneDescription.setTitle("Dr");
    zoneDescription.setZone(zone2);

    ArrayList<ZoneDescription> descriptions = new ArrayList<>();
    descriptions.add(zoneDescription);

    Zone zone3 = new Zone();
    zone3.setCode("AUTH");
    zone3.setCountry(country3);
    zone3.setDescriptons(descriptions);
    zone3.setId(1L);
    zone3.setName("AUTH");

    HashMap<String, Zone> stringZoneMap = new HashMap<>();
    stringZoneMap.put("AUTH", zone3);
    when(zonesLoader.loadIndividualZones()).thenReturn(new ArrayList<>());
    when(zonesLoader.loadZones(Mockito.<String>any())).thenReturn(stringZoneMap);

    // Act
    initializationDatabaseImpl.populate("Context Name");

    // Assert
    verify(manufacturerService).create(isA(Manufacturer.class));
    verify(productTypeService).create(isA(ProductType.class));
    verify(merchantStoreService).create(isA(MerchantStore.class));
    verify(zoneService).create(isA(Zone.class));
    verify(moduleConfigurationService).create(isA(IntegrationModule.class));
    verify(optinService).create(isA(Optin.class));
    verify(taxClassService).create(isA(TaxClass.class));
    verify(languageService, atLeast(1)).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
    verify(currencyService, atLeast(1)).create(Mockito.<Currency>any());
    verify(countryService, atLeast(1)).create(Mockito.<Country>any());
    verify(languageService).list();
    verify(countryService, atLeast(1))
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    verify(countryService).getByCode("CA");
    verify(currencyService).getByCode("CAD");
    verify(languageService).getByCode("en");
    verify(integrationModulesLoader).loadIntegrationModules("reference/integrationmodules.json");
    verify(zonesLoader).loadIndividualZones();
    verify(zonesLoader).loadZones("reference/zoneconfig.json");
    verify(zoneService).addDescription(isA(Zone.class), isA(ZoneDescription.class));
    verify(zoneService).getByCode("QC");
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Given {@link ZoneService} {@link ZoneService#create(SalesManagerEntity)} does nothing.
   *   <li>Then calls {@link ZoneService#create(SalesManagerEntity)}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_givenZoneServiceCreateDoesNothing_thenCallsCreate() throws Exception {
    // Arrange
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());
    doNothing()
        .when(countryService)
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);
    doNothing().when(countryService).create(Mockito.<Country>any());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);
    when(currencyService.getByCode(Mockito.<String>any())).thenReturn(currency);
    doNothing().when(currencyService).create(Mockito.<Currency>any());
    doNothing().when(groupService).create(Mockito.<Group>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection2);
    language2.setCode("AUTH");
    language2.setId(1);
    language2.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language2);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);
    when(languageService.list()).thenReturn(languageList);
    doNothing().when(languageService).create(Mockito.<Language>any());
    doNothing().when(manufacturerService).create(Mockito.<Manufacturer>any());
    doNothing().when(merchantStoreService).create(Mockito.<MerchantStore>any());
    doNothing().when(moduleConfigurationService).create(Mockito.<IntegrationModule>any());

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("AUTH");
    integrationModule.setCode("AUTH");
    integrationModule.setConfigDetails("AUTH");
    integrationModule.setConfigurable("AUTH");
    integrationModule.setConfiguration("AUTH");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("AUTH");
    integrationModule.setModule("AUTH");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("AUTH");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(integrationModulesLoader.loadIntegrationModules(Mockito.<String>any()))
        .thenReturn(integrationModuleList);
    doNothing().when(optinService).create(Mockito.<Optin>any());
    doNothing().when(permissionService).create(Mockito.<Permission>any());
    doNothing().when(productTypeService).create(Mockito.<ProductType>any());
    doNothing().when(taxClassService).create(Mockito.<TaxClass>any());

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    doNothing().when(zoneService).create(Mockito.<Zone>any());
    when(zoneService.getByCode(Mockito.<String>any())).thenReturn(zone);

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("AUTH");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("AUTH");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone3);
    country3.setId(1);
    country3.setIsoCode("AUTH");
    country3.setName("AUTH");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("AUTH");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("AUTH");

    HashMap<String, Zone> stringZoneMap = new HashMap<>();
    stringZoneMap.put("AUTH", zone2);
    when(zonesLoader.loadIndividualZones()).thenReturn(new ArrayList<>());
    when(zonesLoader.loadZones(Mockito.<String>any())).thenReturn(stringZoneMap);

    // Act
    initializationDatabaseImpl.populate("Context Name");

    // Assert
    verify(manufacturerService).create(isA(Manufacturer.class));
    verify(productTypeService).create(isA(ProductType.class));
    verify(merchantStoreService).create(isA(MerchantStore.class));
    verify(zoneService).create(isA(Zone.class));
    verify(moduleConfigurationService).create(isA(IntegrationModule.class));
    verify(optinService).create(isA(Optin.class));
    verify(taxClassService).create(isA(TaxClass.class));
    verify(languageService, atLeast(1)).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
    verify(currencyService, atLeast(1)).create(Mockito.<Currency>any());
    verify(countryService, atLeast(1)).create(Mockito.<Country>any());
    verify(languageService).list();
    verify(countryService, atLeast(1))
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    verify(countryService).getByCode("CA");
    verify(currencyService).getByCode("CAD");
    verify(languageService).getByCode("en");
    verify(integrationModulesLoader).loadIntegrationModules("reference/integrationmodules.json");
    verify(zonesLoader).loadIndividualZones();
    verify(zonesLoader).loadZones("reference/zoneconfig.json");
    verify(zoneService).getByCode("QC");
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Given {@link ZoneService} {@link ZoneService#create(SalesManagerEntity)} throw {@link
   *       IllegalArgumentException#IllegalArgumentException()}.
   *   <li>Then calls {@link ZoneService#create(SalesManagerEntity)}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_givenZoneServiceCreateThrowIllegalArgumentException_thenCallsCreate()
      throws Exception {
    // Arrange
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());
    doNothing()
        .when(countryService)
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);
    doNothing().when(countryService).create(Mockito.<Country>any());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);
    when(currencyService.getByCode(Mockito.<String>any())).thenReturn(currency);
    doNothing().when(currencyService).create(Mockito.<Currency>any());
    doNothing().when(groupService).create(Mockito.<Group>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection2);
    language2.setCode("AUTH");
    language2.setId(1);
    language2.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language2);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);
    when(languageService.list()).thenReturn(languageList);
    doNothing().when(languageService).create(Mockito.<Language>any());
    doNothing().when(manufacturerService).create(Mockito.<Manufacturer>any());
    doNothing().when(merchantStoreService).create(Mockito.<MerchantStore>any());
    doNothing().when(moduleConfigurationService).create(Mockito.<IntegrationModule>any());

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("AUTH");
    integrationModule.setCode("AUTH");
    integrationModule.setConfigDetails("AUTH");
    integrationModule.setConfigurable("AUTH");
    integrationModule.setConfiguration("AUTH");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("AUTH");
    integrationModule.setModule("AUTH");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("AUTH");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(integrationModulesLoader.loadIntegrationModules(Mockito.<String>any()))
        .thenReturn(integrationModuleList);
    doNothing().when(optinService).create(Mockito.<Optin>any());
    doNothing().when(permissionService).create(Mockito.<Permission>any());
    doNothing().when(productTypeService).create(Mockito.<ProductType>any());
    doNothing().when(taxClassService).create(Mockito.<TaxClass>any());

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    doThrow(new IllegalArgumentException()).when(zoneService).create(Mockito.<Zone>any());
    when(zoneService.getByCode(Mockito.<String>any())).thenReturn(zone);

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("AUTH");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("AUTH");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone3);
    country3.setId(1);
    country3.setIsoCode("AUTH");
    country3.setName("AUTH");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("AUTH");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("AUTH");

    HashMap<String, Zone> stringZoneMap = new HashMap<>();
    stringZoneMap.put("AUTH", zone2);
    when(zonesLoader.loadIndividualZones()).thenReturn(new ArrayList<>());
    when(zonesLoader.loadZones(Mockito.<String>any())).thenReturn(stringZoneMap);

    // Act
    initializationDatabaseImpl.populate("Context Name");

    // Assert
    verify(manufacturerService).create(isA(Manufacturer.class));
    verify(productTypeService).create(isA(ProductType.class));
    verify(merchantStoreService).create(isA(MerchantStore.class));
    verify(zoneService).create(isA(Zone.class));
    verify(moduleConfigurationService).create(isA(IntegrationModule.class));
    verify(optinService).create(isA(Optin.class));
    verify(taxClassService).create(isA(TaxClass.class));
    verify(languageService, atLeast(1)).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
    verify(currencyService, atLeast(1)).create(Mockito.<Currency>any());
    verify(countryService, atLeast(1)).create(Mockito.<Country>any());
    verify(languageService).list();
    verify(countryService, atLeast(1))
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    verify(countryService).getByCode("CA");
    verify(currencyService).getByCode("CAD");
    verify(languageService).getByCode("en");
    verify(integrationModulesLoader).loadIntegrationModules("reference/integrationmodules.json");
    verify(zonesLoader).loadIndividualZones();
    verify(zonesLoader).loadZones("reference/zoneconfig.json");
    verify(zoneService).getByCode("QC");
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Given {@link ZoneService} {@link ZoneService#getByCode(String)} throw {@link
   *       IllegalArgumentException#IllegalArgumentException()}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_givenZoneServiceGetByCodeThrowIllegalArgumentException()
      throws Exception {
    // Arrange
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);
    doNothing().when(countryService).create(Mockito.<Country>any());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);
    when(currencyService.getByCode(Mockito.<String>any())).thenReturn(currency);
    doNothing().when(currencyService).create(Mockito.<Currency>any());
    doNothing().when(groupService).create(Mockito.<Group>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageService.getByCode(Mockito.<String>any())).thenReturn(language);
    when(languageService.list()).thenReturn(new ArrayList<>());
    doNothing().when(languageService).create(Mockito.<Language>any());
    when(integrationModulesLoader.loadIntegrationModules(Mockito.<String>any()))
        .thenReturn(new ArrayList<>());
    doNothing().when(permissionService).create(Mockito.<Permission>any());
    doNothing().when(productTypeService).create(Mockito.<ProductType>any());
    when(zoneService.getByCode(Mockito.<String>any())).thenThrow(new IllegalArgumentException());
    when(zonesLoader.loadIndividualZones()).thenReturn(new ArrayList<>());
    when(zonesLoader.loadZones(Mockito.<String>any())).thenReturn(new HashMap<>());

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class, () -> initializationDatabaseImpl.populate("Context Name"));
    verify(productTypeService).create(isA(ProductType.class));
    verify(languageService, atLeast(1)).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
    verify(currencyService, atLeast(1)).create(Mockito.<Currency>any());
    verify(countryService, atLeast(1)).create(Mockito.<Country>any());
    verify(languageService).list();
    verify(countryService).getByCode("CA");
    verify(currencyService).getByCode("CAD");
    verify(languageService).getByCode("en");
    verify(integrationModulesLoader).loadIntegrationModules("reference/integrationmodules.json");
    verify(zonesLoader).loadIndividualZones();
    verify(zonesLoader).loadZones("reference/zoneconfig.json");
    verify(zoneService).getByCode("QC");
  }

  /**
   * Test {@link InitializationDatabaseImpl#populate(String)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link InitializationDatabaseImpl#populate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void InitializationDatabaseImpl.populate(String)"})
  public void testPopulate_thenThrowServiceException() throws Exception {
    // Arrange
    doNothing()
        .when(countryService)
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    doNothing().when(countryService).create(Mockito.<Country>any());
    doNothing().when(currencyService).create(Mockito.<Currency>any());
    doNothing().when(groupService).create(Mockito.<Group>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("AUTH");
    language.setId(1);
    language.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language);
    when(languageService.list()).thenReturn(languageList);
    doNothing().when(languageService).create(Mockito.<Language>any());
    doThrow(new IllegalArgumentException())
        .when(moduleConfigurationService)
        .create(Mockito.<IntegrationModule>any());

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("AUTH");
    integrationModule.setCode("AUTH");
    integrationModule.setConfigDetails("AUTH");
    integrationModule.setConfigurable("AUTH");
    integrationModule.setConfiguration("AUTH");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("AUTH");
    integrationModule.setModule("AUTH");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("AUTH");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(integrationModulesLoader.loadIntegrationModules(Mockito.<String>any()))
        .thenReturn(integrationModuleList);
    doNothing().when(permissionService).create(Mockito.<Permission>any());
    doNothing().when(productTypeService).create(Mockito.<ProductType>any());
    when(zonesLoader.loadIndividualZones()).thenReturn(new ArrayList<>());
    when(zonesLoader.loadZones(Mockito.<String>any())).thenReturn(new HashMap<>());

    // Act and Assert
    assertThrows(ServiceException.class, () -> initializationDatabaseImpl.populate("Context Name"));
    verify(productTypeService).create(isA(ProductType.class));
    verify(moduleConfigurationService).create(isA(IntegrationModule.class));
    verify(languageService, atLeast(1)).create(isA(Language.class));
    verify(groupService, atLeast(1)).create(Mockito.<Group>any());
    verify(permissionService, atLeast(1)).create(Mockito.<Permission>any());
    verify(currencyService, atLeast(1)).create(Mockito.<Currency>any());
    verify(countryService, atLeast(1)).create(Mockito.<Country>any());
    verify(languageService).list();
    verify(countryService, atLeast(1))
        .addCountryDescription(Mockito.<Country>any(), Mockito.<CountryDescription>any());
    verify(integrationModulesLoader).loadIntegrationModules("reference/integrationmodules.json");
    verify(zonesLoader).loadIndividualZones();
    verify(zonesLoader).loadZones("reference/zoneconfig.json");
  }
}
