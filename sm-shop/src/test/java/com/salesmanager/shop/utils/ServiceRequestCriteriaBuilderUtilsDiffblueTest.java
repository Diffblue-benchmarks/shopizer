package com.salesmanager.shop.utils;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.Criteria;
import com.salesmanager.core.model.common.CriteriaOrderBy;
import com.salesmanager.core.model.merchant.MerchantStoreCriteria;
import com.salesmanager.shop.store.api.exception.RestApiException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.mock.web.MockHttpServletRequest;

public class ServiceRequestCriteriaBuilderUtilsDiffblueTest {
  /**
   * Test {@link ServiceRequestCriteriaBuilderUtils#buildRequestCriterias(Criteria, Map,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@code Code}.
   *   <li>When {@link HashMap#HashMap()}.
   *   <li>Then return {@code Code}.
   * </ul>
   *
   * <p>Method under test: {@link ServiceRequestCriteriaBuilderUtils#buildRequestCriterias(Criteria,
   * Map, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Criteria ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(Criteria, Map, HttpServletRequest)"
  })
  public void testBuildRequestCriterias_givenCode_whenHashMap_thenReturnCode()
      throws RestApiException {
    // Arrange
    Criteria criteria = new Criteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setSearch("Search");
    criteria.setStartIndex(1);
    criteria.setStartPage(1);
    criteria.setStoreCode("Store Code");
    criteria.setStoreIds(new ArrayList<>());
    criteria.setUser("User");
    HashMap<String, String> mappingFields = new HashMap<>();

    // Act
    Criteria actualBuildRequestCriteriasResult =
        ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(
            criteria, mappingFields, new MockHttpServletRequest());

    // Assert
    assertEquals("Code", actualBuildRequestCriteriasResult.getCode());
    assertEquals(
        "Criteria Order By Field", actualBuildRequestCriteriasResult.getCriteriaOrderByField());
    assertEquals("Name", actualBuildRequestCriteriasResult.getName());
    assertEquals("Search", actualBuildRequestCriteriasResult.getSearch());
    assertEquals("Store Code", actualBuildRequestCriteriasResult.getStoreCode());
    assertEquals("User", actualBuildRequestCriteriasResult.getUser());
    assertEquals("en", actualBuildRequestCriteriasResult.getLanguage());
    assertEquals(1, actualBuildRequestCriteriasResult.getStartIndex());
    assertEquals(1, actualBuildRequestCriteriasResult.getStartPage());
    assertEquals(3, actualBuildRequestCriteriasResult.getMaxCount());
    assertEquals(3, actualBuildRequestCriteriasResult.getPageSize());
    assertEquals(CriteriaOrderBy.ASC, actualBuildRequestCriteriasResult.getOrderBy());
    assertTrue(actualBuildRequestCriteriasResult.isLegacyPagination());
    assertTrue(actualBuildRequestCriteriasResult.getStoreIds().isEmpty());
  }

  /**
   * Test {@link ServiceRequestCriteriaBuilderUtils#buildRequestCriterias(Criteria, Map,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@code Key}.
   *   <li>When {@link HashMap#HashMap()} {@code Key} is {@code 42}.
   *   <li>Then return {@code Code}.
   * </ul>
   *
   * <p>Method under test: {@link ServiceRequestCriteriaBuilderUtils#buildRequestCriterias(Criteria,
   * Map, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Criteria ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(Criteria, Map, HttpServletRequest)"
  })
  public void testBuildRequestCriterias_givenKey_whenHashMapKeyIs42_thenReturnCode()
      throws RestApiException {
    // Arrange
    Criteria criteria = new Criteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setSearch("Search");
    criteria.setStartIndex(1);
    criteria.setStartPage(1);
    criteria.setStoreCode("Store Code");
    criteria.setStoreIds(new ArrayList<>());
    criteria.setUser("User");

    HashMap<String, String> mappingFields = new HashMap<>();
    mappingFields.put("Key", "42");

    // Act
    Criteria actualBuildRequestCriteriasResult =
        ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(
            criteria, mappingFields, new MockHttpServletRequest());

    // Assert
    assertEquals("Code", actualBuildRequestCriteriasResult.getCode());
    assertEquals(
        "Criteria Order By Field", actualBuildRequestCriteriasResult.getCriteriaOrderByField());
    assertEquals("Name", actualBuildRequestCriteriasResult.getName());
    assertEquals("Search", actualBuildRequestCriteriasResult.getSearch());
    assertEquals("Store Code", actualBuildRequestCriteriasResult.getStoreCode());
    assertEquals("User", actualBuildRequestCriteriasResult.getUser());
    assertEquals("en", actualBuildRequestCriteriasResult.getLanguage());
    assertEquals(1, actualBuildRequestCriteriasResult.getStartIndex());
    assertEquals(1, actualBuildRequestCriteriasResult.getStartPage());
    assertEquals(3, actualBuildRequestCriteriasResult.getMaxCount());
    assertEquals(3, actualBuildRequestCriteriasResult.getPageSize());
    assertEquals(CriteriaOrderBy.ASC, actualBuildRequestCriteriasResult.getOrderBy());
    assertTrue(actualBuildRequestCriteriasResult.isLegacyPagination());
    assertTrue(actualBuildRequestCriteriasResult.getStoreIds().isEmpty());
  }

  /**
   * Test {@link ServiceRequestCriteriaBuilderUtils#buildRequestCriterias(Criteria, Map,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@code null}.
   *   <li>When {@link HashMap#HashMap()} {@code null} is {@code 42}.
   *   <li>Then return {@code Code}.
   * </ul>
   *
   * <p>Method under test: {@link ServiceRequestCriteriaBuilderUtils#buildRequestCriterias(Criteria,
   * Map, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Criteria ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(Criteria, Map, HttpServletRequest)"
  })
  public void testBuildRequestCriterias_givenNull_whenHashMapNullIs42_thenReturnCode()
      throws RestApiException {
    // Arrange
    Criteria criteria = new Criteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setSearch("Search");
    criteria.setStartIndex(1);
    criteria.setStartPage(1);
    criteria.setStoreCode("Store Code");
    criteria.setStoreIds(new ArrayList<>());
    criteria.setUser("User");

    HashMap<String, String> mappingFields = new HashMap<>();
    mappingFields.put(null, "42");

    // Act
    Criteria actualBuildRequestCriteriasResult =
        ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(
            criteria, mappingFields, new MockHttpServletRequest());

    // Assert
    assertEquals("Code", actualBuildRequestCriteriasResult.getCode());
    assertEquals(
        "Criteria Order By Field", actualBuildRequestCriteriasResult.getCriteriaOrderByField());
    assertEquals("Name", actualBuildRequestCriteriasResult.getName());
    assertEquals("Search", actualBuildRequestCriteriasResult.getSearch());
    assertEquals("Store Code", actualBuildRequestCriteriasResult.getStoreCode());
    assertEquals("User", actualBuildRequestCriteriasResult.getUser());
    assertEquals("en", actualBuildRequestCriteriasResult.getLanguage());
    assertEquals(1, actualBuildRequestCriteriasResult.getStartIndex());
    assertEquals(1, actualBuildRequestCriteriasResult.getStartPage());
    assertEquals(3, actualBuildRequestCriteriasResult.getMaxCount());
    assertEquals(3, actualBuildRequestCriteriasResult.getPageSize());
    assertEquals(CriteriaOrderBy.ASC, actualBuildRequestCriteriasResult.getOrderBy());
    assertTrue(actualBuildRequestCriteriasResult.isLegacyPagination());
    assertTrue(actualBuildRequestCriteriasResult.getStoreIds().isEmpty());
  }

  /**
   * Test {@link ServiceRequestCriteriaBuilderUtils#buildRequestCriterias(Criteria, Map,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@code Value}.
   *   <li>When {@link HashMap#HashMap()} {@code 42} is {@code Value}.
   *   <li>Then return {@code Code}.
   * </ul>
   *
   * <p>Method under test: {@link ServiceRequestCriteriaBuilderUtils#buildRequestCriterias(Criteria,
   * Map, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Criteria ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(Criteria, Map, HttpServletRequest)"
  })
  public void testBuildRequestCriterias_givenValue_whenHashMap42IsValue_thenReturnCode()
      throws RestApiException {
    // Arrange
    Criteria criteria = new Criteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setSearch("Search");
    criteria.setStartIndex(1);
    criteria.setStartPage(1);
    criteria.setStoreCode("Store Code");
    criteria.setStoreIds(new ArrayList<>());
    criteria.setUser("User");

    HashMap<String, String> mappingFields = new HashMap<>();
    mappingFields.put("42", "Value");
    mappingFields.put("Key", "42");

    // Act
    Criteria actualBuildRequestCriteriasResult =
        ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(
            criteria, mappingFields, new MockHttpServletRequest());

    // Assert
    assertEquals("Code", actualBuildRequestCriteriasResult.getCode());
    assertEquals(
        "Criteria Order By Field", actualBuildRequestCriteriasResult.getCriteriaOrderByField());
    assertEquals("Name", actualBuildRequestCriteriasResult.getName());
    assertEquals("Search", actualBuildRequestCriteriasResult.getSearch());
    assertEquals("Store Code", actualBuildRequestCriteriasResult.getStoreCode());
    assertEquals("User", actualBuildRequestCriteriasResult.getUser());
    assertEquals("en", actualBuildRequestCriteriasResult.getLanguage());
    assertEquals(1, actualBuildRequestCriteriasResult.getStartIndex());
    assertEquals(1, actualBuildRequestCriteriasResult.getStartPage());
    assertEquals(3, actualBuildRequestCriteriasResult.getMaxCount());
    assertEquals(3, actualBuildRequestCriteriasResult.getPageSize());
    assertEquals(CriteriaOrderBy.ASC, actualBuildRequestCriteriasResult.getOrderBy());
    assertTrue(actualBuildRequestCriteriasResult.isLegacyPagination());
    assertTrue(actualBuildRequestCriteriasResult.getStoreIds().isEmpty());
  }

  /**
   * Test {@link ServiceRequestCriteriaBuilderUtils#buildRequestCriterias(Criteria, Map,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>When {@link MockHttpServletRequest#MockHttpServletRequest()} addParameter {@code 42} and
   *       {@code Value}.
   * </ul>
   *
   * <p>Method under test: {@link ServiceRequestCriteriaBuilderUtils#buildRequestCriterias(Criteria,
   * Map, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Criteria ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(Criteria, Map, HttpServletRequest)"
  })
  public void testBuildRequestCriterias_whenMockHttpServletRequestAddParameter42AndValue()
      throws RestApiException {
    // Arrange
    Criteria criteria = new Criteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setSearch("Search");
    criteria.setStartIndex(1);
    criteria.setStartPage(1);
    criteria.setStoreCode("Store Code");
    criteria.setStoreIds(new ArrayList<>());
    criteria.setUser("User");

    HashMap<String, String> mappingFields = new HashMap<>();
    mappingFields.put("42", "Value");
    mappingFields.put("Key", "42");

    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("42", "Value");

    // Act
    Criteria actualBuildRequestCriteriasResult =
        ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(criteria, mappingFields, request);

    // Assert
    assertEquals("Code", actualBuildRequestCriteriasResult.getCode());
    assertEquals(
        "Criteria Order By Field", actualBuildRequestCriteriasResult.getCriteriaOrderByField());
    assertEquals("Name", actualBuildRequestCriteriasResult.getName());
    assertEquals("Search", actualBuildRequestCriteriasResult.getSearch());
    assertEquals("Store Code", actualBuildRequestCriteriasResult.getStoreCode());
    assertEquals("User", actualBuildRequestCriteriasResult.getUser());
    assertEquals("en", actualBuildRequestCriteriasResult.getLanguage());
    assertEquals(1, actualBuildRequestCriteriasResult.getStartIndex());
    assertEquals(1, actualBuildRequestCriteriasResult.getStartPage());
    assertEquals(3, actualBuildRequestCriteriasResult.getMaxCount());
    assertEquals(3, actualBuildRequestCriteriasResult.getPageSize());
    assertEquals(CriteriaOrderBy.ASC, actualBuildRequestCriteriasResult.getOrderBy());
    assertTrue(actualBuildRequestCriteriasResult.isLegacyPagination());
    assertTrue(actualBuildRequestCriteriasResult.getStoreIds().isEmpty());
  }

  /**
   * Test {@link ServiceRequestCriteriaBuilderUtils#buildRequestCriterias(Criteria, Map,
   * HttpServletRequest)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then throw {@link RestApiException}.
   * </ul>
   *
   * <p>Method under test: {@link ServiceRequestCriteriaBuilderUtils#buildRequestCriterias(Criteria,
   * Map, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Criteria ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(Criteria, Map, HttpServletRequest)"
  })
  public void testBuildRequestCriterias_whenNull_thenThrowRestApiException()
      throws RestApiException {
    // Arrange
    HashMap<String, String> mappingFields = new HashMap<>();

    // Act and Assert
    assertThrows(
        RestApiException.class,
        () ->
            ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(
                null, mappingFields, new MockHttpServletRequest()));
  }

  /**
   * Test {@link ServiceRequestCriteriaBuilderUtils#buildRequest(Map, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given empty string.
   * </ul>
   *
   * <p>Method under test: {@link ServiceRequestCriteriaBuilderUtils#buildRequest(Map,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Criteria ServiceRequestCriteriaBuilderUtils.buildRequest(Map, HttpServletRequest)"
  })
  public void testBuildRequest_givenEmptyString() {
    // Arrange
    HashMap<String, String> mappingFields = new HashMap<>();

    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("order[0][column]", "");
    request.addParameter("search[value]", "Request");
    request.addParameter("order[0][dir]", "Request");
    request.addParameter("storeName", "Request");
    request.addParameter("retailers", "Request");
    request.addParameter("stores", "Request");

    // Act
    Criteria actualBuildRequestResult =
        ServiceRequestCriteriaBuilderUtils.buildRequest(mappingFields, request);

    // Assert
    assertTrue(actualBuildRequestResult instanceof MerchantStoreCriteria);
    assertEquals("Request", actualBuildRequestResult.getName());
    assertEquals("Request", actualBuildRequestResult.getSearch());
    assertNull(actualBuildRequestResult.getCode());
    assertNull(actualBuildRequestResult.getCriteriaOrderByField());
    assertNull(actualBuildRequestResult.getLanguage());
    assertNull(actualBuildRequestResult.getStoreCode());
    assertNull(actualBuildRequestResult.getUser());
    assertNull(actualBuildRequestResult.getStoreIds());
    assertEquals(0, actualBuildRequestResult.getMaxCount());
    assertEquals(0, actualBuildRequestResult.getStartIndex());
    assertEquals(0, actualBuildRequestResult.getStartPage());
    assertEquals(10, actualBuildRequestResult.getPageSize());
    assertEquals(CriteriaOrderBy.DESC, actualBuildRequestResult.getOrderBy());
    assertFalse(((MerchantStoreCriteria) actualBuildRequestResult).isRetailers());
    assertFalse(((MerchantStoreCriteria) actualBuildRequestResult).isStores());
    assertTrue(actualBuildRequestResult.isLegacyPagination());
  }

  /**
   * Test {@link ServiceRequestCriteriaBuilderUtils#buildRequest(Map, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given space.
   * </ul>
   *
   * <p>Method under test: {@link ServiceRequestCriteriaBuilderUtils#buildRequest(Map,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Criteria ServiceRequestCriteriaBuilderUtils.buildRequest(Map, HttpServletRequest)"
  })
  public void testBuildRequest_givenSpace() {
    // Arrange
    HashMap<String, String> mappingFields = new HashMap<>();

    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("order[0][column]", " ");
    request.addParameter("search[value]", "Request");
    request.addParameter("order[0][dir]", "Request");
    request.addParameter("storeName", "Request");
    request.addParameter("retailers", "Request");
    request.addParameter("stores", "Request");

    // Act
    Criteria actualBuildRequestResult =
        ServiceRequestCriteriaBuilderUtils.buildRequest(mappingFields, request);

    // Assert
    assertTrue(actualBuildRequestResult instanceof MerchantStoreCriteria);
    assertEquals("Request", actualBuildRequestResult.getName());
    assertEquals("Request", actualBuildRequestResult.getSearch());
    assertNull(actualBuildRequestResult.getCode());
    assertNull(actualBuildRequestResult.getCriteriaOrderByField());
    assertNull(actualBuildRequestResult.getLanguage());
    assertNull(actualBuildRequestResult.getStoreCode());
    assertNull(actualBuildRequestResult.getUser());
    assertNull(actualBuildRequestResult.getStoreIds());
    assertEquals(0, actualBuildRequestResult.getMaxCount());
    assertEquals(0, actualBuildRequestResult.getStartIndex());
    assertEquals(0, actualBuildRequestResult.getStartPage());
    assertEquals(10, actualBuildRequestResult.getPageSize());
    assertEquals(CriteriaOrderBy.DESC, actualBuildRequestResult.getOrderBy());
    assertFalse(((MerchantStoreCriteria) actualBuildRequestResult).isRetailers());
    assertFalse(((MerchantStoreCriteria) actualBuildRequestResult).isStores());
    assertTrue(actualBuildRequestResult.isLegacyPagination());
  }

  /**
   * Test {@link ServiceRequestCriteriaBuilderUtils#buildRequest(Map, HttpServletRequest)}.
   *
   * <ul>
   *   <li>When {@link MockHttpServletRequest#MockHttpServletRequest()}.
   *   <li>Then return Name is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ServiceRequestCriteriaBuilderUtils#buildRequest(Map,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Criteria ServiceRequestCriteriaBuilderUtils.buildRequest(Map, HttpServletRequest)"
  })
  public void testBuildRequest_whenMockHttpServletRequest_thenReturnNameIsNull() {
    // Arrange
    HashMap<String, String> mappingFields = new HashMap<>();

    // Act
    Criteria actualBuildRequestResult =
        ServiceRequestCriteriaBuilderUtils.buildRequest(
            mappingFields, new MockHttpServletRequest());

    // Assert
    assertTrue(actualBuildRequestResult instanceof MerchantStoreCriteria);
    assertNull(actualBuildRequestResult.getCode());
    assertNull(actualBuildRequestResult.getCriteriaOrderByField());
    assertNull(actualBuildRequestResult.getLanguage());
    assertNull(actualBuildRequestResult.getName());
    assertNull(actualBuildRequestResult.getSearch());
    assertNull(actualBuildRequestResult.getStoreCode());
    assertNull(actualBuildRequestResult.getUser());
    assertNull(actualBuildRequestResult.getStoreIds());
    assertEquals(0, actualBuildRequestResult.getMaxCount());
    assertEquals(0, actualBuildRequestResult.getStartIndex());
    assertEquals(0, actualBuildRequestResult.getStartPage());
    assertEquals(10, actualBuildRequestResult.getPageSize());
    assertEquals(CriteriaOrderBy.DESC, actualBuildRequestResult.getOrderBy());
    assertFalse(((MerchantStoreCriteria) actualBuildRequestResult).isRetailers());
    assertFalse(((MerchantStoreCriteria) actualBuildRequestResult).isStores());
    assertTrue(actualBuildRequestResult.isLegacyPagination());
  }
}
