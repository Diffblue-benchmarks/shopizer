package com.salesmanager.shop.store.controller.search.facade;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.catalog.category.CategoryService;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.catalog.product.ProductService;
import com.salesmanager.core.business.services.search.SearchService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.SearchProductRequest;
import com.salesmanager.shop.model.entity.ValueList;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import com.salesmanager.shop.utils.ImageFilePath;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import modules.commons.search.request.SearchItem;
import modules.commons.search.request.SearchRequest;
import modules.commons.search.request.SearchResponse;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {SearchFacadeImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class SearchFacadeImplDiffblueTest {
  @MockBean private CategoryService categoryService;

  @MockBean(name = "img")
  private ImageFilePath imageFilePath;

  @MockBean private PricingService pricingService;

  @MockBean private ProductService productService;

  @Autowired private SearchFacadeImpl searchFacadeImpl;

  @MockBean private SearchService searchService;

  /**
   * Test {@link SearchFacadeImpl#search(MerchantStore, Language, SearchProductRequest)} with {@code
   * store}, {@code language}, {@code searchRequest}.
   *
   * <p>Method under test: {@link SearchFacadeImpl#search(MerchantStore, Language,
   * SearchProductRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List SearchFacadeImpl.search(MerchantStore, Language, SearchProductRequest)"})
  public void testSearchWithStoreLanguageSearchRequest() throws ServiceException {
    // Arrange
    when(searchService.search(
            Mockito.<MerchantStore>any(),
            Mockito.<String>any(),
            Mockito.<SearchRequest>any(),
            anyInt(),
            anyInt()))
        .thenThrow(new ServiceException(1));
    MerchantStore store =
        new MerchantStore(1, "Search Keyword must not be null", "Search Keyword must not be null");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setId(1);
    language.setSortOrder(1);
    language.setCode("en");

    SearchProductRequest searchRequest = new SearchProductRequest();
    searchRequest.setCount(3);
    searchRequest.setStart(1);
    searchRequest.setQuery("Search Request");

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> searchFacadeImpl.search(store, language, searchRequest));
    verify(searchService)
        .search(isA(MerchantStore.class), eq("en"), isA(SearchRequest.class), eq(3), eq(1));
  }

  /**
   * Test {@link SearchFacadeImpl#search(MerchantStore, Language, SearchProductRequest)} with {@code
   * store}, {@code language}, {@code searchRequest}.
   *
   * <p>Method under test: {@link SearchFacadeImpl#search(MerchantStore, Language,
   * SearchProductRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List SearchFacadeImpl.search(MerchantStore, Language, SearchProductRequest)"})
  public void testSearchWithStoreLanguageSearchRequest2() throws ServiceException {
    // Arrange
    when(searchService.search(
            Mockito.<MerchantStore>any(),
            Mockito.<String>any(),
            Mockito.<SearchRequest>any(),
            anyInt(),
            anyInt()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));
    MerchantStore store =
        new MerchantStore(1, "Search Keyword must not be null", "Search Keyword must not be null");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setId(1);
    language.setSortOrder(1);
    language.setCode("en");

    SearchProductRequest searchRequest = new SearchProductRequest();
    searchRequest.setCount(3);
    searchRequest.setStart(1);
    searchRequest.setQuery("Search Request");

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> searchFacadeImpl.search(store, language, searchRequest));
    verify(searchService)
        .search(isA(MerchantStore.class), eq("en"), isA(SearchRequest.class), eq(3), eq(1));
  }

  /**
   * Test {@link SearchFacadeImpl#search(MerchantStore, Language, SearchProductRequest)} with {@code
   * store}, {@code language}, {@code searchRequest}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link SearchFacadeImpl#search(MerchantStore, Language,
   * SearchProductRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List SearchFacadeImpl.search(MerchantStore, Language, SearchProductRequest)"})
  public void testSearchWithStoreLanguageSearchRequest_thenReturnEmpty() throws ServiceException {
    // Arrange
    SearchResponse searchResponse = new SearchResponse();
    searchResponse.setAggregations(new ArrayList<>());
    searchResponse.setCount(3L);
    searchResponse.setItems(new ArrayList<>());
    searchResponse.setPage(1);
    searchResponse.setStart(1);
    when(searchService.search(
            Mockito.<MerchantStore>any(),
            Mockito.<String>any(),
            Mockito.<SearchRequest>any(),
            anyInt(),
            anyInt()))
        .thenReturn(searchResponse);
    MerchantStore store =
        new MerchantStore(1, "Search Keyword must not be null", "Search Keyword must not be null");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setId(1);
    language.setSortOrder(1);
    language.setCode("en");

    SearchProductRequest searchRequest = new SearchProductRequest();
    searchRequest.setCount(3);
    searchRequest.setStart(1);
    searchRequest.setQuery("Search Request");

    // Act
    List<SearchItem> actualSearchResult = searchFacadeImpl.search(store, language, searchRequest);

    // Assert
    verify(searchService)
        .search(isA(MerchantStore.class), eq("en"), isA(SearchRequest.class), eq(3), eq(1));
    assertTrue(actualSearchResult.isEmpty());
  }

  /**
   * Test {@link SearchFacadeImpl#autocompleteRequest(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link SearchItem} (default constructor) AddToCart is {@code true}.
   *   <li>Then return Values size is one.
   * </ul>
   *
   * <p>Method under test: {@link SearchFacadeImpl#autocompleteRequest(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ValueList SearchFacadeImpl.autocompleteRequest(String, MerchantStore, Language)"
  })
  public void testAutocompleteRequest_givenSearchItemAddToCartIsTrue_thenReturnValuesSizeIsOne()
      throws ServiceException {
    // Arrange
    SearchItem searchItem = new SearchItem();
    searchItem.setAddToCart(true);
    searchItem.setAttributes(new HashMap<>());
    searchItem.setBrand("Search Keyword must not be null");
    searchItem.setCategory("Search Keyword must not be null");
    searchItem.setDescription("The characteristics of someone or something");
    searchItem.setId(1L);
    searchItem.setImage("Search Keyword must not be null");
    searchItem.setInventory(new ArrayList<>());
    searchItem.setLanguage("en");
    searchItem.setLink("Search Keyword must not be null");
    searchItem.setName("Search Keyword must not be null");
    searchItem.setReviews("Search Keyword must not be null");
    searchItem.setStore("Search Keyword must not be null");
    searchItem.setSuggestions("Search Keyword must not be null");
    searchItem.setVariants(new ArrayList<>());

    ArrayList<SearchItem> items = new ArrayList<>();
    items.add(searchItem);

    SearchResponse searchResponse = new SearchResponse();
    searchResponse.setAggregations(new ArrayList<>());
    searchResponse.setCount(3L);
    searchResponse.setItems(items);
    searchResponse.setPage(1);
    searchResponse.setStart(1);
    when(searchService.searchKeywords(
            Mockito.<MerchantStore>any(),
            Mockito.<String>any(),
            Mockito.<SearchRequest>any(),
            anyInt()))
        .thenReturn(searchResponse);
    MerchantStore store =
        new MerchantStore(1, "Search Keyword must not be null", "Search Keyword must not be null");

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
    ValueList actualAutocompleteRequestResult =
        searchFacadeImpl.autocompleteRequest("Word", store, language);

    // Assert
    verify(searchService)
        .searchKeywords(isA(MerchantStore.class), eq("Code"), isA(SearchRequest.class), eq(15));
    List<String> values = actualAutocompleteRequestResult.getValues();
    assertEquals(1, values.size());
    assertEquals("Search Keyword must not be null", values.get(0));
  }

  /**
   * Test {@link SearchFacadeImpl#autocompleteRequest(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then return Values Empty.
   * </ul>
   *
   * <p>Method under test: {@link SearchFacadeImpl#autocompleteRequest(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ValueList SearchFacadeImpl.autocompleteRequest(String, MerchantStore, Language)"
  })
  public void testAutocompleteRequest_thenReturnValuesEmpty() throws ServiceException {
    // Arrange
    SearchResponse searchResponse = new SearchResponse();
    searchResponse.setAggregations(new ArrayList<>());
    searchResponse.setCount(3L);
    searchResponse.setItems(new ArrayList<>());
    searchResponse.setPage(1);
    searchResponse.setStart(1);
    when(searchService.searchKeywords(
            Mockito.<MerchantStore>any(),
            Mockito.<String>any(),
            Mockito.<SearchRequest>any(),
            anyInt()))
        .thenReturn(searchResponse);
    MerchantStore store =
        new MerchantStore(1, "Search Keyword must not be null", "Search Keyword must not be null");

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
    ValueList actualAutocompleteRequestResult =
        searchFacadeImpl.autocompleteRequest("Word", store, language);

    // Assert
    verify(searchService)
        .searchKeywords(isA(MerchantStore.class), eq("Code"), isA(SearchRequest.class), eq(15));
    assertTrue(actualAutocompleteRequestResult.getValues().isEmpty());
  }

  /**
   * Test {@link SearchFacadeImpl#autocompleteRequest(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then return Values size is two.
   * </ul>
   *
   * <p>Method under test: {@link SearchFacadeImpl#autocompleteRequest(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ValueList SearchFacadeImpl.autocompleteRequest(String, MerchantStore, Language)"
  })
  public void testAutocompleteRequest_thenReturnValuesSizeIsTwo() throws ServiceException {
    // Arrange
    SearchItem searchItem = new SearchItem();
    searchItem.setAddToCart(true);
    searchItem.setAttributes(new HashMap<>());
    searchItem.setBrand("Search Keyword must not be null");
    searchItem.setCategory("Search Keyword must not be null");
    searchItem.setDescription("The characteristics of someone or something");
    searchItem.setId(1L);
    searchItem.setImage("Search Keyword must not be null");
    searchItem.setInventory(new ArrayList<>());
    searchItem.setLanguage("en");
    searchItem.setLink("Search Keyword must not be null");
    searchItem.setName("Search Keyword must not be null");
    searchItem.setReviews("Search Keyword must not be null");
    searchItem.setStore("Search Keyword must not be null");
    searchItem.setSuggestions("Search Keyword must not be null");
    searchItem.setVariants(new ArrayList<>());

    SearchItem searchItem2 = new SearchItem();
    searchItem2.setAddToCart(false);
    searchItem2.setAttributes(new HashMap<>());
    searchItem2.setBrand("Language cannot be null");
    searchItem2.setCategory("Language cannot be null");
    searchItem2.setDescription("Search Keyword must not be null");
    searchItem2.setId(2L);
    searchItem2.setImage("Language cannot be null");
    searchItem2.setInventory(new ArrayList<>());
    searchItem2.setLanguage("eng");
    searchItem2.setLink("Language cannot be null");
    searchItem2.setName("Language cannot be null");
    searchItem2.setReviews("Language cannot be null");
    searchItem2.setStore("Language cannot be null");
    searchItem2.setSuggestions("Language cannot be null");
    searchItem2.setVariants(new ArrayList<>());

    ArrayList<SearchItem> items = new ArrayList<>();
    items.add(searchItem2);
    items.add(searchItem);

    SearchResponse searchResponse = new SearchResponse();
    searchResponse.setAggregations(new ArrayList<>());
    searchResponse.setCount(3L);
    searchResponse.setItems(items);
    searchResponse.setPage(1);
    searchResponse.setStart(1);
    when(searchService.searchKeywords(
            Mockito.<MerchantStore>any(),
            Mockito.<String>any(),
            Mockito.<SearchRequest>any(),
            anyInt()))
        .thenReturn(searchResponse);
    MerchantStore store =
        new MerchantStore(1, "Search Keyword must not be null", "Search Keyword must not be null");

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
    ValueList actualAutocompleteRequestResult =
        searchFacadeImpl.autocompleteRequest("Word", store, language);

    // Assert
    verify(searchService)
        .searchKeywords(isA(MerchantStore.class), eq("Code"), isA(SearchRequest.class), eq(15));
    List<String> values = actualAutocompleteRequestResult.getValues();
    assertEquals(2, values.size());
    assertEquals("Language cannot be null", values.get(0));
    assertEquals("Search Keyword must not be null", values.get(1));
  }

  /**
   * Test {@link SearchFacadeImpl#autocompleteRequest(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link SearchFacadeImpl#autocompleteRequest(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ValueList SearchFacadeImpl.autocompleteRequest(String, MerchantStore, Language)"
  })
  public void testAutocompleteRequest_thenThrowRuntimeException() throws ServiceException {
    // Arrange
    when(searchService.searchKeywords(
            Mockito.<MerchantStore>any(),
            Mockito.<String>any(),
            Mockito.<SearchRequest>any(),
            anyInt()))
        .thenThrow(new ServiceException(15));
    MerchantStore store =
        new MerchantStore(1, "Search Keyword must not be null", "Search Keyword must not be null");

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
        RuntimeException.class,
        () -> searchFacadeImpl.autocompleteRequest("Word", store, language));
    verify(searchService)
        .searchKeywords(isA(MerchantStore.class), eq("Code"), isA(SearchRequest.class), eq(15));
  }

  /**
   * Test {@link SearchFacadeImpl#autocompleteRequest(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link SearchFacadeImpl#autocompleteRequest(String, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ValueList SearchFacadeImpl.autocompleteRequest(String, MerchantStore, Language)"
  })
  public void testAutocompleteRequest_thenThrowServiceRuntimeException() throws ServiceException {
    // Arrange
    when(searchService.searchKeywords(
            Mockito.<MerchantStore>any(),
            Mockito.<String>any(),
            Mockito.<SearchRequest>any(),
            anyInt()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));
    MerchantStore store =
        new MerchantStore(1, "Search Keyword must not be null", "Search Keyword must not be null");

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
        ServiceRuntimeException.class,
        () -> searchFacadeImpl.autocompleteRequest("Word", store, language));
    verify(searchService)
        .searchKeywords(isA(MerchantStore.class), eq("Code"), isA(SearchRequest.class), eq(15));
  }
}
