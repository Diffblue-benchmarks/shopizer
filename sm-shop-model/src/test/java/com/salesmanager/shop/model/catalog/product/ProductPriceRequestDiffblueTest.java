package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.ProductAttribute;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductPriceRequestDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductPriceRequest}
   *   <li>{@link ProductPriceRequest#setOptions(List)}
   *   <li>{@link ProductPriceRequest#setSku(String)}
   *   <li>{@link ProductPriceRequest#getOptions()}
   *   <li>{@link ProductPriceRequest#getSku()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductPriceRequest.<init>()",
    "List ProductPriceRequest.getOptions()",
    "String ProductPriceRequest.getSku()",
    "void ProductPriceRequest.setOptions(List)",
    "void ProductPriceRequest.setSku(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductPriceRequest actualProductPriceRequest = new ProductPriceRequest();
    ArrayList<ProductAttribute> options = new ArrayList<>();
    actualProductPriceRequest.setOptions(options);
    actualProductPriceRequest.setSku("Sku");
    List<ProductAttribute> actualOptions = actualProductPriceRequest.getOptions();

    // Assert
    assertEquals("Sku", actualProductPriceRequest.getSku());
    assertTrue(actualOptions.isEmpty());
    assertSame(options, actualOptions);
  }
}
