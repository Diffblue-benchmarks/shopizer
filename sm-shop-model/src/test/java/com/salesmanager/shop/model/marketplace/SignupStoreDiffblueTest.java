package com.salesmanager.shop.model.marketplace;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class SignupStoreDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link SignupStore}
   *   <li>{@link SignupStore#setAddress(String)}
   *   <li>{@link SignupStore#setCity(String)}
   *   <li>{@link SignupStore#setCode(String)}
   *   <li>{@link SignupStore#setCountry(String)}
   *   <li>{@link SignupStore#setEmail(String)}
   *   <li>{@link SignupStore#setFirstName(String)}
   *   <li>{@link SignupStore#setLastName(String)}
   *   <li>{@link SignupStore#setName(String)}
   *   <li>{@link SignupStore#setPassword(String)}
   *   <li>{@link SignupStore#setPostalCode(String)}
   *   <li>{@link SignupStore#setRepeatPassword(String)}
   *   <li>{@link SignupStore#setReturnUrl(String)}
   *   <li>{@link SignupStore#setStateProvince(String)}
   *   <li>{@link SignupStore#getAddress()}
   *   <li>{@link SignupStore#getCity()}
   *   <li>{@link SignupStore#getCode()}
   *   <li>{@link SignupStore#getCountry()}
   *   <li>{@link SignupStore#getEmail()}
   *   <li>{@link SignupStore#getFirstName()}
   *   <li>{@link SignupStore#getLastName()}
   *   <li>{@link SignupStore#getName()}
   *   <li>{@link SignupStore#getPassword()}
   *   <li>{@link SignupStore#getPostalCode()}
   *   <li>{@link SignupStore#getRepeatPassword()}
   *   <li>{@link SignupStore#getReturnUrl()}
   *   <li>{@link SignupStore#getStateProvince()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void SignupStore.<init>()",
    "String SignupStore.getAddress()",
    "String SignupStore.getCity()",
    "String SignupStore.getCode()",
    "String SignupStore.getCountry()",
    "String SignupStore.getEmail()",
    "String SignupStore.getFirstName()",
    "String SignupStore.getLastName()",
    "String SignupStore.getName()",
    "String SignupStore.getPassword()",
    "String SignupStore.getPostalCode()",
    "String SignupStore.getRepeatPassword()",
    "String SignupStore.getReturnUrl()",
    "String SignupStore.getStateProvince()",
    "void SignupStore.setAddress(String)",
    "void SignupStore.setCity(String)",
    "void SignupStore.setCode(String)",
    "void SignupStore.setCountry(String)",
    "void SignupStore.setEmail(String)",
    "void SignupStore.setFirstName(String)",
    "void SignupStore.setLastName(String)",
    "void SignupStore.setName(String)",
    "void SignupStore.setPassword(String)",
    "void SignupStore.setPostalCode(String)",
    "void SignupStore.setRepeatPassword(String)",
    "void SignupStore.setReturnUrl(String)",
    "void SignupStore.setStateProvince(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    SignupStore actualSignupStore = new SignupStore();
    actualSignupStore.setAddress("42 Main St");
    actualSignupStore.setCity("Oxford");
    actualSignupStore.setCode("Code");
    actualSignupStore.setCountry("GB");
    actualSignupStore.setEmail("jane.doe@example.org");
    actualSignupStore.setFirstName("Jane");
    actualSignupStore.setLastName("Doe");
    actualSignupStore.setName("Name");
    actualSignupStore.setPassword("iloveyou");
    actualSignupStore.setPostalCode("Postal Code");
    actualSignupStore.setRepeatPassword("iloveyou");
    actualSignupStore.setReturnUrl("https://example.org/example");
    actualSignupStore.setStateProvince("MD");
    String actualAddress = actualSignupStore.getAddress();
    String actualCity = actualSignupStore.getCity();
    String actualCode = actualSignupStore.getCode();
    String actualCountry = actualSignupStore.getCountry();
    String actualEmail = actualSignupStore.getEmail();
    String actualFirstName = actualSignupStore.getFirstName();
    String actualLastName = actualSignupStore.getLastName();
    String actualName = actualSignupStore.getName();
    String actualPassword = actualSignupStore.getPassword();
    String actualPostalCode = actualSignupStore.getPostalCode();
    String actualRepeatPassword = actualSignupStore.getRepeatPassword();
    String actualReturnUrl = actualSignupStore.getReturnUrl();

    // Assert
    assertEquals("42 Main St", actualAddress);
    assertEquals("Code", actualCode);
    assertEquals("Doe", actualLastName);
    assertEquals("GB", actualCountry);
    assertEquals("Jane", actualFirstName);
    assertEquals("MD", actualSignupStore.getStateProvince());
    assertEquals("Name", actualName);
    assertEquals("Oxford", actualCity);
    assertEquals("Postal Code", actualPostalCode);
    assertEquals("https://example.org/example", actualReturnUrl);
    assertEquals("iloveyou", actualPassword);
    assertEquals("iloveyou", actualRepeatPassword);
    assertEquals("jane.doe@example.org", actualEmail);
  }
}
