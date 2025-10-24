package com.salesmanager.shop.utils;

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
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {AppConfiguration.class})
@DirtiesContext(classMode = ClassMode.AFTER_EACH_TEST_METHOD)
@RunWith(SpringJUnit4ClassRunner.class)
public class AppConfigurationDiffblueTest {
  @Autowired private AppConfiguration appConfiguration;

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link AppConfiguration#setProperties(Properties)}
   *   <li>{@link AppConfiguration#getProperties()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Properties AppConfiguration.getProperties()",
    "void AppConfiguration.setProperties(Properties)"
  })
  public void testGettersAndSetters() {
    // Arrange
    AppConfiguration appConfiguration = new AppConfiguration();
    Properties properties = new Properties();

    // Act
    appConfiguration.setProperties(properties);

    // Assert
    assertSame(properties, appConfiguration.getProperties());
  }

  /**
   * Test {@link AppConfiguration#getProperty(String)}.
   *
   * <ul>
   *   <li>Given {@link AppConfiguration} Properties is {@link Properties#Properties()}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link AppConfiguration#getProperty(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AppConfiguration.getProperty(String)"})
  public void testGetProperty_givenAppConfigurationPropertiesIsProperties_thenReturnNull() {
    // Arrange
    appConfiguration.setProperties(new Properties());

    // Act and Assert
    assertNull(appConfiguration.getProperty("Property Key"));
  }

  /**
   * Test {@link AppConfiguration#getProperty(String)}.
   *
   * <ul>
   *   <li>Given {@link AppConfiguration}.
   *   <li>When {@code Property Key}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link AppConfiguration#getProperty(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AppConfiguration.getProperty(String)"})
  public void testGetProperty_givenAppConfiguration_whenPropertyKey_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(appConfiguration.getProperty("Property Key"));
  }
}
