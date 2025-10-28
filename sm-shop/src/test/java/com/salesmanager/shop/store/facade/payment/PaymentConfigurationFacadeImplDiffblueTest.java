package com.salesmanager.shop.store.facade.payment;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.payments.PaymentService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.payments.PaymentMethod;
import com.salesmanager.core.model.payments.PaymentType;
import com.salesmanager.core.model.system.IntegrationConfiguration;
import com.salesmanager.core.model.system.IntegrationModule;
import com.salesmanager.shop.model.configuration.ReadableConfiguration;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class PaymentConfigurationFacadeImplDiffblueTest {
  @InjectMocks private PaymentConfigurationFacadeImpl paymentConfigurationFacadeImpl;

  @Mock private PaymentService paymentService;

  /**
   * Test {@link PaymentConfigurationFacadeImpl#configurations(MerchantStore)}.
   *
   * <p>Method under test: {@link PaymentConfigurationFacadeImpl#configurations(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PaymentConfigurationFacadeImpl.configurations(MerchantStore)"})
  public void testConfigurations() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(paymentService.getAcceptedPaymentMethods(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> paymentConfigurationFacadeImpl.configurations(mock(MerchantStore.class)));
    verify(paymentService).getAcceptedPaymentMethods(isA(MerchantStore.class));
  }

  /**
   * Test {@link PaymentConfigurationFacadeImpl#configurations(MerchantStore)}.
   *
   * <p>Method under test: {@link PaymentConfigurationFacadeImpl#configurations(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PaymentConfigurationFacadeImpl.configurations(MerchantStore)"})
  public void testConfigurations2() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(paymentService.getAcceptedPaymentMethods(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> paymentConfigurationFacadeImpl.configurations(mock(MerchantStore.class)));
    verify(paymentService).getAcceptedPaymentMethods(isA(MerchantStore.class));
  }

  /**
   * Test {@link PaymentConfigurationFacadeImpl#configurations(MerchantStore)}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link PaymentConfigurationFacadeImpl#configurations(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PaymentConfigurationFacadeImpl.configurations(MerchantStore)"})
  public void testConfigurations_thenReturnEmpty() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(paymentService.getAcceptedPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<ReadableConfiguration> actualConfigurationsResult =
        paymentConfigurationFacadeImpl.configurations(mock(MerchantStore.class));

    // Assert
    verify(paymentService).getAcceptedPaymentMethods(isA(MerchantStore.class));
    assertTrue(actualConfigurationsResult.isEmpty());
  }

  /**
   * Test {@link PaymentConfigurationFacadeImpl#configurations(MerchantStore)}.
   *
   * <ul>
   *   <li>Then return size is one.
   * </ul>
   *
   * <p>Method under test: {@link PaymentConfigurationFacadeImpl#configurations(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PaymentConfigurationFacadeImpl.configurations(MerchantStore)"})
  public void testConfigurations_thenReturnSizeIsOne() throws ServiceException {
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

    IntegrationModule resultModule = new IntegrationModule();
    resultModule.setAuditSection(audit);
    resultModule.setBinaryImage("Binary Image");
    resultModule.setCode("Code");
    resultModule.setConfigDetails("Config Details");
    resultModule.setConfigurable("Configurable");
    resultModule.setConfiguration("Configuration");
    resultModule.setCustomModule(true);
    resultModule.setDetails(new HashMap<>());
    resultModule.setId(1L);
    resultModule.setImage("Image");
    resultModule.setModule("Module");
    resultModule.setModuleConfigs(new HashMap<>());
    resultModule.setRegions("us-east-2");
    resultModule.setRegionsSet(new HashSet<>());
    resultModule.setType("Type");

    PaymentMethod paymentMethod = new PaymentMethod();
    paymentMethod.setDefaultSelected(true);
    paymentMethod.setInformations(new IntegrationConfiguration());
    paymentMethod.setModule(resultModule);
    paymentMethod.setPaymentMethodCode("Payment Method Code");
    paymentMethod.setPaymentType(PaymentType.CREDITCARD);

    ArrayList<PaymentMethod> paymentMethodList = new ArrayList<>();
    paymentMethodList.add(paymentMethod);
    when(paymentService.getAcceptedPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(paymentMethodList);

    // Act
    List<ReadableConfiguration> actualConfigurationsResult =
        paymentConfigurationFacadeImpl.configurations(mock(MerchantStore.class));

    // Assert
    verify(paymentService).getAcceptedPaymentMethods(isA(MerchantStore.class));
    assertEquals(1, actualConfigurationsResult.size());
    ReadableConfiguration getResult = actualConfigurationsResult.get(0);
    assertNull(getResult.getCode());
    assertNull(getResult.getKey());
    assertNull(getResult.getType());
    assertNull(getResult.getValue());
    assertEquals(0L, getResult.getId().longValue());
    assertFalse(getResult.isActive());
    assertTrue(getResult.getIntegrationOptions().isEmpty());
    assertTrue(getResult.getKeys().isEmpty());
  }

  /**
   * Test {@link PaymentConfigurationFacadeImpl#configurations(MerchantStore)}.
   *
   * <ul>
   *   <li>Then return size is two.
   * </ul>
   *
   * <p>Method under test: {@link PaymentConfigurationFacadeImpl#configurations(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PaymentConfigurationFacadeImpl.configurations(MerchantStore)"})
  public void testConfigurations_thenReturnSizeIsTwo() throws ServiceException {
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

    IntegrationModule resultModule = new IntegrationModule();
    resultModule.setAuditSection(audit);
    resultModule.setBinaryImage("Binary Image");
    resultModule.setCode("Code");
    resultModule.setConfigDetails("Config Details");
    resultModule.setConfigurable("Configurable");
    resultModule.setConfiguration("Configuration");
    resultModule.setCustomModule(true);
    resultModule.setDetails(new HashMap<>());
    resultModule.setId(1L);
    resultModule.setImage("Image");
    resultModule.setModule("Module");
    resultModule.setModuleConfigs(new HashMap<>());
    resultModule.setRegions("us-east-2");
    resultModule.setRegionsSet(new HashSet<>());
    resultModule.setType("Type");

    PaymentMethod paymentMethod = new PaymentMethod();
    paymentMethod.setDefaultSelected(true);
    paymentMethod.setInformations(new IntegrationConfiguration());
    paymentMethod.setModule(resultModule);
    paymentMethod.setPaymentMethodCode("Payment Method Code");
    paymentMethod.setPaymentType(PaymentType.CREDITCARD);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    IntegrationModule resultModule2 = new IntegrationModule();
    resultModule2.setAuditSection(audit2);
    resultModule2.setBinaryImage("42");
    resultModule2.setCode("42");
    resultModule2.setConfigDetails("42");
    resultModule2.setConfigurable("42");
    resultModule2.setConfiguration("42");
    resultModule2.setCustomModule(false);
    resultModule2.setDetails(new HashMap<>());
    resultModule2.setId(2L);
    resultModule2.setImage("42");
    resultModule2.setModule("42");
    resultModule2.setModuleConfigs(new HashMap<>());
    resultModule2.setRegions("Regions");
    resultModule2.setRegionsSet(new HashSet<>());
    resultModule2.setType("42");

    PaymentMethod paymentMethod2 = new PaymentMethod();
    paymentMethod2.setDefaultSelected(false);
    paymentMethod2.setInformations(new IntegrationConfiguration());
    paymentMethod2.setModule(resultModule2);
    paymentMethod2.setPaymentMethodCode("42");
    paymentMethod2.setPaymentType(PaymentType.FREE);

    ArrayList<PaymentMethod> paymentMethodList = new ArrayList<>();
    paymentMethodList.add(paymentMethod2);
    paymentMethodList.add(paymentMethod);
    when(paymentService.getAcceptedPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(paymentMethodList);

    // Act
    List<ReadableConfiguration> actualConfigurationsResult =
        paymentConfigurationFacadeImpl.configurations(mock(MerchantStore.class));

    // Assert
    verify(paymentService).getAcceptedPaymentMethods(isA(MerchantStore.class));
    assertEquals(2, actualConfigurationsResult.size());
    ReadableConfiguration getResult = actualConfigurationsResult.get(1);
    assertNull(getResult.getCode());
    assertNull(getResult.getKey());
    assertNull(getResult.getType());
    assertNull(getResult.getValue());
    assertEquals(0L, getResult.getId().longValue());
    assertFalse(getResult.isActive());
    assertTrue(getResult.getIntegrationOptions().isEmpty());
    assertTrue(getResult.getKeys().isEmpty());
  }

  /**
   * Test {@link PaymentConfigurationFacadeImpl#configuration(String, MerchantStore)} with {@code
   * module}, {@code store}.
   *
   * <p>Method under test: {@link PaymentConfigurationFacadeImpl#configuration(String,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableConfiguration PaymentConfigurationFacadeImpl.configuration(String, MerchantStore)"
  })
  public void testConfigurationWithModuleStore() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(paymentService.getAcceptedPaymentMethods(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> paymentConfigurationFacadeImpl.configuration("Module", mock(MerchantStore.class)));
    verify(paymentService).getAcceptedPaymentMethods(isA(MerchantStore.class));
  }

  /**
   * Test {@link PaymentConfigurationFacadeImpl#configuration(String, MerchantStore)} with {@code
   * module}, {@code store}.
   *
   * <p>Method under test: {@link PaymentConfigurationFacadeImpl#configuration(String,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableConfiguration PaymentConfigurationFacadeImpl.configuration(String, MerchantStore)"
  })
  public void testConfigurationWithModuleStore2() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(paymentService.getAcceptedPaymentMethods(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> paymentConfigurationFacadeImpl.configuration("Module", mock(MerchantStore.class)));
    verify(paymentService).getAcceptedPaymentMethods(isA(MerchantStore.class));
  }

  /**
   * Test {@link PaymentConfigurationFacadeImpl#configuration(String, MerchantStore)} with {@code
   * module}, {@code store}.
   *
   * <ul>
   *   <li>Then return Code is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentConfigurationFacadeImpl#configuration(String,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableConfiguration PaymentConfigurationFacadeImpl.configuration(String, MerchantStore)"
  })
  public void testConfigurationWithModuleStore_thenReturnCodeIsNull() throws ServiceException {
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

    IntegrationModule resultModule = new IntegrationModule();
    resultModule.setAuditSection(audit);
    resultModule.setBinaryImage("Binary Image");
    resultModule.setCode("Module");
    resultModule.setConfigDetails("Config Details");
    resultModule.setConfigurable("Configurable");
    resultModule.setConfiguration("Configuration");
    resultModule.setCustomModule(true);
    resultModule.setDetails(new HashMap<>());
    resultModule.setId(1L);
    resultModule.setImage("Image");
    resultModule.setModule("Module");
    resultModule.setModuleConfigs(new HashMap<>());
    resultModule.setRegions("us-east-2");
    resultModule.setRegionsSet(new HashSet<>());
    resultModule.setType("Type");

    PaymentMethod paymentMethod = new PaymentMethod();
    paymentMethod.setDefaultSelected(true);
    paymentMethod.setInformations(new IntegrationConfiguration());
    paymentMethod.setModule(resultModule);
    paymentMethod.setPaymentMethodCode("Payment Method Code");
    paymentMethod.setPaymentType(PaymentType.CREDITCARD);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    IntegrationModule resultModule2 = new IntegrationModule();
    resultModule2.setAuditSection(audit2);
    resultModule2.setBinaryImage("Code");
    resultModule2.setCode("Code");
    resultModule2.setConfigDetails("Code");
    resultModule2.setConfigurable("Code");
    resultModule2.setConfiguration("Code");
    resultModule2.setCustomModule(false);
    resultModule2.setDetails(new HashMap<>());
    resultModule2.setId(2L);
    resultModule2.setImage("Code");
    resultModule2.setModule("Code");
    resultModule2.setModuleConfigs(new HashMap<>());
    resultModule2.setRegions("Module");
    resultModule2.setRegionsSet(new HashSet<>());
    resultModule2.setType("Code");

    PaymentMethod paymentMethod2 = new PaymentMethod();
    paymentMethod2.setDefaultSelected(false);
    paymentMethod2.setInformations(new IntegrationConfiguration());
    paymentMethod2.setModule(resultModule2);
    paymentMethod2.setPaymentMethodCode("Code");
    paymentMethod2.setPaymentType(PaymentType.FREE);

    ArrayList<PaymentMethod> paymentMethodList = new ArrayList<>();
    paymentMethodList.add(paymentMethod2);
    paymentMethodList.add(paymentMethod);
    when(paymentService.getAcceptedPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(paymentMethodList);

    // Act
    ReadableConfiguration actualConfigurationResult =
        paymentConfigurationFacadeImpl.configuration("Module", mock(MerchantStore.class));

    // Assert
    verify(paymentService).getAcceptedPaymentMethods(isA(MerchantStore.class));
    assertNull(actualConfigurationResult.getCode());
    assertNull(actualConfigurationResult.getKey());
    assertNull(actualConfigurationResult.getType());
    assertNull(actualConfigurationResult.getValue());
    assertEquals(0L, actualConfigurationResult.getId().longValue());
    assertFalse(actualConfigurationResult.isActive());
    assertTrue(actualConfigurationResult.getIntegrationOptions().isEmpty());
    assertTrue(actualConfigurationResult.getKeys().isEmpty());
  }

  /**
   * Test {@link PaymentConfigurationFacadeImpl#configuration(String, MerchantStore)} with {@code
   * module}, {@code store}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentConfigurationFacadeImpl#configuration(String,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableConfiguration PaymentConfigurationFacadeImpl.configuration(String, MerchantStore)"
  })
  public void testConfigurationWithModuleStore_thenReturnNull() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(paymentService.getAcceptedPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());

    // Act
    ReadableConfiguration actualConfigurationResult =
        paymentConfigurationFacadeImpl.configuration("Module", mock(MerchantStore.class));

    // Assert
    verify(paymentService).getAcceptedPaymentMethods(isA(MerchantStore.class));
    assertNull(actualConfigurationResult);
  }

  /**
   * Test {@link PaymentConfigurationFacadeImpl#configuration(String, MerchantStore)} with {@code
   * module}, {@code store}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentConfigurationFacadeImpl#configuration(String,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableConfiguration PaymentConfigurationFacadeImpl.configuration(String, MerchantStore)"
  })
  public void testConfigurationWithModuleStore_thenReturnNull2() throws ServiceException {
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

    IntegrationModule resultModule = new IntegrationModule();
    resultModule.setAuditSection(audit);
    resultModule.setBinaryImage("Binary Image");
    resultModule.setCode("Code");
    resultModule.setConfigDetails("Config Details");
    resultModule.setConfigurable("Configurable");
    resultModule.setConfiguration("Configuration");
    resultModule.setCustomModule(true);
    resultModule.setDetails(new HashMap<>());
    resultModule.setId(1L);
    resultModule.setImage("Image");
    resultModule.setModule("Module");
    resultModule.setModuleConfigs(new HashMap<>());
    resultModule.setRegions("us-east-2");
    resultModule.setRegionsSet(new HashSet<>());
    resultModule.setType("Type");

    PaymentMethod paymentMethod = new PaymentMethod();
    paymentMethod.setDefaultSelected(true);
    paymentMethod.setInformations(new IntegrationConfiguration());
    paymentMethod.setModule(resultModule);
    paymentMethod.setPaymentMethodCode("Payment Method Code");
    paymentMethod.setPaymentType(PaymentType.CREDITCARD);

    ArrayList<PaymentMethod> paymentMethodList = new ArrayList<>();
    paymentMethodList.add(paymentMethod);
    when(paymentService.getAcceptedPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(paymentMethodList);

    // Act
    ReadableConfiguration actualConfigurationResult =
        paymentConfigurationFacadeImpl.configuration("Module", mock(MerchantStore.class));

    // Assert
    verify(paymentService).getAcceptedPaymentMethods(isA(MerchantStore.class));
    assertNull(actualConfigurationResult);
  }

  /**
   * Test {@link PaymentConfigurationFacadeImpl#configuration(String, MerchantStore)} with {@code
   * module}, {@code store}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentConfigurationFacadeImpl#configuration(String,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableConfiguration PaymentConfigurationFacadeImpl.configuration(String, MerchantStore)"
  })
  public void testConfigurationWithModuleStore_thenReturnNull3() throws ServiceException {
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

    IntegrationModule resultModule = new IntegrationModule();
    resultModule.setAuditSection(audit);
    resultModule.setBinaryImage("Binary Image");
    resultModule.setCode("Code");
    resultModule.setConfigDetails("Config Details");
    resultModule.setConfigurable("Configurable");
    resultModule.setConfiguration("Configuration");
    resultModule.setCustomModule(true);
    resultModule.setDetails(new HashMap<>());
    resultModule.setId(1L);
    resultModule.setImage("Image");
    resultModule.setModule("Module");
    resultModule.setModuleConfigs(new HashMap<>());
    resultModule.setRegions("us-east-2");
    resultModule.setRegionsSet(new HashSet<>());
    resultModule.setType("Type");

    PaymentMethod paymentMethod = new PaymentMethod();
    paymentMethod.setDefaultSelected(true);
    paymentMethod.setInformations(new IntegrationConfiguration());
    paymentMethod.setModule(resultModule);
    paymentMethod.setPaymentMethodCode("Payment Method Code");
    paymentMethod.setPaymentType(PaymentType.CREDITCARD);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    IntegrationModule resultModule2 = new IntegrationModule();
    resultModule2.setAuditSection(audit2);
    resultModule2.setBinaryImage("Code");
    resultModule2.setCode("Code");
    resultModule2.setConfigDetails("Code");
    resultModule2.setConfigurable("Code");
    resultModule2.setConfiguration("Code");
    resultModule2.setCustomModule(false);
    resultModule2.setDetails(new HashMap<>());
    resultModule2.setId(2L);
    resultModule2.setImage("Code");
    resultModule2.setModule("Code");
    resultModule2.setModuleConfigs(new HashMap<>());
    resultModule2.setRegions("Module");
    resultModule2.setRegionsSet(new HashSet<>());
    resultModule2.setType("Code");

    PaymentMethod paymentMethod2 = new PaymentMethod();
    paymentMethod2.setDefaultSelected(false);
    paymentMethod2.setInformations(new IntegrationConfiguration());
    paymentMethod2.setModule(resultModule2);
    paymentMethod2.setPaymentMethodCode("Code");
    paymentMethod2.setPaymentType(PaymentType.FREE);

    ArrayList<PaymentMethod> paymentMethodList = new ArrayList<>();
    paymentMethodList.add(paymentMethod2);
    paymentMethodList.add(paymentMethod);
    when(paymentService.getAcceptedPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(paymentMethodList);

    // Act
    ReadableConfiguration actualConfigurationResult =
        paymentConfigurationFacadeImpl.configuration("Module", mock(MerchantStore.class));

    // Assert
    verify(paymentService).getAcceptedPaymentMethods(isA(MerchantStore.class));
    assertNull(actualConfigurationResult);
  }
}
