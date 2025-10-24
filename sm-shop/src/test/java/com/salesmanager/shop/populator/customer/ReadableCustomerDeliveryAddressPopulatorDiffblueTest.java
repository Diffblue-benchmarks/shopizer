package com.salesmanager.shop.populator.customer;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.reference.country.CountryRepository;
import com.salesmanager.core.business.repositories.reference.zone.ZoneRepository;
import com.salesmanager.core.business.services.reference.country.CountryService;
import com.salesmanager.core.business.services.reference.country.CountryServiceImpl;
import com.salesmanager.core.business.services.reference.zone.ZoneService;
import com.salesmanager.core.business.services.reference.zone.ZoneServiceImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCustomerDeliveryAddressPopulatorDiffblueTest {
  /**
   * Test {@link ReadableCustomerDeliveryAddressPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableCustomerDeliveryAddressPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.customer.ReadableDelivery ReadableCustomerDeliveryAddressPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadableCustomerDeliveryAddressPopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCustomerDeliveryAddressPopulator}
   *   <li>{@link ReadableCustomerDeliveryAddressPopulator#setCountryService(CountryService)}
   *   <li>{@link ReadableCustomerDeliveryAddressPopulator#setZoneService(ZoneService)}
   *   <li>{@link ReadableCustomerDeliveryAddressPopulator#getCountryService()}
   *   <li>{@link ReadableCustomerDeliveryAddressPopulator#getZoneService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCustomerDeliveryAddressPopulator.<init>()",
    "CountryService ReadableCustomerDeliveryAddressPopulator.getCountryService()",
    "ZoneService ReadableCustomerDeliveryAddressPopulator.getZoneService()",
    "void ReadableCustomerDeliveryAddressPopulator.setCountryService(CountryService)",
    "void ReadableCustomerDeliveryAddressPopulator.setZoneService(ZoneService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCustomerDeliveryAddressPopulator actualReadableCustomerDeliveryAddressPopulator =
        new ReadableCustomerDeliveryAddressPopulator();
    CountryServiceImpl countryService = new CountryServiceImpl(mock(CountryRepository.class));
    actualReadableCustomerDeliveryAddressPopulator.setCountryService(countryService);
    ZoneServiceImpl zoneService = new ZoneServiceImpl(mock(ZoneRepository.class));
    actualReadableCustomerDeliveryAddressPopulator.setZoneService(zoneService);
    CountryService actualCountryService =
        actualReadableCustomerDeliveryAddressPopulator.getCountryService();
    ZoneService actualZoneService = actualReadableCustomerDeliveryAddressPopulator.getZoneService();

    // Assert
    assertTrue(actualCountryService instanceof CountryServiceImpl);
    assertTrue(actualZoneService instanceof ZoneServiceImpl);
    assertNull(actualReadableCustomerDeliveryAddressPopulator.getLocale());
    assertSame(countryService, actualCountryService);
    assertSame(zoneService, actualZoneService);
  }
}
