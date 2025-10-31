package p038f1;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* renamed from: f1.d */
/* loaded from: classes.dex */
public class C2437d {

    /* renamed from: b */
    private ByteBuffer f11801b;

    /* renamed from: c */
    private C2436c f11802c;

    /* renamed from: a */
    private final byte[] f11800a = new byte[256];

    /* renamed from: d */
    private int f11803d = 0;

    /* renamed from: b */
    private boolean m13241b() {
        return this.f11802c.f11788b != 0;
    }

    /* renamed from: d */
    private int m13242d() {
        try {
            return this.f11801b.get() & 255;
        } catch (Exception unused) {
            this.f11802c.f11788b = 1;
            return 0;
        }
    }

    /* renamed from: e */
    private void m13243e() {
        this.f11802c.f11790d.f11776a = m13252n();
        this.f11802c.f11790d.f11777b = m13252n();
        this.f11802c.f11790d.f11778c = m13252n();
        this.f11802c.f11790d.f11779d = m13252n();
        int m13242d = m13242d();
        boolean z5 = (m13242d & 128) != 0;
        int pow = (int) Math.pow(2.0d, (m13242d & 7) + 1);
        C2435b c2435b = this.f11802c.f11790d;
        c2435b.f11780e = (m13242d & 64) != 0;
        if (z5) {
            c2435b.f11786k = m13245g(pow);
        } else {
            c2435b.f11786k = null;
        }
        this.f11802c.f11790d.f11785j = this.f11801b.position();
        m13255r();
        if (m13241b()) {
            return;
        }
        C2436c c2436c = this.f11802c;
        c2436c.f11789c++;
        c2436c.f11791e.add(c2436c.f11790d);
    }

