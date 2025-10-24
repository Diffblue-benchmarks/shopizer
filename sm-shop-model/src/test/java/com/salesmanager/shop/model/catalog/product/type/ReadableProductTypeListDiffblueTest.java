package com.salesmanager.shop.model.catalog.product.type;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductTypeListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductTypeList}
   *   <li>{@link ReadableProductTypeList#setList(List)}
   *   <li>{@link ReadableProductTypeList#getList()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductTypeList.<init>()",
    "List ReadableProductTypeList.getList()",
    "void ReadableProductTypeList.setList(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductTypeList actualReadableProductTypeList = new ReadableProductTypeList();
    ArrayList<ReadableProductType> list = new ArrayList<>();
    actualReadableProductTypeList.setList(list);
    List<ReadableProductType> actualList = actualReadableProductTypeList.getList();

    // Assert
    assertEquals(0, actualReadableProductTypeList.getNumber());
    assertEquals(0, actualReadableProductTypeList.getRecordsFiltered());
    assertEquals(0, actualReadableProductTypeList.getTotalPages());
    assertEquals(0L, actualReadableProductTypeList.getRecordsTotal());
    assertTrue(actualList.isEmpty());
    assertSame(list, actualList);
  }
}
