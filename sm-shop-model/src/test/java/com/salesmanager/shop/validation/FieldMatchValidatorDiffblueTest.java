package com.salesmanager.shop.validation;

import static org.junit.Assert.assertFalse;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import javax.validation.ConstraintValidatorContext;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class FieldMatchValidatorDiffblueTest {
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
   * <p>Method under test: {@link FieldMatchValidator#isValid(Object, ConstraintValidatorContext)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean FieldMatchValidator.isValid(Object, ConstraintValidatorContext)"})
  public void testIsValid() {
    // Arrange, Act and Assert
    assertFalse(new FieldMatchValidator().isValid("Value", null));
  }
}
