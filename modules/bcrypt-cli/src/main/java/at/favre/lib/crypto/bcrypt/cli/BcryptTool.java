package at.favre.lib.crypto.bcrypt.cli;

import at.favre.lib.bytes.Bytes;
import at.favre.lib.crypto.bcrypt.BCrypt;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * A simple cli tool that can hash and verify bcrypt hashes
 */
public final class BcryptTool {

    private BcryptTool() {
    }

    /**
     * Will exit with
     * <p>
     * 0 - everything ok (verified)
     * 1 - could not verify hash
     * 2 - error while parsing cli arguments
     * 3 - invalid bcrypt hash while verifying
     * 4 - general error
     *
     * @param args
     */
    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Execute the given arguments and executes the appropriate actions
     *
     * @param arguments
     * @param stream
     * @param errorStream
     * @return the exit code of the tool
     */
    static int execute(Arg arguments, PrintStream stream, PrintStream errorStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static byte[] charArrayToByteArray(char[] charArray, Charset charset) {
        ByteBuffer bb = charset.encode(CharBuffer.wrap(charArray));
        byte[] bytes = new byte[bb.remaining()];
        bb.get(bytes);
        return bytes;
    }

    static String jarVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
