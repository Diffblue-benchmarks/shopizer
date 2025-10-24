package com.salesmanager.core.business.configuration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import modules.commons.search.configuration.Credentials;
import modules.commons.search.configuration.SearchHost;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ApplicationSearchConfigurationDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ApplicationSearchConfiguration#setClusterName(String)}
   *   <li>{@link ApplicationSearchConfiguration#setCredentials(Credentials)}
   *   <li>{@link ApplicationSearchConfiguration#setHost(List)}
   *   <li>{@link ApplicationSearchConfiguration#setSearchLanguages(List)}
   *   <li>{@link ApplicationSearchConfiguration#getClusterName()}
   *   <li>{@link ApplicationSearchConfiguration#getCredentials()}
   *   <li>{@link ApplicationSearchConfiguration#getHost()}
   *   <li>{@link ApplicationSearchConfiguration#getSearchLanguages()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String ApplicationSearchConfiguration.getClusterName()",
    "Credentials ApplicationSearchConfiguration.getCredentials()",
    "List ApplicationSearchConfiguration.getHost()",
    "List ApplicationSearchConfiguration.getSearchLanguages()",
    "void ApplicationSearchConfiguration.setClusterName(String)",
    "void ApplicationSearchConfiguration.setCredentials(Credentials)",
    "void ApplicationSearchConfiguration.setHost(List)",
    "void ApplicationSearchConfiguration.setSearchLanguages(List)"
  })
  public void testGettersAndSetters() {
    // Arrange
    ApplicationSearchConfiguration applicationSearchConfiguration =
        new ApplicationSearchConfiguration();

    // Act
    applicationSearchConfiguration.setClusterName("Cluster Name");
    Credentials credentials = new Credentials();
    credentials.setPassword("iloveyou");
    credentials.setUserName("janedoe");
    applicationSearchConfiguration.setCredentials(credentials);
    ArrayList<SearchHost> host = new ArrayList<>();
    applicationSearchConfiguration.setHost(host);
    ArrayList<String> searchLanguages = new ArrayList<>();
    applicationSearchConfiguration.setSearchLanguages(searchLanguages);
    String actualClusterName = applicationSearchConfiguration.getClusterName();
    Credentials actualCredentials = applicationSearchConfiguration.getCredentials();
    List<SearchHost> actualHost = applicationSearchConfiguration.getHost();
    List<String> actualSearchLanguages = applicationSearchConfiguration.getSearchLanguages();

    // Assert
    assertEquals("Cluster Name", actualClusterName);
    assertTrue(actualHost.isEmpty());
    assertTrue(actualSearchLanguages.isEmpty());
    assertSame(host, actualHost);
    assertSame(searchLanguages, actualSearchLanguages);
    assertSame(credentials, actualCredentials);
  }
}
