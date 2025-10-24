package com.salesmanager.shop.model.catalog.product.product.definition;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.product.ProductSpecification;
import com.salesmanager.shop.model.references.DimensionUnitOfMeasure;
import com.salesmanager.shop.model.references.WeightUnitOfMeasure;
import java.math.BigDecimal;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductDefinitionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductDefinition}
   *   <li>{@link ProductDefinition#setCanBePurchased(boolean)}
   *   <li>{@link ProductDefinition#setDateAvailable(String)}
   *   <li>{@link ProductDefinition#setIdentifier(String)}
   *   <li>{@link ProductDefinition#setProductSpecifications(ProductSpecification)}
   *   <li>{@link ProductDefinition#setShipeable(boolean)}
   *   <li>{@link ProductDefinition#setSku(String)}
   *   <li>{@link ProductDefinition#setSortOrder(int)}
   *   <li>{@link ProductDefinition#setVirtual(boolean)}
   *   <li>{@link ProductDefinition#setVisible(boolean)}
   *   <li>{@link ProductDefinition#getDateAvailable()}
   *   <li>{@link ProductDefinition#getIdentifier()}
   *   <li>{@link ProductDefinition#getProductSpecifications()}
   *   <li>{@link ProductDefinition#getSku()}
   *   <li>{@link ProductDefinition#getSortOrder()}
   *   <li>{@link ProductDefinition#isCanBePurchased()}
   *   <li>{@link ProductDefinition#isShipeable()}
   *   <li>{@link ProductDefinition#isVirtual()}
   *   <li>{@link ProductDefinition#isVisible()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductDefinition.<init>()",
    "String ProductDefinition.getDateAvailable()",
    "String ProductDefinition.getIdentifier()",
    "ProductSpecification ProductDefinition.getProductSpecifications()",
    "String ProductDefinition.getSku()",
    "int ProductDefinition.getSortOrder()",
    "boolean ProductDefinition.isCanBePurchased()",
    "boolean ProductDefinition.isShipeable()",
    "boolean ProductDefinition.isVirtual()",
    "boolean ProductDefinition.isVisible()",
    "void ProductDefinition.setCanBePurchased(boolean)",
    "void ProductDefinition.setDateAvailable(String)",
    "void ProductDefinition.setIdentifier(String)",
    "void ProductDefinition.setProductSpecifications(ProductSpecification)",
    "void ProductDefinition.setShipeable(boolean)",
    "void ProductDefinition.setSku(String)",
    "void ProductDefinition.setSortOrder(int)",
    "void ProductDefinition.setVirtual(boolean)",
    "void ProductDefinition.setVisible(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductDefinition actualProductDefinition = new ProductDefinition();
    actualProductDefinition.setCanBePurchased(true);
    actualProductDefinition.setDateAvailable("2020-03-01");
    actualProductDefinition.setIdentifier("42");
    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));
    actualProductDefinition.setProductSpecifications(productSpecifications);
    actualProductDefinition.setShipeable(true);
    actualProductDefinition.setSku("Sku");
    actualProductDefinition.setSortOrder(1);
    actualProductDefinition.setVirtual(true);
    actualProductDefinition.setVisible(true);
    String actualDateAvailable = actualProductDefinition.getDateAvailable();
    String actualIdentifier = actualProductDefinition.getIdentifier();
    ProductSpecification actualProductSpecifications =
        actualProductDefinition.getProductSpecifications();
    String actualSku = actualProductDefinition.getSku();
    int actualSortOrder = actualProductDefinition.getSortOrder();
    boolean actualIsCanBePurchasedResult = actualProductDefinition.isCanBePurchased();
    boolean actualIsShipeableResult = actualProductDefinition.isShipeable();
    boolean actualIsVirtualResult = actualProductDefinition.isVirtual();
    boolean actualIsVisibleResult = actualProductDefinition.isVisible();

    // Assert
    assertEquals("2020-03-01", actualDateAvailable);
    assertEquals("42", actualIdentifier);
    assertEquals("Sku", actualSku);
    assertEquals(0L, actualProductDefinition.getId().longValue());
    assertEquals(1, actualSortOrder);
    assertTrue(actualIsCanBePurchasedResult);
    assertTrue(actualIsShipeableResult);
    assertTrue(actualIsVirtualResult);
    assertTrue(actualIsVisibleResult);
    assertSame(productSpecifications, actualProductSpecifications);
  }
}
