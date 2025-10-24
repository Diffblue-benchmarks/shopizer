package com.salesmanager.core.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentDescriptionDiffblueTest {
  /**
   * Test {@link ContentDescription#ContentDescription()}.
   *
   * <p>Method under test: {@link ContentDescription#ContentDescription()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentDescription.<init>()"})
  public void testNewContentDescription() {
    // Arrange and Act
    ContentDescription actualContentDescription = new ContentDescription();

    // Assert
    assertNull(actualContentDescription.getContent());
    assertNull(actualContentDescription.getLanguage());
    assertNull(actualContentDescription.getId());
    AuditSection auditSection = actualContentDescription.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(actualContentDescription.getDescription());
    assertNull(actualContentDescription.getName());
    assertNull(actualContentDescription.getTitle());
    assertNull(actualContentDescription.getMetatagDescription());
    assertNull(actualContentDescription.getMetatagKeywords());
    assertNull(actualContentDescription.getMetatagTitle());
    assertNull(actualContentDescription.getSeUrl());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
  }

  /**
   * Test {@link ContentDescription#ContentDescription(String, Language)}.
   *
   * <p>Method under test: {@link ContentDescription#ContentDescription(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentDescription.<init>(String, Language)"})
  public void testNewContentDescription2() {
    // Arrange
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
    ContentDescription actualContentDescription = new ContentDescription("Name", language);

    // Assert
    assertEquals("Name", actualContentDescription.getName());
    assertNull(actualContentDescription.getContent());
    assertNull(actualContentDescription.getDescription());
    assertNull(actualContentDescription.getTitle());
    assertNull(actualContentDescription.getMetatagDescription());
    assertNull(actualContentDescription.getMetatagKeywords());
    assertNull(actualContentDescription.getMetatagTitle());
    assertNull(actualContentDescription.getSeUrl());
    assertEquals(0L, actualContentDescription.getId().longValue());
    assertSame(language, actualContentDescription.getLanguage());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ContentDescription#setContent(Content)}
   *   <li>{@link ContentDescription#setMetatagDescription(String)}
   *   <li>{@link ContentDescription#setMetatagKeywords(String)}
   *   <li>{@link ContentDescription#setMetatagTitle(String)}
   *   <li>{@link ContentDescription#setSeUrl(String)}
   *   <li>{@link ContentDescription#getContent()}
   *   <li>{@link ContentDescription#getMetatagDescription()}
   *   <li>{@link ContentDescription#getMetatagKeywords()}
   *   <li>{@link ContentDescription#getMetatagTitle()}
   *   <li>{@link ContentDescription#getSeUrl()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Content ContentDescription.getContent()",
    "String ContentDescription.getMetatagDescription()",
    "String ContentDescription.getMetatagKeywords()",
    "String ContentDescription.getMetatagTitle()",
    "String ContentDescription.getSeUrl()",
    "void ContentDescription.setContent(Content)",
    "void ContentDescription.setMetatagDescription(String)",
    "void ContentDescription.setMetatagKeywords(String)",
    "void ContentDescription.setMetatagTitle(String)",
    "void ContentDescription.setSeUrl(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    ContentDescription contentDescription = new ContentDescription();

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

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

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection2);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit2);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country2);
    parent2.setCurrency(currency2);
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
    parent2.setZone(zone);

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit);
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country);
    merchantStore.setCurrency(currency);
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(defaultLanguage);
    merchantStore.setDomainName("Domain Name");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("Invoice Template");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(parent2);
    merchantStore.setRetailer(true);
    merchantStore.setSeizeunitcode("42");
    merchantStore.setStoreEmailAddress("42 Main St");
    merchantStore.setStoreLogo("Store Logo");
    merchantStore.setStoreTemplate("Store Template");
    merchantStore.setStoreaddress("42 Main St");
    merchantStore.setStorecity("Storecity");
    merchantStore.setStorename("Storename");
    merchantStore.setStorephone("6625550144");
    merchantStore.setStorepostalcode("Storepostalcode");
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("Storestateprovince");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("42");
    merchantStore.setZone(zone2);

    Content content = new Content();
    content.setAuditSection(auditSection);
    content.setCode("Code");
    content.setContentPosition(ContentPosition.LEFT);
    content.setContentType(ContentType.BOX);
    content.setDescriptions(new ArrayList<>());
    content.setId(1L);
    content.setLinkToMenu(true);
    content.setMerchantStore(merchantStore);
    content.setProductGroup("Product Group");
    content.setSortOrder(1);
    content.setVisible(true);

    // Act
    contentDescription.setContent(content);
    contentDescription.setMetatagDescription("Metatag Description");
    contentDescription.setMetatagKeywords("Metatag Keywords");
    contentDescription.setMetatagTitle("Dr");
    contentDescription.setSeUrl("https://example.org/example");
    Content actualContent = contentDescription.getContent();
    String actualMetatagDescription = contentDescription.getMetatagDescription();
    String actualMetatagKeywords = contentDescription.getMetatagKeywords();
    String actualMetatagTitle = contentDescription.getMetatagTitle();

    // Assert
    assertEquals("Dr", actualMetatagTitle);
    assertEquals("Metatag Description", actualMetatagDescription);
    assertEquals("Metatag Keywords", actualMetatagKeywords);
    assertEquals("https://example.org/example", contentDescription.getSeUrl());
    assertSame(content, actualContent);
  }
}
