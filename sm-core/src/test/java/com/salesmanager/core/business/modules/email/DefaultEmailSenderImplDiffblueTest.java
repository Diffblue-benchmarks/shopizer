package com.salesmanager.core.business.modules.email;

import static org.junit.Assert.assertSame;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import freemarker.template.Configuration;
import java.util.HashMap;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {DefaultEmailSenderImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class DefaultEmailSenderImplDiffblueTest {
  @MockBean private Configuration configuration;

  @Autowired private DefaultEmailSenderImpl defaultEmailSenderImpl;

  @MockBean private JavaMailSender javaMailSender;

  /**
   * Test {@link DefaultEmailSenderImpl#send(Email)}.
   *
   * <p>Method under test: {@link DefaultEmailSenderImpl#send(Email)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void DefaultEmailSenderImpl.send(Email)"})
  public void testSend() throws Exception {
    // Arrange
    doNothing().when(javaMailSender).send(Mockito.<MimeMessagePreparator>any());

    Email email = new Email();
    email.setFrom("jane.doe@example.org");
    email.setFromEmail("jane.doe@example.org");
    email.setSubject("Hello from the Dreaming Spires");
    email.setTemplateName("Template Name");
    email.setTemplateTokens(new HashMap<>());
    email.setTo("alice.liddell@example.org");

    // Act
    defaultEmailSenderImpl.send(email);

    // Assert
    verify(javaMailSender).send(isA(MimeMessagePreparator.class));
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link DefaultEmailSenderImpl#setEmailConfig(EmailConfig)}
   *   <li>{@link DefaultEmailSenderImpl#setFreemarkerMailConfiguration(Configuration)}
   *   <li>{@link DefaultEmailSenderImpl#setMailSender(JavaMailSender)}
   *   <li>{@link DefaultEmailSenderImpl#getEmailConfig()}
   *   <li>{@link DefaultEmailSenderImpl#getFreemarkerMailConfiguration()}
   *   <li>{@link DefaultEmailSenderImpl#getMailSender()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "EmailConfig DefaultEmailSenderImpl.getEmailConfig()",
    "Configuration DefaultEmailSenderImpl.getFreemarkerMailConfiguration()",
    "JavaMailSender DefaultEmailSenderImpl.getMailSender()",
    "void DefaultEmailSenderImpl.setEmailConfig(EmailConfig)",
    "void DefaultEmailSenderImpl.setFreemarkerMailConfiguration(Configuration)",
    "void DefaultEmailSenderImpl.setMailSender(JavaMailSender)"
  })
  public void testGettersAndSetters() {
    // Arrange
    DefaultEmailSenderImpl defaultEmailSenderImpl = new DefaultEmailSenderImpl();
    EmailConfig emailConfig = new EmailConfig();

    // Act
    defaultEmailSenderImpl.setEmailConfig(emailConfig);
    Configuration freemarkerMailConfiguration = Configuration.getDefaultConfiguration();
    defaultEmailSenderImpl.setFreemarkerMailConfiguration(freemarkerMailConfiguration);
    JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
    defaultEmailSenderImpl.setMailSender(mailSender);
    EmailConfig actualEmailConfig = defaultEmailSenderImpl.getEmailConfig();
    Configuration actualFreemarkerMailConfiguration =
        defaultEmailSenderImpl.getFreemarkerMailConfiguration();

    // Assert
    assertSame(emailConfig, actualEmailConfig);
    assertSame(mailSender, defaultEmailSenderImpl.getMailSender());
    assertSame(freemarkerMailConfiguration, actualFreemarkerMailConfiguration);
  }
}
