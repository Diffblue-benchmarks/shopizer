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

public class SaveProductEventDiffblueTest {
  /**
   * Test {@link SaveProductEvent#SaveProductEvent(Object, Product)}.
   *
   * <p>Method under test: {@link SaveProductEvent#SaveProductEvent(Object, Product)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SaveProductEvent.<init>(Object, Product)"})
  public void testNewSaveProductEvent() {
    // Arrange
    Product product = mock(Product.class);

    // Act
    SaveProductEvent actualSaveProductEvent = new SaveProductEvent("Source", product);

    // Assert
    assertEquals("Source", actualSaveProductEvent.getSource());
    assertSame(product, actualSaveProductEvent.getProduct());
  }
}
