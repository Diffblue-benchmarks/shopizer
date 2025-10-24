package com.salesmanager.core.model.user;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.CredentialsReset;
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
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class UserDiffblueTest {
  /**
   * Test {@link User#User()}.
   *
   * <p>Method under test: {@link User#User()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void User.<init>()"})
  public void testNewUser() {
    // Arrange and Act
    User actualUser = new User();

    // Assert
    assertNull(actualUser.getCredentialsResetRequest());
    assertNull(actualUser.getMerchantStore());
    assertNull(actualUser.getDefaultLanguage());
    assertNull(actualUser.getId());
    assertNull(actualUser.getAdminEmail());
    assertNull(actualUser.getAdminName());
    assertNull(actualUser.getAdminPassword());
    assertNull(actualUser.getAnswer1());
    assertNull(actualUser.getAnswer2());
    assertNull(actualUser.getAnswer3());
    assertNull(actualUser.getFirstName());
    assertNull(actualUser.getLastName());
    assertNull(actualUser.getQuestion1());
    assertNull(actualUser.getQuestion2());
    assertNull(actualUser.getQuestion3());
    assertNull(actualUser.getLastAccess());
    assertNull(actualUser.getLoginTime());
    assertTrue(actualUser.isNew());
    assertTrue(actualUser.isActive());
    assertTrue(actualUser.getGroups().isEmpty());
  }

  /**
   * Test {@link User#User(String, String, String)}.
   *
   * <p>Method under test: {@link User#User(String, String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void User.<init>(String, String, String)"})
  public void testNewUser2() {
    // Arrange and Act
    User actualUser = new User("janedoe", "iloveyou", "jane.doe@example.org");

    // Assert
    assertEquals("iloveyou", actualUser.getAdminPassword());
    assertEquals("jane.doe@example.org", actualUser.getAdminEmail());
    assertEquals("janedoe", actualUser.getAdminName());
    assertNull(actualUser.getCredentialsResetRequest());
    assertNull(actualUser.getMerchantStore());
    assertNull(actualUser.getDefaultLanguage());
    assertNull(actualUser.getId());
    assertNull(actualUser.getAnswer1());
    assertNull(actualUser.getAnswer2());
    assertNull(actualUser.getAnswer3());
    assertNull(actualUser.getFirstName());
    assertNull(actualUser.getLastName());
    assertNull(actualUser.getQuestion1());
    assertNull(actualUser.getQuestion2());
    assertNull(actualUser.getQuestion3());
    assertNull(actualUser.getLastAccess());
    assertNull(actualUser.getLoginTime());
    assertTrue(actualUser.isNew());
    assertTrue(actualUser.isActive());
    assertTrue(actualUser.getGroups().isEmpty());
  }

  /**
   * Test {@link User#getId()}.
   *
   * <p>Method under test: {@link User#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Long User.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new User().getId());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link User#setActive(boolean)}
   *   <li>{@link User#setAdminEmail(String)}
   *   <li>{@link User#setAdminName(String)}
   *   <li>{@link User#setAdminPassword(String)}
   *   <li>{@link User#setAnswer1(String)}
   *   <li>{@link User#setAnswer2(String)}
   *   <li>{@link User#setAnswer3(String)}
   *   <li>{@link User#setAuditSection(AuditSection)}
   *   <li>{@link User#setCredentialsResetRequest(CredentialsReset)}
   *   <li>{@link User#setDefaultLanguage(Language)}
   *   <li>{@link User#setFirstName(String)}
   *   <li>{@link User#setGroups(List)}
   *   <li>{@link User#setId(Long)}
   *   <li>{@link User#setLastAccess(Date)}
   *   <li>{@link User#setLastName(String)}
   *   <li>{@link User#setLoginTime(Date)}
   *   <li>{@link User#setMerchantStore(MerchantStore)}
   *   <li>{@link User#setQuestion1(String)}
   *   <li>{@link User#setQuestion2(String)}
   *   <li>{@link User#setQuestion3(String)}
   *   <li>{@link User#getAdminEmail()}
   *   <li>{@link User#getAdminName()}
   *   <li>{@link User#getAdminPassword()}
   *   <li>{@link User#getAnswer1()}
   *   <li>{@link User#getAnswer2()}
   *   <li>{@link User#getAnswer3()}
   *   <li>{@link User#getAuditSection()}
   *   <li>{@link User#getCredentialsResetRequest()}
   *   <li>{@link User#getDefaultLanguage()}
   *   <li>{@link User#getFirstName()}
   *   <li>{@link User#getGroups()}
   *   <li>{@link User#getLastAccess()}
   *   <li>{@link User#getLastName()}
   *   <li>{@link User#getLoginTime()}
   *   <li>{@link User#getMerchantStore()}
   *   <li>{@link User#getQuestion1()}
   *   <li>{@link User#getQuestion2()}
   *   <li>{@link User#getQuestion3()}
   *   <li>{@link User#isActive()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String User.getAdminEmail()",
    "String User.getAdminName()",
    "String User.getAdminPassword()",
    "String User.getAnswer1()",
    "String User.getAnswer2()",
    "String User.getAnswer3()",
    "AuditSection User.getAuditSection()",
    "CredentialsReset User.getCredentialsResetRequest()",
    "Language User.getDefaultLanguage()",
    "String User.getFirstName()",
    "List User.getGroups()",
    "Date User.getLastAccess()",
    "String User.getLastName()",
    "Date User.getLoginTime()",
    "MerchantStore User.getMerchantStore()",
    "String User.getQuestion1()",
    "String User.getQuestion2()",
    "String User.getQuestion3()",
    "boolean User.isActive()",
    "void User.setActive(boolean)",
    "void User.setAdminEmail(String)",
    "void User.setAdminName(String)",
    "void User.setAdminPassword(String)",
    "void User.setAnswer1(String)",
    "void User.setAnswer2(String)",
    "void User.setAnswer3(String)",
    "void User.setAuditSection(AuditSection)",
    "void User.setCredentialsResetRequest(CredentialsReset)",
    "void User.setDefaultLanguage(Language)",
    "void User.setFirstName(String)",
    "void User.setGroups(List)",
    "void User.setId(Long)",
    "void User.setLastAccess(Date)",
    "void User.setLastName(String)",
    "void User.setLoginTime(Date)",
    "void User.setMerchantStore(MerchantStore)",
    "void User.setQuestion1(String)",
    "void User.setQuestion2(String)",
    "void User.setQuestion3(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    User user = new User();

    // Act
    user.setActive(true);
    user.setAdminEmail("jane.doe@example.org");
    user.setAdminName("Admin Name");
    user.setAdminPassword("iloveyou");
    user.setAnswer1("Answer1");
    user.setAnswer2("Answer2");
    user.setAnswer3("Answer3");
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");
    user.setAuditSection(audit);
    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("Credentials Request");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    user.setCredentialsResetRequest(credentialsResetRequest);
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
    user.setDefaultLanguage(defaultLanguage);
    user.setFirstName("Jane");
    ArrayList<Group> groups = new ArrayList<>();
    user.setGroups(groups);
    user.setId(1L);
    Date lastAccess =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());
    user.setLastAccess(lastAccess);
    user.setLastName("Doe");
    Date loginTime =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());
    user.setLoginTime(loginTime);
    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");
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
    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection2);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);
    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");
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
    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);
    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");
    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(auditSection3);
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);
    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");
    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());
    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);
    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);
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
    parent2.setAuditSection(audit4);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country3);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage4);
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
    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit3);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country2);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage3);
    parent3.setDomainName("Domain Name");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(parent2);
    parent3.setRetailer(true);
    parent3.setSeizeunitcode("42");
    parent3.setStoreEmailAddress("42 Main St");
    parent3.setStoreLogo("Store Logo");
    parent3.setStoreTemplate("Store Template");
    parent3.setStoreaddress("42 Main St");
    parent3.setStorecity("Storecity");
    parent3.setStorename("Storename");
    parent3.setStorephone("6625550144");
    parent3.setStorepostalcode("Storepostalcode");
    parent3.setStores(new HashSet<>());
    parent3.setStorestateprovince("Storestateprovince");
    parent3.setUseCache(true);
    parent3.setWeightunitcode("42");
    parent3.setZone(zone2);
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
    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(country5);
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");
    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit2);
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country);
    merchantStore.setCurrency(currency);
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(defaultLanguage2);
    merchantStore.setDomainName("Domain Name");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("Invoice Template");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(parent3);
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
    merchantStore.setZone(zone3);
    user.setMerchantStore(merchantStore);
    user.setQuestion1("Question1");
    user.setQuestion2("Question2");
    user.setQuestion3("Question3");
    String actualAdminEmail = user.getAdminEmail();
    String actualAdminName = user.getAdminName();
    String actualAdminPassword = user.getAdminPassword();
    String actualAnswer1 = user.getAnswer1();
    String actualAnswer2 = user.getAnswer2();
    String actualAnswer3 = user.getAnswer3();
    AuditSection actualAuditSection = user.getAuditSection();
    CredentialsReset actualCredentialsResetRequest = user.getCredentialsResetRequest();
    Language actualDefaultLanguage = user.getDefaultLanguage();
    String actualFirstName = user.getFirstName();
    List<Group> actualGroups = user.getGroups();
    Date actualLastAccess = user.getLastAccess();
    String actualLastName = user.getLastName();
    Date actualLoginTime = user.getLoginTime();
    MerchantStore actualMerchantStore = user.getMerchantStore();
    String actualQuestion1 = user.getQuestion1();
    String actualQuestion2 = user.getQuestion2();
    String actualQuestion3 = user.getQuestion3();

    // Assert
    assertEquals("Admin Name", actualAdminName);
    assertEquals("Answer1", actualAnswer1);
    assertEquals("Answer2", actualAnswer2);
    assertEquals("Answer3", actualAnswer3);
    assertEquals("Doe", actualLastName);
    assertEquals("Jane", actualFirstName);
    assertEquals("Question1", actualQuestion1);
    assertEquals("Question2", actualQuestion2);
    assertEquals("Question3", actualQuestion3);
    assertEquals("iloveyou", actualAdminPassword);
    assertEquals("jane.doe@example.org", actualAdminEmail);
    assertTrue(user.isActive());
    assertTrue(actualGroups.isEmpty());
    assertSame(credentialsResetRequest, actualCredentialsResetRequest);
    assertSame(audit, actualAuditSection);
    assertSame(merchantStore, actualMerchantStore);
    assertSame(defaultLanguage, actualDefaultLanguage);
    assertSame(groups, actualGroups);
    assertSame(lastAccess, actualLastAccess);
    assertSame(loginTime, actualLoginTime);
  }
}
