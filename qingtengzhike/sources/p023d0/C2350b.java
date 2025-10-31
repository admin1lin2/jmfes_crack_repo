package p023d0;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* renamed from: d0.b */
/* loaded from: classes.dex */
public class C2350b {

    /* renamed from: W */
    private static SimpleDateFormat f11273W;

    /* renamed from: a0 */
    private static final d[] f11277a0;

    /* renamed from: b0 */
    private static final d[] f11278b0;

    /* renamed from: c0 */
    private static final d[] f11279c0;

    /* renamed from: d0 */
    private static final d[] f11280d0;

    /* renamed from: e0 */
    private static final d[] f11281e0;

    /* renamed from: f0 */
    private static final d f11282f0;

    /* renamed from: g0 */
    private static final d[] f11283g0;

    /* renamed from: h0 */
    private static final d[] f11284h0;

    /* renamed from: i0 */
    private static final d[] f11285i0;

    /* renamed from: j0 */
    private static final d[] f11286j0;

    /* renamed from: k0 */
    static final d[][] f11287k0;

    /* renamed from: l0 */
    private static final d[] f11288l0;

    /* renamed from: m0 */
    private static final d f11289m0;

    /* renamed from: n0 */
    private static final d f11290n0;

    /* renamed from: o0 */
    private static final HashMap<Integer, d>[] f11291o0;

    /* renamed from: p0 */
    private static final HashMap<String, d>[] f11292p0;

    /* renamed from: q0 */
    private static final HashSet<String> f11293q0;

    /* renamed from: r0 */
    private static final HashMap<Integer, Integer> f11294r0;

    /* renamed from: s0 */
    static final Charset f11295s0;

    /* renamed from: t0 */
    static final byte[] f11296t0;

    /* renamed from: u0 */
    private static final byte[] f11297u0;

    /* renamed from: v0 */
    private static final Pattern f11298v0;

    /* renamed from: w0 */
    private static final Pattern f11300w0;

    /* renamed from: a */
    private String f11304a;

    /* renamed from: b */
    private FileDescriptor f11305b;

    /* renamed from: c */
    private AssetManager.AssetInputStream f11306c;

    /* renamed from: d */
    private int f11307d;

    /* renamed from: e */
    private boolean f11308e;

    /* renamed from: f */
    private final HashMap<String, c>[] f11309f;

    /* renamed from: g */
    private Set<Integer> f11310g;

    /* renamed from: h */
    private ByteOrder f11311h;

    /* renamed from: i */
    private boolean f11312i;

    /* renamed from: j */
    private boolean f11313j;

    /* renamed from: k */
    private boolean f11314k;

    /* renamed from: l */
    private int f11315l;

    /* renamed from: m */
    private int f11316m;

    /* renamed from: n */
    private byte[] f11317n;

    /* renamed from: o */
    private int f11318o;

    /* renamed from: p */
    private int f11319p;

    /* renamed from: q */
    private int f11320q;

    /* renamed from: r */
    private int f11321r;

    /* renamed from: s */
    private int f11322s;

    /* renamed from: t */
    private int f11323t;

    /* renamed from: u */
    private boolean f11324u;

    /* renamed from: v */
    private boolean f11325v;

    /* renamed from: w */
    private static final boolean f11299w = Log.isLoggable("ExifInterface", 3);

    /* renamed from: x */
    private static final List<Integer> f11301x = Arrays.asList(1, 6, 3, 8);

    /* renamed from: y */
    private static final List<Integer> f11302y = Arrays.asList(2, 7, 4, 5);

    /* renamed from: z */
    public static final int[] f11303z = {8, 8, 8};

    /* renamed from: A */
    public static final int[] f11251A = {4};

    /* renamed from: B */
    public static final int[] f11252B = {8};

    /* renamed from: C */
    static final byte[] f11253C = {-1, -40, -1};

    /* renamed from: D */
    private static final byte[] f11254D = {102, 116, 121, 112};

    /* renamed from: E */
    private static final byte[] f11255E = {109, 105, 102, 49};

    /* renamed from: F */
    private static final byte[] f11256F = {104, 101, 105, 99};

    /* renamed from: G */
    private static final byte[] f11257G = {79, 76, 89, 77, 80, 0};

    /* renamed from: H */
    private static final byte[] f11258H = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: I */
    private static final byte[] f11259I = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* renamed from: J */
    private static final byte[] f11260J = {101, 88, 73, 102};

    /* renamed from: K */
    private static final byte[] f11261K = {73, 72, 68, 82};

    /* renamed from: L */
    private static final byte[] f11262L = {73, 69, 78, 68};

    /* renamed from: M */
    private static final byte[] f11263M = {82, 73, 70, 70};

    /* renamed from: N */
    private static final byte[] f11264N = {87, 69, 66, 80};

    /* renamed from: O */
    private static final byte[] f11265O = {69, 88, 73, 70};

    /* renamed from: P */
    private static final byte[] f11266P = {-99, 1, 42};

    /* renamed from: Q */
    private static final byte[] f11267Q = "VP8X".getBytes(Charset.defaultCharset());

    /* renamed from: R */
    private static final byte[] f11268R = "VP8L".getBytes(Charset.defaultCharset());

    /* renamed from: S */
    private static final byte[] f11269S = "VP8 ".getBytes(Charset.defaultCharset());

    /* renamed from: T */
    private static final byte[] f11270T = "ANIM".getBytes(Charset.defaultCharset());

    /* renamed from: U */
    private static final byte[] f11271U = "ANMF".getBytes(Charset.defaultCharset());

    /* renamed from: V */
    private static final byte[] f11272V = "XMP ".getBytes(Charset.defaultCharset());

    /* renamed from: X */
    static final String[] f11274X = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: Y */
    static final int[] f11275Y = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: Z */
    static final byte[] f11276Z = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: d0.b$a */
    class a extends MediaDataSource {

        /* renamed from: c */
        long f11326c;

        /* renamed from: f */
        final /* synthetic */ b f11327f;

