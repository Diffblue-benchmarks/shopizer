package com.salesmanager.shop.store.model.filter;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class QueryFilterDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link QueryFilter}
   *   <li>{@link QueryFilter#setFilterCode(String)}
   *   <li>{@link QueryFilter#setFilterId(Long)}
   *   <li>{@link QueryFilter#setFilterType(QueryFilterType)}
   *   <li>{@link QueryFilter#getFilterCode()}
   *   <li>{@link QueryFilter#getFilterId()}
   *   <li>{@link QueryFilter#getFilterType()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void QueryFilter.<init>()",
    "String QueryFilter.getFilterCode()",
    "Long QueryFilter.getFilterId()",
    "QueryFilterType QueryFilter.getFilterType()",
    "void QueryFilter.setFilterCode(String)",
    "void QueryFilter.setFilterId(Long)",
    "void QueryFilter.setFilterType(QueryFilterType)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    QueryFilter actualQueryFilter = new QueryFilter();
    actualQueryFilter.setFilterCode("Filter Code");
    actualQueryFilter.setFilterId(1L);
    actualQueryFilter.setFilterType(QueryFilterType.BRAND);
    String actualFilterCode = actualQueryFilter.getFilterCode();
    Long actualFilterId = actualQueryFilter.getFilterId();
    QueryFilterType actualFilterType = actualQueryFilter.getFilterType();

    // Assert
    assertEquals("Filter Code", actualFilterCode);
    assertEquals(1L, actualFilterId.longValue());
    assertEquals(QueryFilterType.BRAND, actualFilterType);
  }
}
