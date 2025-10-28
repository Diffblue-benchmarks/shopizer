package com.salesmanager.core.business.repositories.user;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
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
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class UserRepositoryImplDiffblueTest {
  @Mock private EntityManager entityManager;

  @InjectMocks private UserRepositoryImpl userRepositoryImpl;

  /**
   * Test {@link UserRepositoryImpl#listByCriteria(Criteria)}.
   *
   * <ul>
   *   <li>Given {@code Criteria Order By Field}.
   * </ul>
   *
   * <p>Method under test: {@link UserRepositoryImpl#listByCriteria(Criteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"GenericEntityList UserRepositoryImpl.listByCriteria(Criteria)"})
  public void testListByCriteria_givenCriteriaOrderByField() throws ServiceException {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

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

    // Act
    GenericEntityList<User> actualListByCriteriaResult =
        userRepositoryImpl.listByCriteria(criteria);

    // Assert
    verify(entityManager)
        .createQuery(
            "select count(distinct u) from User as u join u.merchantStore um where um.code=:storeCode");
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link UserRepositoryImpl#listByCriteria(Criteria)}.
   *
   * <ul>
   *   <li>Given empty string.
   *   <li>When {@link Criteria} (default constructor) StoreCode is empty string.
   * </ul>
   *
   * <p>Method under test: {@link UserRepositoryImpl#listByCriteria(Criteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"GenericEntityList UserRepositoryImpl.listByCriteria(Criteria)"})
  public void testListByCriteria_givenEmptyString_whenCriteriaStoreCodeIsEmptyString()
      throws ServiceException {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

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
    criteria.setStoreCode("");
    criteria.setStoreIds(new ArrayList<>());
    criteria.setUser("User");

    // Act
    GenericEntityList<User> actualListByCriteriaResult =
        userRepositoryImpl.listByCriteria(criteria);

    // Assert
    verify(entityManager)
        .createQuery("select count(distinct u) from User as u join u.merchantStore um");
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link UserRepositoryImpl#listByCriteria(Criteria)}.
   *
   * <ul>
   *   <li>Given {@code null}.
   *   <li>When {@link Criteria} (default constructor) CriteriaOrderByField is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link UserRepositoryImpl#listByCriteria(Criteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"GenericEntityList UserRepositoryImpl.listByCriteria(Criteria)"})
  public void testListByCriteria_givenNull_whenCriteriaCriteriaOrderByFieldIsNull()
      throws ServiceException {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    Criteria criteria = new Criteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField(null);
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
    verify(entityManager)
        .createQuery(
            "select count(distinct u) from User as u join u.merchantStore um where um.code=:storeCode");
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link UserRepositoryImpl#listByCriteria(Criteria)}.
   *
   * <ul>
   *   <li>Given space.
   *   <li>When {@link Criteria} (default constructor) StoreCode is space.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link UserRepositoryImpl#listByCriteria(Criteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"GenericEntityList UserRepositoryImpl.listByCriteria(Criteria)"})
  public void testListByCriteria_givenSpace_whenCriteriaStoreCodeIsSpace_thenReturnNull()
      throws ServiceException {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    Criteria criteria = new Criteria();
    criteria.setCode("Code");
    criteria.setLanguage("en");
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setStartIndex(1);
    criteria.setStoreIds(new ArrayList<>());
    criteria.setUser("User");
    criteria.setStoreCode(" ");
    criteria.setCriteriaOrderByField(" ");
    criteria.setSearch(" ");
    criteria.setLegacyPagination(false);
    criteria.setMaxCount(0);
    criteria.setStartPage(0);

    // Act
    GenericEntityList<User> actualListByCriteriaResult =
        userRepositoryImpl.listByCriteria(criteria);

    // Assert
    verify(entityManager)
        .createQuery("select count(distinct u) from User as u join u.merchantStore um");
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
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    Criteria criteria = new Criteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("  where um.code=:storeCode");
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
    verify(entityManager)
        .createQuery(
            "select count(distinct u) from User as u join u.merchantStore um where um.code=:storeCode");
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link UserRepositoryImpl#listByCriteria(Criteria)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link UserRepositoryImpl#listByCriteria(Criteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"GenericEntityList UserRepositoryImpl.listByCriteria(Criteria)"})
  public void testListByCriteria_thenThrowServiceException() throws ServiceException {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new RuntimeException());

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

    // Act and Assert
    assertThrows(ServiceException.class, () -> userRepositoryImpl.listByCriteria(criteria));
    verify(entityManager)
        .createQuery(
            "select count(distinct u) from User as u join u.merchantStore um where um.code=:storeCode");
  }

  /**
   * Test {@link UserRepositoryImpl#listByCriteria(Criteria)}.
   *
   * <ul>
   *   <li>When {@link Criteria} (default constructor) CriteriaOrderByField is empty string.
   * </ul>
   *
   * <p>Method under test: {@link UserRepositoryImpl#listByCriteria(Criteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"GenericEntityList UserRepositoryImpl.listByCriteria(Criteria)"})
  public void testListByCriteria_whenCriteriaCriteriaOrderByFieldIsEmptyString()
      throws ServiceException {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    Criteria criteria = new Criteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("");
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
    verify(entityManager)
        .createQuery(
            "select count(distinct u) from User as u join u.merchantStore um where um.code=:storeCode");
    assertNull(actualListByCriteriaResult);
  }
}
