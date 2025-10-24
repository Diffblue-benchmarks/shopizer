package com.salesmanager.core.business.modules.email;

import static org.junit.Assert.assertThrows;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.HashMap;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {EmailComponent.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class EmailComponentDiffblueTest {
  @Autowired private EmailComponent emailComponent;

  @MockBean private EmailModule emailModule;

  /**
   * Test {@link EmailComponent#send(Email)}.
   *
   * <p>Method under test: {@link EmailComponent#send(Email)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void EmailComponent.send(Email)"})
  public void testSend() throws Exception {
    // Arrange
    Email email = new Email();
    email.setFrom("jane.doe@example.org");
    email.setFromEmail("jane.doe@example.org");
    email.setSubject("Hello from the Dreaming Spires");
    email.setTemplateName("Template Name");
    email.setTemplateTokens(new HashMap<>());
    email.setTo("alice.liddell@example.org");

    // Act and Assert
    assertThrows(Exception.class, () -> emailComponent.send(email));
  }
}
