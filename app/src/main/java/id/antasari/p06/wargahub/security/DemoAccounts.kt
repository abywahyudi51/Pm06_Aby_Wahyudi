package id.antasari.p06.wargahub.security
import id.antasari.p06.wargahub.domain.Role
import id.antasari.p06.wargahub.domain.User
import java.security.MessageDigest
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec
data class Account(val user: User, val salt: String, val verifier: String)
object DemoAccounts {
    val all = listOf(
        Account(User("warga-a", "Nadia", "nadia@aby.local", Role.WARGA),
            "aby-kota-06-a-2026",
            "34741d8b52f4f23a5632f1c07c44faba863f5558d644ae97886a662228dec750"),
        Account(User("warga-b", "Raka", "raka@aby.local", Role.WARGA),
            "aby-kota-06-b-2026",
            "2de64b30e3e921f2c7e88b6f73c5c628af72b54cae40ed8fd579b586fc64ca48"),
        Account(User("petugas", "Petugas Demo", "petugas@aby.local", Role.PETUGAS),
            "aby-kota-06-c-2026",
            "eee5b1092a3b4b2d4aac4969c4709c1df15b3367e18bce18d3e1a5664d3b721a"),
    )
    fun verify(password: String, account: Account): Boolean {
        val chars = password.toCharArray()
        val spec = PBEKeySpec(chars, account.salt.toByteArray(Charsets.UTF_8), 120000, 256)
        return try {
            val actual = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                .generateSecret(spec).encoded
            val expected = account.verifier.chunked(2).map { it.toInt(16).toByte() }.toByteArray()
            MessageDigest.isEqual(actual, expected)
        } finally {
            chars.fill('\u0000')
            spec.clearPassword()
        }
    }
}
