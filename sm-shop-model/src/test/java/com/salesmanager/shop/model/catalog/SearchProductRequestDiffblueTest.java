package com.salesmanager.shop.model.catalog;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class SearchProductRequestDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link SearchProductRequest}
   *   <li>{@link SearchProductRequest#setCount(int)}
   *   <li>{@link SearchProductRequest#setQuery(String)}
   *   <li>{@link SearchProductRequest#setStart(int)}
   *   <li>{@link SearchProductRequest#getCount()}
   *   <li>{@link SearchProductRequest#getQuery()}
   *   <li>{@link SearchProductRequest#getStart()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void SearchProductRequest.<init>()",
    "int SearchProductRequest.getCount()",
    "String SearchProductRequest.getQuery()",
    "int SearchProductRequest.getStart()",
    "void SearchProductRequest.setCount(int)",
    "void SearchProductRequest.setQuery(String)",
    "void SearchProductRequest.setStart(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    SearchProductRequest actualSearchProductRequest = new SearchProductRequest();
    actualSearchProductRequest.setCount(3);
    actualSearchProductRequest.setQuery("Query");
    actualSearchProductRequest.setStart(1);
    int actualCount = actualSearchProductRequest.getCount();
    String actualQuery = actualSearchProductRequest.getQuery();

    // Assert
    assertEquals("Query", actualQuery);
    assertEquals(1, actualSearchProductRequest.getStart());
    assertEquals(3, actualCount);
  }
}
