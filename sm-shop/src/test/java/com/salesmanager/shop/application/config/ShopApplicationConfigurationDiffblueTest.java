package com.salesmanager.shop.application.config;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.databind.MappingJsonFactory;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.deser.DefaultDeserializationContext;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker.Std;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
import com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver;
import com.fasterxml.jackson.databind.ser.BeanSerializerFactory;
import com.fasterxml.jackson.databind.ser.DefaultSerializerProvider;
import com.fasterxml.jackson.databind.ser.DefaultSerializerProvider.Impl;
import com.fasterxml.jackson.databind.util.StdDateFormat;
import com.salesmanager.shop.filter.XssFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.data.web.ProjectingJackson2HttpMessageConverter;
import org.springframework.http.converter.ByteArrayHttpMessageConverter;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;

public class ShopApplicationConfigurationDiffblueTest {
  /**
   * Test {@link ShopApplicationConfiguration#croseSiteFilter()}.
   *
   * <p>Method under test: {@link ShopApplicationConfiguration#croseSiteFilter()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"FilterRegistrationBean ShopApplicationConfiguration.croseSiteFilter()"})
  public void testCroseSiteFilter() {
    // Arrange and Act
    FilterRegistrationBean<XssFilter> actualCroseSiteFilterResult =
        new ShopApplicationConfiguration().croseSiteFilter();

    // Assert
    Collection<String> servletNames = actualCroseSiteFilterResult.getServletNames();
    assertTrue(servletNames instanceof Set);
    Collection<ServletRegistrationBean<?>> servletRegistrationBeans =
        actualCroseSiteFilterResult.getServletRegistrationBeans();
    assertTrue(servletRegistrationBeans instanceof Set);
    Collection<String> urlPatterns = actualCroseSiteFilterResult.getUrlPatterns();
    assertEquals(3, urlPatterns.size());
    assertTrue(urlPatterns instanceof Set);
    assertFalse(actualCroseSiteFilterResult.isMatchAfter());
    assertTrue(urlPatterns.contains("/api/**"));
    assertTrue(urlPatterns.contains("/customer/**"));
    assertTrue(urlPatterns.contains("/shop/**"));
    assertTrue(servletNames.isEmpty());
    assertTrue(servletRegistrationBeans.isEmpty());
    assertTrue(actualCroseSiteFilterResult.getInitParameters().isEmpty());
    assertTrue(actualCroseSiteFilterResult.isAsyncSupported());
    assertTrue(actualCroseSiteFilterResult.isEnabled());
    assertEquals(Integer.MAX_VALUE, actualCroseSiteFilterResult.getOrder());
  }

  /**
   * Test {@link ShopApplicationConfiguration#configureMessageConverters(List)}.
   *
   * <ul>
   *   <li>Then {@link ArrayList#ArrayList()} size is two.
   * </ul>
   *
   * <p>Method under test: {@link ShopApplicationConfiguration#configureMessageConverters(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShopApplicationConfiguration.configureMessageConverters(List)"})
  public void testConfigureMessageConverters_thenArrayListSizeIsTwo() {
    // Arrange
    ShopApplicationConfiguration shopApplicationConfiguration = new ShopApplicationConfiguration();

    ArrayList<HttpMessageConverter<?>> converters = new ArrayList<>();
    ProjectingJackson2HttpMessageConverter projectingJackson2HttpMessageConverter =
        new ProjectingJackson2HttpMessageConverter();
    converters.add(projectingJackson2HttpMessageConverter);

    // Act
    shopApplicationConfiguration.configureMessageConverters(converters);

    // Assert
    assertEquals(2, converters.size());
    HttpMessageConverter<?> getResult = converters.get(1);
    assertTrue(getResult instanceof MappingJackson2HttpMessageConverter);
    assertNull(((MappingJackson2HttpMessageConverter) getResult).getDefaultCharset());
    assertSame(projectingJackson2HttpMessageConverter, converters.get(0));
  }

  /**
   * Test {@link ShopApplicationConfiguration#configureMessageConverters(List)}.
   *
   * <ul>
   *   <li>When {@link ArrayList#ArrayList()}.
   *   <li>Then {@link ArrayList#ArrayList()} size is one.
   * </ul>
   *
   * <p>Method under test: {@link ShopApplicationConfiguration#configureMessageConverters(List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShopApplicationConfiguration.configureMessageConverters(List)"})
  public void testConfigureMessageConverters_whenArrayList_thenArrayListSizeIsOne() {
    // Arrange
    ShopApplicationConfiguration shopApplicationConfiguration = new ShopApplicationConfiguration();
    ArrayList<HttpMessageConverter<?>> converters = new ArrayList<>();

    // Act
    shopApplicationConfiguration.configureMessageConverters(converters);

    // Assert
    assertEquals(1, converters.size());
    HttpMessageConverter<?> getResult = converters.get(0);
    ObjectMapper objectMapper = ((MappingJackson2HttpMessageConverter) getResult).getObjectMapper();
    JsonFactory factory = objectMapper.getFactory();
    assertTrue(factory instanceof MappingJsonFactory);
    assertTrue(
        objectMapper.getDeserializationContext() instanceof DefaultDeserializationContext.Impl);
    assertTrue(objectMapper.getVisibilityChecker() instanceof Std);
    assertTrue(objectMapper.getPolymorphicTypeValidator() instanceof LaissezFaireSubTypeValidator);
    assertTrue(objectMapper.getSubtypeResolver() instanceof StdSubtypeResolver);
    assertTrue(objectMapper.getSerializerFactory() instanceof BeanSerializerFactory);
    assertTrue(objectMapper.getSerializerProvider() instanceof Impl);
    assertTrue(objectMapper.getSerializerProviderInstance() instanceof Impl);
    assertTrue(objectMapper.getDateFormat() instanceof StdDateFormat);
    assertTrue(getResult instanceof MappingJackson2HttpMessageConverter);
    assertNull(objectMapper.getInjectableValues());
    assertNull(objectMapper.getPropertyNamingStrategy());
    assertNull(((MappingJackson2HttpMessageConverter) getResult).getDefaultCharset());
    assertEquals(1, objectMapper.getRegisteredModuleIds().size());
    assertEquals(2, getResult.getSupportedMediaTypes().size());
    assertSame(factory, objectMapper.getJsonFactory());
  }

  /**
   * Test {@link ShopApplicationConfiguration#byteArrayHttpMessageConverter()}.
   *
   * <p>Method under test: {@link ShopApplicationConfiguration#byteArrayHttpMessageConverter()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ByteArrayHttpMessageConverter ShopApplicationConfiguration.byteArrayHttpMessageConverter()"
  })
  public void testByteArrayHttpMessageConverter() {
    // Arrange and Act
    ByteArrayHttpMessageConverter actualByteArrayHttpMessageConverterResult =
        new ShopApplicationConfiguration().byteArrayHttpMessageConverter();

    // Assert
    assertNull(actualByteArrayHttpMessageConverterResult.getDefaultCharset());
    assertEquals(4, actualByteArrayHttpMessageConverterResult.getSupportedMediaTypes().size());
  }

  /**
   * Test {@link ShopApplicationConfiguration#localeChangeInterceptor()}.
   *
   * <p>Method under test: {@link ShopApplicationConfiguration#localeChangeInterceptor()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "LocaleChangeInterceptor ShopApplicationConfiguration.localeChangeInterceptor()"
  })
  public void testLocaleChangeInterceptor() {
    // Arrange and Act
    LocaleChangeInterceptor actualLocaleChangeInterceptorResult =
        new ShopApplicationConfiguration().localeChangeInterceptor();

    // Assert
    assertEquals("locale", actualLocaleChangeInterceptorResult.getParamName());
    assertNull(actualLocaleChangeInterceptorResult.getHttpMethods());
    assertFalse(actualLocaleChangeInterceptorResult.isIgnoreInvalidLocale());
    assertTrue(actualLocaleChangeInterceptorResult.isLanguageTagCompliant());
  }

  /**
   * Test {@link ShopApplicationConfiguration#localeResolver()}.
   *
   * <p>Method under test: {@link ShopApplicationConfiguration#localeResolver()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.web.servlet.i18n.SessionLocaleResolver ShopApplicationConfiguration.localeResolver()"
  })
  public void testLocaleResolver() {
    // Arrange, Act and Assert
    assertNull(new ShopApplicationConfiguration().localeResolver().getDefaultTimeZone());
  }

  /**
   * Test {@link ShopApplicationConfiguration#messageSource()}.
   *
   * <p>Method under test: {@link ShopApplicationConfiguration#messageSource()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReloadableResourceBundleMessageSource ShopApplicationConfiguration.messageSource()"
  })
  public void testMessageSource() {
    // Arrange and Act
    ReloadableResourceBundleMessageSource actualMessageSourceResult =
        new ShopApplicationConfiguration().messageSource();

    // Assert
    assertNull(actualMessageSourceResult.getParentMessageSource());
    Set<String> basenameSet = actualMessageSourceResult.getBasenameSet();
    assertEquals(4, basenameSet.size());
    assertTrue(basenameSet.contains("classpath:bundles/messages"));
    assertTrue(basenameSet.contains("classpath:bundles/payment"));
    assertTrue(basenameSet.contains("classpath:bundles/shipping"));
    assertTrue(basenameSet.contains("classpath:bundles/shopizer"));
  }
}
