package com.salesmanager.shop.model.system;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OptinEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OptinEntity}
   *   <li>{@link OptinEntity#setCode(String)}
   *   <li>{@link OptinEntity#setDescription(String)}
   *   <li>{@link OptinEntity#setEndDate(Date)}
   *   <li>{@link OptinEntity#setOptinType(String)}
   *   <li>{@link OptinEntity#setStartDate(Date)}
   *   <li>{@link OptinEntity#setStore(String)}
   *   <li>{@link OptinEntity#getCode()}
   *   <li>{@link OptinEntity#getDescription()}
   *   <li>{@link OptinEntity#getEndDate()}
   *   <li>{@link OptinEntity#getOptinType()}
   *   <li>{@link OptinEntity#getStartDate()}
   *   <li>{@link OptinEntity#getStore()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OptinEntity.<init>()",
    "String OptinEntity.getCode()",
    "String OptinEntity.getDescription()",
    "Date OptinEntity.getEndDate()",
    "String OptinEntity.getOptinType()",
    "Date OptinEntity.getStartDate()",
    "String OptinEntity.getStore()",
    "void OptinEntity.setCode(String)",
    "void OptinEntity.setDescription(String)",
    "void OptinEntity.setEndDate(Date)",
    "void OptinEntity.setOptinType(String)",
    "void OptinEntity.setStartDate(Date)",
    "void OptinEntity.setStore(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OptinEntity actualOptinEntity = new OptinEntity();
    actualOptinEntity.setCode("Code");
    actualOptinEntity.setDescription("The characteristics of someone or something");
    Date endDate =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());
    actualOptinEntity.setEndDate(endDate);
    actualOptinEntity.setOptinType("Optin Type");
    Date startDate =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());
    actualOptinEntity.setStartDate(startDate);
    actualOptinEntity.setStore("Store");
    String actualCode = actualOptinEntity.getCode();
    String actualDescription = actualOptinEntity.getDescription();
    Date actualEndDate = actualOptinEntity.getEndDate();
    String actualOptinType = actualOptinEntity.getOptinType();
    Date actualStartDate = actualOptinEntity.getStartDate();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Optin Type", actualOptinType);
    assertEquals("Store", actualOptinEntity.getStore());
    assertEquals("The characteristics of someone or something", actualDescription);
    assertEquals(0L, actualOptinEntity.getId().longValue());
    assertSame(endDate, actualEndDate);
    assertSame(startDate, actualStartDate);
  }
}
