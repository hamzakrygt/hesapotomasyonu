import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class AccountValidatorTest {

    private AccountValidator validator;

    // SETUP: Her testten önce çalışır
    @BeforeEach
    public void setUp() {
        validator = new AccountValidator();
        System.out.println("Test başlıyor... Validator objesi oluşturuldu.");
    }

    // TEARDOWN: Her testten sonra çalışır
    @AfterEach
    public void tearDown() {
        validator = null;
        System.out.println("Test bitti. Validator objesi temizlendi.\n---");
    }

    // --- GEÇERLİ (VALID) SENARYOLAR ---

    @Test
    @DisplayName("1. Geçerli Tüm Veriler (EP)")
    public void testValidData() {
        String result = validator.registerUser("Ahmet", "Yılmaz", "ahmet@test.com", "15/05/1995", "Sifre123!", "Sifre123!");
        assertEquals("BAŞARILI: Hesap oluşturuldu", result);
    }

    @Test
    @DisplayName("2. Sınırda Şifre - Minimum 8 Karakter (BVA)")
    public void testMinBoundaryPassword() {
        String result = validator.registerUser("Ayşe", "Kaya", "ayse@test.com", "10/10/2000", "A1bcde*8", "A1bcde*8");
        assertEquals("BAŞARILI: Hesap oluşturuldu", result);
    }

    @Test
    @DisplayName("3. Sınırda Şifre - Maksimum 20 Karakter (BVA)")
    public void testMaxBoundaryPassword() {
        String result = validator.registerUser("Ali", "Can", "ali@test.com", "01/01/1990", "A1b2C3d4E5f6G7h8I9j0", "A1b2C3d4E5f6G7h8I9j0");
        assertEquals("BAŞARILI: Hesap oluşturuldu", result);
    }

    // --- GEÇERSİZ (INVALID) SENARYOLAR ---

    @Test
    @DisplayName("4. Boş İsim (EP)")
    public void testEmptyFirstName() {
        String result = validator.registerUser("", "Yılmaz", "ahmet@test.com", "15/05/1995", "Sifre123!", "Sifre123!");
        assertEquals("HATA: İsim boş olamaz", result);
    }

    @Test
    @DisplayName("5. Rakam İçeren İsim (EP)")
    public void testInvalidCharactersInFirstName() {
        String result = validator.registerUser("Ahmet123", "Yılmaz", "ahmet@test.com", "15/05/1995", "Sifre123!", "Sifre123!");
        assertEquals("HATA: İsim sadece harf içerebilir", result);
    }

    @Test
    @DisplayName("6. Çok Kısa Soyisim - 1 Karakter (BVA)")
    public void testTooShortLastName() {
        String result = validator.registerUser("Ahmet", "Y", "ahmet@test.com", "15/05/1995", "Sifre123!", "Sifre123!");
        assertEquals("HATA: Soyisim çok kısa", result);
    }

    @Test
    @DisplayName("7. Eksik @ İşareti (EP)")
    public void testMissingAtSymbolInEmail() {
        String result = validator.registerUser("Ahmet", "Yılmaz", "ahmetgmail.com", "15/05/1995", "Sifre123!", "Sifre123!");
        assertEquals("HATA: E-posta @ işareti içermeli", result);
    }

    @Test
    @DisplayName("8. Eksik Domain (EP)")
    public void testMissingDomainInEmail() {
        String result = validator.registerUser("Ahmet", "Yılmaz", "ahmet@", "15/05/1995", "Sifre123!", "Sifre123!");
        assertTrue(result.contains("domain içermeli"), "Domain eksik hatası alınmalıydı.");
    }

    @Test
    @DisplayName("9. Boş E-posta (EP)")
    public void testEmptyEmail() {
        String result = validator.registerUser("Ahmet", "Yılmaz", "", "15/05/1995", "Sifre123!", "Sifre123!");
        assertEquals("HATA: E-posta boş olamaz", result);
    }

    @Test
    @DisplayName("10. Gelecek Tarih (BVA)")
    public void testFutureDateOfBirth() {
        String result = validator.registerUser("Ahmet", "Yılmaz", "ahmet@test.com", "15/05/2030", "Sifre123!", "Sifre123!");
        assertEquals("HATA: Gelecek tarih girilemez", result);
    }

    @Test
    @DisplayName("11. Geçersiz Gün/Ay (EP)")
    public void testInvalidDayMonth() {
        String result = validator.registerUser("Ahmet", "Yılmaz", "ahmet@test.com", "30/02/2000", "Sifre123!", "Sifre123!");
        assertEquals("HATA: Geçersiz gün/ay", result);
    }

    @Test
    @DisplayName("12. Yanlış Format - dd-mm-yyyy (EP)")
    public void testWrongDateFormat() {
        String result = validator.registerUser("Ahmet", "Yılmaz", "ahmet@test.com", "15-05-1995", "Sifre123!", "Sifre123!");
        assertEquals("HATA: Geçersiz tarih formatı", result);
    }

    @Test
    @DisplayName("13. Çok Kısa Şifre - 7 Karakter (BVA)")
    public void testShortPassword() {
        String result = validator.registerUser("Ahmet", "Yılmaz", "ahmet@test.com", "15/05/1995", "Sifre1!", "Sifre1!");
        assertEquals("HATA: Şifre en az 8 karakter olmalı", result);
    }

    @Test
    @DisplayName("14. Zayıf Şifre - Sadece Küçük Harf (EP)")
    public void testWeakPassword() {
        String result = validator.registerUser("Ahmet", "Yılmaz", "ahmet@test.com", "15/05/1995", "sifresifre", "sifresifre");
        assertEquals("HATA: Şifre zayıf", result);
    }

    @Test
    @DisplayName("15. Şifre Uyuşmazlığı (EP)")
    public void testPasswordMismatch() {
        String result = validator.registerUser("Ahmet", "Yılmaz", "ahmet@test.com", "15/05/1995", "Sifre123!", "FarkliSifre!");
        assertEquals("HATA: Şifreler uyuşmuyor", result);
    }
}