package com.salesmanager.core.business.repositories.user;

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
import com.salesmanager.core.model.common.Criteria;
import com.salesmanager.core.model.common.CriteriaOrderBy;
import com.salesmanager.core.model.common.GenericEntityList;
import com.salesmanager.core.model.user.User;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.NoResultException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class UserRepositoryImplDiffblueTest {
  /**
   * Test {@link UserRepositoryImpl#listByCriteria(Criteria)}.
   *
   * <ul>
   *   <li>Given empty string.
   *   <li>When {@link Criteria} {@link Criteria#getStoreCode()} return empty string.
   * </ul>
   *
   * <p>Method under test: {@link UserRepositoryImpl#listByCriteria(Criteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"GenericEntityList UserRepositoryImpl.listByCriteria(Criteria)"})
  public void testListByCriteria_givenEmptyString_whenCriteriaGetStoreCodeReturnEmptyString()
      throws ServiceException {
    // Arrange
    UserRepositoryImpl userRepositoryImpl = new UserRepositoryImpl();
    Criteria criteria = mock(Criteria.class);
    when(criteria.getOrderBy()).thenThrow(new NoResultException("An error occurred"));
    when(criteria.getCriteriaOrderByField()).thenReturn("Criteria Order By Field");
    when(criteria.getStoreCode()).thenReturn("");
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

    // Act
    GenericEntityList<User> actualListByCriteriaResult =
        userRepositoryImpl.listByCriteria(criteria);

    // Assert
    verify(criteria, atLeast(1)).getCriteriaOrderByField();
    verify(criteria).getOrderBy();
    verify(criteria).getStoreCode();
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
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link UserRepositoryImpl#listByCriteria(Criteria)}.
   *
   * <ul>
   *   <li>Given {@link RuntimeException#RuntimeException()}.
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link UserRepositoryImpl#listByCriteria(Criteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"GenericEntityList UserRepositoryImpl.listByCriteria(Criteria)"})
  public void testListByCriteria_givenRuntimeException_thenThrowServiceException()
      throws ServiceException {
    // Arrange
    UserRepositoryImpl userRepositoryImpl = new UserRepositoryImpl();
    Criteria criteria = mock(Criteria.class);
    when(criteria.getOrderBy()).thenThrow(new RuntimeException());
    when(criteria.getCriteriaOrderByField()).thenReturn("Criteria Order By Field");
    when(criteria.getStoreCode()).thenReturn("Store Code");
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

    // Act and Assert
    assertThrows(ServiceException.class, () -> userRepositoryImpl.listByCriteria(criteria));
    verify(criteria, atLeast(1)).getCriteriaOrderByField();
    verify(criteria).getOrderBy();
    verify(criteria).getStoreCode();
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
  }

  /**
   * Test {@link UserRepositoryImpl#listByCriteria(Criteria)}.
   *
   * <ul>
   *   <li>Given space.
   *   <li>When {@link Criteria} {@link Criteria#getStoreCode()} return space.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link UserRepositoryImpl#listByCriteria(Criteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"GenericEntityList UserRepositoryImpl.listByCriteria(Criteria)"})
  public void testListByCriteria_givenSpace_whenCriteriaGetStoreCodeReturnSpace_thenReturnNull()
      throws ServiceException {
    // Arrange
    UserRepositoryImpl userRepositoryImpl = new UserRepositoryImpl();
    Criteria criteria = mock(Criteria.class);
    when(criteria.getOrderBy()).thenThrow(new NoResultException("An error occurred"));
    when(criteria.getCriteriaOrderByField()).thenReturn("Criteria Order By Field");
    when(criteria.getStoreCode()).thenReturn(" ");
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

    // Act
    GenericEntityList<User> actualListByCriteriaResult =
        userRepositoryImpl.listByCriteria(criteria);

    // Assert
    verify(criteria, atLeast(1)).getCriteriaOrderByField();
    verify(criteria).getOrderBy();
    verify(criteria).getStoreCode();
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
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link UserRepositoryImpl#listByCriteria(Criteria)}.
   *
   * <ul>
   *   <li>Given {@code where um.code=:storeCode}.
   * </ul>
   *
   * <p>Method under test: {@link UserRepositoryImpl#listByCriteria(Criteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"GenericEntityList UserRepositoryImpl.listByCriteria(Criteria)"})
  public void testListByCriteria_givenWhereUmCodeStoreCode() throws ServiceException {
    // Arrange
    UserRepositoryImpl userRepositoryImpl = new UserRepositoryImpl();
    Criteria criteria = mock(Criteria.class);
    when(criteria.getOrderBy()).thenThrow(new NoResultException("An error occurred"));
    when(criteria.getCriteriaOrderByField()).thenReturn("  where um.code=:storeCode");
    when(criteria.getStoreCode()).thenReturn("Store Code");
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

    // Act
    GenericEntityList<User> actualListByCriteriaResult =
        userRepositoryImpl.listByCriteria(criteria);

    // Assert
    verify(criteria, atLeast(1)).getCriteriaOrderByField();
    verify(criteria).getOrderBy();
    verify(criteria).getStoreCode();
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
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link UserRepositoryImpl#listByCriteria(Criteria)}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link UserRepositoryImpl#listByCriteria(Criteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"GenericEntityList UserRepositoryImpl.listByCriteria(Criteria)"})
  public void testListByCriteria_thenReturnNull() throws ServiceException {
    // Arrange
    UserRepositoryImpl userRepositoryImpl = new UserRepositoryImpl();
    Criteria criteria = mock(Criteria.class);
    when(criteria.getOrderBy()).thenThrow(new NoResultException("An error occurred"));
    when(criteria.getCriteriaOrderByField()).thenReturn("Criteria Order By Field");
    when(criteria.getStoreCode()).thenReturn("Store Code");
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

    // Act
    GenericEntityList<User> actualListByCriteriaResult =
        userRepositoryImpl.listByCriteria(criteria);

    // Assert
    verify(criteria, atLeast(1)).getCriteriaOrderByField();
    verify(criteria).getOrderBy();
    verify(criteria).getStoreCode();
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
    assertNull(actualListByCriteriaResult);
  }
}
