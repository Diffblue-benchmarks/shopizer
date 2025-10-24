package com.salesmanager.core.business.modules.email;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class EmailConfigDiffblueTest {
  /**
   * Test {@link EmailConfig#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link EmailConfig} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link EmailConfig#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String EmailConfig.toJSONString()"})
  public void testToJSONString_givenEmailConfig() {
    // Arrange, Act and Assert
    assertEquals(
        "{\"protocol\":null,\"password\":null,\"smtpAuth\":false,\"starttls\":false,\"port\":null,\"host\":null,\"username"
            + "\":null}",
        new EmailConfig().toJSONString());
  }

  /**
   * Test {@link EmailConfig#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link EmailConfig} (default constructor) SmtpAuth is {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link EmailConfig#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String EmailConfig.toJSONString()"})
  public void testToJSONString_givenEmailConfigSmtpAuthIsTrue() {
    // Arrange
    EmailConfig emailConfig = new EmailConfig();
    emailConfig.setSmtpAuth(true);

    // Act and Assert
    assertEquals(
        "{\"protocol\":null,\"password\":null,\"smtpAuth\":true,\"starttls\":false,\"port\":null,\"host\":null,\"username"
            + "\":null}",
        emailConfig.toJSONString());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link EmailConfig}
   *   <li>{@link EmailConfig#setEmailTemplatesPath(String)}
   *   <li>{@link EmailConfig#setHost(String)}
   *   <li>{@link EmailConfig#setPassword(String)}
   *   <li>{@link EmailConfig#setPort(String)}
   *   <li>{@link EmailConfig#setProtocol(String)}
   *   <li>{@link EmailConfig#setSmtpAuth(boolean)}
   *   <li>{@link EmailConfig#setStarttls(boolean)}
   *   <li>{@link EmailConfig#setUsername(String)}
   *   <li>{@link EmailConfig#getEmailTemplatesPath()}
   *   <li>{@link EmailConfig#getHost()}
   *   <li>{@link EmailConfig#getPassword()}
   *   <li>{@link EmailConfig#getPort()}
   *   <li>{@link EmailConfig#getProtocol()}
   *   <li>{@link EmailConfig#getUsername()}
   *   <li>{@link EmailConfig#isSmtpAuth()}
   *   <li>{@link EmailConfig#isStarttls()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EmailConfig.<init>()",
    "String EmailConfig.getEmailTemplatesPath()",
    "String EmailConfig.getHost()",
    "String EmailConfig.getPassword()",
    "String EmailConfig.getPort()",
    "String EmailConfig.getProtocol()",
    "String EmailConfig.getUsername()",
    "boolean EmailConfig.isSmtpAuth()",
    "boolean EmailConfig.isStarttls()",
    "void EmailConfig.setEmailTemplatesPath(String)",
    "void EmailConfig.setHost(String)",
    "void EmailConfig.setPassword(String)",
    "void EmailConfig.setPort(String)",
    "void EmailConfig.setProtocol(String)",
    "void EmailConfig.setSmtpAuth(boolean)",
    "void EmailConfig.setStarttls(boolean)",
    "void EmailConfig.setUsername(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    EmailConfig actualEmailConfig = new EmailConfig();
    actualEmailConfig.setEmailTemplatesPath("jane.doe@example.org");
    actualEmailConfig.setHost("localhost");
    actualEmailConfig.setPassword("iloveyou");
    actualEmailConfig.setPort("Port");
    actualEmailConfig.setProtocol("Protocol");
    actualEmailConfig.setSmtpAuth(true);
    actualEmailConfig.setStarttls(true);
    actualEmailConfig.setUsername("janedoe");
    String actualEmailTemplatesPath = actualEmailConfig.getEmailTemplatesPath();
    String actualHost = actualEmailConfig.getHost();
    String actualPassword = actualEmailConfig.getPassword();
    String actualPort = actualEmailConfig.getPort();
    String actualProtocol = actualEmailConfig.getProtocol();
    String actualUsername = actualEmailConfig.getUsername();
    boolean actualIsSmtpAuthResult = actualEmailConfig.isSmtpAuth();

    // Assert
    assertEquals("Port", actualPort);
    assertEquals("Protocol", actualProtocol);
    assertEquals("iloveyou", actualPassword);
    assertEquals("jane.doe@example.org", actualEmailTemplatesPath);
    assertEquals("janedoe", actualUsername);
    assertEquals("localhost", actualHost);
    assertTrue(actualIsSmtpAuthResult);
    assertTrue(actualEmailConfig.isStarttls());
  }
}
