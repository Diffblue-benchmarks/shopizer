package com.salesmanager.shop.model.catalog.product.product.definition;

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
import com.salesmanager.shop.model.catalog.product.ProductDescription;
import com.salesmanager.shop.model.catalog.product.attribute.PersistableProductAttribute;
import com.salesmanager.shop.model.catalog.product.inventory.ReadableInventory;
import com.salesmanager.shop.model.catalog.product.type.ProductTypeDescription;
import com.salesmanager.shop.model.catalog.product.type.ReadableProductType;
import com.salesmanager.shop.model.content.ReadableImage;
import com.salesmanager.shop.model.entity.ReadableAudit;
import com.salesmanager.shop.model.references.MeasureUnit;
import com.salesmanager.shop.model.references.ReadableAddress;
import com.salesmanager.shop.model.references.WeightUnit;
import com.salesmanager.shop.model.store.ReadableMerchantStore;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductDefinitionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductDefinition}
   *   <li>{@link ReadableProductDefinition#setCategories(List)}
   *   <li>{@link ReadableProductDefinition#setDescription(ProductDescription)}
   *   <li>{@link ReadableProductDefinition#setImages(List)}
   *   <li>{@link ReadableProductDefinition#setInventory(ReadableInventory)}
   *   <li>{@link ReadableProductDefinition#setManufacturer(ReadableManufacturer)}
   *   <li>{@link ReadableProductDefinition#setProperties(List)}
   *   <li>{@link ReadableProductDefinition#setType(ReadableProductType)}
   *   <li>{@link ReadableProductDefinition#getCategories()}
   *   <li>{@link ReadableProductDefinition#getDescription()}
   *   <li>{@link ReadableProductDefinition#getImages()}
   *   <li>{@link ReadableProductDefinition#getInventory()}
   *   <li>{@link ReadableProductDefinition#getManufacturer()}
   *   <li>{@link ReadableProductDefinition#getProperties()}
   *   <li>{@link ReadableProductDefinition#getType()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductDefinition.<init>()",
    "List ReadableProductDefinition.getCategories()",
    "ProductDescription ReadableProductDefinition.getDescription()",
    "List ReadableProductDefinition.getImages()",
    "ReadableInventory ReadableProductDefinition.getInventory()",
    "ReadableManufacturer ReadableProductDefinition.getManufacturer()",
    "List ReadableProductDefinition.getProperties()",
    "ReadableProductType ReadableProductDefinition.getType()",
    "void ReadableProductDefinition.setCategories(List)",
    "void ReadableProductDefinition.setDescription(ProductDescription)",
    "void ReadableProductDefinition.setImages(List)",
    "void ReadableProductDefinition.setInventory(ReadableInventory)",
    "void ReadableProductDefinition.setManufacturer(ReadableManufacturer)",
    "void ReadableProductDefinition.setProperties(List)",
    "void ReadableProductDefinition.setType(ReadableProductType)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductDefinition actualReadableProductDefinition = new ReadableProductDefinition();
    ArrayList<ReadableCategory> categories = new ArrayList<>();
    actualReadableProductDefinition.setCategories(categories);
    ProductDescription description = new ProductDescription();
    actualReadableProductDefinition.setDescription(description);
    ArrayList<com.salesmanager.shop.model.catalog.product.ReadableImage> images = new ArrayList<>();
    actualReadableProductDefinition.setImages(images);
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");
    ReadableImage logo2 = new ReadableImage();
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
    actualReadableProductDefinition.setInventory(inventory);
    ReadableManufacturer manufacturer = new ReadableManufacturer();
    manufacturer.setCode("Code");
    manufacturer.setDescription(new ManufacturerDescription());
    manufacturer.setId(1L);
    manufacturer.setOrder(1);
    actualReadableProductDefinition.setManufacturer(manufacturer);
    ArrayList<PersistableProductAttribute> properties = new ArrayList<>();
    actualReadableProductDefinition.setProperties(properties);
    ReadableProductType type = new ReadableProductType();
    type.setAllowAddToCart(true);
    type.setCode("Code");
    type.setDescription(new ProductTypeDescription());
    type.setId(1L);
    type.setVisible(true);
    actualReadableProductDefinition.setType(type);
    List<ReadableCategory> actualCategories = actualReadableProductDefinition.getCategories();
    ProductDescription actualDescription = actualReadableProductDefinition.getDescription();
    List<com.salesmanager.shop.model.catalog.product.ReadableImage> actualImages =
        actualReadableProductDefinition.getImages();
    ReadableInventory actualInventory = actualReadableProductDefinition.getInventory();
    ReadableManufacturer actualManufacturer = actualReadableProductDefinition.getManufacturer();
    List<PersistableProductAttribute> actualProperties =
        actualReadableProductDefinition.getProperties();
    ReadableProductType actualType = actualReadableProductDefinition.getType();

    // Assert
    assertNull(actualReadableProductDefinition.getProductSpecifications());
    assertNull(actualReadableProductDefinition.getDateAvailable());
    assertNull(actualReadableProductDefinition.getIdentifier());
    assertNull(actualReadableProductDefinition.getSku());
    assertEquals(0, actualReadableProductDefinition.getSortOrder());
    assertEquals(0L, actualReadableProductDefinition.getId().longValue());
    assertFalse(actualReadableProductDefinition.isVirtual());
    assertTrue(actualReadableProductDefinition.isCanBePurchased());
    assertTrue(actualReadableProductDefinition.isShipeable());
    assertTrue(actualReadableProductDefinition.isVisible());
    assertTrue(actualCategories.isEmpty());
    assertTrue(actualImages.isEmpty());
    assertTrue(actualProperties.isEmpty());
    assertSame(manufacturer, actualManufacturer);
    assertSame(description, actualDescription);
    assertSame(inventory, actualInventory);
    assertSame(type, actualType);
    assertSame(categories, actualCategories);
    assertSame(images, actualImages);
    assertSame(properties, actualProperties);
  }
}
