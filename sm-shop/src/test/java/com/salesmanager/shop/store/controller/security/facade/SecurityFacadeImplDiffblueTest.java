package com.salesmanager.shop.store.controller.security.facade;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.user.GroupService;
import com.salesmanager.core.business.services.user.PermissionService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.user.Group;
import com.salesmanager.core.model.user.GroupType;
import com.salesmanager.core.model.user.PermissionCriteria;
import com.salesmanager.core.model.user.PermissionList;
import com.salesmanager.shop.model.security.ReadablePermission;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {SecurityFacadeImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class SecurityFacadeImplDiffblueTest {
  @MockBean private GroupService groupService;

  @MockBean private PasswordEncoder passwordEncoder;

  @MockBean private PermissionService permissionService;

  @Autowired private SecurityFacadeImpl securityFacadeImpl;

  /**
   * Test {@link SecurityFacadeImpl#getPermissions(List)}.
   *
   * <p>Method under test: {@link SecurityFacadeImpl#getPermissions(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List SecurityFacadeImpl.getPermissions(List)"})
  public void testGetPermissions() throws ServiceException {
    // Arrange
    when(groupService.listGroupByNames(Mockito.<List<String>>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class, () -> securityFacadeImpl.getPermissions(new ArrayList<>()));
    verify(groupService).listGroupByNames(isA(List.class));
  }

  /**
   * Test {@link SecurityFacadeImpl#getPermissions(List)}.
   *
   * <p>Method under test: {@link SecurityFacadeImpl#getPermissions(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List SecurityFacadeImpl.getPermissions(List)"})
  public void testGetPermissions2() throws ServiceException {
    // Arrange
    when(groupService.listGroupByNames(Mockito.<List<String>>any())).thenReturn(new ArrayList<>());
    when(permissionService.listByCriteria(Mockito.<PermissionCriteria>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class, () -> securityFacadeImpl.getPermissions(new ArrayList<>()));
    verify(groupService).listGroupByNames(isA(List.class));
    verify(permissionService).listByCriteria(isA(PermissionCriteria.class));
  }

  /**
   * Test {@link SecurityFacadeImpl#getPermissions(List)}.
   *
   * <p>Method under test: {@link SecurityFacadeImpl#getPermissions(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List SecurityFacadeImpl.getPermissions(List)"})
  public void testGetPermissions3() throws ServiceException {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Group group = new Group();
    group.setAuditSection(audit);
    group.setGroupName("Not implemented");
    group.setGroupType(GroupType.ADMIN);
    group.setId(1);
    group.setPermissions(new HashSet<>());

    ArrayList<Group> groupList = new ArrayList<>();
    groupList.add(group);
    when(groupService.listGroupByNames(Mockito.<List<String>>any())).thenReturn(groupList);

    PermissionList permissionList = new PermissionList();
    permissionList.setPermissions(new ArrayList<>());
    permissionList.setTotalCount(3);
    when(permissionService.listByCriteria(Mockito.<PermissionCriteria>any()))
        .thenReturn(permissionList);

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class, () -> securityFacadeImpl.getPermissions(new ArrayList<>()));
    verify(groupService).listGroupByNames(isA(List.class));
    verify(permissionService).listByCriteria(isA(PermissionCriteria.class));
  }

  /**
   * Test {@link SecurityFacadeImpl#getPermissions(List)}.
   *
   * <ul>
   *   <li>Given {@code foo}.
   *   <li>When {@link ArrayList#ArrayList()} add {@code foo}.
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityFacadeImpl#getPermissions(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List SecurityFacadeImpl.getPermissions(List)"})
  public void testGetPermissions_givenFoo_whenArrayListAddFoo_thenThrowServiceRuntimeException()
      throws ServiceException {
    // Arrange
    when(groupService.listGroupByNames(Mockito.<List<String>>any())).thenReturn(new ArrayList<>());

    PermissionList permissionList = new PermissionList();
    permissionList.setPermissions(new ArrayList<>());
    permissionList.setTotalCount(3);
    when(permissionService.listByCriteria(Mockito.<PermissionCriteria>any()))
        .thenReturn(permissionList);

    ArrayList<String> groups = new ArrayList<>();
    groups.add("foo");
    groups.add("Not implemented");

    // Act and Assert
    assertThrows(ServiceRuntimeException.class, () -> securityFacadeImpl.getPermissions(groups));
    verify(groupService).listGroupByNames(isA(List.class));
    verify(permissionService).listByCriteria(isA(PermissionCriteria.class));
  }

  /**
   * Test {@link SecurityFacadeImpl#getPermissions(List)}.
   *
   * <ul>
   *   <li>Given {@link GroupService} {@link GroupService#listGroupByNames(List)} throw {@link
   *       ServiceException#ServiceException()}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityFacadeImpl#getPermissions(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List SecurityFacadeImpl.getPermissions(List)"})
  public void testGetPermissions_givenGroupServiceListGroupByNamesThrowServiceException()
      throws ServiceException {
    // Arrange
    when(groupService.listGroupByNames(Mockito.<List<String>>any()))
        .thenThrow(new ServiceException());

    // Act
    List<ReadablePermission> actualPermissions =
        securityFacadeImpl.getPermissions(new ArrayList<>());

    // Assert
    verify(groupService).listGroupByNames(isA(List.class));
    assertNull(actualPermissions);
  }

  /**
   * Test {@link SecurityFacadeImpl#getPermissions(List)}.
   *
   * <ul>
   *   <li>Given {@code Not implemented}.
   *   <li>When {@link ArrayList#ArrayList()} add {@code Not implemented}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityFacadeImpl#getPermissions(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List SecurityFacadeImpl.getPermissions(List)"})
  public void testGetPermissions_givenNotImplemented_whenArrayListAddNotImplemented()
      throws ServiceException {
    // Arrange
    when(groupService.listGroupByNames(Mockito.<List<String>>any())).thenReturn(new ArrayList<>());

    PermissionList permissionList = new PermissionList();
    permissionList.setPermissions(new ArrayList<>());
    permissionList.setTotalCount(3);
    when(permissionService.listByCriteria(Mockito.<PermissionCriteria>any()))
        .thenReturn(permissionList);

    ArrayList<String> groups = new ArrayList<>();
    groups.add("Not implemented");

    // Act and Assert
    assertThrows(ServiceRuntimeException.class, () -> securityFacadeImpl.getPermissions(groups));
    verify(groupService).listGroupByNames(isA(List.class));
    verify(permissionService).listByCriteria(isA(PermissionCriteria.class));
  }

  /**
   * Test {@link SecurityFacadeImpl#getPermissions(List)}.
   *
   * <ul>
   *   <li>Given {@link PermissionList} (default constructor) Permissions is {@link
   *       ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityFacadeImpl#getPermissions(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List SecurityFacadeImpl.getPermissions(List)"})
  public void testGetPermissions_givenPermissionListPermissionsIsArrayList()
      throws ServiceException {
    // Arrange
    when(groupService.listGroupByNames(Mockito.<List<String>>any())).thenReturn(new ArrayList<>());

    PermissionList permissionList = new PermissionList();
    permissionList.setPermissions(new ArrayList<>());
    permissionList.setTotalCount(3);
    when(permissionService.listByCriteria(Mockito.<PermissionCriteria>any()))
        .thenReturn(permissionList);

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class, () -> securityFacadeImpl.getPermissions(new ArrayList<>()));
    verify(groupService).listGroupByNames(isA(List.class));
    verify(permissionService).listByCriteria(isA(PermissionCriteria.class));
  }

  /**
   * Test {@link SecurityFacadeImpl#getPermissions(List)}.
   *
   * <ul>
   *   <li>Given {@link PermissionService} {@link
   *       PermissionService#listByCriteria(PermissionCriteria)} throw {@link
   *       ServiceException#ServiceException()}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityFacadeImpl#getPermissions(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List SecurityFacadeImpl.getPermissions(List)"})
  public void testGetPermissions_givenPermissionServiceListByCriteriaThrowServiceException()
      throws ServiceException {
    // Arrange
    when(groupService.listGroupByNames(Mockito.<List<String>>any())).thenReturn(new ArrayList<>());
    when(permissionService.listByCriteria(Mockito.<PermissionCriteria>any()))
        .thenThrow(new ServiceException());

    // Act
    List<ReadablePermission> actualPermissions =
        securityFacadeImpl.getPermissions(new ArrayList<>());

    // Assert
    verify(groupService).listGroupByNames(isA(List.class));
    verify(permissionService).listByCriteria(isA(PermissionCriteria.class));
    assertNull(actualPermissions);
  }

  /**
   * Test {@link SecurityFacadeImpl#validateUserPassword(String)}.
   *
   * <ul>
   *   <li>When {@code iloveyou}.
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityFacadeImpl#validateUserPassword(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean SecurityFacadeImpl.validateUserPassword(String)"})
  public void testValidateUserPassword_whenIloveyou_thenReturnFalse() {
    // Arrange, Act and Assert
    assertFalse(securityFacadeImpl.validateUserPassword("iloveyou"));
  }

  /**
   * Test {@link SecurityFacadeImpl#validateUserPassword(String)}.
   *
   * <ul>
   *   <li>When {@code Password42}.
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityFacadeImpl#validateUserPassword(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean SecurityFacadeImpl.validateUserPassword(String)"})
  public void testValidateUserPassword_whenPassword42_thenReturnTrue() {
    // Arrange, Act and Assert
    assertTrue(securityFacadeImpl.validateUserPassword("Password42"));
  }

  /**
   * Test {@link SecurityFacadeImpl#encodePassword(String)}.
   *
   * <p>Method under test: {@link SecurityFacadeImpl#encodePassword(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String SecurityFacadeImpl.encodePassword(String)"})
  public void testEncodePassword() {
    // Arrange, Act and Assert
    assertNull(securityFacadeImpl.encodePassword("iloveyou"));
  }

  /**
   * Test {@link SecurityFacadeImpl#matchPassword(String, String)}.
   *
   * <p>Method under test: {@link SecurityFacadeImpl#matchPassword(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean SecurityFacadeImpl.matchPassword(String, String)"})
  public void testMatchPassword() {
    // Arrange, Act and Assert
    assertFalse(securityFacadeImpl.matchPassword("iloveyou", "iloveyou"));
  }

  /**
   * Test {@link SecurityFacadeImpl#matchRawPasswords(String, String)}.
   *
   * <ul>
   *   <li>When {@code iloveyou}.
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityFacadeImpl#matchRawPasswords(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean SecurityFacadeImpl.matchRawPasswords(String, String)"})
  public void testMatchRawPasswords_whenIloveyou_thenReturnTrue() {
    // Arrange, Act and Assert
    assertTrue(securityFacadeImpl.matchRawPasswords("iloveyou", "iloveyou"));
  }

  /**
   * Test {@link SecurityFacadeImpl#matchRawPasswords(String, String)}.
   *
   * <ul>
   *   <li>When {@code password is null}.
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityFacadeImpl#matchRawPasswords(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean SecurityFacadeImpl.matchRawPasswords(String, String)"})
  public void testMatchRawPasswords_whenPasswordIsNull_thenReturnFalse() {
    // Arrange, Act and Assert
    assertFalse(securityFacadeImpl.matchRawPasswords("password is null", "iloveyou"));
  }
}
