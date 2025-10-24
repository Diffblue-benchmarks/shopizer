package com.salesmanager.shop.store.facade.category;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.catalog.category.CategoryService;
import com.salesmanager.core.business.services.catalog.product.attribute.ProductAttributeService;
import com.salesmanager.core.business.services.merchant.MerchantStoreService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.mapper.catalog.ReadableCategoryMapper;
import com.salesmanager.shop.model.catalog.category.PersistableCategory;
import com.salesmanager.shop.model.catalog.category.ReadableCategoryList;
import com.salesmanager.shop.populator.catalog.PersistableCategoryPopulator;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {CategoryFacadeImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class CategoryFacadeImplDiffblueTest {
  @Autowired private CategoryFacadeImpl categoryFacadeImpl;

  @MockBean private CategoryService categoryService;

  @MockBean private MerchantStoreService merchantStoreService;

  @MockBean private PersistableCategoryPopulator persistableCategoryPopulator;

  @MockBean private ProductAttributeService productAttributeService;

  @MockBean private ReadableCategoryMapper readableCategoryMapper;

  /**
   * Test {@link CategoryFacadeImpl#move(Long, Long, MerchantStore)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryFacadeImpl#move(Long, Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CategoryFacadeImpl.move(Long, Long, MerchantStore)"})
  public void testMove_thenThrowServiceRuntimeException() {
    // Arrange
    CategoryFacadeImpl categoryFacadeImpl = new CategoryFacadeImpl();
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenThrow(new ServiceRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(ServiceRuntimeException.class, () -> categoryFacadeImpl.move(1L, -1L, store));
    verify(store).getId();
  }

  /**
   * Test {@link CategoryFacadeImpl#setVisible(PersistableCategory, MerchantStore)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryFacadeImpl#setVisible(PersistableCategory, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CategoryFacadeImpl.setVisible(PersistableCategory, MerchantStore)"})
  public void testSetVisible_thenThrowServiceRuntimeException() {
    // Arrange
    CategoryFacadeImpl categoryFacadeImpl = new CategoryFacadeImpl();

    com.salesmanager.shop.model.catalog.category.Category parent =
        new com.salesmanager.shop.model.catalog.category.Category();
    parent.setCode("Code");
    parent.setId(1L);

    PersistableCategory category = new PersistableCategory();
    category.setChildren(new ArrayList<>());
    category.setCode("Code");
    category.setDepth(2);
    category.setDescriptions(new ArrayList<>());
    category.setFeatured(true);
    category.setId(1L);
    category.setLineage("Lineage");
    category.setParent(parent);
    category.setSortOrder(1);
    category.setVisible(true);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenThrow(new ServiceRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class, () -> categoryFacadeImpl.setVisible(category, store));
    verify(store).getId();
  }

  /**
   * Test {@link CategoryFacadeImpl#listByProduct(MerchantStore, Long, Language)}.
   *
   * <ul>
   *   <li>Then return Number is zero.
   * </ul>
   *
   * <p>Method under test: {@link CategoryFacadeImpl#listByProduct(MerchantStore, Long, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCategoryList CategoryFacadeImpl.listByProduct(MerchantStore, Long, Language)"
  })
  public void testListByProduct_thenReturnNumberIsZero() {
    // Arrange
    when(categoryService.getByProductId(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    MerchantStore store = new MerchantStore();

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

    // Act
    ReadableCategoryList actualListByProductResult =
        categoryFacadeImpl.listByProduct(store, 1L, language);

    // Assert
    verify(categoryService).getByProductId(eq(1L), isA(MerchantStore.class));
    assertEquals(0, actualListByProductResult.getNumber());
    assertEquals(0, actualListByProductResult.getRecordsFiltered());
    assertEquals(0L, actualListByProductResult.getRecordsTotal());
    assertEquals(1, actualListByProductResult.getTotalPages());
    assertTrue(actualListByProductResult.getCategories().isEmpty());
  }

  /**
   * Test {@link CategoryFacadeImpl#listByProduct(MerchantStore, Long, Language)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryFacadeImpl#listByProduct(MerchantStore, Long, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCategoryList CategoryFacadeImpl.listByProduct(MerchantStore, Long, Language)"
  })
  public void testListByProduct_thenThrowServiceRuntimeException() {
    // Arrange
    when(categoryService.getByProductId(Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));
    MerchantStore store = new MerchantStore();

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

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class, () -> categoryFacadeImpl.listByProduct(store, 1L, language));
    verify(categoryService).getByProductId(eq(1L), isA(MerchantStore.class));
  }
}
