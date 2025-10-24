package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.category.ReadableCategory;
import com.salesmanager.shop.model.catalog.manufacturer.ManufacturerDescription;
import com.salesmanager.shop.model.catalog.manufacturer.ReadableManufacturer;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductAttribute;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOption;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductProperty;
import com.salesmanager.shop.model.catalog.product.product.variant.ReadableProductVariant;
import com.salesmanager.shop.model.catalog.product.type.ProductTypeDescription;
import com.salesmanager.shop.model.catalog.product.type.ReadableProductType;
import com.salesmanager.shop.model.customer.address.Address;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProduct}
   *   <li>{@link ReadableProduct#setAttributes(List)}
   *   <li>{@link ReadableProduct#setCanBePurchased(boolean)}
   *   <li>{@link ReadableProduct#setCategories(List)}
   *   <li>{@link ReadableProduct#setDescription(ProductDescription)}
   *   <li>{@link ReadableProduct#setDiscounted(boolean)}
   *   <li>{@link ReadableProduct#setFinalPrice(String)}
   *   <li>{@link ReadableProduct#setImage(ReadableImage)}
   *   <li>{@link ReadableProduct#setImages(List)}
   *   <li>{@link ReadableProduct#setManufacturer(ReadableManufacturer)}
   *   <li>{@link ReadableProduct#setOptions(List)}
   *   <li>{@link ReadableProduct#setOriginalPrice(String)}
   *   <li>{@link ReadableProduct#setOwner(RentalOwner)}
   *   <li>{@link ReadableProduct#setProductPrice(ReadableProductPrice)}
   *   <li>{@link ReadableProduct#setProperties(List)}
   *   <li>{@link ReadableProduct#setType(ReadableProductType)}
   *   <li>{@link ReadableProduct#setVariants(List)}
   *   <li>{@link ReadableProduct#getAttributes()}
   *   <li>{@link ReadableProduct#getCategories()}
   *   <li>{@link ReadableProduct#getDescription()}
   *   <li>{@link ReadableProduct#getFinalPrice()}
   *   <li>{@link ReadableProduct#getImage()}
   *   <li>{@link ReadableProduct#getImages()}
   *   <li>{@link ReadableProduct#getManufacturer()}
   *   <li>{@link ReadableProduct#getOptions()}
   *   <li>{@link ReadableProduct#getOriginalPrice()}
   *   <li>{@link ReadableProduct#getOwner()}
   *   <li>{@link ReadableProduct#getProductPrice()}
   *   <li>{@link ReadableProduct#getProperties()}
   *   <li>{@link ReadableProduct#getType()}
   *   <li>{@link ReadableProduct#getVariants()}
   *   <li>{@link ReadableProduct#isCanBePurchased()}
   *   <li>{@link ReadableProduct#isDiscounted()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProduct.<init>()",
    "List ReadableProduct.getAttributes()",
    "List ReadableProduct.getCategories()",
    "ProductDescription ReadableProduct.getDescription()",
    "String ReadableProduct.getFinalPrice()",
    "ReadableImage ReadableProduct.getImage()",
    "List ReadableProduct.getImages()",
    "ReadableManufacturer ReadableProduct.getManufacturer()",
    "List ReadableProduct.getOptions()",
    "String ReadableProduct.getOriginalPrice()",
    "RentalOwner ReadableProduct.getOwner()",
    "ReadableProductPrice ReadableProduct.getProductPrice()",
    "List ReadableProduct.getProperties()",
    "ReadableProductType ReadableProduct.getType()",
    "List ReadableProduct.getVariants()",
    "boolean ReadableProduct.isCanBePurchased()",
    "boolean ReadableProduct.isDiscounted()",
    "void ReadableProduct.setAttributes(List)",
    "void ReadableProduct.setCanBePurchased(boolean)",
    "void ReadableProduct.setCategories(List)",
    "void ReadableProduct.setDescription(ProductDescription)",
    "void ReadableProduct.setDiscounted(boolean)",
    "void ReadableProduct.setFinalPrice(String)",
    "void ReadableProduct.setImage(ReadableImage)",
    "void ReadableProduct.setImages(List)",
    "void ReadableProduct.setManufacturer(ReadableManufacturer)",
    "void ReadableProduct.setOptions(List)",
    "void ReadableProduct.setOriginalPrice(String)",
    "void ReadableProduct.setOwner(RentalOwner)",
    "void ReadableProduct.setProductPrice(ReadableProductPrice)",
    "void ReadableProduct.setProperties(List)",
    "void ReadableProduct.setType(ReadableProductType)",
    "void ReadableProduct.setVariants(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProduct actualReadableProduct = new ReadableProduct();
    ArrayList<ReadableProductAttribute> attributes = new ArrayList<>();
    actualReadableProduct.setAttributes(attributes);
    actualReadableProduct.setCanBePurchased(true);
    ArrayList<ReadableCategory> categories = new ArrayList<>();
    actualReadableProduct.setCategories(categories);
    ProductDescription description = new ProductDescription();
    actualReadableProduct.setDescription(description);
    actualReadableProduct.setDiscounted(true);
    actualReadableProduct.setFinalPrice("Final Price");
    ReadableImage image = new ReadableImage();
    image.setDefaultImage(true);
    image.setExternalUrl("https://example.org/example");
    image.setId(1L);
    image.setImageName("Image Name");
    image.setImageType(1);
    image.setImageUrl("https://example.org/example");
    image.setOrder(1);
    image.setVideoUrl("https://example.org/example");
    actualReadableProduct.setImage(image);
    ArrayList<ReadableImage> images = new ArrayList<>();
    actualReadableProduct.setImages(images);
    ReadableManufacturer manufacturer = new ReadableManufacturer();
    manufacturer.setCode("Code");
    manufacturer.setDescription(new ManufacturerDescription());
    manufacturer.setId(1L);
    manufacturer.setOrder(1);
    actualReadableProduct.setManufacturer(manufacturer);
    ArrayList<ReadableProductOption> options = new ArrayList<>();
    actualReadableProduct.setOptions(options);
    actualReadableProduct.setOriginalPrice("Original Price");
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
    actualReadableProduct.setOwner(owner);
    ProductPriceDescription description2 = new ProductPriceDescription();
    description2.setDescription("The characteristics of someone or something");
    description2.setFriendlyUrl("https://example.org/example");
    description2.setHighlights("Highlights");
    description2.setId(1L);
    description2.setKeyWords("Key Words");
    description2.setLanguage("en");
    description2.setMetaDescription("Meta Description");
    description2.setName("Name");
    description2.setPriceAppender("Price Appender");
    description2.setTitle("Dr");
    ReadableProductPrice productPrice = new ReadableProductPrice();
    productPrice.setDefaultPrice(true);
    productPrice.setDescription(description2);
    productPrice.setDiscounted(true);
    productPrice.setFinalPrice("Final Price");
    productPrice.setId(1L);
    productPrice.setOriginalPrice("Original Price");
    actualReadableProduct.setProductPrice(productPrice);
    ArrayList<ReadableProductProperty> properties = new ArrayList<>();
    actualReadableProduct.setProperties(properties);
    ReadableProductType type = new ReadableProductType();
    type.setAllowAddToCart(true);
    type.setCode("Code");
    type.setDescription(new ProductTypeDescription());
    type.setId(1L);
    type.setVisible(true);
    actualReadableProduct.setType(type);
    ArrayList<ReadableProductVariant> variants = new ArrayList<>();
    actualReadableProduct.setVariants(variants);
    List<ReadableProductAttribute> actualAttributes = actualReadableProduct.getAttributes();
    List<ReadableCategory> actualCategories = actualReadableProduct.getCategories();
    ProductDescription actualDescription = actualReadableProduct.getDescription();
    String actualFinalPrice = actualReadableProduct.getFinalPrice();
    ReadableImage actualImage = actualReadableProduct.getImage();
    List<ReadableImage> actualImages = actualReadableProduct.getImages();
    ReadableManufacturer actualManufacturer = actualReadableProduct.getManufacturer();
    List<ReadableProductOption> actualOptions = actualReadableProduct.getOptions();
    String actualOriginalPrice = actualReadableProduct.getOriginalPrice();
    RentalOwner actualOwner = actualReadableProduct.getOwner();
    ReadableProductPrice actualProductPrice = actualReadableProduct.getProductPrice();
    List<ReadableProductProperty> actualProperties = actualReadableProduct.getProperties();
    ReadableProductType actualType = actualReadableProduct.getType();
    List<ReadableProductVariant> actualVariants = actualReadableProduct.getVariants();
    boolean actualIsCanBePurchasedResult = actualReadableProduct.isCanBePurchased();
    boolean actualIsDiscountedResult = actualReadableProduct.isDiscounted();

    // Assert
    assertEquals("Final Price", actualFinalPrice);
    assertEquals("Original Price", actualOriginalPrice);
    assertNull(actualReadableProduct.getProductSpecifications());
    assertNull(actualReadableProduct.getCreationDate());
    assertNull(actualReadableProduct.getDateAvailable());
    assertNull(actualReadableProduct.getRefSku());
    assertNull(actualReadableProduct.getSku());
    assertNull(actualReadableProduct.getPrice());
    assertEquals(-1, actualReadableProduct.getQuantityOrderMaximum());
    assertEquals(0, actualReadableProduct.getQuantity());
    assertEquals(0, actualReadableProduct.getRatingCount());
    assertEquals(0, actualReadableProduct.getRentalDuration());
    assertEquals(0, actualReadableProduct.getRentalPeriod());
    assertEquals(0, actualReadableProduct.getSortOrder());
    assertEquals(0.0d, actualReadableProduct.getRating().doubleValue(), 0.0);
    assertEquals(0L, actualReadableProduct.getId().longValue());
    assertEquals(1, actualReadableProduct.getQuantityOrderMinimum());
    assertFalse(actualReadableProduct.isAvailable());
    assertFalse(actualReadableProduct.isProductShipeable());
    assertFalse(actualReadableProduct.isPreOrder());
    assertFalse(actualReadableProduct.isProductIsFree());
    assertFalse(actualReadableProduct.isProductVirtual());
    assertTrue(actualReadableProduct.isVisible());
    assertTrue(actualIsCanBePurchasedResult);
    assertTrue(actualIsDiscountedResult);
    assertTrue(actualAttributes.isEmpty());
    assertTrue(actualCategories.isEmpty());
    assertTrue(actualImages.isEmpty());
    assertTrue(actualOptions.isEmpty());
    assertTrue(actualProperties.isEmpty());
    assertTrue(actualVariants.isEmpty());
    assertSame(manufacturer, actualManufacturer);
    assertSame(description, actualDescription);
    assertSame(image, actualImage);
    assertSame(productPrice, actualProductPrice);
    assertSame(owner, actualOwner);
    assertSame(type, actualType);
    assertSame(attributes, actualAttributes);
    assertSame(categories, actualCategories);
    assertSame(images, actualImages);
    assertSame(options, actualOptions);
    assertSame(properties, actualProperties);
    assertSame(variants, actualVariants);
  }
}
