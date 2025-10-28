package com.salesmanager.core.business.modules.utils;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class EncryptionImplDiffblueTest {
  /**
   * Test {@link EncryptionImpl#encrypt(String)}, and {@link EncryptionImpl#decrypt(String)}.
   *
   * <ul>
   *   <li>Given {@link EncryptionImpl} (default constructor) SecretKey is {@code fedcba9876543210}.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link EncryptionImpl#encrypt(String)}
   *   <li>{@link EncryptionImpl#decrypt(String)}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String EncryptionImpl.encrypt(String)",
    "String EncryptionImpl.decrypt(String)"
  })
  public void testEncryptAndDecrypt_givenEncryptionImplSecretKeyIsFedcba9876543210()
      throws Exception {
    // Arrange
    EncryptionImpl encryptionImpl = new EncryptionImpl();
    encryptionImpl.setSecretKey("fedcba9876543210");

    // Act
    String actualValue = encryptionImpl.encrypt("42");
    String actualDecryptResult = encryptionImpl.decrypt(actualValue);

    // Assert
    assertEquals("42", actualDecryptResult);
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link EncryptionImpl}
   *   <li>{@link EncryptionImpl#setSecretKey(String)}
   *   <li>{@link EncryptionImpl#getSecretKey()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EncryptionImpl.<init>()",
    "String EncryptionImpl.getSecretKey()",
    "void EncryptionImpl.setSecretKey(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    EncryptionImpl actualEncryptionImpl = new EncryptionImpl();
    actualEncryptionImpl.setSecretKey("EXAMPLEKEYwjalrXUtnFEMI/K7MDENG/bPxRfiCY");

    // Assert
    assertEquals("EXAMPLEKEYwjalrXUtnFEMI/K7MDENG/bPxRfiCY", actualEncryptionImpl.getSecretKey());
  }
}
