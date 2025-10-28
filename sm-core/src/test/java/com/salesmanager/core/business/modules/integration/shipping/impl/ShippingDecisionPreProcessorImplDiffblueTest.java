package com.salesmanager.core.business.modules.integration.shipping.impl;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.configuration.DroolsBeanFactory;
import com.salesmanager.core.business.constants.Constants;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.shipping.PackageDetails;
import com.salesmanager.core.model.shipping.ShippingConfiguration;
import com.salesmanager.core.model.shipping.ShippingOrigin;
import com.salesmanager.core.model.shipping.ShippingQuote;
import com.salesmanager.core.model.system.IntegrationConfiguration;
import com.salesmanager.core.model.system.IntegrationModule;
import com.salesmanager.core.modules.integration.IntegrationException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.drools.core.impl.StatefulKnowledgeSessionImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.kie.api.io.Resource;
import org.kie.api.runtime.rule.FactHandle;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class ShippingDecisionPreProcessorImplDiffblueTest {
  @Mock private DroolsBeanFactory droolsBeanFactory;

  @InjectMocks private ShippingDecisionPreProcessorImpl shippingDecisionPreProcessorImpl;

  /**
   * Test {@link ShippingDecisionPreProcessorImpl#prePostProcessShippingQuotes(ShippingQuote, List,
   * BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration,
   * IntegrationModule, ShippingConfiguration, List, Locale)}.
   *
   * <p>Method under test: {@link
   * ShippingDecisionPreProcessorImpl#prePostProcessShippingQuotes(ShippingQuote, List, BigDecimal,
   * Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule,
   * ShippingConfiguration, List, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingDecisionPreProcessorImpl.prePostProcessShippingQuotes(ShippingQuote, List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule, ShippingConfiguration, List, Locale)"
  })
  public void testPrePostProcessShippingQuotes() throws IntegrationException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    StatefulKnowledgeSessionImpl statefulKnowledgeSessionImpl =
        mock(StatefulKnowledgeSessionImpl.class);
    when(statefulKnowledgeSessionImpl.fireAllRules()).thenReturn(1);
    when(statefulKnowledgeSessionImpl.insert(Mockito.<Object>any()))
        .thenReturn(mock(FactHandle.class));
    doNothing()
        .when(statefulKnowledgeSessionImpl)
        .setGlobal(Mockito.<String>any(), Mockito.<Object>any());
    when(droolsBeanFactory.getKieSession(Mockito.<Resource>any()))
        .thenReturn(statefulKnowledgeSessionImpl);

    ShippingQuote quote = mock(ShippingQuote.class);
    when(quote.getQuoteInformations()).thenReturn(new HashMap<>());

    PackageDetails packageDetails = new PackageDetails();
    packageDetails.setCode("Delivery cannot be null");
    packageDetails.setItemName("Delivery cannot be null");
    packageDetails.setShippingHeight(10.0d);
    packageDetails.setShippingLength(10.0d);
    packageDetails.setShippingMaxWeight(10.0d);
    packageDetails.setShippingQuantity(1);
    packageDetails.setShippingWeight(10.0d);
    packageDetails.setShippingWidth(10.0d);
    packageDetails.setTreshold(1);
    packageDetails.setType("Delivery cannot be null");

    PackageDetails packageDetails2 = new PackageDetails();
    packageDetails2.setCode("IntegrationModule cannot be null");
    packageDetails2.setItemName("IntegrationModule cannot be null");
    packageDetails2.setShippingHeight(0.0d);
    packageDetails2.setShippingLength(0.0d);
    packageDetails2.setShippingMaxWeight(0.0d);
    packageDetails2.setShippingQuantity(0);
    packageDetails2.setShippingWeight(0.0d);
    packageDetails2.setShippingWidth(0.0d);
    packageDetails2.setTreshold(0);
    packageDetails2.setType("IntegrationModule cannot be null");

    ArrayList<PackageDetails> packages = new ArrayList<>();
    packages.add(packageDetails2);
    packages.add(packageDetails);
    BigDecimal orderTotal = new BigDecimal("2.3");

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

    Delivery delivery = mock(Delivery.class);
    when(delivery.getZone()).thenReturn(zone);
    when(delivery.getCountry()).thenReturn(country);
    ShippingOrigin origin = mock(ShippingOrigin.class);
    MerchantStore store = mock(MerchantStore.class);
    IntegrationConfiguration globalShippingConfiguration = mock(IntegrationConfiguration.class);
    IntegrationModule currentModule = mock(IntegrationModule.class);
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);

    // Act
    shippingDecisionPreProcessorImpl.prePostProcessShippingQuotes(
        quote,
        packages,
        orderTotal,
        delivery,
        origin,
        store,
        globalShippingConfiguration,
        currentModule,
        shippingConfiguration,
        new ArrayList<>(),
        Constants.DEFAULT_LOCALE);

    // Assert
    verify(droolsBeanFactory).getKieSession(isA(Resource.class));
    verify(delivery, atLeast(1)).getCountry();
    verify(delivery, atLeast(1)).getZone();
    verify(quote, atLeast(1)).getQuoteInformations();
    verify(statefulKnowledgeSessionImpl).fireAllRules();
    verify(statefulKnowledgeSessionImpl).insert(isA(Object.class));
    verify(statefulKnowledgeSessionImpl).setGlobal(eq("decision"), isA(Object.class));
  }

  /**
   * Test {@link ShippingDecisionPreProcessorImpl#prePostProcessShippingQuotes(ShippingQuote, List,
   * BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration,
   * IntegrationModule, ShippingConfiguration, List, Locale)}.
   *
   * <p>Method under test: {@link
   * ShippingDecisionPreProcessorImpl#prePostProcessShippingQuotes(ShippingQuote, List, BigDecimal,
   * Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule,
   * ShippingConfiguration, List, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingDecisionPreProcessorImpl.prePostProcessShippingQuotes(ShippingQuote, List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule, ShippingConfiguration, List, Locale)"
  })
  public void testPrePostProcessShippingQuotes2() throws IntegrationException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    StatefulKnowledgeSessionImpl statefulKnowledgeSessionImpl =
        mock(StatefulKnowledgeSessionImpl.class);
    when(statefulKnowledgeSessionImpl.fireAllRules()).thenReturn(1);
    when(statefulKnowledgeSessionImpl.insert(Mockito.<Object>any()))
        .thenReturn(mock(FactHandle.class));
    doNothing()
        .when(statefulKnowledgeSessionImpl)
        .setGlobal(Mockito.<String>any(), Mockito.<Object>any());
    when(droolsBeanFactory.getKieSession(Mockito.<Resource>any()))
        .thenReturn(statefulKnowledgeSessionImpl);

    ShippingQuote quote = mock(ShippingQuote.class);
    when(quote.getQuoteInformations()).thenReturn(new HashMap<>());

    PackageDetails packageDetails = new PackageDetails();
    packageDetails.setCode("Delivery cannot be null");
    packageDetails.setItemName("Delivery cannot be null");
    packageDetails.setShippingHeight(10.0d);
    packageDetails.setShippingLength(10.0d);
    packageDetails.setShippingMaxWeight(10.0d);
    packageDetails.setShippingQuantity(1);
    packageDetails.setShippingWeight(10.0d);
    packageDetails.setShippingWidth(10.0d);
    packageDetails.setTreshold(1);
    packageDetails.setType("Delivery cannot be null");

    ArrayList<PackageDetails> packages = new ArrayList<>();
    packages.add(packageDetails);
    BigDecimal orderTotal = new BigDecimal("2.3");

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

    Delivery delivery = mock(Delivery.class);
    when(delivery.getZone()).thenReturn(zone);
    when(delivery.getCountry()).thenReturn(country);
    ShippingOrigin origin = mock(ShippingOrigin.class);
    MerchantStore store = mock(MerchantStore.class);
    IntegrationConfiguration globalShippingConfiguration = mock(IntegrationConfiguration.class);
    IntegrationModule currentModule = mock(IntegrationModule.class);
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("Delivery cannot be null");
    integrationModule.setCode("Delivery cannot be null");
    integrationModule.setConfigDetails("Delivery cannot be null");
    integrationModule.setConfigurable("Delivery cannot be null");
    integrationModule.setConfiguration("Delivery cannot be null");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("Delivery cannot be null");
    integrationModule.setModule("Delivery cannot be null");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("Delivery cannot be null");

    ArrayList<IntegrationModule> allModules = new ArrayList<>();
    allModules.add(integrationModule);

    // Act
    shippingDecisionPreProcessorImpl.prePostProcessShippingQuotes(
        quote,
        packages,
        orderTotal,
        delivery,
        origin,
        store,
        globalShippingConfiguration,
        currentModule,
        shippingConfiguration,
        allModules,
        Constants.DEFAULT_LOCALE);

    // Assert
    verify(droolsBeanFactory).getKieSession(isA(Resource.class));
    verify(delivery, atLeast(1)).getCountry();
    verify(delivery, atLeast(1)).getZone();
    verify(quote, atLeast(1)).getQuoteInformations();
    verify(statefulKnowledgeSessionImpl).fireAllRules();
    verify(statefulKnowledgeSessionImpl).insert(isA(Object.class));
    verify(statefulKnowledgeSessionImpl).setGlobal(eq("decision"), isA(Object.class));
  }

  /**
   * Test {@link ShippingDecisionPreProcessorImpl#prePostProcessShippingQuotes(ShippingQuote, List,
   * BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration,
   * IntegrationModule, ShippingConfiguration, List, Locale)}.
   *
   * <p>Method under test: {@link
   * ShippingDecisionPreProcessorImpl#prePostProcessShippingQuotes(ShippingQuote, List, BigDecimal,
   * Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule,
   * ShippingConfiguration, List, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingDecisionPreProcessorImpl.prePostProcessShippingQuotes(ShippingQuote, List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule, ShippingConfiguration, List, Locale)"
  })
  public void testPrePostProcessShippingQuotes3() throws IntegrationException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    StatefulKnowledgeSessionImpl statefulKnowledgeSessionImpl =
        mock(StatefulKnowledgeSessionImpl.class);
    when(statefulKnowledgeSessionImpl.fireAllRules()).thenReturn(1);
    when(statefulKnowledgeSessionImpl.insert(Mockito.<Object>any()))
        .thenReturn(mock(FactHandle.class));
    doNothing()
        .when(statefulKnowledgeSessionImpl)
        .setGlobal(Mockito.<String>any(), Mockito.<Object>any());
    when(droolsBeanFactory.getKieSession(Mockito.<Resource>any()))
        .thenReturn(statefulKnowledgeSessionImpl);

    ShippingQuote quote = mock(ShippingQuote.class);
    when(quote.getQuoteInformations()).thenReturn(new HashMap<>());

    PackageDetails packageDetails = new PackageDetails();
    packageDetails.setCode("Delivery cannot be null");
    packageDetails.setItemName("Delivery cannot be null");
    packageDetails.setShippingHeight(10.0d);
    packageDetails.setShippingLength(10.0d);
    packageDetails.setShippingMaxWeight(10.0d);
    packageDetails.setShippingQuantity(1);
    packageDetails.setShippingWeight(10.0d);
    packageDetails.setShippingWidth(10.0d);
    packageDetails.setTreshold(1);
    packageDetails.setType("Delivery cannot be null");

    ArrayList<PackageDetails> packages = new ArrayList<>();
    packages.add(packageDetails);
    BigDecimal orderTotal = new BigDecimal("2.3");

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

    Delivery delivery = mock(Delivery.class);
    when(delivery.getZone()).thenReturn(zone);
    when(delivery.getCountry()).thenReturn(country);
    ShippingOrigin origin = mock(ShippingOrigin.class);
    MerchantStore store = mock(MerchantStore.class);
    IntegrationConfiguration globalShippingConfiguration = mock(IntegrationConfiguration.class);
    IntegrationModule currentModule = mock(IntegrationModule.class);
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("Delivery cannot be null");
    integrationModule.setCode("Delivery cannot be null");
    integrationModule.setConfigDetails("Delivery cannot be null");
    integrationModule.setConfigurable("Delivery cannot be null");
    integrationModule.setConfiguration("Delivery cannot be null");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("Delivery cannot be null");
    integrationModule.setModule("Delivery cannot be null");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("Delivery cannot be null");

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    IntegrationModule integrationModule2 = new IntegrationModule();
    integrationModule2.setAuditSection(audit2);
    integrationModule2.setBinaryImage("IntegrationModule cannot be null");
    integrationModule2.setCode("IntegrationModule cannot be null");
    integrationModule2.setConfigDetails("IntegrationModule cannot be null");
    integrationModule2.setConfigurable("IntegrationModule cannot be null");
    integrationModule2.setConfiguration("IntegrationModule cannot be null");
    integrationModule2.setCustomModule(false);
    integrationModule2.setDetails(new HashMap<>());
    integrationModule2.setId(2L);
    integrationModule2.setImage("IntegrationModule cannot be null");
    integrationModule2.setModule("IntegrationModule cannot be null");
    integrationModule2.setModuleConfigs(new HashMap<>());
    integrationModule2.setRegions("Delivery cannot be null");
    integrationModule2.setRegionsSet(new HashSet<>());
    integrationModule2.setType("IntegrationModule cannot be null");

    ArrayList<IntegrationModule> allModules = new ArrayList<>();
    allModules.add(integrationModule2);
    allModules.add(integrationModule);

    // Act
    shippingDecisionPreProcessorImpl.prePostProcessShippingQuotes(
        quote,
        packages,
        orderTotal,
        delivery,
        origin,
        store,
        globalShippingConfiguration,
        currentModule,
        shippingConfiguration,
        allModules,
        Constants.DEFAULT_LOCALE);

    // Assert
    verify(droolsBeanFactory).getKieSession(isA(Resource.class));
    verify(delivery, atLeast(1)).getCountry();
    verify(delivery, atLeast(1)).getZone();
    verify(quote, atLeast(1)).getQuoteInformations();
    verify(statefulKnowledgeSessionImpl).fireAllRules();
    verify(statefulKnowledgeSessionImpl).insert(isA(Object.class));
    verify(statefulKnowledgeSessionImpl).setGlobal(eq("decision"), isA(Object.class));
  }

  /**
   * Test {@link ShippingDecisionPreProcessorImpl#prePostProcessShippingQuotes(ShippingQuote, List,
   * BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration,
   * IntegrationModule, ShippingConfiguration, List, Locale)}.
   *
   * <p>Method under test: {@link
   * ShippingDecisionPreProcessorImpl#prePostProcessShippingQuotes(ShippingQuote, List, BigDecimal,
   * Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule,
   * ShippingConfiguration, List, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingDecisionPreProcessorImpl.prePostProcessShippingQuotes(ShippingQuote, List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule, ShippingConfiguration, List, Locale)"
  })
  public void testPrePostProcessShippingQuotes4() throws IntegrationException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    StatefulKnowledgeSessionImpl statefulKnowledgeSessionImpl =
        mock(StatefulKnowledgeSessionImpl.class);
    when(statefulKnowledgeSessionImpl.fireAllRules()).thenReturn(1);
    when(statefulKnowledgeSessionImpl.insert(Mockito.<Object>any()))
        .thenReturn(mock(FactHandle.class));
    doNothing()
        .when(statefulKnowledgeSessionImpl)
        .setGlobal(Mockito.<String>any(), Mockito.<Object>any());
    when(droolsBeanFactory.getKieSession(Mockito.<Resource>any()))
        .thenReturn(statefulKnowledgeSessionImpl);

    ShippingQuote quote = mock(ShippingQuote.class);
    when(quote.getQuoteInformations()).thenReturn(new HashMap<>());

    PackageDetails packageDetails = new PackageDetails();
    packageDetails.setCode("Delivery cannot be null");
    packageDetails.setItemName("Delivery cannot be null");
    packageDetails.setShippingHeight(10.0d);
    packageDetails.setShippingLength(10.0d);
    packageDetails.setShippingMaxWeight(10.0d);
    packageDetails.setShippingQuantity(1);
    packageDetails.setShippingWeight(10.0d);
    packageDetails.setShippingWidth(10.0d);
    packageDetails.setTreshold(1);
    packageDetails.setType("Delivery cannot be null");

    PackageDetails packageDetails2 = new PackageDetails();
    packageDetails2.setCode("IntegrationModule cannot be null");
    packageDetails2.setItemName("IntegrationModule cannot be null");
    packageDetails2.setShippingHeight(0.0d);
    packageDetails2.setShippingLength(0.0d);
    packageDetails2.setShippingMaxWeight(0.0d);
    packageDetails2.setShippingQuantity(0);
    packageDetails2.setShippingWeight(0.0d);
    packageDetails2.setShippingWidth(0.0d);
    packageDetails2.setTreshold(0);
    packageDetails2.setType("IntegrationModule cannot be null");

    PackageDetails packageDetails3 = new PackageDetails();
    packageDetails3.setCode("Delivery.country cannot be null");
    packageDetails3.setItemName("Delivery.country cannot be null");
    packageDetails3.setShippingHeight(0.0d);
    packageDetails3.setShippingLength(0.0d);
    packageDetails3.setShippingMaxWeight(0.0d);
    packageDetails3.setShippingQuantity(-1);
    packageDetails3.setShippingWeight(0.0d);
    packageDetails3.setShippingWidth(0.0d);
    packageDetails3.setTreshold(-1);
    packageDetails3.setType("Delivery.country cannot be null");

    ArrayList<PackageDetails> packages = new ArrayList<>();
    packages.add(packageDetails3);
    packages.add(packageDetails2);
    packages.add(packageDetails);
    BigDecimal orderTotal = new BigDecimal("2.3");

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

    Delivery delivery = mock(Delivery.class);
    when(delivery.getZone()).thenReturn(zone);
    when(delivery.getCountry()).thenReturn(country);
    ShippingOrigin origin = mock(ShippingOrigin.class);
    MerchantStore store = mock(MerchantStore.class);
    IntegrationConfiguration globalShippingConfiguration = mock(IntegrationConfiguration.class);
    IntegrationModule currentModule = mock(IntegrationModule.class);
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);

    // Act
    shippingDecisionPreProcessorImpl.prePostProcessShippingQuotes(
        quote,
        packages,
        orderTotal,
        delivery,
        origin,
        store,
        globalShippingConfiguration,
        currentModule,
        shippingConfiguration,
        new ArrayList<>(),
        Constants.DEFAULT_LOCALE);

    // Assert
    verify(droolsBeanFactory).getKieSession(isA(Resource.class));
    verify(delivery, atLeast(1)).getCountry();
    verify(delivery, atLeast(1)).getZone();
    verify(quote, atLeast(1)).getQuoteInformations();
    verify(statefulKnowledgeSessionImpl).fireAllRules();
    verify(statefulKnowledgeSessionImpl).insert(isA(Object.class));
    verify(statefulKnowledgeSessionImpl).setGlobal(eq("decision"), isA(Object.class));
  }

  /**
   * Test {@link ShippingDecisionPreProcessorImpl#prePostProcessShippingQuotes(ShippingQuote, List,
   * BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration,
   * IntegrationModule, ShippingConfiguration, List, Locale)}.
   *
   * <ul>
   *   <li>Given {@link Zone#Zone()} Code is {@code null}.
   *   <li>Then calls {@link Delivery#getState()}.
   * </ul>
   *
   * <p>Method under test: {@link
   * ShippingDecisionPreProcessorImpl#prePostProcessShippingQuotes(ShippingQuote, List, BigDecimal,
   * Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule,
   * ShippingConfiguration, List, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingDecisionPreProcessorImpl.prePostProcessShippingQuotes(ShippingQuote, List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule, ShippingConfiguration, List, Locale)"
  })
  public void testPrePostProcessShippingQuotes_givenZoneCodeIsNull_thenCallsGetState()
      throws IntegrationException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    StatefulKnowledgeSessionImpl statefulKnowledgeSessionImpl =
        mock(StatefulKnowledgeSessionImpl.class);
    when(statefulKnowledgeSessionImpl.fireAllRules()).thenReturn(1);
    when(statefulKnowledgeSessionImpl.insert(Mockito.<Object>any()))
        .thenReturn(mock(FactHandle.class));
    doNothing()
        .when(statefulKnowledgeSessionImpl)
        .setGlobal(Mockito.<String>any(), Mockito.<Object>any());
    when(droolsBeanFactory.getKieSession(Mockito.<Resource>any()))
        .thenReturn(statefulKnowledgeSessionImpl);

    ShippingQuote quote = mock(ShippingQuote.class);
    when(quote.getQuoteInformations()).thenReturn(new HashMap<>());

    PackageDetails packageDetails = new PackageDetails();
    packageDetails.setCode("Delivery cannot be null");
    packageDetails.setItemName("Delivery cannot be null");
    packageDetails.setShippingHeight(10.0d);
    packageDetails.setShippingLength(10.0d);
    packageDetails.setShippingMaxWeight(10.0d);
    packageDetails.setShippingQuantity(1);
    packageDetails.setShippingWeight(10.0d);
    packageDetails.setShippingWidth(10.0d);
    packageDetails.setTreshold(1);
    packageDetails.setType("Delivery cannot be null");

    ArrayList<PackageDetails> packages = new ArrayList<>();
    packages.add(packageDetails);
    BigDecimal orderTotal = new BigDecimal("2.3");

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
    zone.setCode(null);
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Delivery delivery = mock(Delivery.class);
    when(delivery.getZone()).thenReturn(zone);
    when(delivery.getState()).thenReturn("MD");
    when(delivery.getCountry()).thenReturn(country);
    ShippingOrigin origin = mock(ShippingOrigin.class);
    MerchantStore store = mock(MerchantStore.class);
    IntegrationConfiguration globalShippingConfiguration = mock(IntegrationConfiguration.class);
    IntegrationModule currentModule = mock(IntegrationModule.class);
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);

    // Act
    shippingDecisionPreProcessorImpl.prePostProcessShippingQuotes(
        quote,
        packages,
        orderTotal,
        delivery,
        origin,
        store,
        globalShippingConfiguration,
        currentModule,
        shippingConfiguration,
        new ArrayList<>(),
        Constants.DEFAULT_LOCALE);

    // Assert
    verify(droolsBeanFactory).getKieSession(isA(Resource.class));
    verify(delivery, atLeast(1)).getCountry();
    verify(delivery).getState();
    verify(delivery, atLeast(1)).getZone();
    verify(quote, atLeast(1)).getQuoteInformations();
    verify(statefulKnowledgeSessionImpl).fireAllRules();
    verify(statefulKnowledgeSessionImpl).insert(isA(Object.class));
    verify(statefulKnowledgeSessionImpl).setGlobal(eq("decision"), isA(Object.class));
  }

  /**
   * Test {@link ShippingDecisionPreProcessorImpl#prePostProcessShippingQuotes(ShippingQuote, List,
   * BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration,
   * IntegrationModule, ShippingConfiguration, List, Locale)}.
   *
   * <ul>
   *   <li>Then calls {@link DroolsBeanFactory#getKieSession(Resource)}.
   * </ul>
   *
   * <p>Method under test: {@link
   * ShippingDecisionPreProcessorImpl#prePostProcessShippingQuotes(ShippingQuote, List, BigDecimal,
   * Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule,
   * ShippingConfiguration, List, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingDecisionPreProcessorImpl.prePostProcessShippingQuotes(ShippingQuote, List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule, ShippingConfiguration, List, Locale)"
  })
  public void testPrePostProcessShippingQuotes_thenCallsGetKieSession()
      throws IntegrationException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    StatefulKnowledgeSessionImpl statefulKnowledgeSessionImpl =
        mock(StatefulKnowledgeSessionImpl.class);
    when(statefulKnowledgeSessionImpl.fireAllRules()).thenReturn(1);
    when(statefulKnowledgeSessionImpl.insert(Mockito.<Object>any()))
        .thenReturn(mock(FactHandle.class));
    doNothing()
        .when(statefulKnowledgeSessionImpl)
        .setGlobal(Mockito.<String>any(), Mockito.<Object>any());
    when(droolsBeanFactory.getKieSession(Mockito.<Resource>any()))
        .thenReturn(statefulKnowledgeSessionImpl);

    ShippingQuote quote = mock(ShippingQuote.class);
    when(quote.getQuoteInformations()).thenReturn(new HashMap<>());

    PackageDetails packageDetails = new PackageDetails();
    packageDetails.setCode("Delivery cannot be null");
    packageDetails.setItemName("Delivery cannot be null");
    packageDetails.setShippingHeight(10.0d);
    packageDetails.setShippingLength(10.0d);
    packageDetails.setShippingMaxWeight(10.0d);
    packageDetails.setShippingQuantity(1);
    packageDetails.setShippingWeight(10.0d);
    packageDetails.setShippingWidth(10.0d);
    packageDetails.setTreshold(1);
    packageDetails.setType("Delivery cannot be null");

    ArrayList<PackageDetails> packages = new ArrayList<>();
    packages.add(packageDetails);
    BigDecimal orderTotal = new BigDecimal("2.3");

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

    Delivery delivery = mock(Delivery.class);
    when(delivery.getZone()).thenReturn(zone);
    when(delivery.getCountry()).thenReturn(country);
    ShippingOrigin origin = mock(ShippingOrigin.class);
    MerchantStore store = mock(MerchantStore.class);
    IntegrationConfiguration globalShippingConfiguration = mock(IntegrationConfiguration.class);
    IntegrationModule currentModule = mock(IntegrationModule.class);
    ShippingConfiguration shippingConfiguration = mock(ShippingConfiguration.class);

    // Act
    shippingDecisionPreProcessorImpl.prePostProcessShippingQuotes(
        quote,
        packages,
        orderTotal,
        delivery,
        origin,
        store,
        globalShippingConfiguration,
        currentModule,
        shippingConfiguration,
        new ArrayList<>(),
        Constants.DEFAULT_LOCALE);

    // Assert
    verify(droolsBeanFactory).getKieSession(isA(Resource.class));
    verify(delivery, atLeast(1)).getCountry();
    verify(delivery, atLeast(1)).getZone();
    verify(quote, atLeast(1)).getQuoteInformations();
    verify(statefulKnowledgeSessionImpl).fireAllRules();
    verify(statefulKnowledgeSessionImpl).insert(isA(Object.class));
    verify(statefulKnowledgeSessionImpl).setGlobal(eq("decision"), isA(Object.class));
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ShippingDecisionPreProcessorImpl}
   *   <li>{@link ShippingDecisionPreProcessorImpl#getModuleCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingDecisionPreProcessorImpl.<init>()",
    "String ShippingDecisionPreProcessorImpl.getModuleCode()"
  })
  public void testGettersAndSetters() {
    // Arrange, Act and Assert
    assertEquals("shippingDecisionModule", new ShippingDecisionPreProcessorImpl().getModuleCode());
  }
}
