package com.salesmanager.shop.model.user;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.security.PersistableGroup;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableUserDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableUser}
   *   <li>{@link PersistableUser#setActive(boolean)}
   *   <li>{@link PersistableUser#setGroups(List)}
   *   <li>{@link PersistableUser#setPassword(String)}
   *   <li>{@link PersistableUser#setRepeatPassword(String)}
   *   <li>{@link PersistableUser#setStore(String)}
   *   <li>{@link PersistableUser#setUserName(String)}
   *   <li>{@link PersistableUser#getGroups()}
   *   <li>{@link PersistableUser#getPassword()}
   *   <li>{@link PersistableUser#getRepeatPassword()}
   *   <li>{@link PersistableUser#getStore()}
   *   <li>{@link PersistableUser#getUserName()}
   *   <li>{@link PersistableUser#isActive()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableUser.<init>()",
    "List PersistableUser.getGroups()",
    "String PersistableUser.getPassword()",
    "String PersistableUser.getRepeatPassword()",
    "String PersistableUser.getStore()",
    "String PersistableUser.getUserName()",
    "boolean PersistableUser.isActive()",
    "void PersistableUser.setActive(boolean)",
    "void PersistableUser.setGroups(List)",
    "void PersistableUser.setPassword(String)",
    "void PersistableUser.setRepeatPassword(String)",
    "void PersistableUser.setStore(String)",
    "void PersistableUser.setUserName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableUser actualPersistableUser = new PersistableUser();
    actualPersistableUser.setActive(true);
    ArrayList<PersistableGroup> groups = new ArrayList<>();
    actualPersistableUser.setGroups(groups);
    actualPersistableUser.setPassword("iloveyou");
    actualPersistableUser.setRepeatPassword("iloveyou");
    actualPersistableUser.setStore("Store");
    actualPersistableUser.setUserName("janedoe");
    List<PersistableGroup> actualGroups = actualPersistableUser.getGroups();
    String actualPassword = actualPersistableUser.getPassword();
    String actualRepeatPassword = actualPersistableUser.getRepeatPassword();
    String actualStore = actualPersistableUser.getStore();
    String actualUserName = actualPersistableUser.getUserName();
    boolean actualIsActiveResult = actualPersistableUser.isActive();

    // Assert
    assertEquals("Store", actualStore);
    assertEquals("iloveyou", actualPassword);
    assertEquals("iloveyou", actualRepeatPassword);
    assertEquals("janedoe", actualUserName);
    assertNull(actualPersistableUser.getDefaultLanguage());
    assertNull(actualPersistableUser.getEmailAddress());
    assertNull(actualPersistableUser.getFirstName());
    assertNull(actualPersistableUser.getLastName());
    assertEquals(0L, actualPersistableUser.getId().longValue());
    assertTrue(actualIsActiveResult);
    assertTrue(actualGroups.isEmpty());
    assertSame(groups, actualGroups);
  }
}
