package com.salesmanager.core.business.utils;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.Properties;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {CoreConfiguration.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class CoreConfigurationDiffblueTest {
  @Autowired private CoreConfiguration coreConfiguration;

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link CoreConfiguration#setProperties(Properties)}
   *   <li>{@link CoreConfiguration#getProperties()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Properties CoreConfiguration.getProperties()",
    "void CoreConfiguration.setProperties(Properties)"
  })
  public void testGettersAndSetters() {
    // Arrange
    CoreConfiguration coreConfiguration = new CoreConfiguration();
    Properties properties = new Properties();

    // Act
    coreConfiguration.setProperties(properties);

    // Assert
    assertSame(properties, coreConfiguration.getProperties());
  }

  /**
   * Test {@link CoreConfiguration#getProperty(String)} with {@code propertyKey}.
   *
   * <p>Method under test: {@link CoreConfiguration#getProperty(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CoreConfiguration.getProperty(String)"})
  public void testGetPropertyWithPropertyKey() {
    // Arrange, Act and Assert
    assertNull(coreConfiguration.getProperty("Property Key"));
  }

  /**
   * Test {@link CoreConfiguration#getProperty(String, String)} with {@code propertyKey}, {@code
   * defaultValue}.
   *
   * <ul>
   *   <li>Given {@link CoreConfiguration}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link CoreConfiguration#getProperty(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CoreConfiguration.getProperty(String, String)"})
  public void testGetPropertyWithPropertyKeyDefaultValue_givenCoreConfiguration_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(coreConfiguration.getProperty("Property Key", "42"));
  }

  /**
   * Test {@link CoreConfiguration#getProperty(String, String)} with {@code propertyKey}, {@code
   * defaultValue}.
   *
   * <ul>
   *   <li>Then return {@code 42}.
   * </ul>
   *
   * <p>Method under test: {@link CoreConfiguration#getProperty(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CoreConfiguration.getProperty(String, String)"})
  public void testGetPropertyWithPropertyKeyDefaultValue_thenReturn42() {
    // Arrange
    CoreConfiguration coreConfiguration = new CoreConfiguration();
    coreConfiguration.properties = null;

    // Act and Assert
    assertEquals("42", coreConfiguration.getProperty("Property Key", "42"));
  }
}
