package p082l3;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* renamed from: l3.b */
/* loaded from: classes.dex */
public class C2940b implements Closeable, Flushable {

    /* renamed from: n */
    private static final String[] f12893n = new String[128];

    /* renamed from: o */
    private static final String[] f12894o;

    /* renamed from: c */
    private final Writer f12895c;

    /* renamed from: f */
    private int[] f12896f = new int[32];

    /* renamed from: g */
    private int f12897g = 0;

    /* renamed from: h */
    private String f12898h;

    /* renamed from: i */
    private String f12899i;

    /* renamed from: j */
    private boolean f12900j;

    /* renamed from: k */
    private boolean f12901k;

    /* renamed from: l */
    private String f12902l;

    /* renamed from: m */
    private boolean f12903m;

    static {
        for (int i6 = 0; i6 <= 31; i6++) {
            f12893n[i6] = String.format("\\u%04x", Integer.valueOf(i6));
        }
        String[] strArr = f12893n;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f12894o = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C2940b(Writer writer) {
        m15087G(6);
        this.f12899i = ":";
        this.f12903m = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f12895c = writer;
    }

    /* renamed from: C */
    private void m15084C() {
        if (this.f12898h == null) {
            return;
        }
        this.f12895c.write("\n");
        int i6 = this.f12897g;
        for (int i7 = 1; i7 < i6; i7++) {
            this.f12895c.write(this.f12898h);
        }
    }

    /* renamed from: E */
    private C2940b m15085E(int i6, String str) {
        m15092f();
        m15087G(i6);
        this.f12895c.write(str);
        return this;
    }

    /* renamed from: F */
    private int m15086F() {
        int i6 = this.f12897g;
        if (i6 != 0) {
            return this.f12896f[i6 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: G */
    private void m15087G(int i6) {
        int i7 = this.f12897g;
        int[] iArr = this.f12896f;
        if (i7 == iArr.length) {
            int[] iArr2 = new int[i7 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i7);
            this.f12896f = iArr2;
        }
        int[] iArr3 = this.f12896f;
        int i8 = this.f12897g;
        this.f12897g = i8 + 1;
        iArr3[i8] = i6;
    }

    /* renamed from: H */
    private void m15088H(int i6) {
        this.f12896f[this.f12897g - 1] = i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m15089M(java.lang.String r9) {
        /*
            r8 = this;
            boolean r0 = r8.f12901k
            if (r0 == 0) goto L7
            java.lang.String[] r0 = p082l3.C2940b.f12894o
            goto L9
        L7:
            java.lang.String[] r0 = p082l3.C2940b.f12893n
        L9:
            java.io.Writer r1 = r8.f12895c
            java.lang.String r2 = "\""
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = 0
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.f12895c
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f12895c
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f12895c
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.f12895c
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p082l3.C2940b.m15089M(java.lang.String):void");
    }

    /* renamed from: S */
    private void m15090S() {
        if (this.f12902l != null) {
            m15091c();
            m15089M(this.f12902l);
            this.f12902l = null;
        }
    }

    /* renamed from: c */
    private void m15091c() {
        int m15086F = m15086F();
        if (m15086F == 5) {
            this.f12895c.write(44);
        } else if (m15086F != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m15084C();
        m15088H(4);
    }

    /* renamed from: f */
    private void m15092f() {
        int m15086F = m15086F();
        if (m15086F == 1) {
            m15088H(2);
        } else {
            if (m15086F != 2) {
                if (m15086F == 4) {
                    this.f12895c.append((CharSequence) this.f12899i);
                    m15088H(5);
                    return;
                }
                if (m15086F != 6) {
                    if (m15086F != 7) {
                        throw new IllegalStateException("Nesting problem.");
                    }
                    if (!this.f12900j) {
                        throw new IllegalStateException("JSON must have only one top-level value.");
                    }
                }
                m15088H(7);
                return;
            }
            this.f12895c.append(',');
        }
        m15084C();
    }

    /* renamed from: j */
    private C2940b m15093j(int i6, int i7, String str) {
        int m15086F = m15086F();
        if (m15086F != i7 && m15086F != i6) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f12902l != null) {
            throw new IllegalStateException("Dangling name: " + this.f12902l);
        }
        this.f12897g--;
        if (m15086F == i7) {
            m15084C();
        }
        this.f12895c.write(str);
        return this;
    }

    /* renamed from: D */
    public C2940b mo13521D() {
        if (this.f12902l != null) {
            if (!this.f12903m) {
                this.f12902l = null;
                return this;
            }
            m15090S();
        }
        m15092f();
        this.f12895c.write("null");
        return this;
    }

    /* renamed from: I */
    public final void m15094I(boolean z5) {
        this.f12901k = z5;
    }

    /* renamed from: J */
    public final void m15095J(String str) {
        String str2;
        if (str.length() == 0) {
            this.f12898h = null;
            str2 = ":";
        } else {
            this.f12898h = str;
            str2 = ": ";
        }
        this.f12899i = str2;
    }

    /* renamed from: K */
    public final void m15096K(boolean z5) {
        this.f12900j = z5;
    }

    /* renamed from: L */
    public final void m15097L(boolean z5) {
        this.f12903m = z5;
    }

    /* renamed from: N */
    public C2940b mo13522N(long j6) {
        m15090S();
        m15092f();
        this.f12895c.write(Long.toString(j6));
        return this;
    }

    /* renamed from: O */
    public C2940b mo13523O(Boolean bool) {
        if (bool == null) {
            return mo13521D();
        }
        m15090S();
        m15092f();
        this.f12895c.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* renamed from: P */
    public C2940b mo13524P(Number number) {
        if (number == null) {
            return mo13521D();
        }
        m15090S();
        String obj = number.toString();
        if (this.f12900j || !(obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN"))) {
            m15092f();
            this.f12895c.append((CharSequence) obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    /* renamed from: Q */
    public C2940b mo13525Q(String str) {
        if (str == null) {
            return mo13521D();
        }
        m15090S();
        m15092f();
        m15089M(str);
        return this;
    }

    /* renamed from: R */
    public C2940b mo13526R(boolean z5) {
        m15090S();
        m15092f();
        this.f12895c.write(z5 ? "true" : "false");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12895c.close();
        int i6 = this.f12897g;
        if (i6 > 1 || (i6 == 1 && this.f12896f[i6 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f12897g = 0;
    }

    public void flush() {
        if (this.f12897g == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f12895c.flush();
    }

    /* renamed from: g */
    public C2940b mo13528g() {
        m15090S();
        return m15085E(1, "[");
    }

    /* renamed from: h */
    public C2940b mo13529h() {
        m15090S();
        return m15085E(3, "{");
    }

    /* renamed from: l */
    public C2940b mo13530l() {
        return m15093j(1, 2, "]");
    }

    /* renamed from: p */
    public C2940b mo13531p() {
        return m15093j(3, 5, "}");
    }

    /* renamed from: q */
    public final boolean m15098q() {
        return this.f12903m;
    }

    /* renamed from: s */
    public final boolean m15099s() {
        return this.f12901k;
    }

    /* renamed from: u */
    public boolean m15100u() {
        return this.f12900j;
    }

    /* renamed from: y */
    public C2940b mo13532y(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f12902l != null) {
            throw new IllegalStateException();
        }
        if (this.f12897g == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f12902l = str;
        return this;
    }
}
