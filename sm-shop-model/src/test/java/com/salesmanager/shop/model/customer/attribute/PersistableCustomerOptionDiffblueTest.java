package com.salesmanager.shop.model.customer.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableCustomerOptionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableCustomerOption}
   *   <li>{@link PersistableCustomerOption#setDescriptions(List)}
   *   <li>{@link PersistableCustomerOption#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableCustomerOption.<init>()",
    "List PersistableCustomerOption.getDescriptions()",
    "void PersistableCustomerOption.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableCustomerOption actualPersistableCustomerOption = new PersistableCustomerOption();
    ArrayList<CustomerOptionDescription> descriptions = new ArrayList<>();
    actualPersistableCustomerOption.setDescriptions(descriptions);
    List<CustomerOptionDescription> actualDescriptions =
        actualPersistableCustomerOption.getDescriptions();

    // Assert
    assertNull(actualPersistableCustomerOption.getCode());
    assertNull(actualPersistableCustomerOption.getType());
    assertEquals(0, actualPersistableCustomerOption.getOrder());
    assertEquals(0L, actualPersistableCustomerOption.getId().longValue());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
