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

public class ReadableProductAttributeListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductAttributeList}
   *   <li>{@link ReadableProductAttributeList#setAttributes(List)}
   *   <li>{@link ReadableProductAttributeList#getAttributes()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductAttributeList.<init>()",
    "List ReadableProductAttributeList.getAttributes()",
    "void ReadableProductAttributeList.setAttributes(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductAttributeList actualReadableProductAttributeList =
        new ReadableProductAttributeList();
    ArrayList<ReadableProductAttributeEntity> attributes = new ArrayList<>();
    actualReadableProductAttributeList.setAttributes(attributes);
    List<ReadableProductAttributeEntity> actualAttributes =
        actualReadableProductAttributeList.getAttributes();

    // Assert
    assertEquals(0, actualReadableProductAttributeList.getNumber());
    assertEquals(0, actualReadableProductAttributeList.getRecordsFiltered());
    assertEquals(0, actualReadableProductAttributeList.getTotalPages());
    assertEquals(0L, actualReadableProductAttributeList.getRecordsTotal());
    assertTrue(actualAttributes.isEmpty());
    assertSame(attributes, actualAttributes);
  }
}
