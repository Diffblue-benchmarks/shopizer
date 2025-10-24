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

public class DeleteProductEventDiffblueTest {
  /**
   * Test {@link DeleteProductEvent#DeleteProductEvent(Object, Product)}.
   *
   * <p>Method under test: {@link DeleteProductEvent#DeleteProductEvent(Object, Product)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void DeleteProductEvent.<init>(Object, Product)"})
  public void testNewDeleteProductEvent() {
    // Arrange
    Product product = mock(Product.class);

    // Act
    DeleteProductEvent actualDeleteProductEvent = new DeleteProductEvent("Source", product);

    // Assert
    assertEquals("Source", actualDeleteProductEvent.getSource());
    assertSame(product, actualDeleteProductEvent.getProduct());
  }
}
