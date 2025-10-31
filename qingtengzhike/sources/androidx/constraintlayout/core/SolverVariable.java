package androidx.constraintlayout.core;

import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes.dex */
public class SolverVariable implements Comparable<SolverVariable> {

    /* renamed from: v */
    private static int f1610v = 1;

    /* renamed from: c */
    public boolean f1611c;

    /* renamed from: f */
    private String f1612f;

    /* renamed from: j */
    public float f1616j;

    /* renamed from: n */
    Type f1620n;

    /* renamed from: g */
    public int f1613g = -1;

    /* renamed from: h */
    int f1614h = -1;

    /* renamed from: i */
    public int f1615i = 0;

    /* renamed from: k */
    public boolean f1617k = false;

    /* renamed from: l */
    float[] f1618l = new float[9];

    /* renamed from: m */
    float[] f1619m = new float[9];

    /* renamed from: o */
    C0370b[] f1621o = new C0370b[16];

    /* renamed from: p */
    int f1622p = 0;

    /* renamed from: q */
    public int f1623q = 0;

    /* renamed from: r */
    boolean f1624r = false;

    /* renamed from: s */
    int f1625s = -1;

    /* renamed from: t */
    float f1626t = 0.0f;

    /* renamed from: u */
    HashSet<C0370b> f1627u = null;

    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(Type type, String str) {
        this.f1620n = type;
    }

    /* renamed from: c */
    static void m1557c() {
        f1610v++;
    }

    /* renamed from: a */
    public final void m1558a(C0370b c0370b) {
        int i6 = 0;
        while (true) {
            int i7 = this.f1622p;
            if (i6 >= i7) {
                C0370b[] c0370bArr = this.f1621o;
                if (i7 >= c0370bArr.length) {
                    this.f1621o = (C0370b[]) Arrays.copyOf(c0370bArr, c0370bArr.length * 2);
                }
                C0370b[] c0370bArr2 = this.f1621o;
                int i8 = this.f1622p;
                c0370bArr2[i8] = c0370b;
                this.f1622p = i8 + 1;
                return;
            }
            if (this.f1621o[i6] == c0370b) {
                return;
            } else {
                i6++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(SolverVariable solverVariable) {
        return this.f1613g - solverVariable.f1613g;
    }

    /* renamed from: d */
    public final void m1560d(C0370b c0370b) {
        int i6 = this.f1622p;
        int i7 = 0;
        while (i7 < i6) {
            if (this.f1621o[i7] == c0370b) {
                while (i7 < i6 - 1) {
                    C0370b[] c0370bArr = this.f1621o;
                    int i8 = i7 + 1;
                    c0370bArr[i7] = c0370bArr[i8];
                    i7 = i8;
                }
                this.f1622p--;
                return;
            }
            i7++;
        }
    }

    /* renamed from: e */
    public void m1561e() {
        this.f1612f = null;
        this.f1620n = Type.UNKNOWN;
        this.f1615i = 0;
        this.f1613g = -1;
        this.f1614h = -1;
        this.f1616j = 0.0f;
        this.f1617k = false;
        this.f1624r = false;
        this.f1625s = -1;
        this.f1626t = 0.0f;
        int i6 = this.f1622p;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f1621o[i7] = null;
        }
        this.f1622p = 0;
        this.f1623q = 0;
        this.f1611c = false;
        Arrays.fill(this.f1619m, 0.0f);
    }

    /* renamed from: f */
    public void m1562f(C0372d c0372d, float f6) {
        this.f1616j = f6;
        this.f1617k = true;
        this.f1624r = false;
        this.f1625s = -1;
        this.f1626t = 0.0f;
        int i6 = this.f1622p;
        this.f1614h = -1;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f1621o[i7].m1578A(c0372d, this, false);
        }
        this.f1622p = 0;
    }

    /* renamed from: g */
    public void m1563g(Type type, String str) {
        this.f1620n = type;
    }

    /* renamed from: h */
    public final void m1564h(C0372d c0372d, C0370b c0370b) {
        int i6 = this.f1622p;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f1621o[i7].mo1579B(c0372d, c0370b, false);
        }
        this.f1622p = 0;
    }

    public String toString() {
        StringBuilder sb;
        if (this.f1612f != null) {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f1612f);
        } else {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f1613g);
        }
        return sb.toString();
    }
}
