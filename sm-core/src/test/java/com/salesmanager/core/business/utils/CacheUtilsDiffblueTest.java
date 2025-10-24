package com.salesmanager.core.business.utils;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.cache.Cache;
import org.springframework.cache.Cache.ValueWrapper;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {CacheUtils.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class CacheUtilsDiffblueTest {
  @MockBean(name = "serviceCache")
  private Cache cache;

  @Autowired private CacheUtils cacheUtils;

  /**
   * Test {@link CacheUtils#putInCache(Object, String)}.
   *
   * <p>Method under test: {@link CacheUtils#putInCache(Object, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CacheUtils.putInCache(Object, String)"})
  public void testPutInCache() throws Exception {
    // Arrange
    doNothing().when(cache).put(Mockito.<Object>any(), Mockito.<Object>any());

    // Act
    cacheUtils.putInCache("Object", "Key Name");

    // Assert
    verify(cache).put(isA(Object.class), isA(Object.class));
  }

  /**
   * Test {@link CacheUtils#getFromCache(String)}.
   *
   * <p>Method under test: {@link CacheUtils#getFromCache(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Object CacheUtils.getFromCache(String)"})
  public void testGetFromCache() throws Exception {
    // Arrange
    ValueWrapper valueWrapper = mock(ValueWrapper.class);
    when(valueWrapper.get()).thenReturn("Get");
    when(cache.get(Mockito.<Object>any())).thenReturn(valueWrapper);

    // Act
    Object actualFromCache = cacheUtils.getFromCache("Key Name");

    // Assert
    verify(cache).get(isA(Object.class));
    verify(valueWrapper).get();
    assertEquals("Get", actualFromCache);
  }

  /**
   * Test {@link CacheUtils#removeFromCache(String)}.
   *
   * <p>Method under test: {@link CacheUtils#removeFromCache(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CacheUtils.removeFromCache(String)"})
  public void testRemoveFromCache() throws Exception {
    // Arrange
    doNothing().when(cache).evict(Mockito.<Object>any());

    // Act
    cacheUtils.removeFromCache("Key Name");

    // Assert
    verify(cache).evict(isA(Object.class));
  }
}
