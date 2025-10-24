package com.salesmanager.shop.store.api.v1.shipping;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.shipping.ShippingService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.shipping.PackageDetails;
import com.salesmanager.core.model.system.IntegrationConfiguration;
import com.salesmanager.core.model.system.IntegrationModule;
import com.salesmanager.shop.model.references.PersistableAddress;
import com.salesmanager.shop.model.references.ReadableAddress;
import com.salesmanager.shop.model.system.IntegrationModuleConfiguration;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.shipping.facade.ShippingFacade;
import com.salesmanager.shop.utils.AuthorizationUtils;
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
      ShippingConfigurationApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ShippingConfigurationApiDiffblueTest {
  @MockBean private AuthorizationUtils authorizationUtils;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShippingConfigurationApi shippingConfigurationApi;

  @MockBean private ShippingFacade shippingFacade;

  @MockBean private ShippingService shippingService;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ShippingConfigurationApi#shippingOrigin(MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingOrigin(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableAddress ShippingConfigurationApi.shippingOrigin(MerchantStore, Language)"
  })
  public void testShippingOrigin_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(shippingFacade.getShippingOrigin(Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/shipping/origin");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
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
   * Test {@link ShippingConfigurationApi#shippingOrigin(MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingOrigin(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableAddress ShippingConfigurationApi.shippingOrigin(MerchantStore, Language)"
  })
  public void testShippingOrigin_thenStatusIsOk() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(shippingFacade.getShippingOrigin(Mockito.<MerchantStore>any()))
        .thenReturn(new ReadableAddress());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/shipping/origin");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,\"active\":true}"));
  }

  /**
   * Test {@link ShippingConfigurationApi#saveShippingOrigin(PersistableAddress, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#saveShippingOrigin(PersistableAddress,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.saveShippingOrigin(PersistableAddress, MerchantStore, Language)"
  })
  public void testSaveShippingOrigin_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(shippingFacade)
        .saveShippingOrigin(Mockito.<PersistableAddress>any(), Mockito.<MerchantStore>any());

    PersistableAddress persistableAddress = new PersistableAddress();
    persistableAddress.setActive(true);
    persistableAddress.setAddress("42 Main St");
    persistableAddress.setCity("Oxford");
    persistableAddress.setCountry("GB");
    persistableAddress.setPostalCode("Postal Code");
    persistableAddress.setStateProvince("MD");
    String content = new ObjectMapper().writeValueAsString(persistableAddress);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/shipping/origin")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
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
   * Test {@link ShippingConfigurationApi#saveShippingOrigin(PersistableAddress, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#saveShippingOrigin(PersistableAddress,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.saveShippingOrigin(PersistableAddress, MerchantStore, Language)"
  })
  public void testSaveShippingOrigin_thenStatusIsOk() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(shippingFacade)
        .saveShippingOrigin(Mockito.<PersistableAddress>any(), Mockito.<MerchantStore>any());

    PersistableAddress persistableAddress = new PersistableAddress();
    persistableAddress.setActive(true);
    persistableAddress.setAddress("42 Main St");
    persistableAddress.setCity("Oxford");
    persistableAddress.setCountry("GB");
    persistableAddress.setPostalCode("Postal Code");
    persistableAddress.setStateProvince("MD");
    String content = new ObjectMapper().writeValueAsString(persistableAddress);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/shipping/origin")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ShippingConfigurationApi#listPackages(MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ShippingFacade} {@link ShippingFacade#listPackages(MerchantStore)} return
   *       {@link ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#listPackages(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingConfigurationApi.listPackages(MerchantStore, Language)"})
  public void testListPackages_givenShippingFacadeListPackagesReturnArrayList_thenStatusIsOk()
      throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(shippingFacade.listPackages(Mockito.<MerchantStore>any())).thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/shipping/packages");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link ShippingConfigurationApi#listPackages(MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#listPackages(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingConfigurationApi.listPackages(MerchantStore, Language)"})
  public void testListPackages_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(shippingFacade.listPackages(Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/shipping/packages");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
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
   * Test {@link ShippingConfigurationApi#getPackage(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link PackageDetails} (default constructor) Code is {@code Code}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#getPackage(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PackageDetails ShippingConfigurationApi.getPackage(String, MerchantStore, Language)"
  })
  public void testGetPackage_givenPackageDetailsCodeIsCode_thenStatusIsOk() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());

    PackageDetails packageDetails = new PackageDetails();
    packageDetails.setCode("Code");
    packageDetails.setItemName("Item Name");
    packageDetails.setShippingHeight(10.0d);
    packageDetails.setShippingLength(10.0d);
    packageDetails.setShippingMaxWeight(10.0d);
    packageDetails.setShippingQuantity(1);
    packageDetails.setShippingWeight(10.0d);
    packageDetails.setShippingWidth(10.0d);
    packageDetails.setTreshold(1);
    packageDetails.setType("Type");
    when(shippingFacade.getPackage(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(packageDetails);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/shipping/package/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"code\":\"Code\",\"shippingWeight\":10.0,\"shippingMaxWeight\":10.0,\"shippingLength\":10.0,\"shippingHeight\""
                        + ":10.0,\"shippingWidth\":10.0,\"shippingQuantity\":1,\"treshold\":1,\"type\":\"Type\",\"itemName\":\"Item Name\"}"));
  }

  /**
   * Test {@link ShippingConfigurationApi#getPackage(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#getPackage(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PackageDetails ShippingConfigurationApi.getPackage(String, MerchantStore, Language)"
  })
  public void testGetPackage_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    when(shippingFacade.getPackage(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/shipping/package/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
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
   * Test {@link ShippingConfigurationApi#createPackage(PackageDetails, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ShippingFacade} {@link ShippingFacade#createPackage(PackageDetails,
   *       MerchantStore)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#createPackage(PackageDetails,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.createPackage(PackageDetails, MerchantStore, Language)"
  })
  public void testCreatePackage_givenShippingFacadeCreatePackageDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(shippingFacade)
        .createPackage(Mockito.<PackageDetails>any(), Mockito.<MerchantStore>any());

    PackageDetails packageDetails = new PackageDetails();
    packageDetails.setCode("Code");
    packageDetails.setItemName("Item Name");
    packageDetails.setShippingHeight(10.0d);
    packageDetails.setShippingLength(10.0d);
    packageDetails.setShippingMaxWeight(10.0d);
    packageDetails.setShippingQuantity(1);
    packageDetails.setShippingWeight(10.0d);
    packageDetails.setShippingWidth(10.0d);
    packageDetails.setTreshold(1);
    packageDetails.setType("Type");
    String content = new ObjectMapper().writeValueAsString(packageDetails);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/shipping/package")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ShippingConfigurationApi#createPackage(PackageDetails, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#createPackage(PackageDetails,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.createPackage(PackageDetails, MerchantStore, Language)"
  })
  public void testCreatePackage_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(shippingFacade)
        .createPackage(Mockito.<PackageDetails>any(), Mockito.<MerchantStore>any());

    PackageDetails packageDetails = new PackageDetails();
    packageDetails.setCode("Code");
    packageDetails.setItemName("Item Name");
    packageDetails.setShippingHeight(10.0d);
    packageDetails.setShippingLength(10.0d);
    packageDetails.setShippingMaxWeight(10.0d);
    packageDetails.setShippingQuantity(1);
    packageDetails.setShippingWeight(10.0d);
    packageDetails.setShippingWidth(10.0d);
    packageDetails.setTreshold(1);
    packageDetails.setType("Type");
    String content = new ObjectMapper().writeValueAsString(packageDetails);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/shipping/package")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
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
   * Test {@link ShippingConfigurationApi#updatePackage(String, PackageDetails, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ShippingFacade} {@link ShippingFacade#updatePackage(String, PackageDetails,
   *       MerchantStore)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#updatePackage(String, PackageDetails,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.updatePackage(String, PackageDetails, MerchantStore, Language)"
  })
  public void testUpdatePackage_givenShippingFacadeUpdatePackageDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(shippingFacade)
        .updatePackage(
            Mockito.<String>any(), Mockito.<PackageDetails>any(), Mockito.<MerchantStore>any());

    PackageDetails packageDetails = new PackageDetails();
    packageDetails.setCode("Code");
    packageDetails.setItemName("Item Name");
    packageDetails.setShippingHeight(10.0d);
    packageDetails.setShippingLength(10.0d);
    packageDetails.setShippingMaxWeight(10.0d);
    packageDetails.setShippingQuantity(1);
    packageDetails.setShippingWeight(10.0d);
    packageDetails.setShippingWidth(10.0d);
    packageDetails.setTreshold(1);
    packageDetails.setType("Type");
    String content = new ObjectMapper().writeValueAsString(packageDetails);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/shipping/package/{code}", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ShippingConfigurationApi#updatePackage(String, PackageDetails, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#updatePackage(String, PackageDetails,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.updatePackage(String, PackageDetails, MerchantStore, Language)"
  })
  public void testUpdatePackage_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(shippingFacade)
        .updatePackage(
            Mockito.<String>any(), Mockito.<PackageDetails>any(), Mockito.<MerchantStore>any());

    PackageDetails packageDetails = new PackageDetails();
    packageDetails.setCode("Code");
    packageDetails.setItemName("Item Name");
    packageDetails.setShippingHeight(10.0d);
    packageDetails.setShippingLength(10.0d);
    packageDetails.setShippingMaxWeight(10.0d);
    packageDetails.setShippingQuantity(1);
    packageDetails.setShippingWeight(10.0d);
    packageDetails.setShippingWidth(10.0d);
    packageDetails.setTreshold(1);
    packageDetails.setType("Type");
    String content = new ObjectMapper().writeValueAsString(packageDetails);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/shipping/package/{code}", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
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
   * Test {@link ShippingConfigurationApi#deletePackage(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ShippingFacade} {@link ShippingFacade#deletePackage(String, MerchantStore)}
   *       does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#deletePackage(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.deletePackage(String, MerchantStore, Language)"
  })
  public void testDeletePackage_givenShippingFacadeDeletePackageDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    doNothing()
        .when(shippingFacade)
        .deletePackage(Mockito.<String>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/shipping/package/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ShippingConfigurationApi#deletePackage(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#deletePackage(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.deletePackage(String, MerchantStore, Language)"
  })
  public void testDeletePackage_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(authorizationUtils.authenticatedUser()).thenReturn("Authenticated User");
    doNothing()
        .when(authorizationUtils)
        .authorizeUser(
            Mockito.<String>any(), Mockito.<List<String>>any(), Mockito.<MerchantStore>any());
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(shippingFacade)
        .deletePackage(Mockito.<String>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/shipping/package/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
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
   * Test {@link ShippingConfigurationApi#shippingModules(MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link AuditSection} (default constructor) ModifiedBy is {@code Jan 1, 2020 9:00am
   *       GMT+0100}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingModules(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingConfigurationApi.shippingModules(MerchantStore, Language)"})
  public void testShippingModules_givenAuditSectionModifiedByIsJan12020900amGmt0100()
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
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
        .thenReturn(integrationModuleList);
    when(shippingService.getShippingModulesConfigured(Mockito.<MerchantStore>any()))
        .thenReturn(new HashMap<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/shipping");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "[{\"code\":\"Code\",\"active\":false,\"configured\":false,\"image\":\"Image\",\"binaryImage\":null,\"requiredKeys\":"
                        + "[],\"configurable\":null},{\"code\":\"?\",\"active\":false,\"configured\":false,\"image\":\"?\",\"binaryImage\":null"
                        + ",\"requiredKeys\":[],\"configurable\":null}]"));
  }

  /**
   * Test {@link ShippingConfigurationApi#shippingModules(MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string a string.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingModules(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingConfigurationApi.shippingModules(MerchantStore, Language)"})
  public void testShippingModules_thenContentStringAString() throws Exception {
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
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
        .thenReturn(integrationModuleList);
    when(shippingService.getShippingModulesConfigured(Mockito.<MerchantStore>any()))
        .thenReturn(new HashMap<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/shipping");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "[{\"code\":\"?\",\"active\":false,\"configured\":false,\"image\":\"?\",\"binaryImage\":null,\"requiredKeys\":[],"
                        + "\"configurable\":null}]"));
  }

  /**
   * Test {@link ShippingConfigurationApi#shippingModules(MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string {@code []}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingModules(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingConfigurationApi.shippingModules(MerchantStore, Language)"})
  public void testShippingModules_thenContentStringLeftSquareBracketRightSquareBracket()
      throws Exception {
    // Arrange
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    when(shippingService.getShippingModulesConfigured(Mockito.<MerchantStore>any()))
        .thenReturn(new HashMap<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/shipping");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link ShippingConfigurationApi#shippingModules(MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingModules(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ShippingConfigurationApi.shippingModules(MerchantStore, Language)"})
  public void testShippingModules_thenStatusFourHundred() throws Exception {
    // Arrange
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException(1));
    when(shippingService.getShippingModulesConfigured(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException(1));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/shipping");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"500\",\"message\":\"Error getting shipping modules\"}"));
  }

  /**
   * Test {@link ShippingConfigurationApi#shippingModule(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingModule(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationConfiguration ShippingConfigurationApi.shippingModule(String, MerchantStore, Language)"
  })
  public void testShippingModule() throws Exception {
    // Arrange
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/shipping/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"404\",\"message\":\"Shipping module [Code] not found\"}"));
  }

  /**
   * Test {@link ShippingConfigurationApi#shippingModule(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingModule(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationConfiguration ShippingConfigurationApi.shippingModule(String, MerchantStore, Language)"
  })
  public void testShippingModule2() throws Exception {
    // Arrange
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException(1));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/shipping/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Error getting shipping module [Code]\"}"));
  }

  /**
   * Test {@link ShippingConfigurationApi#shippingModule(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingModule(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationConfiguration ShippingConfigurationApi.shippingModule(String, MerchantStore, Language)"
  })
  public void testShippingModule3() throws Exception {
    // Arrange
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/shipping/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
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
   * Test {@link ShippingConfigurationApi#shippingModule(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingModule(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationConfiguration ShippingConfigurationApi.shippingModule(String, MerchantStore, Language)"
  })
  public void testShippingModule4() throws Exception {
    // Arrange
    when(shippingService.getShippingModulesConfigured(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException(1));
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/shipping/{code}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"500\",\"message\":\"Error getting shipping modules\"}"));
  }

  /**
   * Test {@link ShippingConfigurationApi#shippingModule(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingModule(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationConfiguration ShippingConfigurationApi.shippingModule(String, MerchantStore, Language)"
  })
  public void testShippingModule5() throws Exception {
    // Arrange
    when(shippingService.getShippingModulesConfigured(Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/shipping/{code}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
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
   * Test {@link ShippingConfigurationApi#shippingModule(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link AuditSection} (default constructor) ModifiedBy is {@code Jan 1, 2020 9:00am
   *       GMT+0100}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingModule(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationConfiguration ShippingConfigurationApi.shippingModule(String, MerchantStore, Language)"
  })
  public void testShippingModule_givenAuditSectionModifiedByIsJan12020900amGmt0100()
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
    integrationModule2.setBinaryImage("U");
    integrationModule2.setCode("U");
    integrationModule2.setConfigDetails("U");
    integrationModule2.setConfigurable("U");
    integrationModule2.setConfiguration("U");
    integrationModule2.setCustomModule(false);
    integrationModule2.setDetails(new HashMap<>());
    integrationModule2.setId(2L);
    integrationModule2.setImage("U");
    integrationModule2.setModule("U");
    integrationModule2.setModuleConfigs(new HashMap<>());
    integrationModule2.setRegions("?");
    integrationModule2.setRegionsSet(new HashSet<>());
    integrationModule2.setType("U");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule2);
    integrationModuleList.add(integrationModule);
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
        .thenReturn(integrationModuleList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/shipping/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"404\",\"message\":\"Shipping module [Code] not found\"}"));
  }

  /**
   * Test {@link ShippingConfigurationApi#shippingModule(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link AuditSection} (default constructor) ModifiedBy is {@code JaneDoe}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingModule(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationConfiguration ShippingConfigurationApi.shippingModule(String, MerchantStore, Language)"
  })
  public void testShippingModule_givenAuditSectionModifiedByIsJaneDoe() throws Exception {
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
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
        .thenReturn(integrationModuleList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/shipping/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"404\",\"message\":\"Shipping module [Code] not found\"}"));
  }

  /**
   * Test {@link ShippingConfigurationApi#shippingModule(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string a string.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingModule(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationConfiguration ShippingConfigurationApi.shippingModule(String, MerchantStore, Language)"
  })
  public void testShippingModule_thenContentStringAString() throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("?");

    IntegrationModule integrationModule = new IntegrationModule();
    integrationModule.setAuditSection(audit);
    integrationModule.setBinaryImage("42");
    integrationModule.setCode("42");
    integrationModule.setConfigDetails("42");
    integrationModule.setConfigurable("42");
    integrationModule.setConfiguration("42");
    integrationModule.setCustomModule(true);
    integrationModule.setDetails(new HashMap<>());
    integrationModule.setId(3L);
    integrationModule.setImage("42");
    integrationModule.setModule("42");
    integrationModule.setModuleConfigs(new HashMap<>());
    integrationModule.setRegions("Regions");
    integrationModule.setRegionsSet(new HashSet<>());
    integrationModule.setType("42");

    ArrayList<IntegrationModule> integrationModuleList = new ArrayList<>();
    integrationModuleList.add(integrationModule);
    when(shippingService.getShippingModulesConfigured(Mockito.<MerchantStore>any()))
        .thenReturn(new HashMap<>());
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
        .thenReturn(integrationModuleList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/shipping/{code}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "[{\"code\":\"42\",\"active\":false,\"configured\":false,\"image\":\"42\",\"binaryImage\":null,\"requiredKeys\":[],"
                        + "\"configurable\":null}]"));
  }

  /**
   * Test {@link ShippingConfigurationApi#shippingModule(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string {@code []}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#shippingModule(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "IntegrationConfiguration ShippingConfigurationApi.shippingModule(String, MerchantStore, Language)"
  })
  public void testShippingModule_thenContentStringLeftSquareBracketRightSquareBracket()
      throws Exception {
    // Arrange
    when(shippingService.getShippingModulesConfigured(Mockito.<MerchantStore>any()))
        .thenReturn(new HashMap<>());
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/modules/shipping/{code}", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link ShippingConfigurationApi#configure(IntegrationModuleConfiguration, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingConfigurationApi#configure(IntegrationModuleConfiguration,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.configure(IntegrationModuleConfiguration, MerchantStore)"
  })
  public void testConfigure() throws Exception {
    // Arrange
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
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
        MockMvcRequestBuilders.post("/api/v1/private/modules/shipping")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"500\",\"message\":\"Error saving shipping module\"}"));
  }

  /**
   * Test {@link ShippingConfigurationApi#configure(IntegrationModuleConfiguration, MerchantStore)}.
   *
   * <p>Method under test: {@link ShippingConfigurationApi#configure(IntegrationModuleConfiguration,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.configure(IntegrationModuleConfiguration, MerchantStore)"
  })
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
    when(shippingService.getShippingModulesConfigured(Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException(3));
    doThrow(new ServiceException(3))
        .when(shippingService)
        .saveShippingQuoteModuleConfiguration(
            Mockito.<IntegrationConfiguration>any(), Mockito.<MerchantStore>any());
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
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
        MockMvcRequestBuilders.post("/api/v1/private/modules/shipping")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"500\",\"message\":\"Error saving shipping module\"}"));
  }

  /**
   * Test {@link ShippingConfigurationApi#configure(IntegrationModuleConfiguration, MerchantStore)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"404","message":"An error occurred"}}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#configure(IntegrationModuleConfiguration,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.configure(IntegrationModuleConfiguration, MerchantStore)"
  })
  public void testConfigure_thenContentStringErrorCode404MessageAnErrorOccurred() throws Exception {
    // Arrange
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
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
        MockMvcRequestBuilders.post("/api/v1/private/modules/shipping")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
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
   * Test {@link ShippingConfigurationApi#configure(IntegrationModuleConfiguration, MerchantStore)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"404","message":"Shipping module [Code] not
   *       found"}}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#configure(IntegrationModuleConfiguration,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.configure(IntegrationModuleConfiguration, MerchantStore)"
  })
  public void testConfigure_thenContentStringErrorCode404MessageShippingModuleCodeNotFound()
      throws Exception {
    // Arrange
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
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
        MockMvcRequestBuilders.post("/api/v1/private/modules/shipping")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"404\",\"message\":\"Shipping module [Code] not found\"}"));
  }

  /**
   * Test {@link ShippingConfigurationApi#configure(IntegrationModuleConfiguration, MerchantStore)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"404","message":"Shipping module [Code] not
   *       found"}}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#configure(IntegrationModuleConfiguration,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.configure(IntegrationModuleConfiguration, MerchantStore)"
  })
  public void testConfigure_thenContentStringErrorCode404MessageShippingModuleCodeNotFound2()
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
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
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
        MockMvcRequestBuilders.post("/api/v1/private/modules/shipping")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"404\",\"message\":\"Shipping module [Code] not found\"}"));
  }

  /**
   * Test {@link ShippingConfigurationApi#configure(IntegrationModuleConfiguration, MerchantStore)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"404","message":"Shipping module [Code] not
   *       found"}}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#configure(IntegrationModuleConfiguration,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.configure(IntegrationModuleConfiguration, MerchantStore)"
  })
  public void testConfigure_thenContentStringErrorCode404MessageShippingModuleCodeNotFound3()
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
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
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
        MockMvcRequestBuilders.post("/api/v1/private/modules/shipping")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"404\",\"message\":\"Shipping module [Code] not found\"}"));
  }

  /**
   * Test {@link ShippingConfigurationApi#configure(IntegrationModuleConfiguration, MerchantStore)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ShippingConfigurationApi#configure(IntegrationModuleConfiguration,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingConfigurationApi.configure(IntegrationModuleConfiguration, MerchantStore)"
  })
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
    when(shippingService.getShippingModulesConfigured(Mockito.<MerchantStore>any()))
        .thenReturn(new HashMap<>());
    doNothing()
        .when(shippingService)
        .saveShippingQuoteModuleConfiguration(
            Mockito.<IntegrationConfiguration>any(), Mockito.<MerchantStore>any());
    when(shippingService.getShippingMethods(Mockito.<MerchantStore>any()))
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
        MockMvcRequestBuilders.post("/api/v1/private/modules/shipping")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(shippingConfigurationApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }
}
