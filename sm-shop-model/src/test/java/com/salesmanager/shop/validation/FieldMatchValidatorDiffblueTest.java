package com.salesmanager.shop.validation;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.beans.IntrospectionException;
import java.lang.reflect.InvocationTargetException;
import javax.validation.ConstraintValidatorContext;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class FieldMatchValidatorDiffblueTest {
  @Mock private BeanUtils beanUtils;

  @InjectMocks private FieldMatchValidator fieldMatchValidator;

  /**
   * Test {@link FieldMatchValidator#initialize(FieldMatch)} with {@code FieldMatch}.
   *
   * <p>Method under test: {@link FieldMatchValidator#initialize(FieldMatch)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void FieldMatchValidator.initialize(FieldMatch)"})
  public void testInitializeWithFieldMatch() {
    // Arrange
    FieldMatchValidator fieldMatchValidator = new FieldMatchValidator();

    FieldMatch constraintAnnotation = mock(FieldMatch.class);
    when(constraintAnnotation.first()).thenReturn("First");
    when(constraintAnnotation.second()).thenReturn("Second");

    // Act
    fieldMatchValidator.initialize(constraintAnnotation);

    // Assert
    verify(constraintAnnotation).first();
    verify(constraintAnnotation).second();
  }

  /**
   * Test {@link FieldMatchValidator#isValid(Object, ConstraintValidatorContext)}.
   *
   * <ul>
   *   <li>Given {@link BeanUtils} {@link BeanUtils#getPropertyValue(Object, String)} return {@code
   *       null}.
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link FieldMatchValidator#isValid(Object, ConstraintValidatorContext)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean FieldMatchValidator.isValid(Object, ConstraintValidatorContext)"})
  public void testIsValid_givenBeanUtilsGetPropertyValueReturnNull_thenReturnTrue()
      throws IntrospectionException,
          IllegalAccessException,
          IllegalArgumentException,
          InvocationTargetException {
    // Arrange
    when(beanUtils.getPropertyValue(Mockito.<Object>any(), Mockito.<String>any())).thenReturn(null);

    // Act
    boolean actualIsValidResult = fieldMatchValidator.isValid("Value", null);

    // Assert
    verify(beanUtils, atLeast(1)).getPropertyValue(isA(Object.class), isNull());
    assertTrue(actualIsValidResult);
  }

  /**
   * Test {@link FieldMatchValidator#isValid(Object, ConstraintValidatorContext)}.
   *
   * <ul>
   *   <li>Given {@link BeanUtils} {@link BeanUtils#getPropertyValue(Object, String)} return {@code
   *       Property Value}.
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link FieldMatchValidator#isValid(Object, ConstraintValidatorContext)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean FieldMatchValidator.isValid(Object, ConstraintValidatorContext)"})
  public void testIsValid_givenBeanUtilsGetPropertyValueReturnPropertyValue_thenReturnTrue()
      throws IntrospectionException,
          IllegalAccessException,
          IllegalArgumentException,
          InvocationTargetException {
    // Arrange
    when(beanUtils.getPropertyValue(Mockito.<Object>any(), Mockito.<String>any()))
        .thenReturn("Property Value");

    // Act
    boolean actualIsValidResult = fieldMatchValidator.isValid("Value", null);

    // Assert
    verify(beanUtils, atLeast(1)).getPropertyValue(isA(Object.class), isNull());
    assertTrue(actualIsValidResult);
  }

  /**
   * Test {@link FieldMatchValidator#isValid(Object, ConstraintValidatorContext)}.
   *
   * <ul>
   *   <li>Given {@link FieldMatchValidator} (default constructor).
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link FieldMatchValidator#isValid(Object, ConstraintValidatorContext)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean FieldMatchValidator.isValid(Object, ConstraintValidatorContext)"})
  public void testIsValid_givenFieldMatchValidator_thenReturnFalse() {
    // Arrange, Act and Assert
    assertFalse(new FieldMatchValidator().isValid("Value", null));
  }
}
