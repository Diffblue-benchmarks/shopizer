package com.salesmanager.core.business.repositories.catalog.product;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.constants.Constants;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.ProductCriteria;
import com.salesmanager.core.model.catalog.product.attribute.AttributeCriteria;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.tax.taxclass.TaxClass;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class ProductRepositoryImplDiffblueTest {
  @Mock private EntityManager entityManager;

  @InjectMocks private ProductRepositoryImpl productRepositoryImpl;

  /**
   * Test {@link ProductRepositoryImpl#getById(Long, MerchantStore, Language)} with {@code id},
   * {@code store}, {@code language}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getById(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getById(Long, MerchantStore, Language)"})
  public void testGetByIdWithIdStoreLanguage_thenReturnNull() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    // Act
    Product actualById =
        productRepositoryImpl.getById(1L, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.descriptions pd join fetch p.merchantStore pm left join fetch p.availabilities pavail left join fetch p.type type left join fetch pavail.prices pavailpr left join fetch pavailpr.descriptions pavailprdesc left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.variants pinst left join fetch pinst.variation pv left join fetch pv.productOption pvpo left join fetch pv.productOptionValue pvpov left join fetch pvpo.descriptions pvpod left join fetch pvpov.descriptions pvpovd left join fetch pinst.variationValue pvv left join fetch pvv.productOption pvvpo left join fetch pvv.productOptionValue pvvpov left join fetch pvvpo.descriptions povvpod left join fetch pvpov.descriptions povvpovd left join fetch pinst.availabilities pinsta left join fetch pinsta.prices pinstap left join fetch pinstap.descriptions pinstapdesc left join fetch pinst.productVariantGroup pinstg left join fetch pinstg.images pinstgimg left join fetch pinstgimg.descriptions where p.id=:productId and pm.id=:id");
    assertNull(actualById);
  }

  /**
   * Test {@link ProductRepositoryImpl#getById(Long, MerchantStore, Language)} with {@code id},
   * {@code store}, {@code language}.
   *
   * <ul>
   *   <li>Then throw {@link NonUniqueResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getById(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getById(Long, MerchantStore, Language)"})
  public void testGetByIdWithIdStoreLanguage_thenThrowNonUniqueResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any()))
        .thenThrow(new NonUniqueResultException());

    // Act and Assert
    assertThrows(
        NonUniqueResultException.class,
        () -> productRepositoryImpl.getById(1L, mock(MerchantStore.class), mock(Language.class)));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.descriptions pd join fetch p.merchantStore pm left join fetch p.availabilities pavail left join fetch p.type type left join fetch pavail.prices pavailpr left join fetch pavailpr.descriptions pavailprdesc left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.variants pinst left join fetch pinst.variation pv left join fetch pv.productOption pvpo left join fetch pv.productOptionValue pvpov left join fetch pvpo.descriptions pvpod left join fetch pvpov.descriptions pvpovd left join fetch pinst.variationValue pvv left join fetch pvv.productOption pvvpo left join fetch pvv.productOptionValue pvvpov left join fetch pvvpo.descriptions povvpod left join fetch pvpov.descriptions povvpovd left join fetch pinst.availabilities pinsta left join fetch pinsta.prices pinstap left join fetch pinstap.descriptions pinstapdesc left join fetch pinst.productVariantGroup pinstg left join fetch pinstg.images pinstgimg left join fetch pinstgimg.descriptions where p.id=:productId and pm.id=:id");
  }

  /**
   * Test {@link ProductRepositoryImpl#getById(Long, MerchantStore)} with {@code productId}, {@code
   * store}.
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getById(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getById(Long, MerchantStore)"})
  public void testGetByIdWithProductIdStore() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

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

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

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

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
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

    MerchantStore store = new MerchantStore();
    store.setAuditSection(audit);
    store.setCode("Code");
    store.setContinueshoppingurl("https://example.org/example");
    store.setCountry(country);
    store.setCurrency(currency);
    store.setCurrencyFormatNational(true);
    store.setDateBusinessSince("2020-03-01");
    store.setDefaultLanguage(defaultLanguage);
    store.setDomainName("Domain Name");
    store.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    store.setInvoiceTemplate("Invoice Template");
    store.setLanguages(new ArrayList<>());
    store.setRetailer(true);
    store.setSeizeunitcode("42");
    store.setStoreEmailAddress("42 Main St");
    store.setStoreLogo("Store Logo");
    store.setStoreTemplate("Store Template");
    store.setStoreaddress("42 Main St");
    store.setStorecity("Storecity");
    store.setStorename("Storename");
    store.setStorephone("6625550144");
    store.setStorepostalcode("Storepostalcode");
    store.setStores(new HashSet<>());
    store.setStorestateprovince("Storestateprovince");
    store.setUseCache(true);
    store.setWeightunitcode("42");
    store.setZone(zone);
    store.setParent(null);
    store.setId(1);

    // Act
    Product actualById = productRepositoryImpl.getById(1L, store);

    // Assert
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.descriptions pd join fetch p.merchantStore merch left join fetch p.availabilities pavail left join fetch p.type type left join fetch p.images images left join fetch pavail.prices pavailpr left join fetch pavailpr.descriptions pavailprdesc left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.variants pinst left join fetch pinst.variation pv left join fetch pv.productOption pvpo left join fetch pv.productOptionValue pvpov left join fetch pvpo.descriptions pvpod left join fetch pvpov.descriptions pvpovd left join fetch pinst.variationValue pvv left join fetch pvv.productOption pvvpo left join fetch pvv.productOptionValue pvvpov left join fetch pvvpo.descriptions povvpod left join fetch pvpov.descriptions povvpovd left join fetch pinst.availabilities pinsta left join fetch pinsta.prices pinstap left join fetch pinstap.descriptions pinstapdesc left join fetch pinst.productVariantGroup pinstg left join fetch pinstg.images pinstgimg left join fetch pinstgimg.descriptions where p.id=:pid and merch.id in (:mid)");
    assertNull(actualById);
  }

  /**
   * Test {@link ProductRepositoryImpl#getById(Long, MerchantStore)} with {@code productId}, {@code
   * store}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code select distinct p from Product
   *       as p}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getById(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getById(Long, MerchantStore)"})
  public void testGetByIdWithProductIdStore_givenGeoZoneCodeIsSelectDistinctPFromProductAsP() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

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

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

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

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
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

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("select distinct p from Product as p ");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("select distinct p from Product as p ");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone3);
    country3.setId(1);
    country3.setIsoCode("select distinct p from Product as p ");
    country3.setName("select distinct p from Product as p ");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("select distinct p from Product as p ");
    currency2.setSupported(true);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection2);
    defaultLanguage2.setCode("select distinct p from Product as p ");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("select distinct p from Product as p ");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("select distinct p from Product as p ");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone4);
    country4.setId(1);
    country4.setIsoCode("select distinct p from Product as p ");
    country4.setName("select distinct p from Product as p ");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("select distinct p from Product as p ");
    currency3.setSupported(true);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(auditSection3);
    defaultLanguage3.setCode("select distinct p from Product as p ");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("select distinct p from Product as p ");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("select distinct p from Product as p ");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(geoZone5);
    country5.setId(1);
    country5.setIsoCode("select distinct p from Product as p ");
    country5.setName("select distinct p from Product as p ");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("select distinct p from Product as p ");
    currency4.setSupported(true);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(auditSection4);
    defaultLanguage4.setCode("select distinct p from Product as p ");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("select distinct p from Product as p ");
    country6.setName("select distinct p from Product as p ");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("select distinct p from Product as p ");
    currency5.setSupported(true);

    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(new AuditSection());
    defaultLanguage5.setCode("select distinct p from Product as p ");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("select distinct p from Product as p ");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("select distinct p from Product as p ");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("select distinct p from Product as p ");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("select distinct p from Product as p ");
    parent.setStorename("select distinct p from Product as p ");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("select distinct p from Product as p ");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone2 = new Zone();
    zone2.setCode("select distinct p from Product as p ");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("select distinct p from Product as p ");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit5);
    parent2.setCode("select distinct p from Product as p ");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country6);
    parent2.setCurrency(currency5);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage5);
    parent2.setDomainName("select distinct p from Product as p ");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Invoice Template");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(parent);
    parent2.setRetailer(true);
    parent2.setSeizeunitcode("42");
    parent2.setStoreEmailAddress("42 Main St");
    parent2.setStoreLogo("select distinct p from Product as p ");
    parent2.setStoreTemplate("Store Template");
    parent2.setStoreaddress("42 Main St");
    parent2.setStorecity("select distinct p from Product as p ");
    parent2.setStorename("select distinct p from Product as p ");
    parent2.setStorephone("6625550144");
    parent2.setStorepostalcode("Storepostalcode");
    parent2.setStores(new HashSet<>());
    parent2.setStorestateprovince("select distinct p from Product as p ");
    parent2.setUseCache(true);
    parent2.setWeightunitcode("42");
    parent2.setZone(zone2);

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
    country7.setId(1);
    country7.setIsoCode("select distinct p from Product as p ");
    country7.setName("select distinct p from Product as p ");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Zone zone3 = new Zone();
    zone3.setCode("select distinct p from Product as p ");
    zone3.setCountry(country7);
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("select distinct p from Product as p ");

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit4);
    parent3.setCode("select distinct p from Product as p ");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country5);
    parent3.setCurrency(currency4);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage4);
    parent3.setDomainName("select distinct p from Product as p ");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(parent2);
    parent3.setRetailer(true);
    parent3.setSeizeunitcode("42");
    parent3.setStoreEmailAddress("42 Main St");
    parent3.setStoreLogo("select distinct p from Product as p ");
    parent3.setStoreTemplate("Store Template");
    parent3.setStoreaddress("42 Main St");
    parent3.setStorecity("select distinct p from Product as p ");
    parent3.setStorename("select distinct p from Product as p ");
    parent3.setStorephone("6625550144");
    parent3.setStorepostalcode("Storepostalcode");
    parent3.setStores(new HashSet<>());
    parent3.setStorestateprovince("select distinct p from Product as p ");
    parent3.setUseCache(true);
    parent3.setWeightunitcode("42");
    parent3.setZone(zone3);

    GeoZone geoZone6 = new GeoZone();
    geoZone6.setCode("select distinct p from Product as p ");
    geoZone6.setCountries(new ArrayList<>());
    geoZone6.setDescriptions(new ArrayList<>());
    geoZone6.setId(1L);
    geoZone6.setName("select distinct p from Product as p ");

    Country country8 = new Country();
    country8.setDescriptions(new HashSet<>());
    country8.setGeoZone(geoZone6);
    country8.setId(1);
    country8.setIsoCode("select distinct p from Product as p ");
    country8.setName("select distinct p from Product as p ");
    country8.setSupported(true);
    country8.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("select distinct p from Product as p ");
    zone4.setCountry(country8);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("select distinct p from Product as p ");

    MerchantStore parent4 = new MerchantStore();
    parent4.setAuditSection(audit3);
    parent4.setCode("select distinct p from Product as p ");
    parent4.setContinueshoppingurl("https://example.org/example");
    parent4.setCountry(country4);
    parent4.setCurrency(currency3);
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(defaultLanguage3);
    parent4.setDomainName("select distinct p from Product as p ");
    parent4.setId(1);
    parent4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent4.setInvoiceTemplate("Invoice Template");
    parent4.setLanguages(new ArrayList<>());
    parent4.setParent(parent3);
    parent4.setRetailer(true);
    parent4.setSeizeunitcode("42");
    parent4.setStoreEmailAddress("42 Main St");
    parent4.setStoreLogo("select distinct p from Product as p ");
    parent4.setStoreTemplate("Store Template");
    parent4.setStoreaddress("42 Main St");
    parent4.setStorecity("select distinct p from Product as p ");
    parent4.setStorename("select distinct p from Product as p ");
    parent4.setStorephone("6625550144");
    parent4.setStorepostalcode("Storepostalcode");
    parent4.setStores(new HashSet<>());
    parent4.setStorestateprovince("select distinct p from Product as p ");
    parent4.setUseCache(true);
    parent4.setWeightunitcode("42");
    parent4.setZone(zone4);

    GeoZone geoZone7 = new GeoZone();
    geoZone7.setCode("select distinct p from Product as p ");
    geoZone7.setCountries(new ArrayList<>());
    geoZone7.setDescriptions(new ArrayList<>());
    geoZone7.setId(1L);
    geoZone7.setName("select distinct p from Product as p ");

    Country country9 = new Country();
    country9.setDescriptions(new HashSet<>());
    country9.setGeoZone(geoZone7);
    country9.setId(1);
    country9.setIsoCode("select distinct p from Product as p ");
    country9.setName("select distinct p from Product as p ");
    country9.setSupported(true);
    country9.setZones(new HashSet<>());

    Zone zone5 = new Zone();
    zone5.setCode("select distinct p from Product as p ");
    zone5.setCountry(country9);
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("select distinct p from Product as p ");

    MerchantStore parent5 = new MerchantStore();
    parent5.setAuditSection(audit2);
    parent5.setCode("select distinct p from Product as p ");
    parent5.setContinueshoppingurl("https://example.org/example");
    parent5.setCountry(country3);
    parent5.setCurrency(currency2);
    parent5.setCurrencyFormatNational(true);
    parent5.setDateBusinessSince("2020-03-01");
    parent5.setDefaultLanguage(defaultLanguage2);
    parent5.setDomainName("select distinct p from Product as p ");
    parent5.setId(1);
    parent5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent5.setInvoiceTemplate("Invoice Template");
    parent5.setLanguages(new ArrayList<>());
    parent5.setParent(parent4);
    parent5.setRetailer(true);
    parent5.setSeizeunitcode("42");
    parent5.setStoreEmailAddress("42 Main St");
    parent5.setStoreLogo("select distinct p from Product as p ");
    parent5.setStoreTemplate("Store Template");
    parent5.setStoreaddress("42 Main St");
    parent5.setStorecity("select distinct p from Product as p ");
    parent5.setStorename("select distinct p from Product as p ");
    parent5.setStorephone("6625550144");
    parent5.setStorepostalcode("Storepostalcode");
    parent5.setStores(new HashSet<>());
    parent5.setStorestateprovince("select distinct p from Product as p ");
    parent5.setUseCache(true);
    parent5.setWeightunitcode("42");
    parent5.setZone(zone5);

    MerchantStore store = new MerchantStore();
    store.setAuditSection(audit);
    store.setCode("Code");
    store.setContinueshoppingurl("https://example.org/example");
    store.setCountry(country);
    store.setCurrency(currency);
    store.setCurrencyFormatNational(true);
    store.setDateBusinessSince("2020-03-01");
    store.setDefaultLanguage(defaultLanguage);
    store.setDomainName("Domain Name");
    store.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    store.setInvoiceTemplate("Invoice Template");
    store.setLanguages(new ArrayList<>());
    store.setRetailer(true);
    store.setSeizeunitcode("42");
    store.setStoreEmailAddress("42 Main St");
    store.setStoreLogo("Store Logo");
    store.setStoreTemplate("Store Template");
    store.setStoreaddress("42 Main St");
    store.setStorecity("Storecity");
    store.setStorename("Storename");
    store.setStorephone("6625550144");
    store.setStorepostalcode("Storepostalcode");
    store.setStores(new HashSet<>());
    store.setStorestateprovince("Storestateprovince");
    store.setUseCache(true);
    store.setWeightunitcode("42");
    store.setZone(zone);
    store.setParent(parent5);
    store.setId(1);

    // Act
    Product actualById = productRepositoryImpl.getById(1L, store);

    // Assert
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.descriptions pd join fetch p.merchantStore merch left join fetch p.availabilities pavail left join fetch p.type type left join fetch p.images images left join fetch pavail.prices pavailpr left join fetch pavailpr.descriptions pavailprdesc left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.variants pinst left join fetch pinst.variation pv left join fetch pv.productOption pvpo left join fetch pv.productOptionValue pvpov left join fetch pvpo.descriptions pvpod left join fetch pvpov.descriptions pvpovd left join fetch pinst.variationValue pvv left join fetch pvv.productOption pvvpo left join fetch pvv.productOptionValue pvvpov left join fetch pvvpo.descriptions povvpod left join fetch pvpov.descriptions povvpovd left join fetch pinst.availabilities pinsta left join fetch pinsta.prices pinstap left join fetch pinstap.descriptions pinstapdesc left join fetch pinst.productVariantGroup pinstg left join fetch pinstg.images pinstgimg left join fetch pinstgimg.descriptions where p.id=:pid and merch.id in (:mid)");
    assertNull(actualById);
  }

  /**
   * Test {@link ProductRepositoryImpl#getById(Long, MerchantStore)} with {@code productId}, {@code
   * store}.
   *
   * <ul>
   *   <li>Given {@link ProductRepositoryImpl} (default constructor).
   *   <li>Then calls {@link MerchantStore#getId()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getById(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getById(Long, MerchantStore)"})
  public void testGetByIdWithProductIdStore_givenProductRepositoryImpl_thenCallsGetId() {
    // Arrange
    ProductRepositoryImpl productRepositoryImpl = new ProductRepositoryImpl();

    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenThrow(new NoResultException());

    // Act
    Product actualById = productRepositoryImpl.getById(1L, store);

    // Assert
    verify(store).getId();
    assertNull(actualById);
  }

  /**
   * Test {@link ProductRepositoryImpl#getById(Long, MerchantStore)} with {@code productId}, {@code
   * store}.
   *
   * <ul>
   *   <li>Then throw {@link NonUniqueResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getById(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getById(Long, MerchantStore)"})
  public void testGetByIdWithProductIdStore_thenThrowNonUniqueResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any()))
        .thenThrow(new NonUniqueResultException());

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

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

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

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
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

    MerchantStore store = new MerchantStore();
    store.setAuditSection(audit);
    store.setCode("Code");
    store.setContinueshoppingurl("https://example.org/example");
    store.setCountry(country);
    store.setCurrency(currency);
    store.setCurrencyFormatNational(true);
    store.setDateBusinessSince("2020-03-01");
    store.setDefaultLanguage(defaultLanguage);
    store.setDomainName("Domain Name");
    store.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    store.setInvoiceTemplate("Invoice Template");
    store.setLanguages(new ArrayList<>());
    store.setRetailer(true);
    store.setSeizeunitcode("42");
    store.setStoreEmailAddress("42 Main St");
    store.setStoreLogo("Store Logo");
    store.setStoreTemplate("Store Template");
    store.setStoreaddress("42 Main St");
    store.setStorecity("Storecity");
    store.setStorename("Storename");
    store.setStorephone("6625550144");
    store.setStorepostalcode("Storepostalcode");
    store.setStores(new HashSet<>());
    store.setStorestateprovince("Storestateprovince");
    store.setUseCache(true);
    store.setWeightunitcode("42");
    store.setZone(zone);
    store.setParent(null);
    store.setId(1);

    // Act and Assert
    assertThrows(NonUniqueResultException.class, () -> productRepositoryImpl.getById(1L, store));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.descriptions pd join fetch p.merchantStore merch left join fetch p.availabilities pavail left join fetch p.type type left join fetch p.images images left join fetch pavail.prices pavailpr left join fetch pavailpr.descriptions pavailprdesc left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.variants pinst left join fetch pinst.variation pv left join fetch pv.productOption pvpo left join fetch pv.productOptionValue pvpov left join fetch pvpo.descriptions pvpod left join fetch pvpov.descriptions pvpovd left join fetch pinst.variationValue pvv left join fetch pvv.productOption pvvpo left join fetch pvv.productOptionValue pvvpov left join fetch pvvpo.descriptions povvpod left join fetch pvpov.descriptions povvpovd left join fetch pinst.availabilities pinsta left join fetch pinsta.prices pinstap left join fetch pinstap.descriptions pinstapdesc left join fetch pinst.productVariantGroup pinstg left join fetch pinstg.images pinstgimg left join fetch pinstgimg.descriptions where p.id=:pid and merch.id in (:mid)");
  }

  /**
   * Test {@link ProductRepositoryImpl#getById(Long, MerchantStore)} with {@code productId}, {@code
   * store}.
   *
   * <ul>
   *   <li>When {@link MerchantStore#MerchantStore()} Id is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getById(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getById(Long, MerchantStore)"})
  public void testGetByIdWithProductIdStore_whenMerchantStoreIdIsNull() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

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

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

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

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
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

    MerchantStore store = new MerchantStore();
    store.setAuditSection(audit);
    store.setCode("Code");
    store.setContinueshoppingurl("https://example.org/example");
    store.setCountry(country);
    store.setCurrency(currency);
    store.setCurrencyFormatNational(true);
    store.setDateBusinessSince("2020-03-01");
    store.setDefaultLanguage(defaultLanguage);
    store.setDomainName("Domain Name");
    store.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    store.setInvoiceTemplate("Invoice Template");
    store.setLanguages(new ArrayList<>());
    store.setRetailer(true);
    store.setSeizeunitcode("42");
    store.setStoreEmailAddress("42 Main St");
    store.setStoreLogo("Store Logo");
    store.setStoreTemplate("Store Template");
    store.setStoreaddress("42 Main St");
    store.setStorecity("Storecity");
    store.setStorename("Storename");
    store.setStorephone("6625550144");
    store.setStorepostalcode("Storepostalcode");
    store.setStores(new HashSet<>());
    store.setStorestateprovince("Storestateprovince");
    store.setUseCache(true);
    store.setWeightunitcode("42");
    store.setZone(zone);
    store.setParent(null);
    store.setId(null);

    // Act
    Product actualById = productRepositoryImpl.getById(1L, store);

    // Assert
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.descriptions pd join fetch p.merchantStore merch left join fetch p.availabilities pavail left join fetch p.type type left join fetch p.images images left join fetch pavail.prices pavailpr left join fetch pavailpr.descriptions pavailprdesc left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.variants pinst left join fetch pinst.variation pv left join fetch pv.productOption pvpo left join fetch pv.productOptionValue pvpov left join fetch pvpo.descriptions pvpod left join fetch pvpov.descriptions pvpovd left join fetch pinst.variationValue pvv left join fetch pvv.productOption pvvpo left join fetch pvv.productOptionValue pvvpov left join fetch pvvpo.descriptions povvpod left join fetch pvpov.descriptions povvpovd left join fetch pinst.availabilities pinsta left join fetch pinsta.prices pinstap left join fetch pinstap.descriptions pinstapdesc left join fetch pinst.productVariantGroup pinstg left join fetch pinstg.images pinstgimg left join fetch pinstgimg.descriptions where p.id=:pid");
    assertNull(actualById);
  }

  /**
   * Test {@link ProductRepositoryImpl#getById(Long, MerchantStore)} with {@code productId}, {@code
   * store}.
   *
   * <ul>
   *   <li>When {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getById(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getById(Long, MerchantStore)"})
  public void testGetByIdWithProductIdStore_whenNull() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    // Act
    Product actualById = productRepositoryImpl.getById(1L, null);

    // Assert
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.descriptions pd join fetch p.merchantStore merch left join fetch p.availabilities pavail left join fetch p.type type left join fetch p.images images left join fetch pavail.prices pavailpr left join fetch pavailpr.descriptions pavailprdesc left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.variants pinst left join fetch pinst.variation pv left join fetch pv.productOption pvpo left join fetch pv.productOptionValue pvpov left join fetch pvpo.descriptions pvpod left join fetch pvpov.descriptions pvpovd left join fetch pinst.variationValue pvv left join fetch pvv.productOption pvvpo left join fetch pvv.productOptionValue pvvpov left join fetch pvvpo.descriptions povvpod left join fetch pvpov.descriptions povvpovd left join fetch pinst.availabilities pinsta left join fetch pinsta.prices pinstap left join fetch pinstap.descriptions pinstapdesc left join fetch pinst.productVariantGroup pinstg left join fetch pinstg.images pinstgimg left join fetch pinstgimg.descriptions where p.id=:pid");
    assertNull(actualById);
  }

  /**
   * Test {@link ProductRepositoryImpl#getById(Long)} with {@code productId}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getById(Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getById(Long)"})
  public void testGetByIdWithProductId_thenReturnNull() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    // Act
    Product actualById = productRepositoryImpl.getById(1L);

    // Assert
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.descriptions pd join fetch p.merchantStore merch left join fetch p.availabilities pavail left join fetch p.type type left join fetch p.images images left join fetch pavail.prices pavailpr left join fetch pavailpr.descriptions pavailprdesc left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.variants pinst left join fetch pinst.variation pv left join fetch pv.productOption pvpo left join fetch pv.productOptionValue pvpov left join fetch pvpo.descriptions pvpod left join fetch pvpov.descriptions pvpovd left join fetch pinst.variationValue pvv left join fetch pvv.productOption pvvpo left join fetch pvv.productOptionValue pvvpov left join fetch pvvpo.descriptions povvpod left join fetch pvpov.descriptions povvpovd left join fetch pinst.availabilities pinsta left join fetch pinsta.prices pinstap left join fetch pinstap.descriptions pinstapdesc left join fetch pinst.productVariantGroup pinstg left join fetch pinstg.images pinstgimg left join fetch pinstgimg.descriptions where p.id=:pid");
    assertNull(actualById);
  }

  /**
   * Test {@link ProductRepositoryImpl#getById(Long)} with {@code productId}.
   *
   * <ul>
   *   <li>Then throw {@link NonUniqueResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getById(Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getById(Long)"})
  public void testGetByIdWithProductId_thenThrowNonUniqueResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any()))
        .thenThrow(new NonUniqueResultException());

    // Act and Assert
    assertThrows(NonUniqueResultException.class, () -> productRepositoryImpl.getById(1L));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.descriptions pd join fetch p.merchantStore merch left join fetch p.availabilities pavail left join fetch p.type type left join fetch p.images images left join fetch pavail.prices pavailpr left join fetch pavailpr.descriptions pavailprdesc left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.variants pinst left join fetch pinst.variation pv left join fetch pv.productOption pvpo left join fetch pv.productOptionValue pvpov left join fetch pvpo.descriptions pvpod left join fetch pvpov.descriptions pvpovd left join fetch pinst.variationValue pvv left join fetch pvv.productOption pvvpo left join fetch pvv.productOptionValue pvvpov left join fetch pvvpo.descriptions povvpod left join fetch pvpov.descriptions povvpovd left join fetch pinst.availabilities pinsta left join fetch pinsta.prices pinstap left join fetch pinstap.descriptions pinstapdesc left join fetch pinst.productVariantGroup pinstg left join fetch pinstg.images pinstgimg left join fetch pinstgimg.descriptions where p.id=:pid");
  }

  /**
   * Test {@link ProductRepositoryImpl#getProductWithOnlyMerchantStoreById(Long)}.
   *
   * <ul>
   *   <li>Then throw {@link NoResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getProductWithOnlyMerchantStoreById(Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getProductWithOnlyMerchantStoreById(Long)"})
  public void testGetProductWithOnlyMerchantStoreById_thenThrowNoResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.getProductWithOnlyMerchantStoreById(1L));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.merchantStore merch where p.id=:pid");
  }

  /**
   * Test {@link ProductRepositoryImpl#getByCode(String, Language)} with {@code productCode}, {@code
   * language}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getByCode(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getByCode(String, Language)"})
  public void testGetByCodeWithProductCodeLanguage_thenReturnNull() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    Product actualByCode = productRepositoryImpl.getByCode("Product Code", language);

    // Assert
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.availabilities pa join fetch p.descriptions pd join fetch p.merchantStore pm left join fetch pa.prices pap left join fetch pap.descriptions papd left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.images images left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.taxClass tx where p.sku=:code and pd.language.id=:lang and papd.language.id=:lang");
    assertNull(actualByCode);
  }

  /**
   * Test {@link ProductRepositoryImpl#getByCode(String, Language)} with {@code productCode}, {@code
   * language}.
   *
   * <ul>
   *   <li>Then throw {@link NonUniqueResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getByCode(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getByCode(String, Language)"})
  public void testGetByCodeWithProductCodeLanguage_thenThrowNonUniqueResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any()))
        .thenThrow(new NonUniqueResultException());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act and Assert
    assertThrows(
        NonUniqueResultException.class,
        () -> productRepositoryImpl.getByCode("Product Code", language));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.availabilities pa join fetch p.descriptions pd join fetch p.merchantStore pm left join fetch pa.prices pap left join fetch pap.descriptions papd left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.images images left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.taxClass tx where p.sku=:code and pd.language.id=:lang and papd.language.id=:lang");
  }

  /**
   * Test {@link ProductRepositoryImpl#getByCode(String, MerchantStore)} with {@code productCode},
   * {@code store}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getByCode(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getByCode(String, MerchantStore)"})
  public void testGetByCodeWithProductCodeStore_thenReturnNull() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    // Act
    Product actualByCode =
        productRepositoryImpl.getByCode("Product Code", mock(MerchantStore.class));

    // Assert
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.descriptions pd join fetch p.merchantStore pm left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type where p.sku=:code and pm.id=:id");
    assertNull(actualByCode);
  }

  /**
   * Test {@link ProductRepositoryImpl#getByCode(String, MerchantStore)} with {@code productCode},
   * {@code store}.
   *
   * <ul>
   *   <li>Then throw {@link NonUniqueResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getByCode(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getByCode(String, MerchantStore)"})
  public void testGetByCodeWithProductCodeStore_thenThrowNonUniqueResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any()))
        .thenThrow(new NonUniqueResultException());

    // Act and Assert
    assertThrows(
        NonUniqueResultException.class,
        () -> productRepositoryImpl.getByCode("Product Code", mock(MerchantStore.class)));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.descriptions pd join fetch p.merchantStore pm left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type where p.sku=:code and pm.id=:id");
  }

  /**
   * Test {@link ProductRepositoryImpl#getByFriendlyUrl(MerchantStore, String, Locale)}.
   *
   * <ul>
   *   <li>Then throw {@link NoResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getByFriendlyUrl(MerchantStore, String,
   * Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Product ProductRepositoryImpl.getByFriendlyUrl(MerchantStore, String, Locale)"
  })
  public void testGetByFriendlyUrl_thenThrowNoResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () ->
            productRepositoryImpl.getByFriendlyUrl(
                mock(MerchantStore.class),
                "https://example.org/example",
                Constants.DEFAULT_LOCALE));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.availabilities pa join fetch p.descriptions pd join fetch p.merchantStore pm left join fetch pa.prices pap left join fetch pap.descriptions papd left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.images images left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.taxClass tx where pa.region in (:lid) and pd.seUrl=:seUrl and p.available=true and p.dateAvailable<=:dt order by pattr.productOptionSortOrder ");
  }

  /**
   * Test {@link ProductRepositoryImpl#getProductsForLocale(MerchantStore, Set, Language, Locale)}.
   *
   * <ul>
   *   <li>Given minus one.
   *   <li>When {@link HashSet#HashSet()} add minus one.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getProductsForLocale(MerchantStore, Set,
   * Language, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ProductRepositoryImpl.getProductsForLocale(MerchantStore, Set, Language, Locale)"
  })
  public void testGetProductsForLocale_givenMinusOne_whenHashSetAddMinusOne() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);

    HashSet<Long> categoryIds = new HashSet<>();
    categoryIds.add(-1L);
    categoryIds.add(1L);

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () ->
            productRepositoryImpl.getProductsForLocale(
                store, categoryIds, mock(Language.class), Constants.DEFAULT_LOCALE));
    verify(entityManager)
        .createQuery(
            "select count(p) from Product as p INNER JOIN p.availabilities pa INNER JOIN p.categories categs where p.merchantStore.id=:mId and categs.id in (:cid) and pa.region in (:lid) and p.available=1 and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#getProductsForLocale(MerchantStore, Set, Language, Locale)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>When {@link HashSet#HashSet()} add one.
   *   <li>Then throw {@link NoResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getProductsForLocale(MerchantStore, Set,
   * Language, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ProductRepositoryImpl.getProductsForLocale(MerchantStore, Set, Language, Locale)"
  })
  public void testGetProductsForLocale_givenOne_whenHashSetAddOne_thenThrowNoResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);

    HashSet<Long> categoryIds = new HashSet<>();
    categoryIds.add(1L);

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () ->
            productRepositoryImpl.getProductsForLocale(
                store, categoryIds, mock(Language.class), Constants.DEFAULT_LOCALE));
    verify(entityManager)
        .createQuery(
            "select count(p) from Product as p INNER JOIN p.availabilities pa INNER JOIN p.categories categs where p.merchantStore.id=:mId and categs.id in (:cid) and pa.region in (:lid) and p.available=1 and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#getProductsForLocale(MerchantStore, Set, Language, Locale)}.
   *
   * <ul>
   *   <li>When {@link HashSet#HashSet()}.
   *   <li>Then throw {@link NoResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getProductsForLocale(MerchantStore, Set,
   * Language, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ProductRepositoryImpl.getProductsForLocale(MerchantStore, Set, Language, Locale)"
  })
  public void testGetProductsForLocale_whenHashSet_thenThrowNoResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () ->
            productRepositoryImpl.getProductsForLocale(
                store, new HashSet<>(), mock(Language.class), Constants.DEFAULT_LOCALE));
    verify(entityManager)
        .createQuery(
            "select count(p) from Product as p INNER JOIN p.availabilities pa INNER JOIN p.categories categs where p.merchantStore.id=:mId and categs.id in (:cid) and pa.region in (:lid) and p.available=1 and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#getProductsForLocale(MerchantStore, Set, Language, Locale)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then throw {@link NoResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getProductsForLocale(MerchantStore, Set,
   * Language, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ProductRepositoryImpl.getProductsForLocale(MerchantStore, Set, Language, Locale)"
  })
  public void testGetProductsForLocale_whenNull_thenThrowNoResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () ->
            productRepositoryImpl.getProductsForLocale(
                store, new HashSet<>(), mock(Language.class), null));
    verify(entityManager)
        .createQuery(
            "select count(p) from Product as p INNER JOIN p.availabilities pa INNER JOIN p.categories categs where p.merchantStore.id=:mId and categs.id in (:cid) and pa.region in (:lid) and p.available=1 and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#getProductForLocale(long, Language, Locale)}.
   *
   * <ul>
   *   <li>Then throw {@link NoResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getProductForLocale(long, Language, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getProductForLocale(long, Language, Locale)"})
  public void testGetProductForLocale_thenThrowNoResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.getProductForLocale(1L, language, Constants.DEFAULT_LOCALE));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.availabilities pa join fetch p.descriptions pd join fetch p.merchantStore pm left join fetch pa.prices pap left join fetch pap.descriptions papd left join fetch p.images images left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.taxClass tx where p.id=:pid and pa.region in (:lid) and pd.language.id=:lang and papd.language.id=:lang and p.available=true and p.dateAvailable<=:dt ");
  }

  /**
   * Test {@link ProductRepositoryImpl#getProductsListByCategories(Set, Language)} with {@code
   * categoryIds}, {@code language}.
   *
   * <ul>
   *   <li>Given zero.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getProductsListByCategories(Set, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ProductRepositoryImpl.getProductsListByCategories(Set, Language)"
  })
  public void testGetProductsListByCategoriesWithCategoryIdsLanguage_givenZero() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    HashSet<Long> categoryIds = new HashSet<>();
    categoryIds.add(0L);

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.getProductsListByCategories(categoryIds, language));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.merchantStore merch join fetch p.availabilities pa left join fetch pa.prices pap join fetch p.descriptions pd join fetch p.categories categs left join fetch pap.descriptions papd left join fetch p.images images left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.taxClass tx where categs.id in (:cid) and pd.language.id=:lang and papd.language.id=:lang and p.available=true and p.dateAvailable<=:dt ");
  }

  /**
   * Test {@link ProductRepositoryImpl#getProductsListByCategories(Set, Language)} with {@code
   * categoryIds}, {@code language}.
   *
   * <ul>
   *   <li>When {@link HashSet#HashSet()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getProductsListByCategories(Set, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ProductRepositoryImpl.getProductsListByCategories(Set, Language)"
  })
  public void testGetProductsListByCategoriesWithCategoryIdsLanguage_whenHashSet() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    HashSet<Long> categoryIds = new HashSet<>();

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.getProductsListByCategories(categoryIds, language));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.merchantStore merch join fetch p.availabilities pa left join fetch pa.prices pap join fetch p.descriptions pd join fetch p.categories categs left join fetch pap.descriptions papd left join fetch p.images images left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.taxClass tx where categs.id in (:cid) and pd.language.id=:lang and papd.language.id=:lang and p.available=true and p.dateAvailable<=:dt ");
  }

  /**
   * Test {@link ProductRepositoryImpl#getProductsListByCategories(Set, Language)} with {@code
   * categoryIds}, {@code language}.
   *
   * <ul>
   *   <li>When {@link HashSet#HashSet()} add one.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getProductsListByCategories(Set, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List ProductRepositoryImpl.getProductsListByCategories(Set, Language)"
  })
  public void testGetProductsListByCategoriesWithCategoryIdsLanguage_whenHashSetAddOne() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    HashSet<Long> categoryIds = new HashSet<>();
    categoryIds.add(1L);
    categoryIds.add(0L);

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.getProductsListByCategories(categoryIds, language));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.merchantStore merch join fetch p.availabilities pa left join fetch pa.prices pap join fetch p.descriptions pd join fetch p.categories categs left join fetch pap.descriptions papd left join fetch p.images images left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.taxClass tx where categs.id in (:cid) and pd.language.id=:lang and papd.language.id=:lang and p.available=true and p.dateAvailable<=:dt ");
  }

  /**
   * Test {@link ProductRepositoryImpl#getProductsListByCategories(Set)} with {@code categoryIds}.
   *
   * <ul>
   *   <li>Given {@code 42}.
   *   <li>When {@link HashSet#HashSet()} add {@code 42}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getProductsListByCategories(Set)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductRepositoryImpl.getProductsListByCategories(Set)"})
  public void testGetProductsListByCategoriesWithCategoryIds_given42_whenHashSetAdd42() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    HashSet<Object> categoryIds = new HashSet<>();
    categoryIds.add("42");

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.getProductsListByCategories(categoryIds));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.merchantStore merch join fetch p.availabilities pa left join fetch pa.prices pap join fetch p.descriptions pd join fetch p.categories categs left join fetch pap.descriptions papd left join fetch p.images images left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.manufacturer manuf left join fetch p.type type left join fetch p.taxClass tx where categs.id in (:cid)");
  }

  /**
   * Test {@link ProductRepositoryImpl#getProductsListByCategories(Set)} with {@code categoryIds}.
   *
   * <ul>
   *   <li>Then throw {@link NoResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getProductsListByCategories(Set)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductRepositoryImpl.getProductsListByCategories(Set)"})
  public void testGetProductsListByCategoriesWithCategoryIds_thenThrowNoResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.getProductsListByCategories(new HashSet<>()));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.merchantStore merch join fetch p.availabilities pa left join fetch pa.prices pap join fetch p.descriptions pd join fetch p.categories categs left join fetch pap.descriptions papd left join fetch p.images images left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.manufacturer manuf left join fetch p.type type left join fetch p.taxClass tx where categs.id in (:cid)");
  }

  /**
   * Test {@link ProductRepositoryImpl#getProductsListByIds(Set)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>When {@link HashSet#HashSet()} add one.
   *   <li>Then throw {@link NoResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getProductsListByIds(Set)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductRepositoryImpl.getProductsListByIds(Set)"})
  public void testGetProductsListByIds_givenOne_whenHashSetAddOne_thenThrowNoResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    HashSet<Long> productds = new HashSet<>();
    productds.add(1L);
    productds.add(0L);

    // Act and Assert
    assertThrows(
        NoResultException.class, () -> productRepositoryImpl.getProductsListByIds(productds));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.descriptions pd join fetch p.merchantStore merch left join fetch p.availabilities pavail left join fetch p.type type left join fetch p.images images left join fetch pavail.prices pavailpr left join fetch pavailpr.descriptions pavailprdesc left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.variants pinst left join fetch pinst.variation pv left join fetch pv.productOption pvpo left join fetch pv.productOptionValue pvpov left join fetch pvpo.descriptions pvpod left join fetch pvpov.descriptions pvpovd left join fetch pinst.variationValue pvv left join fetch pvv.productOption pvvpo left join fetch pvv.productOptionValue pvvpov left join fetch pvvpo.descriptions povvpod left join fetch pvpov.descriptions povvpovd left join fetch pinst.availabilities pinsta left join fetch pinsta.prices pinstap left join fetch pinstap.descriptions pinstapdesc left join fetch pinst.productVariantGroup pinstg left join fetch pinstg.images pinstgimg left join fetch pinstgimg.descriptions where p.id in (:pid) and p.available=true and p.dateAvailable<=:dt ");
  }

  /**
   * Test {@link ProductRepositoryImpl#getProductsListByIds(Set)}.
   *
   * <ul>
   *   <li>Given zero.
   *   <li>When {@link HashSet#HashSet()} add zero.
   *   <li>Then throw {@link NoResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getProductsListByIds(Set)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductRepositoryImpl.getProductsListByIds(Set)"})
  public void testGetProductsListByIds_givenZero_whenHashSetAddZero_thenThrowNoResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    HashSet<Long> productds = new HashSet<>();
    productds.add(0L);

    // Act and Assert
    assertThrows(
        NoResultException.class, () -> productRepositoryImpl.getProductsListByIds(productds));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.descriptions pd join fetch p.merchantStore merch left join fetch p.availabilities pavail left join fetch p.type type left join fetch p.images images left join fetch pavail.prices pavailpr left join fetch pavailpr.descriptions pavailprdesc left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.variants pinst left join fetch pinst.variation pv left join fetch pv.productOption pvpo left join fetch pv.productOptionValue pvpov left join fetch pvpo.descriptions pvpod left join fetch pvpov.descriptions pvpovd left join fetch pinst.variationValue pvv left join fetch pvv.productOption pvvpo left join fetch pvv.productOptionValue pvvpov left join fetch pvvpo.descriptions povvpod left join fetch pvpov.descriptions povvpovd left join fetch pinst.availabilities pinsta left join fetch pinsta.prices pinstap left join fetch pinstap.descriptions pinstapdesc left join fetch pinst.productVariantGroup pinstg left join fetch pinstg.images pinstgimg left join fetch pinstgimg.descriptions where p.id in (:pid) and p.available=true and p.dateAvailable<=:dt ");
  }

  /**
   * Test {@link ProductRepositoryImpl#getProductsListByIds(Set)}.
   *
   * <ul>
   *   <li>When {@link HashSet#HashSet()}.
   *   <li>Then throw {@link NoResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getProductsListByIds(Set)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductRepositoryImpl.getProductsListByIds(Set)"})
  public void testGetProductsListByIds_whenHashSet_thenThrowNoResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    // Act and Assert
    assertThrows(
        NoResultException.class, () -> productRepositoryImpl.getProductsListByIds(new HashSet<>()));
    verify(entityManager)
        .createQuery(
            "select distinct p from Product as p join fetch p.descriptions pd join fetch p.merchantStore merch left join fetch p.availabilities pavail left join fetch p.type type left join fetch p.images images left join fetch pavail.prices pavailpr left join fetch pavailpr.descriptions pavailprdesc left join fetch p.categories categs left join fetch categs.descriptions categsd left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.relationships pr left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.variants pinst left join fetch pinst.variation pv left join fetch pv.productOption pvpo left join fetch pv.productOptionValue pvpov left join fetch pvpo.descriptions pvpod left join fetch pvpov.descriptions pvpovd left join fetch pinst.variationValue pvv left join fetch pvv.productOption pvvpo left join fetch pvv.productOptionValue pvvpov left join fetch pvvpo.descriptions povvpod left join fetch pvpov.descriptions povvpovd left join fetch pinst.availabilities pinsta left join fetch pinsta.prices pinstap left join fetch pinstap.descriptions pinstapdesc left join fetch pinst.productVariantGroup pinstg left join fetch pinstg.images pinstgimg left join fetch pinstgimg.descriptions where p.id in (:pid) and p.available=true and p.dateAvailable<=:dt ");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByStore(MerchantStore, Language, ProductCriteria)} with
   * {@code store}, {@code language}, {@code criteria}.
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByStore(MerchantStore, Language,
   * ProductCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductList ProductRepositoryImpl.listByStore(MerchantStore, Language, ProductCriteria)"
  })
  public void testListByStoreWithStoreLanguageCriteria() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);
    Language language = mock(Language.class);

    AttributeCriteria attributeCriteria = new AttributeCriteria();
    attributeCriteria.setAttributeCode("Attribute Code");
    attributeCriteria.setAttributeValue("42");

    AttributeCriteria attributeCriteria2 = new AttributeCriteria();
    attributeCriteria2.setAttributeCode("select count(distinct p) from Product as p");
    attributeCriteria2.setAttributeValue("42");

    ArrayList<AttributeCriteria> attributeCriteriaList = new ArrayList<>();
    attributeCriteriaList.add(attributeCriteria2);
    attributeCriteriaList.add(attributeCriteria);

    ProductCriteria criteria = mock(ProductCriteria.class);
    when(criteria.getAttributeCriteria()).thenReturn(attributeCriteriaList);
    when(criteria.getAvailable()).thenReturn(true);
    when(criteria.getOptionValueIds()).thenReturn(new ArrayList<>());
    when(criteria.getOrigin()).thenReturn("shop");
    when(criteria.getProductName()).thenReturn(" ");
    when(criteria.getManufacturerId()).thenReturn(1L);
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getLanguage()).thenReturn("en");
    when(criteria.getCategoryIds()).thenReturn(new ArrayList<>());
    when(criteria.getProductIds()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.listByStore(store, language, criteria));
    verify(criteria, atLeast(1)).getAttributeCriteria();
    verify(criteria, atLeast(1)).getAvailable();
    verify(criteria).getCategoryIds();
    verify(criteria).getManufacturerId();
    verify(criteria).getOptionValueIds();
    verify(criteria).getOrigin();
    verify(criteria).getProductIds();
    verify(criteria).getProductName();
    verify(criteria).getCode();
    verify(criteria, atLeast(1)).getLanguage();
    verify(entityManager)
        .createQuery(
            "select count(distinct p) from Product as p inner join p.descriptions pd INNER JOIN p.manufacturer manuf INNER JOIN p.attributes pattr INNER JOIN pattr.productOption po INNER JOIN pattr.productOptionValue pov  INNER JOIN pov.descriptions povd  where p.merchantStore.id=:mId and pd.language.code=:lang and manuf.id = :manufid and lower(p.sku) like :sku and po.code =:select count(distinct p) from Product as p and povd.description like :val0select count(distinct p) from Product as p and povd.language.code=:lang and p.available=true and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByStore(MerchantStore, Language, ProductCriteria)} with
   * {@code store}, {@code language}, {@code criteria}.
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByStore(MerchantStore, Language,
   * ProductCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductList ProductRepositoryImpl.listByStore(MerchantStore, Language, ProductCriteria)"
  })
  public void testListByStoreWithStoreLanguageCriteria2() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);
    Language language = mock(Language.class);

    AttributeCriteria attributeCriteria = new AttributeCriteria();
    attributeCriteria.setAttributeCode("Attribute Code");
    attributeCriteria.setAttributeValue("42");

    ArrayList<AttributeCriteria> attributeCriteriaList = new ArrayList<>();
    attributeCriteriaList.add(attributeCriteria);

    ProductCriteria criteria = mock(ProductCriteria.class);
    when(criteria.getAttributeCriteria()).thenReturn(attributeCriteriaList);
    when(criteria.getAvailable()).thenReturn(null);
    when(criteria.getOptionValueIds()).thenReturn(new ArrayList<>());
    when(criteria.getOrigin()).thenReturn("shop");
    when(criteria.getProductName()).thenReturn(" ");
    when(criteria.getManufacturerId()).thenReturn(1L);
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getLanguage()).thenReturn("en");
    when(criteria.getCategoryIds()).thenReturn(new ArrayList<>());
    when(criteria.getProductIds()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.listByStore(store, language, criteria));
    verify(criteria, atLeast(1)).getAttributeCriteria();
    verify(criteria).getAvailable();
    verify(criteria).getCategoryIds();
    verify(criteria).getManufacturerId();
    verify(criteria).getOptionValueIds();
    verify(criteria).getOrigin();
    verify(criteria).getProductIds();
    verify(criteria).getProductName();
    verify(criteria).getCode();
    verify(criteria, atLeast(1)).getLanguage();
    verify(entityManager)
        .createQuery(
            "select count(distinct p) from Product as p inner join p.descriptions pd INNER JOIN p.manufacturer manuf INNER JOIN p.attributes pattr INNER JOIN pattr.productOption po INNER JOIN pattr.productOptionValue pov  INNER JOIN pov.descriptions povd  where p.merchantStore.id=:mId and pd.language.code=:lang and manuf.id = :manufid and lower(p.sku) like :sku and po.code =:Attribute Code and povd.description like :val0Attribute Code and povd.language.code=:lang");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByStore(MerchantStore, Language, ProductCriteria)} with
   * {@code store}, {@code language}, {@code criteria}.
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByStore(MerchantStore, Language,
   * ProductCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductList ProductRepositoryImpl.listByStore(MerchantStore, Language, ProductCriteria)"
  })
  public void testListByStoreWithStoreLanguageCriteria3() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);
    Language language = mock(Language.class);

    AttributeCriteria attributeCriteria = new AttributeCriteria();
    attributeCriteria.setAttributeCode("Attribute Code");
    attributeCriteria.setAttributeValue("42");

    ArrayList<AttributeCriteria> attributeCriteriaList = new ArrayList<>();
    attributeCriteriaList.add(attributeCriteria);

    ProductCriteria criteria = mock(ProductCriteria.class);
    when(criteria.getAttributeCriteria()).thenReturn(attributeCriteriaList);
    when(criteria.getAvailable()).thenReturn(true);
    when(criteria.getOptionValueIds()).thenReturn(new ArrayList<>());
    when(criteria.getOrigin()).thenReturn("shop");
    when(criteria.getProductName()).thenReturn(" ");
    when(criteria.getManufacturerId()).thenReturn(null);
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getLanguage()).thenReturn("en");
    when(criteria.getCategoryIds()).thenReturn(new ArrayList<>());
    when(criteria.getProductIds()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.listByStore(store, language, criteria));
    verify(criteria, atLeast(1)).getAttributeCriteria();
    verify(criteria, atLeast(1)).getAvailable();
    verify(criteria).getCategoryIds();
    verify(criteria).getManufacturerId();
    verify(criteria).getOptionValueIds();
    verify(criteria).getOrigin();
    verify(criteria).getProductIds();
    verify(criteria).getProductName();
    verify(criteria).getCode();
    verify(criteria, atLeast(1)).getLanguage();
    verify(entityManager)
        .createQuery(
            "select count(distinct p) from Product as p inner join p.descriptions pd INNER JOIN p.attributes pattr INNER JOIN pattr.productOption po INNER JOIN pattr.productOptionValue pov  INNER JOIN pov.descriptions povd  where p.merchantStore.id=:mId and pd.language.code=:lang and lower(p.sku) like :sku and po.code =:Attribute Code and povd.description like :val0Attribute Code and povd.language.code=:lang and p.available=true and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByStore(MerchantStore, Language, ProductCriteria)} with
   * {@code store}, {@code language}, {@code criteria}.
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByStore(MerchantStore, Language,
   * ProductCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductList ProductRepositoryImpl.listByStore(MerchantStore, Language, ProductCriteria)"
  })
  public void testListByStoreWithStoreLanguageCriteria4() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);
    Language language = mock(Language.class);

    AttributeCriteria attributeCriteria = new AttributeCriteria();
    attributeCriteria.setAttributeCode("Attribute Code");
    attributeCriteria.setAttributeValue("42");

    ArrayList<AttributeCriteria> attributeCriteriaList = new ArrayList<>();
    attributeCriteriaList.add(attributeCriteria);

    ProductCriteria criteria = mock(ProductCriteria.class);
    when(criteria.getAttributeCriteria()).thenReturn(attributeCriteriaList);
    when(criteria.getAvailable()).thenReturn(true);
    when(criteria.getOptionValueIds()).thenReturn(new ArrayList<>());
    when(criteria.getOrigin()).thenReturn("shop");
    when(criteria.getProductName()).thenReturn(" ");
    when(criteria.getManufacturerId()).thenReturn(1L);
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getLanguage()).thenReturn(null);
    when(criteria.getCategoryIds()).thenReturn(new ArrayList<>());
    when(criteria.getProductIds()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.listByStore(store, language, criteria));
    verify(criteria, atLeast(1)).getAttributeCriteria();
    verify(criteria, atLeast(1)).getAvailable();
    verify(criteria).getCategoryIds();
    verify(criteria).getManufacturerId();
    verify(criteria).getOptionValueIds();
    verify(criteria).getOrigin();
    verify(criteria).getProductIds();
    verify(criteria).getProductName();
    verify(criteria).getCode();
    verify(criteria, atLeast(1)).getLanguage();
    verify(entityManager)
        .createQuery(
            "select count(distinct p) from Product as p inner join p.descriptions pd INNER JOIN p.manufacturer manuf INNER JOIN p.attributes pattr INNER JOIN pattr.productOption po INNER JOIN pattr.productOptionValue pov  INNER JOIN pov.descriptions povd  where p.merchantStore.id=:mId and manuf.id = :manufid and lower(p.sku) like :sku and po.code =:Attribute Code and povd.description like :val0Attribute Code and p.available=true and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByStore(MerchantStore, Language, ProductCriteria)} with
   * {@code store}, {@code language}, {@code criteria}.
   *
   * <ul>
   *   <li>Given {@code _all}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByStore(MerchantStore, Language,
   * ProductCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductList ProductRepositoryImpl.listByStore(MerchantStore, Language, ProductCriteria)"
  })
  public void testListByStoreWithStoreLanguageCriteria_givenAll() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);
    Language language = mock(Language.class);

    AttributeCriteria attributeCriteria = new AttributeCriteria();
    attributeCriteria.setAttributeCode("Attribute Code");
    attributeCriteria.setAttributeValue("42");

    ArrayList<AttributeCriteria> attributeCriteriaList = new ArrayList<>();
    attributeCriteriaList.add(attributeCriteria);

    ProductCriteria criteria = mock(ProductCriteria.class);
    when(criteria.getAttributeCriteria()).thenReturn(attributeCriteriaList);
    when(criteria.getAvailable()).thenReturn(true);
    when(criteria.getOptionValueIds()).thenReturn(new ArrayList<>());
    when(criteria.getOrigin()).thenReturn("shop");
    when(criteria.getProductName()).thenReturn(" ");
    when(criteria.getManufacturerId()).thenReturn(1L);
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getLanguage()).thenReturn("_all");
    when(criteria.getCategoryIds()).thenReturn(new ArrayList<>());
    when(criteria.getProductIds()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.listByStore(store, language, criteria));
    verify(criteria, atLeast(1)).getAttributeCriteria();
    verify(criteria, atLeast(1)).getAvailable();
    verify(criteria).getCategoryIds();
    verify(criteria).getManufacturerId();
    verify(criteria).getOptionValueIds();
    verify(criteria).getOrigin();
    verify(criteria).getProductIds();
    verify(criteria).getProductName();
    verify(criteria).getCode();
    verify(criteria, atLeast(1)).getLanguage();
    verify(entityManager)
        .createQuery(
            "select count(distinct p) from Product as p inner join p.descriptions pd INNER JOIN p.manufacturer manuf INNER JOIN p.attributes pattr INNER JOIN pattr.productOption po INNER JOIN pattr.productOptionValue pov  INNER JOIN pov.descriptions povd  where p.merchantStore.id=:mId and manuf.id = :manufid and lower(p.sku) like :sku and po.code =:Attribute Code and povd.description like :val0Attribute Code and p.available=true and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByStore(MerchantStore, Language, ProductCriteria)} with
   * {@code store}, {@code language}, {@code criteria}.
   *
   * <ul>
   *   <li>Given {@link ArrayList#ArrayList()} add one.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByStore(MerchantStore, Language,
   * ProductCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductList ProductRepositoryImpl.listByStore(MerchantStore, Language, ProductCriteria)"
  })
  public void testListByStoreWithStoreLanguageCriteria_givenArrayListAddOne() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);
    Language language = mock(Language.class);

    AttributeCriteria attributeCriteria = new AttributeCriteria();
    attributeCriteria.setAttributeCode("Attribute Code");
    attributeCriteria.setAttributeValue("42");

    ArrayList<AttributeCriteria> attributeCriteriaList = new ArrayList<>();
    attributeCriteriaList.add(attributeCriteria);

    ArrayList<Long> resultLongList = new ArrayList<>();
    resultLongList.add(1L);

    ProductCriteria criteria = mock(ProductCriteria.class);
    when(criteria.getAttributeCriteria()).thenReturn(attributeCriteriaList);
    when(criteria.getAvailable()).thenReturn(true);
    when(criteria.getOptionValueIds()).thenReturn(resultLongList);
    when(criteria.getOrigin()).thenReturn("shop");
    when(criteria.getProductName()).thenReturn(" ");
    when(criteria.getManufacturerId()).thenReturn(1L);
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getLanguage()).thenReturn("en");
    when(criteria.getCategoryIds()).thenReturn(new ArrayList<>());
    when(criteria.getProductIds()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.listByStore(store, language, criteria));
    verify(criteria, atLeast(1)).getAttributeCriteria();
    verify(criteria, atLeast(1)).getAvailable();
    verify(criteria).getCategoryIds();
    verify(criteria).getManufacturerId();
    verify(criteria).getOptionValueIds();
    verify(criteria).getOrigin();
    verify(criteria).getProductIds();
    verify(criteria).getProductName();
    verify(criteria).getCode();
    verify(criteria, atLeast(1)).getLanguage();
    verify(entityManager)
        .createQuery(
            "select count(distinct p) from Product as p inner join p.descriptions pd INNER JOIN p.manufacturer manuf INNER JOIN p.attributes pattr INNER JOIN pattr.productOption po INNER JOIN pattr.productOptionValue pov  INNER JOIN pov.descriptions povd  where p.merchantStore.id=:mId and pd.language.code=:lang and manuf.id = :manufid and lower(p.sku) like :sku and po.code =:Attribute Code and povd.description like :val0Attribute Code and povd.language.code=:lang and pov.id in (:povid) and p.available=true and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByStore(MerchantStore, Language, ProductCriteria)} with
   * {@code store}, {@code language}, {@code criteria}.
   *
   * <ul>
   *   <li>Given {@link ArrayList#ArrayList()} add one.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByStore(MerchantStore, Language,
   * ProductCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductList ProductRepositoryImpl.listByStore(MerchantStore, Language, ProductCriteria)"
  })
  public void testListByStoreWithStoreLanguageCriteria_givenArrayListAddOne2() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);
    Language language = mock(Language.class);

    ArrayList<Long> resultLongList = new ArrayList<>();
    resultLongList.add(1L);

    AttributeCriteria attributeCriteria = new AttributeCriteria();
    attributeCriteria.setAttributeCode("Attribute Code");
    attributeCriteria.setAttributeValue("42");

    ArrayList<AttributeCriteria> attributeCriteriaList = new ArrayList<>();
    attributeCriteriaList.add(attributeCriteria);

    ProductCriteria criteria = mock(ProductCriteria.class);
    when(criteria.getAttributeCriteria()).thenReturn(attributeCriteriaList);
    when(criteria.getAvailable()).thenReturn(true);
    when(criteria.getOptionValueIds()).thenReturn(new ArrayList<>());
    when(criteria.getOrigin()).thenReturn("shop");
    when(criteria.getProductName()).thenReturn(" ");
    when(criteria.getManufacturerId()).thenReturn(1L);
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getLanguage()).thenReturn("en");
    when(criteria.getCategoryIds()).thenReturn(resultLongList);
    when(criteria.getProductIds()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.listByStore(store, language, criteria));
    verify(criteria, atLeast(1)).getAttributeCriteria();
    verify(criteria, atLeast(1)).getAvailable();
    verify(criteria).getCategoryIds();
    verify(criteria).getManufacturerId();
    verify(criteria).getOptionValueIds();
    verify(criteria).getOrigin();
    verify(criteria).getProductIds();
    verify(criteria).getProductName();
    verify(criteria).getCode();
    verify(criteria, atLeast(1)).getLanguage();
    verify(entityManager)
        .createQuery(
            "select count(distinct p) from Product as p inner join p.descriptions pd INNER JOIN p.categories categs INNER JOIN p.manufacturer manuf INNER JOIN p.attributes pattr INNER JOIN pattr.productOption po INNER JOIN pattr.productOptionValue pov  INNER JOIN pov.descriptions povd  where p.merchantStore.id=:mId and pd.language.code=:lang and categs.id in (:cid) and manuf.id = :manufid and lower(p.sku) like :sku and po.code =:Attribute Code and povd.description like :val0Attribute Code and povd.language.code=:lang and p.available=true and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByStore(MerchantStore, Language, ProductCriteria)} with
   * {@code store}, {@code language}, {@code criteria}.
   *
   * <ul>
   *   <li>Given {@link ArrayList#ArrayList()} add one.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByStore(MerchantStore, Language,
   * ProductCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductList ProductRepositoryImpl.listByStore(MerchantStore, Language, ProductCriteria)"
  })
  public void testListByStoreWithStoreLanguageCriteria_givenArrayListAddOne3() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);
    Language language = mock(Language.class);

    ArrayList<Long> resultLongList = new ArrayList<>();
    resultLongList.add(1L);

    AttributeCriteria attributeCriteria = new AttributeCriteria();
    attributeCriteria.setAttributeCode("Attribute Code");
    attributeCriteria.setAttributeValue("42");

    ArrayList<AttributeCriteria> attributeCriteriaList = new ArrayList<>();
    attributeCriteriaList.add(attributeCriteria);

    ProductCriteria criteria = mock(ProductCriteria.class);
    when(criteria.getAttributeCriteria()).thenReturn(attributeCriteriaList);
    when(criteria.getAvailable()).thenReturn(true);
    when(criteria.getOptionValueIds()).thenReturn(new ArrayList<>());
    when(criteria.getOrigin()).thenReturn("shop");
    when(criteria.getProductName()).thenReturn(" ");
    when(criteria.getManufacturerId()).thenReturn(1L);
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getLanguage()).thenReturn("en");
    when(criteria.getCategoryIds()).thenReturn(new ArrayList<>());
    when(criteria.getProductIds()).thenReturn(resultLongList);

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.listByStore(store, language, criteria));
    verify(criteria, atLeast(1)).getAttributeCriteria();
    verify(criteria, atLeast(1)).getAvailable();
    verify(criteria).getCategoryIds();
    verify(criteria).getManufacturerId();
    verify(criteria).getOptionValueIds();
    verify(criteria).getOrigin();
    verify(criteria).getProductIds();
    verify(criteria).getProductName();
    verify(criteria).getCode();
    verify(criteria, atLeast(1)).getLanguage();
    verify(entityManager)
        .createQuery(
            "select count(distinct p) from Product as p inner join p.descriptions pd INNER JOIN p.manufacturer manuf INNER JOIN p.attributes pattr INNER JOIN pattr.productOption po INNER JOIN pattr.productOptionValue pov  INNER JOIN pov.descriptions povd  where p.merchantStore.id=:mId and p.id in (:pId) and pd.language.code=:lang and manuf.id = :manufid and lower(p.sku) like :sku and po.code =:Attribute Code and povd.description like :val0Attribute Code and povd.language.code=:lang and p.available=true and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByStore(MerchantStore, Language, ProductCriteria)} with
   * {@code store}, {@code language}, {@code criteria}.
   *
   * <ul>
   *   <li>Given {@link ArrayList#ArrayList()} add one.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByStore(MerchantStore, Language,
   * ProductCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductList ProductRepositoryImpl.listByStore(MerchantStore, Language, ProductCriteria)"
  })
  public void testListByStoreWithStoreLanguageCriteria_givenArrayListAddOne4() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);
    Language language = mock(Language.class);

    ArrayList<Long> resultLongList = new ArrayList<>();
    resultLongList.add(1L);

    ProductCriteria criteria = mock(ProductCriteria.class);
    when(criteria.getAvailable()).thenReturn(true);
    when(criteria.getAttributeCriteria()).thenReturn(new ArrayList<>());
    when(criteria.getOptionValueIds()).thenReturn(resultLongList);
    when(criteria.getOrigin()).thenReturn("shop");
    when(criteria.getProductName()).thenReturn(" ");
    when(criteria.getManufacturerId()).thenReturn(1L);
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getLanguage()).thenReturn("en");
    when(criteria.getCategoryIds()).thenReturn(new ArrayList<>());
    when(criteria.getProductIds()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.listByStore(store, language, criteria));
    verify(criteria, atLeast(1)).getAttributeCriteria();
    verify(criteria, atLeast(1)).getAvailable();
    verify(criteria).getCategoryIds();
    verify(criteria).getManufacturerId();
    verify(criteria, atLeast(1)).getOptionValueIds();
    verify(criteria).getOrigin();
    verify(criteria).getProductIds();
    verify(criteria).getProductName();
    verify(criteria).getCode();
    verify(criteria, atLeast(1)).getLanguage();
    verify(entityManager)
        .createQuery(
            "select count(distinct p) from Product as p inner join p.descriptions pd INNER JOIN p.manufacturer manuf INNER JOIN p.attributes pattr INNER JOIN pattr.productOption po INNER JOIN pattr.productOptionValue pov  INNER JOIN pov.descriptions povd  where p.merchantStore.id=:mId and pd.language.code=:lang and manuf.id = :manufid and lower(p.sku) like :sku and pov.id in (:povid) and p.available=true and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByStore(MerchantStore, Language, ProductCriteria)} with
   * {@code store}, {@code language}, {@code criteria}.
   *
   * <ul>
   *   <li>Given {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByStore(MerchantStore, Language,
   * ProductCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductList ProductRepositoryImpl.listByStore(MerchantStore, Language, ProductCriteria)"
  })
  public void testListByStoreWithStoreLanguageCriteria_givenFalse() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);
    Language language = mock(Language.class);

    AttributeCriteria attributeCriteria = new AttributeCriteria();
    attributeCriteria.setAttributeCode("Attribute Code");
    attributeCriteria.setAttributeValue("42");

    ArrayList<AttributeCriteria> attributeCriteriaList = new ArrayList<>();
    attributeCriteriaList.add(attributeCriteria);

    ProductCriteria criteria = mock(ProductCriteria.class);
    when(criteria.getAttributeCriteria()).thenReturn(attributeCriteriaList);
    when(criteria.getAvailable()).thenReturn(false);
    when(criteria.getOptionValueIds()).thenReturn(new ArrayList<>());
    when(criteria.getOrigin()).thenReturn("shop");
    when(criteria.getProductName()).thenReturn(" ");
    when(criteria.getManufacturerId()).thenReturn(1L);
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getLanguage()).thenReturn("en");
    when(criteria.getCategoryIds()).thenReturn(new ArrayList<>());
    when(criteria.getProductIds()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.listByStore(store, language, criteria));
    verify(criteria, atLeast(1)).getAttributeCriteria();
    verify(criteria, atLeast(1)).getAvailable();
    verify(criteria).getCategoryIds();
    verify(criteria).getManufacturerId();
    verify(criteria).getOptionValueIds();
    verify(criteria).getOrigin();
    verify(criteria).getProductIds();
    verify(criteria).getProductName();
    verify(criteria).getCode();
    verify(criteria, atLeast(1)).getLanguage();
    verify(entityManager)
        .createQuery(
            "select count(distinct p) from Product as p inner join p.descriptions pd INNER JOIN p.manufacturer manuf INNER JOIN p.attributes pattr INNER JOIN pattr.productOption po INNER JOIN pattr.productOptionValue pov  INNER JOIN pov.descriptions povd  where p.merchantStore.id=:mId and pd.language.code=:lang and manuf.id = :manufid and lower(p.sku) like :sku and po.code =:Attribute Code and povd.description like :val0Attribute Code and povd.language.code=:lang and p.available=false or p.dateAvailable>:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByStore(MerchantStore, Language, ProductCriteria)} with
   * {@code store}, {@code language}, {@code criteria}.
   *
   * <ul>
   *   <li>Given {@code true}.
   *   <li>Then throw {@link NoResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByStore(MerchantStore, Language,
   * ProductCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductList ProductRepositoryImpl.listByStore(MerchantStore, Language, ProductCriteria)"
  })
  public void testListByStoreWithStoreLanguageCriteria_givenTrue_thenThrowNoResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);
    Language language = mock(Language.class);

    ProductCriteria criteria = mock(ProductCriteria.class);
    when(criteria.getAvailable()).thenReturn(true);
    when(criteria.getAttributeCriteria()).thenReturn(new ArrayList<>());
    when(criteria.getOptionValueIds()).thenReturn(new ArrayList<>());
    when(criteria.getOrigin()).thenReturn("shop");
    when(criteria.getProductName()).thenReturn(" ");
    when(criteria.getManufacturerId()).thenReturn(1L);
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getLanguage()).thenReturn("en");
    when(criteria.getCategoryIds()).thenReturn(new ArrayList<>());
    when(criteria.getProductIds()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.listByStore(store, language, criteria));
    verify(criteria).getAttributeCriteria();
    verify(criteria, atLeast(1)).getAvailable();
    verify(criteria).getCategoryIds();
    verify(criteria).getManufacturerId();
    verify(criteria).getOptionValueIds();
    verify(criteria).getOrigin();
    verify(criteria).getProductIds();
    verify(criteria).getProductName();
    verify(criteria).getCode();
    verify(criteria, atLeast(1)).getLanguage();
    verify(entityManager)
        .createQuery(
            "select count(distinct p) from Product as p inner join p.descriptions pd INNER JOIN p.manufacturer manuf where p.merchantStore.id=:mId and pd.language.code=:lang and manuf.id = :manufid and lower(p.sku) like :sku and p.available=true and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByStore(MerchantStore, Language, ProductCriteria)} with
   * {@code store}, {@code language}, {@code criteria}.
   *
   * <ul>
   *   <li>Then throw {@link NoResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByStore(MerchantStore, Language,
   * ProductCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductList ProductRepositoryImpl.listByStore(MerchantStore, Language, ProductCriteria)"
  })
  public void testListByStoreWithStoreLanguageCriteria_thenThrowNoResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);
    Language language = mock(Language.class);

    AttributeCriteria attributeCriteria = new AttributeCriteria();
    attributeCriteria.setAttributeCode("Attribute Code");
    attributeCriteria.setAttributeValue("42");

    ArrayList<AttributeCriteria> attributeCriteriaList = new ArrayList<>();
    attributeCriteriaList.add(attributeCriteria);

    ProductCriteria criteria = mock(ProductCriteria.class);
    when(criteria.getAttributeCriteria()).thenReturn(attributeCriteriaList);
    when(criteria.getAvailable()).thenReturn(true);
    when(criteria.getOptionValueIds()).thenReturn(new ArrayList<>());
    when(criteria.getOrigin()).thenReturn("shop");
    when(criteria.getProductName()).thenReturn(" ");
    when(criteria.getManufacturerId()).thenReturn(1L);
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getLanguage()).thenReturn("en");
    when(criteria.getCategoryIds()).thenReturn(new ArrayList<>());
    when(criteria.getProductIds()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.listByStore(store, language, criteria));
    verify(criteria, atLeast(1)).getAttributeCriteria();
    verify(criteria, atLeast(1)).getAvailable();
    verify(criteria).getCategoryIds();
    verify(criteria).getManufacturerId();
    verify(criteria).getOptionValueIds();
    verify(criteria).getOrigin();
    verify(criteria).getProductIds();
    verify(criteria).getProductName();
    verify(criteria).getCode();
    verify(criteria, atLeast(1)).getLanguage();
    verify(entityManager)
        .createQuery(
            "select count(distinct p) from Product as p inner join p.descriptions pd INNER JOIN p.manufacturer manuf INNER JOIN p.attributes pattr INNER JOIN pattr.productOption po INNER JOIN pattr.productOptionValue pov  INNER JOIN pov.descriptions povd  where p.merchantStore.id=:mId and pd.language.code=:lang and manuf.id = :manufid and lower(p.sku) like :sku and po.code =:Attribute Code and povd.description like :val0Attribute Code and povd.language.code=:lang and p.available=true and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByStore(MerchantStore, Language, ProductCriteria)} with
   * {@code store}, {@code language}, {@code criteria}.
   *
   * <ul>
   *   <li>When {@link ProductCriteria} {@link ProductCriteria#getCode()} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByStore(MerchantStore, Language,
   * ProductCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductList ProductRepositoryImpl.listByStore(MerchantStore, Language, ProductCriteria)"
  })
  public void testListByStoreWithStoreLanguageCriteria_whenProductCriteriaGetCodeReturnNull() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());
    MerchantStore store = mock(MerchantStore.class);
    Language language = mock(Language.class);

    AttributeCriteria attributeCriteria = new AttributeCriteria();
    attributeCriteria.setAttributeCode("Attribute Code");
    attributeCriteria.setAttributeValue("42");

    ArrayList<AttributeCriteria> attributeCriteriaList = new ArrayList<>();
    attributeCriteriaList.add(attributeCriteria);

    ProductCriteria criteria = mock(ProductCriteria.class);
    when(criteria.getAttributeCriteria()).thenReturn(attributeCriteriaList);
    when(criteria.getAvailable()).thenReturn(true);
    when(criteria.getOptionValueIds()).thenReturn(new ArrayList<>());
    when(criteria.getOrigin()).thenReturn("shop");
    when(criteria.getProductName()).thenReturn(" ");
    when(criteria.getManufacturerId()).thenReturn(1L);
    when(criteria.getCode()).thenReturn(null);
    when(criteria.getLanguage()).thenReturn("en");
    when(criteria.getCategoryIds()).thenReturn(new ArrayList<>());
    when(criteria.getProductIds()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.listByStore(store, language, criteria));
    verify(criteria, atLeast(1)).getAttributeCriteria();
    verify(criteria, atLeast(1)).getAvailable();
    verify(criteria).getCategoryIds();
    verify(criteria).getManufacturerId();
    verify(criteria).getOptionValueIds();
    verify(criteria).getOrigin();
    verify(criteria).getProductIds();
    verify(criteria).getProductName();
    verify(criteria).getCode();
    verify(criteria, atLeast(1)).getLanguage();
    verify(entityManager)
        .createQuery(
            "select count(distinct p) from Product as p inner join p.descriptions pd INNER JOIN p.manufacturer manuf INNER JOIN p.attributes pattr INNER JOIN pattr.productOption po INNER JOIN pattr.productOptionValue pov  INNER JOIN pov.descriptions povd  where p.merchantStore.id=:mId and pd.language.code=:lang and manuf.id = :manufid and po.code =:Attribute Code and povd.description like :val0Attribute Code and povd.language.code=:lang and p.available=true and p.dateAvailable<=:dt");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByStore(MerchantStore)} with {@code store}.
   *
   * <ul>
   *   <li>Then throw {@link NoResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByStore(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductRepositoryImpl.listByStore(MerchantStore)"})
  public void testListByStoreWithStore_thenThrowNoResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    // Act and Assert
    assertThrows(
        NoResultException.class,
        () -> productRepositoryImpl.listByStore(mock(MerchantStore.class)));
    verify(entityManager)
        .createQuery(
            "select p from Product as p join fetch p.merchantStore merch join fetch p.availabilities pa left join fetch pa.prices pap join fetch p.descriptions pd left join fetch p.categories categs left join fetch pap.descriptions papd left join fetch p.images images left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.taxClass tx where merch.id=:mid");
  }

  /**
   * Test {@link ProductRepositoryImpl#listByTaxClass(TaxClass)}.
   *
   * <ul>
   *   <li>Then throw {@link NoResultException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#listByTaxClass(TaxClass)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductRepositoryImpl.listByTaxClass(TaxClass)"})
  public void testListByTaxClass_thenThrowNoResultException() {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    // Act and Assert
    assertThrows(
        NoResultException.class, () -> productRepositoryImpl.listByTaxClass(mock(TaxClass.class)));
    verify(entityManager)
        .createQuery(
            "select p from Product as p join fetch p.merchantStore merch join fetch p.availabilities pa left join fetch pa.prices pap join fetch p.descriptions pd join fetch p.categories categs left join fetch pap.descriptions papd left join fetch p.images images left join fetch p.attributes pattr left join fetch pattr.productOption po left join fetch po.descriptions pod left join fetch pattr.productOptionValue pov left join fetch pov.descriptions povd left join fetch p.manufacturer manuf left join fetch manuf.descriptions manufd left join fetch p.type type left join fetch p.taxClass tx where tx.id=:tid");
  }
}
