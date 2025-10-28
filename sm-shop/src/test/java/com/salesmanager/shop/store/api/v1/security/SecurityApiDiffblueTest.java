package com.salesmanager.shop.store.api.v1.security;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.user.GroupService;
import com.salesmanager.core.business.services.user.PermissionService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.user.Group;
import com.salesmanager.core.model.user.GroupType;
import com.salesmanager.core.model.user.Permission;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      SecurityApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class SecurityApiDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean private GroupService groupService;

  @MockBean private PermissionService permissionService;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private SecurityApi securityApi;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link SecurityApi#listPermissions(String)}.
   *
   * <ul>
   *   <li>Given {@link ArrayList#ArrayList()} add {@link Permission#Permission()}.
   *   <li>Then content string {@code [{"id":1,"name":"?"}]}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityApi#listPermissions(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List SecurityApi.listPermissions(String)"})
  public void testListPermissions_givenArrayListAddPermission_thenContentStringId1Name()
      throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Group group = new Group();
    group.setAuditSection(audit);
    group.setGroupName("Group Name");
    group.setGroupType(GroupType.ADMIN);
    group.setId(1);
    group.setPermissions(new HashSet<>());
    when(groupService.findByName(Mockito.<String>any())).thenReturn(group);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    Permission permission = new Permission();
    permission.setAuditSection(audit2);
    permission.setGroups(new ArrayList<>());
    permission.setId(1);
    permission.setPermissionName("?");

    ArrayList<Permission> permissionList = new ArrayList<>();
    permissionList.add(permission);
    when(permissionService.list()).thenReturn(permissionList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/sec/private/{group}/permissions", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(securityApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("[{\"id\":1,\"name\":\"?\"}]"));
  }

  /**
   * Test {@link SecurityApi#listPermissions(String)}.
   *
   * <ul>
   *   <li>Given {@link HashSet#HashSet()} add {@link Permission#Permission()}.
   *   <li>When {@code Group}.
   *   <li>Then content string {@code [{"id":1,"name":"?"}]}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityApi#listPermissions(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List SecurityApi.listPermissions(String)"})
  public void testListPermissions_givenHashSetAddPermission_whenGroup_thenContentStringId1Name()
      throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    Permission permission = new Permission();
    permission.setAuditSection(audit2);
    permission.setGroups(new ArrayList<>());
    permission.setId(1);
    permission.setPermissionName("?");

    HashSet<Permission> permissions = new HashSet<>();
    permissions.add(permission);

    Group group = new Group();
    group.setAuditSection(audit);
    group.setGroupName("Group Name");
    group.setGroupType(GroupType.ADMIN);
    group.setId(1);
    group.setPermissions(permissions);
    when(groupService.findByName(Mockito.<String>any())).thenReturn(group);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/sec/private/{group}/permissions", "Group");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(securityApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("[{\"id\":1,\"name\":\"?\"}]"));
  }

  /**
   * Test {@link SecurityApi#listPermissions(String)}.
   *
   * <ul>
   *   <li>Then content string {@code []}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityApi#listPermissions(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List SecurityApi.listPermissions(String)"})
  public void testListPermissions_thenContentStringLeftSquareBracketRightSquareBracket()
      throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Group group = new Group();
    group.setAuditSection(audit);
    group.setGroupName("Group Name");
    group.setGroupType(GroupType.ADMIN);
    group.setId(1);
    group.setPermissions(new HashSet<>());
    when(groupService.findByName(Mockito.<String>any())).thenReturn(group);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/sec/private/{group}/permissions", "Group");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(securityApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("[]"));
  }

  /**
   * Test {@link SecurityApi#listPermissions(String)}.
   *
   * <ul>
   *   <li>Then content string {@code []}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityApi#listPermissions(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List SecurityApi.listPermissions(String)"})
  public void testListPermissions_thenContentStringLeftSquareBracketRightSquareBracket2()
      throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Group group = new Group();
    group.setAuditSection(audit);
    group.setGroupName("Group Name");
    group.setGroupType(GroupType.ADMIN);
    group.setId(1);
    group.setPermissions(new HashSet<>());
    when(groupService.findByName(Mockito.<String>any())).thenReturn(group);
    when(permissionService.list()).thenReturn(new ArrayList<>());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/sec/private/{group}/permissions", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(securityApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("[]"));
  }

  /**
   * Test {@link SecurityApi#listPermissions(String)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityApi#listPermissions(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List SecurityApi.listPermissions(String)"})
  public void testListPermissions_thenStatusIsNotFound() throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Group group = new Group();
    group.setAuditSection(audit);
    group.setGroupName("Group Name");
    group.setGroupType(GroupType.ADMIN);
    group.setId(1);
    group.setPermissions(new HashSet<>());
    when(groupService.findByName(Mockito.<String>any())).thenReturn(group);
    when(permissionService.list()).thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/sec/private/{group}/permissions", "");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(securityApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link SecurityApi#permissions()}.
   *
   * <ul>
   *   <li>Then content string {@code [{"id":1,"name":"?"}]}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityApi#permissions()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List SecurityApi.permissions()"})
  public void testPermissions_thenContentStringId1Name() throws Exception {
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
    permission.setPermissionName("?");

    ArrayList<Permission> permissionList = new ArrayList<>();
    permissionList.add(permission);
    when(permissionService.list()).thenReturn(permissionList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/sec/private/permissions");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(securityApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("[{\"id\":1,\"name\":\"?\"}]"));
  }

  /**
   * Test {@link SecurityApi#permissions()}.
   *
   * <ul>
   *   <li>Then content string {@code []}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityApi#permissions()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List SecurityApi.permissions()"})
  public void testPermissions_thenContentStringLeftSquareBracketRightSquareBracket()
      throws Exception {
    // Arrange
    when(permissionService.list()).thenReturn(new ArrayList<>());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/sec/private/permissions");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(securityApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("[]"));
  }

  /**
   * Test {@link SecurityApi#permissions()}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityApi#permissions()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List SecurityApi.permissions()"})
  public void testPermissions_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(permissionService.list()).thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/sec/private/permissions");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(securityApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link SecurityApi#groups()}.
   *
   * <ul>
   *   <li>Then content string {@code []}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityApi#groups()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List SecurityApi.groups()"})
  public void testGroups_thenContentStringLeftSquareBracketRightSquareBracket() throws Exception {
    // Arrange
    when(groupService.list()).thenReturn(new ArrayList<>());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/sec/private/groups");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(securityApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("[]"));
  }

  /**
   * Test {@link SecurityApi#groups()}.
   *
   * <ul>
   *   <li>Then content string {@code [{"name":"?","type":"ADMIN","id":1}]}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityApi#groups()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List SecurityApi.groups()"})
  public void testGroups_thenContentStringNameTypeAdminId1() throws Exception {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Group group = new Group();
    group.setAuditSection(audit);
    group.setGroupName("?");
    group.setGroupType(GroupType.ADMIN);
    group.setId(1);
    group.setPermissions(new HashSet<>());

    ArrayList<Group> groupList = new ArrayList<>();
    groupList.add(group);
    when(groupService.list()).thenReturn(groupList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/sec/private/groups");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(securityApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("[{\"name\":\"?\",\"type\":\"ADMIN\",\"id\":1}]"));
  }

  /**
   * Test {@link SecurityApi#groups()}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityApi#groups()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List SecurityApi.groups()"})
  public void testGroups_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(groupService.list()).thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/sec/private/groups");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(securityApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }
}
