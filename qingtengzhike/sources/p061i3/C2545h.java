package p061i3;

import com.google.gson.AbstractC1931p;
import com.google.gson.C1906d;
import com.google.gson.InterfaceC1932q;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.stream.JsonToken;
import java.util.ArrayList;
import p075k3.C2621a;
import p082l3.C2939a;
import p082l3.C2940b;

/* renamed from: i3.h */
/* loaded from: classes.dex */
public final class C2545h extends AbstractC1931p<Object> {

    /* renamed from: b */
    public static final InterfaceC1932q f12020b = new a();

    /* renamed from: a */
    private final C1906d f12021a;

    /* renamed from: i3.h$a */
    static class a implements InterfaceC1932q {
        a() {
        }

        @Override // com.google.gson.InterfaceC1932q
        /* renamed from: a */
        public <T> AbstractC1931p<T> mo11101a(C1906d c1906d, C2621a<T> c2621a) {
            if (c2621a.m13921c() == Object.class) {
                return new C2545h(c1906d);
            }
            return null;
        }
    }

    /* renamed from: i3.h$b */
    static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f12022a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f12022a = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12022a[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12022a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12022a[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12022a[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12022a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    C2545h(C1906d c1906d) {
        this.f12021a = c1906d;
    }

    @Override // com.google.gson.AbstractC1931p
    /* renamed from: b */
    public Object mo11028b(C2939a c2939a) {
        switch (b.f12022a[c2939a.mo13510O().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                c2939a.mo13512c();
                while (c2939a.mo13518u()) {
                    arrayList.add(mo11028b(c2939a));
                }
                c2939a.mo13515l();
                return arrayList;
            case 2:
                LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                c2939a.mo13514f();
                while (c2939a.mo13518u()) {
                    linkedTreeMap.put(c2939a.mo13507I(), mo11028b(c2939a));
                }
                c2939a.mo13516p();
                return linkedTreeMap;
            case 3:
                return c2939a.mo13509M();
            case 4:
                return Double.valueOf(c2939a.mo13504F());
            case 5:
                return Boolean.valueOf(c2939a.mo13503E());
            case 6:
                c2939a.mo13508K();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.AbstractC1931p
    /* renamed from: d */
    public void mo11029d(C2940b c2940b, Object obj) {
        if (obj == null) {
            c2940b.mo13521D();
            return;
        }
        AbstractC1931p m11016k = this.f12021a.m11016k(obj.getClass());
        if (!(m11016k instanceof C2545h)) {
            m11016k.mo11029d(c2940b, obj);
        } else {
            c2940b.mo13529h();
            c2940b.mo13531p();
        }
    }
}
