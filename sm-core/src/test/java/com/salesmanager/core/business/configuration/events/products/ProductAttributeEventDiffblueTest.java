package com.salesmanager.core.business.configuration.events.products;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.catalog.product.Product;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductAttributeEventDiffblueTest {
  /**
   * Test {@link ProductAttributeEvent#ProductAttributeEvent(Object, Product)}.
   *
   * <p>Method under test: {@link ProductAttributeEvent#ProductAttributeEvent(Object, Product)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductAttributeEvent.<init>(Object, Product)"})
  public void testNewProductAttributeEvent() {
    // Arrange
    Product product = mock(Product.class);

    // Act
    ProductAttributeEvent actualProductAttributeEvent =
        new ProductAttributeEvent("Source", product);

    // Assert
    assertEquals("Source", actualProductAttributeEvent.getSource());
    assertSame(product, actualProductAttributeEvent.getProduct());
  }
}