    /* renamed from: f */
    private void m13244f() {
        int m13242d = m13242d();
        this.f11803d = m13242d;
        if (m13242d <= 0) {
            return;
        }
        int i6 = 0;
        int i7 = 0;
        while (true) {
            try {
                i7 = this.f11803d;
                if (i6 >= i7) {
                    return;
                }
                i7 -= i6;
                this.f11801b.get(this.f11800a, i6, i7);
                i6 += i7;
            } catch (Exception e6) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i6 + " count: " + i7 + " blockSize: " + this.f11803d, e6);
                }
                this.f11802c.f11788b = 1;
                return;
            }
        }
    }

    /* renamed from: g */
    private int[] m13245g(int i6) {
        byte[] bArr = new byte[i6 * 3];
        int[] iArr = null;
        try {
            this.f11801b.get(bArr);
            iArr = new int[256];
            int i7 = 0;
            int i8 = 0;
            while (i7 < i6) {
                int i9 = i8 + 1;
                int i10 = i9 + 1;
                int i11 = i10 + 1;
                int i12 = i7 + 1;
                iArr[i7] = ((bArr[i8] & 255) << 16) | (-16777216) | ((bArr[i9] & 255) << 8) | (bArr[i10] & 255);
                i8 = i11;
                i7 = i12;
            }
        } catch (BufferUnderflowException e6) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e6);
            }
            this.f11802c.f11788b = 1;
        }
        return iArr;
    }

    /* renamed from: h */
    private void m13246h() {
        m13247i(Integer.MAX_VALUE);
    }

    /* renamed from: i */
    private void m13247i(int i6) {
        boolean z5 = false;
        while (!z5 && !m13241b() && this.f11802c.f11789c <= i6) {
            int m13242d = m13242d();
            if (m13242d == 33) {
                int m13242d2 = m13242d();
                if (m13242d2 != 1) {
                    if (m13242d2 == 249) {
                        this.f11802c.f11790d = new C2435b();
                        m13248j();
                    } else if (m13242d2 != 254 && m13242d2 == 255) {
                        m13244f();
                        StringBuilder sb = new StringBuilder();
                        for (int i7 = 0; i7 < 11; i7++) {
                            sb.append((char) this.f11800a[i7]);
                        }
                        if (sb.toString().equals("NETSCAPE2.0")) {
                            m13251m();
                        }
                    }
                }
                m13254q();
            } else if (m13242d == 44) {
                C2436c c2436c = this.f11802c;
                if (c2436c.f11790d == null) {
                    c2436c.f11790d = new C2435b();
                }
                m13243e();
            } else if (m13242d != 59) {
                this.f11802c.f11788b = 1;
            } else {
                z5 = true;
            }
        }
    }

    /* renamed from: j */
    private void m13248j() {
        m13242d();
        int m13242d = m13242d();
        C2435b c2435b = this.f11802c.f11790d;
        int i6 = (m13242d & 28) >> 2;
        c2435b.f11782g = i6;
        if (i6 == 0) {
            c2435b.f11782g = 1;
        }
        c2435b.f11781f = (m13242d & 1) != 0;
        int m13252n = m13252n();
        if (m13252n < 2) {
            m13252n = 10;
        }
        C2435b c2435b2 = this.f11802c.f11790d;
        c2435b2.f11784i = m13252n * 10;
        c2435b2.f11783h = m13242d();
        m13242d();
    }

    /* renamed from: k */
    private void m13249k() {
        StringBuilder sb = new StringBuilder();
        for (int i6 = 0; i6 < 6; i6++) {
            sb.append((char) m13242d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f11802c.f11788b = 1;
            return;
        }
        m13250l();
        if (!this.f11802c.f11794h || m13241b()) {
            return;
        }
        C2436c c2436c = this.f11802c;
        c2436c.f11787a = m13245g(c2436c.f11795i);
        C2436c c2436c2 = this.f11802c;
        c2436c2.f11798l = c2436c2.f11787a[c2436c2.f11796j];
    }

    /* renamed from: l */
    private void m13250l() {
        this.f11802c.f11792f = m13252n();
        this.f11802c.f11793g = m13252n();
        int m13242d = m13242d();
        C2436c c2436c = this.f11802c;
        c2436c.f11794h = (m13242d & 128) != 0;
        c2436c.f11795i = (int) Math.pow(2.0d, (m13242d & 7) + 1);
        this.f11802c.f11796j = m13242d();
        this.f11802c.f11797k = m13242d();
    }

    /* renamed from: m */
    private void m13251m() {
        do {
            m13244f();
            byte[] bArr = this.f11800a;
            if (bArr[0] == 1) {
                this.f11802c.f11799m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f11803d <= 0) {
                return;
            }
        } while (!m13241b());
    }

    /* renamed from: n */
    private int m13252n() {
        return this.f11801b.getShort();
    }

    /* renamed from: o */
    private void m13253o() {
        this.f11801b = null;
        Arrays.fill(this.f11800a, (byte) 0);
        this.f11802c = new C2436c();
        this.f11803d = 0;
    }

    /* renamed from: q */
    private void m13254q() {
        int m13242d;
        do {
            m13242d = m13242d();
            this.f11801b.position(Math.min(this.f11801b.position() + m13242d, this.f11801b.limit()));
        } while (m13242d > 0);
    }

    /* renamed from: r */
    private void m13255r() {
        m13242d();
        m13254q();
    }

    /* renamed from: a */
    public void m13256a() {
        this.f11801b = null;
        this.f11802c = null;
    }

    /* renamed from: c */
    public C2436c m13257c() {
        if (this.f11801b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (m13241b()) {
            return this.f11802c;
        }
        m13249k();
        if (!m13241b()) {
            m13246h();
            C2436c c2436c = this.f11802c;
            if (c2436c.f11789c < 0) {
                c2436c.f11788b = 1;
            }
        }
        return this.f11802c;
    }

    /* renamed from: p */
    public C2437d m13258p(ByteBuffer byteBuffer) {
        m13253o();
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f11801b = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f11801b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
