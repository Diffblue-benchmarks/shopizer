package com.salesmanager.shop.store.api.v1.marketplace;

import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.content.ReadableImage;
import com.salesmanager.shop.model.entity.ReadableAudit;
import com.salesmanager.shop.model.marketplace.ReadableMarketPlace;
import com.salesmanager.shop.model.marketplace.SignupStore;
import com.salesmanager.shop.model.references.MeasureUnit;
import com.salesmanager.shop.model.references.ReadableAddress;
import com.salesmanager.shop.model.references.WeightUnit;
import com.salesmanager.shop.model.store.ReadableMerchantStore;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.marketplace.facade.MarketPlaceFacade;
import com.salesmanager.shop.store.controller.store.facade.StoreFacade;
import com.salesmanager.shop.store.controller.user.facade.UserFacade;
import com.salesmanager.shop.utils.LanguageUtils;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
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
      MarketPlaceApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class MarketPlaceApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean private LanguageUtils languageUtils;

  @Autowired private MarketPlaceApi marketPlaceApi;

  @MockBean private MarketPlaceFacade marketPlaceFacade;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private StoreFacade storeFacade;

  @MockBean private UserFacade userFacade;

  /**
   * Test {@link MarketPlaceApi#marketPlace(String, String)}.
   *
   * <p>Method under test: {@link MarketPlaceApi#marketPlace(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableMarketPlace MarketPlaceApi.marketPlace(String, String)"})
  public void testMarketPlace() throws Exception {
    // Arrange
    when(languageUtils.getServiceLanguage(Mockito.<String>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/marketplace/{store}", "Store");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(marketPlaceApi)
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
   * Test {@link MarketPlaceApi#marketPlace(String, String)}.
   *
   * <p>Method under test: {@link MarketPlaceApi#marketPlace(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableMarketPlace MarketPlaceApi.marketPlace(String, String)"})
  public void testMarketPlace2() throws Exception {
    // Arrange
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
    when(languageUtils.getServiceLanguage(Mockito.<String>any())).thenReturn(language);
    when(marketPlaceFacade.get(Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/marketplace/{store}", "Store");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(marketPlaceApi)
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
   * Test {@link MarketPlaceApi#marketPlace(String, String)}.
   *
   * <ul>
   *   <li>Given {@link ReadableImage} (default constructor) Name is {@code Name}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link MarketPlaceApi#marketPlace(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableMarketPlace MarketPlaceApi.marketPlace(String, String)"})
  public void testMarketPlace_givenReadableImageNameIsName_thenStatusIsOk() throws Exception {
    // Arrange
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
    when(languageUtils.getServiceLanguage(Mockito.<String>any())).thenReturn(language);

    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");

    ReadableImage logo2 = new ReadableImage();
    logo2.setName("Name");
    logo2.setPath("Path");

    ReadableImage logo3 = new ReadableImage();
    logo3.setName("Name");
    logo3.setPath("Path");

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
    parent2.setLogo(logo3);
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
    parent3.setLogo(logo2);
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

    ReadableMerchantStore store = new ReadableMerchantStore();
    store.setAddress(new ReadableAddress());
    store.setCode("Code");
    store.setCurrency("GBP");
    store.setCurrencyFormatNational(true);
    store.setCurrentUserLanguage("en");
    store.setDefaultLanguage("en");
    store.setDimension(MeasureUnit.CM);
    store.setEmail("jane.doe@example.org");
    store.setId(1);
    store.setInBusinessSince("In Business Since");
    store.setLogo(logo);
    store.setName("Name");
    store.setParent(parent3);
    store.setPhone("6625550144");
    store.setReadableAudit(audit3);
    store.setRetailer(true);
    store.setSupportedLanguages(new ArrayList<>());
    store.setTemplate("Template");
    store.setUseCache(true);
    store.setWeight(WeightUnit.LB);

    ReadableMarketPlace readableMarketPlace = new ReadableMarketPlace();
    readableMarketPlace.setId(1L);
    readableMarketPlace.setStore(store);
    when(marketPlaceFacade.get(Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableMarketPlace);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/marketplace/{store}", "Store");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(marketPlaceApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"store\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\","
                        + "\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template"
                        + "\":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight"
                        + "\":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,"
                        + "\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name\",\"path\":\"Path\"},\"parent\":{\"id\":1,"
                        + "\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business"
                        + " Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,"
                        + "\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":"
                        + "\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,"
                        + "\"active\":true},\"logo\":{\"name\":\"Name\",\"path\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\","
                        + "\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example"
                        + ".org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,"
                        + "\"retailer\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince"
                        + "\":null,\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":"
                        + "\"Name\",\"path\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency"
                        + "\":\"GBP\",\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\","
                        + "\"template\":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM"
                        + "\",\"weight\":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\""
                        + ":null,\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":null,\"path\":null},\"parent\":{\"id\":0"
                        + ",\"code\":null,\"name\":null,\"defaultLanguage\":null,\"currency\":null,\"inBusinessSince\":null,\"email\":null"
                        + ",\"phone\":null,\"template\":null,\"useCache\":false,\"currencyFormatNational\":false,\"retailer\":false,"
                        + "\"dimension\":null,\"weight\":null,\"currentUserLanguage\":null,\"address\":null,\"logo\":null,\"parent\":null,"
                        + "\"supportedLanguages\":null,\"readableAudit\":null},\"supportedLanguages\":[],\"readableAudit\":{\"created\""
                        + ":null,\"modified\":null,\"user\":null}},\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020"
                        + " 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},\"supportedLanguages\":[],"
                        + "\"readableAudit\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am GMT+0100\","
                        + "\"user\":\"User\"}},\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\","
                        + "\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}}}"));
  }

  /**
   * Test {@link MarketPlaceApi#signup(SignupStore, Language)}.
   *
   * <p>Method under test: {@link MarketPlaceApi#signup(SignupStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MarketPlaceApi.signup(SignupStore, Language)"})
  public void testSignup() throws Exception {
    // Arrange
    when(storeFacade.existByCode(Mockito.<String>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    when(userFacade.findByUserName(Mockito.<String>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    SignupStore signupStore = new SignupStore();
    signupStore.setAddress("42 Main St");
    signupStore.setCity("Oxford");
    signupStore.setCode("Code");
    signupStore.setCountry("GB");
    signupStore.setEmail("jane.doe@example.org");
    signupStore.setFirstName("Jane");
    signupStore.setLastName("Doe");
    signupStore.setName("Name");
    signupStore.setPassword("iloveyou");
    signupStore.setPostalCode("Postal Code");
    signupStore.setRepeatPassword("iloveyou");
    signupStore.setReturnUrl("https://example.org/example");
    signupStore.setStateProvince("MD");
    String content = new ObjectMapper().writeValueAsString(signupStore);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/store/signup")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(marketPlaceApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }
}
