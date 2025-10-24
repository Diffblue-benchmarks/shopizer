package com.salesmanager.shop.populator.order;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.customer.CustomerService;
import com.salesmanager.core.business.services.reference.currency.CurrencyService;
import com.salesmanager.shop.populator.customer.CustomerPopulator;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {PersistableOrderApiPopulator.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class PersistableOrderApiPopulatorDiffblueTest {
  @MockBean private CurrencyService currencyService;

  @MockBean private CustomerPopulator customerPopulator;

  @MockBean private CustomerService customerService;

  @Autowired private PersistableOrderApiPopulator persistableOrderApiPopulator;

  /**
   * Test {@link PersistableOrderApiPopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistableOrderApiPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.order.Order PersistableOrderApiPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(persistableOrderApiPopulator.createTarget());
  }
}
