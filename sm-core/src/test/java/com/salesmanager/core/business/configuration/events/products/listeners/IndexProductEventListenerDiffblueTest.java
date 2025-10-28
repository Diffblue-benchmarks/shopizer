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
import com.salesmanager.core.business.configuration.events.products.DeleteProductImageEvent;
import com.salesmanager.core.business.configuration.events.products.DeleteProductVariantEvent;
import com.salesmanager.core.business.configuration.events.products.ProductEvent;
import com.salesmanager.core.business.configuration.events.products.SaveProductAttributeEvent;
import com.salesmanager.core.business.configuration.events.products.SaveProductEvent;
import com.salesmanager.core.business.configuration.events.products.SaveProductImageEvent;
import com.salesmanager.core.business.configuration.events.products.SaveProductVariantEvent;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.attribute.ProductAttribute;
import com.salesmanager.core.model.catalog.product.image.ProductImage;
import com.salesmanager.core.model.catalog.product.variant.ProductVariant;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class IndexProductEventListenerDiffblueTest {
  @InjectMocks private IndexProductEventListener indexProductEventListener;

  /**
   * Test {@link IndexProductEventListener#onApplicationEvent(ProductEvent)} with {@code
   * ProductEvent}.
   *
   * <p>Method under test: {@link IndexProductEventListener#onApplicationEvent(ProductEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.onApplicationEvent(ProductEvent)"})
  public void testOnApplicationEventWithProductEvent() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();
    DeleteProductImageEvent event =
        new DeleteProductImageEvent("Source", mock(ProductImage.class), mock(Product.class));

    // Act and Assert
    indexProductEventListener.onApplicationEvent(event);
  }

  /**
   * Test {@link IndexProductEventListener#onApplicationEvent(ProductEvent)} with {@code
   * ProductEvent}.
   *
   * <p>Method under test: {@link IndexProductEventListener#onApplicationEvent(ProductEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.onApplicationEvent(ProductEvent)"})
  public void testOnApplicationEventWithProductEvent2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();

    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());
    DeleteProductEvent event = new DeleteProductEvent("Source", product);

    // Act and Assert
    assertThrows(RuntimeException.class, () -> indexProductEventListener.onApplicationEvent(event));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#onApplicationEvent(ProductEvent)} with {@code
   * ProductEvent}.
   *
   * <p>Method under test: {@link IndexProductEventListener#onApplicationEvent(ProductEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.onApplicationEvent(ProductEvent)"})
  public void testOnApplicationEventWithProductEvent3() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());
    SaveProductVariantEvent event =
        new SaveProductVariantEvent("Source", mock(ProductVariant.class), product);

    // Act and Assert
    assertThrows(RuntimeException.class, () -> indexProductEventListener.onApplicationEvent(event));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#onApplicationEvent(ProductEvent)} with {@code
   * ProductEvent}.
   *
   * <p>Method under test: {@link IndexProductEventListener#onApplicationEvent(ProductEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.onApplicationEvent(ProductEvent)"})
  public void testOnApplicationEventWithProductEvent4() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());
    DeleteProductVariantEvent event =
        new DeleteProductVariantEvent("Source", mock(ProductVariant.class), product);

    // Act and Assert
    assertThrows(RuntimeException.class, () -> indexProductEventListener.onApplicationEvent(event));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#onApplicationEvent(ProductEvent)} with {@code
   * ProductEvent}.
   *
   * <p>Method under test: {@link IndexProductEventListener#onApplicationEvent(ProductEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.onApplicationEvent(ProductEvent)"})
  public void testOnApplicationEventWithProductEvent5() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());
    SaveProductImageEvent event =
        new SaveProductImageEvent("Source", mock(ProductImage.class), product);

    // Act and Assert
    assertThrows(RuntimeException.class, () -> indexProductEventListener.onApplicationEvent(event));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#onApplicationEvent(ProductEvent)} with {@code
   * ProductEvent}.
   *
   * <p>Method under test: {@link IndexProductEventListener#onApplicationEvent(ProductEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.onApplicationEvent(ProductEvent)"})
  public void testOnApplicationEventWithProductEvent6() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());
    SaveProductAttributeEvent event =
        new SaveProductAttributeEvent("Source", mock(ProductAttribute.class), product);

    // Act and Assert
    assertThrows(RuntimeException.class, () -> indexProductEventListener.onApplicationEvent(event));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#onApplicationEvent(ProductEvent)} with {@code
   * ProductEvent}.
   *
   * <ul>
   *   <li>Then calls {@link SaveProductEvent#getProduct()}.
   * </ul>
   *
   * <p>Method under test: {@link IndexProductEventListener#onApplicationEvent(ProductEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.onApplicationEvent(ProductEvent)"})
  public void testOnApplicationEventWithProductEvent_thenCallsGetProduct() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();

    SaveProductEvent event = mock(SaveProductEvent.class);
    when(event.getProduct()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(RuntimeException.class, () -> indexProductEventListener.onApplicationEvent(event));
    verify(event).getProduct();
  }

  /**
   * Test {@link IndexProductEventListener#onApplicationEvent(ProductEvent)} with {@code
   * ProductEvent}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then does not throw.
   * </ul>
   *
   * <p>Method under test: {@link IndexProductEventListener#onApplicationEvent(ProductEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.onApplicationEvent(ProductEvent)"})
  public void testOnApplicationEventWithProductEvent_whenNull_thenDoesNotThrow() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange, Act and Assert
    new IndexProductEventListener().onApplicationEvent(null);
  }

  /**
   * Test {@link IndexProductEventListener#onApplicationEvent(ProductEvent)} with {@code
   * ProductEvent}.
   *
   * <ul>
   *   <li>When {@link SaveProductEvent#SaveProductEvent(Object, Product)} with {@code Source} and
   *       {@link Product}.
   * </ul>
   *
   * <p>Method under test: {@link IndexProductEventListener#onApplicationEvent(ProductEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.onApplicationEvent(ProductEvent)"})
  public void testOnApplicationEventWithProductEvent_whenSaveProductEventWithSourceAndProduct() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());
    SaveProductEvent event = new SaveProductEvent("Source", product);

    // Act and Assert
    assertThrows(RuntimeException.class, () -> indexProductEventListener.onApplicationEvent(event));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#saveProduct(SaveProductEvent)}.
   *
   * <ul>
   *   <li>Given {@link IndexProductEventListener} (default constructor).
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link IndexProductEventListener#saveProduct(SaveProductEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.saveProduct(SaveProductEvent)"})
  public void testSaveProduct_givenIndexProductEventListener_thenThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();

    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());
    SaveProductEvent event = new SaveProductEvent("Source", product);

    // Act and Assert
    assertThrows(RuntimeException.class, () -> indexProductEventListener.saveProduct(event));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#deleteProduct(DeleteProductEvent)}.
   *
   * <ul>
   *   <li>Given {@link IndexProductEventListener} (default constructor).
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link IndexProductEventListener#deleteProduct(DeleteProductEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.deleteProduct(DeleteProductEvent)"})
  public void testDeleteProduct_givenIndexProductEventListener_thenThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();

    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());
    DeleteProductEvent event = new DeleteProductEvent("Source", product);

    // Act and Assert
    assertThrows(RuntimeException.class, () -> indexProductEventListener.deleteProduct(event));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#saveProductVariant(SaveProductVariantEvent)}.
   *
   * <ul>
   *   <li>Given {@link IndexProductEventListener} (default constructor).
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link
   * IndexProductEventListener#saveProductVariant(SaveProductVariantEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.saveProductVariant(SaveProductVariantEvent)"})
  public void testSaveProductVariant_givenIndexProductEventListener_thenThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();

    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());
    SaveProductVariantEvent event =
        new SaveProductVariantEvent("Source", mock(ProductVariant.class), product);

    // Act and Assert
    assertThrows(RuntimeException.class, () -> indexProductEventListener.saveProductVariant(event));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#deleteProductVariant(DeleteProductVariantEvent)}.
   *
   * <ul>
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
  public void testDeleteProductVariant_thenThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();

    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());
    DeleteProductVariantEvent event =
        new DeleteProductVariantEvent("Source", mock(ProductVariant.class), product);

    // Act and Assert
    assertThrows(
        RuntimeException.class, () -> indexProductEventListener.deleteProductVariant(event));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#saveProductImage(SaveProductImageEvent)}.
   *
   * <ul>
   *   <li>Given {@link IndexProductEventListener} (default constructor).
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link IndexProductEventListener#saveProductImage(SaveProductImageEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IndexProductEventListener.saveProductImage(SaveProductImageEvent)"})
  public void testSaveProductImage_givenIndexProductEventListener_thenThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();

    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());
    SaveProductImageEvent event =
        new SaveProductImageEvent("Source", mock(ProductImage.class), product);

    // Act and Assert
    assertThrows(RuntimeException.class, () -> indexProductEventListener.saveProductImage(event));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#saveProductAttribute(SaveProductAttributeEvent)}.
   *
   * <ul>
   *   <li>Then throw {@link RuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link
   * IndexProductEventListener#saveProductAttribute(SaveProductAttributeEvent)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void IndexProductEventListener.saveProductAttribute(SaveProductAttributeEvent)"
  })
  public void testSaveProductAttribute_thenThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();

    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());
    SaveProductAttributeEvent event =
        new SaveProductAttributeEvent("Source", mock(ProductAttribute.class), product);

    // Act and Assert
    assertThrows(
        RuntimeException.class, () -> indexProductEventListener.saveProductAttribute(event));
    verify(product).getMerchantStore();
  }

  /**
   * Test {@link IndexProductEventListener#deleteProductAttribute(DeleteProductAttributeEvent)}.
   *
   * <ul>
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
  public void testDeleteProductAttribute_thenThrowRuntimeException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    IndexProductEventListener indexProductEventListener = new IndexProductEventListener();

    Product product = mock(Product.class);
    when(product.getMerchantStore()).thenThrow(new RuntimeException());
    DeleteProductAttributeEvent event =
        new DeleteProductAttributeEvent("Source", mock(ProductAttribute.class), product);

    // Act and Assert
    assertThrows(
        RuntimeException.class, () -> indexProductEventListener.deleteProductAttribute(event));
    verify(product).getMerchantStore();
  }
}
