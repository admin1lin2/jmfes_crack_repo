package p075k3;

import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.C1917a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: k3.a */
/* loaded from: classes.dex */
public class C2621a<T> {

    /* renamed from: a */
    final Class<? super T> f12319a;

    /* renamed from: b */
    final Type f12320b;

    /* renamed from: c */
    final int f12321c;

    protected C2621a() {
        Type m13920d = m13920d(getClass());
        this.f12320b = m13920d;
        this.f12319a = (Class<? super T>) C$Gson$Types.m11067k(m13920d);
        this.f12321c = m13920d.hashCode();
    }

    C2621a(Type type) {
        Type m11058b = C$Gson$Types.m11058b((Type) C1917a.m11089b(type));
        this.f12320b = m11058b;
        this.f12319a = (Class<? super T>) C$Gson$Types.m11067k(m11058b);
        this.f12321c = m11058b.hashCode();
    }

    /* renamed from: a */
    public static <T> C2621a<T> m13918a(Class<T> cls) {
        return new C2621a<>(cls);
    }

    /* renamed from: b */
    public static C2621a<?> m13919b(Type type) {
        return new C2621a<>(type);
    }

    /* renamed from: d */
    static Type m13920d(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        return C$Gson$Types.m11058b(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
    }

    /* renamed from: c */
    public final Class<? super T> m13921c() {
        return this.f12319a;
    }

    /* renamed from: e */
    public final Type m13922e() {
        return this.f12320b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2621a) && C$Gson$Types.m11062f(this.f12320b, ((C2621a) obj).f12320b);
    }

    public final int hashCode() {
        return this.f12321c;
    }

    public final String toString() {
        return C$Gson$Types.m11077u(this.f12320b);
    }
}
