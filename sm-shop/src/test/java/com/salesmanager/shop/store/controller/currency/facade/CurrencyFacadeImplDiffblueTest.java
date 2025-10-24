package com.salesmanager.shop.store.controller.currency.facade;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.reference.currency.CurrencyService;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {CurrencyFacadeImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class CurrencyFacadeImplDiffblueTest {
  @Autowired private CurrencyFacadeImpl currencyFacadeImpl;

  @MockBean private CurrencyService currencyService;

  /**
   * Test {@link CurrencyFacadeImpl#getList()}.
   *
   * <p>Method under test: {@link CurrencyFacadeImpl#getList()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CurrencyFacadeImpl.getList()"})
  public void testGetList() {
    // Arrange
    when(currencyService.list()).thenThrow(new ResourceNotFoundException("An error occurred"));

    // Act and Assert
    assertThrows(ResourceNotFoundException.class, () -> currencyFacadeImpl.getList());
    verify(currencyService).list();
  }

  /**
   * Test {@link CurrencyFacadeImpl#getList()}.
   *
   * <ul>
   *   <li>Given {@link Currency} (default constructor) Id is one.
   *   <li>Then return size is one.
   * </ul>
   *
   * <p>Method under test: {@link CurrencyFacadeImpl#getList()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CurrencyFacadeImpl.getList()"})
  public void testGetList_givenCurrencyIdIsOne_thenReturnSizeIsOne() {
    // Arrange
    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("No languages found");
    currency.setSupported(true);

    ArrayList<Currency> currencyList = new ArrayList<>();
    currencyList.add(currency);
    when(currencyService.list()).thenReturn(currencyList);

    // Act
    List<Currency> actualList = currencyFacadeImpl.getList();

    // Assert
    verify(currencyService).list();
    assertEquals(1, actualList.size());
    assertSame(currency, actualList.get(0));
  }

  /**
   * Test {@link CurrencyFacadeImpl#getList()}.
   *
   * <ul>
   *   <li>Given {@link Currency} Id is two.
   *   <li>Then return {@link ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link CurrencyFacadeImpl#getList()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CurrencyFacadeImpl.getList()"})
  public void testGetList_givenCurrencyIdIsTwo_thenReturnArrayList() {
    // Arrange
    Currency currency = mock(Currency.class);
    when(currency.getCode()).thenReturn("Code");
    doNothing().when(currency).setId(Mockito.<Long>any());
    doNothing().when(currency).setName(Mockito.<String>any());
    doNothing().when(currency).setSupported(Mockito.<Boolean>any());
    currency.setId(1L);
    currency.setName("No languages found");
    currency.setSupported(true);
    Currency currency2 = mock(Currency.class);
    when(currency2.getCode()).thenReturn("Code");
    doNothing().when(currency2).setId(Mockito.<Long>any());
    doNothing().when(currency2).setName(Mockito.<String>any());
    doNothing().when(currency2).setSupported(Mockito.<Boolean>any());
    currency2.setId(2L);
    currency2.setName("42");
    currency2.setSupported(false);

    ArrayList<Currency> currencyList = new ArrayList<>();
    currencyList.add(currency2);
    currencyList.add(currency);
    when(currencyService.list()).thenReturn(currencyList);

    // Act
    List<Currency> actualList = currencyFacadeImpl.getList();

    // Assert
    verify(currencyService).list();
    verify(currency2).getCode();
    verify(currency).getCode();
    verify(currency).setId(1L);
    verify(currency2).setId(2L);
    verify(currency2).setName("42");
    verify(currency).setName("No languages found");
    verify(currency2).setSupported(false);
    verify(currency).setSupported(true);
    assertSame(currencyList, actualList);
  }

  /**
   * Test {@link CurrencyFacadeImpl#getList()}.
   *
   * <ul>
   *   <li>Then throw {@link ResourceNotFoundException}.
   * </ul>
   *
   * <p>Method under test: {@link CurrencyFacadeImpl#getList()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CurrencyFacadeImpl.getList()"})
  public void testGetList_thenThrowResourceNotFoundException() {
    // Arrange
    when(currencyService.list()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(ResourceNotFoundException.class, () -> currencyFacadeImpl.getList());
    verify(currencyService).list();
  }
}
