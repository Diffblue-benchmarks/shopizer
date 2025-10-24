package com.salesmanager.shop.populator.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.customer.CustomerEntity;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerEntityPopulatorDiffblueTest {
  /**
   * Test {@link CustomerEntityPopulator#createTarget()}.
   *
   * <p>Method under test: {@link CustomerEntityPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"CustomerEntity CustomerEntityPopulator.createTarget()"})
  public void testCreateTarget() {
    // Arrange and Act
    CustomerEntity actualCreateTargetResult = new CustomerEntityPopulator().createTarget();

    // Assert
    assertNull(actualCreateTargetResult.getBilling());
    assertNull(actualCreateTargetResult.getDelivery());
    assertNull(actualCreateTargetResult.getEmailAddress());
    assertNull(actualCreateTargetResult.getFirstName());
    assertNull(actualCreateTargetResult.getGender());
    assertNull(actualCreateTargetResult.getLanguage());
    assertNull(actualCreateTargetResult.getLastName());
    assertNull(actualCreateTargetResult.getProvider());
    assertNull(actualCreateTargetResult.getStoreCode());
    assertNull(actualCreateTargetResult.getUserName());
    assertEquals(0, actualCreateTargetResult.getRatingCount());
    assertEquals(0.0d, actualCreateTargetResult.getRating().doubleValue(), 0.0);
    assertEquals(0L, actualCreateTargetResult.getId().longValue());
  }

  /**
   * Test new {@link CustomerEntityPopulator} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link CustomerEntityPopulator}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerEntityPopulator.<init>()"})
  public void testNewCustomerEntityPopulator() {
    // Arrange, Act and Assert
    assertNull(new CustomerEntityPopulator().getLocale());
  }
}
