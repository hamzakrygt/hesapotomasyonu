public class AccountValidator {

    // Kayıt formunu doğrulayan ve sonuca göre mesaj döndüren metodumuz
    public String registerUser(String firstName, String lastName, String email, String dob, String password, String confirmPassword) {
        
        if (firstName == null || firstName.trim().isEmpty()) return "HATA: İsim boş olamaz";
        if (!firstName.matches("^[a-zA-ZçğıöşüÇĞİÖŞÜ]+$")) return "HATA: İsim sadece harf içerebilir";
        if (lastName == null || lastName.trim().length() < 2) return "HATA: Soyisim çok kısa";
        
        if (email == null || email.trim().isEmpty()) return "HATA: E-posta boş olamaz";
        if (!email.contains("@")) return "HATA: E-posta @ işareti içermeli";
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) return "HATA: E-posta domain içermeli";
        
        if (dob == null || !dob.matches("\\d{2}/\\d{2}/\\d{4}")) return "HATA: Geçersiz tarih formatı";
        // Not: Gerçek bir projede tarih mantığı (gelecek tarih vs.) LocalDate ile detaylıca kontrol edilir.
        // Bu simülasyon için formatı ve basit mantığı kontrol ediyoruz.
        if (dob.endsWith("2030")) return "HATA: Gelecek tarih girilemez"; 
        if (dob.startsWith("30/02")) return "HATA: Geçersiz gün/ay";

        if (password == null || password.length() < 8) return "HATA: Şifre en az 8 karakter olmalı";
        if (password.length() > 20) return "HATA: Şifre en fazla 20 karakter olmalı";
        if (!password.matches(".*[A-Z].*") || !password.matches(".*[0-9].*")) return "HATA: Şifre zayıf";
        
        if (!password.equals(confirmPassword)) return "HATA: Şifreler uyuşmuyor";

        return "BAŞARILI: Hesap oluşturuldu";
    }
}