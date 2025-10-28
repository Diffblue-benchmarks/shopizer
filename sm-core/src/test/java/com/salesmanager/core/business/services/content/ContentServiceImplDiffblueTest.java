package com.salesmanager.core.business.services.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.modules.cms.content.StaticContentFileManager;
import com.salesmanager.core.business.repositories.content.ContentRepository;
import com.salesmanager.core.business.repositories.content.PageContentRepository;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.content.Content;
import com.salesmanager.core.model.content.ContentDescription;
import com.salesmanager.core.model.content.ContentPosition;
import com.salesmanager.core.model.content.ContentType;
import com.salesmanager.core.model.content.FileContentType;
import com.salesmanager.core.model.content.InputContentFile;
import com.salesmanager.core.model.content.OutputContentFile;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ContentServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ContentServiceImplDiffblueTest {
  @MockBean private ContentRepository contentRepository;

  @Autowired private ContentServiceImpl contentServiceImpl;

  @MockBean private PageContentRepository pageContentRepository;

  @MockBean private StaticContentFileManager staticContentFileManager;

  /**
   * Test {@link ContentServiceImpl#listByType(ContentType, MerchantStore, Language)} with {@code
   * ContentType}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link ContentServiceImpl#listByType(ContentType, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.listByType(ContentType, MerchantStore, Language)"})
  public void testListByTypeWithContentTypeMerchantStoreLanguage() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.findByType(
            Mockito.<ContentType>any(), Mockito.<Integer>any(), Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    Language language = mock(Language.class);
    when(language.getId()).thenReturn(1);

    // Act
    List<Content> actualListByTypeResult =
        contentServiceImpl.listByType(ContentType.BOX, store, language);

    // Assert
    verify(contentRepository).findByType(ContentType.BOX, 1, 1);
    verify(store).getId();
    verify(language).getId();
    assertTrue(actualListByTypeResult.isEmpty());
  }

  /**
   * Test {@link ContentServiceImpl#listByType(List, MerchantStore, Language)} with {@code List},
   * {@code MerchantStore}, {@code Language}.
   *
   * <ul>
   *   <li>Given {@code BOX}.
   *   <li>When {@link ArrayList#ArrayList()} add {@code BOX}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#listByType(List, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.listByType(List, MerchantStore, Language)"})
  public void testListByTypeWithListMerchantStoreLanguage_givenBox_whenArrayListAddBox()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.findByTypes(
            Mockito.<List<ContentType>>any(), Mockito.<Integer>any(), Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    ArrayList<ContentType> contentType = new ArrayList<>();
    contentType.add(ContentType.BOX);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    Language language = mock(Language.class);
    when(language.getId()).thenReturn(1);

    // Act
    List<Content> actualListByTypeResult =
        contentServiceImpl.listByType(contentType, store, language);

    // Assert
    verify(contentRepository).findByTypes(isA(List.class), eq(1), eq(1));
    verify(store).getId();
    verify(language).getId();
    assertTrue(actualListByTypeResult.isEmpty());
  }

  /**
   * Test {@link ContentServiceImpl#listByType(List, MerchantStore, Language)} with {@code List},
   * {@code MerchantStore}, {@code Language}.
   *
   * <ul>
   *   <li>Given {@code PAGE}.
   *   <li>When {@link ArrayList#ArrayList()} add {@code PAGE}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#listByType(List, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.listByType(List, MerchantStore, Language)"})
  public void testListByTypeWithListMerchantStoreLanguage_givenPage_whenArrayListAddPage()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.findByTypes(
            Mockito.<List<ContentType>>any(), Mockito.<Integer>any(), Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    ArrayList<ContentType> contentType = new ArrayList<>();
    contentType.add(ContentType.PAGE);
    contentType.add(ContentType.BOX);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    Language language = mock(Language.class);
    when(language.getId()).thenReturn(1);

    // Act
    List<Content> actualListByTypeResult =
        contentServiceImpl.listByType(contentType, store, language);

    // Assert
    verify(contentRepository).findByTypes(isA(List.class), eq(1), eq(1));
    verify(store).getId();
    verify(language).getId();
    assertTrue(actualListByTypeResult.isEmpty());
  }

  /**
   * Test {@link ContentServiceImpl#listByType(List, MerchantStore, Language)} with {@code List},
   * {@code MerchantStore}, {@code Language}.
   *
   * <ul>
   *   <li>When {@link ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#listByType(List, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.listByType(List, MerchantStore, Language)"})
  public void testListByTypeWithListMerchantStoreLanguage_whenArrayList() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.findByTypes(
            Mockito.<List<ContentType>>any(), Mockito.<Integer>any(), Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);
    ArrayList<ContentType> contentType = new ArrayList<>();

    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    Language language = mock(Language.class);
    when(language.getId()).thenReturn(1);

    // Act
    List<Content> actualListByTypeResult =
        contentServiceImpl.listByType(contentType, store, language);

    // Assert
    verify(contentRepository).findByTypes(isA(List.class), eq(1), eq(1));
    verify(store).getId();
    verify(language).getId();
    assertTrue(actualListByTypeResult.isEmpty());
  }

  /**
   * Test {@link ContentServiceImpl#listByType(List, MerchantStore)} with {@code List}, {@code
   * MerchantStore}.
   *
   * <ul>
   *   <li>Given {@code BOX}.
   *   <li>When {@link ArrayList#ArrayList()} add {@code BOX}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#listByType(List, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.listByType(List, MerchantStore)"})
  public void testListByTypeWithListMerchantStore_givenBox_whenArrayListAddBox()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.findByTypes(Mockito.<List<ContentType>>any(), Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    ArrayList<ContentType> contentType = new ArrayList<>();
    contentType.add(ContentType.BOX);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    List<Content> actualListByTypeResult = contentServiceImpl.listByType(contentType, store);

    // Assert
    verify(contentRepository).findByTypes(isA(List.class), eq(1));
    verify(store).getId();
    assertTrue(actualListByTypeResult.isEmpty());
  }

  /**
   * Test {@link ContentServiceImpl#listByType(List, MerchantStore)} with {@code List}, {@code
   * MerchantStore}.
   *
   * <ul>
   *   <li>Given {@code PAGE}.
   *   <li>When {@link ArrayList#ArrayList()} add {@code PAGE}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#listByType(List, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.listByType(List, MerchantStore)"})
  public void testListByTypeWithListMerchantStore_givenPage_whenArrayListAddPage()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.findByTypes(Mockito.<List<ContentType>>any(), Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    ArrayList<ContentType> contentType = new ArrayList<>();
    contentType.add(ContentType.PAGE);
    contentType.add(ContentType.BOX);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    List<Content> actualListByTypeResult = contentServiceImpl.listByType(contentType, store);

    // Assert
    verify(contentRepository).findByTypes(isA(List.class), eq(1));
    verify(store).getId();
    assertTrue(actualListByTypeResult.isEmpty());
  }

  /**
   * Test {@link ContentServiceImpl#listByType(List, MerchantStore)} with {@code List}, {@code
   * MerchantStore}.
   *
   * <ul>
   *   <li>When {@link ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#listByType(List, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.listByType(List, MerchantStore)"})
  public void testListByTypeWithListMerchantStore_whenArrayList() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.findByTypes(Mockito.<List<ContentType>>any(), Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);
    ArrayList<ContentType> contentType = new ArrayList<>();

    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    List<Content> actualListByTypeResult = contentServiceImpl.listByType(contentType, store);

    // Assert
    verify(contentRepository).findByTypes(isA(List.class), eq(1));
    verify(store).getId();
    assertTrue(actualListByTypeResult.isEmpty());
  }

  /**
   * Test {@link ContentServiceImpl#listNameByType(List, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@code BOX}.
   *   <li>When {@link ArrayList#ArrayList()} add {@code BOX}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#listNameByType(List, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.listNameByType(List, MerchantStore, Language)"})
  public void testListNameByType_givenBox_whenArrayListAddBox() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.listNameByType(
            Mockito.<List<ContentType>>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    ArrayList<ContentType> contentType = new ArrayList<>();
    contentType.add(ContentType.BOX);

    // Act
    List<ContentDescription> actualListNameByTypeResult =
        contentServiceImpl.listNameByType(
            contentType, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(contentRepository)
        .listNameByType(isA(List.class), isA(MerchantStore.class), isA(Language.class));
    assertTrue(actualListNameByTypeResult.isEmpty());
  }

  /**
   * Test {@link ContentServiceImpl#listNameByType(List, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@code PAGE}.
   *   <li>When {@link ArrayList#ArrayList()} add {@code PAGE}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#listNameByType(List, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.listNameByType(List, MerchantStore, Language)"})
  public void testListNameByType_givenPage_whenArrayListAddPage() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.listNameByType(
            Mockito.<List<ContentType>>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    ArrayList<ContentType> contentType = new ArrayList<>();
    contentType.add(ContentType.PAGE);
    contentType.add(ContentType.BOX);

    // Act
    List<ContentDescription> actualListNameByTypeResult =
        contentServiceImpl.listNameByType(
            contentType, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(contentRepository)
        .listNameByType(isA(List.class), isA(MerchantStore.class), isA(Language.class));
    assertTrue(actualListNameByTypeResult.isEmpty());
  }

  /**
   * Test {@link ContentServiceImpl#listNameByType(List, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>When {@link ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#listNameByType(List, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.listNameByType(List, MerchantStore, Language)"})
  public void testListNameByType_whenArrayList() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.listNameByType(
            Mockito.<List<ContentType>>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(new ArrayList<>());
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    // Act
    List<ContentDescription> actualListNameByTypeResult =
        contentServiceImpl.listNameByType(
            new ArrayList<>(), mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(contentRepository)
        .listNameByType(isA(List.class), isA(MerchantStore.class), isA(Language.class));
    assertTrue(actualListNameByTypeResult.isEmpty());
  }

  /**
   * Test {@link ContentServiceImpl#delete(Content)} with {@code Content}.
   *
   * <p>Method under test: {@link ContentServiceImpl#delete(Content)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.delete(Content)"})
  public void testDeleteWithContent() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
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

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection3);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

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

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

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
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country3);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage3);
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
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country2);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage2);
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

    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.findOne(Mockito.<Long>any())).thenReturn(content);
    doNothing().when(contentRepository).delete(Mockito.<Content>any());
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    Content content2 = mock(Content.class);
    when(content2.getId()).thenReturn(1L);

    // Act
    contentServiceImpl.delete(content2);

    // Assert
    verify(contentRepository).findOne(1L);
    verify(content2).getId();
    verify(contentRepository).delete(isA(Content.class));
  }

  /**
   * Test {@link ContentServiceImpl#getByLanguage(Long, Language)}.
   *
   * <p>Method under test: {@link ContentServiceImpl#getByLanguage(Long, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Content ContentServiceImpl.getByLanguage(Long, Language)"})
  public void testGetByLanguage() throws ServiceException {
    // Arrange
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

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection3);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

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

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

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
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country3);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage3);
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
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country2);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage2);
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
    when(contentRepository.findByIdAndLanguage(Mockito.<Long>any(), Mockito.<Integer>any()))
        .thenReturn(content);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection4);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    Content actualByLanguage = contentServiceImpl.getByLanguage(1L, language);

    // Assert
    verify(contentRepository).findByIdAndLanguage(1L, 1);
    assertSame(content, actualByLanguage);
  }

  /**
   * Test {@link ContentServiceImpl#getByCode(String, MerchantStore)} with {@code code}, {@code
   * store}.
   *
   * <p>Method under test: {@link ContentServiceImpl#getByCode(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Content ContentServiceImpl.getByCode(String, MerchantStore)"})
  public void testGetByCodeWithCodeStore() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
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

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection3);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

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

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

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
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country3);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage3);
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
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country2);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage2);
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

    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.findByCode(Mockito.<String>any(), Mockito.<Integer>any()))
        .thenReturn(content);
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    Content actualByCode = contentServiceImpl.getByCode("Code", store);

    // Assert
    verify(contentRepository).findByCode("Code", 1);
    verify(store).getId();
    assertSame(content, actualByCode);
  }

  /**
   * Test {@link ContentServiceImpl#getByCode(String, MerchantStore, Language)} with {@code code},
   * {@code store}, {@code language}.
   *
   * <p>Method under test: {@link ContentServiceImpl#getByCode(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Content ContentServiceImpl.getByCode(String, MerchantStore, Language)"})
  public void testGetByCodeWithCodeStoreLanguage() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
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

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection3);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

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

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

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
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country3);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage3);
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
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country2);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage2);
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

    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.findByCode(
            Mockito.<String>any(), Mockito.<Integer>any(), Mockito.<Integer>any()))
        .thenReturn(content);
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    Language language = mock(Language.class);
    when(language.getId()).thenReturn(1);

    // Act
    Content actualByCode = contentServiceImpl.getByCode("Code", store, language);

    // Assert
    verify(contentRepository).findByCode("Code", 1, 1);
    verify(store).getId();
    verify(language).getId();
    assertSame(content, actualByCode);
  }

  /**
   * Test {@link ContentServiceImpl#getById(Long)} with {@code Long}.
   *
   * <p>Method under test: {@link ContentServiceImpl#getById(Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Content ContentServiceImpl.getById(Long)"})
  public void testGetByIdWithLong() {
    // Arrange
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

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection3);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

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

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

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
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country3);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage3);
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
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country2);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage2);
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
    when(contentRepository.findOne(Mockito.<Long>any())).thenReturn(content);

    // Act
    Content actualById = contentServiceImpl.getById(1L);

    // Assert
    verify(contentRepository).findOne(1L);
    assertSame(content, actualById);
  }

  /**
   * Test {@link ContentServiceImpl#saveOrUpdate(Content)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>When {@link Content} {@link Content#getId()} return one.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#saveOrUpdate(Content)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.saveOrUpdate(Content)"})
  public void testSaveOrUpdate_givenOne_whenContentGetIdReturnOne() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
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

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection3);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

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

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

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
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country3);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage3);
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
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country2);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage2);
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

    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.saveAndFlush(Mockito.<Content>any())).thenReturn(content);
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    Content content2 = mock(Content.class);
    when(content2.getId()).thenReturn(1L);

    // Act
    contentServiceImpl.saveOrUpdate(content2);

    // Assert
    verify(content2, atLeast(1)).getId();
    verify(contentRepository).saveAndFlush(isA(Content.class));
  }

  /**
   * Test {@link ContentServiceImpl#saveOrUpdate(Content)}.
   *
   * <ul>
   *   <li>Given zero.
   *   <li>When {@link Content} {@link Content#getId()} return zero.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#saveOrUpdate(Content)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.saveOrUpdate(Content)"})
  public void testSaveOrUpdate_givenZero_whenContentGetIdReturnZero() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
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

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection3);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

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

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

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
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country3);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage3);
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
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country2);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage2);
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

    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.saveAndFlush(Mockito.<Content>any())).thenReturn(content);
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    Content content2 = mock(Content.class);
    when(content2.getId()).thenReturn(0L);

    // Act
    contentServiceImpl.saveOrUpdate(content2);

    // Assert
    verify(content2, atLeast(1)).getId();
    verify(contentRepository).saveAndFlush(isA(Content.class));
  }

  /**
   * Test {@link ContentServiceImpl#addContentFile(String, InputContentFile)}.
   *
   * <ul>
   *   <li>Given {@code IMAGE}.
   *   <li>When {@link InputContentFile} (default constructor) FileContentType is {@code IMAGE}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addContentFile(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addContentFile(String, InputContentFile)"})
  public void testAddContentFile_givenImage_whenInputContentFileFileContentTypeIsImage()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    doNothing()
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile contentFile = new InputContentFile();
    contentFile.setFile(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    contentFile.setFileContentType(FileContentType.IMAGE);
    contentFile.setFileName("foo.txt");
    contentFile.setMimeType("text/plain");
    contentFile.setPath("Path");

    // Act
    contentServiceImpl.addContentFile("Merchant Store Code", contentFile);

    // Assert
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
  }

  /**
   * Test {@link ContentServiceImpl#addContentFile(String, InputContentFile)}.
   *
   * <ul>
   *   <li>Given {@code LOGO}.
   *   <li>When {@link InputContentFile} (default constructor) FileContentType is {@code LOGO}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addContentFile(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addContentFile(String, InputContentFile)"})
  public void testAddContentFile_givenLogo_whenInputContentFileFileContentTypeIsLogo()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    doNothing()
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile contentFile = new InputContentFile();
    contentFile.setFile(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    contentFile.setFileContentType(FileContentType.LOGO);
    contentFile.setFileName("foo.txt");
    contentFile.setMimeType("text/plain");
    contentFile.setPath("Path");

    // Act
    contentServiceImpl.addContentFile("Merchant Store Code", contentFile);

    // Assert
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
  }

  /**
   * Test {@link ContentServiceImpl#addContentFile(String, InputContentFile)}.
   *
   * <ul>
   *   <li>Given {@code LOGO}.
   *   <li>When {@link InputContentFile} (default constructor) FileContentType is {@code LOGO}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addContentFile(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addContentFile(String, InputContentFile)"})
  public void testAddContentFile_givenLogo_whenInputContentFileFileContentTypeIsLogo2()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    doThrow(new ServiceException())
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile contentFile = new InputContentFile();
    contentFile.setFile(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    contentFile.setFileContentType(FileContentType.LOGO);
    contentFile.setFileName("foo.txt");
    contentFile.setMimeType("text/plain");
    contentFile.setPath("Path");

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> contentServiceImpl.addContentFile("Merchant Store Code", contentFile));
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
  }

  /**
   * Test {@link ContentServiceImpl#addContentFile(String, InputContentFile)}.
   *
   * <ul>
   *   <li>Given {@link StaticContentFileManager} {@link StaticContentFileManager#addFile(String,
   *       Optional, InputContentFile)} does nothing.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addContentFile(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addContentFile(String, InputContentFile)"})
  public void testAddContentFile_givenStaticContentFileManagerAddFileDoesNothing()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    doNothing()
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile contentFile = new InputContentFile();
    contentFile.setFile(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    contentFile.setFileContentType(FileContentType.STATIC_FILE);
    contentFile.setFileName("foo.txt");
    contentFile.setMimeType("text/plain");
    contentFile.setPath("Path");

    // Act
    contentServiceImpl.addContentFile("Merchant Store Code", contentFile);

    // Assert
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
  }

  /**
   * Test {@link ContentServiceImpl#addContentFile(String, InputContentFile)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addContentFile(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addContentFile(String, InputContentFile)"})
  public void testAddContentFile_thenThrowServiceException()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    doThrow(new ServiceException())
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile contentFile = new InputContentFile();
    contentFile.setFile(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    contentFile.setFileContentType(FileContentType.STATIC_FILE);
    contentFile.setFileName("foo.txt");
    contentFile.setMimeType("text/plain");
    contentFile.setPath("Path");

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> contentServiceImpl.addContentFile("Merchant Store Code", contentFile));
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
  }

  /**
   * Test {@link ContentServiceImpl#addContentFile(String, InputContentFile)}.
   *
   * <ul>
   *   <li>When {@link InputContentFile} (default constructor) File is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addContentFile(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addContentFile(String, InputContentFile)"})
  public void testAddContentFile_whenInputContentFileFileIsNull() throws ServiceException {
    // Arrange
    doNothing()
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile contentFile = new InputContentFile();
    contentFile.setFile(null);
    contentFile.setFileContentType(FileContentType.STATIC_FILE);
    contentFile.setFileName("foo.txt");
    contentFile.setMimeType("text/plain");
    contentFile.setPath("Path");

    // Act
    contentServiceImpl.addContentFile("Merchant Store Code", contentFile);

    // Assert
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
  }

  /**
   * Test {@link ContentServiceImpl#addContentFile(String, InputContentFile)}.
   *
   * <ul>
   *   <li>When {@link InputContentFile} (default constructor) File is {@code null}.
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addContentFile(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addContentFile(String, InputContentFile)"})
  public void testAddContentFile_whenInputContentFileFileIsNull_thenThrowServiceException()
      throws ServiceException {
    // Arrange
    doThrow(new ServiceException())
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile contentFile = new InputContentFile();
    contentFile.setFile(null);
    contentFile.setFileContentType(FileContentType.STATIC_FILE);
    contentFile.setFileName("foo.txt");
    contentFile.setMimeType("text/plain");
    contentFile.setPath("Path");

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> contentServiceImpl.addContentFile("Merchant Store Code", contentFile));
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
  }

  /**
   * Test {@link ContentServiceImpl#addLogo(String, InputContentFile)}.
   *
   * <ul>
   *   <li>Then {@link InputContentFile} (default constructor) FileContentType is {@code LOGO}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addLogo(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addLogo(String, InputContentFile)"})
  public void testAddLogo_thenInputContentFileFileContentTypeIsLogo()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    doNothing()
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile cmsContentImage = new InputContentFile();
    cmsContentImage.setFile(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    cmsContentImage.setFileContentType(FileContentType.STATIC_FILE);
    cmsContentImage.setFileName("foo.txt");
    cmsContentImage.setMimeType("text/plain");
    cmsContentImage.setPath("Path");

    // Act
    contentServiceImpl.addLogo("Merchant Store Code", cmsContentImage);

    // Assert
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
    assertEquals(FileContentType.LOGO, cmsContentImage.getFileContentType());
  }

  /**
   * Test {@link ContentServiceImpl#addLogo(String, InputContentFile)}.
   *
   * <ul>
   *   <li>Then {@link InputContentFile} (default constructor) FileContentType is {@code LOGO}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addLogo(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addLogo(String, InputContentFile)"})
  public void testAddLogo_thenInputContentFileFileContentTypeIsLogo2() throws ServiceException {
    // Arrange
    doNothing()
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile cmsContentImage = new InputContentFile();
    cmsContentImage.setFile(null);
    cmsContentImage.setFileContentType(FileContentType.STATIC_FILE);
    cmsContentImage.setFileName("foo.txt");
    cmsContentImage.setMimeType("text/plain");
    cmsContentImage.setPath("Path");

    // Act
    contentServiceImpl.addLogo("Merchant Store Code", cmsContentImage);

    // Assert
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
    assertEquals(FileContentType.LOGO, cmsContentImage.getFileContentType());
  }

  /**
   * Test {@link ContentServiceImpl#addLogo(String, InputContentFile)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addLogo(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addLogo(String, InputContentFile)"})
  public void testAddLogo_thenThrowServiceException()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    doThrow(new ServiceException())
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile cmsContentImage = new InputContentFile();
    cmsContentImage.setFile(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    cmsContentImage.setFileContentType(FileContentType.STATIC_FILE);
    cmsContentImage.setFileName("foo.txt");
    cmsContentImage.setMimeType("text/plain");
    cmsContentImage.setPath("Path");

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> contentServiceImpl.addLogo("Merchant Store Code", cmsContentImage));
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
  }

  /**
   * Test {@link ContentServiceImpl#addLogo(String, InputContentFile)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addLogo(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addLogo(String, InputContentFile)"})
  public void testAddLogo_thenThrowServiceException2() throws ServiceException {
    // Arrange
    doThrow(new ServiceException())
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile cmsContentImage = new InputContentFile();
    cmsContentImage.setFile(null);
    cmsContentImage.setFileContentType(FileContentType.STATIC_FILE);
    cmsContentImage.setFileName("foo.txt");
    cmsContentImage.setMimeType("text/plain");
    cmsContentImage.setPath("Path");

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> contentServiceImpl.addLogo("Merchant Store Code", cmsContentImage));
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
  }

  /**
   * Test {@link ContentServiceImpl#addOptionImage(String, InputContentFile)}.
   *
   * <ul>
   *   <li>Then {@link InputContentFile} (default constructor) FileContentType is {@code PROPERTY}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addOptionImage(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addOptionImage(String, InputContentFile)"})
  public void testAddOptionImage_thenInputContentFileFileContentTypeIsProperty()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    doNothing()
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile cmsContentImage = new InputContentFile();
    cmsContentImage.setFile(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    cmsContentImage.setFileContentType(FileContentType.STATIC_FILE);
    cmsContentImage.setFileName("foo.txt");
    cmsContentImage.setMimeType("text/plain");
    cmsContentImage.setPath("Path");

    // Act
    contentServiceImpl.addOptionImage("Merchant Store Code", cmsContentImage);

    // Assert
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
    assertEquals(FileContentType.PROPERTY, cmsContentImage.getFileContentType());
  }

  /**
   * Test {@link ContentServiceImpl#addOptionImage(String, InputContentFile)}.
   *
   * <ul>
   *   <li>Then {@link InputContentFile} (default constructor) FileContentType is {@code PROPERTY}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addOptionImage(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addOptionImage(String, InputContentFile)"})
  public void testAddOptionImage_thenInputContentFileFileContentTypeIsProperty2()
      throws ServiceException {
    // Arrange
    doNothing()
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile cmsContentImage = new InputContentFile();
    cmsContentImage.setFile(null);
    cmsContentImage.setFileContentType(FileContentType.STATIC_FILE);
    cmsContentImage.setFileName("foo.txt");
    cmsContentImage.setMimeType("text/plain");
    cmsContentImage.setPath("Path");

    // Act
    contentServiceImpl.addOptionImage("Merchant Store Code", cmsContentImage);

    // Assert
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
    assertEquals(FileContentType.PROPERTY, cmsContentImage.getFileContentType());
  }

  /**
   * Test {@link ContentServiceImpl#addOptionImage(String, InputContentFile)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addOptionImage(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addOptionImage(String, InputContentFile)"})
  public void testAddOptionImage_thenThrowServiceException()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    doThrow(new ServiceException())
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile cmsContentImage = new InputContentFile();
    cmsContentImage.setFile(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    cmsContentImage.setFileContentType(FileContentType.STATIC_FILE);
    cmsContentImage.setFileName("foo.txt");
    cmsContentImage.setMimeType("text/plain");
    cmsContentImage.setPath("Path");

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> contentServiceImpl.addOptionImage("Merchant Store Code", cmsContentImage));
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
  }

  /**
   * Test {@link ContentServiceImpl#addOptionImage(String, InputContentFile)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addOptionImage(String, InputContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addOptionImage(String, InputContentFile)"})
  public void testAddOptionImage_thenThrowServiceException2() throws ServiceException {
    // Arrange
    doThrow(new ServiceException())
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());

    InputContentFile cmsContentImage = new InputContentFile();
    cmsContentImage.setFile(null);
    cmsContentImage.setFileContentType(FileContentType.STATIC_FILE);
    cmsContentImage.setFileName("foo.txt");
    cmsContentImage.setMimeType("text/plain");
    cmsContentImage.setPath("Path");

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> contentServiceImpl.addOptionImage("Merchant Store Code", cmsContentImage));
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
  }

  /**
   * Test {@link ContentServiceImpl#addContentFiles(String, List)}.
   *
   * <ul>
   *   <li>Given {@link InputContentFile} (default constructor) File is {@code null}.
   *   <li>Then calls {@link StaticContentFileManager#addFiles(String, Optional, List)}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addContentFiles(String, List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addContentFiles(String, List)"})
  public void testAddContentFiles_givenInputContentFileFileIsNull_thenCallsAddFiles()
      throws ServiceException {
    // Arrange
    doNothing()
        .when(staticContentFileManager)
        .addFiles(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<List<InputContentFile>>any());

    InputContentFile inputContentFile = new InputContentFile();
    inputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    inputContentFile.setFileName("foo.txt");
    inputContentFile.setMimeType("text/plain");
    inputContentFile.setPath("Path");
    inputContentFile.setFile(null);

    ArrayList<InputContentFile> contentFilesList = new ArrayList<>();
    contentFilesList.add(inputContentFile);

    // Act
    contentServiceImpl.addContentFiles("Merchant Store Code", contentFilesList);

    // Assert
    verify(staticContentFileManager)
        .addFiles(eq("Merchant Store Code"), isA(Optional.class), isA(List.class));
  }

  /**
   * Test {@link ContentServiceImpl#addContentFiles(String, List)}.
   *
   * <ul>
   *   <li>Given {@link StaticContentFileManager} {@link StaticContentFileManager#addFiles(String,
   *       Optional, List)} does nothing.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addContentFiles(String, List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addContentFiles(String, List)"})
  public void testAddContentFiles_givenStaticContentFileManagerAddFilesDoesNothing()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    doNothing()
        .when(staticContentFileManager)
        .addFiles(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<List<InputContentFile>>any());

    InputContentFile inputContentFile = new InputContentFile();
    inputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    inputContentFile.setFileName("foo.txt");
    inputContentFile.setMimeType("text/plain");
    inputContentFile.setPath("Path");
    inputContentFile.setFile(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));

    ArrayList<InputContentFile> contentFilesList = new ArrayList<>();
    contentFilesList.add(inputContentFile);

    // Act
    contentServiceImpl.addContentFiles("Merchant Store Code", contentFilesList);

    // Assert
    verify(staticContentFileManager)
        .addFiles(eq("Merchant Store Code"), isA(Optional.class), isA(List.class));
  }

  /**
   * Test {@link ContentServiceImpl#addContentFiles(String, List)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addContentFiles(String, List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addContentFiles(String, List)"})
  public void testAddContentFiles_thenThrowServiceException()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    doThrow(new ServiceException())
        .when(staticContentFileManager)
        .addFiles(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<List<InputContentFile>>any());

    InputContentFile inputContentFile = new InputContentFile();
    inputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    inputContentFile.setFileName("foo.txt");
    inputContentFile.setMimeType("text/plain");
    inputContentFile.setPath("Path");
    inputContentFile.setFile(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));

    ArrayList<InputContentFile> contentFilesList = new ArrayList<>();
    contentFilesList.add(inputContentFile);

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> contentServiceImpl.addContentFiles("Merchant Store Code", contentFilesList));
    verify(staticContentFileManager)
        .addFiles(eq("Merchant Store Code"), isA(Optional.class), isA(List.class));
  }

  /**
   * Test {@link ContentServiceImpl#removeFile(String, FileContentType, String)} with {@code
   * merchantStoreCode}, {@code fileContentType}, {@code fileName}.
   *
   * <p>Method under test: {@link ContentServiceImpl#removeFile(String, FileContentType, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.removeFile(String, FileContentType, String)"})
  public void testRemoveFileWithMerchantStoreCodeFileContentTypeFileName() throws ServiceException {
    // Arrange
    doNothing()
        .when(staticContentFileManager)
        .removeFile(
            Mockito.<String>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any(),
            Mockito.<Optional<String>>any());

    // Act
    contentServiceImpl.removeFile("Merchant Store Code", FileContentType.STATIC_FILE, "foo.txt");

    // Assert
    verify(staticContentFileManager)
        .removeFile(
            eq("Merchant Store Code"),
            eq(FileContentType.STATIC_FILE),
            eq("foo.txt"),
            isA(Optional.class));
  }

  /**
   * Test {@link ContentServiceImpl#removeFile(String, FileContentType, String)} with {@code
   * merchantStoreCode}, {@code fileContentType}, {@code fileName}.
   *
   * <p>Method under test: {@link ContentServiceImpl#removeFile(String, FileContentType, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.removeFile(String, FileContentType, String)"})
  public void testRemoveFileWithMerchantStoreCodeFileContentTypeFileName2()
      throws ServiceException {
    // Arrange
    doThrow(new ServiceException())
        .when(staticContentFileManager)
        .removeFile(
            Mockito.<String>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any(),
            Mockito.<Optional<String>>any());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            contentServiceImpl.removeFile(
                "Merchant Store Code", FileContentType.STATIC_FILE, "foo.txt"));
    verify(staticContentFileManager)
        .removeFile(
            eq("Merchant Store Code"),
            eq(FileContentType.STATIC_FILE),
            eq("foo.txt"),
            isA(Optional.class));
  }

  /**
   * Test {@link ContentServiceImpl#removeFile(String, String)} with {@code storeCode}, {@code
   * fileName}.
   *
   * <ul>
   *   <li>Then calls {@link StaticContentFileManager#removeFile(String, FileContentType, String,
   *       Optional)}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#removeFile(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.removeFile(String, String)"})
  public void testRemoveFileWithStoreCodeFileName_thenCallsRemoveFile() throws ServiceException {
    // Arrange
    doNothing()
        .when(staticContentFileManager)
        .removeFile(
            Mockito.<String>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any(),
            Mockito.<Optional<String>>any());

    // Act
    contentServiceImpl.removeFile("Store Code", "foo.txt");

    // Assert
    verify(staticContentFileManager)
        .removeFile(
            eq("Store Code"), eq(FileContentType.STATIC_FILE), eq("foo.txt"), isA(Optional.class));
  }

  /**
   * Test {@link ContentServiceImpl#removeFile(String, String)} with {@code storeCode}, {@code
   * fileName}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#removeFile(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.removeFile(String, String)"})
  public void testRemoveFileWithStoreCodeFileName_thenThrowServiceException()
      throws ServiceException {
    // Arrange
    doThrow(new ServiceException())
        .when(staticContentFileManager)
        .removeFile(
            Mockito.<String>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any(),
            Mockito.<Optional<String>>any());

    // Act and Assert
    assertThrows(
        ServiceException.class, () -> contentServiceImpl.removeFile("Store Code", "foo.txt"));
    verify(staticContentFileManager)
        .removeFile(
            eq("Store Code"), eq(FileContentType.STATIC_FILE), eq("foo.txt"), isA(Optional.class));
  }

  /**
   * Test {@link ContentServiceImpl#removeFiles(String)}.
   *
   * <ul>
   *   <li>Given {@link StaticContentFileManager} {@link
   *       StaticContentFileManager#removeFiles(String, Optional)} does nothing.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#removeFiles(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.removeFiles(String)"})
  public void testRemoveFiles_givenStaticContentFileManagerRemoveFilesDoesNothing()
      throws ServiceException {
    // Arrange
    doNothing()
        .when(staticContentFileManager)
        .removeFiles(Mockito.<String>any(), Mockito.<Optional<String>>any());

    // Act
    contentServiceImpl.removeFiles("Merchant Store Code");

    // Assert
    verify(staticContentFileManager).removeFiles(eq("Merchant Store Code"), isA(Optional.class));
  }

  /**
   * Test {@link ContentServiceImpl#removeFiles(String)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#removeFiles(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.removeFiles(String)"})
  public void testRemoveFiles_thenThrowServiceException() throws ServiceException {
    // Arrange
    doThrow(new ServiceException())
        .when(staticContentFileManager)
        .removeFiles(Mockito.<String>any(), Mockito.<Optional<String>>any());

    // Act and Assert
    assertThrows(
        ServiceException.class, () -> contentServiceImpl.removeFiles("Merchant Store Code"));
    verify(staticContentFileManager).removeFiles(eq("Merchant Store Code"), isA(Optional.class));
  }

  /**
   * Test {@link ContentServiceImpl#getContentFile(String, FileContentType, String)}.
   *
   * <ul>
   *   <li>Then return {@link OutputContentFile} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#getContentFile(String, FileContentType,
   * String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "OutputContentFile ContentServiceImpl.getContentFile(String, FileContentType, String)"
  })
  public void testGetContentFile_thenReturnOutputContentFile() throws ServiceException {
    // Arrange
    OutputContentFile outputContentFile = new OutputContentFile();
    outputContentFile.setFile(new ByteArrayOutputStream());
    outputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    outputContentFile.setFileName("foo.txt");
    outputContentFile.setMimeType("text/plain");
    when(staticContentFileManager.getFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any()))
        .thenReturn(outputContentFile);

    // Act
    OutputContentFile actualContentFile =
        contentServiceImpl.getContentFile(
            "Merchant Store Code", FileContentType.STATIC_FILE, "foo.txt");

    // Assert
    verify(staticContentFileManager)
        .getFile(
            eq("Merchant Store Code"),
            isA(Optional.class),
            eq(FileContentType.STATIC_FILE),
            eq("foo.txt"));
    assertSame(outputContentFile, actualContentFile);
  }

  /**
   * Test {@link ContentServiceImpl#getContentFile(String, FileContentType, String)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#getContentFile(String, FileContentType,
   * String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "OutputContentFile ContentServiceImpl.getContentFile(String, FileContentType, String)"
  })
  public void testGetContentFile_thenThrowServiceException() throws ServiceException {
    // Arrange
    when(staticContentFileManager.getFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any()))
        .thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            contentServiceImpl.getContentFile(
                "Merchant Store Code", FileContentType.STATIC_FILE, "foo.txt"));
    verify(staticContentFileManager)
        .getFile(
            eq("Merchant Store Code"),
            isA(Optional.class),
            eq(FileContentType.STATIC_FILE),
            eq("foo.txt"));
  }

  /**
   * Test {@link ContentServiceImpl#getContentFiles(String, FileContentType)}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#getContentFiles(String, FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.getContentFiles(String, FileContentType)"})
  public void testGetContentFiles_thenReturnEmpty() throws ServiceException {
    // Arrange
    when(staticContentFileManager.getFiles(
            Mockito.<String>any(), Mockito.<Optional<String>>any(), Mockito.<FileContentType>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<OutputContentFile> actualContentFiles =
        contentServiceImpl.getContentFiles("Merchant Store Code", FileContentType.STATIC_FILE);

    // Assert
    verify(staticContentFileManager)
        .getFiles(eq("Merchant Store Code"), isA(Optional.class), eq(FileContentType.STATIC_FILE));
    assertTrue(actualContentFiles.isEmpty());
  }

  /**
   * Test {@link ContentServiceImpl#getContentFiles(String, FileContentType)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#getContentFiles(String, FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.getContentFiles(String, FileContentType)"})
  public void testGetContentFiles_thenThrowServiceException() throws ServiceException {
    // Arrange
    when(staticContentFileManager.getFiles(
            Mockito.<String>any(), Mockito.<Optional<String>>any(), Mockito.<FileContentType>any()))
        .thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            contentServiceImpl.getContentFiles("Merchant Store Code", FileContentType.STATIC_FILE));
    verify(staticContentFileManager)
        .getFiles(eq("Merchant Store Code"), isA(Optional.class), eq(FileContentType.STATIC_FILE));
  }

  /**
   * Test {@link ContentServiceImpl#getContentFilesNames(String, FileContentType)}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#getContentFilesNames(String, FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.getContentFilesNames(String, FileContentType)"})
  public void testGetContentFilesNames_thenReturnEmpty() throws ServiceException {
    // Arrange
    when(staticContentFileManager.getFileNames(
            Mockito.<String>any(), Mockito.<Optional<String>>any(), Mockito.<FileContentType>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<String> actualContentFilesNames =
        contentServiceImpl.getContentFilesNames("Merchant Store Code", FileContentType.STATIC_FILE);

    // Assert
    verify(staticContentFileManager)
        .getFileNames(
            eq("Merchant Store Code"), isA(Optional.class), eq(FileContentType.STATIC_FILE));
    assertTrue(actualContentFilesNames.isEmpty());
  }

  /**
   * Test {@link ContentServiceImpl#getContentFilesNames(String, FileContentType)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#getContentFilesNames(String, FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.getContentFilesNames(String, FileContentType)"})
  public void testGetContentFilesNames_thenThrowServiceException() throws ServiceException {
    // Arrange
    when(staticContentFileManager.getFileNames(
            Mockito.<String>any(), Mockito.<Optional<String>>any(), Mockito.<FileContentType>any()))
        .thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            contentServiceImpl.getContentFilesNames(
                "Merchant Store Code", FileContentType.STATIC_FILE));
    verify(staticContentFileManager)
        .getFileNames(
            eq("Merchant Store Code"), isA(Optional.class), eq(FileContentType.STATIC_FILE));
  }

  /**
   * Test {@link ContentServiceImpl#getBySeUrl(MerchantStore, String)}.
   *
   * <p>Method under test: {@link ContentServiceImpl#getBySeUrl(MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ContentDescription ContentServiceImpl.getBySeUrl(MerchantStore, String)"})
  public void testGetBySeUrl() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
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

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection3);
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
    content.setAuditSection(auditSection2);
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

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection4);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    ContentDescription contentDescription = new ContentDescription();
    contentDescription.setAuditSection(auditSection);
    contentDescription.setContent(content);
    contentDescription.setDescription("The characteristics of someone or something");
    contentDescription.setId(1L);
    contentDescription.setLanguage(language);
    contentDescription.setMetatagDescription("Metatag Description");
    contentDescription.setMetatagKeywords("Metatag Keywords");
    contentDescription.setMetatagTitle("Dr");
    contentDescription.setName("Name");
    contentDescription.setSeUrl("https://example.org/example");
    contentDescription.setTitle("Dr");

    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.getBySeUrl(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenReturn(contentDescription);

    // Act
    ContentDescription actualBySeUrl =
        new ContentServiceImpl(contentRepository)
            .getBySeUrl(mock(MerchantStore.class), "https://example.org/example");

    // Assert
    verify(contentRepository)
        .getBySeUrl(isA(MerchantStore.class), eq("https://example.org/example"));
    assertSame(contentDescription, actualBySeUrl);
  }

  /**
   * Test {@link ContentServiceImpl#getByCodeLike(ContentType, String, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ContentServiceImpl#getByCodeLike(ContentType, String,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List ContentServiceImpl.getByCodeLike(ContentType, String, MerchantStore, Language)"
  })
  public void testGetByCodeLike() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.findByCodeLike(
            Mockito.<ContentType>any(),
            Mockito.<String>any(),
            Mockito.<Integer>any(),
            Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    Language language = mock(Language.class);
    when(language.getId()).thenReturn(1);

    // Act
    List<Content> actualByCodeLike =
        contentServiceImpl.getByCodeLike(ContentType.BOX, "Code Like", store, language);

    // Assert
    verify(contentRepository).findByCodeLike(ContentType.BOX, "%Code Like%", 1, 1);
    verify(store).getId();
    verify(language).getId();
    assertTrue(actualByCodeLike.isEmpty());
  }

  /**
   * Test {@link ContentServiceImpl#addFolder(MerchantStore, Optional, String)}.
   *
   * <ul>
   *   <li>When of {@code 42}.
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addFolder(MerchantStore, Optional, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addFolder(MerchantStore, Optional, String)"})
  public void testAddFolder_whenOf42_thenThrowServiceException() throws ServiceException {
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

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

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

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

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
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country3);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage3);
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
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country2);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage2);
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
    store.setId(1);
    store.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    store.setInvoiceTemplate("Invoice Template");
    store.setLanguages(new ArrayList<>());
    store.setParent(parent3);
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
    store.setZone(zone3);
    Optional<String> path = Optional.of("42");

    // Act and Assert
    assertThrows(
        ServiceException.class, () -> contentServiceImpl.addFolder(store, path, "Folder Name"));
  }

  /**
   * Test {@link ContentServiceImpl#addFolder(MerchantStore, Optional, String)}.
   *
   * <ul>
   *   <li>When {@link Optional} with empty string.
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#addFolder(MerchantStore, Optional, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.addFolder(MerchantStore, Optional, String)"})
  public void testAddFolder_whenOptionalWithEmptyString_thenThrowServiceException()
      throws ServiceException {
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

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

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

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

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
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country3);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage3);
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
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country2);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage2);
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
    store.setId(1);
    store.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    store.setInvoiceTemplate("Invoice Template");
    store.setLanguages(new ArrayList<>());
    store.setParent(parent3);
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
    store.setZone(zone3);
    Optional<String> path = Optional.of("");

    // Act and Assert
    assertThrows(
        ServiceException.class, () -> contentServiceImpl.addFolder(store, path, "Folder Name"));
  }

  /**
   * Test {@link ContentServiceImpl#listFolders(MerchantStore, Optional)}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#listFolders(MerchantStore, Optional)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.listFolders(MerchantStore, Optional)"})
  public void testListFolders_thenReturnEmpty() throws ServiceException {
    // Arrange
    when(staticContentFileManager.listFolders(
            Mockito.<String>any(), Mockito.<Optional<String>>any()))
        .thenReturn(new ArrayList<>());
    MerchantStore store = new MerchantStore();
    Optional<String> path = Optional.of("42");

    // Act
    List<String> actualListFoldersResult = contentServiceImpl.listFolders(store, path);

    // Assert
    verify(staticContentFileManager).listFolders(isNull(), isA(Optional.class));
    assertTrue(actualListFoldersResult.isEmpty());
  }

  /**
   * Test {@link ContentServiceImpl#listFolders(MerchantStore, Optional)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#listFolders(MerchantStore, Optional)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ContentServiceImpl.listFolders(MerchantStore, Optional)"})
  public void testListFolders_thenThrowServiceException() throws ServiceException {
    // Arrange
    when(staticContentFileManager.listFolders(
            Mockito.<String>any(), Mockito.<Optional<String>>any()))
        .thenThrow(new ServiceException());
    MerchantStore store = new MerchantStore();
    Optional<String> path = Optional.of("42");

    // Act and Assert
    assertThrows(ServiceException.class, () -> contentServiceImpl.listFolders(store, path));
    verify(staticContentFileManager).listFolders(isNull(), isA(Optional.class));
  }

  /**
   * Test {@link ContentServiceImpl#removeFolder(MerchantStore, Optional, String)}.
   *
   * <ul>
   *   <li>Given {@link StaticContentFileManager} {@link
   *       StaticContentFileManager#removeFolder(String, String, Optional)} does nothing.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#removeFolder(MerchantStore, Optional, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.removeFolder(MerchantStore, Optional, String)"})
  public void testRemoveFolder_givenStaticContentFileManagerRemoveFolderDoesNothing()
      throws ServiceException {
    // Arrange
    doNothing()
        .when(staticContentFileManager)
        .removeFolder(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<Optional<String>>any());
    MerchantStore store = new MerchantStore();
    Optional<String> path = Optional.of("42");

    // Act
    contentServiceImpl.removeFolder(store, path, "Folder Name");

    // Assert
    verify(staticContentFileManager).removeFolder(isNull(), eq("Folder Name"), isA(Optional.class));
  }

  /**
   * Test {@link ContentServiceImpl#removeFolder(MerchantStore, Optional, String)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#removeFolder(MerchantStore, Optional, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentServiceImpl.removeFolder(MerchantStore, Optional, String)"})
  public void testRemoveFolder_thenThrowServiceException() throws ServiceException {
    // Arrange
    doThrow(new ServiceException())
        .when(staticContentFileManager)
        .removeFolder(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<Optional<String>>any());
    MerchantStore store = new MerchantStore();
    Optional<String> path = Optional.of("42");

    // Act and Assert
    assertThrows(
        ServiceException.class, () -> contentServiceImpl.removeFolder(store, path, "Folder Name"));
    verify(staticContentFileManager).removeFolder(isNull(), eq("Folder Name"), isA(Optional.class));
  }

  /**
   * Test {@link ContentServiceImpl#isValidLinuxDirectory(String)}.
   *
   * <ul>
   *   <li>When empty string.
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#isValidLinuxDirectory(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean ContentServiceImpl.isValidLinuxDirectory(String)"})
  public void testIsValidLinuxDirectory_whenEmptyString_thenReturnFalse() {
    // Arrange, Act and Assert
    assertFalse(contentServiceImpl.isValidLinuxDirectory(""));
  }

  /**
   * Test {@link ContentServiceImpl#isValidLinuxDirectory(String)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#isValidLinuxDirectory(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean ContentServiceImpl.isValidLinuxDirectory(String)"})
  public void testIsValidLinuxDirectory_whenNull_thenReturnFalse() {
    // Arrange, Act and Assert
    assertFalse(contentServiceImpl.isValidLinuxDirectory(null));
  }

  /**
   * Test {@link ContentServiceImpl#isValidLinuxDirectory(String)}.
   *
   * <ul>
   *   <li>When {@code Path}.
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#isValidLinuxDirectory(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean ContentServiceImpl.isValidLinuxDirectory(String)"})
  public void testIsValidLinuxDirectory_whenPath_thenReturnFalse() {
    // Arrange, Act and Assert
    assertFalse(contentServiceImpl.isValidLinuxDirectory("Path"));
  }

  /**
   * Test {@link ContentServiceImpl#isValidLinuxDirectory(String)}.
   *
   * <ul>
   *   <li>When {@code /}.
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#isValidLinuxDirectory(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean ContentServiceImpl.isValidLinuxDirectory(String)"})
  public void testIsValidLinuxDirectory_whenSlash_thenReturnTrue() {
    // Arrange, Act and Assert
    assertTrue(contentServiceImpl.isValidLinuxDirectory("/"));
  }

  /**
   * Test {@link ContentServiceImpl#renameFile(String, FileContentType, Optional, String, String)}.
   *
   * <ul>
   *   <li>Given {@link StaticContentFileManager} {@link StaticContentFileManager#getFile(String,
   *       Optional, FileContentType, String)} throw {@link ServiceException#ServiceException()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#renameFile(String, FileContentType, Optional,
   * String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentServiceImpl.renameFile(String, FileContentType, Optional, String, String)"
  })
  public void testRenameFile_givenStaticContentFileManagerGetFileThrowServiceException()
      throws ServiceException {
    // Arrange
    when(staticContentFileManager.getFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any()))
        .thenThrow(new ServiceException());
    Optional<String> path = Optional.of("42");

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            contentServiceImpl.renameFile(
                "Merchant Store Code",
                FileContentType.STATIC_FILE,
                path,
                "Original Name",
                "New Name"));
    verify(staticContentFileManager)
        .getFile(
            eq("Merchant Store Code"),
            isA(Optional.class),
            eq(FileContentType.STATIC_FILE),
            eq("Original Name"));
  }

  /**
   * Test {@link ContentServiceImpl#renameFile(String, FileContentType, Optional, String, String)}.
   *
   * <ul>
   *   <li>Given {@link StaticContentFileManager} {@link StaticContentFileManager#removeFile(String,
   *       FileContentType, String, Optional)} throw {@link ServiceException#ServiceException()}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#renameFile(String, FileContentType, Optional,
   * String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentServiceImpl.renameFile(String, FileContentType, Optional, String, String)"
  })
  public void testRenameFile_givenStaticContentFileManagerRemoveFileThrowServiceException()
      throws ServiceException {
    // Arrange
    OutputContentFile outputContentFile = new OutputContentFile();
    outputContentFile.setFile(new ByteArrayOutputStream());
    outputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    outputContentFile.setFileName("foo.txt");
    outputContentFile.setMimeType("text/plain");
    doThrow(new ServiceException())
        .when(staticContentFileManager)
        .removeFile(
            Mockito.<String>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any(),
            Mockito.<Optional<String>>any());
    when(staticContentFileManager.getFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any()))
        .thenReturn(outputContentFile);
    Optional<String> path = Optional.of("42");

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            contentServiceImpl.renameFile(
                "Merchant Store Code",
                FileContentType.STATIC_FILE,
                path,
                "Original Name",
                "New Name"));
    verify(staticContentFileManager)
        .getFile(
            eq("Merchant Store Code"),
            isA(Optional.class),
            eq(FileContentType.STATIC_FILE),
            eq("Original Name"));
    verify(staticContentFileManager)
        .removeFile(
            eq("Merchant Store Code"),
            eq(FileContentType.STATIC_FILE),
            eq("Original Name"),
            isA(Optional.class));
  }

  /**
   * Test {@link ContentServiceImpl#renameFile(String, FileContentType, Optional, String, String)}.
   *
   * <ul>
   *   <li>Then calls {@link StaticContentFileManager#addFile(String, Optional, InputContentFile)}.
   * </ul>
   *
   * <p>Method under test: {@link ContentServiceImpl#renameFile(String, FileContentType, Optional,
   * String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentServiceImpl.renameFile(String, FileContentType, Optional, String, String)"
  })
  public void testRenameFile_thenCallsAddFile() throws ServiceException {
    // Arrange
    OutputContentFile outputContentFile = new OutputContentFile();
    outputContentFile.setFile(new ByteArrayOutputStream());
    outputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    outputContentFile.setFileName("foo.txt");
    outputContentFile.setMimeType("text/plain");
    doNothing()
        .when(staticContentFileManager)
        .addFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<InputContentFile>any());
    doNothing()
        .when(staticContentFileManager)
        .removeFile(
            Mockito.<String>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any(),
            Mockito.<Optional<String>>any());
    when(staticContentFileManager.getFile(
            Mockito.<String>any(),
            Mockito.<Optional<String>>any(),
            Mockito.<FileContentType>any(),
            Mockito.<String>any()))
        .thenReturn(outputContentFile);
    Optional<String> path = Optional.of("42");

    // Act
    contentServiceImpl.renameFile(
        "Merchant Store Code", FileContentType.STATIC_FILE, path, "Original Name", "New Name");

    // Assert
    verify(staticContentFileManager)
        .getFile(
            eq("Merchant Store Code"),
            isA(Optional.class),
            eq(FileContentType.STATIC_FILE),
            eq("Original Name"));
    verify(staticContentFileManager)
        .addFile(eq("Merchant Store Code"), isA(Optional.class), isA(InputContentFile.class));
    verify(staticContentFileManager)
        .removeFile(
            eq("Merchant Store Code"),
            eq(FileContentType.STATIC_FILE),
            eq("Original Name"),
            isA(Optional.class));
  }

  /**
   * Test {@link ContentServiceImpl#exists(String, ContentType, MerchantStore)}.
   *
   * <p>Method under test: {@link ContentServiceImpl#exists(String, ContentType, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean ContentServiceImpl.exists(String, ContentType, MerchantStore)"})
  public void testExists() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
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

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection3);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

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

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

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
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country3);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage3);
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
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country2);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage2);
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

    ContentRepository contentRepository = mock(ContentRepository.class);
    when(contentRepository.findByCodeAndType(
            Mockito.<String>any(), Mockito.<ContentType>any(), Mockito.<Integer>any()))
        .thenReturn(content);
    ContentServiceImpl contentServiceImpl = new ContentServiceImpl(contentRepository);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    boolean actualExistsResult = contentServiceImpl.exists("Code", ContentType.BOX, store);

    // Assert
    verify(contentRepository).findByCodeAndType("Code", ContentType.BOX, 1);
    verify(store).getId();
    assertTrue(actualExistsResult);
  }
}
