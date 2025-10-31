package p063i5;

import kotlin.collections.C2657h;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

/* renamed from: i5.s */
/* loaded from: classes.dex */
public final class C2573s {

    /* renamed from: h */
    public static final a f12178h = new a(null);

    /* renamed from: a */
    public final byte[] f12179a;

    /* renamed from: b */
    public int f12180b;

    /* renamed from: c */
    public int f12181c;

    /* renamed from: d */
    public boolean f12182d;

    /* renamed from: e */
    public boolean f12183e;

    /* renamed from: f */
    public C2573s f12184f;

    /* renamed from: g */
    public C2573s f12185g;

    /* renamed from: i5.s$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }
    }

    public C2573s() {
        this.f12179a = new byte[8192];
        this.f12183e = true;
        this.f12182d = false;
    }

    public C2573s(byte[] data, int i6, int i7, boolean z5, boolean z6) {
        C2706h.m14205f(data, "data");
        this.f12179a = data;
        this.f12180b = i6;
        this.f12181c = i7;
        this.f12182d = z5;
        this.f12183e = z6;
    }

    /* renamed from: a */
    public final void m13750a() {
        C2573s c2573s = this.f12185g;
        int i6 = 0;
        if (!(c2573s != this)) {
            throw new IllegalStateException("cannot compact".toString());
        }
        C2706h.m14202c(c2573s);
        if (c2573s.f12183e) {
            int i7 = this.f12181c - this.f12180b;
            C2573s c2573s2 = this.f12185g;
            C2706h.m14202c(c2573s2);
            int i8 = 8192 - c2573s2.f12181c;
            C2573s c2573s3 = this.f12185g;
            C2706h.m14202c(c2573s3);
            if (!c2573s3.f12182d) {
                C2573s c2573s4 = this.f12185g;
                C2706h.m14202c(c2573s4);
                i6 = c2573s4.f12180b;
            }
            if (i7 > i8 + i6) {
                return;
            }
            C2573s c2573s5 = this.f12185g;
            C2706h.m14202c(c2573s5);
            m13755f(c2573s5, i7);
            m13751b();
            C2574t.m13757b(this);
        }
    }

    /* renamed from: b */
    public final C2573s m13751b() {
        C2573s c2573s = this.f12184f;
        if (c2573s == this) {
            c2573s = null;
        }
        C2573s c2573s2 = this.f12185g;
        C2706h.m14202c(c2573s2);
        c2573s2.f12184f = this.f12184f;
        C2573s c2573s3 = this.f12184f;
        C2706h.m14202c(c2573s3);
        c2573s3.f12185g = this.f12185g;
        this.f12184f = null;
        this.f12185g = null;
        return c2573s;
    }

    /* renamed from: c */
    public final C2573s m13752c(C2573s segment) {
        C2706h.m14205f(segment, "segment");
        segment.f12185g = this;
        segment.f12184f = this.f12184f;
        C2573s c2573s = this.f12184f;
        C2706h.m14202c(c2573s);
        c2573s.f12185g = segment;
        this.f12184f = segment;
        return segment;
    }

    /* renamed from: d */
    public final C2573s m13753d() {
        this.f12182d = true;
        return new C2573s(this.f12179a, this.f12180b, this.f12181c, true, false);
    }

    /* renamed from: e */
    public final C2573s m13754e(int i6) {
        C2573s m13758c;
        if (!(i6 > 0 && i6 <= this.f12181c - this.f12180b)) {
            throw new IllegalArgumentException("byteCount out of range".toString());
        }
        if (i6 >= 1024) {
            m13758c = m13753d();
        } else {
            m13758c = C2574t.m13758c();
            byte[] bArr = this.f12179a;
            byte[] bArr2 = m13758c.f12179a;
            int i7 = this.f12180b;
            C2657h.m14029f(bArr, bArr2, 0, i7, i7 + i6, 2, null);
        }
        m13758c.f12181c = m13758c.f12180b + i6;
        this.f12180b += i6;
        C2573s c2573s = this.f12185g;
        C2706h.m14202c(c2573s);
        c2573s.m13752c(m13758c);
        return m13758c;
    }

    /* renamed from: f */
    public final void m13755f(C2573s sink, int i6) {
        C2706h.m14205f(sink, "sink");
        if (!sink.f12183e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i7 = sink.f12181c;
        if (i7 + i6 > 8192) {
            if (sink.f12182d) {
                throw new IllegalArgumentException();
            }
            int i8 = sink.f12180b;
            if ((i7 + i6) - i8 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.f12179a;
            C2657h.m14029f(bArr, bArr, 0, i8, i7, 2, null);
            sink.f12181c -= sink.f12180b;
            sink.f12180b = 0;
        }
        byte[] bArr2 = this.f12179a;
        byte[] bArr3 = sink.f12179a;
        int i9 = sink.f12181c;
        int i10 = this.f12180b;
        C2657h.m14027d(bArr2, bArr3, i9, i10, i10 + i6);
        sink.f12181c += i6;
        this.f12180b += i6;
    }
}
