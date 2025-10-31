package p169z1;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: z1.a */
/* loaded from: classes.dex */
public final class C3496a {

    /* renamed from: a */
    private static final AtomicReference<byte[]> f14542a = new AtomicReference<>();

    /* renamed from: z1.a$a */
    private static class a extends InputStream {

        /* renamed from: c */
        private final ByteBuffer f14543c;

        /* renamed from: f */
        private int f14544f = -1;

        a(ByteBuffer byteBuffer) {
            this.f14543c = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f14543c.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i6) {
            this.f14544f = this.f14543c.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f14543c.hasRemaining()) {
                return this.f14543c.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i6, int i7) {
            if (!this.f14543c.hasRemaining()) {
                return -1;
            }
            int min = Math.min(i7, available());
            this.f14543c.get(bArr, i6, min);
            return min;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            int i6 = this.f14544f;
            if (i6 == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.f14543c.position(i6);
        }

        @Override // java.io.InputStream
        public long skip(long j6) {
            if (!this.f14543c.hasRemaining()) {
                return -1L;
            }
            long min = Math.min(j6, available());
            this.f14543c.position((int) (r0.position() + min));
            return min;
        }
    }

    /* renamed from: z1.a$b */
    static final class b {

        /* renamed from: a */
        final int f14545a;

        /* renamed from: b */
        final int f14546b;

        /* renamed from: c */
        final byte[] f14547c;

        b(byte[] bArr, int i6, int i7) {
            this.f14547c = bArr;
            this.f14545a = i6;
            this.f14546b = i7;
        }
    }

    /* renamed from: a */
    public static ByteBuffer m17308a(File file) {
        RandomAccessFile randomAccessFile;
        FileChannel fileChannel = null;
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new IOException("File too large to map into memory");
            }
            if (length == 0) {
                throw new IOException("File unsuitable for memory mapping");
            }
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                fileChannel = randomAccessFile.getChannel();
                MappedByteBuffer load = fileChannel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
                try {
                    fileChannel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
                return load;
            } catch (Throwable th) {
                th = th;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    /* renamed from: b */
    public static ByteBuffer m17309b(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] andSet = f14542a.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (true) {
            int read = inputStream.read(andSet);
            if (read < 0) {
                f14542a.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return (ByteBuffer) ByteBuffer.allocateDirect(byteArray.length).put(byteArray).position(0);
            }
            byteArrayOutputStream.write(andSet, 0, read);
        }
    }

    /* renamed from: c */
    private static b m17310c(ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            return null;
        }
        return new b(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
    }

    /* renamed from: d */
    public static byte[] m17311d(ByteBuffer byteBuffer) {
        b m17310c = m17310c(byteBuffer);
        if (m17310c != null && m17310c.f14545a == 0 && m17310c.f14546b == m17310c.f14547c.length) {
            return byteBuffer.array();
        }
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[asReadOnlyBuffer.limit()];
        asReadOnlyBuffer.position(0);
        asReadOnlyBuffer.get(bArr);
        return bArr;
    }

    /* renamed from: e */
    public static void m17312e(ByteBuffer byteBuffer, File file) {
        RandomAccessFile randomAccessFile;
        byteBuffer.position(0);
        FileChannel fileChannel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (Throwable th) {
            th = th;
            randomAccessFile = null;
        }
        try {
            fileChannel = randomAccessFile.getChannel();
            fileChannel.write(byteBuffer);
            fileChannel.force(false);
            fileChannel.close();
            randomAccessFile.close();
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
        } catch (Throwable th2) {
            th = th2;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused3) {
                }
            }
            if (randomAccessFile == null) {
                throw th;
            }
            try {
                randomAccessFile.close();
                throw th;
            } catch (IOException unused4) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public static InputStream m17313f(ByteBuffer byteBuffer) {
        return new a(byteBuffer);
    }
}
