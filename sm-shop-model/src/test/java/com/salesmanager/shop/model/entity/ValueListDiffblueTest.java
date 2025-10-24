package com.salesmanager.shop.model.entity;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ValueListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ValueList}
   *   <li>{@link ValueList#setValues(List)}
   *   <li>{@link ValueList#getValues()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ValueList.<init>()",
    "List ValueList.getValues()",
    "void ValueList.setValues(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ValueList actualValueList = new ValueList();
    ArrayList<String> values = new ArrayList<>();
    actualValueList.setValues(values);
    List<String> actualValues = actualValueList.getValues();

    // Assert
    assertTrue(actualValues.isEmpty());
    assertSame(values, actualValues);
  }
}
