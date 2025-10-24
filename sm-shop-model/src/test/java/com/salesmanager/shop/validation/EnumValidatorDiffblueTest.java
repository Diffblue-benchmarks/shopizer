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

public class EnumValidatorDiffblueTest {
  /**
   * Test {@link EnumValidator#isValid(String, ConstraintValidatorContext)} with {@code String},
   * {@code ConstraintValidatorContext}.
   *
   * <ul>
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link EnumValidator#isValid(String, ConstraintValidatorContext)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean EnumValidator.isValid(String, ConstraintValidatorContext)"})
  public void testIsValidWithStringConstraintValidatorContext_thenReturnFalse() {
    // Arrange
    Enum annotation = mock(Enum.class);
    Class<java.lang.Enum> forNameResult = java.lang.Enum.class;
    org.mockito.Mockito.<Class<? extends java.lang.Enum<?>>>when(annotation.enumClass())
        .thenReturn((Class<java.lang.Enum<?>>) (Class) forNameResult);

    EnumValidator enumValidator = new EnumValidator();
    enumValidator.initialize(annotation);

    // Act
    boolean actualIsValidResult = enumValidator.isValid("42", null);

    // Assert
    verify(annotation).enumClass();
    assertFalse(actualIsValidResult);
  }
}
