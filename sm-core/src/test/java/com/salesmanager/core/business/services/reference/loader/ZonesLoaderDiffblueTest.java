package com.salesmanager.core.business.services.reference.loader;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.reference.country.CountryService;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ZonesLoader.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ZonesLoaderDiffblueTest {
  @MockBean private CountryService countryService;

  @MockBean private LanguageService languageService;

  @Autowired private ZonesLoader zonesLoader;

  /**
   * Test {@link ZonesLoader#loadIndividualZones()}.
   *
   * <p>Method under test: {@link ZonesLoader#loadIndividualZones()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZonesLoader.loadIndividualZones()"})
  public void testLoadIndividualZones() throws Exception {
    // Arrange
    when(countryService.list()).thenReturn(new ArrayList<>());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("U.json");
    language.setId(1);
    language.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language);
    when(languageService.list()).thenReturn(languageList);

    // Act
    List<Map<String, Zone>> actualLoadIndividualZonesResult = zonesLoader.loadIndividualZones();

    // Assert
    verify(countryService).list();
    verify(languageService).list();
    assertEquals(1, actualLoadIndividualZonesResult.size());
    assertTrue(actualLoadIndividualZonesResult.get(0).isEmpty());
  }

  /**
   * Test {@link ZonesLoader#loadIndividualZones()}.
   *
   * <ul>
   *   <li>Given {@link CountryService} {@link CountryService#list()} throw {@link
   *       RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link ZonesLoader#loadIndividualZones()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZonesLoader.loadIndividualZones()"})
  public void testLoadIndividualZones_givenCountryServiceListThrowRuntimeException()
      throws Exception {
    // Arrange
    when(countryService.list()).thenThrow(new RuntimeException());
    when(languageService.list()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(ServiceException.class, () -> zonesLoader.loadIndividualZones());
    verify(countryService).list();
    verify(languageService).list();
  }

  /**
   * Test {@link ZonesLoader#loadIndividualZones()}.
   *
   * <ul>
   *   <li>Given {@link CountryService}.
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ZonesLoader#loadIndividualZones()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZonesLoader.loadIndividualZones()"})
  public void testLoadIndividualZones_givenCountryService_thenThrowServiceException()
      throws Exception {
    // Arrange
    when(languageService.list()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(ServiceException.class, () -> zonesLoader.loadIndividualZones());
    verify(languageService).list();
  }

  /**
   * Test {@link ZonesLoader#loadIndividualZones()}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code U.json}.
   *   <li>Then return size is one.
   * </ul>
   *
   * <p>Method under test: {@link ZonesLoader#loadIndividualZones()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZonesLoader.loadIndividualZones()"})
  public void testLoadIndividualZones_givenGeoZoneCodeIsUJson_thenReturnSizeIsOne()
      throws Exception {
    // Arrange
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("U.json");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("U.json");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("U.json");
    country.setName("U.json");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    ArrayList<Country> countryList = new ArrayList<>();
    countryList.add(country);
    when(countryService.list()).thenReturn(countryList);
    when(languageService.list()).thenReturn(new ArrayList<>());

    // Act
    List<Map<String, Zone>> actualLoadIndividualZonesResult = zonesLoader.loadIndividualZones();

    // Assert
    verify(countryService).list();
    verify(languageService).list();
    assertEquals(1, actualLoadIndividualZonesResult.size());
    assertTrue(actualLoadIndividualZonesResult.get(0).isEmpty());
  }

  /**
   * Test {@link ZonesLoader#loadIndividualZones()}.
   *
   * <ul>
   *   <li>Then return size is one.
   * </ul>
   *
   * <p>Method under test: {@link ZonesLoader#loadIndividualZones()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZonesLoader.loadIndividualZones()"})
  public void testLoadIndividualZones_thenReturnSizeIsOne() throws Exception {
    // Arrange
    when(countryService.list()).thenReturn(new ArrayList<>());
    when(languageService.list()).thenReturn(new ArrayList<>());

    // Act
    List<Map<String, Zone>> actualLoadIndividualZonesResult = zonesLoader.loadIndividualZones();

    // Assert
    verify(countryService).list();
    verify(languageService).list();
    assertEquals(1, actualLoadIndividualZonesResult.size());
    assertTrue(actualLoadIndividualZonesResult.get(0).isEmpty());
  }

  /**
   * Test {@link ZonesLoader#loadZones(String)}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code Code}.
   *   <li>When {@code /directory/foo.txt}.
   * </ul>
   *
   * <p>Method under test: {@link ZonesLoader#loadZones(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ZonesLoader.loadZones(String)"})
  public void testLoadZones_givenGeoZoneCodeIsCode_whenDirectoryFooTxt() throws Exception {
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

    ArrayList<Country> countryList = new ArrayList<>();
    countryList.add(country);
    when(countryService.list()).thenReturn(countryList);
    when(languageService.list()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(ServiceException.class, () -> zonesLoader.loadZones("/directory/foo.txt"));
    verify(countryService).list();
    verify(languageService).list();
  }

  /**
   * Test {@link ZonesLoader#loadZones(String)}.
   *
   * <ul>
   *   <li>When {@code /directory/foo.txt}.
   * </ul>
   *
   * <p>Method under test: {@link ZonesLoader#loadZones(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ZonesLoader.loadZones(String)"})
  public void testLoadZones_whenDirectoryFooTxt() throws Exception {
    // Arrange
    when(countryService.list()).thenReturn(new ArrayList<>());
    when(languageService.list()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(ServiceException.class, () -> zonesLoader.loadZones("/directory/foo.txt"));
    verify(countryService).list();
    verify(languageService).list();
  }

  /**
   * Test {@link ZonesLoader#loadZones(String)}.
   *
   * <ul>
   *   <li>When empty string.
   * </ul>
   *
   * <p>Method under test: {@link ZonesLoader#loadZones(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ZonesLoader.loadZones(String)"})
  public void testLoadZones_whenEmptyString() throws Exception {
    // Arrange
    when(countryService.list()).thenReturn(new ArrayList<>());
    when(languageService.list()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(ServiceException.class, () -> zonesLoader.loadZones(""));
    verify(countryService).list();
    verify(languageService).list();
  }
}
