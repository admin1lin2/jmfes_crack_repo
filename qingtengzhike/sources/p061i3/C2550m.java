package p061i3;

import com.google.gson.AbstractC1931p;
import com.google.gson.C1906d;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import p061i3.C2546i;
import p075k3.C2621a;
import p082l3.C2939a;
import p082l3.C2940b;

/* renamed from: i3.m */
/* loaded from: classes.dex */
final class C2550m<T> extends AbstractC1931p<T> {

    /* renamed from: a */
    private final C1906d f12051a;

    /* renamed from: b */
    private final AbstractC1931p<T> f12052b;

    /* renamed from: c */
    private final Type f12053c;

    C2550m(C1906d c1906d, AbstractC1931p<T> abstractC1931p, Type type) {
        this.f12051a = c1906d;
        this.f12052b = abstractC1931p;
        this.f12053c = type;
    }

    /* renamed from: e */
    private Type m13550e(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }

    @Override // com.google.gson.AbstractC1931p
    /* renamed from: b */
    public T mo11028b(C2939a c2939a) {
        return this.f12052b.mo11028b(c2939a);
    }

    @Override // com.google.gson.AbstractC1931p
    /* renamed from: d */
    public void mo11029d(C2940b c2940b, T t5) {
        AbstractC1931p<T> abstractC1931p = this.f12052b;
        Type m13550e = m13550e(this.f12053c, t5);
        if (m13550e != this.f12053c) {
            abstractC1931p = this.f12051a.m11017l(C2621a.m13919b(m13550e));
            if (abstractC1931p instanceof C2546i.b) {
                AbstractC1931p<T> abstractC1931p2 = this.f12052b;
                if (!(abstractC1931p2 instanceof C2546i.b)) {
                    abstractC1931p = abstractC1931p2;
                }
            }
        }
        abstractC1931p.mo11029d(c2940b, t5);
    }
}
