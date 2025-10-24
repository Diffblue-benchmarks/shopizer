package com.salesmanager.shop.application.config;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {AsyncConfig.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class AsyncConfigDiffblueTest {
  @Autowired private AsyncConfig asyncConfig;

  /**
   * Test {@link AsyncConfig#getAsyncExecutor()}.
   *
   * <p>Method under test: {@link AsyncConfig#getAsyncExecutor()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Executor AsyncConfig.getAsyncExecutor()"})
  public void testGetAsyncExecutor() {
    // Arrange and Act
    Executor actualAsyncExecutor = asyncConfig.getAsyncExecutor();
    actualAsyncExecutor.execute(mock(Runnable.class));

    // Assert
    assertTrue(actualAsyncExecutor instanceof ThreadPoolExecutor);
    assertEquals(1, ((ThreadPoolExecutor) actualAsyncExecutor).getLargestPoolSize());
    assertEquals(1, ((ThreadPoolExecutor) actualAsyncExecutor).getPoolSize());
    assertEquals(1L, ((ThreadPoolExecutor) actualAsyncExecutor).getTaskCount());
    assertEquals(5, ((ThreadPoolExecutor) actualAsyncExecutor).getCorePoolSize());
    assertEquals(5, ((ThreadPoolExecutor) actualAsyncExecutor).getMaximumPoolSize());
    assertFalse(((ThreadPoolExecutor) actualAsyncExecutor).isShutdown());
    assertTrue(((ThreadPoolExecutor) actualAsyncExecutor).getQueue().isEmpty());
  }
}
