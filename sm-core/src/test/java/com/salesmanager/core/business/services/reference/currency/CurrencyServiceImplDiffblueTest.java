package com.salesmanager.core.business.services.reference.currency;

import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.reference.currency.CurrencyRepository;
import com.salesmanager.core.model.reference.currency.Currency;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {CurrencyServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class CurrencyServiceImplDiffblueTest {
  @MockBean private CurrencyRepository currencyRepository;

  @Autowired private CurrencyServiceImpl currencyServiceImpl;

  /**
   * Test {@link CurrencyServiceImpl#getByCode(String)}.
   *
   * <p>Method under test: {@link CurrencyServiceImpl#getByCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Currency CurrencyServiceImpl.getByCode(String)"})
  public void testGetByCode() {
    // Arrange
    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);
    when(currencyRepository.getByCode(Mockito.<String>any())).thenReturn(currency);

    // Act
    Currency actualByCode = currencyServiceImpl.getByCode("Code");

    // Assert
    verify(currencyRepository).getByCode("Code");
    assertSame(currency, actualByCode);
  }
}
