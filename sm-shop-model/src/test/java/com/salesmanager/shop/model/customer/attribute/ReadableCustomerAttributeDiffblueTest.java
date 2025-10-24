package com.salesmanager.shop.model.customer.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCustomerAttributeDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCustomerAttribute}
   *   <li>{@link ReadableCustomerAttribute#setCustomerOption(ReadableCustomerOption)}
   *   <li>{@link ReadableCustomerAttribute#setCustomerOptionValue(ReadableCustomerOptionValue)}
   *   <li>{@link ReadableCustomerAttribute#getCustomerOption()}
   *   <li>{@link ReadableCustomerAttribute#getCustomerOptionValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCustomerAttribute.<init>()",
    "ReadableCustomerOption ReadableCustomerAttribute.getCustomerOption()",
    "ReadableCustomerOptionValue ReadableCustomerAttribute.getCustomerOptionValue()",
    "void ReadableCustomerAttribute.setCustomerOption(ReadableCustomerOption)",
    "void ReadableCustomerAttribute.setCustomerOptionValue(ReadableCustomerOptionValue)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCustomerAttribute actualReadableCustomerAttribute = new ReadableCustomerAttribute();
    ReadableCustomerOption customerOption = new ReadableCustomerOption();
    customerOption.setCode("Code");
    customerOption.setDescription(new CustomerOptionDescription());
    customerOption.setId(1L);
    customerOption.setOrder(1);
    customerOption.setType("Type");
    actualReadableCustomerAttribute.setCustomerOption(customerOption);
    ReadableCustomerOptionValue customerOptionValue = new ReadableCustomerOptionValue();
    customerOptionValue.setCode("Code");
    customerOptionValue.setDescription(new CustomerOptionValueDescription());
    customerOptionValue.setId(1L);
    customerOptionValue.setOrder(1);
    actualReadableCustomerAttribute.setCustomerOptionValue(customerOptionValue);
    ReadableCustomerOption actualCustomerOption =
        actualReadableCustomerAttribute.getCustomerOption();
    ReadableCustomerOptionValue actualCustomerOptionValue =
        actualReadableCustomerAttribute.getCustomerOptionValue();

    // Assert
    assertNull(actualReadableCustomerAttribute.getTextValue());
    assertEquals(0L, actualReadableCustomerAttribute.getId().longValue());
    assertSame(customerOption, actualCustomerOption);
    assertSame(customerOptionValue, actualCustomerOptionValue);
  }
}
