package p061i3;

import com.google.gson.AbstractC1911i;
import com.google.gson.C1908f;
import com.google.gson.C1925j;
import com.google.gson.C1926k;
import com.google.gson.C1928m;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import p082l3.C2940b;

/* renamed from: i3.f */
/* loaded from: classes.dex */
public final class C2543f extends C2940b {

    /* renamed from: s */
    private static final Writer f12009s = new a();

    /* renamed from: t */
    private static final C1928m f12010t = new C1928m("closed");

    /* renamed from: p */
    private final List<AbstractC1911i> f12011p;

    /* renamed from: q */
    private String f12012q;

    /* renamed from: r */
    private AbstractC1911i f12013r;

    /* renamed from: i3.f$a */
    static class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i6, int i7) {
            throw new AssertionError();
        }
    }

    public C2543f() {
        super(f12009s);
        this.f12011p = new ArrayList();
        this.f12013r = C1925j.f9154c;
    }

    /* renamed from: U */
    private AbstractC1911i m13519U() {
        return this.f12011p.get(r0.size() - 1);
    }

    /* renamed from: V */
    private void m13520V(AbstractC1911i abstractC1911i) {
        if (this.f12012q != null) {
            if (!abstractC1911i.m11054j() || m15098q()) {
                ((C1926k) m13519U()).m11116m(this.f12012q, abstractC1911i);
            }
            this.f12012q = null;
            return;
        }
        if (this.f12011p.isEmpty()) {
            this.f12013r = abstractC1911i;
            return;
        }
        AbstractC1911i m13519U = m13519U();
        if (!(m13519U instanceof C1908f)) {
            throw new IllegalStateException();
        }
        ((C1908f) m13519U).m11047m(abstractC1911i);
    }

    @Override // p082l3.C2940b
    /* renamed from: D */
    public C2940b mo13521D() {
        m13520V(C1925j.f9154c);
        return this;
    }

    @Override // p082l3.C2940b
    /* renamed from: N */
    public C2940b mo13522N(long j6) {
        m13520V(new C1928m(Long.valueOf(j6)));
        return this;
    }

    @Override // p082l3.C2940b
    /* renamed from: O */
    public C2940b mo13523O(Boolean bool) {
        if (bool == null) {
            return mo13521D();
        }
        m13520V(new C1928m(bool));
        return this;
    }

    @Override // p082l3.C2940b
    /* renamed from: P */
    public C2940b mo13524P(Number number) {
        if (number == null) {
            return mo13521D();
        }
        if (!m15100u()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m13520V(new C1928m(number));
        return this;
    }

    @Override // p082l3.C2940b
    /* renamed from: Q */
    public C2940b mo13525Q(String str) {
        if (str == null) {
            return mo13521D();
        }
        m13520V(new C1928m(str));
        return this;
    }

    @Override // p082l3.C2940b
    /* renamed from: R */
    public C2940b mo13526R(boolean z5) {
        m13520V(new C1928m(Boolean.valueOf(z5)));
        return this;
    }

    /* renamed from: T */
    public AbstractC1911i m13527T() {
        if (this.f12011p.isEmpty()) {
            return this.f12013r;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f12011p);
    }

    @Override // p082l3.C2940b, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f12011p.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f12011p.add(f12010t);
    }

    @Override // p082l3.C2940b, java.io.Flushable
    public void flush() {
    }

    @Override // p082l3.C2940b
    /* renamed from: g */
    public C2940b mo13528g() {
        C1908f c1908f = new C1908f();
        m13520V(c1908f);
        this.f12011p.add(c1908f);
        return this;
    }

    @Override // p082l3.C2940b
    /* renamed from: h */
    public C2940b mo13529h() {
        C1926k c1926k = new C1926k();
        m13520V(c1926k);
        this.f12011p.add(c1926k);
        return this;
    }

    @Override // p082l3.C2940b
    /* renamed from: l */
    public C2940b mo13530l() {
        if (this.f12011p.isEmpty() || this.f12012q != null) {
            throw new IllegalStateException();
        }
        if (!(m13519U() instanceof C1908f)) {
            throw new IllegalStateException();
        }
        this.f12011p.remove(r0.size() - 1);
        return this;
    }

    @Override // p082l3.C2940b
    /* renamed from: p */
    public C2940b mo13531p() {
        if (this.f12011p.isEmpty() || this.f12012q != null) {
            throw new IllegalStateException();
        }
        if (!(m13519U() instanceof C1926k)) {
            throw new IllegalStateException();
        }
        this.f12011p.remove(r0.size() - 1);
        return this;
    }

    @Override // p082l3.C2940b
    /* renamed from: y */
    public C2940b mo13532y(String str) {
        if (this.f12011p.isEmpty() || this.f12012q != null) {
            throw new IllegalStateException();
        }
        if (!(m13519U() instanceof C1926k)) {
            throw new IllegalStateException();
        }
        this.f12012q = str;
        return this;
    }
}
