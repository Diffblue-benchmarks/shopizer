package com.salesmanager.core.business.repositories.merchant;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.anyBoolean;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.model.common.CriteriaOrderBy;
import com.salesmanager.core.model.common.GenericEntityList;
import com.salesmanager.core.model.merchant.MerchantStoreCriteria;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.NoResultException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class MerchantRepositoryImplDiffblueTest {
  /**
   * Test {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}.
   *
   * <ul>
   *   <li>Given {@link RuntimeException#RuntimeException()}.
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "GenericEntityList MerchantRepositoryImpl.listByCriteria(MerchantStoreCriteria)"
  })
  public void testListByCriteria_givenRuntimeException_thenThrowServiceException()
      throws ServiceException {
    // Arrange
    MerchantRepositoryImpl merchantRepositoryImpl = new MerchantRepositoryImpl();
    MerchantStoreCriteria criteria = mock(MerchantStoreCriteria.class);
    when(criteria.getOrderBy()).thenThrow(new RuntimeException());
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getCriteriaOrderByField()).thenReturn("Criteria Order By Field");
    when(criteria.getName()).thenReturn("Name");
    doNothing().when(criteria).setCode(Mockito.<String>any());
    doNothing().when(criteria).setCriteriaOrderByField(Mockito.<String>any());
    doNothing().when(criteria).setLanguage(Mockito.<String>any());
    doNothing().when(criteria).setLegacyPagination(anyBoolean());
    doNothing().when(criteria).setMaxCount(anyInt());
    doNothing().when(criteria).setName(Mockito.<String>any());
    doNothing().when(criteria).setOrderBy(Mockito.<CriteriaOrderBy>any());
    doNothing().when(criteria).setPageSize(anyInt());
    doNothing().when(criteria).setSearch(Mockito.<String>any());
    doNothing().when(criteria).setStartIndex(anyInt());
    doNothing().when(criteria).setStartPage(anyInt());
    doNothing().when(criteria).setStoreCode(Mockito.<String>any());
    doNothing().when(criteria).setStoreIds(Mockito.<List<Integer>>any());
    doNothing().when(criteria).setUser(Mockito.<String>any());
    doNothing().when(criteria).setRetailers(anyBoolean());
    doNothing().when(criteria).setStores(anyBoolean());
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setRetailers(true);
    criteria.setSearch("Search");
    criteria.setStartIndex(1);
    criteria.setStartPage(1);
    criteria.setStoreCode("Store Code");
    criteria.setStoreIds(new ArrayList<>());
    criteria.setStores(true);
    criteria.setUser("User");

    // Act and Assert
    assertThrows(ServiceException.class, () -> merchantRepositoryImpl.listByCriteria(criteria));
    verify(criteria, atLeast(1)).getCode();
    verify(criteria, atLeast(1)).getCriteriaOrderByField();
    verify(criteria).getName();
    verify(criteria).getOrderBy();
    verify(criteria).setCode("Code");
    verify(criteria).setCriteriaOrderByField("Criteria Order By Field");
    verify(criteria).setLanguage("en");
    verify(criteria).setLegacyPagination(true);
    verify(criteria).setMaxCount(3);
    verify(criteria).setName("Name");
    verify(criteria).setOrderBy(CriteriaOrderBy.ASC);
    verify(criteria).setPageSize(3);
    verify(criteria).setSearch("Search");
    verify(criteria).setStartIndex(1);
    verify(criteria).setStartPage(1);
    verify(criteria).setStoreCode("Store Code");
    verify(criteria).setStoreIds(isA(List.class));
    verify(criteria).setUser("User");
    verify(criteria).setRetailers(true);
    verify(criteria).setStores(true);
  }

  /**
   * Test {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}.
   *
   * <ul>
   *   <li>Given {@code where lower(m.code) like:code}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "GenericEntityList MerchantRepositoryImpl.listByCriteria(MerchantStoreCriteria)"
  })
  public void testListByCriteria_givenWhereLowerMCodeLikeCode() throws ServiceException {
    // Arrange
    MerchantRepositoryImpl merchantRepositoryImpl = new MerchantRepositoryImpl();
    MerchantStoreCriteria criteria = mock(MerchantStoreCriteria.class);
    when(criteria.getOrderBy()).thenThrow(new NoResultException("An error occurred"));
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getCriteriaOrderByField()).thenReturn("  where lower(m.code) like:code");
    when(criteria.getName()).thenReturn("Name");
    doNothing().when(criteria).setCode(Mockito.<String>any());
    doNothing().when(criteria).setCriteriaOrderByField(Mockito.<String>any());
    doNothing().when(criteria).setLanguage(Mockito.<String>any());
    doNothing().when(criteria).setLegacyPagination(anyBoolean());
    doNothing().when(criteria).setMaxCount(anyInt());
    doNothing().when(criteria).setName(Mockito.<String>any());
    doNothing().when(criteria).setOrderBy(Mockito.<CriteriaOrderBy>any());
    doNothing().when(criteria).setPageSize(anyInt());
    doNothing().when(criteria).setSearch(Mockito.<String>any());
    doNothing().when(criteria).setStartIndex(anyInt());
    doNothing().when(criteria).setStartPage(anyInt());
    doNothing().when(criteria).setStoreCode(Mockito.<String>any());
    doNothing().when(criteria).setStoreIds(Mockito.<List<Integer>>any());
    doNothing().when(criteria).setUser(Mockito.<String>any());
    doNothing().when(criteria).setRetailers(anyBoolean());
    doNothing().when(criteria).setStores(anyBoolean());
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setRetailers(true);
    criteria.setSearch("Search");
    criteria.setStartIndex(1);
    criteria.setStartPage(1);
    criteria.setStoreCode("Store Code");
    criteria.setStoreIds(new ArrayList<>());
    criteria.setStores(true);
    criteria.setUser("User");

    // Act
    GenericEntityList actualListByCriteriaResult = merchantRepositoryImpl.listByCriteria(criteria);

    // Assert
    verify(criteria, atLeast(1)).getCode();
    verify(criteria, atLeast(1)).getCriteriaOrderByField();
    verify(criteria).getName();
    verify(criteria).getOrderBy();
    verify(criteria).setCode("Code");
    verify(criteria).setCriteriaOrderByField("Criteria Order By Field");
    verify(criteria).setLanguage("en");
    verify(criteria).setLegacyPagination(true);
    verify(criteria).setMaxCount(3);
    verify(criteria).setName("Name");
    verify(criteria).setOrderBy(CriteriaOrderBy.ASC);
    verify(criteria).setPageSize(3);
    verify(criteria).setSearch("Search");
    verify(criteria).setStartIndex(1);
    verify(criteria).setStartPage(1);
    verify(criteria).setStoreCode("Store Code");
    verify(criteria).setStoreIds(isA(List.class));
    verify(criteria).setUser("User");
    verify(criteria).setRetailers(true);
    verify(criteria).setStores(true);
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "GenericEntityList MerchantRepositoryImpl.listByCriteria(MerchantStoreCriteria)"
  })
  public void testListByCriteria_thenReturnNull() throws ServiceException {
    // Arrange
    MerchantRepositoryImpl merchantRepositoryImpl = new MerchantRepositoryImpl();
    MerchantStoreCriteria criteria = mock(MerchantStoreCriteria.class);
    when(criteria.getOrderBy()).thenThrow(new NoResultException("An error occurred"));
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getCriteriaOrderByField()).thenReturn("Criteria Order By Field");
    when(criteria.getName()).thenReturn("Name");
    doNothing().when(criteria).setCode(Mockito.<String>any());
    doNothing().when(criteria).setCriteriaOrderByField(Mockito.<String>any());
    doNothing().when(criteria).setLanguage(Mockito.<String>any());
    doNothing().when(criteria).setLegacyPagination(anyBoolean());
    doNothing().when(criteria).setMaxCount(anyInt());
    doNothing().when(criteria).setName(Mockito.<String>any());
    doNothing().when(criteria).setOrderBy(Mockito.<CriteriaOrderBy>any());
    doNothing().when(criteria).setPageSize(anyInt());
    doNothing().when(criteria).setSearch(Mockito.<String>any());
    doNothing().when(criteria).setStartIndex(anyInt());
    doNothing().when(criteria).setStartPage(anyInt());
    doNothing().when(criteria).setStoreCode(Mockito.<String>any());
    doNothing().when(criteria).setStoreIds(Mockito.<List<Integer>>any());
    doNothing().when(criteria).setUser(Mockito.<String>any());
    doNothing().when(criteria).setRetailers(anyBoolean());
    doNothing().when(criteria).setStores(anyBoolean());
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setRetailers(true);
    criteria.setSearch("Search");
    criteria.setStartIndex(1);
    criteria.setStartPage(1);
    criteria.setStoreCode("Store Code");
    criteria.setStoreIds(new ArrayList<>());
    criteria.setStores(true);
    criteria.setUser("User");

    // Act
    GenericEntityList actualListByCriteriaResult = merchantRepositoryImpl.listByCriteria(criteria);

    // Assert
    verify(criteria, atLeast(1)).getCode();
    verify(criteria, atLeast(1)).getCriteriaOrderByField();
    verify(criteria).getName();
    verify(criteria).getOrderBy();
    verify(criteria).setCode("Code");
    verify(criteria).setCriteriaOrderByField("Criteria Order By Field");
    verify(criteria).setLanguage("en");
    verify(criteria).setLegacyPagination(true);
    verify(criteria).setMaxCount(3);
    verify(criteria).setName("Name");
    verify(criteria).setOrderBy(CriteriaOrderBy.ASC);
    verify(criteria).setPageSize(3);
    verify(criteria).setSearch("Search");
    verify(criteria).setStartIndex(1);
    verify(criteria).setStartPage(1);
    verify(criteria).setStoreCode("Store Code");
    verify(criteria).setStoreIds(isA(List.class));
    verify(criteria).setUser("User");
    verify(criteria).setRetailers(true);
    verify(criteria).setStores(true);
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}.
   *
   * <ul>
   *   <li>When {@link MerchantStoreCriteria} {@link MerchantStoreCriteria#getCode()} return {@code
   *       null}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "GenericEntityList MerchantRepositoryImpl.listByCriteria(MerchantStoreCriteria)"
  })
  public void testListByCriteria_whenMerchantStoreCriteriaGetCodeReturnNull_thenReturnNull()
      throws ServiceException {
    // Arrange
    MerchantRepositoryImpl merchantRepositoryImpl = new MerchantRepositoryImpl();
    MerchantStoreCriteria criteria = mock(MerchantStoreCriteria.class);
    when(criteria.getOrderBy()).thenThrow(new NoResultException("An error occurred"));
    when(criteria.getCode()).thenReturn(null);
    when(criteria.getCriteriaOrderByField()).thenReturn("Criteria Order By Field");
    when(criteria.getName()).thenReturn("Name");
    doNothing().when(criteria).setCode(Mockito.<String>any());
    doNothing().when(criteria).setCriteriaOrderByField(Mockito.<String>any());
    doNothing().when(criteria).setLanguage(Mockito.<String>any());
    doNothing().when(criteria).setLegacyPagination(anyBoolean());
    doNothing().when(criteria).setMaxCount(anyInt());
    doNothing().when(criteria).setName(Mockito.<String>any());
    doNothing().when(criteria).setOrderBy(Mockito.<CriteriaOrderBy>any());
    doNothing().when(criteria).setPageSize(anyInt());
    doNothing().when(criteria).setSearch(Mockito.<String>any());
    doNothing().when(criteria).setStartIndex(anyInt());
    doNothing().when(criteria).setStartPage(anyInt());
    doNothing().when(criteria).setStoreCode(Mockito.<String>any());
    doNothing().when(criteria).setStoreIds(Mockito.<List<Integer>>any());
    doNothing().when(criteria).setUser(Mockito.<String>any());
    doNothing().when(criteria).setRetailers(anyBoolean());
    doNothing().when(criteria).setStores(anyBoolean());
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setRetailers(true);
    criteria.setSearch("Search");
    criteria.setStartIndex(1);
    criteria.setStartPage(1);
    criteria.setStoreCode("Store Code");
    criteria.setStoreIds(new ArrayList<>());
    criteria.setStores(true);
    criteria.setUser("User");

    // Act
    GenericEntityList actualListByCriteriaResult = merchantRepositoryImpl.listByCriteria(criteria);

    // Assert
    verify(criteria, atLeast(1)).getCode();
    verify(criteria, atLeast(1)).getCriteriaOrderByField();
    verify(criteria).getName();
    verify(criteria).getOrderBy();
    verify(criteria).setCode("Code");
    verify(criteria).setCriteriaOrderByField("Criteria Order By Field");
    verify(criteria).setLanguage("en");
    verify(criteria).setLegacyPagination(true);
    verify(criteria).setMaxCount(3);
    verify(criteria).setName("Name");
    verify(criteria).setOrderBy(CriteriaOrderBy.ASC);
    verify(criteria).setPageSize(3);
    verify(criteria).setSearch("Search");
    verify(criteria).setStartIndex(1);
    verify(criteria).setStartPage(1);
    verify(criteria).setStoreCode("Store Code");
    verify(criteria).setStoreIds(isA(List.class));
    verify(criteria).setUser("User");
    verify(criteria).setRetailers(true);
    verify(criteria).setStores(true);
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}.
   *
   * <ul>
   *   <li>When {@link MerchantStoreCriteria} {@link MerchantStoreCriteria#getName()} return {@code
   *       null}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "GenericEntityList MerchantRepositoryImpl.listByCriteria(MerchantStoreCriteria)"
  })
  public void testListByCriteria_whenMerchantStoreCriteriaGetNameReturnNull_thenReturnNull()
      throws ServiceException {
    // Arrange
    MerchantRepositoryImpl merchantRepositoryImpl = new MerchantRepositoryImpl();
    MerchantStoreCriteria criteria = mock(MerchantStoreCriteria.class);
    when(criteria.getOrderBy()).thenThrow(new NoResultException("An error occurred"));
    when(criteria.getCode()).thenReturn("Code");
    when(criteria.getCriteriaOrderByField()).thenReturn("Criteria Order By Field");
    when(criteria.getName()).thenReturn(null);
    doNothing().when(criteria).setCode(Mockito.<String>any());
    doNothing().when(criteria).setCriteriaOrderByField(Mockito.<String>any());
    doNothing().when(criteria).setLanguage(Mockito.<String>any());
    doNothing().when(criteria).setLegacyPagination(anyBoolean());
    doNothing().when(criteria).setMaxCount(anyInt());
    doNothing().when(criteria).setName(Mockito.<String>any());
    doNothing().when(criteria).setOrderBy(Mockito.<CriteriaOrderBy>any());
    doNothing().when(criteria).setPageSize(anyInt());
    doNothing().when(criteria).setSearch(Mockito.<String>any());
    doNothing().when(criteria).setStartIndex(anyInt());
    doNothing().when(criteria).setStartPage(anyInt());
    doNothing().when(criteria).setStoreCode(Mockito.<String>any());
    doNothing().when(criteria).setStoreIds(Mockito.<List<Integer>>any());
    doNothing().when(criteria).setUser(Mockito.<String>any());
    doNothing().when(criteria).setRetailers(anyBoolean());
    doNothing().when(criteria).setStores(anyBoolean());
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setRetailers(true);
    criteria.setSearch("Search");
    criteria.setStartIndex(1);
    criteria.setStartPage(1);
    criteria.setStoreCode("Store Code");
    criteria.setStoreIds(new ArrayList<>());
    criteria.setStores(true);
    criteria.setUser("User");

    // Act
    GenericEntityList actualListByCriteriaResult = merchantRepositoryImpl.listByCriteria(criteria);

    // Assert
    verify(criteria).getCode();
    verify(criteria, atLeast(1)).getCriteriaOrderByField();
    verify(criteria).getName();
    verify(criteria).getOrderBy();
    verify(criteria).setCode("Code");
    verify(criteria).setCriteriaOrderByField("Criteria Order By Field");
    verify(criteria).setLanguage("en");
    verify(criteria).setLegacyPagination(true);
    verify(criteria).setMaxCount(3);
    verify(criteria).setName("Name");
    verify(criteria).setOrderBy(CriteriaOrderBy.ASC);
    verify(criteria).setPageSize(3);
    verify(criteria).setSearch("Search");
    verify(criteria).setStartIndex(1);
    verify(criteria).setStartPage(1);
    verify(criteria).setStoreCode("Store Code");
    verify(criteria).setStoreIds(isA(List.class));
    verify(criteria).setUser("User");
    verify(criteria).setRetailers(true);
    verify(criteria).setStores(true);
    assertNull(actualListByCriteriaResult);
  }
}
