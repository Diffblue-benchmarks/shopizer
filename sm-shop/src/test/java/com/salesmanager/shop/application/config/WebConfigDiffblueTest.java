package com.salesmanager.shop.application.config;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;

@ContextConfiguration(classes = {WebConfig.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class WebConfigDiffblueTest {
  @MockBean private LanguageArgumentResolver languageArgumentResolver;

  @MockBean private MerchantStoreArgumentResolver merchantStoreArgumentResolver;

  @Autowired private WebConfig webConfig;

  /**
   * Test {@link WebConfig#addArgumentResolvers(List)}.
   *
   * <p>Method under test: {@link WebConfig#addArgumentResolvers(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void WebConfig.addArgumentResolvers(List)"})
  public void testAddArgumentResolvers() {
    // Arrange
    ArrayList<HandlerMethodArgumentResolver> argumentResolvers = new ArrayList<>();

    // Act
    webConfig.addArgumentResolvers(argumentResolvers);

    // Assert
    assertEquals(2, argumentResolvers.size());
  }
}
