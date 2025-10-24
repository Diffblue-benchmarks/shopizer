package com.salesmanager.shop.application.config;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import com.salesmanager.shop.utils.LanguageUtils;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.core.MethodParameter;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.method.support.ModelAndViewContainer;

@ContextConfiguration(classes = {LanguageArgumentResolver.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class LanguageArgumentResolverDiffblueTest {
  @Autowired private LanguageArgumentResolver languageArgumentResolver;

  @MockBean private LanguageUtils languageUtils;

  /**
   * Test {@link LanguageArgumentResolver#supportsParameter(MethodParameter)}.
   *
   * <ul>
   *   <li>Given {@code Object}.
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageArgumentResolver#supportsParameter(MethodParameter)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean LanguageArgumentResolver.supportsParameter(MethodParameter)"})
  public void testSupportsParameter_givenJavaLangObject_thenReturnFalse() {
    // Arrange
    MethodParameter parameter = mock(MethodParameter.class);
    Class<Object> forNameResult = Object.class;
    Mockito.<Class<?>>when(parameter.getParameterType()).thenReturn(forNameResult);

    // Act
    boolean actualSupportsParameterResult = languageArgumentResolver.supportsParameter(parameter);

    // Assert
    verify(parameter).getParameterType();
    assertFalse(actualSupportsParameterResult);
  }

  /**
   * Test {@link LanguageArgumentResolver#supportsParameter(MethodParameter)}.
   *
   * <ul>
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageArgumentResolver#supportsParameter(MethodParameter)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean LanguageArgumentResolver.supportsParameter(MethodParameter)"})
  public void testSupportsParameter_thenReturnTrue() {
    // Arrange
    MethodParameter parameter = mock(MethodParameter.class);
    Class<Language> forNameResult = Language.class;
    Mockito.<Class<?>>when(parameter.getParameterType()).thenReturn(forNameResult);

    // Act
    boolean actualSupportsParameterResult = languageArgumentResolver.supportsParameter(parameter);

    // Assert
    verify(parameter).getParameterType();
    assertTrue(actualSupportsParameterResult);
  }

  /**
   * Test {@link LanguageArgumentResolver#resolveArgument(MethodParameter, ModelAndViewContainer,
   * NativeWebRequest, WebDataBinderFactory)}.
   *
   * <ul>
   *   <li>Then return {@link Language#Language()}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageArgumentResolver#resolveArgument(MethodParameter,
   * ModelAndViewContainer, NativeWebRequest, WebDataBinderFactory)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Object LanguageArgumentResolver.resolveArgument(MethodParameter, ModelAndViewContainer, NativeWebRequest, WebDataBinderFactory)"
  })
  public void testResolveArgument_thenReturnLanguage() throws Exception {
    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    when(languageUtils.getRESTLanguage(
            Mockito.<HttpServletRequest>any(), Mockito.<NativeWebRequest>any()))
        .thenReturn(language);
    ModelAndViewContainer mavContainer = new ModelAndViewContainer();

    // Act
    Object actualResolveArgumentResult =
        languageArgumentResolver.resolveArgument(
            null,
            mavContainer,
            new ServletWebRequest(new XssHttpServletRequestWrapper(new MockHttpServletRequest())),
            mock(WebDataBinderFactory.class));

    // Assert
    verify(languageUtils)
        .getRESTLanguage(isA(HttpServletRequest.class), isA(NativeWebRequest.class));
    assertSame(language, actualResolveArgumentResult);
  }
}
