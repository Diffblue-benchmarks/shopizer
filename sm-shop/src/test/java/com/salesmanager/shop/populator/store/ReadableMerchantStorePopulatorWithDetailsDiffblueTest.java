package com.salesmanager.shop.populator.store;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.reference.country.CountryService;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.business.services.reference.zone.ZoneService;
import com.salesmanager.shop.utils.ImageFilePath;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ReadableMerchantStorePopulatorWithDetails.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ReadableMerchantStorePopulatorWithDetailsDiffblueTest {
  @MockBean private CountryService countryService;

  @MockBean(name = "img")
  private ImageFilePath imageFilePath;

  @MockBean private LanguageService languageService;

  @Autowired
  private ReadableMerchantStorePopulatorWithDetails readableMerchantStorePopulatorWithDetails;

  @MockBean private ZoneService zoneService;

  /**
   * Test {@link ReadableMerchantStorePopulatorWithDetails#createTarget()}.
   *
   * <p>Method under test: {@link ReadableMerchantStorePopulatorWithDetails#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.store.ReadableMerchantStore ReadableMerchantStorePopulatorWithDetails.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(readableMerchantStorePopulatorWithDetails.createTarget());
  }
}
