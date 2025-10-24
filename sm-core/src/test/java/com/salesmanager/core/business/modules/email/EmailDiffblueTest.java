package com.salesmanager.core.business.modules.email;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class EmailDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Email}
   *   <li>{@link Email#setFrom(String)}
   *   <li>{@link Email#setFromEmail(String)}
   *   <li>{@link Email#setSubject(String)}
   *   <li>{@link Email#setTemplateName(String)}
   *   <li>{@link Email#setTemplateTokens(Map)}
   *   <li>{@link Email#setTo(String)}
   *   <li>{@link Email#getFrom()}
   *   <li>{@link Email#getFromEmail()}
   *   <li>{@link Email#getSubject()}
   *   <li>{@link Email#getTemplateName()}
   *   <li>{@link Email#getTemplateTokens()}
   *   <li>{@link Email#getTo()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Email.<init>()",
    "String Email.getFrom()",
    "String Email.getFromEmail()",
    "String Email.getSubject()",
    "String Email.getTemplateName()",
    "Map Email.getTemplateTokens()",
    "String Email.getTo()",
    "void Email.setFrom(String)",
    "void Email.setFromEmail(String)",
    "void Email.setSubject(String)",
    "void Email.setTemplateName(String)",
    "void Email.setTemplateTokens(Map)",
    "void Email.setTo(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Email actualEmail = new Email();
    actualEmail.setFrom("jane.doe@example.org");
    actualEmail.setFromEmail("jane.doe@example.org");
    actualEmail.setSubject("Hello from the Dreaming Spires");
    actualEmail.setTemplateName("Template Name");
    HashMap<String, String> templateTokens = new HashMap<>();
    actualEmail.setTemplateTokens(templateTokens);
    actualEmail.setTo("alice.liddell@example.org");
    String actualFrom = actualEmail.getFrom();
    String actualFromEmail = actualEmail.getFromEmail();
    String actualSubject = actualEmail.getSubject();
    String actualTemplateName = actualEmail.getTemplateName();
    Map<String, String> actualTemplateTokens = actualEmail.getTemplateTokens();

    // Assert
    assertEquals("Hello from the Dreaming Spires", actualSubject);
    assertEquals("Template Name", actualTemplateName);
    assertEquals("alice.liddell@example.org", actualEmail.getTo());
    assertEquals("jane.doe@example.org", actualFrom);
    assertEquals("jane.doe@example.org", actualFromEmail);
    assertTrue(actualTemplateTokens.isEmpty());
    assertSame(templateTokens, actualTemplateTokens);
  }
}
