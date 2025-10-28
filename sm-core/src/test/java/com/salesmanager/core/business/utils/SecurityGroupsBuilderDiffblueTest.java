package com.salesmanager.core.business.utils;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.user.Group;
import com.salesmanager.core.model.user.GroupType;
import com.salesmanager.core.model.user.Permission;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class SecurityGroupsBuilderDiffblueTest {
  @Mock private Group group;

  @InjectMocks private SecurityGroupsBuilder securityGroupsBuilder;

  /**
   * Test {@link SecurityGroupsBuilder#addGroup(String, GroupType)}.
   *
   * <p>Method under test: {@link SecurityGroupsBuilder#addGroup(String, GroupType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"SecurityGroupsBuilder SecurityGroupsBuilder.addGroup(String, GroupType)"})
  public void testAddGroup() {
    // Arrange
    SecurityGroupsBuilder securityGroupsBuilder = new SecurityGroupsBuilder();

    // Act
    SecurityGroupsBuilder actualAddGroupResult =
        securityGroupsBuilder.addGroup("Name", GroupType.ADMIN);

    // Assert
    assertSame(securityGroupsBuilder, actualAddGroupResult);
  }

  /**
   * Test {@link SecurityGroupsBuilder#addPermission(String)} with {@code name}.
   *
   * <ul>
   *   <li>Given {@link SecurityGroupsBuilder} (default constructor) addGroup {@code 42} and {@code
   *       CUSTOMER}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityGroupsBuilder#addPermission(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"SecurityGroupsBuilder SecurityGroupsBuilder.addPermission(String)"})
  public void testAddPermissionWithName_givenSecurityGroupsBuilderAddGroup42AndCustomer() {
    // Arrange
    SecurityGroupsBuilder securityGroupsBuilder = new SecurityGroupsBuilder();
    securityGroupsBuilder.addGroup("42", GroupType.CUSTOMER);
    securityGroupsBuilder.addPermission("Name");

    // Act
    SecurityGroupsBuilder actualAddPermissionResult = securityGroupsBuilder.addPermission("Name");

    // Assert
    assertSame(securityGroupsBuilder, actualAddPermissionResult);
  }

  /**
   * Test {@link SecurityGroupsBuilder#addPermission(String)} with {@code name}.
   *
   * <ul>
   *   <li>Given {@link SecurityGroupsBuilder} (default constructor) addGroup {@code Name} and
   *       {@code ADMIN}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityGroupsBuilder#addPermission(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"SecurityGroupsBuilder SecurityGroupsBuilder.addPermission(String)"})
  public void testAddPermissionWithName_givenSecurityGroupsBuilderAddGroupNameAndAdmin() {
    // Arrange
    SecurityGroupsBuilder securityGroupsBuilder = new SecurityGroupsBuilder();
    securityGroupsBuilder.addGroup("Name", GroupType.ADMIN);

    // Act
    SecurityGroupsBuilder actualAddPermissionResult = securityGroupsBuilder.addPermission("Name");

    // Assert
    assertSame(securityGroupsBuilder, actualAddPermissionResult);
  }

  /**
   * Test {@link SecurityGroupsBuilder#addPermission(String)} with {@code name}.
   *
   * <ul>
   *   <li>Then return {@link SecurityGroupsBuilder}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityGroupsBuilder#addPermission(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"SecurityGroupsBuilder SecurityGroupsBuilder.addPermission(String)"})
  public void testAddPermissionWithName_thenReturnSecurityGroupsBuilder() {
    // Arrange
    when(group.getPermissions()).thenReturn(new HashSet<>());

    // Act
    SecurityGroupsBuilder actualAddPermissionResult = securityGroupsBuilder.addPermission("Name");

    // Assert
    verify(group).getPermissions();
    assertSame(securityGroupsBuilder, actualAddPermissionResult);
  }

  /**
   * Test {@link SecurityGroupsBuilder#addPermission(Permission)} with {@code permission}.
   *
   * <ul>
   *   <li>Given {@link Permission#Permission()} AuditSection is {@link AuditSection} (default
   *       constructor).
   * </ul>
   *
   * <p>Method under test: {@link SecurityGroupsBuilder#addPermission(Permission)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"SecurityGroupsBuilder SecurityGroupsBuilder.addPermission(Permission)"})
  public void testAddPermissionWithPermission_givenPermissionAuditSectionIsAuditSection() {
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

    SecurityGroupsBuilder securityGroupsBuilder = new SecurityGroupsBuilder();
    securityGroupsBuilder.addGroup("Name", GroupType.ADMIN);
    securityGroupsBuilder.addPermission(permission);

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
    SecurityGroupsBuilder actualAddPermissionResult =
        securityGroupsBuilder.addPermission(permission2);

    // Assert
    assertSame(securityGroupsBuilder, actualAddPermissionResult);
  }

  /**
   * Test {@link SecurityGroupsBuilder#addPermission(Permission)} with {@code permission}.
   *
   * <ul>
   *   <li>Then return {@link SecurityGroupsBuilder} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link SecurityGroupsBuilder#addPermission(Permission)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"SecurityGroupsBuilder SecurityGroupsBuilder.addPermission(Permission)"})
  public void testAddPermissionWithPermission_thenReturnSecurityGroupsBuilder() {
    // Arrange
    SecurityGroupsBuilder securityGroupsBuilder = new SecurityGroupsBuilder();
    securityGroupsBuilder.addGroup("Name", GroupType.ADMIN);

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

    // Act
    SecurityGroupsBuilder actualAddPermissionResult =
        securityGroupsBuilder.addPermission(permission);

    // Assert
    assertSame(securityGroupsBuilder, actualAddPermissionResult);
  }

  /**
   * Test {@link SecurityGroupsBuilder#addPermission(Permission)} with {@code permission}.
   *
   * <ul>
   *   <li>Then return {@link SecurityGroupsBuilder}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityGroupsBuilder#addPermission(Permission)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"SecurityGroupsBuilder SecurityGroupsBuilder.addPermission(Permission)"})
  public void testAddPermissionWithPermission_thenReturnSecurityGroupsBuilder2() {
    // Arrange
    when(group.getPermissions()).thenReturn(new HashSet<>());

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

    // Act
    SecurityGroupsBuilder actualAddPermissionResult =
        securityGroupsBuilder.addPermission(permission);

    // Assert
    verify(group).getPermissions();
    assertSame(securityGroupsBuilder, actualAddPermissionResult);
  }

  /**
   * Test {@link SecurityGroupsBuilder#build()}.
   *
   * <p>Method under test: {@link SecurityGroupsBuilder#build()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List SecurityGroupsBuilder.build()"})
  public void testBuild() {
    // Arrange, Act and Assert
    assertTrue(new SecurityGroupsBuilder().build().isEmpty());
  }
}
