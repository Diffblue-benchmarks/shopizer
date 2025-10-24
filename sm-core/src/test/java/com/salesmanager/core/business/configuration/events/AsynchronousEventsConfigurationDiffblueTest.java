package com.salesmanager.core.business.configuration.events;

import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.SimpleApplicationEventMulticaster;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {AsynchronousEventsConfiguration.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class AsynchronousEventsConfigurationDiffblueTest {
  @Autowired private AsynchronousEventsConfiguration asynchronousEventsConfiguration;

  /**
   * Test {@link AsynchronousEventsConfiguration#simpleApplicationEventMulticaster()}.
   *
   * <ul>
   *   <li>Given {@link AsynchronousEventsConfiguration}.
   * </ul>
   *
   * <p>Method under test: {@link
   * AsynchronousEventsConfiguration#simpleApplicationEventMulticaster()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.context.event.ApplicationEventMulticaster AsynchronousEventsConfiguration.simpleApplicationEventMulticaster()"
  })
  public void testSimpleApplicationEventMulticaster_givenAsynchronousEventsConfiguration() {
    // Arrange, Act and Assert
    assertTrue(
        asynchronousEventsConfiguration.simpleApplicationEventMulticaster()
            instanceof SimpleApplicationEventMulticaster);
  }

  /**
   * Test {@link AsynchronousEventsConfiguration#simpleApplicationEventMulticaster()}.
   *
   * <ul>
   *   <li>Given {@link AsynchronousEventsConfiguration} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link
   * AsynchronousEventsConfiguration#simpleApplicationEventMulticaster()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.context.event.ApplicationEventMulticaster AsynchronousEventsConfiguration.simpleApplicationEventMulticaster()"
  })
  public void testSimpleApplicationEventMulticaster_givenAsynchronousEventsConfiguration2() {
    // Arrange, Act and Assert
    assertTrue(
        new AsynchronousEventsConfiguration().simpleApplicationEventMulticaster()
            instanceof SimpleApplicationEventMulticaster);
  }
}
