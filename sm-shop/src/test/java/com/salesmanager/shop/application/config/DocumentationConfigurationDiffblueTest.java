package com.salesmanager.shop.application.config;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

@ContextConfiguration(classes = {DocumentationConfiguration.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class DocumentationConfigurationDiffblueTest {
  @Autowired private DocumentationConfiguration documentationConfiguration;

  /**
   * Test {@link DocumentationConfiguration#api()}.
   *
   * <ul>
   *   <li>Given {@link DocumentationConfiguration}.
   * </ul>
   *
   * <p>Method under test: {@link DocumentationConfiguration#api()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Docket DocumentationConfiguration.api()"})
  public void testApi_givenDocumentationConfiguration() {
    // Arrange and Act
    Docket actualApiResult = documentationConfiguration.api();

    // Assert
    DocumentationType documentationType = actualApiResult.getDocumentationType();
    assertEquals("2.0", documentationType.getVersion());
    MediaType mediaType = documentationType.getMediaType();
    assertEquals("application", mediaType.getType());
    assertEquals("default", actualApiResult.getGroupName());
    assertEquals("json", mediaType.getSubtype());
    assertEquals("swagger", documentationType.getName());
    assertNull(mediaType.getSubtypeSuffix());
    assertNull(mediaType.getCharset());
    assertEquals(1.0d, mediaType.getQualityValue(), 0.0);
    assertFalse(mediaType.isWildcardType());
    assertTrue(mediaType.getParameters().isEmpty());
    assertTrue(mediaType.isConcrete());
    assertTrue(actualApiResult.isEnabled());
  }

  /**
   * Test {@link DocumentationConfiguration#api()}.
   *
   * <ul>
   *   <li>Given {@link DocumentationConfiguration} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link DocumentationConfiguration#api()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Docket DocumentationConfiguration.api()"})
  public void testApi_givenDocumentationConfiguration2() {
    // Arrange and Act
    Docket actualApiResult = new DocumentationConfiguration().api();

    // Assert
    DocumentationType documentationType = actualApiResult.getDocumentationType();
    assertEquals("2.0", documentationType.getVersion());
    MediaType mediaType = documentationType.getMediaType();
    assertEquals("application", mediaType.getType());
    assertEquals("default", actualApiResult.getGroupName());
    assertEquals("json", mediaType.getSubtype());
    assertEquals("swagger", documentationType.getName());
    assertNull(mediaType.getSubtypeSuffix());
    assertNull(mediaType.getCharset());
    assertEquals(1.0d, mediaType.getQualityValue(), 0.0);
    assertFalse(mediaType.isWildcardType());
    assertTrue(mediaType.getParameters().isEmpty());
    assertTrue(mediaType.isConcrete());
    assertTrue(actualApiResult.isEnabled());
  }
}