        a(b bVar) {
            this.f11327f = bVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j6, byte[] bArr, int i6, int i7) {
            if (i7 == 0) {
                return 0;
            }
            if (j6 < 0) {
                return -1;
            }
            try {
                long j7 = this.f11326c;
                if (j7 != j6) {
                    if (j7 >= 0 && j6 >= j7 + this.f11327f.available()) {
                        return -1;
                    }
                    this.f11327f.m12624h(j6);
                    this.f11326c = j6;
                }
                if (i7 > this.f11327f.available()) {
                    i7 = this.f11327f.available();
                }
                int read = this.f11327f.read(bArr, i6, i7);
                if (read >= 0) {
                    this.f11326c += read;
                    return read;
                }
            } catch (IOException unused) {
            }
            this.f11326c = -1L;
            return -1;
        }
    }

    /* renamed from: d0.b$b */
    private static class b extends InputStream implements DataInput {

        /* renamed from: i */
        private static final ByteOrder f11329i = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: j */
        private static final ByteOrder f11330j = ByteOrder.BIG_ENDIAN;

        /* renamed from: c */
        private DataInputStream f11331c;

        /* renamed from: f */
        private ByteOrder f11332f;

        /* renamed from: g */
        final int f11333g;

        /* renamed from: h */
        int f11334h;

        public b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        b(InputStream inputStream, ByteOrder byteOrder) {
            this.f11332f = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f11331c = dataInputStream;
            int available = dataInputStream.available();
            this.f11333g = available;
            this.f11334h = 0;
            this.f11331c.mark(available);
            this.f11332f = byteOrder;
        }

