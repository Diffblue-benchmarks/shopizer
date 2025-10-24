package com.salesmanager.core.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.math.BigDecimal;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductDimensionsDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductDimensions}
   *   <li>{@link ProductDimensions#setLength(BigDecimal)}
   *   <li>{@link ProductDimensions#setWeight(BigDecimal)}
   *   <li>{@link ProductDimensions#setWidth(BigDecimal)}
   *   <li>{@link ProductDimensions#getLength()}
   *   <li>{@link ProductDimensions#getWeight()}
   *   <li>{@link ProductDimensions#getWidth()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductDimensions.<init>()",
    "BigDecimal ProductDimensions.getLength()",
    "BigDecimal ProductDimensions.getWeight()",
    "BigDecimal ProductDimensions.getWidth()",
    "void ProductDimensions.setLength(BigDecimal)",
    "void ProductDimensions.setWeight(BigDecimal)",
    "void ProductDimensions.setWidth(BigDecimal)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductDimensions actualProductDimensions = new ProductDimensions();
    BigDecimal length = new BigDecimal("2.3");
    actualProductDimensions.setLength(length);
    BigDecimal weight = new BigDecimal("2.3");
    actualProductDimensions.setWeight(weight);
    BigDecimal width = new BigDecimal("2.3");
    actualProductDimensions.setWidth(width);
    BigDecimal actualLength = actualProductDimensions.getLength();
    BigDecimal actualWeight = actualProductDimensions.getWeight();
    BigDecimal actualWidth = actualProductDimensions.getWidth();

    // Assert
    assertEquals(new BigDecimal("2.3"), actualLength);
    assertEquals(new BigDecimal("2.3"), actualWeight);
    assertEquals(new BigDecimal("2.3"), actualWidth);
    assertSame(length, actualLength);
    assertSame(weight, actualWeight);
    assertSame(width, actualWidth);
  }
}
