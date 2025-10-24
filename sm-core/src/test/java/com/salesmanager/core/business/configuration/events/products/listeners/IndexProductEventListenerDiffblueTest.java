package com.salesmanager.core.business.configuration.events.products.listeners;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.configuration.events.products.DeleteProductAttributeEvent;
import com.salesmanager.core.business.configuration.events.products.DeleteProductEvent;
import com.salesmanager.core.business.configuration.events.products.DeleteProductVariantEvent;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.attribute.ProductAttribute;
import com.salesmanager.core.model.catalog.product.variant.ProductVariant;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class IndexProductEventListenerDiffblueTest {
  /**
   * Test {@link IndexProductEventListener#deleteProduct(DeleteProductEvent)}.
   *
   * <ul>
   *   <li>Given {@link RuntimeException#RuntimeException()}.
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link IndexProductEventListener#deleteProduct(DeleteProductEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.deleteProduct(DeleteProductEvent)"})
  public void testDeleteProduct_givenRuntimeException_thenThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();
    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(
        RuntimeException.class,
        () -> indexProductEventListener.deleteProduct(new DeleteProductEvent("Source", product)));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#deleteProduct(DeleteProductEvent)}.
   *
   * <ul>
   *   <li>Given {@link RuntimeException#RuntimeException()}.
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link IndexProductEventListener#deleteProduct(DeleteProductEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.deleteProduct(DeleteProductEvent)"})
  public void testDeleteProduct_givenRuntimeException_thenThrowRuntimeException2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();
    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(
        RuntimeException.class,
        () -> indexProductEventListener.deleteProduct(new DeleteProductEvent("Source", product)));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#deleteProductVariant(DeleteProductVariantEvent)}.
   *
   * <ul>
   *   <li>Given {@link RuntimeException#RuntimeException()}.
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link
   * IndexProductEventListener#deleteProductVariant(DeleteProductVariantEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void IndexProductEventListener.deleteProductVariant(DeleteProductVariantEvent)"
  })
  public void testDeleteProductVariant_givenRuntimeException_thenThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();
    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(
        RuntimeException.class,
        () ->
            indexProductEventListener.deleteProductVariant(
                new DeleteProductVariantEvent("Source", mock(ProductVariant.class), product)));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#deleteProductVariant(DeleteProductVariantEvent)}.
   *
   * <ul>
   *   <li>Given {@link RuntimeException#RuntimeException()}.
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link
   * IndexProductEventListener#deleteProductVariant(DeleteProductVariantEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void IndexProductEventListener.deleteProductVariant(DeleteProductVariantEvent)"
  })
  public void testDeleteProductVariant_givenRuntimeException_thenThrowRuntimeException2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();
    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(
        RuntimeException.class,
        () ->
            indexProductEventListener.deleteProductVariant(
                new DeleteProductVariantEvent("Source", mock(ProductVariant.class), product)));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#deleteProductAttribute(DeleteProductAttributeEvent)}.
   *
   * <ul>
   *   <li>Given {@link RuntimeException#RuntimeException()}.
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link
   * IndexProductEventListener#deleteProductAttribute(DeleteProductAttributeEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void IndexProductEventListener.deleteProductAttribute(DeleteProductAttributeEvent)"
  })
  public void testDeleteProductAttribute_givenRuntimeException_thenThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();
    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(
        RuntimeException.class,
        () ->
            indexProductEventListener.deleteProductAttribute(
                new DeleteProductAttributeEvent("Source", mock(ProductAttribute.class), product)));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#deleteProductAttribute(DeleteProductAttributeEvent)}.
   *
   * <ul>
   *   <li>Given {@link RuntimeException#RuntimeException()}.
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link
   * IndexProductEventListener#deleteProductAttribute(DeleteProductAttributeEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void IndexProductEventListener.deleteProductAttribute(DeleteProductAttributeEvent)"
  })
  public void testDeleteProductAttribute_givenRuntimeException_thenThrowRuntimeException2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();
    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(
        RuntimeException.class,
        () ->
            indexProductEventListener.deleteProductAttribute(
                new DeleteProductAttributeEvent("Source", mock(ProductAttribute.class), product)));
    verify(product).getMerchantStore();
  }
}
