package com.salesmanager.core.business.configuration.db;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.system.credentials.DbCredentials;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.core.env.Environment;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {DbConfig.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class DbConfigDiffblueTest {
  @Autowired private DbConfig dbConfig;

  @MockBean private Environment environment;

  /**
   * Test {@link DbConfig#dbCredentials()}.
   *
   * <p>Method under test: {@link DbConfig#dbCredentials()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"DbCredentials DbConfig.dbCredentials()"})
  public void testDbCredentials() {
    // Arrange
    when(environment.getProperty(Mockito.<String>any())).thenReturn("Property");

    // Act
    DbCredentials actualDbCredentialsResult = dbConfig.dbCredentials();

    // Assert
    verify(environment, atLeast(1)).getProperty(Mockito.<String>any());
    assertEquals("Property", actualDbCredentialsResult.getPassword());
    assertEquals("Property", actualDbCredentialsResult.getUserName());
  }

  /**
   * Test new {@link DbConfig} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link DbConfig}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void DbConfig.<init>()"})
  public void testNewDbConfig() {
    // Arrange, Act and Assert
    assertNull(new DbConfig().env);
  }
}
