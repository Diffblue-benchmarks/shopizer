package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableProductReviewDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductReview}
   *   <li>{@link PersistableProductReview#setCustomerId(Long)}
   *   <li>{@link PersistableProductReview#getCustomerId()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductReview.<init>()",
    "Long PersistableProductReview.getCustomerId()",
    "void PersistableProductReview.setCustomerId(Long)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductReview actualPersistableProductReview = new PersistableProductReview();
    actualPersistableProductReview.setCustomerId(1L);
    Long actualCustomerId = actualPersistableProductReview.getCustomerId();

    // Assert
    assertNull(actualPersistableProductReview.getRating());
    assertNull(actualPersistableProductReview.getProductId());
    assertNull(actualPersistableProductReview.getDate());
    assertNull(actualPersistableProductReview.getDescription());
    assertNull(actualPersistableProductReview.getLanguage());
    assertEquals(0L, actualPersistableProductReview.getId().longValue());
    assertEquals(1L, actualCustomerId.longValue());
  }
}
