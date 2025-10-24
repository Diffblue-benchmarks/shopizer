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
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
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
   *   <li>Given {@code 42}.
   *   <li>When {@link HashMap#HashMap()} {@code 42} is {@code 42}.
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
  public void testBuildRequestCriterias_given42_whenHashMap42Is42_thenReturnCode()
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
    mappingFields.put("42", "42");
    mappingFields.put("foo", "foo");

    // Act
    Criteria actualBuildRequestCriteriasResult =
        ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(
            criteria,
            mappingFields,
            new XssHttpServletRequestWrapper(new MockHttpServletRequest()));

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
            criteria,
            mappingFields,
            new XssHttpServletRequestWrapper(new MockHttpServletRequest()));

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
   *   <li>Given {@code foo}.
   *   <li>When {@link HashMap#HashMap()} {@code foo} is {@code foo}.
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
  public void testBuildRequestCriterias_givenFoo_whenHashMapFooIsFoo_thenReturnCode()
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
    mappingFields.put("foo", "foo");

    // Act
    Criteria actualBuildRequestCriteriasResult =
        ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(
            criteria,
            mappingFields,
            new XssHttpServletRequestWrapper(new MockHttpServletRequest()));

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
   *   <li>When {@link HashMap#HashMap()} {@code null} is {@code foo}.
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
  public void testBuildRequestCriterias_givenNull_whenHashMapNullIsFoo_thenReturnCode()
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
    mappingFields.put(null, "foo");

    // Act
    Criteria actualBuildRequestCriteriasResult =
        ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(
            criteria,
            mappingFields,
            new XssHttpServletRequestWrapper(new MockHttpServletRequest()));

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
  public void testBuildRequestCriterias_givenValue() throws RestApiException {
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
    mappingFields.put("42", "42");
    mappingFields.put("foo", "foo");

    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("42", "Value");

    // Act
    Criteria actualBuildRequestCriteriasResult =
        ServiceRequestCriteriaBuilderUtils.buildRequestCriterias(
            criteria, mappingFields, new XssHttpServletRequestWrapper(request));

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
                null,
                mappingFields,
                new XssHttpServletRequestWrapper(new MockHttpServletRequest())));
  }

  /**
   * Test {@link ServiceRequestCriteriaBuilderUtils#buildRequest(Map, HttpServletRequest)}.
   *
   * <ul>
   *   <li>When {@link HashMap#HashMap()}.
   *   <li>Then return {@link MerchantStoreCriteria}.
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
  public void testBuildRequest_whenHashMap_thenReturnMerchantStoreCriteria() {
    // Arrange
    HashMap<String, String> mappingFields = new HashMap<>();

    // Act
    Criteria actualBuildRequestResult =
        ServiceRequestCriteriaBuilderUtils.buildRequest(
            mappingFields, new XssHttpServletRequestWrapper(new MockHttpServletRequest()));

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

  /**
   * Test {@link ServiceRequestCriteriaBuilderUtils#buildRequest(Map, HttpServletRequest)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@link MerchantStoreCriteria}.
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
  public void testBuildRequest_whenNull_thenReturnMerchantStoreCriteria() {
    // Arrange and Act
    Criteria actualBuildRequestResult =
        ServiceRequestCriteriaBuilderUtils.buildRequest(
            null, new XssHttpServletRequestWrapper(new MockHttpServletRequest()));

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
