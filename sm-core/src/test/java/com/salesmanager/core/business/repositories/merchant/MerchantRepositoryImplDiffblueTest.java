package com.salesmanager.core.business.repositories.merchant;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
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
public class MerchantRepositoryImplDiffblueTest {
  @Mock private EntityManager entityManager;

  @InjectMocks private MerchantRepositoryImpl merchantRepositoryImpl;

  /**
   * Test {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}.
   *
   * <ul>
   *   <li>Given {@code Criteria Order By Field}.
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
  public void testListByCriteria_givenCriteriaOrderByField() throws ServiceException {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    MerchantStoreCriteria criteria = new MerchantStoreCriteria();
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
    verify(entityManager)
        .createQuery(
            "select count(distinct m) from MerchantStore m where lower(m.code) like:code or  lower(m.storename) like:name");
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}.
   *
   * <ul>
   *   <li>Given empty string.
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
  public void testListByCriteria_givenEmptyString() throws ServiceException {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    MerchantStoreCriteria criteria = new MerchantStoreCriteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("");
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
    verify(entityManager)
        .createQuery(
            "select count(distinct m) from MerchantStore m where lower(m.code) like:code or  lower(m.storename) like:name");
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}.
   *
   * <ul>
   *   <li>Given {@code null}.
   *   <li>When {@link MerchantStoreCriteria} (default constructor) Code is {@code null}.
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
  public void testListByCriteria_givenNull_whenMerchantStoreCriteriaCodeIsNull_thenReturnNull()
      throws ServiceException {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    MerchantStoreCriteria criteria = new MerchantStoreCriteria();
    criteria.setCode(null);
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
    verify(entityManager)
        .createQuery(
            "select count(distinct m) from MerchantStore m where  lower(m.storename) like:name");
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}.
   *
   * <ul>
   *   <li>Given {@code null}.
   *   <li>When {@link MerchantStoreCriteria} (default constructor) CriteriaOrderByField is {@code
   *       null}.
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
  public void testListByCriteria_givenNull_whenMerchantStoreCriteriaCriteriaOrderByFieldIsNull()
      throws ServiceException {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    MerchantStoreCriteria criteria = new MerchantStoreCriteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField(null);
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
    verify(entityManager)
        .createQuery(
            "select count(distinct m) from MerchantStore m where lower(m.code) like:code or  lower(m.storename) like:name");
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}.
   *
   * <ul>
   *   <li>Given {@code null}.
   *   <li>When {@link MerchantStoreCriteria} (default constructor) Name is {@code null}.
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
  public void testListByCriteria_givenNull_whenMerchantStoreCriteriaNameIsNull_thenReturnNull()
      throws ServiceException {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    MerchantStoreCriteria criteria = new MerchantStoreCriteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName(null);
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
    verify(entityManager)
        .createQuery("select count(distinct m) from MerchantStore m where lower(m.code) like:code");
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}.
   *
   * <ul>
   *   <li>Given space.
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
  public void testListByCriteria_givenSpace() throws ServiceException {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    MerchantStoreCriteria criteria = new MerchantStoreCriteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField(" ");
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
    verify(entityManager)
        .createQuery(
            "select count(distinct m) from MerchantStore m where lower(m.code) like:code or  lower(m.storename) like:name");
    assertNull(actualListByCriteriaResult);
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
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new NoResultException());

    MerchantStoreCriteria criteria = new MerchantStoreCriteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("  where lower(m.code) like:code");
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
    verify(entityManager)
        .createQuery(
            "select count(distinct m) from MerchantStore m where lower(m.code) like:code or  lower(m.storename) like:name");
    assertNull(actualListByCriteriaResult);
  }

  /**
   * Test {@link MerchantRepositoryImpl#listByCriteria(MerchantStoreCriteria)}.
   *
   * <ul>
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
  public void testListByCriteria_thenThrowServiceException() throws ServiceException {
    // Arrange
    when(entityManager.createQuery(Mockito.<String>any())).thenThrow(new RuntimeException());

    MerchantStoreCriteria criteria = new MerchantStoreCriteria();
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
    verify(entityManager)
        .createQuery(
            "select count(distinct m) from MerchantStore m where lower(m.code) like:code or  lower(m.storename) like:name");
  }
}
