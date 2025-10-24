package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductReviewEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductReviewEntity}
   *   <li>{@link ProductReviewEntity#setDate(String)}
   *   <li>{@link ProductReviewEntity#setDescription(String)}
   *   <li>{@link ProductReviewEntity#setProductId(Long)}
   *   <li>{@link ProductReviewEntity#setRating(Double)}
   *   <li>{@link ProductReviewEntity#getDate()}
   *   <li>{@link ProductReviewEntity#getDescription()}
   *   <li>{@link ProductReviewEntity#getProductId()}
   *   <li>{@link ProductReviewEntity#getRating()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductReviewEntity.<init>()",
    "String ProductReviewEntity.getDate()",
    "String ProductReviewEntity.getDescription()",
    "Long ProductReviewEntity.getProductId()",
    "Double ProductReviewEntity.getRating()",
    "void ProductReviewEntity.setDate(String)",
    "void ProductReviewEntity.setDescription(String)",
    "void ProductReviewEntity.setProductId(Long)",
    "void ProductReviewEntity.setRating(Double)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductReviewEntity actualProductReviewEntity = new ProductReviewEntity();
    actualProductReviewEntity.setDate("2020-03-01");
    actualProductReviewEntity.setDescription("The characteristics of someone or something");
    actualProductReviewEntity.setProductId(1L);
    actualProductReviewEntity.setRating(10.0d);
    String actualDate = actualProductReviewEntity.getDate();
    String actualDescription = actualProductReviewEntity.getDescription();
    Long actualProductId = actualProductReviewEntity.getProductId();
    Double actualRating = actualProductReviewEntity.getRating();

    // Assert
    assertEquals("2020-03-01", actualDate);
    assertEquals("The characteristics of someone or something", actualDescription);
    assertNull(actualProductReviewEntity.getLanguage());
    assertEquals(0L, actualProductReviewEntity.getId().longValue());
    assertEquals(10.0d, actualRating.doubleValue(), 0.0);
    assertEquals(1L, actualProductId.longValue());
  }
}
