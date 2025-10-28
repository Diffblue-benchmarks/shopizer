package com.salesmanager.core.model.catalog.product.image;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductImageDiffblueTest {
  /**
   * Test {@link ProductImage#getId()}.
   *
   * <p>Method under test: {@link ProductImage#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.lang.Long ProductImage.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new ProductImage().getId());
  }
}
