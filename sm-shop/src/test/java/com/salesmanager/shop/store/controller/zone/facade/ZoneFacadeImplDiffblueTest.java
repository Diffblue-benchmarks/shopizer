package com.salesmanager.shop.store.controller.zone.facade;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.reference.zone.ZoneService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.reference.zone.ZoneDescription;
import com.salesmanager.shop.model.references.ReadableZone;
import com.salesmanager.shop.store.api.exception.ConversionRuntimeException;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class ZoneFacadeImplDiffblueTest {
  @InjectMocks private ZoneFacadeImpl zoneFacadeImpl;

  @Mock private ZoneService zoneService;

  /**
   * Test {@link ZoneFacadeImpl#getZones(String, Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link AuditSection} (default constructor) ModifiedBy is {@code Jan 1, 2020 9:00am
   *       GMT+0100}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneFacadeImpl#getZones(String, Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneFacadeImpl.getZones(String, Language, MerchantStore)"})
  public void testGetZones_givenAuditSectionModifiedByIsJan12020900amGmt0100()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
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

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection2);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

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

    ZoneDescription zoneDescription = new ZoneDescription();
    zoneDescription.setAuditSection(auditSection);
    zoneDescription.setDescription("The characteristics of someone or something");
    zoneDescription.setId(1L);
    zoneDescription.setLanguage(language);
    zoneDescription.setName("Name");
    zoneDescription.setTitle("Dr");
    zoneDescription.setZone(zone);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    Language language2 = new Language();
    language2.setAuditSection(auditSection4);
    language2.setCode("42");
    language2.setId(2);
    language2.setSortOrder(0);

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("42");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(2L);
    geoZone3.setName("42");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone3);
    country3.setId(2);
    country3.setIsoCode("42");
    country3.setName("42");
    country3.setSupported(false);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("42");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(2L);
    zone2.setName("42");

    ZoneDescription zoneDescription2 = new ZoneDescription();
    zoneDescription2.setAuditSection(auditSection3);
    zoneDescription2.setDescription("Description");
    zoneDescription2.setId(2L);
    zoneDescription2.setLanguage(language2);
    zoneDescription2.setName("42");
    zoneDescription2.setTitle("Mr");
    zoneDescription2.setZone(zone2);

    ArrayList<ZoneDescription> descriptions = new ArrayList<>();
    descriptions.add(zoneDescription2);
    descriptions.add(zoneDescription);

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(country);
    zone3.setDescriptons(descriptions);
    zone3.setId(1L);
    zone3.setName("Name");

    ArrayList<Zone> zoneList = new ArrayList<>();
    zoneList.add(zone3);
    when(zoneService.getZones(Mockito.<String>any(), Mockito.<Language>any())).thenReturn(zoneList);

    Language language3 = mock(Language.class);
    when(language3.getId()).thenReturn(1);

    // Act
    List<ReadableZone> actualZones =
        zoneFacadeImpl.getZones("GB", language3, mock(MerchantStore.class));

    // Assert
    verify(zoneService).getZones(eq("GB"), isA(Language.class));
    verify(language3, atLeast(1)).getId();
    assertEquals(1, actualZones.size());
    ReadableZone getResult = actualZones.get(0);
    assertEquals("Code", getResult.getCode());
    assertEquals("Iso Code", getResult.getCountryCode());
    assertEquals("Name", getResult.getName());
    assertEquals(1L, getResult.getId().longValue());
  }

  /**
   * Test {@link ZoneFacadeImpl#getZones(String, Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code 42}.
   *   <li>When {@link Language}.
   *   <li>Then return size is two.
   * </ul>
   *
   * <p>Method under test: {@link ZoneFacadeImpl#getZones(String, Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneFacadeImpl.getZones(String, Language, MerchantStore)"})
  public void testGetZones_givenGeoZoneCodeIs42_whenLanguage_thenReturnSizeIsTwo()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("42");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(2L);
    geoZone2.setName("42");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(2);
    country2.setIsoCode("42");
    country2.setName("42");
    country2.setSupported(false);
    country2.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("42");
    zone2.setCountry(country2);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(2L);
    zone2.setName("42");

    ArrayList<Zone> zoneList = new ArrayList<>();
    zoneList.add(zone2);
    zoneList.add(zone);
    when(zoneService.getZones(Mockito.<String>any(), Mockito.<Language>any())).thenReturn(zoneList);

    // Act
    List<ReadableZone> actualZones =
        zoneFacadeImpl.getZones("GB", mock(Language.class), mock(MerchantStore.class));

    // Assert
    verify(zoneService).getZones(eq("GB"), isA(Language.class));
    assertEquals(2, actualZones.size());
    ReadableZone getResult = actualZones.get(0);
    assertEquals("42", getResult.getCode());
    assertEquals("42", getResult.getCountryCode());
    ReadableZone getResult2 = actualZones.get(1);
    assertEquals("Code", getResult2.getCode());
    assertEquals("Iso Code", getResult2.getCountryCode());
    assertNull(getResult2.getName());
    assertEquals(1L, getResult2.getId().longValue());
    assertEquals(2L, getResult.getId().longValue());
  }

  /**
   * Test {@link ZoneFacadeImpl#getZones(String, Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code Code}.
   *   <li>When {@link Language}.
   *   <li>Then return first Name is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneFacadeImpl#getZones(String, Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneFacadeImpl.getZones(String, Language, MerchantStore)"})
  public void testGetZones_givenGeoZoneCodeIsCode_whenLanguage_thenReturnFirstNameIsNull()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    ArrayList<Zone> zoneList = new ArrayList<>();
    zoneList.add(zone);
    when(zoneService.getZones(Mockito.<String>any(), Mockito.<Language>any())).thenReturn(zoneList);

    // Act
    List<ReadableZone> actualZones =
        zoneFacadeImpl.getZones("GB", mock(Language.class), mock(MerchantStore.class));

    // Assert
    verify(zoneService).getZones(eq("GB"), isA(Language.class));
    assertEquals(1, actualZones.size());
    ReadableZone getResult = actualZones.get(0);
    assertEquals("Code", getResult.getCode());
    assertEquals("Iso Code", getResult.getCountryCode());
    assertNull(getResult.getName());
    assertEquals(1L, getResult.getId().longValue());
  }

  /**
   * Test {@link ZoneFacadeImpl#getZones(String, Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>When {@link Language} {@link Language#getId()} return one.
   *   <li>Then return first Name is {@code Name}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneFacadeImpl#getZones(String, Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneFacadeImpl.getZones(String, Language, MerchantStore)"})
  public void testGetZones_givenOne_whenLanguageGetIdReturnOne_thenReturnFirstNameIsName()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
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

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection2);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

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

    ZoneDescription zoneDescription = new ZoneDescription();
    zoneDescription.setAuditSection(auditSection);
    zoneDescription.setDescription("The characteristics of someone or something");
    zoneDescription.setId(1L);
    zoneDescription.setLanguage(language);
    zoneDescription.setName("Name");
    zoneDescription.setTitle("Dr");
    zoneDescription.setZone(zone);

    ArrayList<ZoneDescription> descriptions = new ArrayList<>();
    descriptions.add(zoneDescription);

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country);
    zone2.setDescriptons(descriptions);
    zone2.setId(1L);
    zone2.setName("Name");

    ArrayList<Zone> zoneList = new ArrayList<>();
    zoneList.add(zone2);
    when(zoneService.getZones(Mockito.<String>any(), Mockito.<Language>any())).thenReturn(zoneList);

    Language language2 = mock(Language.class);
    when(language2.getId()).thenReturn(1);

    // Act
    List<ReadableZone> actualZones =
        zoneFacadeImpl.getZones("GB", language2, mock(MerchantStore.class));

    // Assert
    verify(zoneService).getZones(eq("GB"), isA(Language.class));
    verify(language2).getId();
    assertEquals(1, actualZones.size());
    ReadableZone getResult = actualZones.get(0);
    assertEquals("Code", getResult.getCode());
    assertEquals("Iso Code", getResult.getCountryCode());
    assertEquals("Name", getResult.getName());
    assertEquals(1L, getResult.getId().longValue());
  }

  /**
   * Test {@link ZoneFacadeImpl#getZones(String, Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Then throw {@link ConversionRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneFacadeImpl#getZones(String, Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneFacadeImpl.getZones(String, Language, MerchantStore)"})
  public void testGetZones_thenThrowConversionRuntimeException() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(zoneService.getZones(Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () -> zoneFacadeImpl.getZones("GB", mock(Language.class), mock(MerchantStore.class)));
    verify(zoneService).getZones(eq("GB"), isA(Language.class));
  }

  /**
   * Test {@link ZoneFacadeImpl#getZones(String, Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneFacadeImpl#getZones(String, Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneFacadeImpl.getZones(String, Language, MerchantStore)"})
  public void testGetZones_thenThrowServiceRuntimeException() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(zoneService.getZones(Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> zoneFacadeImpl.getZones("GB", mock(Language.class), mock(MerchantStore.class)));
    verify(zoneService).getZones(eq("GB"), isA(Language.class));
  }

  /**
   * Test {@link ZoneFacadeImpl#getZones(String, Language, MerchantStore)}.
   *
   * <ul>
   *   <li>When {@link Language}.
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link ZoneFacadeImpl#getZones(String, Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneFacadeImpl.getZones(String, Language, MerchantStore)"})
  public void testGetZones_whenLanguage_thenReturnEmpty() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(zoneService.getZones(Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<ReadableZone> actualZones =
        zoneFacadeImpl.getZones("GB", mock(Language.class), mock(MerchantStore.class));

    // Assert
    verify(zoneService).getZones(eq("GB"), isA(Language.class));
    assertTrue(actualZones.isEmpty());
  }
}
