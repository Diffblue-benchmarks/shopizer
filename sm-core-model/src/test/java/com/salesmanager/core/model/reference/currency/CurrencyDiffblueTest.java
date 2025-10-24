package com.salesmanager.core.model.reference.currency;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CurrencyDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Currency}
   *   <li>{@link Currency#setId(Long)}
   *   <li>{@link Currency#setName(String)}
   *   <li>{@link Currency#setSupported(Boolean)}
   *   <li>{@link Currency#getCurrency()}
   *   <li>{@link Currency#getName()}
   *   <li>{@link Currency#getSupported()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Currency.<init>()",
    "java.util.Currency Currency.getCurrency()",
    "String Currency.getName()",
    "Boolean Currency.getSupported()",
    "void Currency.setId(Long)",
    "void Currency.setName(String)",
    "void Currency.setSupported(Boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Currency actualCurrency = new Currency();
    actualCurrency.setId(1L);
    actualCurrency.setName("Name");
    actualCurrency.setSupported(true);
    java.util.Currency actualCurrency2 = actualCurrency.getCurrency();
    String actualName = actualCurrency.getName();
    Boolean actualSupported = actualCurrency.getSupported();

    // Assert
    assertEquals("Name", actualName);
    assertNull(actualCurrency2);
    assertEquals(1L, actualCurrency.getId().longValue());
    assertTrue(actualSupported);
  }

  /**
   * Test {@link Currency#getId()}.
   *
   * <p>Method under test: {@link Currency#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Long Currency.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new Currency().getId());
  }
}
