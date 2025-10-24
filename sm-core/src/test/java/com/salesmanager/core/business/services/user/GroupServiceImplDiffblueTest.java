package com.salesmanager.core.business.services.user;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.user.GroupRepository;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.user.Group;
import com.salesmanager.core.model.user.GroupType;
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

@ContextConfiguration(classes = {GroupServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class GroupServiceImplDiffblueTest {
  @MockBean private GroupRepository groupRepository;

  @Autowired private GroupServiceImpl groupServiceImpl;

  /**
   * Test {@link GroupServiceImpl#listGroup(GroupType)}.
   *
   * <ul>
   *   <li>Given {@link GroupRepository} {@link GroupRepository#findByType(GroupType)} return {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link GroupServiceImpl#listGroup(GroupType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List GroupServiceImpl.listGroup(GroupType)"})
  public void testListGroup_givenGroupRepositoryFindByTypeReturnArrayList_thenReturnEmpty()
      throws ServiceException {
    // Arrange
    when(groupRepository.findByType(Mockito.<GroupType>any())).thenReturn(new ArrayList<>());

    // Act
    List<Group> actualListGroupResult = groupServiceImpl.listGroup(GroupType.ADMIN);

    // Assert
    verify(groupRepository).findByType(GroupType.ADMIN);
    assertTrue(actualListGroupResult.isEmpty());
  }

  /**
   * Test {@link GroupServiceImpl#listGroup(GroupType)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link GroupServiceImpl#listGroup(GroupType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List GroupServiceImpl.listGroup(GroupType)"})
  public void testListGroup_thenThrowServiceException() throws ServiceException {
    // Arrange
    when(groupRepository.findByType(Mockito.<GroupType>any())).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(ServiceException.class, () -> groupServiceImpl.listGroup(GroupType.ADMIN));
    verify(groupRepository).findByType(GroupType.ADMIN);
  }

  /**
   * Test {@link GroupServiceImpl#listGroupByIds(Set)}.
   *
   * <ul>
   *   <li>Given {@link GroupRepository} {@link GroupRepository#findByIds(Set)} return {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link GroupServiceImpl#listGroupByIds(Set)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List GroupServiceImpl.listGroupByIds(Set)"})
  public void testListGroupByIds_givenGroupRepositoryFindByIdsReturnArrayList_thenReturnEmpty()
      throws ServiceException {
    // Arrange
    when(groupRepository.findByIds(Mockito.<Set<Integer>>any())).thenReturn(new ArrayList<>());

    HashSet<Integer> ids = new HashSet<>();
    ids.add(2);

    // Act
    List<Group> actualListGroupByIdsResult = groupServiceImpl.listGroupByIds(ids);

    // Assert
    verify(groupRepository).findByIds(isA(Set.class));
    assertTrue(actualListGroupByIdsResult.isEmpty());
  }

  /**
   * Test {@link GroupServiceImpl#listGroupByIds(Set)}.
   *
   * <ul>
   *   <li>Given {@link GroupRepository}.
   *   <li>When {@link HashSet#HashSet()}.
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link GroupServiceImpl#listGroupByIds(Set)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List GroupServiceImpl.listGroupByIds(Set)"})
  public void testListGroupByIds_givenGroupRepository_whenHashSet_thenReturnEmpty()
      throws ServiceException {
    // Arrange, Act and Assert
    assertTrue(groupServiceImpl.listGroupByIds(new HashSet<>()).isEmpty());
  }

  /**
   * Test {@link GroupServiceImpl#listGroupByIds(Set)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>When {@link HashSet#HashSet()} add one.
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link GroupServiceImpl#listGroupByIds(Set)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List GroupServiceImpl.listGroupByIds(Set)"})
  public void testListGroupByIds_givenOne_whenHashSetAddOne_thenReturnEmpty()
      throws ServiceException {
    // Arrange
    when(groupRepository.findByIds(Mockito.<Set<Integer>>any())).thenReturn(new ArrayList<>());

    HashSet<Integer> ids = new HashSet<>();
    ids.add(1);
    ids.add(2);

    // Act
    List<Group> actualListGroupByIdsResult = groupServiceImpl.listGroupByIds(ids);

    // Assert
    verify(groupRepository).findByIds(isA(Set.class));
    assertTrue(actualListGroupByIdsResult.isEmpty());
  }

  /**
   * Test {@link GroupServiceImpl#listGroupByIds(Set)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link GroupServiceImpl#listGroupByIds(Set)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List GroupServiceImpl.listGroupByIds(Set)"})
  public void testListGroupByIds_thenThrowServiceException() throws ServiceException {
    // Arrange
    when(groupRepository.findByIds(Mockito.<Set<Integer>>any())).thenThrow(new RuntimeException());

    HashSet<Integer> ids = new HashSet<>();
    ids.add(2);

    // Act and Assert
    assertThrows(ServiceException.class, () -> groupServiceImpl.listGroupByIds(ids));
    verify(groupRepository).findByIds(isA(Set.class));
  }

  /**
   * Test {@link GroupServiceImpl#findByName(String)}.
   *
   * <p>Method under test: {@link GroupServiceImpl#findByName(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Group GroupServiceImpl.findByName(String)"})
  public void testFindByName() throws ServiceException {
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
    when(groupRepository.findByGroupName(Mockito.<String>any())).thenReturn(group);

    // Act
    Group actualFindByNameResult = groupServiceImpl.findByName("Group Name");

    // Assert
    verify(groupRepository).findByGroupName("Group Name");
    assertSame(group, actualFindByNameResult);
  }

  /**
   * Test {@link GroupServiceImpl#listGroupByNames(List)}.
   *
   * <ul>
   *   <li>Given {@code 42}.
   *   <li>When {@link ArrayList#ArrayList()} add {@code 42}.
   * </ul>
   *
   * <p>Method under test: {@link GroupServiceImpl#listGroupByNames(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List GroupServiceImpl.listGroupByNames(List)"})
  public void testListGroupByNames_given42_whenArrayListAdd42() throws ServiceException {
    // Arrange
    when(groupRepository.findByNames(Mockito.<List<String>>any())).thenReturn(new ArrayList<>());

    ArrayList<String> names = new ArrayList<>();
    names.add("42");
    names.add("foo");

    // Act
    List<Group> actualListGroupByNamesResult = groupServiceImpl.listGroupByNames(names);

    // Assert
    verify(groupRepository).findByNames(isA(List.class));
    assertTrue(actualListGroupByNamesResult.isEmpty());
  }

  /**
   * Test {@link GroupServiceImpl#listGroupByNames(List)}.
   *
   * <ul>
   *   <li>Given {@code foo}.
   *   <li>When {@link ArrayList#ArrayList()} add {@code foo}.
   * </ul>
   *
   * <p>Method under test: {@link GroupServiceImpl#listGroupByNames(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List GroupServiceImpl.listGroupByNames(List)"})
  public void testListGroupByNames_givenFoo_whenArrayListAddFoo() throws ServiceException {
    // Arrange
    when(groupRepository.findByNames(Mockito.<List<String>>any())).thenReturn(new ArrayList<>());

    ArrayList<String> names = new ArrayList<>();
    names.add("foo");

    // Act
    List<Group> actualListGroupByNamesResult = groupServiceImpl.listGroupByNames(names);

    // Assert
    verify(groupRepository).findByNames(isA(List.class));
    assertTrue(actualListGroupByNamesResult.isEmpty());
  }

  /**
   * Test {@link GroupServiceImpl#listGroupByNames(List)}.
   *
   * <ul>
   *   <li>When {@link ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link GroupServiceImpl#listGroupByNames(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List GroupServiceImpl.listGroupByNames(List)"})
  public void testListGroupByNames_whenArrayList() throws ServiceException {
    // Arrange
    when(groupRepository.findByNames(Mockito.<List<String>>any())).thenReturn(new ArrayList<>());

    // Act
    List<Group> actualListGroupByNamesResult = groupServiceImpl.listGroupByNames(new ArrayList<>());

    // Assert
    verify(groupRepository).findByNames(isA(List.class));
    assertTrue(actualListGroupByNamesResult.isEmpty());
  }
}
