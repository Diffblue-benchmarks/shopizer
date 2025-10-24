package com.salesmanager.core.business.services.user;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.user.PermissionRepository;
import com.salesmanager.core.model.common.CriteriaOrderBy;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.user.Group;
import com.salesmanager.core.model.user.GroupType;
import com.salesmanager.core.model.user.Permission;
import com.salesmanager.core.model.user.PermissionCriteria;
import com.salesmanager.core.model.user.PermissionList;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {PermissionServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class PermissionServiceImplDiffblueTest {
  @MockBean private PermissionRepository permissionRepository;

  @Autowired private PermissionServiceImpl permissionServiceImpl;

  /**
   * Test {@link PermissionServiceImpl#getByName()}.
   *
   * <p>Method under test: {@link PermissionServiceImpl#getByName()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PermissionServiceImpl.getByName()"})
  public void testGetByName() {
    // Arrange, Act and Assert
    assertNull(new PermissionServiceImpl(mock(PermissionRepository.class)).getByName());
  }

  /**
   * Test {@link PermissionServiceImpl#getById(Integer)} with {@code Integer}.
   *
   * <p>Method under test: {@link PermissionServiceImpl#getById(Integer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Permission PermissionServiceImpl.getById(Integer)"})
  public void testGetByIdWithInteger() {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Permission permission = new Permission();
    permission.setAuditSection(audit);
    permission.setGroups(new ArrayList<>());
    permission.setId(1);
    permission.setPermissionName("Permission Name");
    when(permissionRepository.findOne(Mockito.<Integer>any())).thenReturn(permission);

    // Act
    Permission actualById = permissionServiceImpl.getById(1);

    // Assert
    verify(permissionRepository).findOne(1);
    assertSame(permission, actualById);
  }

  /**
   * Test {@link PermissionServiceImpl#deletePermission(Permission)}.
   *
   * <p>Method under test: {@link PermissionServiceImpl#deletePermission(Permission)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PermissionServiceImpl.deletePermission(Permission)"})
  public void testDeletePermission() throws ServiceException {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Permission permission = new Permission();
    permission.setAuditSection(audit);
    permission.setGroups(new ArrayList<>());
    permission.setId(1);
    permission.setPermissionName("Permission Name");
    doNothing().when(permissionRepository).delete(Mockito.<Permission>any());
    when(permissionRepository.findOne(Mockito.<Integer>any())).thenReturn(permission);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    Permission permission2 = new Permission();
    permission2.setAuditSection(audit2);
    permission2.setGroups(new ArrayList<>());
    permission2.setId(1);
    permission2.setPermissionName("Permission Name");

    // Act
    permissionServiceImpl.deletePermission(permission2);

    // Assert
    verify(permissionRepository).findOne(1);
    verify(permissionRepository).delete(isA(Permission.class));
  }

  /**
   * Test {@link PermissionServiceImpl#getPermissions(List)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>When {@link ArrayList#ArrayList()} add one.
   * </ul>
   *
   * <p>Method under test: {@link PermissionServiceImpl#getPermissions(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PermissionServiceImpl.getPermissions(List)"})
  public void testGetPermissions_givenOne_whenArrayListAddOne() throws ServiceException {
    // Arrange
    when(permissionRepository.findByGroups(Mockito.<Set<Integer>>any()))
        .thenReturn(new ArrayList<>());

    ArrayList<Integer> groupIds = new ArrayList<>();
    groupIds.add(1);
    groupIds.add(2);

    // Act
    List<Permission> actualPermissions = permissionServiceImpl.getPermissions(groupIds);

    // Assert
    verify(permissionRepository).findByGroups(isA(Set.class));
    assertTrue(actualPermissions.isEmpty());
  }

  /**
   * Test {@link PermissionServiceImpl#getPermissions(List)}.
   *
   * <ul>
   *   <li>Given two.
   *   <li>When {@link ArrayList#ArrayList()} add two.
   * </ul>
   *
   * <p>Method under test: {@link PermissionServiceImpl#getPermissions(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PermissionServiceImpl.getPermissions(List)"})
  public void testGetPermissions_givenTwo_whenArrayListAddTwo() throws ServiceException {
    // Arrange
    when(permissionRepository.findByGroups(Mockito.<Set<Integer>>any()))
        .thenReturn(new ArrayList<>());

    ArrayList<Integer> groupIds = new ArrayList<>();
    groupIds.add(2);

    // Act
    List<Permission> actualPermissions = permissionServiceImpl.getPermissions(groupIds);

    // Assert
    verify(permissionRepository).findByGroups(isA(Set.class));
    assertTrue(actualPermissions.isEmpty());
  }

  /**
   * Test {@link PermissionServiceImpl#getPermissions(List)}.
   *
   * <ul>
   *   <li>When {@link ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link PermissionServiceImpl#getPermissions(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PermissionServiceImpl.getPermissions(List)"})
  public void testGetPermissions_whenArrayList() throws ServiceException {
    // Arrange
    when(permissionRepository.findByGroups(Mockito.<Set<Integer>>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<Permission> actualPermissions = permissionServiceImpl.getPermissions(new ArrayList<>());

    // Assert
    verify(permissionRepository).findByGroups(isA(Set.class));
    assertTrue(actualPermissions.isEmpty());
  }

  /**
   * Test {@link PermissionServiceImpl#listByCriteria(PermissionCriteria)}.
   *
   * <p>Method under test: {@link PermissionServiceImpl#listByCriteria(PermissionCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PermissionList PermissionServiceImpl.listByCriteria(PermissionCriteria)"})
  public void testListByCriteria() throws ServiceException {
    // Arrange
    PermissionList permissionList = new PermissionList();
    permissionList.setPermissions(new ArrayList<>());
    permissionList.setTotalCount(3);
    when(permissionRepository.listByCriteria(Mockito.<PermissionCriteria>any()))
        .thenReturn(permissionList);

    PermissionCriteria criteria = new PermissionCriteria();
    criteria.setAvailabilities(new ArrayList<>());
    criteria.setAvailable(true);
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setGroupIds(new HashSet<>());
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setPermissionName("Permission Name");
    criteria.setSearch("Search");
    criteria.setStartIndex(1);
    criteria.setStartPage(1);
    criteria.setStoreCode("Store Code");
    criteria.setStoreIds(new ArrayList<>());
    criteria.setUser("User");

    // Act
    PermissionList actualListByCriteriaResult = permissionServiceImpl.listByCriteria(criteria);

    // Assert
    verify(permissionRepository).listByCriteria(isA(PermissionCriteria.class));
    assertSame(permissionList, actualListByCriteriaResult);
  }

  /**
   * Test {@link PermissionServiceImpl#removePermission(Permission, Group)}.
   *
   * <p>Method under test: {@link PermissionServiceImpl#removePermission(Permission, Group)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PermissionServiceImpl.removePermission(Permission, Group)"})
  public void testRemovePermission() throws ServiceException {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Permission permission = new Permission();
    permission.setAuditSection(audit);
    permission.setGroups(new ArrayList<>());
    permission.setId(1);
    permission.setPermissionName("Permission Name");
    when(permissionRepository.findOne(Mockito.<Integer>any())).thenReturn(permission);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    Permission permission2 = new Permission();
    permission2.setAuditSection(audit2);
    permission2.setGroups(new ArrayList<>());
    permission2.setId(1);
    permission2.setPermissionName("Permission Name");

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Group group = new Group();
    group.setAuditSection(audit3);
    group.setGroupName("Group Name");
    group.setGroupType(GroupType.ADMIN);
    group.setId(1);
    group.setPermissions(new HashSet<>());

    // Act
    permissionServiceImpl.removePermission(permission2, group);

    // Assert
    verify(permissionRepository).findOne(1);
  }

  /**
   * Test {@link PermissionServiceImpl#listPermission()}.
   *
   * <p>Method under test: {@link PermissionServiceImpl#listPermission()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List PermissionServiceImpl.listPermission()"})
  public void testListPermission() throws ServiceException {
    // Arrange
    when(permissionRepository.findAll()).thenReturn(new ArrayList<>());

    // Act
    List<Permission> actualListPermissionResult = permissionServiceImpl.listPermission();

    // Assert
    verify(permissionRepository).findAll();
    assertTrue(actualListPermissionResult.isEmpty());
  }
}
