package com.salesmanager.shop.model.shop;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContactFormDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ContactForm}
   *   <li>{@link ContactForm#setComment(String)}
   *   <li>{@link ContactForm#setEmail(String)}
   *   <li>{@link ContactForm#setName(String)}
   *   <li>{@link ContactForm#setSubject(String)}
   *   <li>{@link ContactForm#getComment()}
   *   <li>{@link ContactForm#getEmail()}
   *   <li>{@link ContactForm#getName()}
   *   <li>{@link ContactForm#getSubject()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContactForm.<init>()",
    "String ContactForm.getComment()",
    "String ContactForm.getEmail()",
    "String ContactForm.getName()",
    "String ContactForm.getSubject()",
    "void ContactForm.setComment(String)",
    "void ContactForm.setEmail(String)",
    "void ContactForm.setName(String)",
    "void ContactForm.setSubject(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ContactForm actualContactForm = new ContactForm();
    actualContactForm.setComment("Comment");
    actualContactForm.setEmail("jane.doe@example.org");
    actualContactForm.setName("Name");
    actualContactForm.setSubject("Hello from the Dreaming Spires");
    String actualComment = actualContactForm.getComment();
    String actualEmail = actualContactForm.getEmail();
    String actualName = actualContactForm.getName();

    // Assert
    assertEquals("Comment", actualComment);
    assertEquals("Hello from the Dreaming Spires", actualContactForm.getSubject());
    assertEquals("Name", actualName);
    assertEquals("jane.doe@example.org", actualEmail);
  }
}
