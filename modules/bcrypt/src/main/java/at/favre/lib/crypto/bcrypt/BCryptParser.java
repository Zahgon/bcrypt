package at.favre.lib.crypto.bcrypt;

import at.favre.lib.bytes.Bytes;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import static at.favre.lib.crypto.bcrypt.BCrypt.SEPARATOR;

/**
 * A simple parser which is able to parse Modular Crypt Format specifically for bcrypt.
 * <p>
 * It will gather the parts of the format:
 * <ul>
 * <li>version</li>
 * <li>cost factor</li>
 * <li>salt (decoded)</li>
 * <li>hash (decoded)</li>
 * </ul>
 *
 * see: {@link BCryptFormatter}
 * see: <a href="https://passlib.readthedocs.io/en/stable/modular_crypt_format.html">modular_crypt_format</a>
 */
public interface BCryptParser {

    /**
     * Read and parse given bcrypt hash
     *
     * @param bcryptHash raw UTF-8 encoded byte array of the encoded hash
     * @return decoded parts of the bcrypt hash string
     * @throws IllegalBCryptFormatException if the format is not correct Modular Crypt Format
     */
    BCrypt.HashData parse(byte[] bcryptHash) throws IllegalBCryptFormatException;

    /**
     * Default implementation
     */
    final class Default implements BCryptParser {

        private final Charset defaultCharset;

        private final Radix64Encoder encoder;

        Default(Radix64Encoder encoder, Charset defaultCharset) {
            this.defaultCharset = defaultCharset;
            this.encoder = encoder;
        }

        @Override
        public BCrypt.HashData parse(byte[] bcryptHash) throws IllegalBCryptFormatException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
