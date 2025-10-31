package p028d5;

import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

/* renamed from: d5.g */
/* loaded from: classes.dex */
public final class C2396g {

    /* renamed from: c */
    public static final a f11606c = new a(null);

    /* renamed from: a */
    private int f11607a;

    /* renamed from: b */
    private final int[] f11608b = new int[10];

    /* renamed from: d5.g$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: a */
    public final int m13026a(int i6) {
        return this.f11608b[i6];
    }

    /* renamed from: b */
    public final int m13027b() {
        if ((this.f11607a & 2) != 0) {
            return this.f11608b[1];
        }
        return -1;
    }

    /* renamed from: c */
    public final int m13028c() {
        if ((this.f11607a & 128) != 0) {
            return this.f11608b[7];
        }
        return 65535;
    }

    /* renamed from: d */
    public final int m13029d() {
        if ((this.f11607a & 16) != 0) {
            return this.f11608b[4];
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: e */
    public final int m13030e(int i6) {
        return (this.f11607a & 32) != 0 ? this.f11608b[5] : i6;
    }

    /* renamed from: f */
    public final boolean m13031f(int i6) {
        return ((1 << i6) & this.f11607a) != 0;
    }

    /* renamed from: g */
    public final void m13032g(C2396g other) {
        C2706h.m14205f(other, "other");
        for (int i6 = 0; i6 < 10; i6++) {
            if (other.m13031f(i6)) {
                m13033h(i6, other.m13026a(i6));
            }
        }
    }

    /* renamed from: h */
    public final C2396g m13033h(int i6, int i7) {
        if (i6 >= 0) {
            int[] iArr = this.f11608b;
            if (i6 < iArr.length) {
                this.f11607a = (1 << i6) | this.f11607a;
                iArr[i6] = i7;
            }
        }
        return this;
    }

    /* renamed from: i */
    public final int m13034i() {
        return Integer.bitCount(this.f11607a);
    }
}
