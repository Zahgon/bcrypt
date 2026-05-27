package at.favre.lib.crypto.bcrypt.benchmark;

import at.favre.lib.bytes.BinaryToTextEncoding;
import at.favre.lib.bytes.Bytes;
import at.favre.lib.crypto.bcrypt.BCrypt;
import com.github.fzakaria.ascii85.Ascii85;
import org.openjdk.jmh.annotations.*;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

@SuppressWarnings("CheckStyle")
@State(Scope.Thread)
@Fork(1)
@Warmup(iterations = 2, time = 5)
@Measurement(iterations = 3, time = 10)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
public class BcryptBenchmark {

    private AbstractBcrypt favreBcrypt = new FavreBcrypt();

    private AbstractBcrypt jBcrypt = new JBcrypt();

    private AbstractBcrypt bcBcrypt = new BC();

    @Param({ "5", "6", "8", "10", "12", "14" })
    public int cost;

    public byte[] pw = Bytes.random(36).encode(new BinaryToTextEncoding.Encoder() {

        @Override
        public String encode(byte[] bytes, ByteOrder byteOrder) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }).getBytes(StandardCharsets.US_ASCII);

    @Benchmark
    public byte[] benchmarkBcBcrypt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public byte[] benchmarkFavreBcrypt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public byte[] benchmarkJBcrypt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private byte[] benchmark(AbstractBcrypt bcrypt, int logRounds, byte[] pw) {
        return bcrypt.bcrypt(logRounds, pw);
    }

    static final class FavreBcrypt implements AbstractBcrypt {

        @Override
        public byte[] bcrypt(int cost, byte[] password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class JBcrypt implements AbstractBcrypt {

        @Override
        public byte[] bcrypt(int cost, byte[] password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class BC implements AbstractBcrypt {

        @Override
        public byte[] bcrypt(int cost, byte[] password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    interface AbstractBcrypt {

        byte[] bcrypt(int cost, byte[] password);
    }
}