        public b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr));
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f11331c.available();
        }

        /* renamed from: c */
        public int m12621c() {
            return this.f11333g;
        }

        /* renamed from: f */
        public int m12622f() {
            return this.f11334h;
        }

        /* renamed from: g */
        public long m12623g() {
            return readInt() & 4294967295L;
        }

        /* renamed from: h */
        public void m12624h(long j6) {
            int i6 = this.f11334h;
            if (i6 > j6) {
                this.f11334h = 0;
                this.f11331c.reset();
                this.f11331c.mark(this.f11333g);
            } else {
                j6 -= i6;
            }
            int i7 = (int) j6;
            if (skipBytes(i7) != i7) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        /* renamed from: j */
        public void m12625j(ByteOrder byteOrder) {
            this.f11332f = byteOrder;
        }

        @Override // java.io.InputStream
        public int read() {
            this.f11334h++;
            return this.f11331c.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i6, int i7) {
            int read = this.f11331c.read(bArr, i6, i7);
            this.f11334h += read;
            return read;
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f11334h++;
            return this.f11331c.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() {
            int i6 = this.f11334h + 1;
            this.f11334h = i6;
            if (i6 > this.f11333g) {
                throw new EOFException();
            }
            int read = this.f11331c.read();
            if (read >= 0) {
                return (byte) read;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f11334h += 2;
            return this.f11331c.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) {
            int length = this.f11334h + bArr.length;
            this.f11334h = length;
            if (length > this.f11333g) {
                throw new EOFException();
            }
            if (this.f11331c.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i6, int i7) {
            int i8 = this.f11334h + i7;
            this.f11334h = i8;
            if (i8 > this.f11333g) {
                throw new EOFException();
            }
            if (this.f11331c.read(bArr, i6, i7) != i7) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public int readInt() {
            int i6 = this.f11334h + 4;
            this.f11334h = i6;
            if (i6 > this.f11333g) {
                throw new EOFException();
            }
            int read = this.f11331c.read();
            int read2 = this.f11331c.read();
            int read3 = this.f11331c.read();
            int read4 = this.f11331c.read();
            if ((read | read2 | read3 | read4) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f11332f;
            if (byteOrder == f11329i) {
                return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
            }
            if (byteOrder == f11330j) {
                return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
            }
            throw new IOException("Invalid byte order: " + this.f11332f);
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() {
            int i6 = this.f11334h + 8;
            this.f11334h = i6;
            if (i6 > this.f11333g) {
                throw new EOFException();
            }
            int read = this.f11331c.read();
            int read2 = this.f11331c.read();
            int read3 = this.f11331c.read();
            int read4 = this.f11331c.read();
            int read5 = this.f11331c.read();
            int read6 = this.f11331c.read();
            int read7 = this.f11331c.read();
            int read8 = this.f11331c.read();
            if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f11332f;
            if (byteOrder == f11329i) {
                return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
            }
            if (byteOrder == f11330j) {
                return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
            }
            throw new IOException("Invalid byte order: " + this.f11332f);
        }

        @Override // java.io.DataInput
        public short readShort() {
            int i6 = this.f11334h + 2;
            this.f11334h = i6;
            if (i6 > this.f11333g) {
                throw new EOFException();
            }
            int read = this.f11331c.read();
            int read2 = this.f11331c.read();
            if ((read | read2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f11332f;
            if (byteOrder == f11329i) {
                return (short) ((read2 << 8) + read);
            }
            if (byteOrder == f11330j) {
                return (short) ((read << 8) + read2);
            }
            throw new IOException("Invalid byte order: " + this.f11332f);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f11334h += 2;
            return this.f11331c.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f11334h++;
            return this.f11331c.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() {
            int i6 = this.f11334h + 2;
            this.f11334h = i6;
            if (i6 > this.f11333g) {
                throw new EOFException();
            }
            int read = this.f11331c.read();
            int read2 = this.f11331c.read();
            if ((read | read2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f11332f;
            if (byteOrder == f11329i) {
                return (read2 << 8) + read;
            }
            if (byteOrder == f11330j) {
                return (read << 8) + read2;
            }
            throw new IOException("Invalid byte order: " + this.f11332f);
        }

        @Override // java.io.DataInput
        public int skipBytes(int i6) {
            int min = Math.min(i6, this.f11333g - this.f11334h);
            int i7 = 0;
            while (i7 < min) {
                i7 += this.f11331c.skipBytes(min - i7);
            }
            this.f11334h += i7;
            return i7;
        }
    }

    /* renamed from: d0.b$c */
    private static class c {

        /* renamed from: a */
        public final int f11335a;

        /* renamed from: b */
        public final int f11336b;

        /* renamed from: c */
        public final long f11337c;

        /* renamed from: d */
        public final byte[] f11338d;

        c(int i6, int i7, long j6, byte[] bArr) {
            this.f11335a = i6;
            this.f11336b = i7;
            this.f11337c = j6;
            this.f11338d = bArr;
        }

        c(int i6, int i7, byte[] bArr) {
            this(i6, i7, -1L, bArr);
        }

        /* renamed from: a */
        public static c m12626a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(C2350b.f11295s0);
            return new c(2, bytes.length, bytes);
        }

        /* renamed from: b */
        public static c m12627b(long j6, ByteOrder byteOrder) {
            return m12628c(new long[]{j6}, byteOrder);
        }

        /* renamed from: c */
        public static c m12628c(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C2350b.f11275Y[4] * jArr.length]);
            wrap.order(byteOrder);
            for (long j6 : jArr) {
                wrap.putInt((int) j6);
            }
            return new c(4, jArr.length, wrap.array());
        }

        /* renamed from: d */
        public static c m12629d(e eVar, ByteOrder byteOrder) {
            return m12630e(new e[]{eVar}, byteOrder);
        }

        /* renamed from: e */
        public static c m12630e(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C2350b.f11275Y[5] * eVarArr.length]);
            wrap.order(byteOrder);
            for (e eVar : eVarArr) {
                wrap.putInt((int) eVar.f11343a);
                wrap.putInt((int) eVar.f11344b);
            }
            return new c(5, eVarArr.length, wrap.array());
        }

        /* renamed from: f */
        public static c m12631f(int i6, ByteOrder byteOrder) {
            return m12632g(new int[]{i6}, byteOrder);
        }

        /* renamed from: g */
        public static c m12632g(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C2350b.f11275Y[3] * iArr.length]);
            wrap.order(byteOrder);
            for (int i6 : iArr) {
                wrap.putShort((short) i6);
            }
            return new c(3, iArr.length, wrap.array());
        }

        /* renamed from: h */
        public double m12633h(ByteOrder byteOrder) {
            Object m12636k = m12636k(byteOrder);
            if (m12636k == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (m12636k instanceof String) {
                return Double.parseDouble((String) m12636k);
            }
            if (m12636k instanceof long[]) {
                if (((long[]) m12636k).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (m12636k instanceof int[]) {
                if (((int[]) m12636k).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (m12636k instanceof double[]) {
                double[] dArr = (double[]) m12636k;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(m12636k instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) m12636k;
            if (eVarArr.length == 1) {
                return eVarArr[0].m12638a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* renamed from: i */
        public int m12634i(ByteOrder byteOrder) {
            Object m12636k = m12636k(byteOrder);
            if (m12636k == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (m12636k instanceof String) {
                return Integer.parseInt((String) m12636k);
            }
            if (m12636k instanceof long[]) {
                long[] jArr = (long[]) m12636k;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(m12636k instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) m12636k;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* renamed from: j */
        public String m12635j(ByteOrder byteOrder) {
            Object m12636k = m12636k(byteOrder);
            if (m12636k == null) {
                return null;
            }
            if (m12636k instanceof String) {
                return (String) m12636k;
            }
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            if (m12636k instanceof long[]) {
                long[] jArr = (long[]) m12636k;
                while (i6 < jArr.length) {
                    sb.append(jArr[i6]);
                    i6++;
                    if (i6 != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (m12636k instanceof int[]) {
                int[] iArr = (int[]) m12636k;
                while (i6 < iArr.length) {
                    sb.append(iArr[i6]);
                    i6++;
                    if (i6 != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (m12636k instanceof double[]) {
                double[] dArr = (double[]) m12636k;
                while (i6 < dArr.length) {
                    sb.append(dArr[i6]);
                    i6++;
                    if (i6 != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(m12636k instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) m12636k;
            while (i6 < eVarArr.length) {
                sb.append(eVarArr[i6].f11343a);
                sb.append('/');
                sb.append(eVarArr[i6].f11344b);
                i6++;
                if (i6 != eVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x0198: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:168:0x0198 */
        /* JADX WARN: Removed duplicated region for block: B:171:0x019b A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        java.lang.Object m12636k(java.nio.ByteOrder r11) {
            /*
                Method dump skipped, instructions count: 448
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p023d0.C2350b.c.m12636k(java.nio.ByteOrder):java.lang.Object");
        }

        public String toString() {
            return "(" + C2350b.f11274X[this.f11335a] + ", data length:" + this.f11338d.length + ")";
        }
    }

    /* renamed from: d0.b$d */
    static class d {

        /* renamed from: a */
        public final int f11339a;

        /* renamed from: b */
        public final String f11340b;

        /* renamed from: c */
        public final int f11341c;

        /* renamed from: d */
        public final int f11342d;

        d(String str, int i6, int i7) {
            this.f11340b = str;
            this.f11339a = i6;
            this.f11341c = i7;
            this.f11342d = -1;
        }

        d(String str, int i6, int i7, int i8) {
            this.f11340b = str;
            this.f11339a = i6;
            this.f11341c = i7;
            this.f11342d = i8;
        }

        /* renamed from: a */
        boolean m12637a(int i6) {
            int i7;
            int i8 = this.f11341c;
            if (i8 == 7 || i6 == 7 || i8 == i6 || (i7 = this.f11342d) == i6) {
                return true;
            }
            if ((i8 == 4 || i7 == 4) && i6 == 3) {
                return true;
            }
            if ((i8 == 9 || i7 == 9) && i6 == 8) {
                return true;
            }
            return (i8 == 12 || i7 == 12) && i6 == 11;
        }
    }

    /* renamed from: d0.b$e */
    private static class e {

        /* renamed from: a */
        public final long f11343a;

        /* renamed from: b */
        public final long f11344b;

        e(long j6, long j7) {
            if (j7 == 0) {
                this.f11343a = 0L;
                this.f11344b = 1L;
            } else {
                this.f11343a = j6;
                this.f11344b = j7;
            }
        }

        /* renamed from: a */
        public double m12638a() {
            return this.f11343a / this.f11344b;
        }

        public String toString() {
            return this.f11343a + "/" + this.f11344b;
        }
    }

    static {
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        f11277a0 = dVarArr;
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f11278b0 = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        f11279c0 = dVarArr3;
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        f11280d0 = dVarArr4;
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f11281e0 = dVarArr5;
        f11282f0 = new d("StripOffsets", 273, 3);
        d[] dVarArr6 = {new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)};
        f11283g0 = dVarArr6;
        d[] dVarArr7 = {new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)};
        f11284h0 = dVarArr7;
        d[] dVarArr8 = {new d("AspectFrame", 4371, 3)};
        f11285i0 = dVarArr8;
        d[] dVarArr9 = {new d("ColorSpace", 55, 3)};
        f11286j0 = dVarArr9;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        f11287k0 = dVarArr10;
        f11288l0 = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        f11289m0 = new d("JPEGInterchangeFormat", 513, 4);
        f11290n0 = new d("JPEGInterchangeFormatLength", 514, 4);
        f11291o0 = new HashMap[dVarArr10.length];
        f11292p0 = new HashMap[dVarArr10.length];
        f11293q0 = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f11294r0 = new HashMap<>();
        Charset forName = Charset.forName("US-ASCII");
        f11295s0 = forName;
        f11296t0 = "Exif\u0000\u0000".getBytes(forName);
        f11297u0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        f11273W = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i6 = 0;
        while (true) {
            d[][] dVarArr11 = f11287k0;
            if (i6 >= dVarArr11.length) {
                HashMap<Integer, Integer> hashMap = f11294r0;
                d[] dVarArr12 = f11288l0;
                hashMap.put(Integer.valueOf(dVarArr12[0].f11339a), 5);
                hashMap.put(Integer.valueOf(dVarArr12[1].f11339a), 1);
                hashMap.put(Integer.valueOf(dVarArr12[2].f11339a), 2);
                hashMap.put(Integer.valueOf(dVarArr12[3].f11339a), 3);
                hashMap.put(Integer.valueOf(dVarArr12[4].f11339a), 7);
                hashMap.put(Integer.valueOf(dVarArr12[5].f11339a), 8);
                f11298v0 = Pattern.compile(".*[1-9].*");
                f11300w0 = Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
                return;
            }
            f11291o0[i6] = new HashMap<>();
            f11292p0[i6] = new HashMap<>();
            for (d dVar : dVarArr11[i6]) {
                f11291o0[i6].put(Integer.valueOf(dVar.f11339a), dVar);
                f11292p0[i6].put(dVar.f11340b, dVar);
            }
            i6++;
        }
    }

    public C2350b(InputStream inputStream) {
        this(inputStream, false);
    }

    private C2350b(InputStream inputStream, boolean z5) {
        d[][] dVarArr = f11287k0;
        this.f11309f = new HashMap[dVarArr.length];
        this.f11310g = new HashSet(dVarArr.length);
        this.f11311h = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new NullPointerException("inputStream cannot be null");
        }
        this.f11304a = null;
        if (z5) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            if (!m12611s(bufferedInputStream)) {
                Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                return;
            }
            this.f11308e = true;
            this.f11306c = null;
            this.f11305b = null;
            inputStream = bufferedInputStream;
        } else {
            if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f11306c = (AssetManager.AssetInputStream) inputStream;
            } else {
                if (inputStream instanceof FileInputStream) {
                    FileInputStream fileInputStream = (FileInputStream) inputStream;
                    if (m12618z(fileInputStream.getFD())) {
                        this.f11306c = null;
                        this.f11305b = fileInputStream.getFD();
                    }
                }
                this.f11306c = null;
            }
            this.f11305b = null;
        }
        m12583D(inputStream);
    }

    /* renamed from: A */
    private boolean m12580A(HashMap hashMap) {
        c cVar;
        int m12634i;
        c cVar2 = (c) hashMap.get("BitsPerSample");
        if (cVar2 != null) {
            int[] iArr = (int[]) cVar2.m12636k(this.f11311h);
            int[] iArr2 = f11303z;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f11307d == 3 && (cVar = (c) hashMap.get("PhotometricInterpretation")) != null && (((m12634i = cVar.m12634i(this.f11311h)) == 1 && Arrays.equals(iArr, f11252B)) || (m12634i == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!f11299w) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    /* renamed from: B */
    private boolean m12581B(HashMap hashMap) {
        c cVar = (c) hashMap.get("ImageLength");
        c cVar2 = (c) hashMap.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.m12634i(this.f11311h) <= 512 && cVar2.m12634i(this.f11311h) <= 512;
    }

    /* renamed from: C */
    private boolean m12582C(byte[] bArr) {
        int i6 = 0;
        while (true) {
            byte[] bArr2 = f11263M;
            if (i6 >= bArr2.length) {
                int i7 = 0;
                while (true) {
                    byte[] bArr3 = f11264N;
                    if (i7 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f11263M.length + i7 + 4] != bArr3[i7]) {
                        return false;
                    }
                    i7++;
                }
            } else {
                if (bArr[i6] != bArr2[i6]) {
                    return false;
                }
                i6++;
            }
        }
    }

    /* renamed from: D */
    private void m12583D(InputStream inputStream) {
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i6 = 0; i6 < f11287k0.length; i6++) {
            try {
                try {
                    this.f11309f[i6] = new HashMap<>();
                } catch (IOException e6) {
                    this.f11324u = false;
                    boolean z5 = f11299w;
                    if (z5) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e6);
                    }
                    m12595a();
                    if (!z5) {
                        return;
                    }
                }
            } finally {
                m12595a();
                if (f11299w) {
                    m12585F();
                }
            }
        }
        if (!this.f11308e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f11307d = m12601i(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        b bVar = new b(inputStream);
        if (!this.f11308e) {
            switch (this.f11307d) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 8:
                case 11:
                    m12605m(bVar);
                    break;
                case 4:
                    m12600h(bVar, 0, 0);
                    break;
                case 7:
                    m12602j(bVar);
                    break;
                case 9:
                    m12604l(bVar);
                    break;
                case 10:
                    m12606n(bVar);
                    break;
                case 12:
                    m12599g(bVar);
                    break;
                case 13:
                    m12603k(bVar);
                    break;
                case 14:
                    m12608p(bVar);
                    break;
            }
        } else {
            m12607o(bVar);
        }
        m12590K(bVar);
        this.f11324u = true;
    }

    /* renamed from: E */
    private void m12584E(b bVar, int i6) {
        ByteOrder m12586G = m12586G(bVar);
        this.f11311h = m12586G;
        bVar.m12625j(m12586G);
        int readUnsignedShort = bVar.readUnsignedShort();
        int i7 = this.f11307d;
        if (i7 != 7 && i7 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = bVar.readInt();
        if (readInt < 8 || readInt >= i6) {
            throw new IOException("Invalid first Ifd offset: " + readInt);
        }
        int i8 = readInt - 8;
        if (i8 <= 0 || bVar.skipBytes(i8) == i8) {
            return;
        }
        throw new IOException("Couldn't jump to first Ifd: " + i8);
    }

    /* renamed from: F */
    private void m12585F() {
        for (int i6 = 0; i6 < this.f11309f.length; i6++) {
            Log.d("ExifInterface", "The size of tag group[" + i6 + "]: " + this.f11309f[i6].size());
            for (Map.Entry<String, c> entry : this.f11309f[i6].entrySet()) {
                c value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.m12635j(this.f11311h) + "'");
            }
        }
    }

    /* renamed from: G */
    private ByteOrder m12586G(b bVar) {
        short readShort = bVar.readShort();
        if (readShort == 18761) {
            if (f11299w) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            if (f11299w) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
    }

    /* renamed from: H */
    private void m12587H(byte[] bArr, int i6) {
        b bVar = new b(bArr);
        m12584E(bVar, bArr.length);
        m12588I(bVar, i6);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02db  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m12588I(p023d0.C2350b.b r31, int r32) {
        /*
            Method dump skipped, instructions count: 1017
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p023d0.C2350b.m12588I(d0.b$b, int):void");
    }

    /* renamed from: J */
    private void m12589J(b bVar, int i6) {
        c cVar;
        c cVar2 = this.f11309f[i6].get("ImageLength");
        c cVar3 = this.f11309f[i6].get("ImageWidth");
        if ((cVar2 == null || cVar3 == null) && (cVar = this.f11309f[i6].get("JPEGInterchangeFormat")) != null) {
            m12600h(bVar, cVar.m12634i(this.f11311h), i6);
        }
    }

    /* renamed from: K */
    private void m12590K(b bVar) {
        HashMap<String, c> hashMap = this.f11309f[4];
        c cVar = hashMap.get("Compression");
        if (cVar != null) {
            int m12634i = cVar.m12634i(this.f11311h);
            this.f11318o = m12634i;
            if (m12634i != 1) {
                if (m12634i != 6) {
                    if (m12634i != 7) {
                        return;
                    }
                }
            }
            if (m12580A(hashMap)) {
                m12610r(bVar, hashMap);
                return;
            }
            return;
        }
        this.f11318o = 6;
        m12609q(bVar, hashMap);
    }

    /* renamed from: L */
    private static boolean m12591L(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr.length < bArr2.length) {
            return false;
        }
        for (int i6 = 0; i6 < bArr2.length; i6++) {
            if (bArr[i6] != bArr2[i6]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: M */
    private void m12592M(int i6, int i7) {
        String str;
        if (this.f11309f[i6].isEmpty() || this.f11309f[i7].isEmpty()) {
            if (f11299w) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = this.f11309f[i6].get("ImageLength");
        c cVar2 = this.f11309f[i6].get("ImageWidth");
        c cVar3 = this.f11309f[i7].get("ImageLength");
        c cVar4 = this.f11309f[i7].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (!f11299w) {
                return;
            } else {
                str = "First image does not contain valid size information";
            }
        } else {
            if (cVar3 != null && cVar4 != null) {
                int m12634i = cVar.m12634i(this.f11311h);
                int m12634i2 = cVar2.m12634i(this.f11311h);
                int m12634i3 = cVar3.m12634i(this.f11311h);
                int m12634i4 = cVar4.m12634i(this.f11311h);
                if (m12634i >= m12634i3 || m12634i2 >= m12634i4) {
                    return;
                }
                HashMap<String, c>[] hashMapArr = this.f11309f;
                HashMap<String, c> hashMap = hashMapArr[i6];
                hashMapArr[i6] = hashMapArr[i7];
                hashMapArr[i7] = hashMap;
                return;
            }
            if (!f11299w) {
                return;
            } else {
                str = "Second image does not contain valid size information";
            }
        }
        Log.d("ExifInterface", str);
    }

    /* renamed from: N */
    private void m12593N(b bVar, int i6) {
        StringBuilder sb;
        String arrays;
        c m12631f;
        c m12631f2;
        c cVar = this.f11309f[i6].get("DefaultCropSize");
        c cVar2 = this.f11309f[i6].get("SensorTopBorder");
        c cVar3 = this.f11309f[i6].get("SensorLeftBorder");
        c cVar4 = this.f11309f[i6].get("SensorBottomBorder");
        c cVar5 = this.f11309f[i6].get("SensorRightBorder");
        if (cVar == null) {
            if (cVar2 == null || cVar3 == null || cVar4 == null || cVar5 == null) {
                m12589J(bVar, i6);
                return;
            }
            int m12634i = cVar2.m12634i(this.f11311h);
            int m12634i2 = cVar4.m12634i(this.f11311h);
            int m12634i3 = cVar5.m12634i(this.f11311h);
            int m12634i4 = cVar3.m12634i(this.f11311h);
            if (m12634i2 <= m12634i || m12634i3 <= m12634i4) {
                return;
            }
            c m12631f3 = c.m12631f(m12634i2 - m12634i, this.f11311h);
            c m12631f4 = c.m12631f(m12634i3 - m12634i4, this.f11311h);
            this.f11309f[i6].put("ImageLength", m12631f3);
            this.f11309f[i6].put("ImageWidth", m12631f4);
            return;
        }
        if (cVar.f11335a == 5) {
            e[] eVarArr = (e[]) cVar.m12636k(this.f11311h);
            if (eVarArr != null && eVarArr.length == 2) {
                m12631f = c.m12629d(eVarArr[0], this.f11311h);
                m12631f2 = c.m12629d(eVarArr[1], this.f11311h);
                this.f11309f[i6].put("ImageWidth", m12631f);
                this.f11309f[i6].put("ImageLength", m12631f2);
                return;
            }
            sb = new StringBuilder();
            sb.append("Invalid crop size values. cropSize=");
            arrays = Arrays.toString(eVarArr);
            sb.append(arrays);
            Log.w("ExifInterface", sb.toString());
        }
        int[] iArr = (int[]) cVar.m12636k(this.f11311h);
        if (iArr != null && iArr.length == 2) {
            m12631f = c.m12631f(iArr[0], this.f11311h);
            m12631f2 = c.m12631f(iArr[1], this.f11311h);
            this.f11309f[i6].put("ImageWidth", m12631f);
            this.f11309f[i6].put("ImageLength", m12631f2);
            return;
        }
        sb = new StringBuilder();
        sb.append("Invalid crop size values. cropSize=");
        arrays = Arrays.toString(iArr);
        sb.append(arrays);
        Log.w("ExifInterface", sb.toString());
    }

    /* renamed from: O */
    private void m12594O() {
        m12592M(0, 5);
        m12592M(0, 4);
        m12592M(5, 4);
        c cVar = this.f11309f[1].get("PixelXDimension");
        c cVar2 = this.f11309f[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            this.f11309f[0].put("ImageWidth", cVar);
            this.f11309f[0].put("ImageLength", cVar2);
        }
        if (this.f11309f[4].isEmpty() && m12581B(this.f11309f[5])) {
            HashMap<String, c>[] hashMapArr = this.f11309f;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (m12581B(this.f11309f[4])) {
            return;
        }
        Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
    }

    /* renamed from: a */
    private void m12595a() {
        String m12619d = m12619d("DateTimeOriginal");
        if (m12619d != null && m12619d("DateTime") == null) {
            this.f11309f[0].put("DateTime", c.m12626a(m12619d));
        }
        if (m12619d("ImageWidth") == null) {
            this.f11309f[0].put("ImageWidth", c.m12627b(0L, this.f11311h));
        }
        if (m12619d("ImageLength") == null) {
            this.f11309f[0].put("ImageLength", c.m12627b(0L, this.f11311h));
        }
        if (m12619d("Orientation") == null) {
            this.f11309f[0].put("Orientation", c.m12627b(0L, this.f11311h));
        }
        if (m12619d("LightSource") == null) {
            this.f11309f[1].put("LightSource", c.m12627b(0L, this.f11311h));
        }
    }

    /* renamed from: b */
    private static String m12596b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b6 : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b6)));
        }
        return sb.toString();
    }

    /* renamed from: c */
    private static long[] m12597c(Object obj) {
        if (!(obj instanceof int[])) {
            if (obj instanceof long[]) {
                return (long[]) obj;
            }
            return null;
        }
        int[] iArr = (int[]) obj;
        long[] jArr = new long[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            jArr[i6] = iArr[i6];
        }
        return jArr;
    }

    /* renamed from: f */
    private c m12598f(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f11299w) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i6 = 0; i6 < f11287k0.length; i6++) {
            c cVar = this.f11309f[i6].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    /* renamed from: g */
    private void m12599g(b bVar) {
        String str;
        String str2;
        String str3;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                mediaMetadataRetriever.setDataSource(new a(bVar));
            } else {
                FileDescriptor fileDescriptor = this.f11305b;
                if (fileDescriptor != null) {
                    mediaMetadataRetriever.setDataSource(fileDescriptor);
                } else {
                    String str4 = this.f11304a;
                    if (str4 == null) {
                        return;
                    } else {
                        mediaMetadataRetriever.setDataSource(str4);
                    }
                }
            }
            String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
            String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
            if ("yes".equals(extractMetadata3)) {
                str = mediaMetadataRetriever.extractMetadata(29);
                str2 = mediaMetadataRetriever.extractMetadata(30);
                str3 = mediaMetadataRetriever.extractMetadata(31);
            } else if ("yes".equals(extractMetadata4)) {
                str = mediaMetadataRetriever.extractMetadata(18);
                str2 = mediaMetadataRetriever.extractMetadata(19);
                str3 = mediaMetadataRetriever.extractMetadata(24);
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            if (str != null) {
                this.f11309f[0].put("ImageWidth", c.m12631f(Integer.parseInt(str), this.f11311h));
            }
            if (str2 != null) {
                this.f11309f[0].put("ImageLength", c.m12631f(Integer.parseInt(str2), this.f11311h));
            }
            if (str3 != null) {
                int parseInt = Integer.parseInt(str3);
                this.f11309f[0].put("Orientation", c.m12631f(parseInt != 90 ? parseInt != 180 ? parseInt != 270 ? 1 : 8 : 3 : 6, this.f11311h));
            }
            if (extractMetadata != null && extractMetadata2 != null) {
                int parseInt2 = Integer.parseInt(extractMetadata);
                int parseInt3 = Integer.parseInt(extractMetadata2);
                if (parseInt3 <= 6) {
                    throw new IOException("Invalid exif length");
                }
                bVar.m12624h(parseInt2);
                byte[] bArr = new byte[6];
                if (bVar.read(bArr) != 6) {
                    throw new IOException("Can't read identifier");
                }
                int i6 = parseInt2 + 6;
                int i7 = parseInt3 - 6;
                if (!Arrays.equals(bArr, f11296t0)) {
                    throw new IOException("Invalid identifier");
                }
                byte[] bArr2 = new byte[i7];
                if (bVar.read(bArr2) != i7) {
                    throw new IOException("Can't read exif");
                }
                this.f11319p = i6;
                m12587H(bArr2, 0);
            }
            if (f11299w) {
                Log.d("ExifInterface", "Heif meta: " + str + "x" + str2 + ", rotation " + str3);
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0199, code lost:
    
        r20.m12625j(r19.f11311h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x019e, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x018d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c2 A[FALL_THROUGH] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m12600h(p023d0.C2350b.b r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p023d0.C2350b.m12600h(d0.b$b, int, int):void");
    }

    /* renamed from: i */
    private int m12601i(BufferedInputStream bufferedInputStream) {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m12613u(bArr)) {
            return 4;
        }
        if (m12616x(bArr)) {
            return 9;
        }
        if (m12612t(bArr)) {
            return 12;
        }
        if (m12614v(bArr)) {
            return 7;
        }
        if (m12617y(bArr)) {
            return 10;
        }
        if (m12615w(bArr)) {
            return 13;
        }
        return m12582C(bArr) ? 14 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m12602j(p023d0.C2350b.b r6) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p023d0.C2350b.m12602j(d0.b$b):void");
    }

    /* renamed from: k */
    private void m12603k(b bVar) {
        if (f11299w) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.m12625j(ByteOrder.BIG_ENDIAN);
        byte[] bArr = f11259I;
        bVar.skipBytes(bArr.length);
        int length = bArr.length + 0;
        while (true) {
            try {
                int readInt = bVar.readInt();
                int i6 = length + 4;
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i7 = i6 + 4;
                if (i7 == 16 && !Arrays.equals(bArr2, f11261K)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f11262L)) {
                    return;
                }
                if (Arrays.equals(bArr2, f11260J)) {
                    byte[] bArr3 = new byte[readInt];
                    if (bVar.read(bArr3) != readInt) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + m12596b(bArr2));
                    }
                    int readInt2 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == readInt2) {
                        this.f11319p = i7;
                        m12587H(bArr3, 0);
                        m12594O();
                        return;
                    } else {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                    }
                }
                int i8 = readInt + 4;
                bVar.skipBytes(i8);
                length = i7 + i8;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    /* renamed from: l */
    private void m12604l(b bVar) {
        bVar.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        bVar.read(bArr);
        bVar.skipBytes(4);
        bVar.read(bArr2);
        int i6 = ByteBuffer.wrap(bArr).getInt();
        int i7 = ByteBuffer.wrap(bArr2).getInt();
        m12600h(bVar, i6, 5);
        bVar.m12624h(i7);
        bVar.m12625j(ByteOrder.BIG_ENDIAN);
        int readInt = bVar.readInt();
        if (f11299w) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i8 = 0; i8 < readInt; i8++) {
            int readUnsignedShort = bVar.readUnsignedShort();
            int readUnsignedShort2 = bVar.readUnsignedShort();
            if (readUnsignedShort == f11282f0.f11339a) {
                short readShort = bVar.readShort();
                short readShort2 = bVar.readShort();
                c m12631f = c.m12631f(readShort, this.f11311h);
                c m12631f2 = c.m12631f(readShort2, this.f11311h);
                this.f11309f[0].put("ImageLength", m12631f);
                this.f11309f[0].put("ImageWidth", m12631f2);
                if (f11299w) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            bVar.skipBytes(readUnsignedShort2);
        }
    }

    /* renamed from: m */
    private void m12605m(b bVar) {
        c cVar;
        m12584E(bVar, bVar.available());
        m12588I(bVar, 0);
        m12593N(bVar, 0);
        m12593N(bVar, 5);
        m12593N(bVar, 4);
        m12594O();
        if (this.f11307d != 8 || (cVar = this.f11309f[1].get("MakerNote")) == null) {
            return;
        }
        b bVar2 = new b(cVar.f11338d);
        bVar2.m12625j(this.f11311h);
        bVar2.m12624h(6L);
        m12588I(bVar2, 9);
        c cVar2 = this.f11309f[9].get("ColorSpace");
        if (cVar2 != null) {
            this.f11309f[1].put("ColorSpace", cVar2);
        }
    }

    /* renamed from: n */
    private void m12606n(b bVar) {
        m12605m(bVar);
        if (this.f11309f[0].get("JpgFromRaw") != null) {
            m12600h(bVar, this.f11323t, 5);
        }
        c cVar = this.f11309f[0].get("ISO");
        c cVar2 = this.f11309f[1].get("PhotographicSensitivity");
        if (cVar == null || cVar2 != null) {
            return;
        }
        this.f11309f[1].put("PhotographicSensitivity", cVar);
    }

    /* renamed from: o */
    private void m12607o(b bVar) {
        byte[] bArr = f11296t0;
        bVar.skipBytes(bArr.length);
        byte[] bArr2 = new byte[bVar.available()];
        bVar.readFully(bArr2);
        this.f11319p = bArr.length;
        m12587H(bArr2, 0);
    }

    /* renamed from: p */
    private void m12608p(b bVar) {
        if (f11299w) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.m12625j(ByteOrder.LITTLE_ENDIAN);
        bVar.skipBytes(f11263M.length);
        int readInt = bVar.readInt() + 8;
        int skipBytes = bVar.skipBytes(f11264N.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (bVar.read(bArr) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int readInt2 = bVar.readInt();
                int i6 = skipBytes + 4 + 4;
                if (Arrays.equals(f11265O, bArr)) {
                    byte[] bArr2 = new byte[readInt2];
                    if (bVar.read(bArr2) == readInt2) {
                        this.f11319p = i6;
                        m12587H(bArr2, 0);
                        this.f11319p = i6;
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + m12596b(bArr));
                    }
                }
                if (readInt2 % 2 == 1) {
                    readInt2++;
                }
                int i7 = i6 + readInt2;
                if (i7 == readInt) {
                    return;
                }
                if (i7 > readInt) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                int skipBytes2 = bVar.skipBytes(readInt2);
                if (skipBytes2 != readInt2) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                skipBytes = i6 + skipBytes2;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    /* renamed from: q */
    private void m12609q(b bVar, HashMap hashMap) {
        c cVar = (c) hashMap.get("JPEGInterchangeFormat");
        c cVar2 = (c) hashMap.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int m12634i = cVar.m12634i(this.f11311h);
        int m12634i2 = cVar2.m12634i(this.f11311h);
        if (this.f11307d == 7) {
            m12634i += this.f11320q;
        }
        int min = Math.min(m12634i2, bVar.m12621c() - m12634i);
        if (m12634i > 0 && min > 0) {
            this.f11312i = true;
            int i6 = this.f11319p + m12634i;
            this.f11315l = i6;
            this.f11316m = min;
            if (this.f11304a == null && this.f11306c == null && this.f11305b == null) {
                byte[] bArr = new byte[min];
                bVar.m12624h(i6);
                bVar.readFully(bArr);
                this.f11317n = bArr;
            }
        }
        if (f11299w) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + m12634i + ", length: " + min);
        }
    }

    /* renamed from: r */
    private void m12610r(b bVar, HashMap hashMap) {
        String str;
        c cVar = (c) hashMap.get("StripOffsets");
        c cVar2 = (c) hashMap.get("StripByteCounts");
        if (cVar == null || cVar2 == null) {
            return;
        }
        long[] m12597c = m12597c(cVar.m12636k(this.f11311h));
        long[] m12597c2 = m12597c(cVar2.m12636k(this.f11311h));
        if (m12597c == null || m12597c.length == 0) {
            str = "stripOffsets should not be null or have zero length.";
        } else if (m12597c2 == null || m12597c2.length == 0) {
            str = "stripByteCounts should not be null or have zero length.";
        } else {
            if (m12597c.length == m12597c2.length) {
                long j6 = 0;
                for (long j7 : m12597c2) {
                    j6 += j7;
                }
                int i6 = (int) j6;
                byte[] bArr = new byte[i6];
                this.f11314k = true;
                this.f11313j = true;
                this.f11312i = true;
                int i7 = 0;
                int i8 = 0;
                for (int i9 = 0; i9 < m12597c.length; i9++) {
                    int i10 = (int) m12597c[i9];
                    int i11 = (int) m12597c2[i9];
                    if (i9 < m12597c.length - 1 && i10 + i11 != m12597c[i9 + 1]) {
                        this.f11314k = false;
                    }
                    int i12 = i10 - i7;
                    if (i12 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                    }
                    bVar.m12624h(i12);
                    int i13 = i7 + i12;
                    byte[] bArr2 = new byte[i11];
                    bVar.read(bArr2);
                    i7 = i13 + i11;
                    System.arraycopy(bArr2, 0, bArr, i8, i11);
                    i8 += i11;
                }
                this.f11317n = bArr;
                if (this.f11314k) {
                    this.f11315l = ((int) m12597c[0]) + this.f11319p;
                    this.f11316m = i6;
                    return;
                }
                return;
            }
            str = "stripOffsets and stripByteCounts should have same length.";
        }
        Log.w("ExifInterface", str);
    }

    /* renamed from: s */
    private static boolean m12611s(BufferedInputStream bufferedInputStream) {
        byte[] bArr = f11296t0;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i6 = 0;
        while (true) {
            byte[] bArr3 = f11296t0;
            if (i6 >= bArr3.length) {
                return true;
            }
            if (bArr2[i6] != bArr3[i6]) {
                return false;
            }
            i6++;
        }
    }

    /* renamed from: t */
    private boolean m12612t(byte[] bArr) {
        b bVar;
        long readInt;
        byte[] bArr2;
        long j6;
        b bVar2 = null;
        try {
            try {
                bVar = new b(bArr);
                try {
                    readInt = bVar.readInt();
                    bArr2 = new byte[4];
                    bVar.read(bArr2);
                } catch (Exception e6) {
                    e = e6;
                    bVar2 = bVar;
                    if (f11299w) {
                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                    }
                    if (bVar2 != null) {
                        bVar2.close();
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e7) {
            e = e7;
        }
        if (!Arrays.equals(bArr2, f11254D)) {
            bVar.close();
            return false;
        }
        if (readInt == 1) {
            readInt = bVar.readLong();
            j6 = 16;
            if (readInt < 16) {
                bVar.close();
                return false;
            }
        } else {
            j6 = 8;
        }
        if (readInt > bArr.length) {
            readInt = bArr.length;
        }
        long j7 = readInt - j6;
        if (j7 < 8) {
            bVar.close();
            return false;
        }
        byte[] bArr3 = new byte[4];
        boolean z5 = false;
        boolean z6 = false;
        for (long j8 = 0; j8 < j7 / 4; j8++) {
            if (bVar.read(bArr3) != 4) {
                bVar.close();
                return false;
            }
            if (j8 != 1) {
                if (Arrays.equals(bArr3, f11255E)) {
                    z5 = true;
                } else if (Arrays.equals(bArr3, f11256F)) {
                    z6 = true;
                }
                if (z5 && z6) {
                    bVar.close();
                    return true;
                }
            }
        }
        bVar.close();
        return false;
    }

    /* renamed from: u */
    private static boolean m12613u(byte[] bArr) {
        int i6 = 0;
        while (true) {
            byte[] bArr2 = f11253C;
            if (i6 >= bArr2.length) {
                return true;
            }
            if (bArr[i6] != bArr2[i6]) {
                return false;
            }
            i6++;
        }
    }

    /* renamed from: v */
    private boolean m12614v(byte[] bArr) {
        b bVar;
        b bVar2 = null;
        try {
            bVar = new b(bArr);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            ByteOrder m12586G = m12586G(bVar);
            this.f11311h = m12586G;
            bVar.m12625j(m12586G);
            short readShort = bVar.readShort();
            boolean z5 = readShort == 20306 || readShort == 21330;
            bVar.close();
            return z5;
        } catch (Exception unused2) {
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            throw th;
        }
    }

    /* renamed from: w */
    private boolean m12615w(byte[] bArr) {
        int i6 = 0;
        while (true) {
            byte[] bArr2 = f11259I;
            if (i6 >= bArr2.length) {
                return true;
            }
            if (bArr[i6] != bArr2[i6]) {
                return false;
            }
            i6++;
        }
    }

    /* renamed from: x */
    private boolean m12616x(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i6 = 0; i6 < bytes.length; i6++) {
            if (bArr[i6] != bytes[i6]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: y */
    private boolean m12617y(byte[] bArr) {
        b bVar;
        b bVar2 = null;
        try {
            bVar = new b(bArr);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            ByteOrder m12586G = m12586G(bVar);
            this.f11311h = m12586G;
            bVar.m12625j(m12586G);
            boolean z5 = bVar.readShort() == 85;
            bVar.close();
            return z5;
        } catch (Exception unused2) {
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            throw th;
        }
    }

    /* renamed from: z */
    private static boolean m12618z(FileDescriptor fileDescriptor) {
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f11299w) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    /* renamed from: d */
    public String m12619d(String str) {
        String str2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c m12598f = m12598f(str);
        if (m12598f != null) {
            if (!f11293q0.contains(str)) {
                return m12598f.m12635j(this.f11311h);
            }
            if (str.equals("GPSTimeStamp")) {
                int i6 = m12598f.f11335a;
                if (i6 == 5 || i6 == 10) {
                    e[] eVarArr = (e[]) m12598f.m12636k(this.f11311h);
                    if (eVarArr != null && eVarArr.length == 3) {
                        e eVar = eVarArr[0];
                        e eVar2 = eVarArr[1];
                        e eVar3 = eVarArr[2];
                        return String.format("%02d:%02d:%02d", Integer.valueOf((int) (eVar.f11343a / eVar.f11344b)), Integer.valueOf((int) (eVar2.f11343a / eVar2.f11344b)), Integer.valueOf((int) (eVar3.f11343a / eVar3.f11344b)));
                    }
                    str2 = "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr);
                } else {
                    str2 = "GPS Timestamp format is not rational. format=" + m12598f.f11335a;
                }
                Log.w("ExifInterface", str2);
                return null;
            }
            try {
                return Double.toString(m12598f.m12633h(this.f11311h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* renamed from: e */
    public int m12620e(String str, int i6) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c m12598f = m12598f(str);
        if (m12598f == null) {
            return i6;
        }
        try {
            return m12598f.m12634i(this.f11311h);
        } catch (NumberFormatException unused) {
            return i6;
        }
    }
}
