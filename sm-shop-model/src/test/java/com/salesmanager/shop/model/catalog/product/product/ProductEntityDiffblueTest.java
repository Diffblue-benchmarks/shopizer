package com.salesmanager.shop.model.catalog.product.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.references.DimensionUnitOfMeasure;
import com.salesmanager.shop.model.references.WeightUnitOfMeasure;
import java.math.BigDecimal;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductEntity}
   *   <li>{@link ProductEntity#setPreOrder(boolean)}
   *   <li>{@link ProductEntity#setPrice(BigDecimal)}
   *   <li>{@link ProductEntity#setProductIsFree(boolean)}
   *   <li>{@link ProductEntity#setProductSpecifications(ProductSpecification)}
   *   <li>{@link ProductEntity#setProductVirtual(boolean)}
   *   <li>{@link ProductEntity#setQuantity(int)}
   *   <li>{@link ProductEntity#setQuantityOrderMaximum(int)}
   *   <li>{@link ProductEntity#setQuantityOrderMinimum(int)}
   *   <li>{@link ProductEntity#setRating(Double)}
   *   <li>{@link ProductEntity#setRatingCount(int)}
   *   <li>{@link ProductEntity#setRefSku(String)}
   *   <li>{@link ProductEntity#setRentalDuration(int)}
   *   <li>{@link ProductEntity#setRentalPeriod(int)}
   *   <li>{@link ProductEntity#setSku(String)}
   *   <li>{@link ProductEntity#setSortOrder(int)}
   *   <li>{@link ProductEntity#getPrice()}
   *   <li>{@link ProductEntity#getProductSpecifications()}
   *   <li>{@link ProductEntity#getQuantity()}
   *   <li>{@link ProductEntity#getQuantityOrderMaximum()}
   *   <li>{@link ProductEntity#getQuantityOrderMinimum()}
   *   <li>{@link ProductEntity#getRating()}
   *   <li>{@link ProductEntity#getRatingCount()}
   *   <li>{@link ProductEntity#getRefSku()}
   *   <li>{@link ProductEntity#getRentalDuration()}
   *   <li>{@link ProductEntity#getRentalPeriod()}
   *   <li>{@link ProductEntity#getSku()}
   *   <li>{@link ProductEntity#getSortOrder()}
   *   <li>{@link ProductEntity#isPreOrder()}
   *   <li>{@link ProductEntity#isProductIsFree()}
   *   <li>{@link ProductEntity#isProductVirtual()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductEntity.<init>()",
    "BigDecimal ProductEntity.getPrice()",
    "ProductSpecification ProductEntity.getProductSpecifications()",
    "int ProductEntity.getQuantity()",
    "int ProductEntity.getQuantityOrderMaximum()",
    "int ProductEntity.getQuantityOrderMinimum()",
    "Double ProductEntity.getRating()",
    "int ProductEntity.getRatingCount()",
    "String ProductEntity.getRefSku()",
    "int ProductEntity.getRentalDuration()",
    "int ProductEntity.getRentalPeriod()",
    "String ProductEntity.getSku()",
    "int ProductEntity.getSortOrder()",
    "boolean ProductEntity.isPreOrder()",
    "boolean ProductEntity.isProductIsFree()",
    "boolean ProductEntity.isProductVirtual()",
    "void ProductEntity.setPreOrder(boolean)",
    "void ProductEntity.setPrice(BigDecimal)",
    "void ProductEntity.setProductIsFree(boolean)",
    "void ProductEntity.setProductSpecifications(ProductSpecification)",
    "void ProductEntity.setProductVirtual(boolean)",
    "void ProductEntity.setQuantity(int)",
    "void ProductEntity.setQuantityOrderMaximum(int)",
    "void ProductEntity.setQuantityOrderMinimum(int)",
    "void ProductEntity.setRating(Double)",
    "void ProductEntity.setRatingCount(int)",
    "void ProductEntity.setRefSku(String)",
    "void ProductEntity.setRentalDuration(int)",
    "void ProductEntity.setRentalPeriod(int)",
    "void ProductEntity.setSku(String)",
    "void ProductEntity.setSortOrder(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductEntity actualProductEntity = new ProductEntity();
    actualProductEntity.setPreOrder(true);
    BigDecimal price = new BigDecimal("2.3");
    actualProductEntity.setPrice(price);
    actualProductEntity.setProductIsFree(true);
    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));
    actualProductEntity.setProductSpecifications(productSpecifications);
    actualProductEntity.setProductVirtual(true);
    actualProductEntity.setQuantity(1);
    actualProductEntity.setQuantityOrderMaximum(1);
    actualProductEntity.setQuantityOrderMinimum(1);
    actualProductEntity.setRating(10.0d);
    actualProductEntity.setRatingCount(3);
    actualProductEntity.setRefSku("Ref Sku");
    actualProductEntity.setRentalDuration(1);
    actualProductEntity.setRentalPeriod(1);
    actualProductEntity.setSku("Sku");
    actualProductEntity.setSortOrder(1);
    BigDecimal actualPrice = actualProductEntity.getPrice();
    ProductSpecification actualProductSpecifications =
        actualProductEntity.getProductSpecifications();
    int actualQuantity = actualProductEntity.getQuantity();
    int actualQuantityOrderMaximum = actualProductEntity.getQuantityOrderMaximum();
    int actualQuantityOrderMinimum = actualProductEntity.getQuantityOrderMinimum();
    Double actualRating = actualProductEntity.getRating();
    int actualRatingCount = actualProductEntity.getRatingCount();
    String actualRefSku = actualProductEntity.getRefSku();
    int actualRentalDuration = actualProductEntity.getRentalDuration();
    int actualRentalPeriod = actualProductEntity.getRentalPeriod();
    String actualSku = actualProductEntity.getSku();
    int actualSortOrder = actualProductEntity.getSortOrder();
    boolean actualIsPreOrderResult = actualProductEntity.isPreOrder();
    boolean actualIsProductIsFreeResult = actualProductEntity.isProductIsFree();
    boolean actualIsProductVirtualResult = actualProductEntity.isProductVirtual();

    // Assert
    assertEquals("Ref Sku", actualRefSku);
    assertEquals("Sku", actualSku);
    assertNull(actualProductEntity.getCreationDate());
    assertNull(actualProductEntity.getDateAvailable());
    assertEquals(0L, actualProductEntity.getId().longValue());
    assertEquals(1, actualQuantity);
    assertEquals(1, actualQuantityOrderMaximum);
    assertEquals(1, actualQuantityOrderMinimum);
    assertEquals(1, actualRentalDuration);
    assertEquals(1, actualRentalPeriod);
    assertEquals(1, actualSortOrder);
    assertEquals(10.0d, actualRating.doubleValue(), 0.0);
    assertEquals(3, actualRatingCount);
    assertFalse(actualProductEntity.isAvailable());
    assertFalse(actualProductEntity.isProductShipeable());
    assertTrue(actualProductEntity.isVisible());
    assertTrue(actualIsPreOrderResult);
    assertTrue(actualIsProductIsFreeResult);
    assertTrue(actualIsProductVirtualResult);
    assertEquals(new BigDecimal("2.3"), actualPrice);
    assertSame(productSpecifications, actualProductSpecifications);
    assertSame(price, actualPrice);
  }
}
