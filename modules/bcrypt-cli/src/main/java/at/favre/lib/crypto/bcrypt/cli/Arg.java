package at.favre.lib.crypto.bcrypt.cli;

import java.util.Arrays;
import java.util.Objects;

/**
 * The model for the passed arguments
 */
public class Arg {

    //CHECKSTYLE:OFF -- I do want a concise class with only public access
    public char[] password;

    public String checkBcryptHash;

    public byte[] salt;

    public int costFactor;

    Arg() {
    }

    Arg(char[] password, String checkBcryptHash) {
        this(password, checkBcryptHash, null, 0);
    }

    Arg(char[] password, byte[] salt, int costFactor) {
        this(password, null, salt, costFactor);
    }

    Arg(char[] password, String checkBcryptHash, byte[] salt, int costFactor) {
        this.password = password;
        this.checkBcryptHash = checkBcryptHash;
        this.salt = salt;
        this.costFactor = costFactor;
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    //CHECKSTYLE:ON
}
