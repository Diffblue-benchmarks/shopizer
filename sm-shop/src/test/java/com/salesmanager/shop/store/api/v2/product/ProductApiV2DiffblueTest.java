package com.salesmanager.shop.store.api.v2.product;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.model.catalog.product.ProductCriteria;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.category.CategoryDescription;
import com.salesmanager.shop.model.catalog.category.ReadableCategory;
import com.salesmanager.shop.model.catalog.manufacturer.ManufacturerDescription;
import com.salesmanager.shop.model.catalog.manufacturer.ReadableManufacturer;
import com.salesmanager.shop.model.catalog.product.LightPersistableProduct;
import com.salesmanager.shop.model.catalog.product.PersistableProductPrice;
import com.salesmanager.shop.model.catalog.product.ProductDescription;
import com.salesmanager.shop.model.catalog.product.ProductPriceDescription;
import com.salesmanager.shop.model.catalog.product.ReadableImage;
import com.salesmanager.shop.model.catalog.product.ReadableProduct;
import com.salesmanager.shop.model.catalog.product.ReadableProductList;
import com.salesmanager.shop.model.catalog.product.ReadableProductPrice;
import com.salesmanager.shop.model.catalog.product.RentalOwner;
import com.salesmanager.shop.model.catalog.product.inventory.ReadableInventory;
import com.salesmanager.shop.model.catalog.product.product.PersistableProduct;
import com.salesmanager.shop.model.catalog.product.product.PersistableProductInventory;
import com.salesmanager.shop.model.catalog.product.product.ProductSpecification;
import com.salesmanager.shop.model.catalog.product.product.definition.PersistableProductDefinition;
import com.salesmanager.shop.model.catalog.product.product.definition.ReadableProductDefinition;
import com.salesmanager.shop.model.catalog.product.type.ProductTypeDescription;
import com.salesmanager.shop.model.catalog.product.type.ReadableProductType;
import com.salesmanager.shop.model.customer.address.Address;
import com.salesmanager.shop.model.entity.ReadableAudit;
import com.salesmanager.shop.model.references.DimensionUnitOfMeasure;
import com.salesmanager.shop.model.references.MeasureUnit;
import com.salesmanager.shop.model.references.ReadableAddress;
import com.salesmanager.shop.model.references.WeightUnit;
import com.salesmanager.shop.model.references.WeightUnitOfMeasure;
import com.salesmanager.shop.model.store.ReadableMerchantStore;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.category.facade.CategoryFacade;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.product.facade.ProductCommonFacade;
import com.salesmanager.shop.store.controller.product.facade.ProductDefinitionFacade;
import com.salesmanager.shop.store.controller.product.facade.ProductFacade;
import java.math.BigDecimal;
import java.util.ArrayList;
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
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      ProductApiV2.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductApiV2DiffblueTest {
  @MockBean private CategoryFacade categoryFacade;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private ProductApiV2 productApiV2;

  @MockBean private ProductCommonFacade productCommonFacade;

  @MockBean private ProductDefinitionFacade productDefinitionFacade;

  @MockBean private ProductFacade productFacade;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ProductApiV2#create(PersistableProduct, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductCommonFacade} {@link ProductCommonFacade#saveProduct(MerchantStore,
   *       PersistableProduct, Language)} return one.
   *   <li>Then status {@link StatusResultMatchers#isCreated()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#create(PersistableProduct, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductApiV2.create(PersistableProduct, MerchantStore, Language)"
  })
  public void testCreate_givenProductCommonFacadeSaveProductReturnOne_thenStatusIsCreated()
      throws Exception {
    // Arrange
    when(productCommonFacade.saveProduct(
            Mockito.<MerchantStore>any(),
            Mockito.<PersistableProduct>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    PersistableProduct persistableProduct = new PersistableProduct();
    persistableProduct.setAttributes(new ArrayList<>());
    persistableProduct.setAvailable(true);
    persistableProduct.setCategories(new ArrayList<>());
    persistableProduct.setCreationDate("2020-03-01");
    persistableProduct.setDateAvailable("2020-03-01");
    persistableProduct.setDescriptions(new ArrayList<>());
    persistableProduct.setId(1L);
    persistableProduct.setImages(new ArrayList<>());
    persistableProduct.setInventory(inventory);
    persistableProduct.setPreOrder(true);
    persistableProduct.setPrice(new BigDecimal("2.3"));
    persistableProduct.setProductIsFree(true);
    persistableProduct.setProductShipeable(true);
    persistableProduct.setProductSpecifications(productSpecifications);
    persistableProduct.setProductVirtual(true);
    persistableProduct.setQuantity(1);
    persistableProduct.setQuantityOrderMaximum(1);
    persistableProduct.setQuantityOrderMinimum(1);
    persistableProduct.setRating(10.0d);
    persistableProduct.setRatingCount(3);
    persistableProduct.setRefSku("Ref Sku");
    persistableProduct.setRentalDuration(1);
    persistableProduct.setRentalPeriod(1);
    persistableProduct.setSku("Sku");
    persistableProduct.setSortOrder(1);
    persistableProduct.setType("Type");
    persistableProduct.setVariants(new ArrayList<>());
    persistableProduct.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProduct);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v2/private/product/inventory")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"id\":1}"));
  }

  /**
   * Test {@link ProductApiV2#create(PersistableProduct, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#create(PersistableProduct, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductApiV2.create(PersistableProduct, MerchantStore, Language)"
  })
  public void testCreate_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(productCommonFacade.saveProduct(
            Mockito.<MerchantStore>any(),
            Mockito.<PersistableProduct>any(),
            Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    PersistableProduct persistableProduct = new PersistableProduct();
    persistableProduct.setAttributes(new ArrayList<>());
    persistableProduct.setAvailable(true);
    persistableProduct.setCategories(new ArrayList<>());
    persistableProduct.setCreationDate("2020-03-01");
    persistableProduct.setDateAvailable("2020-03-01");
    persistableProduct.setDescriptions(new ArrayList<>());
    persistableProduct.setId(1L);
    persistableProduct.setImages(new ArrayList<>());
    persistableProduct.setInventory(inventory);
    persistableProduct.setPreOrder(true);
    persistableProduct.setPrice(new BigDecimal("2.3"));
    persistableProduct.setProductIsFree(true);
    persistableProduct.setProductShipeable(true);
    persistableProduct.setProductSpecifications(productSpecifications);
    persistableProduct.setProductVirtual(true);
    persistableProduct.setQuantity(1);
    persistableProduct.setQuantityOrderMaximum(1);
    persistableProduct.setQuantityOrderMinimum(1);
    persistableProduct.setRating(10.0d);
    persistableProduct.setRatingCount(3);
    persistableProduct.setRefSku("Ref Sku");
    persistableProduct.setRentalDuration(1);
    persistableProduct.setRentalPeriod(1);
    persistableProduct.setSku("Sku");
    persistableProduct.setSortOrder(1);
    persistableProduct.setType("Type");
    persistableProduct.setVariants(new ArrayList<>());
    persistableProduct.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProduct);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v2/private/product/inventory")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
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
   * Test {@link ProductApiV2#createV2(PersistableProductDefinition, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isCreated()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#createV2(PersistableProductDefinition, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductApiV2.createV2(PersistableProductDefinition, MerchantStore, Language)"
  })
  public void testCreateV2_thenStatusIsCreated() throws Exception {
    // Arrange
    when(productDefinitionFacade.saveProductDefinition(
            Mockito.<MerchantStore>any(),
            Mockito.<PersistableProductDefinition>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    PersistableProductDefinition persistableProductDefinition = new PersistableProductDefinition();
    persistableProductDefinition.setCanBePurchased(true);
    persistableProductDefinition.setCategories(new ArrayList<>());
    persistableProductDefinition.setDateAvailable("2020-03-01");
    persistableProductDefinition.setDescriptions(new ArrayList<>());
    persistableProductDefinition.setId(1L);
    persistableProductDefinition.setIdentifier("42");
    persistableProductDefinition.setManufacturer("Manufacturer");
    persistableProductDefinition.setPrice(new BigDecimal("2.3"));
    persistableProductDefinition.setProductSpecifications(productSpecifications);
    persistableProductDefinition.setProperties(new ArrayList<>());
    persistableProductDefinition.setQuantity(1);
    persistableProductDefinition.setShipeable(true);
    persistableProductDefinition.setSku("Sku");
    persistableProductDefinition.setSortOrder(1);
    persistableProductDefinition.setType("Type");
    persistableProductDefinition.setVirtual(true);
    persistableProductDefinition.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductDefinition);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v2/private/product")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("{\"id\":1}"));
  }

  /**
   * Test {@link ProductApiV2#createV2(PersistableProductDefinition, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#createV2(PersistableProductDefinition, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductApiV2.createV2(PersistableProductDefinition, MerchantStore, Language)"
  })
  public void testCreateV2_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(productDefinitionFacade.saveProductDefinition(
            Mockito.<MerchantStore>any(),
            Mockito.<PersistableProductDefinition>any(),
            Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    PersistableProductDefinition persistableProductDefinition = new PersistableProductDefinition();
    persistableProductDefinition.setCanBePurchased(true);
    persistableProductDefinition.setCategories(new ArrayList<>());
    persistableProductDefinition.setDateAvailable("2020-03-01");
    persistableProductDefinition.setDescriptions(new ArrayList<>());
    persistableProductDefinition.setId(1L);
    persistableProductDefinition.setIdentifier("42");
    persistableProductDefinition.setManufacturer("Manufacturer");
    persistableProductDefinition.setPrice(new BigDecimal("2.3"));
    persistableProductDefinition.setProductSpecifications(productSpecifications);
    persistableProductDefinition.setProperties(new ArrayList<>());
    persistableProductDefinition.setQuantity(1);
    persistableProductDefinition.setShipeable(true);
    persistableProductDefinition.setSku("Sku");
    persistableProductDefinition.setSortOrder(1);
    persistableProductDefinition.setType("Type");
    persistableProductDefinition.setVirtual(true);
    persistableProductDefinition.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductDefinition);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v2/private/product")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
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
   * Test {@link ProductApiV2#updateV2(Long, PersistableProductDefinition, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductDefinitionFacade} {@link ProductDefinitionFacade#update(Long,
   *       PersistableProductDefinition, MerchantStore, Language)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#updateV2(Long, PersistableProductDefinition,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApiV2.updateV2(Long, PersistableProductDefinition, MerchantStore, Language)"
  })
  public void testUpdateV2_givenProductDefinitionFacadeUpdateDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(productDefinitionFacade)
        .update(
            Mockito.<Long>any(),
            Mockito.<PersistableProductDefinition>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    PersistableProductDefinition persistableProductDefinition = new PersistableProductDefinition();
    persistableProductDefinition.setCanBePurchased(true);
    persistableProductDefinition.setCategories(new ArrayList<>());
    persistableProductDefinition.setDateAvailable("2020-03-01");
    persistableProductDefinition.setDescriptions(new ArrayList<>());
    persistableProductDefinition.setId(1L);
    persistableProductDefinition.setIdentifier("42");
    persistableProductDefinition.setManufacturer("Manufacturer");
    persistableProductDefinition.setPrice(new BigDecimal("2.3"));
    persistableProductDefinition.setProductSpecifications(productSpecifications);
    persistableProductDefinition.setProperties(new ArrayList<>());
    persistableProductDefinition.setQuantity(1);
    persistableProductDefinition.setShipeable(true);
    persistableProductDefinition.setSku("Sku");
    persistableProductDefinition.setSortOrder(1);
    persistableProductDefinition.setType("Type");
    persistableProductDefinition.setVirtual(true);
    persistableProductDefinition.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductDefinition);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v2/private/product/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductApiV2#updateV2(Long, PersistableProductDefinition, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#updateV2(Long, PersistableProductDefinition,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApiV2.updateV2(Long, PersistableProductDefinition, MerchantStore, Language)"
  })
  public void testUpdateV2_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    doNothing()
        .when(productDefinitionFacade)
        .update(
            Mockito.<Long>any(),
            Mockito.<PersistableProductDefinition>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    PersistableProductDefinition persistableProductDefinition = new PersistableProductDefinition();
    persistableProductDefinition.setCanBePurchased(true);
    persistableProductDefinition.setCategories(new ArrayList<>());
    persistableProductDefinition.setDateAvailable("2020-03-01");
    persistableProductDefinition.setDescriptions(new ArrayList<>());
    persistableProductDefinition.setId(1L);
    persistableProductDefinition.setIdentifier("42");
    persistableProductDefinition.setManufacturer("Manufacturer");
    persistableProductDefinition.setPrice(new BigDecimal("2.3"));
    persistableProductDefinition.setProductSpecifications(productSpecifications);
    persistableProductDefinition.setProperties(new ArrayList<>());
    persistableProductDefinition.setQuantity(1);
    persistableProductDefinition.setShipeable(true);
    persistableProductDefinition.setSku("Sku");
    persistableProductDefinition.setSortOrder(1);
    persistableProductDefinition.setType("Type");
    persistableProductDefinition.setVirtual(true);
    persistableProductDefinition.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductDefinition);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v2/private/product/{id}", "Uri Vars", "Uri Vars")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"UriVars\\\","
                        + " For input string: \\\"UriVars\\\"\"}"));
  }

  /**
   * Test {@link ProductApiV2#updateV2(Long, PersistableProductDefinition, MerchantStore,
   * Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#updateV2(Long, PersistableProductDefinition,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApiV2.updateV2(Long, PersistableProductDefinition, MerchantStore, Language)"
  })
  public void testUpdateV2_thenStatusIsNotFound() throws Exception {
    // Arrange
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(productDefinitionFacade)
        .update(
            Mockito.<Long>any(),
            Mockito.<PersistableProductDefinition>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    PersistableProductDefinition persistableProductDefinition = new PersistableProductDefinition();
    persistableProductDefinition.setCanBePurchased(true);
    persistableProductDefinition.setCategories(new ArrayList<>());
    persistableProductDefinition.setDateAvailable("2020-03-01");
    persistableProductDefinition.setDescriptions(new ArrayList<>());
    persistableProductDefinition.setId(1L);
    persistableProductDefinition.setIdentifier("42");
    persistableProductDefinition.setManufacturer("Manufacturer");
    persistableProductDefinition.setPrice(new BigDecimal("2.3"));
    persistableProductDefinition.setProductSpecifications(productSpecifications);
    persistableProductDefinition.setProperties(new ArrayList<>());
    persistableProductDefinition.setQuantity(1);
    persistableProductDefinition.setShipeable(true);
    persistableProductDefinition.setSku("Sku");
    persistableProductDefinition.setSortOrder(1);
    persistableProductDefinition.setType("Type");
    persistableProductDefinition.setVirtual(true);
    persistableProductDefinition.setVisible(true);
    String content = new ObjectMapper().writeValueAsString(persistableProductDefinition);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v2/private/product/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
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
   * Test {@link ProductApiV2#getV2(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link com.salesmanager.shop.model.content.ReadableImage} (default constructor)
   *       Name is {@code Name}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#getV2(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableProductDefinition ProductApiV2.getV2(Long, MerchantStore, Language)"})
  public void testGetV2_givenReadableImageNameIsName_thenStatusIsOk() throws Exception {
    // Arrange
    com.salesmanager.shop.model.content.ReadableImage logo =
        new com.salesmanager.shop.model.content.ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");

    com.salesmanager.shop.model.content.ReadableImage logo2 =
        new com.salesmanager.shop.model.content.ReadableImage();
    logo2.setName("Name");
    logo2.setPath("Path");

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
    parent.setLogo(new com.salesmanager.shop.model.content.ReadableImage());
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
    parent2.setLogo(logo2);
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
    store.setParent(parent2);
    store.setPhone("6625550144");
    store.setReadableAudit(audit2);
    store.setRetailer(true);
    store.setSupportedLanguages(new ArrayList<>());
    store.setTemplate("Template");
    store.setUseCache(true);
    store.setWeight(WeightUnit.LB);

    ReadableInventory inventory = new ReadableInventory();
    inventory.setAvailable(true);
    inventory.setCreationDate("2020-03-01");
    inventory.setDateAvailable("2020-03-01");
    inventory.setId(1L);
    inventory.setOwner("Owner");
    inventory.setPrice("Price");
    inventory.setPrices(new ArrayList<>());
    inventory.setProductQuantityOrderMax(1);
    inventory.setProductQuantityOrderMin(1);
    inventory.setQuantity(1);
    inventory.setRegion("us-east-2");
    inventory.setRegionVariant("us-east-2");
    inventory.setSku("Sku");
    inventory.setStore(store);

    ReadableManufacturer manufacturer = new ReadableManufacturer();
    manufacturer.setCode("Code");
    manufacturer.setDescription(new ManufacturerDescription());
    manufacturer.setId(1L);
    manufacturer.setOrder(1);

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    ReadableProductType type = new ReadableProductType();
    type.setAllowAddToCart(true);
    type.setCode("Code");
    type.setDescription(new ProductTypeDescription());
    type.setId(1L);
    type.setVisible(true);

    ReadableProductDefinition readableProductDefinition = new ReadableProductDefinition();
    readableProductDefinition.setCanBePurchased(true);
    readableProductDefinition.setCategories(new ArrayList<>());
    readableProductDefinition.setDateAvailable("2020-03-01");
    readableProductDefinition.setDescription(new ProductDescription());
    readableProductDefinition.setId(1L);
    readableProductDefinition.setIdentifier("42");
    readableProductDefinition.setImages(new ArrayList<>());
    readableProductDefinition.setInventory(inventory);
    readableProductDefinition.setManufacturer(manufacturer);
    readableProductDefinition.setProductSpecifications(productSpecifications);
    readableProductDefinition.setProperties(new ArrayList<>());
    readableProductDefinition.setShipeable(true);
    readableProductDefinition.setSku("Sku");
    readableProductDefinition.setSortOrder(1);
    readableProductDefinition.setType(type);
    readableProductDefinition.setVirtual(true);
    readableProductDefinition.setVisible(true);
    when(productDefinitionFacade.getProduct(
            Mockito.<MerchantStore>any(), Mockito.<Long>any(), Mockito.<Language>any()))
        .thenReturn(readableProductDefinition);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"visible\":true,\"shipeable\":true,\"virtual\":true,\"canBePurchased\":true,\"dateAvailable\":\"2020-03"
                        + "-01\",\"identifier\":\"42\",\"sku\":\"Sku\",\"productSpecifications\":{\"height\":2.3,\"weight\":2.3,\"length\":2.3,"
                        + "\"width\":2.3,\"model\":\"Model\",\"manufacturer\":\"Manufacturer\",\"dimensionUnitOfMeasure\":\"cm\",\"weightUnitOfMeasure"
                        + "\":\"g\"},\"sortOrder\":1,\"type\":{\"id\":1,\"code\":\"Code\",\"visible\":true,\"allowAddToCart\":true,\"description\""
                        + ":{\"id\":0,\"language\":null,\"name\":null,\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights"
                        + "\":null,\"metaDescription\":null,\"title\":null}},\"categories\":[],\"manufacturer\":{\"id\":1,\"code\":\"Code\","
                        + "\"order\":1,\"description\":{\"id\":0,\"language\":null,\"name\":null,\"description\":null,\"friendlyUrl\":null,"
                        + "\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title\":null}},\"description\":{\"id\":0,\"language"
                        + "\":null,\"name\":null,\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription"
                        + "\":null,\"title\":null},\"properties\":[],\"images\":[],\"inventory\":{\"id\":1,\"quantity\":1,\"region\":\"us-east-2"
                        + "\",\"regionVariant\":\"us-east-2\",\"owner\":\"Owner\",\"dateAvailable\":\"2020-03-01\",\"available\":true,"
                        + "\"productQuantityOrderMin\":1,\"productQuantityOrderMax\":1,\"creationDate\":\"2020-03-01\",\"store\":{\"id\":1,"
                        + "\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business"
                        + " Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,"
                        + "\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":"
                        + "\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,"
                        + "\"active\":true},\"logo\":{\"name\":\"Name\",\"path\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\","
                        + "\"defaultLanguage\":\"en\",\"currency\":\"GBP\",\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example"
                        + ".org\",\"phone\":\"6625550144\",\"template\":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer"
                        + "\":true,\"dimension\":\"CM\",\"weight\":\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,"
                        + "\"country\":null,\"address\":null,\"postalCode\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":\"Name\",\"path"
                        + "\":\"Path\"},\"parent\":{\"id\":1,\"code\":\"Code\",\"name\":\"Name\",\"defaultLanguage\":\"en\",\"currency\":\"GBP\","
                        + "\"inBusinessSince\":\"In Business Since\",\"email\":\"jane.doe@example.org\",\"phone\":\"6625550144\",\"template\""
                        + ":\"Template\",\"useCache\":true,\"currencyFormatNational\":true,\"retailer\":true,\"dimension\":\"CM\",\"weight\":"
                        + "\"LB\",\"currentUserLanguage\":\"en\",\"address\":{\"stateProvince\":null,\"country\":null,\"address\":null,\"postalCode"
                        + "\":null,\"city\":null,\"active\":true},\"logo\":{\"name\":null,\"path\":null},\"parent\":{\"id\":0,\"code\":null,\"name"
                        + "\":null,\"defaultLanguage\":null,\"currency\":null,\"inBusinessSince\":null,\"email\":null,\"phone\":null,\"template"
                        + "\":null,\"useCache\":false,\"currencyFormatNational\":false,\"retailer\":false,\"dimension\":null,\"weight\":null"
                        + ",\"currentUserLanguage\":null,\"address\":null,\"logo\":null,\"parent\":null,\"supportedLanguages\":null,"
                        + "\"readableAudit\":null},\"supportedLanguages\":[],\"readableAudit\":{\"created\":null,\"modified\":null,\"user\""
                        + ":null}},\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1, 2020 8:00am GMT+0100\",\"modified\":\"Jan"
                        + " 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},\"supportedLanguages\":[],\"readableAudit\":{\"created\":\"Jan 1,"
                        + " 2020 8:00am GMT+0100\",\"modified\":\"Jan 1, 2020 9:00am GMT+0100\",\"user\":\"User\"}},\"sku\":\"Sku\",\"prices\""
                        + ":[],\"price\":\"Price\"}}"));
  }

  /**
   * Test {@link ProductApiV2#getV2(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#getV2(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableProductDefinition ProductApiV2.getV2(Long, MerchantStore, Language)"})
  public void testGetV2_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(productDefinitionFacade.getProduct(
            Mockito.<MerchantStore>any(), Mockito.<Long>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/private/product/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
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
   * Test {@link ProductApiV2#deleteV2(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#deleteV2(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductApiV2.deleteV2(Long, MerchantStore, Language)"})
  public void testDeleteV2_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    doNothing()
        .when(productCommonFacade)
        .deleteProduct(Mockito.<Long>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v2/private/product/{id}", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isInternalServerError())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"UriVars\\\","
                        + " For input string: \\\"UriVars\\\"\"}"));
  }

  /**
   * Test {@link ProductApiV2#deleteV2(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductCommonFacade} {@link ProductCommonFacade#deleteProduct(Long,
   *       MerchantStore)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#deleteV2(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductApiV2.deleteV2(Long, MerchantStore, Language)"})
  public void testDeleteV2_givenProductCommonFacadeDeleteProductDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(productCommonFacade)
        .deleteProduct(Mockito.<Long>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v2/private/product/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductApiV2#deleteV2(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#deleteV2(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductApiV2.deleteV2(Long, MerchantStore, Language)"})
  public void testDeleteV2_thenStatusIsNotFound() throws Exception {
    // Arrange
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(productCommonFacade)
        .deleteProduct(Mockito.<Long>any(), Mockito.<MerchantStore>any());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v2/private/product/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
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
   * Test {@link ProductApiV2#getByfriendlyUrl(String, String, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link ProductFacade}.
   *   <li>When {@code https://example.org/example}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#getByfriendlyUrl(String, String, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProduct ProductApiV2.getByfriendlyUrl(String, String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testGetByfriendlyUrl_givenProductFacade_whenHttpsExampleOrgExample()
      throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/api/v2/product/name/{friendlyUrl}", "https://example.org/example");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound());
  }

  /**
   * Test {@link ProductApiV2#getByfriendlyUrl(String, String, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link ReadableImage} (default constructor) DefaultImage is {@code true}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#getByfriendlyUrl(String, String, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProduct ProductApiV2.getByfriendlyUrl(String, String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testGetByfriendlyUrl_givenReadableImageDefaultImageIsTrue_thenStatusIsOk()
      throws Exception {
    // Arrange
    ReadableImage image = new ReadableImage();
    image.setDefaultImage(true);
    image.setExternalUrl("https://example.org/example");
    image.setId(1L);
    image.setImageName("Image Name");
    image.setImageType(1);
    image.setImageUrl("https://example.org/example");
    image.setOrder(1);
    image.setVideoUrl("https://example.org/example");

    ReadableManufacturer manufacturer = new ReadableManufacturer();
    manufacturer.setCode("Code");
    manufacturer.setDescription(new ManufacturerDescription());
    manufacturer.setId(1L);
    manufacturer.setOrder(1);

    Address address = new Address();
    address.setAddress("42 Main St");
    address.setBillingAddress(true);
    address.setBilstateOther("Bilstate Other");
    address.setCity("Oxford");
    address.setCompany("Company");
    address.setCountry("GB");
    address.setCountryCode("GB");
    address.setFirstName("Jane");
    address.setLastName("Doe");
    address.setLatitude("Latitude");
    address.setLongitude("Longitude");
    address.setPhone("6625550144");
    address.setPostalCode("Postal Code");
    address.setStateProvince("MD");
    address.setZone("Zone");

    RentalOwner owner = new RentalOwner();
    owner.setAddress(address);
    owner.setEmailAddress("42 Main St");
    owner.setFirstName("Jane");
    owner.setId(1L);
    owner.setLastName("Doe");

    ProductPriceDescription description = new ProductPriceDescription();
    description.setDescription("The characteristics of someone or something");
    description.setFriendlyUrl("https://example.org/example");
    description.setHighlights("Highlights");
    description.setId(1L);
    description.setKeyWords("Key Words");
    description.setLanguage("en");
    description.setMetaDescription("Meta Description");
    description.setName("Name");
    description.setPriceAppender("Price Appender");
    description.setTitle("Dr");

    ReadableProductPrice productPrice = new ReadableProductPrice();
    productPrice.setDefaultPrice(true);
    productPrice.setDescription(description);
    productPrice.setDiscounted(true);
    productPrice.setFinalPrice("Final Price");
    productPrice.setId(1L);
    productPrice.setOriginalPrice("Original Price");

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    ReadableProductType type = new ReadableProductType();
    type.setAllowAddToCart(true);
    type.setCode("Code");
    type.setDescription(new ProductTypeDescription());
    type.setId(1L);
    type.setVisible(true);

    ReadableProduct readableProduct = new ReadableProduct();
    readableProduct.setAttributes(new ArrayList<>());
    readableProduct.setAvailable(true);
    readableProduct.setCanBePurchased(true);
    readableProduct.setCategories(new ArrayList<>());
    readableProduct.setCreationDate("2020-03-01");
    readableProduct.setDateAvailable("2020-03-01");
    readableProduct.setDescription(new ProductDescription());
    readableProduct.setDiscounted(true);
    readableProduct.setFinalPrice("Final Price");
    readableProduct.setId(1L);
    readableProduct.setImage(image);
    readableProduct.setImages(new ArrayList<>());
    readableProduct.setManufacturer(manufacturer);
    readableProduct.setOptions(new ArrayList<>());
    readableProduct.setOriginalPrice("Original Price");
    readableProduct.setOwner(owner);
    readableProduct.setPreOrder(true);
    readableProduct.setPrice(new BigDecimal("2.3"));
    readableProduct.setProductIsFree(true);
    readableProduct.setProductPrice(productPrice);
    readableProduct.setProductShipeable(true);
    readableProduct.setProductSpecifications(productSpecifications);
    readableProduct.setProductVirtual(true);
    readableProduct.setProperties(new ArrayList<>());
    readableProduct.setQuantity(1);
    readableProduct.setQuantityOrderMaximum(1);
    readableProduct.setQuantityOrderMinimum(1);
    readableProduct.setRating(10.0d);
    readableProduct.setRatingCount(3);
    readableProduct.setRefSku("Ref Sku");
    readableProduct.setRentalDuration(1);
    readableProduct.setRentalPeriod(1);
    readableProduct.setSku("Sku");
    readableProduct.setSortOrder(1);
    readableProduct.setType(type);
    readableProduct.setVariants(new ArrayList<>());
    readableProduct.setVisible(true);
    when(productFacade.getProductBySeUrl(
            Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableProduct);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/product/name/{friendlyUrl}", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"productShipeable\":true,\"available\":true,\"visible\":true,\"sortOrder\":1,\"dateAvailable\":\"2020"
                        + "-03-01\",\"creationDate\":\"2020-03-01\",\"price\":2.3,\"quantity\":1,\"sku\":\"Sku\",\"preOrder\":true,\"productVirtual"
                        + "\":true,\"quantityOrderMaximum\":1,\"quantityOrderMinimum\":1,\"productIsFree\":true,\"productSpecifications"
                        + "\":{\"height\":2.3,\"weight\":2.3,\"length\":2.3,\"width\":2.3,\"model\":\"Model\",\"manufacturer\":\"Manufacturer\","
                        + "\"dimensionUnitOfMeasure\":\"cm\",\"weightUnitOfMeasure\":\"g\"},\"rating\":10.0,\"ratingCount\":3,\"refSku\":\"Ref"
                        + " Sku\",\"rentalDuration\":1,\"rentalPeriod\":1,\"description\":{\"id\":0,\"language\":null,\"name\":null,\"description"
                        + "\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title\":null},"
                        + "\"productPrice\":{\"id\":1,\"originalPrice\":\"Original Price\",\"finalPrice\":\"Final Price\",\"defaultPrice\":true"
                        + ",\"discounted\":true,\"description\":{\"id\":1,\"language\":\"en\",\"name\":\"Name\",\"description\":\"The characteristics"
                        + " of someone or something\",\"friendlyUrl\":\"https://example.org/example\",\"keyWords\":\"Key Words\",\"highlights"
                        + "\":\"Highlights\",\"metaDescription\":\"Meta Description\",\"title\":\"Dr\",\"priceAppender\":\"Price Appender\"}},"
                        + "\"finalPrice\":\"Final Price\",\"originalPrice\":\"Original Price\",\"discounted\":true,\"image\":{\"id\":1,\"imageName"
                        + "\":\"Image Name\",\"imageUrl\":\"https://example.org/example\",\"externalUrl\":\"https://example.org/example\","
                        + "\"videoUrl\":\"https://example.org/example\",\"imageType\":1,\"order\":1,\"defaultImage\":true},\"images\":[],"
                        + "\"manufacturer\":{\"id\":1,\"code\":\"Code\",\"order\":1,\"description\":{\"id\":0,\"language\":null,\"name\":null,"
                        + "\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title"
                        + "\":null}},\"attributes\":[],\"options\":[],\"variants\":[],\"properties\":[],\"categories\":[],\"type\":{\"id\":1,"
                        + "\"code\":\"Code\",\"visible\":true,\"allowAddToCart\":true,\"description\":{\"id\":0,\"language\":null,\"name\":null"
                        + ",\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title"
                        + "\":null}},\"canBePurchased\":true,\"owner\":{\"id\":1,\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"address\":{\"postalCode"
                        + "\":\"Postal Code\",\"countryCode\":\"GB\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"bilstateOther\":\"Bilstate"
                        + " Other\",\"company\":\"Company\",\"phone\":\"6625550144\",\"address\":\"42 Main St\",\"city\":\"Oxford\",\"stateProvince"
                        + "\":\"MD\",\"billingAddress\":true,\"latitude\":\"Latitude\",\"longitude\":\"Longitude\",\"zone\":\"Zone\",\"country\":"
                        + "\"GB\"},\"emailAddress\":\"42 Main St\"}}"));
  }

  /**
   * Test {@link ProductApiV2#getByfriendlyUrl(String, String, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"404","message":"An error occurred"}}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#getByfriendlyUrl(String, String, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProduct ProductApiV2.getByfriendlyUrl(String, String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testGetByfriendlyUrl_thenContentStringErrorCode404MessageAnErrorOccurred()
      throws Exception {
    // Arrange
    when(productFacade.getProductBySeUrl(
            Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/product/name/{friendlyUrl}", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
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
   * Test {@link ProductApiV2#list(String, String, Integer, Integer, MerchantStore, Language)} with
   * {@code lang}, {@code friendlyUrl}, {@code page}, {@code count}, {@code merchantStore}, {@code
   * language}.
   *
   * <p>Method under test: {@link ProductApiV2#list(String, String, Integer, Integer, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApiV2.list(String, String, Integer, Integer, MerchantStore, Language)"
  })
  public void testListWithLangFriendlyUrlPageCountMerchantStoreLanguage() throws Exception {
    // Arrange
    when(categoryFacade.getCategoryByFriendlyUrl(
            Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/api/v2/products/category/{friendlyUrl}", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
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
   * Test {@link ProductApiV2#list(String, String, Integer, Integer, MerchantStore, Language)} with
   * {@code lang}, {@code friendlyUrl}, {@code page}, {@code count}, {@code merchantStore}, {@code
   * language}.
   *
   * <p>Method under test: {@link ProductApiV2#list(String, String, Integer, Integer, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApiV2.list(String, String, Integer, Integer, MerchantStore, Language)"
  })
  public void testListWithLangFriendlyUrlPageCountMerchantStoreLanguage2() throws Exception {
    // Arrange
    when(categoryFacade.getCategoryByFriendlyUrl(
            Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new Exception());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/api/v2/products/category/{friendlyUrl}", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content().string("{\"errorCode\":\"500\",\"message\":null}"));
  }

  /**
   * Test {@link ProductApiV2#list(String, String, Integer, Integer, MerchantStore, Language)} with
   * {@code lang}, {@code friendlyUrl}, {@code page}, {@code count}, {@code merchantStore}, {@code
   * language}.
   *
   * <p>Method under test: {@link ProductApiV2#list(String, String, Integer, Integer, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApiV2.list(String, String, Integer, Integer, MerchantStore, Language)"
  })
  public void testListWithLangFriendlyUrlPageCountMerchantStoreLanguage3() throws Exception {
    // Arrange
    com.salesmanager.shop.model.catalog.category.Category parent =
        new com.salesmanager.shop.model.catalog.category.Category();
    parent.setCode("Code");
    parent.setId(1L);

    ReadableCategory readableCategory = new ReadableCategory();
    readableCategory.setChildren(new ArrayList<>());
    readableCategory.setCode("Code");
    readableCategory.setDepth(2);
    readableCategory.setDescription(new CategoryDescription());
    readableCategory.setFeatured(true);
    readableCategory.setId(1L);
    readableCategory.setLineage("Lineage");
    readableCategory.setParent(parent);
    readableCategory.setProductCount(3);
    readableCategory.setSortOrder(1);
    readableCategory.setStore("Store");
    readableCategory.setVisible(true);
    when(categoryFacade.getCategoryByFriendlyUrl(
            Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableCategory);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/api/v2/products/category/{friendlyUrl}", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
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
   * Test {@link ProductApiV2#list(String, String, Integer, Integer, MerchantStore, Language)} with
   * {@code lang}, {@code friendlyUrl}, {@code page}, {@code count}, {@code merchantStore}, {@code
   * language}.
   *
   * <p>Method under test: {@link ProductApiV2#list(String, String, Integer, Integer, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApiV2.list(String, String, Integer, Integer, MerchantStore, Language)"
  })
  public void testListWithLangFriendlyUrlPageCountMerchantStoreLanguage4() throws Exception {
    // Arrange
    com.salesmanager.shop.model.catalog.category.Category parent =
        new com.salesmanager.shop.model.catalog.category.Category();
    parent.setCode("Code");
    parent.setId(1L);

    ReadableCategory readableCategory = new ReadableCategory();
    readableCategory.setChildren(new ArrayList<>());
    readableCategory.setCode("Code");
    readableCategory.setDepth(2);
    readableCategory.setDescription(new CategoryDescription());
    readableCategory.setFeatured(true);
    readableCategory.setId(1L);
    readableCategory.setLineage("Lineage");
    readableCategory.setParent(parent);
    readableCategory.setProductCount(3);
    readableCategory.setSortOrder(1);
    readableCategory.setStore("Store");
    readableCategory.setVisible(true);
    when(categoryFacade.getCategoryByFriendlyUrl(
            Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableCategory);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenThrow(new Exception());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/api/v2/products/category/{friendlyUrl}", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content().string("{\"errorCode\":\"500\",\"message\":null}"));
  }

  /**
   * Test {@link ProductApiV2#list(String, String, Integer, Integer, MerchantStore, Language)} with
   * {@code lang}, {@code friendlyUrl}, {@code page}, {@code count}, {@code merchantStore}, {@code
   * language}.
   *
   * <ul>
   *   <li>Given {@link CategoryFacade}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#list(String, String, Integer, Integer, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApiV2.list(String, String, Integer, Integer, MerchantStore, Language)"
  })
  public void testListWithLangFriendlyUrlPageCountMerchantStoreLanguage_givenCategoryFacade()
      throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/api/v2/products/category/{friendlyUrl}", "https://example.org/example");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound());
  }

  /**
   * Test {@link ProductApiV2#list(String, String, Integer, Integer, MerchantStore, Language)} with
   * {@code lang}, {@code friendlyUrl}, {@code page}, {@code count}, {@code merchantStore}, {@code
   * language}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#list(String, String, Integer, Integer, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApiV2.list(String, String, Integer, Integer, MerchantStore, Language)"
  })
  public void testListWithLangFriendlyUrlPageCountMerchantStoreLanguage_thenStatusIsOk()
      throws Exception {
    // Arrange
    com.salesmanager.shop.model.catalog.category.Category parent =
        new com.salesmanager.shop.model.catalog.category.Category();
    parent.setCode("Code");
    parent.setId(1L);

    ReadableCategory readableCategory = new ReadableCategory();
    readableCategory.setChildren(new ArrayList<>());
    readableCategory.setCode("Code");
    readableCategory.setDepth(2);
    readableCategory.setDescription(new CategoryDescription());
    readableCategory.setFeatured(true);
    readableCategory.setId(1L);
    readableCategory.setLineage("Lineage");
    readableCategory.setParent(parent);
    readableCategory.setProductCount(3);
    readableCategory.setSortOrder(1);
    readableCategory.setStore("Store");
    readableCategory.setVisible(true);
    when(categoryFacade.getCategoryByFriendlyUrl(
            Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableCategory);

    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/api/v2/products/category/{friendlyUrl}", "Uri Vars", "Uri Vars");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApiV2#list(String, ProductCriteria, Integer, MerchantStore, Language)} with
   * {@code lang}, {@code searchCriterias}, {@code count}, {@code merchantStore}, {@code language}.
   *
   * <p>Method under test: {@link ProductApiV2#list(String, ProductCriteria, Integer, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApiV2.list(String, ProductCriteria, Integer, MerchantStore, Language)"
  })
  public void testListWithLangSearchCriteriasCountMerchantStoreLanguage() throws Exception {
    // Arrange
    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/products")
            .param("sku", "https://example.org/example")
            .param("name", " ");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApiV2#list(String, ProductCriteria, Integer, MerchantStore, Language)} with
   * {@code lang}, {@code searchCriterias}, {@code count}, {@code merchantStore}, {@code language}.
   *
   * <p>Method under test: {@link ProductApiV2#list(String, ProductCriteria, Integer, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApiV2.list(String, ProductCriteria, Integer, MerchantStore, Language)"
  })
  public void testListWithLangSearchCriteriasCountMerchantStoreLanguage2() throws Exception {
    // Arrange
    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/products")
            .param("sku", " ")
            .param("name", "https://example.org/example");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApiV2#list(String, ProductCriteria, Integer, MerchantStore, Language)} with
   * {@code lang}, {@code searchCriterias}, {@code count}, {@code merchantStore}, {@code language}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#list(String, ProductCriteria, Integer, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApiV2.list(String, ProductCriteria, Integer, MerchantStore, Language)"
  })
  public void testListWithLangSearchCriteriasCountMerchantStoreLanguage_thenStatusFourHundred()
      throws Exception {
    // Arrange
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/products").param("sku", " ").param("name", " ");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(400))
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content().string("{\"errorCode\":\"500\",\"message\":null}"));
  }

  /**
   * Test {@link ProductApiV2#list(String, ProductCriteria, Integer, MerchantStore, Language)} with
   * {@code lang}, {@code searchCriterias}, {@code count}, {@code merchantStore}, {@code language}.
   *
   * <ul>
   *   <li>When {@code Code}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#list(String, ProductCriteria, Integer, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApiV2.list(String, ProductCriteria, Integer, MerchantStore, Language)"
  })
  public void testListWithLangSearchCriteriasCountMerchantStoreLanguage_whenCode()
      throws Exception {
    // Arrange
    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/products")
            .param("sku", " ")
            .param("name", " ")
            .param("code", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApiV2#list(String, ProductCriteria, Integer, MerchantStore, Language)} with
   * {@code lang}, {@code searchCriterias}, {@code count}, {@code merchantStore}, {@code language}.
   *
   * <ul>
   *   <li>When empty string.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#list(String, ProductCriteria, Integer, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApiV2.list(String, ProductCriteria, Integer, MerchantStore, Language)"
  })
  public void testListWithLangSearchCriteriasCountMerchantStoreLanguage_whenEmptyString()
      throws Exception {
    // Arrange
    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/products").param("sku", "").param("name", " ");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApiV2#list(String, ProductCriteria, Integer, MerchantStore, Language)} with
   * {@code lang}, {@code searchCriterias}, {@code count}, {@code merchantStore}, {@code language}.
   *
   * <ul>
   *   <li>When {@link MockHttpServletRequestBuilder#param(String, String[])} {@code sku} is space.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#list(String, ProductCriteria, Integer, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApiV2.list(String, ProductCriteria, Integer, MerchantStore, Language)"
  })
  public void testListWithLangSearchCriteriasCountMerchantStoreLanguage_whenParamSkuIsSpace()
      throws Exception {
    // Arrange
    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/products").param("sku", " ").param("name", " ");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApiV2#update(String, LightPersistableProduct, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductCommonFacade} {@link ProductCommonFacade#update(String,
   *       LightPersistableProduct, MerchantStore, Language)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#update(String, LightPersistableProduct,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApiV2.update(String, LightPersistableProduct, MerchantStore, Language)"
  })
  public void testUpdate_givenProductCommonFacadeUpdateDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(productCommonFacade)
        .update(
            Mockito.<String>any(),
            Mockito.<LightPersistableProduct>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    LightPersistableProduct lightPersistableProduct = new LightPersistableProduct();
    lightPersistableProduct.setAvailable(true);
    lightPersistableProduct.setPrice("Price");
    lightPersistableProduct.setProductShipeable(true);
    lightPersistableProduct.setQuantity(1);
    String content = new ObjectMapper().writeValueAsString(lightPersistableProduct);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v2/private/product/{sku}", "Sku")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk());
  }

  /**
   * Test {@link ProductApiV2#update(String, LightPersistableProduct, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#update(String, LightPersistableProduct,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApiV2.update(String, LightPersistableProduct, MerchantStore, Language)"
  })
  public void testUpdate_thenStatusIsNotFound() throws Exception {
    // Arrange
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(productCommonFacade)
        .update(
            Mockito.<String>any(),
            Mockito.<LightPersistableProduct>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any());

    LightPersistableProduct lightPersistableProduct = new LightPersistableProduct();
    lightPersistableProduct.setAvailable(true);
    lightPersistableProduct.setPrice("Price");
    lightPersistableProduct.setProductShipeable(true);
    lightPersistableProduct.setQuantity(1);
    String content = new ObjectMapper().writeValueAsString(lightPersistableProduct);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v2/private/product/{sku}", "Sku")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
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
   * Test {@link ProductApiV2#get(String, String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ReadableImage} (default constructor) DefaultImage is {@code true}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#get(String, String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableProduct ProductApiV2.get(String, String, MerchantStore, Language)"})
  public void testGet_givenReadableImageDefaultImageIsTrue_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableImage image = new ReadableImage();
    image.setDefaultImage(true);
    image.setExternalUrl("https://example.org/example");
    image.setId(1L);
    image.setImageName("Image Name");
    image.setImageType(1);
    image.setImageUrl("https://example.org/example");
    image.setOrder(1);
    image.setVideoUrl("https://example.org/example");

    ReadableManufacturer manufacturer = new ReadableManufacturer();
    manufacturer.setCode("Code");
    manufacturer.setDescription(new ManufacturerDescription());
    manufacturer.setId(1L);
    manufacturer.setOrder(1);

    Address address = new Address();
    address.setAddress("42 Main St");
    address.setBillingAddress(true);
    address.setBilstateOther("Bilstate Other");
    address.setCity("Oxford");
    address.setCompany("Company");
    address.setCountry("GB");
    address.setCountryCode("GB");
    address.setFirstName("Jane");
    address.setLastName("Doe");
    address.setLatitude("Latitude");
    address.setLongitude("Longitude");
    address.setPhone("6625550144");
    address.setPostalCode("Postal Code");
    address.setStateProvince("MD");
    address.setZone("Zone");

    RentalOwner owner = new RentalOwner();
    owner.setAddress(address);
    owner.setEmailAddress("42 Main St");
    owner.setFirstName("Jane");
    owner.setId(1L);
    owner.setLastName("Doe");

    ProductPriceDescription description = new ProductPriceDescription();
    description.setDescription("The characteristics of someone or something");
    description.setFriendlyUrl("https://example.org/example");
    description.setHighlights("Highlights");
    description.setId(1L);
    description.setKeyWords("Key Words");
    description.setLanguage("en");
    description.setMetaDescription("Meta Description");
    description.setName("Name");
    description.setPriceAppender("Price Appender");
    description.setTitle("Dr");

    ReadableProductPrice productPrice = new ReadableProductPrice();
    productPrice.setDefaultPrice(true);
    productPrice.setDescription(description);
    productPrice.setDiscounted(true);
    productPrice.setFinalPrice("Final Price");
    productPrice.setId(1L);
    productPrice.setOriginalPrice("Original Price");

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    ReadableProductType type = new ReadableProductType();
    type.setAllowAddToCart(true);
    type.setCode("Code");
    type.setDescription(new ProductTypeDescription());
    type.setId(1L);
    type.setVisible(true);

    ReadableProduct readableProduct = new ReadableProduct();
    readableProduct.setAttributes(new ArrayList<>());
    readableProduct.setAvailable(true);
    readableProduct.setCanBePurchased(true);
    readableProduct.setCategories(new ArrayList<>());
    readableProduct.setCreationDate("2020-03-01");
    readableProduct.setDateAvailable("2020-03-01");
    readableProduct.setDescription(new ProductDescription());
    readableProduct.setDiscounted(true);
    readableProduct.setFinalPrice("Final Price");
    readableProduct.setId(1L);
    readableProduct.setImage(image);
    readableProduct.setImages(new ArrayList<>());
    readableProduct.setManufacturer(manufacturer);
    readableProduct.setOptions(new ArrayList<>());
    readableProduct.setOriginalPrice("Original Price");
    readableProduct.setOwner(owner);
    readableProduct.setPreOrder(true);
    readableProduct.setPrice(new BigDecimal("2.3"));
    readableProduct.setProductIsFree(true);
    readableProduct.setProductPrice(productPrice);
    readableProduct.setProductShipeable(true);
    readableProduct.setProductSpecifications(productSpecifications);
    readableProduct.setProductVirtual(true);
    readableProduct.setProperties(new ArrayList<>());
    readableProduct.setQuantity(1);
    readableProduct.setQuantityOrderMaximum(1);
    readableProduct.setQuantityOrderMinimum(1);
    readableProduct.setRating(10.0d);
    readableProduct.setRatingCount(3);
    readableProduct.setRefSku("Ref Sku");
    readableProduct.setRentalDuration(1);
    readableProduct.setRentalPeriod(1);
    readableProduct.setSku("Sku");
    readableProduct.setSortOrder(1);
    readableProduct.setType(type);
    readableProduct.setVariants(new ArrayList<>());
    readableProduct.setVisible(true);
    when(productFacade.getProductByCode(
            Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableProduct);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/product/{sku}", "Sku");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"id\":1,\"productShipeable\":true,\"available\":true,\"visible\":true,\"sortOrder\":1,\"dateAvailable\":\"2020"
                        + "-03-01\",\"creationDate\":\"2020-03-01\",\"price\":2.3,\"quantity\":1,\"sku\":\"Sku\",\"preOrder\":true,\"productVirtual"
                        + "\":true,\"quantityOrderMaximum\":1,\"quantityOrderMinimum\":1,\"productIsFree\":true,\"productSpecifications"
                        + "\":{\"height\":2.3,\"weight\":2.3,\"length\":2.3,\"width\":2.3,\"model\":\"Model\",\"manufacturer\":\"Manufacturer\","
                        + "\"dimensionUnitOfMeasure\":\"cm\",\"weightUnitOfMeasure\":\"g\"},\"rating\":10.0,\"ratingCount\":3,\"refSku\":\"Ref"
                        + " Sku\",\"rentalDuration\":1,\"rentalPeriod\":1,\"description\":{\"id\":0,\"language\":null,\"name\":null,\"description"
                        + "\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title\":null},"
                        + "\"productPrice\":{\"id\":1,\"originalPrice\":\"Original Price\",\"finalPrice\":\"Final Price\",\"defaultPrice\":true"
                        + ",\"discounted\":true,\"description\":{\"id\":1,\"language\":\"en\",\"name\":\"Name\",\"description\":\"The characteristics"
                        + " of someone or something\",\"friendlyUrl\":\"https://example.org/example\",\"keyWords\":\"Key Words\",\"highlights"
                        + "\":\"Highlights\",\"metaDescription\":\"Meta Description\",\"title\":\"Dr\",\"priceAppender\":\"Price Appender\"}},"
                        + "\"finalPrice\":\"Final Price\",\"originalPrice\":\"Original Price\",\"discounted\":true,\"image\":{\"id\":1,\"imageName"
                        + "\":\"Image Name\",\"imageUrl\":\"https://example.org/example\",\"externalUrl\":\"https://example.org/example\","
                        + "\"videoUrl\":\"https://example.org/example\",\"imageType\":1,\"order\":1,\"defaultImage\":true},\"images\":[],"
                        + "\"manufacturer\":{\"id\":1,\"code\":\"Code\",\"order\":1,\"description\":{\"id\":0,\"language\":null,\"name\":null,"
                        + "\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title"
                        + "\":null}},\"attributes\":[],\"options\":[],\"variants\":[],\"properties\":[],\"categories\":[],\"type\":{\"id\":1,"
                        + "\"code\":\"Code\",\"visible\":true,\"allowAddToCart\":true,\"description\":{\"id\":0,\"language\":null,\"name\":null"
                        + ",\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title"
                        + "\":null}},\"canBePurchased\":true,\"owner\":{\"id\":1,\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"address\":{\"postalCode"
                        + "\":\"Postal Code\",\"countryCode\":\"GB\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"bilstateOther\":\"Bilstate"
                        + " Other\",\"company\":\"Company\",\"phone\":\"6625550144\",\"address\":\"42 Main St\",\"city\":\"Oxford\",\"stateProvince"
                        + "\":\"MD\",\"billingAddress\":true,\"latitude\":\"Latitude\",\"longitude\":\"Longitude\",\"zone\":\"Zone\",\"country\":"
                        + "\"GB\"},\"emailAddress\":\"42 Main St\"}}"));
  }

  /**
   * Test {@link ProductApiV2#get(String, String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApiV2#get(String, String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableProduct ProductApiV2.get(String, String, MerchantStore, Language)"})
  public void testGet_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(productFacade.getProductByCode(
            Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v2/product/{sku}", "Sku");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApiV2)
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
