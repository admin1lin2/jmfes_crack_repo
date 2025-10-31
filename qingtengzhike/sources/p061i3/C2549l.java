package p061i3;

import com.google.gson.AbstractC1911i;
import com.google.gson.AbstractC1931p;
import com.google.gson.C1906d;
import com.google.gson.InterfaceC1909g;
import com.google.gson.InterfaceC1910h;
import com.google.gson.InterfaceC1929n;
import com.google.gson.InterfaceC1930o;
import com.google.gson.InterfaceC1932q;
import com.google.gson.internal.C1923g;
import p075k3.C2621a;
import p082l3.C2939a;
import p082l3.C2940b;

/* renamed from: i3.l */
/* loaded from: classes.dex */
public final class C2549l<T> extends AbstractC1931p<T> {

    /* renamed from: a */
    private final InterfaceC1930o<T> f12043a;

    /* renamed from: b */
    private final InterfaceC1910h<T> f12044b;

    /* renamed from: c */
    final C1906d f12045c;

    /* renamed from: d */
    private final C2621a<T> f12046d;

    /* renamed from: e */
    private final InterfaceC1932q f12047e;

    /* renamed from: f */
    private final C2549l<T>.b f12048f = new b();

    /* renamed from: g */
    private AbstractC1931p<T> f12049g;

    /* renamed from: i3.l$b */
    private final class b implements InterfaceC1929n, InterfaceC1909g {
        private b() {
        }
    }

    public C2549l(InterfaceC1930o<T> interfaceC1930o, InterfaceC1910h<T> interfaceC1910h, C1906d c1906d, C2621a<T> c2621a, InterfaceC1932q interfaceC1932q) {
        this.f12043a = interfaceC1930o;
        this.f12044b = interfaceC1910h;
        this.f12045c = c1906d;
        this.f12046d = c2621a;
        this.f12047e = interfaceC1932q;
    }

    /* renamed from: e */
    private AbstractC1931p<T> m13549e() {
        AbstractC1931p<T> abstractC1931p = this.f12049g;
        if (abstractC1931p != null) {
            return abstractC1931p;
        }
        AbstractC1931p<T> m11018m = this.f12045c.m11018m(this.f12047e, this.f12046d);
        this.f12049g = m11018m;
        return m11018m;
    }

    @Override // com.google.gson.AbstractC1931p
    /* renamed from: b */
    public T mo11028b(C2939a c2939a) {
        if (this.f12044b == null) {
            return m13549e().mo11028b(c2939a);
        }
        AbstractC1911i m11110a = C1923g.m11110a(c2939a);
        if (m11110a.m11054j()) {
            return null;
        }
        return this.f12044b.m11049a(m11110a, this.f12046d.m13922e(), this.f12048f);
    }

    @Override // com.google.gson.AbstractC1931p
    /* renamed from: d */
    public void mo11029d(C2940b c2940b, T t5) {
        InterfaceC1930o<T> interfaceC1930o = this.f12043a;
        if (interfaceC1930o == null) {
            m13549e().mo11029d(c2940b, t5);
        } else if (t5 == null) {
            c2940b.mo13521D();
        } else {
            C1923g.m11111b(interfaceC1930o.m11131a(t5, this.f12046d.m13922e(), this.f12048f), c2940b);
        }
    }
}
