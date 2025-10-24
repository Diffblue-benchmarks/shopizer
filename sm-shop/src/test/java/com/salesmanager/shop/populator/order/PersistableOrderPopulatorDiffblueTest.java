package com.salesmanager.shop.populator.order;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.catalog.product.ProductRepository;
import com.salesmanager.core.business.repositories.catalog.product.attribute.ProductAttributeRepository;
import com.salesmanager.core.business.repositories.catalog.product.file.DigitalProductRepository;
import com.salesmanager.core.business.repositories.customer.CustomerRepository;
import com.salesmanager.core.business.repositories.reference.country.CountryRepository;
import com.salesmanager.core.business.repositories.reference.currency.CurrencyRepository;
import com.salesmanager.core.business.repositories.reference.zone.ZoneRepository;
import com.salesmanager.core.business.services.catalog.product.ProductService;
import com.salesmanager.core.business.services.catalog.product.ProductServiceImpl;
import com.salesmanager.core.business.services.catalog.product.attribute.ProductAttributeService;
import com.salesmanager.core.business.services.catalog.product.attribute.ProductAttributeServiceImpl;
import com.salesmanager.core.business.services.catalog.product.file.DigitalProductService;
import com.salesmanager.core.business.services.catalog.product.file.DigitalProductServiceImpl;
import com.salesmanager.core.business.services.customer.CustomerService;
import com.salesmanager.core.business.services.customer.CustomerServiceImpl;
import com.salesmanager.core.business.services.reference.country.CountryService;
import com.salesmanager.core.business.services.reference.country.CountryServiceImpl;
import com.salesmanager.core.business.services.reference.currency.CurrencyService;
import com.salesmanager.core.business.services.reference.currency.CurrencyServiceImpl;
import com.salesmanager.core.business.services.reference.zone.ZoneService;
import com.salesmanager.core.business.services.reference.zone.ZoneServiceImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableOrderPopulatorDiffblueTest {
  /**
   * Test {@link PersistableOrderPopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistableOrderPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.order.Order PersistableOrderPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new PersistableOrderPopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableOrderPopulator}
   *   <li>{@link PersistableOrderPopulator#setCountryService(CountryService)}
   *   <li>{@link PersistableOrderPopulator#setCurrencyService(CurrencyService)}
   *   <li>{@link PersistableOrderPopulator#setCustomerService(CustomerService)}
   *   <li>{@link PersistableOrderPopulator#setDigitalProductService(DigitalProductService)}
   *   <li>{@link PersistableOrderPopulator#setProductAttributeService(ProductAttributeService)}
   *   <li>{@link PersistableOrderPopulator#setProductService(ProductService)}
   *   <li>{@link PersistableOrderPopulator#setZoneService(ZoneService)}
   *   <li>{@link PersistableOrderPopulator#getCountryService()}
   *   <li>{@link PersistableOrderPopulator#getCurrencyService()}
   *   <li>{@link PersistableOrderPopulator#getCustomerService()}
   *   <li>{@link PersistableOrderPopulator#getDigitalProductService()}
   *   <li>{@link PersistableOrderPopulator#getProductAttributeService()}
   *   <li>{@link PersistableOrderPopulator#getProductService()}
   *   <li>{@link PersistableOrderPopulator#getZoneService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableOrderPopulator.<init>()",
    "CountryService PersistableOrderPopulator.getCountryService()",
    "CurrencyService PersistableOrderPopulator.getCurrencyService()",
    "CustomerService PersistableOrderPopulator.getCustomerService()",
    "DigitalProductService PersistableOrderPopulator.getDigitalProductService()",
    "ProductAttributeService PersistableOrderPopulator.getProductAttributeService()",
    "ProductService PersistableOrderPopulator.getProductService()",
    "ZoneService PersistableOrderPopulator.getZoneService()",
    "void PersistableOrderPopulator.setCountryService(CountryService)",
    "void PersistableOrderPopulator.setCurrencyService(CurrencyService)",
    "void PersistableOrderPopulator.setCustomerService(CustomerService)",
    "void PersistableOrderPopulator.setDigitalProductService(DigitalProductService)",
    "void PersistableOrderPopulator.setProductAttributeService(ProductAttributeService)",
    "void PersistableOrderPopulator.setProductService(ProductService)",
    "void PersistableOrderPopulator.setZoneService(ZoneService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableOrderPopulator actualPersistableOrderPopulator = new PersistableOrderPopulator();
    CountryServiceImpl countryService = new CountryServiceImpl(mock(CountryRepository.class));
    actualPersistableOrderPopulator.setCountryService(countryService);
    CurrencyServiceImpl currencyService = new CurrencyServiceImpl(mock(CurrencyRepository.class));
    actualPersistableOrderPopulator.setCurrencyService(currencyService);
    CustomerServiceImpl customerService = new CustomerServiceImpl(mock(CustomerRepository.class));
    actualPersistableOrderPopulator.setCustomerService(customerService);
    DigitalProductServiceImpl digitalProductService =
        new DigitalProductServiceImpl(mock(DigitalProductRepository.class));
    actualPersistableOrderPopulator.setDigitalProductService(digitalProductService);
    ProductAttributeServiceImpl productAttributeService =
        new ProductAttributeServiceImpl(mock(ProductAttributeRepository.class));
    actualPersistableOrderPopulator.setProductAttributeService(productAttributeService);
    ProductServiceImpl productService = new ProductServiceImpl(mock(ProductRepository.class));
    actualPersistableOrderPopulator.setProductService(productService);
    ZoneServiceImpl zoneService = new ZoneServiceImpl(mock(ZoneRepository.class));
    actualPersistableOrderPopulator.setZoneService(zoneService);
    CountryService actualCountryService = actualPersistableOrderPopulator.getCountryService();
    CurrencyService actualCurrencyService = actualPersistableOrderPopulator.getCurrencyService();
    CustomerService actualCustomerService = actualPersistableOrderPopulator.getCustomerService();
    DigitalProductService actualDigitalProductService =
        actualPersistableOrderPopulator.getDigitalProductService();
    ProductAttributeService actualProductAttributeService =
        actualPersistableOrderPopulator.getProductAttributeService();
    ProductService actualProductService = actualPersistableOrderPopulator.getProductService();
    ZoneService actualZoneService = actualPersistableOrderPopulator.getZoneService();

    // Assert
    assertTrue(actualProductService instanceof ProductServiceImpl);
    assertTrue(actualProductAttributeService instanceof ProductAttributeServiceImpl);
    assertTrue(actualDigitalProductService instanceof DigitalProductServiceImpl);
    assertTrue(actualCustomerService instanceof CustomerServiceImpl);
    assertTrue(actualCountryService instanceof CountryServiceImpl);
    assertTrue(actualCurrencyService instanceof CurrencyServiceImpl);
    assertTrue(actualZoneService instanceof ZoneServiceImpl);
    assertNull(actualPersistableOrderPopulator.getLocale());
    assertSame(productService, actualProductService);
    assertSame(productAttributeService, actualProductAttributeService);
    assertSame(digitalProductService, actualDigitalProductService);
    assertSame(customerService, actualCustomerService);
    assertSame(countryService, actualCountryService);
    assertSame(currencyService, actualCurrencyService);
    assertSame(zoneService, actualZoneService);
  }
}
