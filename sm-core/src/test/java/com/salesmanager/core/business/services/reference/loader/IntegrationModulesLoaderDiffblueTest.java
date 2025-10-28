package com.salesmanager.core.business.services.reference.loader;

import static org.junit.Assert.assertThrows;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {IntegrationModulesLoader.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class IntegrationModulesLoaderDiffblueTest {
  @Autowired private IntegrationModulesLoader integrationModulesLoader;

  /**
   * Test {@link IntegrationModulesLoader#loadIntegrationModules(String)}.
   *
   * <ul>
   *   <li>When {@code /directory/foo.txt}.
   * </ul>
   *
   * <p>Method under test: {@link IntegrationModulesLoader#loadIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List IntegrationModulesLoader.loadIntegrationModules(String)"})
  public void testLoadIntegrationModules_whenDirectoryFooTxt() throws Exception {
    // Arrange, Act and Assert
    assertThrows(
        ServiceException.class,
        () -> integrationModulesLoader.loadIntegrationModules("/directory/foo.txt"));
  }

  /**
   * Test {@link IntegrationModulesLoader#loadIntegrationModules(String)}.
   *
   * <ul>
   *   <li>When empty string.
   * </ul>
   *
   * <p>Method under test: {@link IntegrationModulesLoader#loadIntegrationModules(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List IntegrationModulesLoader.loadIntegrationModules(String)"})
  public void testLoadIntegrationModules_whenEmptyString() throws Exception {
    // Arrange, Act and Assert
    assertThrows(ServiceException.class, () -> integrationModulesLoader.loadIntegrationModules(""));
  }
}
