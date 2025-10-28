package com.salesmanager.core.business.services.payments;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.constants.Constants;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.payments.TransactionRepository;
import com.salesmanager.core.model.common.Billing;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.order.Order;
import com.salesmanager.core.model.order.OrderChannel;
import com.salesmanager.core.model.order.OrderType;
import com.salesmanager.core.model.order.orderstatus.OrderStatus;
import com.salesmanager.core.model.order.payment.CreditCard;
import com.salesmanager.core.model.payments.CreditCardType;
import com.salesmanager.core.model.payments.PaymentType;
import com.salesmanager.core.model.payments.Transaction;
import com.salesmanager.core.model.payments.TransactionType;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {TransactionServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class TransactionServiceImplDiffblueTest {
  @MockBean private TransactionRepository transactionRepository;

  @Autowired private TransactionServiceImpl transactionServiceImpl;

  /**
   * Test {@link TransactionServiceImpl#create(Transaction)} with {@code Transaction}.
   *
   * <ul>
   *   <li>Given {@code Json String}.
   *   <li>Then calls {@link Transaction#setDetails(String)}.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#create(Transaction)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void TransactionServiceImpl.create(Transaction)"})
  public void testCreateWithTransaction_givenJsonString_thenCallsSetDetails()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("Cc Cvv");
    creditCard.setCcExpires("Cc Expires");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("Cc Owner");

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone2);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(new GeoZone());
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country4);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(country3);
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(zone2);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(geoZone3);
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("Code");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("Domain Name");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("Store Logo");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("Storecity");
    parent.setStorename("Storename");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("Storestateprovince");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country6);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage2);
    parent2.setDomainName("Domain Name");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Invoice Template");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(parent);
    parent2.setRetailer(true);
    parent2.setSeizeunitcode("42");
    parent2.setStoreEmailAddress("42 Main St");
    parent2.setStoreLogo("Store Logo");
    parent2.setStoreTemplate("Store Template");
    parent2.setStoreaddress("42 Main St");
    parent2.setStorecity("Storecity");
    parent2.setStorename("Storename");
    parent2.setStorephone("6625550144");
    parent2.setStorepostalcode("Storepostalcode");
    parent2.setStores(new HashSet<>());
    parent2.setStorestateprovince("Storestateprovince");
    parent2.setUseCache(true);
    parent2.setWeightunitcode("42");
    parent2.setZone(zone3);

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country7);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(audit2);
    merchant.setCode("Code");
    merchant.setContinueshoppingurl("https://example.org/example");
    merchant.setCountry(country5);
    merchant.setCurrency(currency2);
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020-03-01");
    merchant.setDefaultLanguage(defaultLanguage);
    merchant.setDomainName("Domain Name");
    merchant.setId(1);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("Invoice Template");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(parent2);
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("42");
    merchant.setStoreEmailAddress("42 Main St");
    merchant.setStoreLogo("Store Logo");
    merchant.setStoreTemplate("Store Template");
    merchant.setStoreaddress("42 Main St");
    merchant.setStorecity("Storecity");
    merchant.setStorename("Storename");
    merchant.setStorephone("6625550144");
    merchant.setStorepostalcode("Storepostalcode");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("Storestateprovince");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("42");
    merchant.setZone(zone4);

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("42 Main St");
    order.setCustomerId(1L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(1L);
    order.setIpAddress("42 Main St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Constants.DEFAULT_LOCALE);
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("Payment Module Code");
    order.setPaymentType(PaymentType.CREDITCARD);
    order.setShippingModuleCode("Shipping Module Code");
    order.setShoppingCartCode("Shopping Cart Code");
    order.setStatus(OrderStatus.ORDERED);
    order.setTotal(new BigDecimal("2.3"));

    Transaction transaction = new Transaction();
    transaction.setAmount(new BigDecimal("2.3"));
    transaction.setAuditSection(audit);
    transaction.setDetails("Details");
    transaction.setId(1L);
    transaction.setOrder(order);
    transaction.setPaymentType(PaymentType.CREDITCARD);
    transaction.setTransactionDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    transaction.setTransactionDetails(new HashMap<>());
    transaction.setTransactionType(TransactionType.INIT);

    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.saveAndFlush(Mockito.<Transaction>any())).thenReturn(transaction);
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Transaction transaction2 = mock(Transaction.class);
    doNothing().when(transaction2).setDetails(Mockito.<String>any());
    when(transaction2.toJSONString()).thenReturn("Json String");

    // Act
    transactionServiceImpl.create(transaction2);

    // Assert
    verify(transaction2).setDetails("Json String");
    verify(transaction2).toJSONString();
    verify(transactionRepository).saveAndFlush(isA(Transaction.class));
  }

  /**
   * Test {@link TransactionServiceImpl#create(Transaction)} with {@code Transaction}.
   *
   * <ul>
   *   <li>Given space.
   *   <li>When {@link Transaction} {@link Transaction#toJSONString()} return space.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#create(Transaction)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void TransactionServiceImpl.create(Transaction)"})
  public void testCreateWithTransaction_givenSpace_whenTransactionToJSONStringReturnSpace()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("Cc Cvv");
    creditCard.setCcExpires("Cc Expires");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("Cc Owner");

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone2);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(new GeoZone());
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country4);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(country3);
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(zone2);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(geoZone3);
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("Code");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("Domain Name");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("Store Logo");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("Storecity");
    parent.setStorename("Storename");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("Storestateprovince");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country6);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage2);
    parent2.setDomainName("Domain Name");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Invoice Template");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(parent);
    parent2.setRetailer(true);
    parent2.setSeizeunitcode("42");
    parent2.setStoreEmailAddress("42 Main St");
    parent2.setStoreLogo("Store Logo");
    parent2.setStoreTemplate("Store Template");
    parent2.setStoreaddress("42 Main St");
    parent2.setStorecity("Storecity");
    parent2.setStorename("Storename");
    parent2.setStorephone("6625550144");
    parent2.setStorepostalcode("Storepostalcode");
    parent2.setStores(new HashSet<>());
    parent2.setStorestateprovince("Storestateprovince");
    parent2.setUseCache(true);
    parent2.setWeightunitcode("42");
    parent2.setZone(zone3);

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country7);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(audit2);
    merchant.setCode("Code");
    merchant.setContinueshoppingurl("https://example.org/example");
    merchant.setCountry(country5);
    merchant.setCurrency(currency2);
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020-03-01");
    merchant.setDefaultLanguage(defaultLanguage);
    merchant.setDomainName("Domain Name");
    merchant.setId(1);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("Invoice Template");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(parent2);
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("42");
    merchant.setStoreEmailAddress("42 Main St");
    merchant.setStoreLogo("Store Logo");
    merchant.setStoreTemplate("Store Template");
    merchant.setStoreaddress("42 Main St");
    merchant.setStorecity("Storecity");
    merchant.setStorename("Storename");
    merchant.setStorephone("6625550144");
    merchant.setStorepostalcode("Storepostalcode");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("Storestateprovince");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("42");
    merchant.setZone(zone4);

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("42 Main St");
    order.setCustomerId(1L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(1L);
    order.setIpAddress("42 Main St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Constants.DEFAULT_LOCALE);
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("Payment Module Code");
    order.setPaymentType(PaymentType.CREDITCARD);
    order.setShippingModuleCode("Shipping Module Code");
    order.setShoppingCartCode("Shopping Cart Code");
    order.setStatus(OrderStatus.ORDERED);
    order.setTotal(new BigDecimal("2.3"));

    Transaction transaction = new Transaction();
    transaction.setAmount(new BigDecimal("2.3"));
    transaction.setAuditSection(audit);
    transaction.setDetails("Details");
    transaction.setId(1L);
    transaction.setOrder(order);
    transaction.setPaymentType(PaymentType.CREDITCARD);
    transaction.setTransactionDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    transaction.setTransactionDetails(new HashMap<>());
    transaction.setTransactionType(TransactionType.INIT);

    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.saveAndFlush(Mockito.<Transaction>any())).thenReturn(transaction);
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Transaction transaction2 = mock(Transaction.class);
    when(transaction2.toJSONString()).thenReturn(" ");

    // Act
    transactionServiceImpl.create(transaction2);

    // Assert
    verify(transaction2).toJSONString();
    verify(transactionRepository).saveAndFlush(isA(Transaction.class));
  }

  /**
   * Test {@link TransactionServiceImpl#listTransactions(Order)} with {@code order}.
   *
   * <ul>
   *   <li>Given {@link AuditSection} (default constructor) ModifiedBy is {@code Jan 1, 2020 9:00am
   *       GMT+0100}.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#listTransactions(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List TransactionServiceImpl.listTransactions(Order)"})
  public void testListTransactionsWithOrder_givenAuditSectionModifiedByIsJan12020900amGmt0100()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(new GeoZone());
    country.setId(2);
    country.setIsoCode("42");
    country.setName("42");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("42");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(2L);
    zone.setName("42");

    Billing billing = new Billing();
    billing.setAddress("17 High St");
    billing.setCity("London");
    billing.setCompany("42");
    billing.setCountry(country);
    billing.setFirstName("John");
    billing.setLastName("Smith");
    billing.setLatitude("42");
    billing.setLongitude("42");
    billing.setPostalCode("42");
    billing.setState("State");
    billing.setTelephone("8605550118");
    billing.setZone(zone);

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.VISA);
    creditCard.setCcCvv("42");
    creditCard.setCcExpires("42");
    creditCard.setCcNumber("Cc Number");
    creditCard.setCcOwner("42");

    Currency currency = new Currency();
    currency.setId(2L);
    currency.setName("42");
    currency.setSupported(true);

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(2);
    country2.setIsoCode("42");
    country2.setName("42");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("42");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(2L);
    zone2.setName("42");

    Delivery delivery = new Delivery();
    delivery.setAddress("17 High St");
    delivery.setCity("London");
    delivery.setCompany("42");
    delivery.setCountry(country2);
    delivery.setFirstName("John");
    delivery.setLastName("Smith");
    delivery.setLatitude("42");
    delivery.setLongitude("42");
    delivery.setPostalCode("42");
    delivery.setState("State");
    delivery.setTelephone("8605550118");
    delivery.setZone(zone2);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(2);
    country3.setIsoCode("42");
    country3.setName("42");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(2L);
    currency2.setName("42");
    currency2.setSupported(true);

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(new AuditSection());
    defaultLanguage.setCode("42");
    defaultLanguage.setId(2);
    defaultLanguage.setSortOrder(-1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("42");
    parent.setContinueshoppingurl("Continueshoppingurl");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020/03/01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("42");
    parent.setId(2);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("42");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("");
    parent.setStoreEmailAddress("17 High St");
    parent.setStoreLogo("42");
    parent.setStoreTemplate("42");
    parent.setStoreaddress("17 High St");
    parent.setStorecity("42");
    parent.setStorename("42");
    parent.setStorephone("8605550118");
    parent.setStorepostalcode("42");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("42");
    parent.setUseCache(true);
    parent.setWeightunitcode("");
    parent.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("42");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(2L);
    zone3.setName("42");

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(audit2);
    merchant.setCode("42");
    merchant.setContinueshoppingurl("Continueshoppingurl");
    merchant.setCountry(country3);
    merchant.setCurrency(currency2);
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020/03/01");
    merchant.setDefaultLanguage(defaultLanguage);
    merchant.setDomainName("42");
    merchant.setId(2);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("42");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(parent);
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("");
    merchant.setStoreEmailAddress("17 High St");
    merchant.setStoreLogo("42");
    merchant.setStoreTemplate("42");
    merchant.setStoreaddress("17 High St");
    merchant.setStorecity("42");
    merchant.setStorename("42");
    merchant.setStorephone("8605550118");
    merchant.setStorepostalcode("42");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("42");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("");
    merchant.setZone(zone3);

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("17 High St");
    order.setCustomerId(2L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(2L);
    order.setIpAddress("17 High St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Constants.DEFAULT_LOCALE);
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("42");
    order.setPaymentType(PaymentType.FREE);
    order.setShippingModuleCode("42");
    order.setShoppingCartCode("42");
    order.setStatus(OrderStatus.PROCESSED);
    order.setTotal(new BigDecimal("2.3"));

    Transaction transaction = new Transaction();
    transaction.setAmount(new BigDecimal("2.3"));
    transaction.setAuditSection(audit);
    transaction.setDetails("42");
    transaction.setId(2L);
    transaction.setOrder(order);
    transaction.setPaymentType(PaymentType.FREE);
    transaction.setTransactionDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    transaction.setTransactionDetails(new HashMap<>());
    transaction.setTransactionType(TransactionType.AUTHORIZE);

    ArrayList<Transaction> transactionList = new ArrayList<>();
    transactionList.add(transaction);
    transactionList.addAll(1, new ArrayList<>());

    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenReturn(transactionList);
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order2 = mock(Order.class);
    when(order2.getId()).thenReturn(1L);

    // Act and Assert
    assertThrows(ServiceException.class, () -> transactionServiceImpl.listTransactions(order2));
    verify(transactionRepository).findByOrder(1L);
    verify(order2).getId();
  }

  /**
   * Test {@link TransactionServiceImpl#listTransactions(Order)} with {@code order}.
   *
   * <ul>
   *   <li>Given {@link AuditSection} (default constructor) ModifiedBy is {@code JaneDoe}.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#listTransactions(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List TransactionServiceImpl.listTransactions(Order)"})
  public void testListTransactionsWithOrder_givenAuditSectionModifiedByIsJaneDoe()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(new GeoZone());
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("Cc Cvv");
    creditCard.setCcExpires("Cc Expires");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("Cc Owner");

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(country2);
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(zone2);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(new AuditSection());
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("Code");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("Domain Name");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("Store Logo");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("Storecity");
    parent.setStorename("Storename");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("Storestateprovince");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(audit2);
    merchant.setCode("Code");
    merchant.setContinueshoppingurl("https://example.org/example");
    merchant.setCountry(country3);
    merchant.setCurrency(currency2);
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020-03-01");
    merchant.setDefaultLanguage(defaultLanguage);
    merchant.setDomainName("Domain Name");
    merchant.setId(1);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("Invoice Template");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(parent);
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("42");
    merchant.setStoreEmailAddress("42 Main St");
    merchant.setStoreLogo("Store Logo");
    merchant.setStoreTemplate("Store Template");
    merchant.setStoreaddress("42 Main St");
    merchant.setStorecity("Storecity");
    merchant.setStorename("Storename");
    merchant.setStorephone("6625550144");
    merchant.setStorepostalcode("Storepostalcode");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("Storestateprovince");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("42");
    merchant.setZone(zone3);

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("42 Main St");
    order.setCustomerId(1L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(1L);
    order.setIpAddress("42 Main St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Constants.DEFAULT_LOCALE);
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("Payment Module Code");
    order.setPaymentType(PaymentType.CREDITCARD);
    order.setShippingModuleCode("Shipping Module Code");
    order.setShoppingCartCode("Shopping Cart Code");
    order.setStatus(OrderStatus.ORDERED);
    order.setTotal(new BigDecimal("2.3"));

    Transaction transaction = new Transaction();
    transaction.setAmount(new BigDecimal("2.3"));
    transaction.setAuditSection(audit);
    transaction.setDetails("Details");
    transaction.setId(1L);
    transaction.setOrder(order);
    transaction.setPaymentType(PaymentType.CREDITCARD);
    transaction.setTransactionDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    transaction.setTransactionDetails(new HashMap<>());
    transaction.setTransactionType(TransactionType.INIT);

    ArrayList<Transaction> transactionList = new ArrayList<>();
    transactionList.add(transaction);

    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenReturn(transactionList);
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order2 = mock(Order.class);
    when(order2.getId()).thenReturn(1L);

    // Act and Assert
    assertThrows(ServiceException.class, () -> transactionServiceImpl.listTransactions(order2));
    verify(transactionRepository).findByOrder(1L);
    verify(order2).getId();
  }

  /**
   * Test {@link TransactionServiceImpl#listTransactions(Order)} with {@code order}.
   *
   * <ul>
   *   <li>Then return {@link ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#listTransactions(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List TransactionServiceImpl.listTransactions(Order)"})
  public void testListTransactionsWithOrder_thenReturnArrayList() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("Modified By");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(new GeoZone());
    country.setId(3);
    country.setIsoCode("");
    country.setName("");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(3L);
    zone.setName("");

    Billing billing = new Billing();
    billing.setAddress("11 Station Rd");
    billing.setCity("City");
    billing.setCompany("");
    billing.setCountry(country);
    billing.setFirstName("Albert");
    billing.setLastName("Einstein");
    billing.setLatitude("");
    billing.setLongitude("");
    billing.setPostalCode("");
    billing.setState("42");
    billing.setTelephone("+44 1865 4960636");
    billing.setZone(zone);

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.MASTERCARD);
    creditCard.setCcCvv("");
    creditCard.setCcExpires("");
    creditCard.setCcNumber("");
    creditCard.setCcOwner("");

    Currency currency = new Currency();
    currency.setId(3L);
    currency.setName("");
    currency.setSupported(true);

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(3);
    country2.setIsoCode("");
    country2.setName("");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(3L);
    zone2.setName("");

    Delivery delivery = new Delivery();
    delivery.setAddress("11 Station Rd");
    delivery.setCity("City");
    delivery.setCompany("");
    delivery.setCountry(country2);
    delivery.setFirstName("Albert");
    delivery.setLastName("Einstein");
    delivery.setLatitude("");
    delivery.setLongitude("");
    delivery.setPostalCode("");
    delivery.setState("42");
    delivery.setTelephone("+44 1865 4960636");
    delivery.setZone(zone2);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("Modified By");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(3);
    country3.setIsoCode("");
    country3.setName("");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(3L);
    currency2.setName("");
    currency2.setSupported(true);

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(new AuditSection());
    defaultLanguage.setCode("");
    defaultLanguage.setId(3);
    defaultLanguage.setSortOrder(Integer.MIN_VALUE);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("");
    parent.setContinueshoppingurl("42");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("20200301");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("");
    parent.setId(3);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("UU");
    parent.setStoreEmailAddress("11 Station Rd");
    parent.setStoreLogo("");
    parent.setStoreTemplate("");
    parent.setStoreaddress("11 Station Rd");
    parent.setStorecity("");
    parent.setStorename("");
    parent.setStorephone("+44 1865 4960636");
    parent.setStorepostalcode("");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("");
    parent.setUseCache(true);
    parent.setWeightunitcode("UU");
    parent.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(3L);
    zone3.setName("");

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(audit2);
    merchant.setCode("");
    merchant.setContinueshoppingurl("42");
    merchant.setCountry(country3);
    merchant.setCurrency(currency2);
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("20200301");
    merchant.setDefaultLanguage(defaultLanguage);
    merchant.setDomainName("");
    merchant.setId(3);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(parent);
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("UU");
    merchant.setStoreEmailAddress("11 Station Rd");
    merchant.setStoreLogo("");
    merchant.setStoreTemplate("");
    merchant.setStoreaddress("11 Station Rd");
    merchant.setStorecity("");
    merchant.setStorename("");
    merchant.setStorephone("+44 1865 4960636");
    merchant.setStorepostalcode("");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("UU");
    merchant.setZone(zone3);

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("11 Station Rd");
    order.setCustomerId(3L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(3L);
    order.setIpAddress("11 Station Rd");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Constants.DEFAULT_LOCALE);
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("");
    order.setPaymentType(PaymentType.COD);
    order.setShippingModuleCode("");
    order.setShoppingCartCode("");
    order.setStatus(OrderStatus.DELIVERED);
    order.setTotal(new BigDecimal("2.3"));

    Transaction transaction = new Transaction();
    transaction.setAmount(new BigDecimal("2.3"));
    transaction.setAuditSection(audit);
    transaction.setDetails("");
    transaction.setId(3L);
    transaction.setOrder(order);
    transaction.setPaymentType(PaymentType.COD);
    transaction.setTransactionDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    transaction.setTransactionDetails(new HashMap<>());
    transaction.setTransactionType(TransactionType.CAPTURE);

    ArrayList<Transaction> transactionList = new ArrayList<>();
    transactionList.add(transaction);
    transactionList.addAll(new ArrayList<>());

    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenReturn(transactionList);
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order2 = mock(Order.class);
    when(order2.getId()).thenReturn(1L);

    // Act
    List<Transaction> actualListTransactionsResult =
        transactionServiceImpl.listTransactions(order2);

    // Assert
    verify(transactionRepository).findByOrder(1L);
    verify(order2).getId();
    assertSame(transactionList, actualListTransactionsResult);
  }

  /**
   * Test {@link TransactionServiceImpl#listTransactions(Order)} with {@code order}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#listTransactions(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List TransactionServiceImpl.listTransactions(Order)"})
  public void testListTransactionsWithOrder_thenReturnEmpty() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenReturn(new ArrayList<>());
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order = mock(Order.class);
    when(order.getId()).thenReturn(1L);

    // Act
    List<Transaction> actualListTransactionsResult = transactionServiceImpl.listTransactions(order);

    // Assert
    verify(transactionRepository).findByOrder(1L);
    verify(order).getId();
    assertTrue(actualListTransactionsResult.isEmpty());
  }

  /**
   * Test {@link TransactionServiceImpl#listTransactions(Order)} with {@code order}.
   *
   * <ul>
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#listTransactions(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List TransactionServiceImpl.listTransactions(Order)"})
  public void testListTransactionsWithOrder_thenThrowRuntimeException() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenThrow(new RuntimeException());
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order = mock(Order.class);
    when(order.getId()).thenReturn(1L);

    // Act and Assert
    assertThrows(RuntimeException.class, () -> transactionServiceImpl.listTransactions(order));
    verify(transactionRepository).findByOrder(1L);
    verify(order).getId();
  }

  /**
   * Test {@link TransactionServiceImpl#listTransactions(Date, Date)} with {@code startDate}, {@code
   * endDate}.
   *
   * <p>Method under test: {@link TransactionServiceImpl#listTransactions(Date, Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List TransactionServiceImpl.listTransactions(Date, Date)"})
  public void testListTransactionsWithStartDateEndDate() throws ServiceException {
    // Arrange
    when(transactionRepository.findByDates(Mockito.<Date>any(), Mockito.<Date>any()))
        .thenReturn(new ArrayList<>());
    Date startDate =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());

    // Act
    List<Transaction> actualListTransactionsResult =
        transactionServiceImpl.listTransactions(
            startDate,
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    // Assert
    verify(transactionRepository).findByDates(isA(Date.class), isA(Date.class));
    assertTrue(actualListTransactionsResult.isEmpty());
  }

  /**
   * Test {@link TransactionServiceImpl#lastTransaction(Order, MerchantStore)}.
   *
   * <ul>
   *   <li>Then return {@link Transaction} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#lastTransaction(Order, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Transaction TransactionServiceImpl.lastTransaction(Order, MerchantStore)"})
  public void testLastTransaction_thenReturnTransaction() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(new GeoZone());
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("Cc Cvv");
    creditCard.setCcExpires("Cc Expires");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("Cc Owner");

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(country2);
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(zone2);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(new AuditSection());
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("Code");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("Domain Name");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("Store Logo");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("Storecity");
    parent.setStorename("Storename");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("Storestateprovince");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(audit2);
    merchant.setCode("Code");
    merchant.setContinueshoppingurl("https://example.org/example");
    merchant.setCountry(country3);
    merchant.setCurrency(currency2);
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020-03-01");
    merchant.setDefaultLanguage(defaultLanguage);
    merchant.setDomainName("Domain Name");
    merchant.setId(1);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("Invoice Template");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(parent);
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("42");
    merchant.setStoreEmailAddress("42 Main St");
    merchant.setStoreLogo("Store Logo");
    merchant.setStoreTemplate("Store Template");
    merchant.setStoreaddress("42 Main St");
    merchant.setStorecity("Storecity");
    merchant.setStorename("Storename");
    merchant.setStorephone("6625550144");
    merchant.setStorepostalcode("Storepostalcode");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("Storestateprovince");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("42");
    merchant.setZone(zone3);

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("42 Main St");
    order.setCustomerId(1L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(1L);
    order.setIpAddress("42 Main St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Constants.DEFAULT_LOCALE);
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("Payment Module Code");
    order.setPaymentType(PaymentType.CREDITCARD);
    order.setShippingModuleCode("Shipping Module Code");
    order.setShoppingCartCode("Shopping Cart Code");
    order.setStatus(OrderStatus.ORDERED);
    order.setTotal(new BigDecimal("2.3"));

    Transaction transaction = new Transaction();
    transaction.setAmount(new BigDecimal("2.3"));
    transaction.setAuditSection(audit);
    transaction.setDetails("Details");
    transaction.setId(1L);
    transaction.setOrder(order);
    transaction.setPaymentType(PaymentType.CREDITCARD);
    transaction.setTransactionDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    transaction.setTransactionDetails(new HashMap<>());
    transaction.setTransactionType(TransactionType.INIT);

    ArrayList<Transaction> transactionList = new ArrayList<>();
    transactionList.add(transaction);

    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenReturn(transactionList);
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order2 = mock(Order.class);
    when(order2.getId()).thenReturn(1L);

    // Act
    Transaction actualLastTransactionResult =
        transactionServiceImpl.lastTransaction(order2, mock(MerchantStore.class));

    // Assert
    verify(transactionRepository).findByOrder(1L);
    verify(order2).getId();
    assertSame(transaction, actualLastTransactionResult);
  }

  /**
   * Test {@link TransactionServiceImpl#getCapturableTransaction(Order)}.
   *
   * <ul>
   *   <li>Given {@link AuditSection} (default constructor) ModifiedBy is {@code JaneDoe}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#getCapturableTransaction(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Transaction TransactionServiceImpl.getCapturableTransaction(Order)"})
  public void testGetCapturableTransaction_givenAuditSectionModifiedByIsJaneDoe_thenReturnNull()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(new GeoZone());
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("Cc Cvv");
    creditCard.setCcExpires("Cc Expires");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("Cc Owner");

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(country2);
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(zone2);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(new AuditSection());
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("Code");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("Domain Name");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("Store Logo");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("Storecity");
    parent.setStorename("Storename");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("Storestateprovince");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(audit2);
    merchant.setCode("Code");
    merchant.setContinueshoppingurl("https://example.org/example");
    merchant.setCountry(country3);
    merchant.setCurrency(currency2);
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020-03-01");
    merchant.setDefaultLanguage(defaultLanguage);
    merchant.setDomainName("Domain Name");
    merchant.setId(1);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("Invoice Template");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(parent);
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("42");
    merchant.setStoreEmailAddress("42 Main St");
    merchant.setStoreLogo("Store Logo");
    merchant.setStoreTemplate("Store Template");
    merchant.setStoreaddress("42 Main St");
    merchant.setStorecity("Storecity");
    merchant.setStorename("Storename");
    merchant.setStorephone("6625550144");
    merchant.setStorepostalcode("Storepostalcode");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("Storestateprovince");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("42");
    merchant.setZone(zone3);

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("42 Main St");
    order.setCustomerId(1L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(1L);
    order.setIpAddress("42 Main St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Constants.DEFAULT_LOCALE);
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("Payment Module Code");
    order.setPaymentType(PaymentType.CREDITCARD);
    order.setShippingModuleCode("Shipping Module Code");
    order.setShoppingCartCode("Shopping Cart Code");
    order.setStatus(OrderStatus.ORDERED);
    order.setTotal(new BigDecimal("2.3"));

    Transaction transaction = new Transaction();
    transaction.setAmount(new BigDecimal("2.3"));
    transaction.setAuditSection(audit);
    transaction.setDetails("Details");
    transaction.setId(1L);
    transaction.setOrder(order);
    transaction.setPaymentType(PaymentType.CREDITCARD);
    transaction.setTransactionDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    transaction.setTransactionDetails(new HashMap<>());
    transaction.setTransactionType(TransactionType.INIT);

    ArrayList<Transaction> transactionList = new ArrayList<>();
    transactionList.add(transaction);

    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenReturn(transactionList);
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order2 = mock(Order.class);
    when(order2.getId()).thenReturn(1L);

    // Act
    Transaction actualCapturableTransaction =
        transactionServiceImpl.getCapturableTransaction(order2);

    // Assert
    verify(transactionRepository).findByOrder(1L);
    verify(order2).getId();
    assertNull(actualCapturableTransaction);
  }

  /**
   * Test {@link TransactionServiceImpl#getCapturableTransaction(Order)}.
   *
   * <ul>
   *   <li>Given {@link AuditSection} (default constructor) ModifiedBy is {@code Modified By}.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#getCapturableTransaction(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Transaction TransactionServiceImpl.getCapturableTransaction(Order)"})
  public void testGetCapturableTransaction_givenAuditSectionModifiedByIsModifiedBy()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("Modified By");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(new GeoZone());
    country.setId(3);
    country.setIsoCode("");
    country.setName("");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(3L);
    zone.setName("");

    Billing billing = new Billing();
    billing.setAddress("11 Station Rd");
    billing.setCity("City");
    billing.setCompany("");
    billing.setCountry(country);
    billing.setFirstName("Albert");
    billing.setLastName("Einstein");
    billing.setLatitude("");
    billing.setLongitude("");
    billing.setPostalCode("");
    billing.setState("42");
    billing.setTelephone("+44 1865 4960636");
    billing.setZone(zone);

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.MASTERCARD);
    creditCard.setCcCvv("");
    creditCard.setCcExpires("");
    creditCard.setCcNumber("");
    creditCard.setCcOwner("");

    Currency currency = new Currency();
    currency.setId(3L);
    currency.setName("");
    currency.setSupported(true);

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(3);
    country2.setIsoCode("");
    country2.setName("");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(3L);
    zone2.setName("");

    Delivery delivery = new Delivery();
    delivery.setAddress("11 Station Rd");
    delivery.setCity("City");
    delivery.setCompany("");
    delivery.setCountry(country2);
    delivery.setFirstName("Albert");
    delivery.setLastName("Einstein");
    delivery.setLatitude("");
    delivery.setLongitude("");
    delivery.setPostalCode("");
    delivery.setState("42");
    delivery.setTelephone("+44 1865 4960636");
    delivery.setZone(zone2);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("Modified By");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(3);
    country3.setIsoCode("");
    country3.setName("");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(3L);
    currency2.setName("");
    currency2.setSupported(true);

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(new AuditSection());
    defaultLanguage.setCode("");
    defaultLanguage.setId(3);
    defaultLanguage.setSortOrder(Integer.MIN_VALUE);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("");
    parent.setContinueshoppingurl("42");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("20200301");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("");
    parent.setId(3);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("UU");
    parent.setStoreEmailAddress("11 Station Rd");
    parent.setStoreLogo("");
    parent.setStoreTemplate("");
    parent.setStoreaddress("11 Station Rd");
    parent.setStorecity("");
    parent.setStorename("");
    parent.setStorephone("+44 1865 4960636");
    parent.setStorepostalcode("");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("");
    parent.setUseCache(true);
    parent.setWeightunitcode("UU");
    parent.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(3L);
    zone3.setName("");

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(audit2);
    merchant.setCode("");
    merchant.setContinueshoppingurl("42");
    merchant.setCountry(country3);
    merchant.setCurrency(currency2);
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("20200301");
    merchant.setDefaultLanguage(defaultLanguage);
    merchant.setDomainName("");
    merchant.setId(3);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(parent);
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("UU");
    merchant.setStoreEmailAddress("11 Station Rd");
    merchant.setStoreLogo("");
    merchant.setStoreTemplate("");
    merchant.setStoreaddress("11 Station Rd");
    merchant.setStorecity("");
    merchant.setStorename("");
    merchant.setStorephone("+44 1865 4960636");
    merchant.setStorepostalcode("");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("UU");
    merchant.setZone(zone3);

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("11 Station Rd");
    order.setCustomerId(3L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(3L);
    order.setIpAddress("11 Station Rd");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Constants.DEFAULT_LOCALE);
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("");
    order.setPaymentType(PaymentType.COD);
    order.setShippingModuleCode("");
    order.setShoppingCartCode("");
    order.setStatus(OrderStatus.DELIVERED);
    order.setTotal(new BigDecimal("2.3"));

    Transaction transaction = new Transaction();
    transaction.setAmount(new BigDecimal("2.3"));
    transaction.setAuditSection(audit);
    transaction.setDetails("");
    transaction.setId(3L);
    transaction.setOrder(order);
    transaction.setPaymentType(PaymentType.COD);
    transaction.setTransactionDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    transaction.setTransactionDetails(new HashMap<>());
    transaction.setTransactionType(TransactionType.CAPTURE);

    ArrayList<Transaction> transactionList = new ArrayList<>();
    transactionList.add(transaction);
    transactionList.addAll(new ArrayList<>());

    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenReturn(transactionList);
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order2 = mock(Order.class);
    when(order2.getId()).thenReturn(1L);

    // Act
    Transaction actualCapturableTransaction =
        transactionServiceImpl.getCapturableTransaction(order2);

    // Assert
    verify(transactionRepository).findByOrder(1L);
    verify(order2).getId();
    assertNull(actualCapturableTransaction);
  }

  /**
   * Test {@link TransactionServiceImpl#getCapturableTransaction(Order)}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#getCapturableTransaction(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Transaction TransactionServiceImpl.getCapturableTransaction(Order)"})
  public void testGetCapturableTransaction_thenReturnNull() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenReturn(new ArrayList<>());
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order = mock(Order.class);
    when(order.getId()).thenReturn(1L);

    // Act
    Transaction actualCapturableTransaction =
        transactionServiceImpl.getCapturableTransaction(order);

    // Assert
    verify(transactionRepository).findByOrder(1L);
    verify(order).getId();
    assertNull(actualCapturableTransaction);
  }

  /**
   * Test {@link TransactionServiceImpl#getCapturableTransaction(Order)}.
   *
   * <ul>
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#getCapturableTransaction(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Transaction TransactionServiceImpl.getCapturableTransaction(Order)"})
  public void testGetCapturableTransaction_thenThrowRuntimeException() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenThrow(new RuntimeException());
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order = mock(Order.class);
    when(order.getId()).thenReturn(1L);

    // Act and Assert
    assertThrows(
        RuntimeException.class, () -> transactionServiceImpl.getCapturableTransaction(order));
    verify(transactionRepository).findByOrder(1L);
    verify(order).getId();
  }

  /**
   * Test {@link TransactionServiceImpl#getCapturableTransaction(Order)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#getCapturableTransaction(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Transaction TransactionServiceImpl.getCapturableTransaction(Order)"})
  public void testGetCapturableTransaction_thenThrowServiceException() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(new GeoZone());
    country.setId(2);
    country.setIsoCode("42");
    country.setName("42");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("42");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(2L);
    zone.setName("42");

    Billing billing = new Billing();
    billing.setAddress("17 High St");
    billing.setCity("London");
    billing.setCompany("42");
    billing.setCountry(country);
    billing.setFirstName("John");
    billing.setLastName("Smith");
    billing.setLatitude("42");
    billing.setLongitude("42");
    billing.setPostalCode("42");
    billing.setState("State");
    billing.setTelephone("8605550118");
    billing.setZone(zone);

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.VISA);
    creditCard.setCcCvv("42");
    creditCard.setCcExpires("42");
    creditCard.setCcNumber("Cc Number");
    creditCard.setCcOwner("42");

    Currency currency = new Currency();
    currency.setId(2L);
    currency.setName("42");
    currency.setSupported(true);

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(2);
    country2.setIsoCode("42");
    country2.setName("42");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("42");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(2L);
    zone2.setName("42");

    Delivery delivery = new Delivery();
    delivery.setAddress("17 High St");
    delivery.setCity("London");
    delivery.setCompany("42");
    delivery.setCountry(country2);
    delivery.setFirstName("John");
    delivery.setLastName("Smith");
    delivery.setLatitude("42");
    delivery.setLongitude("42");
    delivery.setPostalCode("42");
    delivery.setState("State");
    delivery.setTelephone("8605550118");
    delivery.setZone(zone2);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(2);
    country3.setIsoCode("42");
    country3.setName("42");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(2L);
    currency2.setName("42");
    currency2.setSupported(true);

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(new AuditSection());
    defaultLanguage.setCode("42");
    defaultLanguage.setId(2);
    defaultLanguage.setSortOrder(-1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("42");
    parent.setContinueshoppingurl("Continueshoppingurl");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020/03/01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("42");
    parent.setId(2);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("42");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("");
    parent.setStoreEmailAddress("17 High St");
    parent.setStoreLogo("42");
    parent.setStoreTemplate("42");
    parent.setStoreaddress("17 High St");
    parent.setStorecity("42");
    parent.setStorename("42");
    parent.setStorephone("8605550118");
    parent.setStorepostalcode("42");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("42");
    parent.setUseCache(true);
    parent.setWeightunitcode("");
    parent.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("42");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(2L);
    zone3.setName("42");

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(audit2);
    merchant.setCode("42");
    merchant.setContinueshoppingurl("Continueshoppingurl");
    merchant.setCountry(country3);
    merchant.setCurrency(currency2);
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020/03/01");
    merchant.setDefaultLanguage(defaultLanguage);
    merchant.setDomainName("42");
    merchant.setId(2);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("42");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(parent);
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("");
    merchant.setStoreEmailAddress("17 High St");
    merchant.setStoreLogo("42");
    merchant.setStoreTemplate("42");
    merchant.setStoreaddress("17 High St");
    merchant.setStorecity("42");
    merchant.setStorename("42");
    merchant.setStorephone("8605550118");
    merchant.setStorepostalcode("42");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("42");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("");
    merchant.setZone(zone3);

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("17 High St");
    order.setCustomerId(2L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(2L);
    order.setIpAddress("17 High St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Constants.DEFAULT_LOCALE);
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("42");
    order.setPaymentType(PaymentType.FREE);
    order.setShippingModuleCode("42");
    order.setShoppingCartCode("42");
    order.setStatus(OrderStatus.PROCESSED);
    order.setTotal(new BigDecimal("2.3"));

    Transaction transaction = new Transaction();
    transaction.setAmount(new BigDecimal("2.3"));
    transaction.setAuditSection(audit);
    transaction.setDetails("42");
    transaction.setId(2L);
    transaction.setOrder(order);
    transaction.setPaymentType(PaymentType.FREE);
    transaction.setTransactionDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    transaction.setTransactionDetails(new HashMap<>());
    transaction.setTransactionType(TransactionType.AUTHORIZE);

    ArrayList<Transaction> transactionList = new ArrayList<>();
    transactionList.add(transaction);
    transactionList.addAll(1, new ArrayList<>());

    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenReturn(transactionList);
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order2 = mock(Order.class);
    when(order2.getId()).thenReturn(1L);

    // Act and Assert
    assertThrows(
        ServiceException.class, () -> transactionServiceImpl.getCapturableTransaction(order2));
    verify(transactionRepository).findByOrder(1L);
    verify(order2).getId();
  }

  /**
   * Test {@link TransactionServiceImpl#getRefundableTransaction(Order)}.
   *
   * <ul>
   *   <li>Given {@link AuditSection} (default constructor) ModifiedBy is {@code JaneDoe}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#getRefundableTransaction(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Transaction TransactionServiceImpl.getRefundableTransaction(Order)"})
  public void testGetRefundableTransaction_givenAuditSectionModifiedByIsJaneDoe_thenReturnNull()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(new GeoZone());
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("Cc Cvv");
    creditCard.setCcExpires("Cc Expires");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("Cc Owner");

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(country2);
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(zone2);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(new AuditSection());
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("Code");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("Domain Name");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("Store Logo");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("Storecity");
    parent.setStorename("Storename");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("Storestateprovince");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(audit2);
    merchant.setCode("Code");
    merchant.setContinueshoppingurl("https://example.org/example");
    merchant.setCountry(country3);
    merchant.setCurrency(currency2);
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020-03-01");
    merchant.setDefaultLanguage(defaultLanguage);
    merchant.setDomainName("Domain Name");
    merchant.setId(1);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("Invoice Template");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(parent);
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("42");
    merchant.setStoreEmailAddress("42 Main St");
    merchant.setStoreLogo("Store Logo");
    merchant.setStoreTemplate("Store Template");
    merchant.setStoreaddress("42 Main St");
    merchant.setStorecity("Storecity");
    merchant.setStorename("Storename");
    merchant.setStorephone("6625550144");
    merchant.setStorepostalcode("Storepostalcode");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("Storestateprovince");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("42");
    merchant.setZone(zone3);

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("42 Main St");
    order.setCustomerId(1L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(1L);
    order.setIpAddress("42 Main St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Constants.DEFAULT_LOCALE);
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("Payment Module Code");
    order.setPaymentType(PaymentType.CREDITCARD);
    order.setShippingModuleCode("Shipping Module Code");
    order.setShoppingCartCode("Shopping Cart Code");
    order.setStatus(OrderStatus.ORDERED);
    order.setTotal(new BigDecimal("2.3"));

    Transaction transaction = new Transaction();
    transaction.setAmount(new BigDecimal("2.3"));
    transaction.setAuditSection(audit);
    transaction.setDetails("Details");
    transaction.setId(1L);
    transaction.setOrder(order);
    transaction.setPaymentType(PaymentType.CREDITCARD);
    transaction.setTransactionDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    transaction.setTransactionDetails(new HashMap<>());
    transaction.setTransactionType(TransactionType.INIT);

    ArrayList<Transaction> transactionList = new ArrayList<>();
    transactionList.add(transaction);

    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenReturn(transactionList);
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order2 = mock(Order.class);
    when(order2.getId()).thenReturn(1L);

    // Act
    Transaction actualRefundableTransaction =
        transactionServiceImpl.getRefundableTransaction(order2);

    // Assert
    verify(transactionRepository).findByOrder(1L);
    verify(order2).getId();
    assertNull(actualRefundableTransaction);
  }

  /**
   * Test {@link TransactionServiceImpl#getRefundableTransaction(Order)}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#getRefundableTransaction(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Transaction TransactionServiceImpl.getRefundableTransaction(Order)"})
  public void testGetRefundableTransaction_thenReturnNull() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenReturn(new ArrayList<>());
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order = mock(Order.class);
    when(order.getId()).thenReturn(1L);

    // Act
    Transaction actualRefundableTransaction =
        transactionServiceImpl.getRefundableTransaction(order);

    // Assert
    verify(transactionRepository).findByOrder(1L);
    verify(order).getId();
    assertNull(actualRefundableTransaction);
  }

  /**
   * Test {@link TransactionServiceImpl#getRefundableTransaction(Order)}.
   *
   * <ul>
   *   <li>Then return {@link Transaction} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#getRefundableTransaction(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Transaction TransactionServiceImpl.getRefundableTransaction(Order)"})
  public void testGetRefundableTransaction_thenReturnTransaction() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("Modified By");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(new GeoZone());
    country.setId(3);
    country.setIsoCode("");
    country.setName("");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(3L);
    zone.setName("");

    Billing billing = new Billing();
    billing.setAddress("11 Station Rd");
    billing.setCity("City");
    billing.setCompany("");
    billing.setCountry(country);
    billing.setFirstName("Albert");
    billing.setLastName("Einstein");
    billing.setLatitude("");
    billing.setLongitude("");
    billing.setPostalCode("");
    billing.setState("42");
    billing.setTelephone("+44 1865 4960636");
    billing.setZone(zone);

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.MASTERCARD);
    creditCard.setCcCvv("");
    creditCard.setCcExpires("");
    creditCard.setCcNumber("");
    creditCard.setCcOwner("");

    Currency currency = new Currency();
    currency.setId(3L);
    currency.setName("");
    currency.setSupported(true);

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(3);
    country2.setIsoCode("");
    country2.setName("");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(3L);
    zone2.setName("");

    Delivery delivery = new Delivery();
    delivery.setAddress("11 Station Rd");
    delivery.setCity("City");
    delivery.setCompany("");
    delivery.setCountry(country2);
    delivery.setFirstName("Albert");
    delivery.setLastName("Einstein");
    delivery.setLatitude("");
    delivery.setLongitude("");
    delivery.setPostalCode("");
    delivery.setState("42");
    delivery.setTelephone("+44 1865 4960636");
    delivery.setZone(zone2);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("Modified By");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(3);
    country3.setIsoCode("");
    country3.setName("");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(3L);
    currency2.setName("");
    currency2.setSupported(true);

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(new AuditSection());
    defaultLanguage.setCode("");
    defaultLanguage.setId(3);
    defaultLanguage.setSortOrder(Integer.MIN_VALUE);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("");
    parent.setContinueshoppingurl("42");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("20200301");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("");
    parent.setId(3);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("UU");
    parent.setStoreEmailAddress("11 Station Rd");
    parent.setStoreLogo("");
    parent.setStoreTemplate("");
    parent.setStoreaddress("11 Station Rd");
    parent.setStorecity("");
    parent.setStorename("");
    parent.setStorephone("+44 1865 4960636");
    parent.setStorepostalcode("");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("");
    parent.setUseCache(true);
    parent.setWeightunitcode("UU");
    parent.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(3L);
    zone3.setName("");

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(audit2);
    merchant.setCode("");
    merchant.setContinueshoppingurl("42");
    merchant.setCountry(country3);
    merchant.setCurrency(currency2);
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("20200301");
    merchant.setDefaultLanguage(defaultLanguage);
    merchant.setDomainName("");
    merchant.setId(3);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(parent);
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("UU");
    merchant.setStoreEmailAddress("11 Station Rd");
    merchant.setStoreLogo("");
    merchant.setStoreTemplate("");
    merchant.setStoreaddress("11 Station Rd");
    merchant.setStorecity("");
    merchant.setStorename("");
    merchant.setStorephone("+44 1865 4960636");
    merchant.setStorepostalcode("");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("UU");
    merchant.setZone(zone3);

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("11 Station Rd");
    order.setCustomerId(3L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(3L);
    order.setIpAddress("11 Station Rd");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Constants.DEFAULT_LOCALE);
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("");
    order.setPaymentType(PaymentType.COD);
    order.setShippingModuleCode("");
    order.setShoppingCartCode("");
    order.setStatus(OrderStatus.DELIVERED);
    order.setTotal(new BigDecimal("2.3"));

    Transaction transaction = new Transaction();
    transaction.setAmount(new BigDecimal("2.3"));
    transaction.setAuditSection(audit);
    transaction.setDetails("");
    transaction.setId(3L);
    transaction.setOrder(order);
    transaction.setPaymentType(PaymentType.COD);
    transaction.setTransactionDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    transaction.setTransactionDetails(new HashMap<>());
    transaction.setTransactionType(TransactionType.CAPTURE);

    ArrayList<Transaction> transactionList = new ArrayList<>();
    transactionList.add(transaction);
    transactionList.addAll(new ArrayList<>());

    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenReturn(transactionList);
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order2 = mock(Order.class);
    when(order2.getId()).thenReturn(1L);

    // Act
    Transaction actualRefundableTransaction =
        transactionServiceImpl.getRefundableTransaction(order2);

    // Assert
    verify(transactionRepository).findByOrder(1L);
    verify(order2).getId();
    assertSame(transaction, actualRefundableTransaction);
  }

  /**
   * Test {@link TransactionServiceImpl#getRefundableTransaction(Order)}.
   *
   * <ul>
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link TransactionServiceImpl#getRefundableTransaction(Order)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Transaction TransactionServiceImpl.getRefundableTransaction(Order)"})
  public void testGetRefundableTransaction_thenThrowRuntimeException() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    TransactionRepository transactionRepository = mock(TransactionRepository.class);
    when(transactionRepository.findByOrder(Mockito.<Long>any())).thenThrow(new RuntimeException());
    TransactionServiceImpl transactionServiceImpl =
        new TransactionServiceImpl(transactionRepository);

    Order order = mock(Order.class);
    when(order.getId()).thenReturn(1L);

    // Act and Assert
    assertThrows(
        RuntimeException.class, () -> transactionServiceImpl.getRefundableTransaction(order));
    verify(transactionRepository).findByOrder(1L);
    verify(order).getId();
  }
}
