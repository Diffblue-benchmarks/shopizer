package com.salesmanager.shop.store.controller.language.facade;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {LanguageFacadeImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class LanguageFacadeImplDiffblueTest {
  @Autowired private LanguageFacadeImpl languageFacadeImpl;

  @MockBean private LanguageService languageService;

  /**
   * Test {@link LanguageFacadeImpl#getLanguages()}.
   *
   * <p>Method under test: {@link LanguageFacadeImpl#getLanguages()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List LanguageFacadeImpl.getLanguages()"})
  public void testGetLanguages() throws ServiceException {
    // Arrange
    when(languageService.getLanguages())
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    // Act and Assert
    assertThrows(ResourceNotFoundException.class, () -> languageFacadeImpl.getLanguages());
    verify(languageService).getLanguages();
  }

  /**
   * Test {@link LanguageFacadeImpl#getLanguages()}.
   *
   * <ul>
   *   <li>Then return {@link ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageFacadeImpl#getLanguages()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List LanguageFacadeImpl.getLanguages()"})
  public void testGetLanguages_thenReturnArrayList() throws ServiceException {
    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("No languages found");
    language.setId(1);
    language.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language);
    when(languageService.getLanguages()).thenReturn(languageList);

    // Act
    List<Language> actualLanguages = languageFacadeImpl.getLanguages();

    // Assert
    verify(languageService).getLanguages();
    assertSame(languageList, actualLanguages);
  }

  /**
   * Test {@link LanguageFacadeImpl#getLanguages()}.
   *
   * <ul>
   *   <li>Then throw {@link ResourceNotFoundException}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageFacadeImpl#getLanguages()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List LanguageFacadeImpl.getLanguages()"})
  public void testGetLanguages_thenThrowResourceNotFoundException() throws ServiceException {
    // Arrange
    when(languageService.getLanguages()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(ResourceNotFoundException.class, () -> languageFacadeImpl.getLanguages());
    verify(languageService).getLanguages();
  }

  /**
   * Test {@link LanguageFacadeImpl#getLanguages()}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageFacadeImpl#getLanguages()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List LanguageFacadeImpl.getLanguages()"})
  public void testGetLanguages_thenThrowServiceRuntimeException() throws ServiceException {
    // Arrange
    when(languageService.getLanguages()).thenThrow(new ServiceException(1));

    // Act and Assert
    assertThrows(ServiceRuntimeException.class, () -> languageFacadeImpl.getLanguages());
    verify(languageService).getLanguages();
  }
}
