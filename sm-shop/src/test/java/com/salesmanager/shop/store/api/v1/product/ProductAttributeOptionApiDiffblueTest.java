package com.salesmanager.shop.store.api.v1.product;

import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.product.attribute.PersistableProductAttribute;
import com.salesmanager.shop.model.catalog.product.attribute.PersistableProductOptionValue;
import com.salesmanager.shop.model.catalog.product.attribute.ProductOptionDescription;
import com.salesmanager.shop.model.catalog.product.attribute.ProductOptionValueDescription;
import com.salesmanager.shop.model.catalog.product.attribute.ProductPropertyOption;
import com.salesmanager.shop.model.catalog.product.attribute.api.PersistableProductOptionEntity;
import com.salesmanager.shop.model.catalog.product.attribute.api.ReadableProductAttributeEntity;
import com.salesmanager.shop.model.catalog.product.attribute.api.ReadableProductAttributeList;
import com.salesmanager.shop.model.catalog.product.attribute.api.ReadableProductOptionEntity;
import com.salesmanager.shop.model.catalog.product.attribute.api.ReadableProductOptionList;
import com.salesmanager.shop.model.catalog.product.attribute.api.ReadableProductOptionValue;
import com.salesmanager.shop.model.catalog.product.attribute.api.ReadableProductOptionValueList;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.product.facade.ProductOptionFacade;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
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
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      ProductAttributeOptionApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductAttributeOptionApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private ProductAttributeOptionApi productAttributeOptionApi;

  @MockBean private ProductOptionFacade productOptionFacade;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ProductAttributeOptionApi#createOption(PersistableProductOptionEntity,
   * MerchantStore, Language, HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link
   * ProductAttributeOptionApi#createOption(PersistableProductOptionEntity, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductOptionEntity ProductAttributeOptionApi.createOption(PersistableProductOptionEntity, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testCreateOption() throws Exception {
    // Arrange
    ReadableProductOptionEntity readableProductOptionEntity = new ReadableProductOptionEntity();
    readableProductOptionEntity.setCode("Code");
    readableProductOptionEntity.setDescription(new ProductOptionDescription());
    readableProductOptionEntity.setId(1L);
    readableProductOptionEntity.setOrder(1);
    readableProductOptionEntity.setReadOnly(true);
    readableProductOptionEntity.setType("Type");
    when(productOptionFacade.saveOption(
            Mockito.<PersistableProductOptionEntity>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableProductOptionEntity);

    PersistableProductOptionEntity persistableProductOptionEntity =
        new PersistableProductOptionEntity();
    persistableProductOptionEntity.setCode("Code");
    persistableProductOptionEntity.setDescriptions(new ArrayList<>());
    persistableProductOptionEntity.setId(1L);
    persistableProductOptionEntity.setOrder(1);
    persistableProductOptionEntity.setReadOnly(true);
    persistableProductOptionEntity.setType("Type");
    String content = new ObjectMapper().writeValueAsString(persistableProductOptionEntity);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/product/option")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"type\":\"Type\",\"readOnly\":true,\"order\":1,\"description\":{\"id\":0,\"language\":null,"
                        + "\"name\":null,\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription"
                        + "\":null,\"title\":null}}"));
  }

  /**
   * Test {@link ProductAttributeOptionApi#optionExists(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#optionExists(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ProductAttributeOptionApi.optionExists(String, MerchantStore, Language)"
  })
  public void testOptionExists() throws Exception {
    // Arrange
    when(productOptionFacade.optionExists(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/option/unique").param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link ProductAttributeOptionApi#optionValueExists(String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#optionValueExists(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ProductAttributeOptionApi.optionValueExists(String, MerchantStore, Language)"
  })
  public void testOptionValueExists() throws Exception {
    // Arrange
    when(productOptionFacade.optionValueExists(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(true);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/option/value/unique")
            .param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link ProductAttributeOptionApi#createOptionValue(PersistableProductOptionValue,
   * MerchantStore, Language, HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link
   * ProductAttributeOptionApi#createOptionValue(PersistableProductOptionValue, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductOptionValue ProductAttributeOptionApi.createOptionValue(PersistableProductOptionValue, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testCreateOptionValue() throws Exception {
    // Arrange
    ReadableProductOptionValue readableProductOptionValue = new ReadableProductOptionValue();
    readableProductOptionValue.setCode("Code");
    readableProductOptionValue.setDefaultValue(true);
    readableProductOptionValue.setDescription(new ProductOptionValueDescription());
    readableProductOptionValue.setId(1L);
    readableProductOptionValue.setImage("Image");
    readableProductOptionValue.setName("Name");
    readableProductOptionValue.setOrder(1);
    readableProductOptionValue.setPrice("Price");
    readableProductOptionValue.setSortOrder(1);
    when(productOptionFacade.saveOptionValue(
            Mockito.<PersistableProductOptionValue>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableProductOptionValue);

    PersistableProductOptionValue persistableProductOptionValue =
        new PersistableProductOptionValue();
    persistableProductOptionValue.setCode("Code");
    persistableProductOptionValue.setDefaultValue(true);
    persistableProductOptionValue.setDescriptions(new ArrayList<>());
    persistableProductOptionValue.setId(1L);
    persistableProductOptionValue.setImage("Image");
    persistableProductOptionValue.setName("Name");
    persistableProductOptionValue.setOrder(1);
    persistableProductOptionValue.setSortOrder(1);
    String content = new ObjectMapper().writeValueAsString(persistableProductOptionValue);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/product/option/value")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\",\"order\":1,\"price"
                        + "\":\"Price\",\"description\":{\"id\":0,\"language\":null,\"name\":null,\"description\":null,\"friendlyUrl\":null,"
                        + "\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title\":null}}"));
  }

  /**
   * Test {@link ProductAttributeOptionApi#removeOptionValueImage(Long, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#removeOptionValueImage(Long,
   * MerchantStore, Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductAttributeOptionApi.removeOptionValueImage(Long, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testRemoveOptionValueImage() throws Exception {
    // Arrange
    doNothing()
        .when(productOptionFacade)
        .removeOptionValueImage(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/product/option/value/{id}/image", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductAttributeOptionApi#getOption(Long, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#getOption(Long, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductOptionEntity ProductAttributeOptionApi.getOption(Long, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testGetOption() throws Exception {
    // Arrange
    ReadableProductOptionEntity readableProductOptionEntity = new ReadableProductOptionEntity();
    readableProductOptionEntity.setCode("Code");
    readableProductOptionEntity.setDescription(new ProductOptionDescription());
    readableProductOptionEntity.setId(1L);
    readableProductOptionEntity.setOrder(1);
    readableProductOptionEntity.setReadOnly(true);
    readableProductOptionEntity.setType("Type");
    when(productOptionFacade.getOption(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableProductOptionEntity);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/option/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"type\":\"Type\",\"readOnly\":true,\"order\":1,\"description\":{\"id\":0,\"language\":null,"
                        + "\"name\":null,\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription"
                        + "\":null,\"title\":null}}"));
  }

  /**
   * Test {@link ProductAttributeOptionApi#getOptionValue(Long, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#getOptionValue(Long, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductOptionValue ProductAttributeOptionApi.getOptionValue(Long, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testGetOptionValue() throws Exception {
    // Arrange
    ReadableProductOptionValue readableProductOptionValue = new ReadableProductOptionValue();
    readableProductOptionValue.setCode("Code");
    readableProductOptionValue.setDefaultValue(true);
    readableProductOptionValue.setDescription(new ProductOptionValueDescription());
    readableProductOptionValue.setId(1L);
    readableProductOptionValue.setImage("Image");
    readableProductOptionValue.setName("Name");
    readableProductOptionValue.setOrder(1);
    readableProductOptionValue.setPrice("Price");
    readableProductOptionValue.setSortOrder(1);
    when(productOptionFacade.getOptionValue(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(readableProductOptionValue);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/option/value/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\",\"order\":1,\"price"
                        + "\":\"Price\",\"description\":{\"id\":0,\"language\":null,\"name\":null,\"description\":null,\"friendlyUrl\":null,"
                        + "\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title\":null}}"));
  }

  /**
   * Test {@link ProductAttributeOptionApi#updateOption(PersistableProductOptionEntity, Long,
   * MerchantStore, Language, HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link
   * ProductAttributeOptionApi#updateOption(PersistableProductOptionEntity, Long, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductAttributeOptionApi.updateOption(PersistableProductOptionEntity, Long, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testUpdateOption() throws Exception {
    // Arrange
    ReadableProductOptionEntity readableProductOptionEntity = new ReadableProductOptionEntity();
    readableProductOptionEntity.setCode("Code");
    readableProductOptionEntity.setDescription(new ProductOptionDescription());
    readableProductOptionEntity.setId(1L);
    readableProductOptionEntity.setOrder(1);
    readableProductOptionEntity.setReadOnly(true);
    readableProductOptionEntity.setType("Type");
    when(productOptionFacade.saveOption(
            Mockito.<PersistableProductOptionEntity>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableProductOptionEntity);

    PersistableProductOptionEntity persistableProductOptionEntity =
        new PersistableProductOptionEntity();
    persistableProductOptionEntity.setCode("Code");
    persistableProductOptionEntity.setDescriptions(new ArrayList<>());
    persistableProductOptionEntity.setId(1L);
    persistableProductOptionEntity.setOrder(1);
    persistableProductOptionEntity.setReadOnly(true);
    persistableProductOptionEntity.setType("Type");
    String content = new ObjectMapper().writeValueAsString(persistableProductOptionEntity);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/product/option/{optionId}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductAttributeOptionApi#deleteOption(Long, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#deleteOption(Long, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductAttributeOptionApi.deleteOption(Long, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testDeleteOption() throws Exception {
    // Arrange
    doNothing()
        .when(productOptionFacade)
        .deleteOption(Mockito.<Long>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/product/option/{optionId}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductAttributeOptionApi#updateOptionValue(Long, PersistableProductOptionValue,
   * MerchantStore, Language, HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#updateOptionValue(Long,
   * PersistableProductOptionValue, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductAttributeOptionApi.updateOptionValue(Long, PersistableProductOptionValue, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testUpdateOptionValue() throws Exception {
    // Arrange
    ReadableProductOptionValue readableProductOptionValue = new ReadableProductOptionValue();
    readableProductOptionValue.setCode("Code");
    readableProductOptionValue.setDefaultValue(true);
    readableProductOptionValue.setDescription(new ProductOptionValueDescription());
    readableProductOptionValue.setId(1L);
    readableProductOptionValue.setImage("Image");
    readableProductOptionValue.setName("Name");
    readableProductOptionValue.setOrder(1);
    readableProductOptionValue.setPrice("Price");
    readableProductOptionValue.setSortOrder(1);
    when(productOptionFacade.saveOptionValue(
            Mockito.<PersistableProductOptionValue>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableProductOptionValue);

    PersistableProductOptionValue persistableProductOptionValue =
        new PersistableProductOptionValue();
    persistableProductOptionValue.setCode("Code");
    persistableProductOptionValue.setDefaultValue(true);
    persistableProductOptionValue.setDescriptions(new ArrayList<>());
    persistableProductOptionValue.setId(1L);
    persistableProductOptionValue.setImage("Image");
    persistableProductOptionValue.setName("Name");
    persistableProductOptionValue.setOrder(1);
    persistableProductOptionValue.setSortOrder(1);
    String content = new ObjectMapper().writeValueAsString(persistableProductOptionValue);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/product/option/value/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductAttributeOptionApi#deleteOptionValue(Long, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#deleteOptionValue(Long, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductAttributeOptionApi.deleteOptionValue(Long, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testDeleteOptionValue() throws Exception {
    // Arrange
    doNothing()
        .when(productOptionFacade)
        .deleteOptionValue(Mockito.<Long>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/product/option/value/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductAttributeOptionApi#options(MerchantStore, Language, String, Integer,
   * Integer)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#options(MerchantStore, Language, String,
   * Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductOptionList ProductAttributeOptionApi.options(MerchantStore, Language, String, Integer, Integer)"
  })
  public void testOptions() throws Exception {
    // Arrange
    ReadableProductOptionList readableProductOptionList = new ReadableProductOptionList();
    readableProductOptionList.setNumber(10);
    readableProductOptionList.setOptions(new ArrayList<>());
    readableProductOptionList.setRecordsFiltered(1);
    readableProductOptionList.setRecordsTotal(1L);
    readableProductOptionList.setTotalPages(3);
    when(productOptionFacade.options(
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            Mockito.<String>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableProductOptionList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/options");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"options\":[]}"));
  }

  /**
   * Test {@link ProductAttributeOptionApi#optionsValues(MerchantStore, Language, String, Integer,
   * Integer)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#optionsValues(MerchantStore, Language,
   * String, Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductOptionValueList ProductAttributeOptionApi.optionsValues(MerchantStore, Language, String, Integer, Integer)"
  })
  public void testOptionsValues() throws Exception {
    // Arrange
    ReadableProductOptionValueList readableProductOptionValueList =
        new ReadableProductOptionValueList();
    readableProductOptionValueList.setNumber(10);
    readableProductOptionValueList.setOptionValues(new ArrayList<>());
    readableProductOptionValueList.setRecordsFiltered(1);
    readableProductOptionValueList.setRecordsTotal(1L);
    readableProductOptionValueList.setTotalPages(3);
    when(productOptionFacade.optionValues(
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            Mockito.<String>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableProductOptionValueList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/options/values");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"optionValues\":[]}"));
  }

  /**
   * Test {@link ProductAttributeOptionApi#attributes(Long, MerchantStore, Language, Integer,
   * Integer)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#attributes(Long, MerchantStore,
   * Language, Integer, Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductAttributeList ProductAttributeOptionApi.attributes(Long, MerchantStore, Language, Integer, Integer)"
  })
  public void testAttributes() throws Exception {
    // Arrange
    ReadableProductAttributeList readableProductAttributeList = new ReadableProductAttributeList();
    readableProductAttributeList.setAttributes(new ArrayList<>());
    readableProductAttributeList.setNumber(10);
    readableProductAttributeList.setRecordsFiltered(1);
    readableProductAttributeList.setRecordsTotal(1L);
    readableProductAttributeList.setTotalPages(3);
    when(productOptionFacade.getAttributesList(
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any(),
            anyInt(),
            anyInt()))
        .thenReturn(readableProductAttributeList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/{id}/attributes", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"attributes\":[]}"));
  }

  /**
   * Test {@link ProductAttributeOptionApi#getAttribute(Long, Long, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#getAttribute(Long, Long, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductAttributeEntity ProductAttributeOptionApi.getAttribute(Long, Long, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testGetAttribute() throws Exception {
    // Arrange
    ReadableProductOptionEntity option = new ReadableProductOptionEntity();
    option.setCode("Code");
    option.setDescription(new ProductOptionDescription());
    option.setId(1L);
    option.setOrder(1);
    option.setReadOnly(true);
    option.setType("Type");

    ReadableProductOptionValue optionValue = new ReadableProductOptionValue();
    optionValue.setCode("Code");
    optionValue.setDefaultValue(true);
    optionValue.setDescription(new ProductOptionValueDescription());
    optionValue.setId(1L);
    optionValue.setImage("Image");
    optionValue.setName("Name");
    optionValue.setOrder(1);
    optionValue.setPrice("Price");
    optionValue.setSortOrder(1);

    ReadableProductAttributeEntity readableProductAttributeEntity =
        new ReadableProductAttributeEntity();
    readableProductAttributeEntity.setAttributeDefault(true);
    readableProductAttributeEntity.setAttributeDisplayOnly(true);
    readableProductAttributeEntity.setId(1L);
    readableProductAttributeEntity.setOption(option);
    readableProductAttributeEntity.setOptionValue(optionValue);
    readableProductAttributeEntity.setProductAttributePrice("Product Attribute Price");
    readableProductAttributeEntity.setProductAttributeUnformattedPrice(
        "Product Attribute Unformatted Price");
    readableProductAttributeEntity.setProductAttributeWeight("Product Attribute Weight");
    readableProductAttributeEntity.setSortOrder(1);
    when(productOptionFacade.getAttribute(
            Mockito.<Long>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableProductAttributeEntity);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/{id}/attribute/{attributeId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"sortOrder\":1,\"attributeDefault\":true,\"attributeDisplayOnly\":true,\"productAttributeWeight\":\"Product"
                        + " Attribute Weight\",\"productAttributePrice\":\"Product Attribute Price\",\"productAttributeUnformattedPrice"
                        + "\":\"Product Attribute Unformatted Price\",\"option\":{\"id\":1,\"code\":\"Code\",\"type\":\"Type\",\"readOnly\":true"
                        + ",\"order\":1,\"description\":{\"id\":0,\"language\":null,\"name\":null,\"description\":null,\"friendlyUrl\":null,"
                        + "\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title\":null}},\"optionValue\":{\"id\":1,\"code\""
                        + ":\"Code\",\"name\":\"Name\",\"defaultValue\":true,\"sortOrder\":1,\"image\":\"Image\",\"order\":1,\"price\":\"Price\","
                        + "\"description\":{\"id\":0,\"language\":null,\"name\":null,\"description\":null,\"friendlyUrl\":null,\"keyWords\""
                        + ":null,\"highlights\":null,\"metaDescription\":null,\"title\":null}}}"));
  }

  /**
   * Test {@link ProductAttributeOptionApi#createAttribute(Long, PersistableProductAttribute,
   * MerchantStore, Language, HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#createAttribute(Long,
   * PersistableProductAttribute, MerchantStore, Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductAttributeOptionApi.createAttribute(Long, PersistableProductAttribute, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testCreateAttribute() throws Exception {
    // Arrange
    ReadableProductOptionEntity option = new ReadableProductOptionEntity();
    option.setCode("Code");
    option.setDescription(new ProductOptionDescription());
    option.setId(1L);
    option.setOrder(1);
    option.setReadOnly(true);
    option.setType("Type");

    ReadableProductOptionValue optionValue = new ReadableProductOptionValue();
    optionValue.setCode("Code");
    optionValue.setDefaultValue(true);
    optionValue.setDescription(new ProductOptionValueDescription());
    optionValue.setId(1L);
    optionValue.setImage("Image");
    optionValue.setName("Name");
    optionValue.setOrder(1);
    optionValue.setPrice("Price");
    optionValue.setSortOrder(1);

    ReadableProductAttributeEntity readableProductAttributeEntity =
        new ReadableProductAttributeEntity();
    readableProductAttributeEntity.setAttributeDefault(true);
    readableProductAttributeEntity.setAttributeDisplayOnly(true);
    readableProductAttributeEntity.setId(1L);
    readableProductAttributeEntity.setOption(option);
    readableProductAttributeEntity.setOptionValue(optionValue);
    readableProductAttributeEntity.setProductAttributePrice("Product Attribute Price");
    readableProductAttributeEntity.setProductAttributeUnformattedPrice(
        "Product Attribute Unformatted Price");
    readableProductAttributeEntity.setProductAttributeWeight("Product Attribute Weight");
    readableProductAttributeEntity.setSortOrder(1);
    when(productOptionFacade.saveAttribute(
            Mockito.<Long>any(),
            Mockito.<PersistableProductAttribute>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableProductAttributeEntity);

    ProductPropertyOption option2 = new ProductPropertyOption();
    option2.setCode("Code");
    option2.setId(1L);
    option2.setReadOnly(true);
    option2.setType("Type");

    PersistableProductOptionValue optionValue2 = new PersistableProductOptionValue();
    optionValue2.setCode("Code");
    optionValue2.setDefaultValue(true);
    optionValue2.setDescriptions(new ArrayList<>());
    optionValue2.setId(1L);
    optionValue2.setImage("Image");
    optionValue2.setName("Name");
    optionValue2.setOrder(1);
    optionValue2.setSortOrder(1);

    PersistableProductAttribute persistableProductAttribute = new PersistableProductAttribute();
    persistableProductAttribute.setAttributeDefault(true);
    persistableProductAttribute.setAttributeDisplayOnly(true);
    persistableProductAttribute.setId(1L);
    persistableProductAttribute.setOption(option2);
    persistableProductAttribute.setOptionValue(optionValue2);
    persistableProductAttribute.setProductAttributePrice(new BigDecimal("2.3"));
    persistableProductAttribute.setProductAttributeWeight(new BigDecimal("2.3"));
    persistableProductAttribute.setProductId(1L);
    persistableProductAttribute.setSortOrder(1);
    String content = new ObjectMapper().writeValueAsString(persistableProductAttribute);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/product/{id}/attribute", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"id\":1}"));
  }

  /**
   * Test {@link ProductAttributeOptionApi#createAttributes(Long, List, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#createAttributes(Long, List,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List ProductAttributeOptionApi.createAttributes(Long, List, MerchantStore, Language)"
  })
  public void testCreateAttributes() throws Exception {
    // Arrange
    when(productOptionFacade.createAttributes(
            Mockito.<List<PersistableProductAttribute>>any(),
            Mockito.<Long>any(),
            Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder contentTypeResult =
        MockMvcRequestBuilders.post("/api/v1/private/product/{id}/attributes", 1L)
            .contentType(MediaType.APPLICATION_JSON);

    ObjectMapper objectMapper = new ObjectMapper();
    MockHttpServletRequestBuilder requestBuilder =
        contentTypeResult.content(objectMapper.writeValueAsString(new ArrayList<>()));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.model().size(3))
        .andExpect(
            MockMvcResultMatchers.model()
                .attributeExists("codeEntityList", "language", "merchantStore"))
        .andExpect(MockMvcResultMatchers.view().name("api/v1/private/product/1/attributes"))
        .andExpect(MockMvcResultMatchers.forwardedUrl("api/v1/private/product/1/attributes"));
  }

  /**
   * Test {@link ProductAttributeOptionApi#updateAttribute(Long, PersistableProductAttribute, Long,
   * MerchantStore, Language, HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#updateAttribute(Long,
   * PersistableProductAttribute, Long, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductAttributeOptionApi.updateAttribute(Long, PersistableProductAttribute, Long, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testUpdateAttribute() throws Exception {
    // Arrange
    ReadableProductOptionEntity option = new ReadableProductOptionEntity();
    option.setCode("Code");
    option.setDescription(new ProductOptionDescription());
    option.setId(1L);
    option.setOrder(1);
    option.setReadOnly(true);
    option.setType("Type");

    ReadableProductOptionValue optionValue = new ReadableProductOptionValue();
    optionValue.setCode("Code");
    optionValue.setDefaultValue(true);
    optionValue.setDescription(new ProductOptionValueDescription());
    optionValue.setId(1L);
    optionValue.setImage("Image");
    optionValue.setName("Name");
    optionValue.setOrder(1);
    optionValue.setPrice("Price");
    optionValue.setSortOrder(1);

    ReadableProductAttributeEntity readableProductAttributeEntity =
        new ReadableProductAttributeEntity();
    readableProductAttributeEntity.setAttributeDefault(true);
    readableProductAttributeEntity.setAttributeDisplayOnly(true);
    readableProductAttributeEntity.setId(1L);
    readableProductAttributeEntity.setOption(option);
    readableProductAttributeEntity.setOptionValue(optionValue);
    readableProductAttributeEntity.setProductAttributePrice("Product Attribute Price");
    readableProductAttributeEntity.setProductAttributeUnformattedPrice(
        "Product Attribute Unformatted Price");
    readableProductAttributeEntity.setProductAttributeWeight("Product Attribute Weight");
    readableProductAttributeEntity.setSortOrder(1);
    when(productOptionFacade.saveAttribute(
            Mockito.<Long>any(),
            Mockito.<PersistableProductAttribute>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(readableProductAttributeEntity);

    ProductPropertyOption option2 = new ProductPropertyOption();
    option2.setCode("Code");
    option2.setId(1L);
    option2.setReadOnly(true);
    option2.setType("Type");

    PersistableProductOptionValue optionValue2 = new PersistableProductOptionValue();
    optionValue2.setCode("Code");
    optionValue2.setDefaultValue(true);
    optionValue2.setDescriptions(new ArrayList<>());
    optionValue2.setId(1L);
    optionValue2.setImage("Image");
    optionValue2.setName("Name");
    optionValue2.setOrder(1);
    optionValue2.setSortOrder(1);

    PersistableProductAttribute persistableProductAttribute = new PersistableProductAttribute();
    persistableProductAttribute.setAttributeDefault(true);
    persistableProductAttribute.setAttributeDisplayOnly(true);
    persistableProductAttribute.setId(1L);
    persistableProductAttribute.setOption(option2);
    persistableProductAttribute.setOptionValue(optionValue2);
    persistableProductAttribute.setProductAttributePrice(new BigDecimal("2.3"));
    persistableProductAttribute.setProductAttributeWeight(new BigDecimal("2.3"));
    persistableProductAttribute.setProductId(1L);
    persistableProductAttribute.setSortOrder(1);
    String content = new ObjectMapper().writeValueAsString(persistableProductAttribute);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/product/{id}/attribute/{attributeId}", 1L, 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductAttributeOptionApi#deleteAttribute(Long, Long, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductAttributeOptionApi#deleteAttribute(Long, Long,
   * MerchantStore, Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductAttributeOptionApi.deleteAttribute(Long, Long, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testDeleteAttribute() throws Exception {
    // Arrange
    doNothing()
        .when(productOptionFacade)
        .deleteAttribute(Mockito.<Long>any(), Mockito.<Long>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete(
            "/api/v1/private/product/{id}/attribute/{attributeId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productAttributeOptionApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }
}
