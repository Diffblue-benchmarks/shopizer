package com.salesmanager.shop.store.api.v1.payment;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.payments.PaymentService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.system.IntegrationConfiguration;
import com.salesmanager.core.model.system.IntegrationModule;
import com.salesmanager.shop.model.system.IntegrationModuleConfiguration;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      PaymentApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class PaymentApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private PaymentApi paymentApi;

  @MockBean private PaymentService paymentService;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link PaymentApi#paymentModules(MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link AuditSection} (default constructor) ModifiedBy is {@code Jan 1, 2020 9:00am
   *       GMT+0100}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentApi#paymentModules(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List PaymentApi.paymentModules(MerchantStore, Language)"})
  public void testPaymentModules_givenAuditSectionModifiedByIsJan12020900amGmt0100()
      throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("?");
    integrationModule.setCode("?");
    integrationModule.setConfigDetails("?");
    integrationModule.setConfigurable("?");
    integrationModule.setConfiguration("?");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("?");
    integrationModule.setModule("?");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("?");

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    IntegrationModule integrationModule2 = new IntegrationModule();
    integrationModule2.setAuditSection(audit2);
    integrationModule2.setBinaryImage("Binary Image");
    integrationModule2.setCode("Code");
    integrationModule2.setConfigDetails("Config Details");
    integrationModule2.setConfigurable("Configurable");
    integrationModule2.setConfiguration("Configuration");
    integrationModule2.setCustomModule(false);
    integrationModule2.setDetails(new HashMap<>());
    integrationModule2.setId(2L);
    integrationModule2.setImage("Image");
    integrationModule2.setModule("Module");
    integrationModule2.setModuleConfigs(new HashMap<>());
    integrationModule2.setRegions("?");
    integrationModule2.setRegionsSet(new HashSet<>());
    integrationModule2.setType("Type");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule2);
    integrationModuleList.add(integrationModule);
    when(paymentService.getPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(integrationModuleList);
    when(paymentService.getPaymentModulesConfigured(Mockito.<MerchantStore>any()))
        .thenReturn(new HashMap<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/payment");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "[{\"code\":\"Code\",\"active\":false,\"configured\":false,\"image\":\"Image\",\"binaryImage\":\"Binary Image\","
                        + "\"requiredKeys\":[],\"configurable\":\"Configurable\"},{\"code\":\"?\",\"active\":false,\"configured\":false,\"image"
                        + "\":\"?\",\"binaryImage\":\"?\",\"requiredKeys\":[],\"configurable\":\"?\"}]"));
  }

  /**
   * Test {@link PaymentApi#paymentModules(MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string a string.
   * </ul>
   *
   * <p>Method under test: {@link PaymentApi#paymentModules(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List PaymentApi.paymentModules(MerchantStore, Language)"})
  public void testPaymentModules_thenContentStringAString() throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("?");
    integrationModule.setCode("?");
    integrationModule.setConfigDetails("?");
    integrationModule.setConfigurable("?");
    integrationModule.setConfiguration("?");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("?");
    integrationModule.setModule("?");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("?");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(paymentService.getPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(integrationModuleList);
    when(paymentService.getPaymentModulesConfigured(Mockito.<MerchantStore>any()))
        .thenReturn(new HashMap<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/payment");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "[{\"code\":\"?\",\"active\":false,\"configured\":false,\"image\":\"?\",\"binaryImage\":\"?\",\"requiredKeys\":[],"
                        + "\"configurable\":\"?\"}]"));
  }

  /**
   * Test {@link PaymentApi#paymentModules(MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string {@code []}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentApi#paymentModules(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List PaymentApi.paymentModules(MerchantStore, Language)"})
  public void testPaymentModules_thenContentStringLeftSquareBracketRightSquareBracket()
      throws Exception {
    // Arrange
    when(paymentService.getPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    when(paymentService.getPaymentModulesConfigured(Mockito.<MerchantStore>any()))
        .thenReturn(new HashMap<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/payment");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link PaymentApi#paymentModules(MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link PaymentApi#paymentModules(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List PaymentApi.paymentModules(MerchantStore, Language)"})
  public void testPaymentModules_thenStatusFourHundred() throws Exception {
    // Arrange
    when(paymentService.getPaymentMethods(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException(1));
    when(paymentService.getPaymentModulesConfigured(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException(1));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/payment");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"500\",\"message\":\"Error getting payment modules\"}"));
  }

  /**
   * Test {@link PaymentApi#configure(IntegrationModuleConfiguration, MerchantStore)}.
   *
   * <p>Method under test: {@link PaymentApi#configure(IntegrationModuleConfiguration,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PaymentApi.configure(IntegrationModuleConfiguration, MerchantStore)"})
  public void testConfigure() throws Exception {
    // Arrange
    when(paymentService.getPaymentMethods(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException(1));

    IntegrationModuleConfiguration integrationModuleConfiguration =
        new IntegrationModuleConfiguration();
    integrationModuleConfiguration.setActive(true);
    integrationModuleConfiguration.setCode("Code");
    integrationModuleConfiguration.setConfigurable("Configurable");
    integrationModuleConfiguration.setDefaultSelected(true);
    integrationModuleConfiguration.setIntegrationKeys(new HashMap<>());
    integrationModuleConfiguration.setIntegrationOptions(new HashMap<>());
    integrationModuleConfiguration.setRequiredKeys(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(integrationModuleConfiguration);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/modules/payment")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"500\",\"message\":\"Error saving payment module\"}"));
  }

  /**
   * Test {@link PaymentApi#configure(IntegrationModuleConfiguration, MerchantStore)}.
   *
   * <p>Method under test: {@link PaymentApi#configure(IntegrationModuleConfiguration,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PaymentApi.configure(IntegrationModuleConfiguration, MerchantStore)"})
  public void testConfigure2() throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("?");
    integrationModule.setCode("?");
    integrationModule.setConfigDetails("?");
    integrationModule.setConfigurable("?");
    integrationModule.setConfiguration("?");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("?");
    integrationModule.setModule("?");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("?");

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    IntegrationModule integrationModule2 = new IntegrationModule();
    integrationModule2.setAuditSection(audit2);
    integrationModule2.setBinaryImage("404");
    integrationModule2.setCode("404");
    integrationModule2.setConfigDetails("404");
    integrationModule2.setConfigurable("404");
    integrationModule2.setConfiguration("404");
    integrationModule2.setCustomModule(false);
    integrationModule2.setDetails(new HashMap<>());
    integrationModule2.setId(2L);
    integrationModule2.setImage("404");
    integrationModule2.setModule("404");
    integrationModule2.setModuleConfigs(new HashMap<>());
    integrationModule2.setRegions("?");
    integrationModule2.setRegionsSet(new HashSet<>());
    integrationModule2.setType("404");

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("?");

    IntegrationModule integrationModule3 = new IntegrationModule();
    integrationModule3.setAuditSection(audit3);
    integrationModule3.setBinaryImage("Binary Image");
    integrationModule3.setCode("Code");
    integrationModule3.setConfigDetails("Config Details");
    integrationModule3.setConfigurable("Configurable");
    integrationModule3.setConfiguration("Configuration");
    integrationModule3.setCustomModule(true);
    integrationModule3.setDetails(new HashMap<>());
    integrationModule3.setId(3L);
    integrationModule3.setImage("Image");
    integrationModule3.setModule("Module");
    integrationModule3.setModuleConfigs(new HashMap<>());
    integrationModule3.setRegions("404");
    integrationModule3.setRegionsSet(new HashSet<>());
    integrationModule3.setType("Type");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule3);
    integrationModuleList.add(integrationModule2);
    integrationModuleList.add(integrationModule);
    when(paymentService.getPaymentModulesConfigured(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException(3));
    doThrow(new ServiceException(3))
        .when(paymentService)
        .savePaymentModuleConfiguration(
            Mockito.<IntegrationConfiguration>any(), Mockito.<MerchantStore>any());
    when(paymentService.getPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(integrationModuleList);

    IntegrationModuleConfiguration integrationModuleConfiguration =
        new IntegrationModuleConfiguration();
    integrationModuleConfiguration.setActive(true);
    integrationModuleConfiguration.setCode("Code");
    integrationModuleConfiguration.setConfigurable("Configurable");
    integrationModuleConfiguration.setDefaultSelected(true);
    integrationModuleConfiguration.setIntegrationKeys(new HashMap<>());
    integrationModuleConfiguration.setIntegrationOptions(new HashMap<>());
    integrationModuleConfiguration.setRequiredKeys(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(integrationModuleConfiguration);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/modules/payment")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"500\",\"message\":\"Error saving payment module\"}"));
  }

  /**
   * Test {@link PaymentApi#configure(IntegrationModuleConfiguration, MerchantStore)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"404","message":"An error occurred"}}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentApi#configure(IntegrationModuleConfiguration,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PaymentApi.configure(IntegrationModuleConfiguration, MerchantStore)"})
  public void testConfigure_thenContentStringErrorCode404MessageAnErrorOccurred() throws Exception {
    // Arrange
    when(paymentService.getPaymentMethods(Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    IntegrationModuleConfiguration integrationModuleConfiguration =
        new IntegrationModuleConfiguration();
    integrationModuleConfiguration.setActive(true);
    integrationModuleConfiguration.setCode("Code");
    integrationModuleConfiguration.setConfigurable("Configurable");
    integrationModuleConfiguration.setDefaultSelected(true);
    integrationModuleConfiguration.setIntegrationKeys(new HashMap<>());
    integrationModuleConfiguration.setIntegrationOptions(new HashMap<>());
    integrationModuleConfiguration.setRequiredKeys(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(integrationModuleConfiguration);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/modules/payment")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link PaymentApi#configure(IntegrationModuleConfiguration, MerchantStore)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"404","message":"Payment module [Code] not
   *       found"}}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentApi#configure(IntegrationModuleConfiguration,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PaymentApi.configure(IntegrationModuleConfiguration, MerchantStore)"})
  public void testConfigure_thenContentStringErrorCode404MessagePaymentModuleCodeNotFound()
      throws Exception {
    // Arrange
    when(paymentService.getPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());

    IntegrationModuleConfiguration integrationModuleConfiguration =
        new IntegrationModuleConfiguration();
    integrationModuleConfiguration.setActive(true);
    integrationModuleConfiguration.setCode("Code");
    integrationModuleConfiguration.setConfigurable("Configurable");
    integrationModuleConfiguration.setDefaultSelected(true);
    integrationModuleConfiguration.setIntegrationKeys(new HashMap<>());
    integrationModuleConfiguration.setIntegrationOptions(new HashMap<>());
    integrationModuleConfiguration.setRequiredKeys(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(integrationModuleConfiguration);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/modules/payment")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"Payment module [Code] not found\"}"));
  }

  /**
   * Test {@link PaymentApi#configure(IntegrationModuleConfiguration, MerchantStore)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"404","message":"Payment module [Code] not
   *       found"}}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentApi#configure(IntegrationModuleConfiguration,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PaymentApi.configure(IntegrationModuleConfiguration, MerchantStore)"})
  public void testConfigure_thenContentStringErrorCode404MessagePaymentModuleCodeNotFound2()
      throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("?");
    integrationModule.setCode("?");
    integrationModule.setConfigDetails("?");
    integrationModule.setConfigurable("?");
    integrationModule.setConfiguration("?");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("?");
    integrationModule.setModule("?");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("?");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(paymentService.getPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(integrationModuleList);

    IntegrationModuleConfiguration integrationModuleConfiguration =
        new IntegrationModuleConfiguration();
    integrationModuleConfiguration.setActive(true);
    integrationModuleConfiguration.setCode("Code");
    integrationModuleConfiguration.setConfigurable("Configurable");
    integrationModuleConfiguration.setDefaultSelected(true);
    integrationModuleConfiguration.setIntegrationKeys(new HashMap<>());
    integrationModuleConfiguration.setIntegrationOptions(new HashMap<>());
    integrationModuleConfiguration.setRequiredKeys(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(integrationModuleConfiguration);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/modules/payment")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"Payment module [Code] not found\"}"));
  }

  /**
   * Test {@link PaymentApi#configure(IntegrationModuleConfiguration, MerchantStore)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"404","message":"Payment module [Code] not
   *       found"}}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentApi#configure(IntegrationModuleConfiguration,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PaymentApi.configure(IntegrationModuleConfiguration, MerchantStore)"})
  public void testConfigure_thenContentStringErrorCode404MessagePaymentModuleCodeNotFound3()
      throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("?");
    integrationModule.setCode("?");
    integrationModule.setConfigDetails("?");
    integrationModule.setConfigurable("?");
    integrationModule.setConfiguration("?");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("?");
    integrationModule.setModule("?");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("?");

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    IntegrationModule integrationModule2 = new IntegrationModule();
    integrationModule2.setAuditSection(audit2);
    integrationModule2.setBinaryImage("404");
    integrationModule2.setCode("404");
    integrationModule2.setConfigDetails("404");
    integrationModule2.setConfigurable("404");
    integrationModule2.setConfiguration("404");
    integrationModule2.setCustomModule(false);
    integrationModule2.setDetails(new HashMap<>());
    integrationModule2.setId(2L);
    integrationModule2.setImage("404");
    integrationModule2.setModule("404");
    integrationModule2.setModuleConfigs(new HashMap<>());
    integrationModule2.setRegions("?");
    integrationModule2.setRegionsSet(new HashSet<>());
    integrationModule2.setType("404");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule2);
    integrationModuleList.add(integrationModule);
    when(paymentService.getPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(integrationModuleList);

    IntegrationModuleConfiguration integrationModuleConfiguration =
        new IntegrationModuleConfiguration();
    integrationModuleConfiguration.setActive(true);
    integrationModuleConfiguration.setCode("Code");
    integrationModuleConfiguration.setConfigurable("Configurable");
    integrationModuleConfiguration.setDefaultSelected(true);
    integrationModuleConfiguration.setIntegrationKeys(new HashMap<>());
    integrationModuleConfiguration.setIntegrationOptions(new HashMap<>());
    integrationModuleConfiguration.setRequiredKeys(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(integrationModuleConfiguration);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/modules/payment")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"Payment module [Code] not found\"}"));
  }

  /**
   * Test {@link PaymentApi#configure(IntegrationModuleConfiguration, MerchantStore)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentApi#configure(IntegrationModuleConfiguration,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PaymentApi.configure(IntegrationModuleConfiguration, MerchantStore)"})
  public void testConfigure_thenStatusIsOk() throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("?");
    integrationModule.setCode("?");
    integrationModule.setConfigDetails("?");
    integrationModule.setConfigurable("?");
    integrationModule.setConfiguration("?");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(1L);
    integrationModule.setImage("?");
    integrationModule.setModule("?");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("us-east-2");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("?");

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    IntegrationModule integrationModule2 = new IntegrationModule();
    integrationModule2.setAuditSection(audit2);
    integrationModule2.setBinaryImage("404");
    integrationModule2.setCode("404");
    integrationModule2.setConfigDetails("404");
    integrationModule2.setConfigurable("404");
    integrationModule2.setConfiguration("404");
    integrationModule2.setCustomModule(false);
    integrationModule2.setDetails(new HashMap<>());
    integrationModule2.setId(2L);
    integrationModule2.setImage("404");
    integrationModule2.setModule("404");
    integrationModule2.setModuleConfigs(new HashMap<>());
    integrationModule2.setRegions("?");
    integrationModule2.setRegionsSet(new HashSet<>());
    integrationModule2.setType("404");

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("?");

    IntegrationModule integrationModule3 = new IntegrationModule();
    integrationModule3.setAuditSection(audit3);
    integrationModule3.setBinaryImage("Binary Image");
    integrationModule3.setCode("Code");
    integrationModule3.setConfigDetails("Config Details");
    integrationModule3.setConfigurable("Configurable");
    integrationModule3.setConfiguration("Configuration");
    integrationModule3.setCustomModule(true);
    integrationModule3.setDetails(new HashMap<>());
    integrationModule3.setId(3L);
    integrationModule3.setImage("Image");
    integrationModule3.setModule("Module");
    integrationModule3.setModuleConfigs(new HashMap<>());
    integrationModule3.setRegions("404");
    integrationModule3.setRegionsSet(new HashSet<>());
    integrationModule3.setType("Type");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule3);
    integrationModuleList.add(integrationModule2);
    integrationModuleList.add(integrationModule);
    when(paymentService.getPaymentModulesConfigured(Mockito.<MerchantStore>any()))
        .thenReturn(new HashMap<>());
    doNothing()
        .when(paymentService)
        .savePaymentModuleConfiguration(
            Mockito.<IntegrationConfiguration>any(), Mockito.<MerchantStore>any());
    when(paymentService.getPaymentMethods(Mockito.<MerchantStore>any()))
        .thenReturn(integrationModuleList);

    IntegrationModuleConfiguration integrationModuleConfiguration =
        new IntegrationModuleConfiguration();
    integrationModuleConfiguration.setActive(true);
    integrationModuleConfiguration.setCode("Code");
    integrationModuleConfiguration.setConfigurable("Configurable");
    integrationModuleConfiguration.setDefaultSelected(true);
    integrationModuleConfiguration.setIntegrationKeys(new HashMap<>());
    integrationModuleConfiguration.setIntegrationOptions(new HashMap<>());
    integrationModuleConfiguration.setRequiredKeys(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(integrationModuleConfiguration);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/modules/payment")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link PaymentApi#paymentModule(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link PaymentApi#paymentModule(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationModuleConfiguration PaymentApi.paymentModule(String, MerchantStore, Language)"
  })
  public void testPaymentModule() throws Exception {
    // Arrange
    when(paymentService.getPaymentMethodByCode(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenThrow(new ServiceException(1));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/payment/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Error getting payment module [Code]\"}"));
  }

  /**
   * Test {@link PaymentApi#paymentModule(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link PaymentApi#paymentModule(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationModuleConfiguration PaymentApi.paymentModule(String, MerchantStore, Language)"
  })
  public void testPaymentModule2() throws Exception {
    // Arrange
    when(paymentService.getPaymentMethodByCode(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/payment/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link PaymentApi#paymentModule(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link PaymentApi#paymentModule(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationModuleConfiguration PaymentApi.paymentModule(String, MerchantStore, Language)"
  })
  public void testPaymentModule3() throws Exception {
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
    when(paymentService.getPaymentConfiguration(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(new IntegrationConfiguration());
    when(paymentService.getPaymentMethodByCode(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenReturn(integrationModule);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/payment/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"code\":\"Code\",\"active\":false,\"defaultSelected\":false,\"integrationKeys\":{},\"integrationOptions\":{},"
                        + "\"requiredKeys\":[],\"configurable\":\"Configurable\"}"));
  }

  /**
   * Test {@link PaymentApi#paymentModule(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link PaymentApi#paymentModule(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationModuleConfiguration PaymentApi.paymentModule(String, MerchantStore, Language)"
  })
  public void testPaymentModule4() throws Exception {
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
    when(paymentService.getPaymentConfiguration(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException(3));
    when(paymentService.getPaymentMethodByCode(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenReturn(integrationModule);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/payment/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Error getting payment module [Code]\"}"));
  }

  /**
   * Test {@link PaymentApi#paymentModule(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link PaymentApi#paymentModule(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationModuleConfiguration PaymentApi.paymentModule(String, MerchantStore, Language)"
  })
  public void testPaymentModule5() throws Exception {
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
    when(paymentService.getPaymentConfiguration(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    when(paymentService.getPaymentMethodByCode(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenReturn(integrationModule);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/payment/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link PaymentApi#paymentModule(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link PaymentService} {@link PaymentService#getPaymentConfiguration(String,
   *       MerchantStore)} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentApi#paymentModule(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationModuleConfiguration PaymentApi.paymentModule(String, MerchantStore, Language)"
  })
  public void testPaymentModule_givenPaymentServiceGetPaymentConfigurationReturnNull()
      throws Exception {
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
    when(paymentService.getPaymentConfiguration(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(null);
    when(paymentService.getPaymentMethodByCode(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenReturn(integrationModule);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/payment/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(paymentApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"code\":\"Code\",\"active\":false,\"defaultSelected\":false,\"integrationKeys\":{},\"integrationOptions\":{},"
                        + "\"requiredKeys\":[],\"configurable\":\"Configurable\"}"));
  }
}
