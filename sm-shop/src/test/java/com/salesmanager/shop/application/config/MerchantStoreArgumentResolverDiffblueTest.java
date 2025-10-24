package com.salesmanager.shop.application.config;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import com.salesmanager.shop.store.api.exception.UnauthorizedException;
import com.salesmanager.shop.store.controller.store.facade.StoreFacade;
import com.salesmanager.shop.store.controller.user.facade.UserFacade;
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

@ContextConfiguration(classes = {MerchantStoreArgumentResolver.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class MerchantStoreArgumentResolverDiffblueTest {
  @Autowired private MerchantStoreArgumentResolver merchantStoreArgumentResolver;

  @MockBean private StoreFacade storeFacade;

  @MockBean private UserFacade userFacade;

  /**
   * Test {@link MerchantStoreArgumentResolver#supportsParameter(MethodParameter)}.
   *
   * <ul>
   *   <li>Given {@code Object}.
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreArgumentResolver#supportsParameter(MethodParameter)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean MerchantStoreArgumentResolver.supportsParameter(MethodParameter)"})
  public void testSupportsParameter_givenJavaLangObject_thenReturnFalse() {
    // Arrange
    MethodParameter parameter = mock(MethodParameter.class);
    Class<Object> forNameResult = Object.class;
    Mockito.<Class<?>>when(parameter.getParameterType()).thenReturn(forNameResult);

    // Act
    boolean actualSupportsParameterResult =
        merchantStoreArgumentResolver.supportsParameter(parameter);

    // Assert
    verify(parameter).getParameterType();
    assertFalse(actualSupportsParameterResult);
  }

  /**
   * Test {@link MerchantStoreArgumentResolver#supportsParameter(MethodParameter)}.
   *
   * <ul>
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreArgumentResolver#supportsParameter(MethodParameter)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean MerchantStoreArgumentResolver.supportsParameter(MethodParameter)"})
  public void testSupportsParameter_thenReturnTrue() {
    // Arrange
    MethodParameter parameter = mock(MethodParameter.class);
    Class<MerchantStore> forNameResult = MerchantStore.class;
    Mockito.<Class<?>>when(parameter.getParameterType()).thenReturn(forNameResult);

    // Act
    boolean actualSupportsParameterResult =
        merchantStoreArgumentResolver.supportsParameter(parameter);

    // Assert
    verify(parameter).getParameterType();
    assertTrue(actualSupportsParameterResult);
  }

  /**
   * Test {@link MerchantStoreArgumentResolver#resolveArgument(MethodParameter,
   * ModelAndViewContainer, NativeWebRequest, WebDataBinderFactory)}.
   *
   * <ul>
   *   <li>Then throw {@link UnauthorizedException}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreArgumentResolver#resolveArgument(MethodParameter,
   * ModelAndViewContainer, NativeWebRequest, WebDataBinderFactory)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Object MerchantStoreArgumentResolver.resolveArgument(MethodParameter, ModelAndViewContainer, NativeWebRequest, WebDataBinderFactory)"
  })
  public void testResolveArgument_thenThrowUnauthorizedException() throws Exception {
    // Arrange
    when(storeFacade.get(Mockito.<String>any())).thenThrow(new UnauthorizedException());
    ModelAndViewContainer mavContainer = new ModelAndViewContainer();

    // Act and Assert
    assertThrows(
        UnauthorizedException.class,
        () ->
            merchantStoreArgumentResolver.resolveArgument(
                null,
                mavContainer,
                new ServletWebRequest(
                    new XssHttpServletRequestWrapper(new MockHttpServletRequest())),
                mock(WebDataBinderFactory.class)));
    verify(storeFacade).get("DEFAULT");
  }
}
