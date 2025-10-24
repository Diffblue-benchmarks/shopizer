package com.salesmanager.shop.model.order;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.manufacturer.ManufacturerDescription;
import com.salesmanager.shop.model.catalog.manufacturer.ReadableManufacturer;
import com.salesmanager.shop.model.catalog.product.ProductDescription;
import com.salesmanager.shop.model.catalog.product.ProductPriceDescription;
import com.salesmanager.shop.model.catalog.product.ReadableImage;
import com.salesmanager.shop.model.catalog.product.ReadableProduct;
import com.salesmanager.shop.model.catalog.product.ReadableProductPrice;
import com.salesmanager.shop.model.catalog.product.RentalOwner;
import com.salesmanager.shop.model.catalog.product.product.ProductSpecification;
import com.salesmanager.shop.model.catalog.product.type.ProductTypeDescription;
import com.salesmanager.shop.model.catalog.product.type.ReadableProductType;
import com.salesmanager.shop.model.customer.address.Address;
import com.salesmanager.shop.model.references.DimensionUnitOfMeasure;
import com.salesmanager.shop.model.references.WeightUnitOfMeasure;
import java.math.BigDecimal;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderProductEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OrderProductEntity}
   *   <li>{@link OrderProductEntity#setOrderedQuantity(int)}
   *   <li>{@link OrderProductEntity#setProduct(ReadableProduct)}
   *   <li>{@link OrderProductEntity#getOrderedQuantity()}
   *   <li>{@link OrderProductEntity#getProduct()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderProductEntity.<init>()",
    "int OrderProductEntity.getOrderedQuantity()",
    "ReadableProduct OrderProductEntity.getProduct()",
    "void OrderProductEntity.setOrderedQuantity(int)",
    "void OrderProductEntity.setProduct(ReadableProduct)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OrderProductEntity actualOrderProductEntity = new OrderProductEntity();
    actualOrderProductEntity.setOrderedQuantity(1);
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
    ReadableProduct product = new ReadableProduct();
    product.setAttributes(new ArrayList<>());
    product.setAvailable(true);
    product.setCanBePurchased(true);
    product.setCategories(new ArrayList<>());
    product.setCreationDate("2020-03-01");
    product.setDateAvailable("2020-03-01");
    product.setDescription(new ProductDescription());
    product.setDiscounted(true);
    product.setFinalPrice("Final Price");
    product.setId(1L);
    product.setImage(image);
    product.setImages(new ArrayList<>());
    product.setManufacturer(manufacturer);
    product.setOptions(new ArrayList<>());
    product.setOriginalPrice("Original Price");
    product.setOwner(owner);
    product.setPreOrder(true);
    product.setPrice(new BigDecimal("2.3"));
    product.setProductIsFree(true);
    product.setProductPrice(productPrice);
    product.setProductShipeable(true);
    product.setProductSpecifications(productSpecifications);
    product.setProductVirtual(true);
    product.setProperties(new ArrayList<>());
    product.setQuantity(1);
    product.setQuantityOrderMaximum(1);
    product.setQuantityOrderMinimum(1);
    product.setRating(10.0d);
    product.setRatingCount(3);
    product.setRefSku("Ref Sku");
    product.setRentalDuration(1);
    product.setRentalPeriod(1);
    product.setSku("Sku");
    product.setSortOrder(1);
    product.setType(type);
    product.setVariants(new ArrayList<>());
    product.setVisible(true);
    actualOrderProductEntity.setProduct(product);
    int actualOrderedQuantity = actualOrderProductEntity.getOrderedQuantity();
    ReadableProduct actualProduct = actualOrderProductEntity.getProduct();

    // Assert
    assertNull(actualOrderProductEntity.getSku());
    assertEquals(0L, actualOrderProductEntity.getId().longValue());
    assertEquals(1, actualOrderedQuantity);
    assertSame(product, actualProduct);
  }
}
