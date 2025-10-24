package com.salesmanager.shop.model.order.history;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableOrderStatusHistoryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableOrderStatusHistory}
   *   <li>{@link PersistableOrderStatusHistory#setDate(String)}
   *   <li>{@link PersistableOrderStatusHistory#getDate()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableOrderStatusHistory.<init>()",
    "String PersistableOrderStatusHistory.getDate()",
    "void PersistableOrderStatusHistory.setDate(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableOrderStatusHistory actualPersistableOrderStatusHistory =
        new PersistableOrderStatusHistory();
    actualPersistableOrderStatusHistory.setDate("2020-03-01");

    // Assert
    assertEquals("2020-03-01", actualPersistableOrderStatusHistory.getDate());
    assertNull(actualPersistableOrderStatusHistory.getOrder());
    assertNull(actualPersistableOrderStatusHistory.getStatus());
    assertNull(actualPersistableOrderStatusHistory.getCustomerNotified());
    assertNull(actualPersistableOrderStatusHistory.getId());
    assertNull(actualPersistableOrderStatusHistory.getComments());
  }
}
