package com.salesmanager.shop.model.catalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.category.ReadableCategory;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class SearchProductListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link SearchProductList}
   *   <li>{@link SearchProductList#setCategoryFacets(List)}
   *   <li>{@link SearchProductList#getCategoryFacets()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void SearchProductList.<init>()",
    "List SearchProductList.getCategoryFacets()",
    "void SearchProductList.setCategoryFacets(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    SearchProductList actualSearchProductList = new SearchProductList();
    ArrayList<ReadableCategory> categoryFacets = new ArrayList<>();
    actualSearchProductList.setCategoryFacets(categoryFacets);
    List<ReadableCategory> actualCategoryFacets = actualSearchProductList.getCategoryFacets();

    // Assert
    assertNull(actualSearchProductList.getMaxPrice());
    assertNull(actualSearchProductList.getMinPrice());
    assertEquals(0, actualSearchProductList.getProductCount());
    assertTrue(actualSearchProductList.getProducts().isEmpty());
    assertTrue(actualCategoryFacets.isEmpty());
    assertSame(categoryFacets, actualCategoryFacets);
  }
}
