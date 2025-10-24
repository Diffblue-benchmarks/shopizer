package com.salesmanager.shop.store.api.v1.product;

import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.product.inventory.PersistableInventory;
import com.salesmanager.shop.model.catalog.product.inventory.ReadableInventory;
import com.salesmanager.shop.model.content.ReadableImage;
import com.salesmanager.shop.model.entity.ReadableAudit;
import com.salesmanager.shop.model.entity.ReadableEntityList;
import com.salesmanager.shop.model.references.MeasureUnit;
import com.salesmanager.shop.model.references.ReadableAddress;
import com.salesmanager.shop.model.references.WeightUnit;
import com.salesmanager.shop.model.store.ReadableMerchantStore;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestApiException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.product.facade.ProductInventoryFacade;
import java.util.ArrayList;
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
      ProductInventoryApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductInventoryApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private ProductInventoryApi productInventoryApi;

  @MockBean private ProductInventoryFacade productInventoryFacade;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ProductInventoryApi#create(Long, PersistableInventory, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ReadableImage} (default constructor) Name is {@code Name}.
   *   <li>Then status {@link StatusResultMatchers#isCreated()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductInventoryApi#create(Long, PersistableInventory,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableInventory ProductInventoryApi.create(Long, PersistableInventory, MerchantStore, Language)"
  })
  public void testCreate_givenReadableImageNameIsName_thenStatusIsCreated() throws Exception {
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

    ReadableInventory readableInventory = new ReadableInventory();
    readableInventory.setAvailable(true);
    readableInventory.setCreationDate("2020-03-01");
    readableInventory.setDateAvailable("2020-03-01");
    readableInventory.setId(1L);
    readableInventory.setOwner("Owner");
    readableInventory.setPrice("Price");
    readableInventory.setPrices(new ArrayList<>());
    readableInventory.setProductQuantityOrderMax(1);
    readableInventory.setProductQuantityOrderMin(1);
    readableInventory.setQuantity(1);
    readableInventory.setRegion("us-east-2");
    readableInventory.setRegionVariant("us-east-2");
    readableInventory.setSku("Sku");
    readableInventory.setStore(store);
    when(productInventoryFacade.add(
            Mockito.<PersistableInventory>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableInventory);

    PersistableInventory persistableInventory = new PersistableInventory();
    persistableInventory.setAvailable(true);
    persistableInventory.setDateAvailable("2020-03-01");
    persistableInventory.setId(1L);
    persistableInventory.setOwner("Owner");
    persistableInventory.setPrices(new ArrayList<>());
    persistableInventory.setProductId(1L);
    persistableInventory.setProductQuantityOrderMax(1);
    persistableInventory.setProductQuantityOrderMin(1);
    persistableInventory.setQuantity(1);
    persistableInventory.setRegion("us-east-2");
    persistableInventory.setRegionVariant("us-east-2");
    persistableInventory.setStore("Store");
    persistableInventory.setVariant(1L);
    String content = new ObjectMapper().writeValueAsString(persistableInventory);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/product/{productId}/inventory", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productInventoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"quantity\":1,\"region\":\"us-east-2\",\"regionVariant\":\"us-east-2\",\"owner\":\"Owner\",\"dateAvailable"
                        + "\":\"2020-03-01\",\"available\":true,\"productQuantityOrderMin\":1,\"productQuantityOrderMax\":1,\"creationDate"
                        + "\":\"2020-03-01\",\"store\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\","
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
                        + "\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name\",\"path\":\"Path\"},\"parent\":{\"id\":1,"
                        + "\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business"
                        + " Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,"
                        + "\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":"
                        + "\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,"
                        + "\"active\":true},\"logo\":{\"name\":null,\"path\":null},\"parent\":{\"id\":0,\"code\":null,\"name\":null,\"defaultLanguage"
                        + "\":null,\"currency\":null,\"inBusinessSince\":null,\"email\":null,\"phone\":null,\"template\":null,\"useCache\""
                        + ":false,\"currencyFormatNational\":false,\"retailer\":false,\"dimension\":null,\"weight\":null,\"currentUserLanguage"
                        + "\":null,\"address\":null,\"logo\":null,\"parent\":null,\"supportedLanguages\":null,\"readableAudit\":null},"
                        + "\"supportedLanguages\":[],\"readableAudit\":{\"created\":null,\"modified\":null,\"user\":null}},\"supportedLanguages"
                        + "\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am"
                        + " GMT+0100\",\"user\":\"User\"}},\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020 8:00am"
                        + " GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},\"supportedLanguages\":[],\"readableAudit"
                        + "\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},"
                        + "\"sku\":\"Sku\",\"prices\":[],\"price\":\"Price\"}"));
  }

  /**
   * Test {@link ProductInventoryApi#create(Long, PersistableInventory, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link ProductInventoryApi#create(Long, PersistableInventory,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableInventory ProductInventoryApi.create(Long, PersistableInventory, MerchantStore, Language)"
  })
  public void testCreate_thenStatusFourHundred() throws Exception {
    // Arrange
    when(productInventoryFacade.add(
            Mockito.<PersistableInventory>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new RestApiException("An error occurred"));

    PersistableInventory persistableInventory = new PersistableInventory();
    persistableInventory.setAvailable(true);
    persistableInventory.setDateAvailable("2020-03-01");
    persistableInventory.setId(1L);
    persistableInventory.setOwner("Owner");
    persistableInventory.setPrices(new ArrayList<>());
    persistableInventory.setProductId(1L);
    persistableInventory.setProductQuantityOrderMax(1);
    persistableInventory.setProductQuantityOrderMin(1);
    persistableInventory.setQuantity(1);
    persistableInventory.setRegion("us-east-2");
    persistableInventory.setRegionVariant("us-east-2");
    persistableInventory.setStore("Store");
    persistableInventory.setVariant(1L);
    String content = new ObjectMapper().writeValueAsString(persistableInventory);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/product/{productId}/inventory", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productInventoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ProductInventoryApi#update(Long, Long, PersistableInventory, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductInventoryFacade} {@link
   *       ProductInventoryFacade#update(PersistableInventory, MerchantStore, Language)} does
   *       nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductInventoryApi#update(Long, Long, PersistableInventory,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductInventoryApi.update(Long, Long, PersistableInventory, MerchantStore, Language)"
  })
  public void testUpdate_givenProductInventoryFacadeUpdateDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(productInventoryFacade)
        .update(
            Mockito.<PersistableInventory>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableInventory persistableInventory = new PersistableInventory();
    persistableInventory.setAvailable(true);
    persistableInventory.setDateAvailable("2020-03-01");
    persistableInventory.setId(1L);
    persistableInventory.setOwner("Owner");
    persistableInventory.setPrices(new ArrayList<>());
    persistableInventory.setProductId(1L);
    persistableInventory.setProductQuantityOrderMax(1);
    persistableInventory.setProductQuantityOrderMin(1);
    persistableInventory.setQuantity(1);
    persistableInventory.setRegion("us-east-2");
    persistableInventory.setRegionVariant("us-east-2");
    persistableInventory.setStore("Store");
    persistableInventory.setVariant(1L);
    String content = new ObjectMapper().writeValueAsString(persistableInventory);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/product/{productId}/inventory/{id}", 1L, 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productInventoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductInventoryApi#update(Long, Long, PersistableInventory, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link ProductInventoryApi#update(Long, Long, PersistableInventory,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductInventoryApi.update(Long, Long, PersistableInventory, MerchantStore, Language)"
  })
  public void testUpdate_thenStatusFourHundred() throws Exception {
    // Arrange
    doThrow(new RestApiException("An error occurred"))
        .when(productInventoryFacade)
        .update(
            Mockito.<PersistableInventory>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    PersistableInventory persistableInventory = new PersistableInventory();
    persistableInventory.setAvailable(true);
    persistableInventory.setDateAvailable("2020-03-01");
    persistableInventory.setId(1L);
    persistableInventory.setOwner("Owner");
    persistableInventory.setPrices(new ArrayList<>());
    persistableInventory.setProductId(1L);
    persistableInventory.setProductQuantityOrderMax(1);
    persistableInventory.setProductQuantityOrderMin(1);
    persistableInventory.setQuantity(1);
    persistableInventory.setRegion("us-east-2");
    persistableInventory.setRegionVariant("us-east-2");
    persistableInventory.setStore("Store");
    persistableInventory.setVariant(1L);
    String content = new ObjectMapper().writeValueAsString(persistableInventory);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/product/{productId}/inventory/{id}", 1L, 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productInventoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ProductInventoryApi#delete(Long, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductInventoryFacade} {@link ProductInventoryFacade#delete(Long, Long,
   *       MerchantStore)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductInventoryApi#delete(Long, Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductInventoryApi.delete(Long, Long, MerchantStore, Language)"})
  public void testDelete_givenProductInventoryFacadeDeleteDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(productInventoryFacade)
        .delete(Mockito.<Long>any(), Mockito.<Long>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/product/{productId}/inventory/{id}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productInventoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductInventoryApi#delete(Long, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link ProductInventoryApi#delete(Long, Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductInventoryApi.delete(Long, Long, MerchantStore, Language)"})
  public void testDelete_thenStatusFourHundred() throws Exception {
    // Arrange
    doThrow(new RestApiException("An error occurred"))
        .when(productInventoryFacade)
        .delete(Mockito.<Long>any(), Mockito.<Long>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/product/{productId}/inventory/{id}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productInventoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ProductInventoryApi#getBySku(String, MerchantStore, Language, Integer, Integer)}.
   *
   * <ul>
   *   <li>Given {@link ReadableEntityList} (default constructor) Items is {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductInventoryApi#getBySku(String, MerchantStore, Language,
   * Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList ProductInventoryApi.getBySku(String, MerchantStore, Language, Integer, Integer)"
  })
  public void testGetBySku_givenReadableEntityListItemsIsArrayList_thenStatusIsOk()
      throws Exception {
    // Arrange
    ReadableEntityList<ReadableInventory> readableEntityList = new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(productInventoryFacade.get(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableEntityList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/{sku}/inventory", "Sku");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productInventoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"items\":[]}"));
  }

  /**
   * Test {@link ProductInventoryApi#getBySku(String, MerchantStore, Language, Integer, Integer)}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link ProductInventoryApi#getBySku(String, MerchantStore, Language,
   * Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList ProductInventoryApi.getBySku(String, MerchantStore, Language, Integer, Integer)"
  })
  public void testGetBySku_thenStatusFourHundred() throws Exception {
    // Arrange
    when(productInventoryFacade.get(
            Mockito.<String>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenThrow(new RestApiException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/{sku}/inventory", "Sku");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productInventoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ProductInventoryApi#getByProductId(Long, MerchantStore, Language, Integer,
   * Integer)}.
   *
   * <ul>
   *   <li>Given {@link ReadableEntityList} (default constructor) Items is {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductInventoryApi#getByProductId(Long, MerchantStore, Language,
   * Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList ProductInventoryApi.getByProductId(Long, MerchantStore, Language, Integer, Integer)"
  })
  public void testGetByProductId_givenReadableEntityListItemsIsArrayList_thenStatusIsOk()
      throws Exception {
    // Arrange
    ReadableEntityList<ReadableInventory> readableEntityList = new ReadableEntityList<>();
    readableEntityList.setItems(new ArrayList<>());
    readableEntityList.setNumber(10);
    readableEntityList.setRecordsFiltered(1);
    readableEntityList.setRecordsTotal(1L);
    readableEntityList.setTotalPages(3);
    when(productInventoryFacade.get(
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableEntityList);
    MockHttpServletRequestBuilder getResult =
        MockMvcRequestBuilders.get("/api/v1/private/product/inventory");
    MockHttpServletRequestBuilder requestBuilder = getResult.param("productId", String.valueOf(1L));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productInventoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"items\":[]}"));
  }

  /**
   * Test {@link ProductInventoryApi#getByProductId(Long, MerchantStore, Language, Integer,
   * Integer)}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link ProductInventoryApi#getByProductId(Long, MerchantStore, Language,
   * Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList ProductInventoryApi.getByProductId(Long, MerchantStore, Language, Integer, Integer)"
  })
  public void testGetByProductId_thenStatusFourHundred() throws Exception {
    // Arrange
    when(productInventoryFacade.get(
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenThrow(new RestApiException("An error occurred"));
    MockHttpServletRequestBuilder getResult =
        MockMvcRequestBuilders.get("/api/v1/private/product/inventory");
    MockHttpServletRequestBuilder requestBuilder = getResult.param("productId", String.valueOf(1L));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productInventoryApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string("{\"errorCode\":null,\"message\":\"An error occurred\"}"));
  }
}
