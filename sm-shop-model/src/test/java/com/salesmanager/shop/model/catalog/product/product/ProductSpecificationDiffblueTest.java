package com.salesmanager.shop.model.catalog.product.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.references.DimensionUnitOfMeasure;
import com.salesmanager.shop.model.references.WeightUnitOfMeasure;
import java.math.BigDecimal;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductSpecificationDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductSpecification}
   *   <li>{@link ProductSpecification#setDimensionUnitOfMeasure(DimensionUnitOfMeasure)}
   *   <li>{@link ProductSpecification#setHeight(BigDecimal)}
   *   <li>{@link ProductSpecification#setLength(BigDecimal)}
   *   <li>{@link ProductSpecification#setManufacturer(String)}
   *   <li>{@link ProductSpecification#setModel(String)}
   *   <li>{@link ProductSpecification#setWeight(BigDecimal)}
   *   <li>{@link ProductSpecification#setWeightUnitOfMeasure(WeightUnitOfMeasure)}
   *   <li>{@link ProductSpecification#setWidth(BigDecimal)}
   *   <li>{@link ProductSpecification#getSerialversionuid()}
   *   <li>{@link ProductSpecification#getDimensionUnitOfMeasure()}
   *   <li>{@link ProductSpecification#getHeight()}
   *   <li>{@link ProductSpecification#getLength()}
   *   <li>{@link ProductSpecification#getManufacturer()}
   *   <li>{@link ProductSpecification#getModel()}
   *   <li>{@link ProductSpecification#getWeight()}
   *   <li>{@link ProductSpecification#getWeightUnitOfMeasure()}
   *   <li>{@link ProductSpecification#getWidth()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductSpecification.<init>()",
    "DimensionUnitOfMeasure ProductSpecification.getDimensionUnitOfMeasure()",
    "BigDecimal ProductSpecification.getHeight()",
    "BigDecimal ProductSpecification.getLength()",
    "String ProductSpecification.getManufacturer()",
    "String ProductSpecification.getModel()",
    "long ProductSpecification.getSerialversionuid()",
    "BigDecimal ProductSpecification.getWeight()",
    "WeightUnitOfMeasure ProductSpecification.getWeightUnitOfMeasure()",
    "BigDecimal ProductSpecification.getWidth()",
    "void ProductSpecification.setDimensionUnitOfMeasure(DimensionUnitOfMeasure)",
    "void ProductSpecification.setHeight(BigDecimal)",
    "void ProductSpecification.setLength(BigDecimal)",
    "void ProductSpecification.setManufacturer(String)",
    "void ProductSpecification.setModel(String)",
    "void ProductSpecification.setWeight(BigDecimal)",
    "void ProductSpecification.setWeightUnitOfMeasure(WeightUnitOfMeasure)",
    "void ProductSpecification.setWidth(BigDecimal)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductSpecification actualProductSpecification = new ProductSpecification();
    actualProductSpecification.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    BigDecimal height = new BigDecimal("2.3");
    actualProductSpecification.setHeight(height);
    BigDecimal length = new BigDecimal("2.3");
    actualProductSpecification.setLength(length);
    actualProductSpecification.setManufacturer("Manufacturer");
    actualProductSpecification.setModel("Model");
    BigDecimal weight = new BigDecimal("2.3");
    actualProductSpecification.setWeight(weight);
    actualProductSpecification.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    BigDecimal width = new BigDecimal("2.3");
    actualProductSpecification.setWidth(width);
    long actualSerialversionuid = actualProductSpecification.getSerialversionuid();
    DimensionUnitOfMeasure actualDimensionUnitOfMeasure =
        actualProductSpecification.getDimensionUnitOfMeasure();
    BigDecimal actualHeight = actualProductSpecification.getHeight();
    BigDecimal actualLength = actualProductSpecification.getLength();
    String actualManufacturer = actualProductSpecification.getManufacturer();
    String actualModel = actualProductSpecification.getModel();
    BigDecimal actualWeight = actualProductSpecification.getWeight();
    WeightUnitOfMeasure actualWeightUnitOfMeasure =
        actualProductSpecification.getWeightUnitOfMeasure();
    BigDecimal actualWidth = actualProductSpecification.getWidth();

    // Assert
    assertEquals("Manufacturer", actualManufacturer);
    assertEquals("Model", actualModel);
    assertEquals(1L, actualSerialversionuid);
    assertEquals(DimensionUnitOfMeasure.cm, actualDimensionUnitOfMeasure);
    assertEquals(WeightUnitOfMeasure.g, actualWeightUnitOfMeasure);
    assertEquals(new BigDecimal("2.3"), actualHeight);
    assertEquals(new BigDecimal("2.3"), actualLength);
    assertEquals(new BigDecimal("2.3"), actualWeight);
    assertEquals(new BigDecimal("2.3"), actualWidth);
    assertSame(height, actualHeight);
    assertSame(length, actualLength);
    assertSame(weight, actualWeight);
    assertSame(width, actualWidth);
  }
}
