package com.salesmanager.shop.store.api.v1.configurations;

import static org.junit.Assert.assertThrows;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CacheApiDiffblueTest {
  /**
   * Test {@link CacheApi#clearCache(String, String)}.
   *
   * <p>Method under test: {@link CacheApi#clearCache(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"org.springframework.http.ResponseEntity CacheApi.clearCache(String, String)"})
  public void testClearCache() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange, Act and Assert
    assertThrows(
        ServiceRuntimeException.class, () -> new CacheApi().clearCache("Store Code", "Cache Key"));
  }
}
