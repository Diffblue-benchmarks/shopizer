package com.salesmanager.shop.populator.store;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.reference.country.CountryRepository;
import com.salesmanager.core.business.repositories.reference.currency.CurrencyRepository;
import com.salesmanager.core.business.repositories.reference.language.LanguageRepository;
import com.salesmanager.core.business.repositories.reference.zone.ZoneRepository;
import com.salesmanager.core.business.services.merchant.MerchantStoreService;
import com.salesmanager.core.business.services.reference.country.CountryService;
import com.salesmanager.core.business.services.reference.country.CountryServiceImpl;
import com.salesmanager.core.business.services.reference.currency.CurrencyService;
import com.salesmanager.core.business.services.reference.currency.CurrencyServiceImpl;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.business.services.reference.language.LanguageServiceImpl;
import com.salesmanager.core.business.services.reference.zone.ZoneService;
import com.salesmanager.core.business.services.reference.zone.ZoneServiceImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {PersistableMerchantStorePopulator.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class PersistableMerchantStorePopulatorDiffblueTest {
  @MockBean private CountryService countryService;

  @MockBean private CurrencyService currencyService;

  @MockBean private LanguageService languageService;

  @MockBean private MerchantStoreService merchantStoreService;

  @Autowired private PersistableMerchantStorePopulator persistableMerchantStorePopulator;

  @MockBean private ZoneService zoneService;

  /**
   * Test {@link PersistableMerchantStorePopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistableMerchantStorePopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.merchant.MerchantStore PersistableMerchantStorePopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(persistableMerchantStorePopulator.createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link PersistableMerchantStorePopulator#setCountryService(CountryService)}
   *   <li>{@link PersistableMerchantStorePopulator#setCurrencyService(CurrencyService)}
   *   <li>{@link PersistableMerchantStorePopulator#setLanguageService(LanguageService)}
   *   <li>{@link PersistableMerchantStorePopulator#setZoneService(ZoneService)}
   *   <li>{@link PersistableMerchantStorePopulator#getCountryService()}
   *   <li>{@link PersistableMerchantStorePopulator#getCurrencyService()}
   *   <li>{@link PersistableMerchantStorePopulator#getLanguageService()}
   *   <li>{@link PersistableMerchantStorePopulator#getZoneService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "CountryService PersistableMerchantStorePopulator.getCountryService()",
    "CurrencyService PersistableMerchantStorePopulator.getCurrencyService()",
    "LanguageService PersistableMerchantStorePopulator.getLanguageService()",
    "ZoneService PersistableMerchantStorePopulator.getZoneService()",
    "void PersistableMerchantStorePopulator.setCountryService(CountryService)",
    "void PersistableMerchantStorePopulator.setCurrencyService(CurrencyService)",
    "void PersistableMerchantStorePopulator.setLanguageService(LanguageService)",
    "void PersistableMerchantStorePopulator.setZoneService(ZoneService)"
  })
  public void testGettersAndSetters() {
    // Arrange
    PersistableMerchantStorePopulator persistableMerchantStorePopulator =
        new PersistableMerchantStorePopulator();
    CountryServiceImpl countryService = new CountryServiceImpl(mock(CountryRepository.class));

    // Act
    persistableMerchantStorePopulator.setCountryService(countryService);
    CurrencyServiceImpl currencyService = new CurrencyServiceImpl(mock(CurrencyRepository.class));
    persistableMerchantStorePopulator.setCurrencyService(currencyService);
    LanguageServiceImpl languageService = new LanguageServiceImpl(mock(LanguageRepository.class));
    persistableMerchantStorePopulator.setLanguageService(languageService);
    ZoneServiceImpl zoneService = new ZoneServiceImpl(mock(ZoneRepository.class));
    persistableMerchantStorePopulator.setZoneService(zoneService);
    CountryService actualCountryService = persistableMerchantStorePopulator.getCountryService();
    CurrencyService actualCurrencyService = persistableMerchantStorePopulator.getCurrencyService();
    LanguageService actualLanguageService = persistableMerchantStorePopulator.getLanguageService();
    ZoneService actualZoneService = persistableMerchantStorePopulator.getZoneService();

    // Assert
    assertTrue(actualCountryService instanceof CountryServiceImpl);
    assertTrue(actualCurrencyService instanceof CurrencyServiceImpl);
    assertTrue(actualLanguageService instanceof LanguageServiceImpl);
    assertTrue(actualZoneService instanceof ZoneServiceImpl);
    assertSame(countryService, actualCountryService);
    assertSame(currencyService, actualCurrencyService);
    assertSame(languageService, actualLanguageService);
    assertSame(zoneService, actualZoneService);
  }
}
