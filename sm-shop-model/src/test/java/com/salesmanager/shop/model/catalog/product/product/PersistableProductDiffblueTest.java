package com.salesmanager.shop.model.catalog.product.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.category.Category;
import com.salesmanager.shop.model.catalog.product.PersistableImage;
import com.salesmanager.shop.model.catalog.product.PersistableProductPrice;
import com.salesmanager.shop.model.catalog.product.ProductDescription;
import com.salesmanager.shop.model.catalog.product.attribute.PersistableProductAttribute;
import com.salesmanager.shop.model.catalog.product.product.variant.PersistableProductVariant;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

public class PersistableProductDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProduct}
   *   <li>{@link PersistableProduct#setAttributes(List)}
   *   <li>{@link PersistableProduct#setCategories(List)}
   *   <li>{@link PersistableProduct#setDescriptions(List)}
   *   <li>{@link PersistableProduct#setImages(List)}
   *   <li>{@link PersistableProduct#setInventory(PersistableProductInventory)}
   *   <li>{@link PersistableProduct#setType(String)}
   *   <li>{@link PersistableProduct#setVariants(List)}
   *   <li>{@link PersistableProduct#getAttributes()}
   *   <li>{@link PersistableProduct#getCategories()}
   *   <li>{@link PersistableProduct#getDescriptions()}
   *   <li>{@link PersistableProduct#getImages()}
   *   <li>{@link PersistableProduct#getInventory()}
   *   <li>{@link PersistableProduct#getType()}
   *   <li>{@link PersistableProduct#getVariants()}
   * </ul>
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProduct.<init>()",
    "List PersistableProduct.getAttributes()",
    "List PersistableProduct.getCategories()",
    "List PersistableProduct.getDescriptions()",
    "List PersistableProduct.getImages()",
    "PersistableProductInventory PersistableProduct.getInventory()",
    "String PersistableProduct.getType()",
    "List PersistableProduct.getVariants()",
    "void PersistableProduct.setAttributes(List)",
    "void PersistableProduct.setCategories(List)",
    "void PersistableProduct.setDescriptions(List)",
    "void PersistableProduct.setImages(List)",
    "void PersistableProduct.setInventory(PersistableProductInventory)",
    "void PersistableProduct.setType(String)",
    "void PersistableProduct.setVariants(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProduct actualPersistableProduct = new PersistableProduct();
    ArrayList<PersistableProductAttribute> attributes = new ArrayList<>();
    actualPersistableProduct.setAttributes(attributes);
    ArrayList<Category> categories = new ArrayList<>();
    actualPersistableProduct.setCategories(categories);
    ArrayList<ProductDescription> descriptions = new ArrayList<>();
    actualPersistableProduct.setDescriptions(descriptions);
    ArrayList<PersistableImage> images = new ArrayList<>();
    actualPersistableProduct.setImages(images);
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
    actualPersistableProduct.setInventory(inventory);
    actualPersistableProduct.setType("Type");
    ArrayList<PersistableProductVariant> variants = new ArrayList<>();
    actualPersistableProduct.setVariants(variants);
    List<PersistableProductAttribute> actualAttributes = actualPersistableProduct.getAttributes();
    List<Category> actualCategories = actualPersistableProduct.getCategories();
    List<ProductDescription> actualDescriptions = actualPersistableProduct.getDescriptions();
    List<PersistableImage> actualImages = actualPersistableProduct.getImages();
    PersistableProductInventory actualInventory = actualPersistableProduct.getInventory();
    String actualType = actualPersistableProduct.getType();
    List<PersistableProductVariant> actualVariants = actualPersistableProduct.getVariants();

    // Assert
    assertEquals("Type", actualType);
    assertNull(actualPersistableProduct.getProductSpecifications());
    assertNull(actualPersistableProduct.getCreationDate());
    assertNull(actualPersistableProduct.getDateAvailable());
    assertNull(actualPersistableProduct.getRefSku());
    assertNull(actualPersistableProduct.getSku());
    assertNull(actualPersistableProduct.getPrice());
    assertEquals(-1, actualPersistableProduct.getQuantityOrderMaximum());
    assertEquals(0, actualPersistableProduct.getQuantity());
    assertEquals(0, actualPersistableProduct.getRatingCount());
    assertEquals(0, actualPersistableProduct.getRentalDuration());
    assertEquals(0, actualPersistableProduct.getRentalPeriod());
    assertEquals(0, actualPersistableProduct.getSortOrder());
    assertEquals(0.0d, actualPersistableProduct.getRating().doubleValue(), 0.0);
    assertEquals(0L, actualPersistableProduct.getId().longValue());
    assertEquals(1, actualPersistableProduct.getQuantityOrderMinimum());
    assertFalse(actualPersistableProduct.isAvailable());
    assertFalse(actualPersistableProduct.isProductShipeable());
    assertFalse(actualPersistableProduct.isPreOrder());
    assertFalse(actualPersistableProduct.isProductIsFree());
    assertFalse(actualPersistableProduct.isProductVirtual());
    assertTrue(actualPersistableProduct.isVisible());
    assertTrue(actualAttributes.isEmpty());
    assertTrue(actualCategories.isEmpty());
    assertTrue(actualDescriptions.isEmpty());
    assertTrue(actualImages.isEmpty());
    assertTrue(actualVariants.isEmpty());
    assertSame(inventory, actualInventory);
    assertSame(attributes, actualAttributes);
    assertSame(categories, actualCategories);
    assertSame(descriptions, actualDescriptions);
    assertSame(images, actualImages);
    assertSame(variants, actualVariants);
  }
}
