package com.salesmanager.shop.utils;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpResponseException;
import com.google.api.client.http.HttpResponseException.Builder;
import com.salesmanager.core.business.utils.CacheUtils;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {WebApplicationCacheUtils.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class WebApplicationCacheUtilsDiffblueTest {
  @MockBean(name = "cache")
  private CacheUtils cacheUtils;

  @Autowired private WebApplicationCacheUtils webApplicationCacheUtils;

  /**
   * Test {@link WebApplicationCacheUtils#getFromCache(String)}.
   *
   * <ul>
   *   <li>Then return {@code From Cache}.
   * </ul>
   *
   * <p>Method under test: {@link WebApplicationCacheUtils#getFromCache(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Object WebApplicationCacheUtils.getFromCache(String)"})
  public void testGetFromCache_thenReturnFromCache() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn("From Cache");

    // Act
    Object actualFromCache = webApplicationCacheUtils.getFromCache("Key");

    // Assert
    verify(cacheUtils).getFromCache("Key");
    assertEquals("From Cache", actualFromCache);
  }

  /**
   * Test {@link WebApplicationCacheUtils#getFromCache(String)}.
   *
   * <ul>
   *   <li>Then throw {@link HttpResponseException}.
   * </ul>
   *
   * <p>Method under test: {@link WebApplicationCacheUtils#getFromCache(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Object WebApplicationCacheUtils.getFromCache(String)"})
  public void testGetFromCache_thenThrowHttpResponseException() throws Exception {
    // Arrange
    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    when(cacheUtils.getFromCache(Mockito.<String>any()))
        .thenThrow(
            setContentResult
                .setHeaders(new HttpHeaders())
                .setMessage("https://example.org/example")
                .setStatusCode(1)
                .setStatusMessage("https://example.org/example")
                .build());

    // Act and Assert
    assertThrows(HttpResponseException.class, () -> webApplicationCacheUtils.getFromCache("Key"));
    verify(cacheUtils).getFromCache("Key");
  }

  /**
   * Test {@link WebApplicationCacheUtils#putInCache(String, Object)}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#putInCache(Object, String)} does nothing.
   * </ul>
   *
   * <p>Method under test: {@link WebApplicationCacheUtils#putInCache(String, Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void WebApplicationCacheUtils.putInCache(String, Object)"})
  public void testPutInCache_givenBeanNameCachePutInCacheDoesNothing() throws Exception {
    // Arrange
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());

    // Act
    webApplicationCacheUtils.putInCache("Key", "Object");

    // Assert
    verify(cacheUtils).putInCache(isA(Object.class), eq("Key"));
  }

  /**
   * Test {@link WebApplicationCacheUtils#putInCache(String, Object)}.
   *
   * <ul>
   *   <li>Then throw {@link HttpResponseException}.
   * </ul>
   *
   * <p>Method under test: {@link WebApplicationCacheUtils#putInCache(String, Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void WebApplicationCacheUtils.putInCache(String, Object)"})
  public void testPutInCache_thenThrowHttpResponseException() throws Exception {
    // Arrange
    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    HttpResponseException httpResponseException =
        setContentResult
            .setHeaders(new HttpHeaders())
            .setMessage("https://example.org/example")
            .setStatusCode(1)
            .setStatusMessage("https://example.org/example")
            .build();
    doThrow(httpResponseException)
        .when(cacheUtils)
        .putInCache(Mockito.<Object>any(), Mockito.<String>any());

    // Act and Assert
    assertThrows(
        HttpResponseException.class, () -> webApplicationCacheUtils.putInCache("Key", "Object"));
    verify(cacheUtils).putInCache(isA(Object.class), eq("Key"));
  }
}
