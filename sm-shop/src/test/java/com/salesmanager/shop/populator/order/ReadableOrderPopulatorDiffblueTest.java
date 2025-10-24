package com.salesmanager.shop.populator.order;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.reference.country.CountryService;
import com.salesmanager.core.business.services.reference.zone.ZoneService;
import com.salesmanager.shop.populator.store.ReadableMerchantStorePopulator;
import com.salesmanager.shop.utils.ImageFilePath;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ReadableOrderPopulator.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ReadableOrderPopulatorDiffblueTest {
  @MockBean private CountryService countryService;

  @MockBean(name = "img")
  private ImageFilePath imageFilePath;

  @MockBean private ReadableMerchantStorePopulator readableMerchantStorePopulator;

  @Autowired private ReadableOrderPopulator readableOrderPopulator;

  @MockBean private ZoneService zoneService;

  /**
   * Test {@link ReadableOrderPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableOrderPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.v0.ReadableOrder ReadableOrderPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(readableOrderPopulator.createTarget());
  }
}
