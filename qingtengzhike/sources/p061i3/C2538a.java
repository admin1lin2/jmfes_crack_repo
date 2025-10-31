package p061i3;

import com.google.gson.AbstractC1931p;
import com.google.gson.C1906d;
import com.google.gson.InterfaceC1932q;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.stream.JsonToken;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p075k3.C2621a;
import p082l3.C2939a;
import p082l3.C2940b;

/* renamed from: i3.a */
/* loaded from: classes.dex */
public final class C2538a<E> extends AbstractC1931p<Object> {

    /* renamed from: c */
    public static final InterfaceC1932q f11993c = new a();

    /* renamed from: a */
    private final Class<E> f11994a;

    /* renamed from: b */
    private final AbstractC1931p<E> f11995b;

    /* renamed from: i3.a$a */
    static class a implements InterfaceC1932q {
        a() {
        }

        @Override // com.google.gson.InterfaceC1932q
        /* renamed from: a */
        public <T> AbstractC1931p<T> mo11101a(C1906d c1906d, C2621a<T> c2621a) {
            Type m13922e = c2621a.m13922e();
            if (!(m13922e instanceof GenericArrayType) && (!(m13922e instanceof Class) || !((Class) m13922e).isArray())) {
                return null;
            }
            Type m11063g = C$Gson$Types.m11063g(m13922e);
            return new C2538a(c1906d, c1906d.m11017l(C2621a.m13919b(m11063g)), C$Gson$Types.m11067k(m11063g));
        }
    }

    public C2538a(C1906d c1906d, AbstractC1931p<E> abstractC1931p, Class<E> cls) {
        this.f11995b = new C2550m(c1906d, abstractC1931p, cls);
        this.f11994a = cls;
    }

    @Override // com.google.gson.AbstractC1931p
    /* renamed from: b */
    public Object mo11028b(C2939a c2939a) {
        if (c2939a.mo13510O() == JsonToken.NULL) {
            c2939a.mo13508K();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c2939a.mo13512c();
        while (c2939a.mo13518u()) {
            arrayList.add(this.f11995b.mo11028b(c2939a));
        }
        c2939a.mo13515l();
        int size = arrayList.size();
        Object newInstance = Array.newInstance((Class<?>) this.f11994a, size);
        for (int i6 = 0; i6 < size; i6++) {
            Array.set(newInstance, i6, arrayList.get(i6));
        }
        return newInstance;
    }

    @Override // com.google.gson.AbstractC1931p
    /* renamed from: d */
    public void mo11029d(C2940b c2940b, Object obj) {
        if (obj == null) {
            c2940b.mo13521D();
            return;
        }
        c2940b.mo13528g();
        int length = Array.getLength(obj);
        for (int i6 = 0; i6 < length; i6++) {
            this.f11995b.mo11029d(c2940b, Array.get(obj, i6));
        }
        c2940b.mo13530l();
    }
}
