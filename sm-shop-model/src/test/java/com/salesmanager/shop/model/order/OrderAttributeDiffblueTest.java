package com.salesmanager.shop.model.order;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderAttributeDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OrderAttribute}
   *   <li>{@link OrderAttribute#setKey(String)}
   *   <li>{@link OrderAttribute#setValue(String)}
   *   <li>{@link OrderAttribute#getKey()}
   *   <li>{@link OrderAttribute#getValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderAttribute.<init>()",
    "String OrderAttribute.getKey()",
    "String OrderAttribute.getValue()",
    "void OrderAttribute.setKey(String)",
    "void OrderAttribute.setValue(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OrderAttribute actualOrderAttribute = new OrderAttribute();
    actualOrderAttribute.setKey("Key");
    actualOrderAttribute.setValue("42");
    String actualKey = actualOrderAttribute.getKey();

    // Assert
    assertEquals("42", actualOrderAttribute.getValue());
    assertEquals("Key", actualKey);
  }
}
