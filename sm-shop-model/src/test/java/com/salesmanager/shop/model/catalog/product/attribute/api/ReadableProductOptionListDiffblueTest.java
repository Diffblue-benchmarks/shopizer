package com.salesmanager.shop.model.catalog.product.attribute.api;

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

public class ReadableProductOptionListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductOptionList}
   *   <li>{@link ReadableProductOptionList#setOptions(List)}
   *   <li>{@link ReadableProductOptionList#getOptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductOptionList.<init>()",
    "List ReadableProductOptionList.getOptions()",
    "void ReadableProductOptionList.setOptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductOptionList actualReadableProductOptionList = new ReadableProductOptionList();
    ArrayList<ReadableProductOptionEntity> options = new ArrayList<>();
    actualReadableProductOptionList.setOptions(options);
    List<ReadableProductOptionEntity> actualOptions = actualReadableProductOptionList.getOptions();

    // Assert
    assertEquals(0, actualReadableProductOptionList.getNumber());
    assertEquals(0, actualReadableProductOptionList.getRecordsFiltered());
    assertEquals(0, actualReadableProductOptionList.getTotalPages());
    assertEquals(0L, actualReadableProductOptionList.getRecordsTotal());
    assertTrue(actualOptions.isEmpty());
    assertSame(options, actualOptions);
  }
}
