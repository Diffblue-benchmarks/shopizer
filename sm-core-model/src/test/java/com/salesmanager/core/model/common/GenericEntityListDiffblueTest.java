package com.salesmanager.core.model.common;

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

public class GenericEntityListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link GenericEntityList}
   *   <li>{@link GenericEntityList#setList(List)}
   *   <li>{@link GenericEntityList#getList()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void GenericEntityList.<init>()",
    "List GenericEntityList.getList()",
    "void GenericEntityList.setList(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    GenericEntityList<Object> actualGenericEntityList = new GenericEntityList<>();
    ArrayList<Object> list = new ArrayList<>();
    actualGenericEntityList.setList(list);
    List<Object> actualList = actualGenericEntityList.getList();

    // Assert
    assertEquals(0L, actualGenericEntityList.getTotalCount());
    assertTrue(actualList.isEmpty());
    assertSame(list, actualList);
  }
}
