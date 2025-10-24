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

public class PersistableCustomerOptionValueDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableCustomerOptionValue}
   *   <li>{@link PersistableCustomerOptionValue#setDescriptions(List)}
   *   <li>{@link PersistableCustomerOptionValue#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableCustomerOptionValue.<init>()",
    "List PersistableCustomerOptionValue.getDescriptions()",
    "void PersistableCustomerOptionValue.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableCustomerOptionValue actualPersistableCustomerOptionValue =
        new PersistableCustomerOptionValue();
    ArrayList<CustomerOptionValueDescription> descriptions = new ArrayList<>();
    actualPersistableCustomerOptionValue.setDescriptions(descriptions);
    List<CustomerOptionValueDescription> actualDescriptions =
        actualPersistableCustomerOptionValue.getDescriptions();

    // Assert
    assertNull(actualPersistableCustomerOptionValue.getCode());
    assertEquals(0, actualPersistableCustomerOptionValue.getOrder());
    assertEquals(0L, actualPersistableCustomerOptionValue.getId().longValue());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
