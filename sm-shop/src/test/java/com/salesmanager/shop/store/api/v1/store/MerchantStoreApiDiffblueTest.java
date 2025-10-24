package com.salesmanager.shop.store.api.v1.store;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.merchant.MerchantStoreCriteria;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import com.salesmanager.shop.model.content.ReadableImage;
import com.salesmanager.shop.model.entity.ReadableAudit;
import com.salesmanager.shop.model.references.MeasureUnit;
import com.salesmanager.shop.model.references.PersistableAddress;
import com.salesmanager.shop.model.references.ReadableAddress;
import com.salesmanager.shop.model.references.WeightUnit;
import com.salesmanager.shop.model.store.PersistableBrand;
import com.salesmanager.shop.model.store.PersistableMerchantStore;
import com.salesmanager.shop.model.store.ReadableBrand;
import com.salesmanager.shop.model.store.ReadableMerchantStore;
import com.salesmanager.shop.model.store.ReadableMerchantStoreList;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.api.exception.UnauthorizedException;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.store.facade.StoreFacade;
import com.salesmanager.shop.store.controller.user.facade.UserFacade;
import com.sun.security.auth.UserPrincipal;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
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
import org.springframework.web.multipart.support.DefaultMultipartHttpServletRequest;

@ContextConfiguration(
    classes = {
      MerchantStoreApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class MerchantStoreApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private MerchantStoreApi merchantStoreApi;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private StoreFacade storeFacade;

  @MockBean private UserFacade userFacade;

  /**
   * Test {@link MerchantStoreApi#store(String, String)}.
   *
   * <ul>
   *   <li>Given {@link ReadableImage} (default constructor) Name is {@code Name}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#store(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableMerchantStore MerchantStoreApi.store(String, String)"})
  public void testStore_givenReadableImageNameIsName_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");

    ReadableImage logo2 = new ReadableImage();
    logo2.setName("Name");
    logo2.setPath("Path");

    ReadableImage logo3 = new ReadableImage();
    logo3.setName("Name");
    logo3.setPath("Path");

    ReadableImage logo4 = new ReadableImage();
    logo4.setName("Name");
    logo4.setPath("Path");

    ReadableMerchantStore parent = new ReadableMerchantStore();
    parent.setAddress(new ReadableAddress());
    parent.setCode("Code");
    parent.setCurrency("GBP");
    parent.setCurrencyFormatNational(true);
    parent.setCurrentUserLanguage("en");
    parent.setDefaultLanguage("en");
    parent.setDimension(MeasureUnit.CM);
    parent.setEmail("jane.doe@example.org");
    parent.setId(1);
    parent.setInBusinessSince("In Business Since");
    parent.setLogo(new ReadableImage());
    parent.setName("Name");
    parent.setParent(new ReadableMerchantStore());
    parent.setPhone("6625550144");
    parent.setReadableAudit(new ReadableAudit());
    parent.setRetailer(true);
    parent.setSupportedLanguages(new ArrayList<>());
    parent.setTemplate("Template");
    parent.setUseCache(true);
    parent.setWeight(WeightUnit.LB);

    ReadableAudit audit = new ReadableAudit();
    audit.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit.setUser("User");

    ReadableMerchantStore parent2 = new ReadableMerchantStore();
    parent2.setAddress(new ReadableAddress());
    parent2.setCode("Code");
    parent2.setCurrency("GBP");
    parent2.setCurrencyFormatNational(true);
    parent2.setCurrentUserLanguage("en");
    parent2.setDefaultLanguage("en");
    parent2.setDimension(MeasureUnit.CM);
    parent2.setEmail("jane.doe@example.org");
    parent2.setId(1);
    parent2.setInBusinessSince("In Business Since");
    parent2.setLogo(logo4);
    parent2.setName("Name");
    parent2.setParent(parent);
    parent2.setPhone("6625550144");
    parent2.setReadableAudit(audit);
    parent2.setRetailer(true);
    parent2.setSupportedLanguages(new ArrayList<>());
    parent2.setTemplate("Template");
    parent2.setUseCache(true);
    parent2.setWeight(WeightUnit.LB);

    ReadableAudit audit2 = new ReadableAudit();
    audit2.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit2.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit2.setUser("User");

    ReadableMerchantStore parent3 = new ReadableMerchantStore();
    parent3.setAddress(new ReadableAddress());
    parent3.setCode("Code");
    parent3.setCurrency("GBP");
    parent3.setCurrencyFormatNational(true);
    parent3.setCurrentUserLanguage("en");
    parent3.setDefaultLanguage("en");
    parent3.setDimension(MeasureUnit.CM);
    parent3.setEmail("jane.doe@example.org");
    parent3.setId(1);
    parent3.setInBusinessSince("In Business Since");
    parent3.setLogo(logo3);
    parent3.setName("Name");
    parent3.setParent(parent2);
    parent3.setPhone("6625550144");
    parent3.setReadableAudit(audit2);
    parent3.setRetailer(true);
    parent3.setSupportedLanguages(new ArrayList<>());
    parent3.setTemplate("Template");
    parent3.setUseCache(true);
    parent3.setWeight(WeightUnit.LB);

    ReadableAudit audit3 = new ReadableAudit();
    audit3.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit3.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit3.setUser("User");

    ReadableMerchantStore parent4 = new ReadableMerchantStore();
    parent4.setAddress(new ReadableAddress());
    parent4.setCode("Code");
    parent4.setCurrency("GBP");
    parent4.setCurrencyFormatNational(true);
    parent4.setCurrentUserLanguage("en");
    parent4.setDefaultLanguage("en");
    parent4.setDimension(MeasureUnit.CM);
    parent4.setEmail("jane.doe@example.org");
    parent4.setId(1);
    parent4.setInBusinessSince("In Business Since");
    parent4.setLogo(logo2);
    parent4.setName("Name");
    parent4.setParent(parent3);
    parent4.setPhone("6625550144");
    parent4.setReadableAudit(audit3);
    parent4.setRetailer(true);
    parent4.setSupportedLanguages(new ArrayList<>());
    parent4.setTemplate("Template");
    parent4.setUseCache(true);
    parent4.setWeight(WeightUnit.LB);

    ReadableAudit audit4 = new ReadableAudit();
    audit4.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit4.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit4.setUser("User");

    ReadableMerchantStore readableMerchantStore = new ReadableMerchantStore();
    readableMerchantStore.setAddress(new ReadableAddress());
    readableMerchantStore.setCode("Code");
    readableMerchantStore.setCurrency("GBP");
    readableMerchantStore.setCurrencyFormatNational(true);
    readableMerchantStore.setCurrentUserLanguage("en");
    readableMerchantStore.setDefaultLanguage("en");
    readableMerchantStore.setDimension(MeasureUnit.CM);
    readableMerchantStore.setEmail("jane.doe@example.org");
    readableMerchantStore.setId(1);
    readableMerchantStore.setInBusinessSince("In Business Since");
    readableMerchantStore.setLogo(logo);
    readableMerchantStore.setName("Name");
    readableMerchantStore.setParent(parent4);
    readableMerchantStore.setPhone("6625550144");
    readableMerchantStore.setReadableAudit(audit4);
    readableMerchantStore.setRetailer(true);
    readableMerchantStore.setSupportedLanguages(new ArrayList<>());
    readableMerchantStore.setTemplate("Template");
    readableMerchantStore.setUseCache(true);
    readableMerchantStore.setWeight(WeightUnit.LB);
    when(storeFacade.getByCode(Mockito.<String>any(), Mockito.<String>any()))
        .thenReturn(readableMerchantStore);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/store/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In"
                        + " Business Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache"
                        + "\":true,\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage"
                        + "\":\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,"
                        + "\"active\":true},\"logo\":{\"name\":\"Name\",\"path\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\","
                        + "\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example"
                        + ".org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer"
                        + "\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,"
                        + "\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name\",\"path"
                        + "\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\","
                        + "\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\""
                        + ":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":"
                        + "\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode"
                        + "\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name\",\"path\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code"
                        + "\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business Since\",\"email"
                        + "\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,\"currencyFormatNational"
                        + "\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince"
                        + "\":null,\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name"
                        + "\",\"path\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP"
                        + "\",\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template"
                        + "\":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\""
                        + ":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,"
                        + "\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":null,\"path\":null},\"parent\":{\"id\":0,\"code"
                        + "\":null,\"name\":null,\"defaultLanguage\":null,\"currency\":null,\"inBusinessSince\":null,\"email\":null,\"phone"
                        + "\":null,\"template\":null,\"useCache\":false,\"currencyFormatNational\":false,\"retailer\":false,\"dimension\""
                        + ":null,\"weight\":null,\"currentUserLanguage\":null,\"address\":null,\"logo\":null,\"parent\":null,\"supportedLanguages"
                        + "\":null,\"readableAudit\":null},\"supportedLanguages\":[],\"readableAudit\":{\"created\":null,\"modified\":null"
                        + ",\"user\":null}},\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\","
                        + "\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},\"supportedLanguages\":[],\"readableAudit\":{"
                        + "\"created\":\"Jan 1, 2020 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},"
                        + "\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\",\"modified\":\"Jan 1,"
                        + " 2020 9:00am GMT+0100\",\"user\":\"User\"}},\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020"
                        + " 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}}"));
  }

  /**
   * Test {@link MerchantStoreApi#store(String, String)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#store(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableMerchantStore MerchantStoreApi.store(String, String)"})
  public void testStore_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(storeFacade.getByCode(Mockito.<String>any(), Mockito.<String>any()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/store/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#storeFull(String, Language)}.
   *
   * <ul>
   *   <li>Given {@link ReadableImage} (default constructor) Name is {@code Name}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#storeFull(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableMerchantStore MerchantStoreApi.storeFull(String, Language)"})
  public void testStoreFull_givenReadableImageNameIsName_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");

    ReadableImage logo2 = new ReadableImage();
    logo2.setName("Name");
    logo2.setPath("Path");

    ReadableImage logo3 = new ReadableImage();
    logo3.setName("Name");
    logo3.setPath("Path");

    ReadableImage logo4 = new ReadableImage();
    logo4.setName("Name");
    logo4.setPath("Path");

    ReadableMerchantStore parent = new ReadableMerchantStore();
    parent.setAddress(new ReadableAddress());
    parent.setCode("Code");
    parent.setCurrency("GBP");
    parent.setCurrencyFormatNational(true);
    parent.setCurrentUserLanguage("en");
    parent.setDefaultLanguage("en");
    parent.setDimension(MeasureUnit.CM);
    parent.setEmail("jane.doe@example.org");
    parent.setId(1);
    parent.setInBusinessSince("In Business Since");
    parent.setLogo(new ReadableImage());
    parent.setName("Name");
    parent.setParent(new ReadableMerchantStore());
    parent.setPhone("6625550144");
    parent.setReadableAudit(new ReadableAudit());
    parent.setRetailer(true);
    parent.setSupportedLanguages(new ArrayList<>());
    parent.setTemplate("Template");
    parent.setUseCache(true);
    parent.setWeight(WeightUnit.LB);

    ReadableAudit audit = new ReadableAudit();
    audit.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit.setUser("User");

    ReadableMerchantStore parent2 = new ReadableMerchantStore();
    parent2.setAddress(new ReadableAddress());
    parent2.setCode("Code");
    parent2.setCurrency("GBP");
    parent2.setCurrencyFormatNational(true);
    parent2.setCurrentUserLanguage("en");
    parent2.setDefaultLanguage("en");
    parent2.setDimension(MeasureUnit.CM);
    parent2.setEmail("jane.doe@example.org");
    parent2.setId(1);
    parent2.setInBusinessSince("In Business Since");
    parent2.setLogo(logo4);
    parent2.setName("Name");
    parent2.setParent(parent);
    parent2.setPhone("6625550144");
    parent2.setReadableAudit(audit);
    parent2.setRetailer(true);
    parent2.setSupportedLanguages(new ArrayList<>());
    parent2.setTemplate("Template");
    parent2.setUseCache(true);
    parent2.setWeight(WeightUnit.LB);

    ReadableAudit audit2 = new ReadableAudit();
    audit2.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit2.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit2.setUser("User");

    ReadableMerchantStore parent3 = new ReadableMerchantStore();
    parent3.setAddress(new ReadableAddress());
    parent3.setCode("Code");
    parent3.setCurrency("GBP");
    parent3.setCurrencyFormatNational(true);
    parent3.setCurrentUserLanguage("en");
    parent3.setDefaultLanguage("en");
    parent3.setDimension(MeasureUnit.CM);
    parent3.setEmail("jane.doe@example.org");
    parent3.setId(1);
    parent3.setInBusinessSince("In Business Since");
    parent3.setLogo(logo3);
    parent3.setName("Name");
    parent3.setParent(parent2);
    parent3.setPhone("6625550144");
    parent3.setReadableAudit(audit2);
    parent3.setRetailer(true);
    parent3.setSupportedLanguages(new ArrayList<>());
    parent3.setTemplate("Template");
    parent3.setUseCache(true);
    parent3.setWeight(WeightUnit.LB);

    ReadableAudit audit3 = new ReadableAudit();
    audit3.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit3.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit3.setUser("User");

    ReadableMerchantStore parent4 = new ReadableMerchantStore();
    parent4.setAddress(new ReadableAddress());
    parent4.setCode("Code");
    parent4.setCurrency("GBP");
    parent4.setCurrencyFormatNational(true);
    parent4.setCurrentUserLanguage("en");
    parent4.setDefaultLanguage("en");
    parent4.setDimension(MeasureUnit.CM);
    parent4.setEmail("jane.doe@example.org");
    parent4.setId(1);
    parent4.setInBusinessSince("In Business Since");
    parent4.setLogo(logo2);
    parent4.setName("Name");
    parent4.setParent(parent3);
    parent4.setPhone("6625550144");
    parent4.setReadableAudit(audit3);
    parent4.setRetailer(true);
    parent4.setSupportedLanguages(new ArrayList<>());
    parent4.setTemplate("Template");
    parent4.setUseCache(true);
    parent4.setWeight(WeightUnit.LB);

    ReadableAudit audit4 = new ReadableAudit();
    audit4.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit4.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit4.setUser("User");

    ReadableMerchantStore readableMerchantStore = new ReadableMerchantStore();
    readableMerchantStore.setAddress(new ReadableAddress());
    readableMerchantStore.setCode("Code");
    readableMerchantStore.setCurrency("GBP");
    readableMerchantStore.setCurrencyFormatNational(true);
    readableMerchantStore.setCurrentUserLanguage("en");
    readableMerchantStore.setDefaultLanguage("en");
    readableMerchantStore.setDimension(MeasureUnit.CM);
    readableMerchantStore.setEmail("jane.doe@example.org");
    readableMerchantStore.setId(1);
    readableMerchantStore.setInBusinessSince("In Business Since");
    readableMerchantStore.setLogo(logo);
    readableMerchantStore.setName("Name");
    readableMerchantStore.setParent(parent4);
    readableMerchantStore.setPhone("6625550144");
    readableMerchantStore.setReadableAudit(audit4);
    readableMerchantStore.setRetailer(true);
    readableMerchantStore.setSupportedLanguages(new ArrayList<>());
    readableMerchantStore.setTemplate("Template");
    readableMerchantStore.setUseCache(true);
    readableMerchantStore.setWeight(WeightUnit.LB);
    when(storeFacade.getFullByCode(Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableMerchantStore);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/store/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In"
                        + " Business Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache"
                        + "\":true,\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage"
                        + "\":\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,"
                        + "\"active\":true},\"logo\":{\"name\":\"Name\",\"path\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\","
                        + "\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example"
                        + ".org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer"
                        + "\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,"
                        + "\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name\",\"path"
                        + "\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\","
                        + "\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\""
                        + ":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":"
                        + "\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode"
                        + "\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name\",\"path\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code"
                        + "\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business Since\",\"email"
                        + "\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,\"currencyFormatNational"
                        + "\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince"
                        + "\":null,\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name"
                        + "\",\"path\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP"
                        + "\",\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template"
                        + "\":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\""
                        + ":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,"
                        + "\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":null,\"path\":null},\"parent\":{\"id\":0,\"code"
                        + "\":null,\"name\":null,\"defaultLanguage\":null,\"currency\":null,\"inBusinessSince\":null,\"email\":null,\"phone"
                        + "\":null,\"template\":null,\"useCache\":false,\"currencyFormatNational\":false,\"retailer\":false,\"dimension\""
                        + ":null,\"weight\":null,\"currentUserLanguage\":null,\"address\":null,\"logo\":null,\"parent\":null,\"supportedLanguages"
                        + "\":null,\"readableAudit\":null},\"supportedLanguages\":[],\"readableAudit\":{\"created\":null,\"modified\":null"
                        + ",\"user\":null}},\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\","
                        + "\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},\"supportedLanguages\":[],\"readableAudit\":{"
                        + "\"created\":\"Jan 1, 2020 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},"
                        + "\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\",\"modified\":\"Jan 1,"
                        + " 2020 9:00am GMT+0100\",\"user\":\"User\"}},\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020"
                        + " 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}}"));
  }

  /**
   * Test {@link MerchantStoreApi#storeFull(String, Language)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade} {@link StoreFacade#getFullByCode(String, Language)} throw
   *       {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#storeFull(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableMerchantStore MerchantStoreApi.storeFull(String, Language)"})
  public void testStoreFull_givenStoreFacadeGetFullByCodeThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(storeFacade.getFullByCode(Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new UnauthorizedException());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/store/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#storeFull(String, Language)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#storeFull(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableMerchantStore MerchantStoreApi.storeFull(String, Language)"})
  public void testStoreFull_givenStoreFacade_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/store/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#storeFull(String, Language)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#storeFull(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableMerchantStore MerchantStoreApi.storeFull(String, Language)"})
  public void testStoreFull_givenUserFacadeAuthorizedGroupThrowUnauthorizedException()
      throws Exception {
    // Arrange
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");

    ReadableImage logo2 = new ReadableImage();
    logo2.setName("Name");
    logo2.setPath("Path");

    ReadableImage logo3 = new ReadableImage();
    logo3.setName("Name");
    logo3.setPath("Path");

    ReadableImage logo4 = new ReadableImage();
    logo4.setName("Name");
    logo4.setPath("Path");

    ReadableMerchantStore parent = new ReadableMerchantStore();
    parent.setAddress(new ReadableAddress());
    parent.setCode("Code");
    parent.setCurrency("GBP");
    parent.setCurrencyFormatNational(true);
    parent.setCurrentUserLanguage("en");
    parent.setDefaultLanguage("en");
    parent.setDimension(MeasureUnit.CM);
    parent.setEmail("jane.doe@example.org");
    parent.setId(1);
    parent.setInBusinessSince("In Business Since");
    parent.setLogo(new ReadableImage());
    parent.setName("Name");
    parent.setParent(new ReadableMerchantStore());
    parent.setPhone("6625550144");
    parent.setReadableAudit(new ReadableAudit());
    parent.setRetailer(true);
    parent.setSupportedLanguages(new ArrayList<>());
    parent.setTemplate("Template");
    parent.setUseCache(true);
    parent.setWeight(WeightUnit.LB);

    ReadableAudit audit = new ReadableAudit();
    audit.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit.setUser("User");

    ReadableMerchantStore parent2 = new ReadableMerchantStore();
    parent2.setAddress(new ReadableAddress());
    parent2.setCode("Code");
    parent2.setCurrency("GBP");
    parent2.setCurrencyFormatNational(true);
    parent2.setCurrentUserLanguage("en");
    parent2.setDefaultLanguage("en");
    parent2.setDimension(MeasureUnit.CM);
    parent2.setEmail("jane.doe@example.org");
    parent2.setId(1);
    parent2.setInBusinessSince("In Business Since");
    parent2.setLogo(logo4);
    parent2.setName("Name");
    parent2.setParent(parent);
    parent2.setPhone("6625550144");
    parent2.setReadableAudit(audit);
    parent2.setRetailer(true);
    parent2.setSupportedLanguages(new ArrayList<>());
    parent2.setTemplate("Template");
    parent2.setUseCache(true);
    parent2.setWeight(WeightUnit.LB);

    ReadableAudit audit2 = new ReadableAudit();
    audit2.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit2.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit2.setUser("User");

    ReadableMerchantStore parent3 = new ReadableMerchantStore();
    parent3.setAddress(new ReadableAddress());
    parent3.setCode("Code");
    parent3.setCurrency("GBP");
    parent3.setCurrencyFormatNational(true);
    parent3.setCurrentUserLanguage("en");
    parent3.setDefaultLanguage("en");
    parent3.setDimension(MeasureUnit.CM);
    parent3.setEmail("jane.doe@example.org");
    parent3.setId(1);
    parent3.setInBusinessSince("In Business Since");
    parent3.setLogo(logo3);
    parent3.setName("Name");
    parent3.setParent(parent2);
    parent3.setPhone("6625550144");
    parent3.setReadableAudit(audit2);
    parent3.setRetailer(true);
    parent3.setSupportedLanguages(new ArrayList<>());
    parent3.setTemplate("Template");
    parent3.setUseCache(true);
    parent3.setWeight(WeightUnit.LB);

    ReadableAudit audit3 = new ReadableAudit();
    audit3.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit3.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit3.setUser("User");

    ReadableMerchantStore parent4 = new ReadableMerchantStore();
    parent4.setAddress(new ReadableAddress());
    parent4.setCode("Code");
    parent4.setCurrency("GBP");
    parent4.setCurrencyFormatNational(true);
    parent4.setCurrentUserLanguage("en");
    parent4.setDefaultLanguage("en");
    parent4.setDimension(MeasureUnit.CM);
    parent4.setEmail("jane.doe@example.org");
    parent4.setId(1);
    parent4.setInBusinessSince("In Business Since");
    parent4.setLogo(logo2);
    parent4.setName("Name");
    parent4.setParent(parent3);
    parent4.setPhone("6625550144");
    parent4.setReadableAudit(audit3);
    parent4.setRetailer(true);
    parent4.setSupportedLanguages(new ArrayList<>());
    parent4.setTemplate("Template");
    parent4.setUseCache(true);
    parent4.setWeight(WeightUnit.LB);

    ReadableAudit audit4 = new ReadableAudit();
    audit4.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit4.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit4.setUser("User");

    ReadableMerchantStore readableMerchantStore = new ReadableMerchantStore();
    readableMerchantStore.setAddress(new ReadableAddress());
    readableMerchantStore.setCode("Code");
    readableMerchantStore.setCurrency("GBP");
    readableMerchantStore.setCurrencyFormatNational(true);
    readableMerchantStore.setCurrentUserLanguage("en");
    readableMerchantStore.setDefaultLanguage("en");
    readableMerchantStore.setDimension(MeasureUnit.CM);
    readableMerchantStore.setEmail("jane.doe@example.org");
    readableMerchantStore.setId(1);
    readableMerchantStore.setInBusinessSince("In Business Since");
    readableMerchantStore.setLogo(logo);
    readableMerchantStore.setName("Name");
    readableMerchantStore.setParent(parent4);
    readableMerchantStore.setPhone("6625550144");
    readableMerchantStore.setReadableAudit(audit4);
    readableMerchantStore.setRetailer(true);
    readableMerchantStore.setSupportedLanguages(new ArrayList<>());
    readableMerchantStore.setTemplate("Template");
    readableMerchantStore.setUseCache(true);
    readableMerchantStore.setWeight(WeightUnit.LB);
    when(storeFacade.getFullByCode(Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableMerchantStore);
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/store/{code}", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#list(String, Language, Integer, Integer)} with {@code code},
   * {@code language}, {@code page}, {@code count}.
   *
   * <p>Method under test: {@link MerchantStoreApi#list(String, Language, Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.list(String, Language, Integer, Integer)"
  })
  public void testListWithCodeLanguagePageCount() throws Exception {
    // Arrange
    ReadableMerchantStoreList readableMerchantStoreList = new ReadableMerchantStoreList();
    readableMerchantStoreList.setData(new ArrayList<>());
    readableMerchantStoreList.setNumber(10);
    readableMerchantStoreList.setRecordsFiltered(1);
    readableMerchantStoreList.setRecordsTotal(1L);
    readableMerchantStoreList.setTotalPages(3);
    when(storeFacade.getChildStores(
            Mockito.<Language>any(), Mockito.<String>any(), anyInt(), anyInt()))
        .thenReturn(readableMerchantStoreList);
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/merchant/{code}/stores", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#list(String, Language, Integer, Integer)} with {@code code},
   * {@code language}, {@code page}, {@code count}.
   *
   * <p>Method under test: {@link MerchantStoreApi#list(String, Language, Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.list(String, Language, Integer, Integer)"
  })
  public void testListWithCodeLanguagePageCount2() throws Exception {
    // Arrange
    when(storeFacade.getChildStores(
            Mockito.<Language>any(), Mockito.<String>any(), anyInt(), anyInt()))
        .thenThrow(new UnauthorizedException());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/merchant/{code}/stores", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#list(String, Language, Integer, Integer)} with {@code code},
   * {@code language}, {@code page}, {@code count}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#list(String, Language, Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.list(String, Language, Integer, Integer)"
  })
  public void testListWithCodeLanguagePageCount_givenStoreFacade_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/merchant/{code}/stores", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#list(String, Language, Integer, Integer)} with {@code code},
   * {@code language}, {@code page}, {@code count}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#list(String, Language, Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.list(String, Language, Integer, Integer)"
  })
  public void testListWithCodeLanguagePageCount_givenUserFacadeAuthenticatedUserReturnNull()
      throws Exception {
    // Arrange
    ReadableMerchantStoreList readableMerchantStoreList = new ReadableMerchantStoreList();
    readableMerchantStoreList.setData(new ArrayList<>());
    readableMerchantStoreList.setNumber(10);
    readableMerchantStoreList.setRecordsFiltered(1);
    readableMerchantStoreList.setRecordsTotal(1L);
    readableMerchantStoreList.setTotalPages(3);
    when(storeFacade.getChildStores(
            Mockito.<Language>any(), Mockito.<String>any(), anyInt(), anyInt()))
        .thenReturn(readableMerchantStoreList);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/merchant/{code}/stores", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#list(String, Language, Integer, Integer)} with {@code code},
   * {@code language}, {@code page}, {@code count}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#list(String, Language, Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.list(String, Language, Integer, Integer)"
  })
  public void testListWithCodeLanguagePageCount_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableMerchantStoreList readableMerchantStoreList = new ReadableMerchantStoreList();
    readableMerchantStoreList.setData(new ArrayList<>());
    readableMerchantStoreList.setNumber(10);
    readableMerchantStoreList.setRecordsFiltered(1);
    readableMerchantStoreList.setRecordsTotal(1L);
    readableMerchantStoreList.setTotalPages(3);
    when(storeFacade.getChildStores(
            Mockito.<Language>any(), Mockito.<String>any(), anyInt(), anyInt()))
        .thenReturn(readableMerchantStoreList);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/merchant/{code}/stores", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"data\":[]}"));
  }

  /**
   * Test {@link MerchantStoreApi#list(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)} with {@code merchantStore}, {@code language}, {@code page}, {@code count},
   * {@code request}.
   *
   * <p>Method under test: {@link MerchantStoreApi#list(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List MerchantStoreApi.list(MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testListWithMerchantStoreLanguagePageCountRequest() throws Exception {
    // Arrange
    ReadableMerchantStoreList readableMerchantStoreList = new ReadableMerchantStoreList();
    readableMerchantStoreList.setData(new ArrayList<>());
    readableMerchantStoreList.setNumber(10);
    readableMerchantStoreList.setRecordsFiltered(1);
    readableMerchantStoreList.setRecordsTotal(1L);
    readableMerchantStoreList.setTotalPages(3);
    when(storeFacade.findAll(
            Mockito.<MerchantStoreCriteria>any(), Mockito.<Language>any(), anyInt(), anyInt()))
        .thenReturn(readableMerchantStoreList);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/stores/names");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#list(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)} with {@code merchantStore}, {@code language}, {@code page}, {@code count},
   * {@code request}.
   *
   * <p>Method under test: {@link MerchantStoreApi#list(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List MerchantStoreApi.list(MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testListWithMerchantStoreLanguagePageCountRequest2() throws Exception {
    // Arrange
    when(storeFacade.findAll(
            Mockito.<MerchantStoreCriteria>any(), Mockito.<Language>any(), anyInt(), anyInt()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(true);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/stores/names");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#list(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)} with {@code merchantStore}, {@code language}, {@code page}, {@code count},
   * {@code request}.
   *
   * <p>Method under test: {@link MerchantStoreApi#list(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List MerchantStoreApi.list(MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testListWithMerchantStoreLanguagePageCountRequest3() throws Exception {
    // Arrange
    ReadableMerchantStoreList readableMerchantStoreList = new ReadableMerchantStoreList();
    readableMerchantStoreList.setData(new ArrayList<>());
    readableMerchantStoreList.setNumber(10);
    readableMerchantStoreList.setRecordsFiltered(1);
    readableMerchantStoreList.setRecordsTotal(1L);
    readableMerchantStoreList.setTotalPages(3);
    when(storeFacade.findAll(
            Mockito.<MerchantStoreCriteria>any(), Mockito.<Language>any(), anyInt(), anyInt()))
        .thenReturn(readableMerchantStoreList);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/stores/names");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#list(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)} with {@code merchantStore}, {@code language}, {@code page}, {@code count},
   * {@code request}.
   *
   * <p>Method under test: {@link MerchantStoreApi#list(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List MerchantStoreApi.list(MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testListWithMerchantStoreLanguagePageCountRequest4() throws Exception {
    // Arrange
    ReadableMerchantStoreList readableMerchantStoreList = new ReadableMerchantStoreList();
    readableMerchantStoreList.setData(new ArrayList<>());
    readableMerchantStoreList.setNumber(10);
    readableMerchantStoreList.setRecordsFiltered(1);
    readableMerchantStoreList.setRecordsTotal(1L);
    readableMerchantStoreList.setTotalPages(3);
    when(storeFacade.findAll(
            Mockito.<MerchantStoreCriteria>any(), Mockito.<Language>any(), anyInt(), anyInt()))
        .thenReturn(readableMerchantStoreList);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(false);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/stores/names");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link MerchantStoreApi#list(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)} with {@code merchantStore}, {@code language}, {@code page}, {@code count},
   * {@code request}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#list(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List MerchantStoreApi.list(MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testListWithMerchantStoreLanguagePageCountRequest_givenStoreFacade()
      throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/stores/names");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#list(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)} with {@code merchantStore}, {@code language}, {@code page}, {@code count},
   * {@code request}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#list(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List MerchantStoreApi.list(MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testListWithMerchantStoreLanguagePageCountRequest_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableMerchantStoreList readableMerchantStoreList = new ReadableMerchantStoreList();
    readableMerchantStoreList.setData(new ArrayList<>());
    readableMerchantStoreList.setNumber(10);
    readableMerchantStoreList.setRecordsFiltered(1);
    readableMerchantStoreList.setRecordsTotal(1L);
    readableMerchantStoreList.setTotalPages(3);
    when(storeFacade.findAll(
            Mockito.<MerchantStoreCriteria>any(), Mockito.<Language>any(), anyInt(), anyInt()))
        .thenReturn(readableMerchantStoreList);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(true);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/stores/names");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link MerchantStoreApi#supportedLanguages(MerchantStore, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#supportedLanguages(MerchantStore,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List MerchantStoreApi.supportedLanguages(MerchantStore, HttpServletRequest)"})
  public void testSupportedLanguages_thenStatusIsOk() throws Exception {
    // Arrange
    when(storeFacade.supportedLanguages(Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/store/languages");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link MerchantStoreApi#supportedLanguages(MerchantStore, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#supportedLanguages(MerchantStore,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List MerchantStoreApi.supportedLanguages(MerchantStore, HttpServletRequest)"})
  public void testSupportedLanguages_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(storeFacade.supportedLanguages(Mockito.<MerchantStore>any()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/store/languages");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#get(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade} {@link StoreFacade#findAll(MerchantStoreCriteria, Language,
   *       int, int)} throw {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#get(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.get(MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testGet_givenStoreFacadeFindAllThrowUnauthorizedException() throws Exception {
    // Arrange
    when(storeFacade.findAll(
            Mockito.<MerchantStoreCriteria>any(), Mockito.<Language>any(), anyInt(), anyInt()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(true);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/stores");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#get(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#get(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.get(MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testGet_givenStoreFacade_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/stores");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#get(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#get(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.get(MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testGet_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    ReadableMerchantStoreList readableMerchantStoreList = new ReadableMerchantStoreList();
    readableMerchantStoreList.setData(new ArrayList<>());
    readableMerchantStoreList.setNumber(10);
    readableMerchantStoreList.setRecordsFiltered(1);
    readableMerchantStoreList.setRecordsTotal(1L);
    readableMerchantStoreList.setTotalPages(3);
    when(storeFacade.findAll(
            Mockito.<MerchantStoreCriteria>any(), Mockito.<Language>any(), anyInt(), anyInt()))
        .thenReturn(readableMerchantStoreList);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/stores");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#get(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#userInRoles(String, List)} return {@code
   *       false}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#get(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.get(MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testGet_givenUserFacadeUserInRolesReturnFalse_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableMerchantStoreList readableMerchantStoreList = new ReadableMerchantStoreList();
    readableMerchantStoreList.setData(new ArrayList<>());
    readableMerchantStoreList.setNumber(10);
    readableMerchantStoreList.setRecordsFiltered(1);
    readableMerchantStoreList.setRecordsTotal(1L);
    readableMerchantStoreList.setTotalPages(3);
    when(storeFacade.findAll(
            Mockito.<MerchantStoreCriteria>any(), Mockito.<Language>any(), anyInt(), anyInt()))
        .thenReturn(readableMerchantStoreList);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(false);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/stores");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"data\":[]}"));
  }

  /**
   * Test {@link MerchantStoreApi#get(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#userInRoles(String, List)} return {@code
   *       true}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#get(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.get(MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testGet_givenUserFacadeUserInRolesReturnTrue_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableMerchantStoreList readableMerchantStoreList = new ReadableMerchantStoreList();
    readableMerchantStoreList.setData(new ArrayList<>());
    readableMerchantStoreList.setNumber(10);
    readableMerchantStoreList.setRecordsFiltered(1);
    readableMerchantStoreList.setRecordsTotal(1L);
    readableMerchantStoreList.setTotalPages(3);
    when(storeFacade.findAll(
            Mockito.<MerchantStoreCriteria>any(), Mockito.<Language>any(), anyInt(), anyInt()))
        .thenReturn(readableMerchantStoreList);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenReturn(true);
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/stores");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"data\":[]}"));
  }

  /**
   * Test {@link MerchantStoreApi#get(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#userInRoles(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#get(MerchantStore, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.get(MerchantStore, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testGet_givenUserFacadeUserInRolesThrowUnauthorizedException() throws Exception {
    // Arrange
    ReadableMerchantStoreList readableMerchantStoreList = new ReadableMerchantStoreList();
    readableMerchantStoreList.setData(new ArrayList<>());
    readableMerchantStoreList.setNumber(10);
    readableMerchantStoreList.setRecordsFiltered(1);
    readableMerchantStoreList.setRecordsTotal(1L);
    readableMerchantStoreList.setTotalPages(3);
    when(storeFacade.findAll(
            Mockito.<MerchantStoreCriteria>any(), Mockito.<Language>any(), anyInt(), anyInt()))
        .thenReturn(readableMerchantStoreList);
    when(userFacade.userInRoles(Mockito.<String>any(), Mockito.<List<String>>any()))
        .thenThrow(new UnauthorizedException());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/stores");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#create(PersistableMerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade} {@link StoreFacade#create(PersistableMerchantStore)} does
   *       nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#create(PersistableMerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreApi.create(PersistableMerchantStore)"})
  public void testCreate_givenStoreFacadeCreateDoesNothing_thenStatusIsOk() throws Exception {
    // Arrange
    doNothing().when(storeFacade).create(Mockito.<PersistableMerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableMerchantStore persistableMerchantStore = new PersistableMerchantStore();
    persistableMerchantStore.setAddress(new PersistableAddress());
    persistableMerchantStore.setCode("Code");
    persistableMerchantStore.setCurrency("GBP");
    persistableMerchantStore.setCurrencyFormatNational(true);
    persistableMerchantStore.setDefaultLanguage("en");
    persistableMerchantStore.setDimension(MeasureUnit.CM);
    persistableMerchantStore.setEmail("jane.doe@example.org");
    persistableMerchantStore.setId(1);
    persistableMerchantStore.setInBusinessSince("In Business Since");
    persistableMerchantStore.setName("Name");
    persistableMerchantStore.setPhone("6625550144");
    persistableMerchantStore.setRetailer(true);
    persistableMerchantStore.setRetailerStore("Retailer Store");
    persistableMerchantStore.setSupportedLanguages(new ArrayList<>());
    persistableMerchantStore.setTemplate("Template");
    persistableMerchantStore.setUseCache(true);
    persistableMerchantStore.setWeight(WeightUnit.LB);
    String content = new ObjectMapper().writeValueAsString(persistableMerchantStore);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/store")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link MerchantStoreApi#create(PersistableMerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade} {@link StoreFacade#create(PersistableMerchantStore)} throw
   *       {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#create(PersistableMerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreApi.create(PersistableMerchantStore)"})
  public void testCreate_givenStoreFacadeCreateThrowUnauthorizedException() throws Exception {
    // Arrange
    doThrow(new UnauthorizedException())
        .when(storeFacade)
        .create(Mockito.<PersistableMerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableMerchantStore persistableMerchantStore = new PersistableMerchantStore();
    persistableMerchantStore.setAddress(new PersistableAddress());
    persistableMerchantStore.setCode("Code");
    persistableMerchantStore.setCurrency("GBP");
    persistableMerchantStore.setCurrencyFormatNational(true);
    persistableMerchantStore.setDefaultLanguage("en");
    persistableMerchantStore.setDimension(MeasureUnit.CM);
    persistableMerchantStore.setEmail("jane.doe@example.org");
    persistableMerchantStore.setId(1);
    persistableMerchantStore.setInBusinessSince("In Business Since");
    persistableMerchantStore.setName("Name");
    persistableMerchantStore.setPhone("6625550144");
    persistableMerchantStore.setRetailer(true);
    persistableMerchantStore.setRetailerStore("Retailer Store");
    persistableMerchantStore.setSupportedLanguages(new ArrayList<>());
    persistableMerchantStore.setTemplate("Template");
    persistableMerchantStore.setUseCache(true);
    persistableMerchantStore.setWeight(WeightUnit.LB);
    String content = new ObjectMapper().writeValueAsString(persistableMerchantStore);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/store")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#create(PersistableMerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#create(PersistableMerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreApi.create(PersistableMerchantStore)"})
  public void testCreate_givenStoreFacade_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(userFacade.authenticatedUser()).thenThrow(new UnauthorizedException());

    PersistableMerchantStore persistableMerchantStore = new PersistableMerchantStore();
    persistableMerchantStore.setAddress(new PersistableAddress());
    persistableMerchantStore.setCode("Code");
    persistableMerchantStore.setCurrency("GBP");
    persistableMerchantStore.setCurrencyFormatNational(true);
    persistableMerchantStore.setDefaultLanguage("en");
    persistableMerchantStore.setDimension(MeasureUnit.CM);
    persistableMerchantStore.setEmail("jane.doe@example.org");
    persistableMerchantStore.setId(1);
    persistableMerchantStore.setInBusinessSince("In Business Since");
    persistableMerchantStore.setName("Name");
    persistableMerchantStore.setPhone("6625550144");
    persistableMerchantStore.setRetailer(true);
    persistableMerchantStore.setRetailerStore("Retailer Store");
    persistableMerchantStore.setSupportedLanguages(new ArrayList<>());
    persistableMerchantStore.setTemplate("Template");
    persistableMerchantStore.setUseCache(true);
    persistableMerchantStore.setWeight(WeightUnit.LB);
    String content = new ObjectMapper().writeValueAsString(persistableMerchantStore);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/store")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#create(PersistableMerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authenticatedUser()} return {@code null}.
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#create(PersistableMerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreApi.create(PersistableMerchantStore)"})
  public void testCreate_givenUserFacadeAuthenticatedUserReturnNull_thenStatusIsUnauthorized()
      throws Exception {
    // Arrange
    doNothing().when(storeFacade).create(Mockito.<PersistableMerchantStore>any());
    doNothing()
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn(null);

    PersistableMerchantStore persistableMerchantStore = new PersistableMerchantStore();
    persistableMerchantStore.setAddress(new PersistableAddress());
    persistableMerchantStore.setCode("Code");
    persistableMerchantStore.setCurrency("GBP");
    persistableMerchantStore.setCurrencyFormatNational(true);
    persistableMerchantStore.setDefaultLanguage("en");
    persistableMerchantStore.setDimension(MeasureUnit.CM);
    persistableMerchantStore.setEmail("jane.doe@example.org");
    persistableMerchantStore.setId(1);
    persistableMerchantStore.setInBusinessSince("In Business Since");
    persistableMerchantStore.setName("Name");
    persistableMerchantStore.setPhone("6625550144");
    persistableMerchantStore.setRetailer(true);
    persistableMerchantStore.setRetailerStore("Retailer Store");
    persistableMerchantStore.setSupportedLanguages(new ArrayList<>());
    persistableMerchantStore.setTemplate("Template");
    persistableMerchantStore.setUseCache(true);
    persistableMerchantStore.setWeight(WeightUnit.LB);
    String content = new ObjectMapper().writeValueAsString(persistableMerchantStore);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/store")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#create(PersistableMerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link UserFacade} {@link UserFacade#authorizedGroup(String, List)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#create(PersistableMerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreApi.create(PersistableMerchantStore)"})
  public void testCreate_givenUserFacadeAuthorizedGroupThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doNothing().when(storeFacade).create(Mockito.<PersistableMerchantStore>any());
    doThrow(new UnauthorizedException())
        .when(userFacade)
        .authorizedGroup(Mockito.<String>any(), Mockito.<List<String>>any());
    when(userFacade.authenticatedUser()).thenReturn("Authenticated User");

    PersistableMerchantStore persistableMerchantStore = new PersistableMerchantStore();
    persistableMerchantStore.setAddress(new PersistableAddress());
    persistableMerchantStore.setCode("Code");
    persistableMerchantStore.setCurrency("GBP");
    persistableMerchantStore.setCurrencyFormatNational(true);
    persistableMerchantStore.setDefaultLanguage("en");
    persistableMerchantStore.setDimension(MeasureUnit.CM);
    persistableMerchantStore.setEmail("jane.doe@example.org");
    persistableMerchantStore.setId(1);
    persistableMerchantStore.setInBusinessSince("In Business Since");
    persistableMerchantStore.setName("Name");
    persistableMerchantStore.setPhone("6625550144");
    persistableMerchantStore.setRetailer(true);
    persistableMerchantStore.setRetailerStore("Retailer Store");
    persistableMerchantStore.setSupportedLanguages(new ArrayList<>());
    persistableMerchantStore.setTemplate("Template");
    persistableMerchantStore.setUseCache(true);
    persistableMerchantStore.setWeight(WeightUnit.LB);
    String content = new ObjectMapper().writeValueAsString(persistableMerchantStore);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/store")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#update(String, PersistableMerchantStore, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link UnauthorizedException#UnauthorizedException()}.
   *   <li>Then throw {@link UnauthorizedException}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#update(String, PersistableMerchantStore,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void MerchantStoreApi.update(String, PersistableMerchantStore, HttpServletRequest)"
  })
  public void testUpdate_givenUnauthorizedException_thenThrowUnauthorizedException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    MerchantStoreApi merchantStoreApi = new MerchantStoreApi();

    PersistableMerchantStore store = new PersistableMerchantStore();
    store.setAddress(new PersistableAddress());
    store.setCode("Code");
    store.setCurrency("GBP");
    store.setCurrencyFormatNational(true);
    store.setDefaultLanguage("en");
    store.setDimension(MeasureUnit.CM);
    store.setEmail("jane.doe@example.org");
    store.setId(1);
    store.setInBusinessSince("In Business Since");
    store.setName("Name");
    store.setPhone("6625550144");
    store.setRetailer(true);
    store.setRetailerStore("Retailer Store");
    store.setSupportedLanguages(new ArrayList<>());
    store.setTemplate("Template");
    store.setUseCache(true);
    store.setWeight(WeightUnit.LB);
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getUserPrincipal()).thenThrow(new UnauthorizedException());

    // Act and Assert
    assertThrows(
        UnauthorizedException.class,
        () -> merchantStoreApi.update("Code", store, new XssHttpServletRequestWrapper(request)));
    verify(request).getUserPrincipal();
  }

  /**
   * Test {@link MerchantStoreApi#getStoreMarketing(String, HttpServletRequest)}.
   *
   * <p>Method under test: {@link MerchantStoreApi#getStoreMarketing(String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableBrand MerchantStoreApi.getStoreMarketing(String, HttpServletRequest)"
  })
  public void testGetStoreMarketing() throws Exception {
    // Arrange
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");

    ReadableBrand readableBrand = new ReadableBrand();
    readableBrand.setLogo(logo);
    readableBrand.setSocialNetworks(new ArrayList<>());
    when(storeFacade.getBrand(Mockito.<String>any())).thenReturn(readableBrand);
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenReturn(false);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/store/{code}/marketing", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"401\",\"message\":\"User principal not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#getStoreMarketing(String, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link ReadableImage} (default constructor) Name is {@code Name}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#getStoreMarketing(String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableBrand MerchantStoreApi.getStoreMarketing(String, HttpServletRequest)"
  })
  public void testGetStoreMarketing_givenReadableImageNameIsName_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");

    ReadableBrand readableBrand = new ReadableBrand();
    readableBrand.setLogo(logo);
    readableBrand.setSocialNetworks(new ArrayList<>());
    when(storeFacade.getBrand(Mockito.<String>any())).thenReturn(readableBrand);
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/store/{code}/marketing", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"socialNetworks\":[],\"logo\":{\"name\":\"Name\",\"path\":\"Path\"}}"));
  }

  /**
   * Test {@link MerchantStoreApi#getStoreMarketing(String, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#getStoreMarketing(String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableBrand MerchantStoreApi.getStoreMarketing(String, HttpServletRequest)"
  })
  public void testGetStoreMarketing_givenStoreFacade() throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/store/{code}/marketing", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#getStoreMarketing(String, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade} {@link StoreFacade#getBrand(String)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#getStoreMarketing(String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableBrand MerchantStoreApi.getStoreMarketing(String, HttpServletRequest)"
  })
  public void testGetStoreMarketing_givenStoreFacadeGetBrandThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(storeFacade.getBrand(Mockito.<String>any())).thenThrow(new UnauthorizedException());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/store/{code}/marketing", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#children(String, Language, Integer, Integer, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link ReadableMerchantStoreList} (default constructor) Data is {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#children(String, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.children(String, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testChildren_givenReadableMerchantStoreListDataIsArrayList_thenStatusIsOk()
      throws Exception {
    // Arrange
    ReadableMerchantStoreList readableMerchantStoreList = new ReadableMerchantStoreList();
    readableMerchantStoreList.setData(new ArrayList<>());
    readableMerchantStoreList.setNumber(10);
    readableMerchantStoreList.setRecordsFiltered(1);
    readableMerchantStoreList.setRecordsTotal(1L);
    readableMerchantStoreList.setTotalPages(3);
    when(storeFacade.getChildStores(
            Mockito.<Language>any(), Mockito.<String>any(), anyInt(), anyInt()))
        .thenReturn(readableMerchantStoreList);
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/merchant/{code}/children", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"data\":[]}"));
  }

  /**
   * Test {@link MerchantStoreApi#children(String, Language, Integer, Integer, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade} {@link StoreFacade#getChildStores(Language, String, int, int)}
   *       throw {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#children(String, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.children(String, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testChildren_givenStoreFacadeGetChildStoresThrowUnauthorizedException()
      throws Exception {
    // Arrange
    when(storeFacade.getChildStores(
            Mockito.<Language>any(), Mockito.<String>any(), anyInt(), anyInt()))
        .thenThrow(new UnauthorizedException());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/merchant/{code}/children", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#children(String, Language, Integer, Integer, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade}.
   *   <li>Then content string {@code {"errorCode":null,"message":"Not authorized"}}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#children(String, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.children(String, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testChildren_givenStoreFacade_thenContentStringErrorCodeNullMessageNotAuthorized()
      throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/merchant/{code}/children", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#children(String, Language, Integer, Integer, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"401","message":"User principal not
   *       authorized"}}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#children(String, Language, Integer, Integer,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableMerchantStoreList MerchantStoreApi.children(String, Language, Integer, Integer, HttpServletRequest)"
  })
  public void testChildren_thenContentStringErrorCode401MessageUserPrincipalNotAuthorized()
      throws Exception {
    // Arrange
    ReadableMerchantStoreList readableMerchantStoreList = new ReadableMerchantStoreList();
    readableMerchantStoreList.setData(new ArrayList<>());
    readableMerchantStoreList.setNumber(10);
    readableMerchantStoreList.setRecordsFiltered(1);
    readableMerchantStoreList.setRecordsTotal(1L);
    readableMerchantStoreList.setTotalPages(3);
    when(storeFacade.getChildStores(
            Mockito.<Language>any(), Mockito.<String>any(), anyInt(), anyInt()))
        .thenReturn(readableMerchantStoreList);
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenReturn(false);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/merchant/{code}/children", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"401\",\"message\":\"User principal not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#saveStoreMarketing(String, PersistableBrand, HttpServletRequest)}.
   *
   * <p>Method under test: {@link MerchantStoreApi#saveStoreMarketing(String, PersistableBrand,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void MerchantStoreApi.saveStoreMarketing(String, PersistableBrand, HttpServletRequest)"
  })
  public void testSaveStoreMarketing() throws Exception {
    // Arrange
    doNothing()
        .when(storeFacade)
        .createBrand(Mockito.<String>any(), Mockito.<PersistableBrand>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenReturn(false);
    MockHttpServletRequestBuilder postResult =
        MockMvcRequestBuilders.post("/api/v1/private/store/{code}/marketing", "Code");
    postResult.principal(new UserPrincipal("principal"));

    PersistableBrand persistableBrand = new PersistableBrand();
    persistableBrand.setSocialNetworks(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(persistableBrand);
    MockHttpServletRequestBuilder requestBuilder =
        postResult.contentType(MediaType.APPLICATION_JSON).content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"401\",\"message\":\"User principal not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#saveStoreMarketing(String, PersistableBrand, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#saveStoreMarketing(String, PersistableBrand,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void MerchantStoreApi.saveStoreMarketing(String, PersistableBrand, HttpServletRequest)"
  })
  public void testSaveStoreMarketing_givenStoreFacade() throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder postResult =
        MockMvcRequestBuilders.post("/api/v1/private/store/{code}/marketing", "Code");
    postResult.principal(new UserPrincipal("principal"));

    PersistableBrand persistableBrand = new PersistableBrand();
    persistableBrand.setSocialNetworks(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(persistableBrand);
    MockHttpServletRequestBuilder requestBuilder =
        postResult.contentType(MediaType.APPLICATION_JSON).content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#saveStoreMarketing(String, PersistableBrand, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade} {@link StoreFacade#createBrand(String, PersistableBrand)} throw
   *       {@link UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#saveStoreMarketing(String, PersistableBrand,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void MerchantStoreApi.saveStoreMarketing(String, PersistableBrand, HttpServletRequest)"
  })
  public void testSaveStoreMarketing_givenStoreFacadeCreateBrandThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doThrow(new UnauthorizedException())
        .when(storeFacade)
        .createBrand(Mockito.<String>any(), Mockito.<PersistableBrand>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    MockHttpServletRequestBuilder postResult =
        MockMvcRequestBuilders.post("/api/v1/private/store/{code}/marketing", "Code");
    postResult.principal(new UserPrincipal("principal"));

    PersistableBrand persistableBrand = new PersistableBrand();
    persistableBrand.setSocialNetworks(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(persistableBrand);
    MockHttpServletRequestBuilder requestBuilder =
        postResult.contentType(MediaType.APPLICATION_JSON).content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#saveStoreMarketing(String, PersistableBrand, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isCreated()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#saveStoreMarketing(String, PersistableBrand,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void MerchantStoreApi.saveStoreMarketing(String, PersistableBrand, HttpServletRequest)"
  })
  public void testSaveStoreMarketing_thenStatusIsCreated() throws Exception {
    // Arrange
    doNothing()
        .when(storeFacade)
        .createBrand(Mockito.<String>any(), Mockito.<PersistableBrand>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    MockHttpServletRequestBuilder postResult =
        MockMvcRequestBuilders.post("/api/v1/private/store/{code}/marketing", "Code");
    postResult.principal(new UserPrincipal("principal"));

    PersistableBrand persistableBrand = new PersistableBrand();
    persistableBrand.setSocialNetworks(new ArrayList<>());
    String content = new ObjectMapper().writeValueAsString(persistableBrand);
    MockHttpServletRequestBuilder requestBuilder =
        postResult.contentType(MediaType.APPLICATION_JSON).content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated());
  }

  /**
   * Test {@link MerchantStoreApi#deleteStoreLogo(String, HttpServletRequest)}.
   *
   * <p>Method under test: {@link MerchantStoreApi#deleteStoreLogo(String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreApi.deleteStoreLogo(String, HttpServletRequest)"})
  public void testDeleteStoreLogo() throws Exception {
    // Arrange
    doNothing().when(storeFacade).deleteLogo(Mockito.<String>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenReturn(false);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/store/{code}/marketing/logo", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"401\",\"message\":\"User principal not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#deleteStoreLogo(String, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#deleteStoreLogo(String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreApi.deleteStoreLogo(String, HttpServletRequest)"})
  public void testDeleteStoreLogo_givenStoreFacade() throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/store/{code}/marketing/logo", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#deleteStoreLogo(String, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade} {@link StoreFacade#deleteLogo(String)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#deleteStoreLogo(String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreApi.deleteStoreLogo(String, HttpServletRequest)"})
  public void testDeleteStoreLogo_givenStoreFacadeDeleteLogoDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing().when(storeFacade).deleteLogo(Mockito.<String>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/store/{code}/marketing/logo", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link MerchantStoreApi#deleteStoreLogo(String, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade} {@link StoreFacade#deleteLogo(String)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#deleteStoreLogo(String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreApi.deleteStoreLogo(String, HttpServletRequest)"})
  public void testDeleteStoreLogo_givenStoreFacadeDeleteLogoThrowUnauthorizedException()
      throws Exception {
    // Arrange
    doThrow(new UnauthorizedException()).when(storeFacade).deleteLogo(Mockito.<String>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/store/{code}/marketing/logo", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#exists(String)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade} {@link StoreFacade#existByCode(String)} return {@code true}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#exists(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"org.springframework.http.ResponseEntity MerchantStoreApi.exists(String)"})
  public void testExists_givenStoreFacadeExistByCodeReturnTrue_thenStatusIsOk() throws Exception {
    // Arrange
    when(storeFacade.existByCode(Mockito.<String>any())).thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/store/unique").param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link MerchantStoreApi#exists(String)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isUnauthorized()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#exists(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"org.springframework.http.ResponseEntity MerchantStoreApi.exists(String)"})
  public void testExists_thenStatusIsUnauthorized() throws Exception {
    // Arrange
    when(storeFacade.existByCode(Mockito.<String>any())).thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/store/unique").param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#delete(String, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade} {@link StoreFacade#delete(String)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#delete(String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreApi.delete(String, HttpServletRequest)"})
  public void testDelete_givenStoreFacadeDeleteDoesNothing_thenStatusIsOk() throws Exception {
    // Arrange
    doNothing().when(storeFacade).delete(Mockito.<String>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/store/{code}", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link MerchantStoreApi#delete(String, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade} {@link StoreFacade#delete(String)} throw {@link
   *       UnauthorizedException#UnauthorizedException()}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#delete(String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreApi.delete(String, HttpServletRequest)"})
  public void testDelete_givenStoreFacadeDeleteThrowUnauthorizedException() throws Exception {
    // Arrange
    doThrow(new UnauthorizedException()).when(storeFacade).delete(Mockito.<String>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any())).thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/store/{code}", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#delete(String, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@link StoreFacade}.
   *   <li>Then content string {@code {"errorCode":null,"message":"Not authorized"}}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#delete(String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreApi.delete(String, HttpServletRequest)"})
  public void testDelete_givenStoreFacade_thenContentStringErrorCodeNullMessageNotAuthorized()
      throws Exception {
    // Arrange
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenThrow(new UnauthorizedException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/store/{code}", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"Not authorized\"}"));
  }

  /**
   * Test {@link MerchantStoreApi#delete(String, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"401","message":"User principal not
   *       authorized"}}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreApi#delete(String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreApi.delete(String, HttpServletRequest)"})
  public void testDelete_thenContentStringErrorCode401MessageUserPrincipalNotAuthorized()
      throws Exception {
    // Arrange
    doNothing().when(storeFacade).delete(Mockito.<String>any());
    when(userFacade.authorizedStore(Mockito.<String>any(), Mockito.<String>any()))
        .thenReturn(false);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/store/{code}", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(merchantStoreApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isUnauthorized())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"401\",\"message\":\"User principal not authorized\"}"));
  }
}
