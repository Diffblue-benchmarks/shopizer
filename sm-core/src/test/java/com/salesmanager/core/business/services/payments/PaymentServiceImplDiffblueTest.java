package com.salesmanager.core.business.services.payments;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.modules.integration.payment.impl.BeanStreamPayment;
import com.salesmanager.core.business.services.system.MerchantConfigurationService;
import com.salesmanager.core.business.services.system.ModuleConfigurationService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.customer.Customer;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.payments.Payment;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.system.IntegrationModule;
import com.salesmanager.core.modules.integration.payment.model.PaymentModule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class PaymentServiceImplDiffblueTest {
  @Mock private Map<String, PaymentModule> map;

  @Mock private MerchantConfigurationService merchantConfigurationService;

  @Mock private ModuleConfigurationService moduleConfigurationService;

  @InjectMocks private PaymentServiceImpl paymentServiceImpl;

  /**
   * Test {@link PaymentServiceImpl#getPaymentMethods(MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code Code}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#getPaymentMethods(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PaymentServiceImpl.getPaymentMethods(MerchantStore)"})
  public void testGetPaymentMethods_givenGeoZoneCodeIsCode() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("PAYMENT");
    integrationModule.setCode("PAYMENT");
    integrationModule.setConfigDetails("PAYMENT");
    integrationModule.setConfigurable("PAYMENT");
    integrationModule.setConfiguration("PAYMENT");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("PAYMENT");
    integrationModule.setModule("PAYMENT");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("PAYMENT");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(moduleConfigurationService.getIntegrationModules(Mockito.<String>any()))
        .thenReturn(integrationModuleList);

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

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCountry()).thenReturn(country);

    // Act
    List<IntegrationModule> actualPaymentMethods = paymentServiceImpl.getPaymentMethods(store);

    // Assert
    verify(moduleConfigurationService).getIntegrationModules("PAYMENT");
    verify(store).getCountry();
    assertTrue(actualPaymentMethods.isEmpty());
  }

  /**
   * Test {@link PaymentServiceImpl#getPaymentMethods(MerchantStore)}.
   *
   * <ul>
   *   <li>Then throw {@link IllegalArgumentException}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#getPaymentMethods(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PaymentServiceImpl.getPaymentMethods(MerchantStore)"})
  public void testGetPaymentMethods_thenThrowIllegalArgumentException() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(moduleConfigurationService.getIntegrationModules(Mockito.<String>any()))
        .thenThrow(new IllegalArgumentException());

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class,
        () -> paymentServiceImpl.getPaymentMethods(mock(MerchantStore.class)));
    verify(moduleConfigurationService).getIntegrationModules("PAYMENT");
  }

  /**
   * Test {@link PaymentServiceImpl#getPaymentMethods(MerchantStore)}.
   *
   * <ul>
   *   <li>When {@link MerchantStore}.
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#getPaymentMethods(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PaymentServiceImpl.getPaymentMethods(MerchantStore)"})
  public void testGetPaymentMethods_whenMerchantStore_thenReturnEmpty() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(moduleConfigurationService.getIntegrationModules(Mockito.<String>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<IntegrationModule> actualPaymentMethods =
        paymentServiceImpl.getPaymentMethods(mock(MerchantStore.class));

    // Assert
    verify(moduleConfigurationService).getIntegrationModules("PAYMENT");
    assertTrue(actualPaymentMethods.isEmpty());
  }

  /**
   * Test {@link PaymentServiceImpl#getAcceptedPaymentMethods(MerchantStore)}.
   *
   * <p>Method under test: {@link PaymentServiceImpl#getAcceptedPaymentMethods(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PaymentServiceImpl.getAcceptedPaymentMethods(MerchantStore)"})
  public void testGetAcceptedPaymentMethods() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(merchantConfigurationService.getMerchantConfiguration(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> paymentServiceImpl.getAcceptedPaymentMethods(mock(MerchantStore.class)));
    verify(merchantConfigurationService)
        .getMerchantConfiguration(eq("PAYMENT"), isA(MerchantStore.class));
  }

  /**
   * Test {@link PaymentServiceImpl#getPaymentMethodByType(MerchantStore, String)}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code Code}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#getPaymentMethodByType(MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationModule PaymentServiceImpl.getPaymentMethodByType(MerchantStore, String)"
  })
  public void testGetPaymentMethodByType_givenGeoZoneCodeIsCode() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("PAYMENT");
    integrationModule.setCode("PAYMENT");
    integrationModule.setConfigDetails("PAYMENT");
    integrationModule.setConfigurable("PAYMENT");
    integrationModule.setConfiguration("PAYMENT");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("PAYMENT");
    integrationModule.setModule("PAYMENT");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("PAYMENT");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(moduleConfigurationService.getIntegrationModules(Mockito.<String>any()))
        .thenReturn(integrationModuleList);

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

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCountry()).thenReturn(country);

    // Act
    IntegrationModule actualPaymentMethodByType =
        paymentServiceImpl.getPaymentMethodByType(store, "Type");

    // Assert
    verify(moduleConfigurationService).getIntegrationModules("PAYMENT");
    verify(store).getCountry();
    assertNull(actualPaymentMethodByType);
  }

  /**
   * Test {@link PaymentServiceImpl#getPaymentMethodByType(MerchantStore, String)}.
   *
   * <ul>
   *   <li>Then throw {@link IllegalArgumentException}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#getPaymentMethodByType(MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationModule PaymentServiceImpl.getPaymentMethodByType(MerchantStore, String)"
  })
  public void testGetPaymentMethodByType_thenThrowIllegalArgumentException()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(moduleConfigurationService.getIntegrationModules(Mockito.<String>any()))
        .thenThrow(new IllegalArgumentException());

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class,
        () -> paymentServiceImpl.getPaymentMethodByType(mock(MerchantStore.class), "Type"));
    verify(moduleConfigurationService).getIntegrationModules("PAYMENT");
  }

  /**
   * Test {@link PaymentServiceImpl#getPaymentMethodByType(MerchantStore, String)}.
   *
   * <ul>
   *   <li>When {@link MerchantStore}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#getPaymentMethodByType(MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationModule PaymentServiceImpl.getPaymentMethodByType(MerchantStore, String)"
  })
  public void testGetPaymentMethodByType_whenMerchantStore_thenReturnNull()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(moduleConfigurationService.getIntegrationModules(Mockito.<String>any()))
        .thenReturn(new ArrayList<>());

    // Act
    IntegrationModule actualPaymentMethodByType =
        paymentServiceImpl.getPaymentMethodByType(mock(MerchantStore.class), "Type");

    // Assert
    verify(moduleConfigurationService).getIntegrationModules("PAYMENT");
    assertNull(actualPaymentMethodByType);
  }

  /**
   * Test {@link PaymentServiceImpl#getPaymentMethodByCode(MerchantStore, String)}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code Code}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#getPaymentMethodByCode(MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationModule PaymentServiceImpl.getPaymentMethodByCode(MerchantStore, String)"
  })
  public void testGetPaymentMethodByCode_givenGeoZoneCodeIsCode() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("PAYMENT");
    integrationModule.setCode("PAYMENT");
    integrationModule.setConfigDetails("PAYMENT");
    integrationModule.setConfigurable("PAYMENT");
    integrationModule.setConfiguration("PAYMENT");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("PAYMENT");
    integrationModule.setModule("PAYMENT");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("PAYMENT");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(moduleConfigurationService.getIntegrationModules(Mockito.<String>any()))
        .thenReturn(integrationModuleList);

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

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCountry()).thenReturn(country);

    // Act
    IntegrationModule actualPaymentMethodByCode =
        paymentServiceImpl.getPaymentMethodByCode(store, "Code");

    // Assert
    verify(moduleConfigurationService).getIntegrationModules("PAYMENT");
    verify(store).getCountry();
    assertNull(actualPaymentMethodByCode);
  }

  /**
   * Test {@link PaymentServiceImpl#getPaymentMethodByCode(MerchantStore, String)}.
   *
   * <ul>
   *   <li>Then throw {@link IllegalArgumentException}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#getPaymentMethodByCode(MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationModule PaymentServiceImpl.getPaymentMethodByCode(MerchantStore, String)"
  })
  public void testGetPaymentMethodByCode_thenThrowIllegalArgumentException()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(moduleConfigurationService.getIntegrationModules(Mockito.<String>any()))
        .thenThrow(new IllegalArgumentException());

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class,
        () -> paymentServiceImpl.getPaymentMethodByCode(mock(MerchantStore.class), "Code"));
    verify(moduleConfigurationService).getIntegrationModules("PAYMENT");
  }

  /**
   * Test {@link PaymentServiceImpl#getPaymentMethodByCode(MerchantStore, String)}.
   *
   * <ul>
   *   <li>When {@link MerchantStore}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#getPaymentMethodByCode(MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationModule PaymentServiceImpl.getPaymentMethodByCode(MerchantStore, String)"
  })
  public void testGetPaymentMethodByCode_whenMerchantStore_thenReturnNull()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(moduleConfigurationService.getIntegrationModules(Mockito.<String>any()))
        .thenReturn(new ArrayList<>());

    // Act
    IntegrationModule actualPaymentMethodByCode =
        paymentServiceImpl.getPaymentMethodByCode(mock(MerchantStore.class), "Code");

    // Assert
    verify(moduleConfigurationService).getIntegrationModules("PAYMENT");
    assertNull(actualPaymentMethodByCode);
  }

  /**
   * Test {@link PaymentServiceImpl#getPaymentConfiguration(String, MerchantStore)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#getPaymentConfiguration(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.system.IntegrationConfiguration PaymentServiceImpl.getPaymentConfiguration(String, MerchantStore)"
  })
  public void testGetPaymentConfiguration_thenThrowServiceException() throws ServiceException {
    // Arrange
    when(merchantConfigurationService.getMerchantConfiguration(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> paymentServiceImpl.getPaymentConfiguration("Module Code", new MerchantStore()));
    verify(merchantConfigurationService)
        .getMerchantConfiguration(eq("PAYMENT"), isA(MerchantStore.class));
  }

  /**
   * Test {@link PaymentServiceImpl#getPaymentModulesConfigured(MerchantStore)}.
   *
   * <p>Method under test: {@link PaymentServiceImpl#getPaymentModulesConfigured(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map PaymentServiceImpl.getPaymentModulesConfigured(MerchantStore)"})
  public void testGetPaymentModulesConfigured() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(merchantConfigurationService.getMerchantConfiguration(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> paymentServiceImpl.getPaymentModulesConfigured(mock(MerchantStore.class)));
    verify(merchantConfigurationService)
        .getMerchantConfiguration(eq("PAYMENT"), isA(MerchantStore.class));
  }

  /**
   * Test {@link PaymentServiceImpl#getPaymentModule(String)}.
   *
   * <ul>
   *   <li>Then return {@link BeanStreamPayment}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#getPaymentModule(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PaymentModule PaymentServiceImpl.getPaymentModule(String)"})
  public void testGetPaymentModule_thenReturnBeanStreamPayment() throws ServiceException {
    // Arrange
    BeanStreamPayment beanStreamPayment = new BeanStreamPayment();
    when(map.get(Mockito.<Object>any())).thenReturn(beanStreamPayment);

    // Act
    PaymentModule actualPaymentModule = paymentServiceImpl.getPaymentModule("Payment Module Code");

    // Assert
    verify(map).get(isA(Object.class));
    assertTrue(actualPaymentModule instanceof BeanStreamPayment);
    assertSame(beanStreamPayment, actualPaymentModule);
  }

  /**
   * Test {@link PaymentServiceImpl#initTransaction(Customer, Payment, MerchantStore)} with {@code
   * customer}, {@code payment}, {@code store}.
   *
   * <ul>
   *   <li>Then throw {@link IllegalArgumentException}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#initTransaction(Customer, Payment,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.payments.Transaction PaymentServiceImpl.initTransaction(Customer, Payment, MerchantStore)"
  })
  public void testInitTransactionWithCustomerPaymentStore_thenThrowIllegalArgumentException()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    PaymentServiceImpl paymentServiceImpl = new PaymentServiceImpl();
    Customer customer = mock(Customer.class);

    Payment payment = mock(Payment.class);
    doThrow(new IllegalArgumentException()).when(payment).setCurrency(Mockito.<Currency>any());
    when(payment.getAmount()).thenReturn(new BigDecimal("2.3"));

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCurrency()).thenReturn(currency);

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class,
        () -> paymentServiceImpl.initTransaction(customer, payment, store));
    verify(store).getCurrency();
    verify(payment).getAmount();
    verify(payment).setCurrency(isA(Currency.class));
  }

  /**
   * Test {@link PaymentServiceImpl#initTransaction(Customer, Payment, MerchantStore)} with {@code
   * customer}, {@code payment}, {@code store}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#initTransaction(Customer, Payment,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.payments.Transaction PaymentServiceImpl.initTransaction(Customer, Payment, MerchantStore)"
  })
  public void testInitTransactionWithCustomerPaymentStore_thenThrowServiceException()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(merchantConfigurationService.getMerchantConfiguration(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException());
    Customer customer = mock(Customer.class);

    Payment payment = mock(Payment.class);
    doNothing().when(payment).setCurrency(Mockito.<Currency>any());
    when(payment.getAmount()).thenReturn(new BigDecimal("2.3"));

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCurrency()).thenReturn(currency);

    // Act and Assert
    assertThrows(
        ServiceException.class, () -> paymentServiceImpl.initTransaction(customer, payment, store));
    verify(merchantConfigurationService)
        .getMerchantConfiguration(eq("PAYMENT"), isA(MerchantStore.class));
    verify(store).getCurrency();
    verify(payment, atLeast(1)).getAmount();
    verify(payment).setCurrency(isA(Currency.class));
  }
}
