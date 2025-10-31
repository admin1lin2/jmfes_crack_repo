package androidx.navigation;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2732b;
import kotlin.text.C2749s;

/* renamed from: androidx.navigation.n */
/* loaded from: classes.dex */
public abstract class AbstractC1069n<T> {

    /* renamed from: c */
    public static final l f4683c = new l(null);

    /* renamed from: d */
    public static final AbstractC1069n<Integer> f4684d = new f();

    /* renamed from: e */
    public static final AbstractC1069n<Integer> f4685e = new i();

    /* renamed from: f */
    public static final AbstractC1069n<int[]> f4686f = new e();

    /* renamed from: g */
    public static final AbstractC1069n<Long> f4687g = new h();

    /* renamed from: h */
    public static final AbstractC1069n<long[]> f4688h = new g();

    /* renamed from: i */
    public static final AbstractC1069n<Float> f4689i = new d();

    /* renamed from: j */
    public static final AbstractC1069n<float[]> f4690j = new c();

    /* renamed from: k */
    public static final AbstractC1069n<Boolean> f4691k = new b();

    /* renamed from: l */
    public static final AbstractC1069n<boolean[]> f4692l = new a();

    /* renamed from: m */
    public static final AbstractC1069n<String> f4693m = new k();

    /* renamed from: n */
    public static final AbstractC1069n<String[]> f4694n = new j();

    /* renamed from: a */
    private final boolean f4695a;

    /* renamed from: b */
    private final String f4696b = "nav_type";

    /* renamed from: androidx.navigation.n$a */
    public static final class a extends AbstractC1069n<boolean[]> {
        a() {
            super(true);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            return "boolean[]";
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public boolean[] mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            return (boolean[]) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public boolean[] mo5726h(String value) {
            C2706h.m14205f(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo5689f(Bundle bundle, String key, boolean[] zArr) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            bundle.putBooleanArray(key, zArr);
        }
    }

    /* renamed from: androidx.navigation.n$b */
    public static final class b extends AbstractC1069n<Boolean> {
        b() {
            super(false);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            return "boolean";
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: f */
        public /* bridge */ /* synthetic */ void mo5689f(Bundle bundle, String str, Boolean bool) {
            m5695i(bundle, str, bool.booleanValue());
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Boolean mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            return (Boolean) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean mo5726h(String value) {
            boolean z5;
            C2706h.m14205f(value, "value");
            if (C2706h.m14200a(value, "true")) {
                z5 = true;
            } else {
                if (!C2706h.m14200a(value, "false")) {
                    throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                }
                z5 = false;
            }
            return Boolean.valueOf(z5);
        }

        /* renamed from: i */
        public void m5695i(Bundle bundle, String key, boolean z5) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            bundle.putBoolean(key, z5);
        }
    }

    /* renamed from: androidx.navigation.n$c */
    public static final class c extends AbstractC1069n<float[]> {
        c() {
            super(true);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            return "float[]";
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public float[] mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            return (float[]) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public float[] mo5726h(String value) {
            C2706h.m14205f(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo5689f(Bundle bundle, String key, float[] fArr) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            bundle.putFloatArray(key, fArr);
        }
    }

    /* renamed from: androidx.navigation.n$d */
    public static final class d extends AbstractC1069n<Float> {
        d() {
            super(false);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            return "float";
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: f */
        public /* bridge */ /* synthetic */ void mo5689f(Bundle bundle, String str, Float f6) {
            m5701i(bundle, str, f6.floatValue());
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Float mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            Object obj = bundle.get(key);
            if (obj != null) {
                return Float.valueOf(((Float) obj).floatValue());
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Float mo5726h(String value) {
            C2706h.m14205f(value, "value");
            return Float.valueOf(Float.parseFloat(value));
        }

        /* renamed from: i */
        public void m5701i(Bundle bundle, String key, float f6) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            bundle.putFloat(key, f6);
        }
    }

    /* renamed from: androidx.navigation.n$e */
    public static final class e extends AbstractC1069n<int[]> {
        e() {
            super(true);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            return "integer[]";
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public int[] mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            return (int[]) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public int[] mo5726h(String value) {
            C2706h.m14205f(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo5689f(Bundle bundle, String key, int[] iArr) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            bundle.putIntArray(key, iArr);
        }
    }

    /* renamed from: androidx.navigation.n$f */
    public static final class f extends AbstractC1069n<Integer> {
        f() {
            super(false);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            return "integer";
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: f */
        public /* bridge */ /* synthetic */ void mo5689f(Bundle bundle, String str, Integer num) {
            m5707i(bundle, str, num.intValue());
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Integer mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            Object obj = bundle.get(key);
            if (obj != null) {
                return Integer.valueOf(((Integer) obj).intValue());
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Integer mo5726h(String value) {
            int parseInt;
            int m14368a;
            C2706h.m14205f(value, "value");
            if (C2749s.m14431C(value, "0x", false, 2, null)) {
                String substring = value.substring(2);
                C2706h.m14204e(substring, "this as java.lang.String).substring(startIndex)");
                m14368a = C2732b.m14368a(16);
                parseInt = Integer.parseInt(substring, m14368a);
            } else {
                parseInt = Integer.parseInt(value);
            }
            return Integer.valueOf(parseInt);
        }

        /* renamed from: i */
        public void m5707i(Bundle bundle, String key, int i6) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            bundle.putInt(key, i6);
        }
    }

    /* renamed from: androidx.navigation.n$g */
    public static final class g extends AbstractC1069n<long[]> {
        g() {
            super(true);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            return "long[]";
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public long[] mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            return (long[]) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public long[] mo5726h(String value) {
            C2706h.m14205f(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo5689f(Bundle bundle, String key, long[] jArr) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            bundle.putLongArray(key, jArr);
        }
    }

    /* renamed from: androidx.navigation.n$h */
    public static final class h extends AbstractC1069n<Long> {
        h() {
            super(false);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            return "long";
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: f */
        public /* bridge */ /* synthetic */ void mo5689f(Bundle bundle, String str, Long l6) {
            m5713i(bundle, str, l6.longValue());
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Long mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            Object obj = bundle.get(key);
            if (obj != null) {
                return Long.valueOf(((Long) obj).longValue());
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Long mo5726h(String value) {
            String str;
            long parseLong;
            int m14368a;
            C2706h.m14205f(value, "value");
            if (C2749s.m14435p(value, "L", false, 2, null)) {
                str = value.substring(0, value.length() - 1);
                C2706h.m14204e(str, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                str = value;
            }
            if (C2749s.m14431C(value, "0x", false, 2, null)) {
                String substring = str.substring(2);
                C2706h.m14204e(substring, "this as java.lang.String).substring(startIndex)");
                m14368a = C2732b.m14368a(16);
                parseLong = Long.parseLong(substring, m14368a);
            } else {
                parseLong = Long.parseLong(str);
            }
            return Long.valueOf(parseLong);
        }

        /* renamed from: i */
        public void m5713i(Bundle bundle, String key, long j6) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            bundle.putLong(key, j6);
        }
    }

    /* renamed from: androidx.navigation.n$i */
    public static final class i extends AbstractC1069n<Integer> {
        i() {
            super(false);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            return "reference";
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: f */
        public /* bridge */ /* synthetic */ void mo5689f(Bundle bundle, String str, Integer num) {
            m5716i(bundle, str, num.intValue());
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Integer mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            Object obj = bundle.get(key);
            if (obj != null) {
                return Integer.valueOf(((Integer) obj).intValue());
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Integer mo5726h(String value) {
            int parseInt;
            int m14368a;
            C2706h.m14205f(value, "value");
            if (C2749s.m14431C(value, "0x", false, 2, null)) {
                String substring = value.substring(2);
                C2706h.m14204e(substring, "this as java.lang.String).substring(startIndex)");
                m14368a = C2732b.m14368a(16);
                parseInt = Integer.parseInt(substring, m14368a);
            } else {
                parseInt = Integer.parseInt(value);
            }
            return Integer.valueOf(parseInt);
        }

        /* renamed from: i */
        public void m5716i(Bundle bundle, String key, int i6) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            bundle.putInt(key, i6);
        }
    }

    /* renamed from: androidx.navigation.n$j */
    public static final class j extends AbstractC1069n<String[]> {
        j() {
            super(true);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            return "string[]";
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public String[] mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            return (String[]) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public String[] mo5726h(String value) {
            C2706h.m14205f(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo5689f(Bundle bundle, String key, String[] strArr) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            bundle.putStringArray(key, strArr);
        }
    }

    /* renamed from: androidx.navigation.n$k */
    public static final class k extends AbstractC1069n<String> {
        k() {
            super(true);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            return "string";
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public String mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            return (String) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public String mo5726h(String value) {
            C2706h.m14205f(value, "value");
            return value;
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo5689f(Bundle bundle, String key, String str) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            bundle.putString(key, str);
        }
    }

    /* renamed from: androidx.navigation.n$l */
    public static final class l {
        private l() {
        }

        public /* synthetic */ l(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public AbstractC1069n<?> m5723a(String str, String str2) {
            String str3;
            AbstractC1069n<Integer> abstractC1069n = AbstractC1069n.f4684d;
            if (C2706h.m14200a(abstractC1069n.mo5685b(), str)) {
                return abstractC1069n;
            }
            AbstractC1069n abstractC1069n2 = AbstractC1069n.f4686f;
            if (C2706h.m14200a(abstractC1069n2.mo5685b(), str)) {
                return abstractC1069n2;
            }
            AbstractC1069n<Long> abstractC1069n3 = AbstractC1069n.f4687g;
            if (C2706h.m14200a(abstractC1069n3.mo5685b(), str)) {
                return abstractC1069n3;
            }
            AbstractC1069n abstractC1069n4 = AbstractC1069n.f4688h;
            if (C2706h.m14200a(abstractC1069n4.mo5685b(), str)) {
                return abstractC1069n4;
            }
            AbstractC1069n<Boolean> abstractC1069n5 = AbstractC1069n.f4691k;
            if (C2706h.m14200a(abstractC1069n5.mo5685b(), str)) {
                return abstractC1069n5;
            }
            AbstractC1069n abstractC1069n6 = AbstractC1069n.f4692l;
            if (C2706h.m14200a(abstractC1069n6.mo5685b(), str)) {
                return abstractC1069n6;
            }
            AbstractC1069n<String> abstractC1069n7 = AbstractC1069n.f4693m;
            if (C2706h.m14200a(abstractC1069n7.mo5685b(), str)) {
                return abstractC1069n7;
            }
            AbstractC1069n abstractC1069n8 = AbstractC1069n.f4694n;
            if (C2706h.m14200a(abstractC1069n8.mo5685b(), str)) {
                return abstractC1069n8;
            }
            AbstractC1069n<Float> abstractC1069n9 = AbstractC1069n.f4689i;
            if (C2706h.m14200a(abstractC1069n9.mo5685b(), str)) {
                return abstractC1069n9;
            }
            AbstractC1069n abstractC1069n10 = AbstractC1069n.f4690j;
            if (C2706h.m14200a(abstractC1069n10.mo5685b(), str)) {
                return abstractC1069n10;
            }
            AbstractC1069n<Integer> abstractC1069n11 = AbstractC1069n.f4685e;
            if (C2706h.m14200a(abstractC1069n11.mo5685b(), str)) {
                return abstractC1069n11;
            }
            if (str == null || str.length() == 0) {
                return abstractC1069n7;
            }
            try {
                if (!C2749s.m14431C(str, ".", false, 2, null) || str2 == null) {
                    str3 = str;
                } else {
                    str3 = str2 + str;
                }
                if (C2749s.m14435p(str, "[]", false, 2, null)) {
                    str3 = str3.substring(0, str3.length() - 2);
                    C2706h.m14204e(str3, "this as java.lang.String…ing(startIndex, endIndex)");
                    Class<?> cls = Class.forName(str3);
                    if (Parcelable.class.isAssignableFrom(cls)) {
                        return new n(cls);
                    }
                    if (Serializable.class.isAssignableFrom(cls)) {
                        return new p(cls);
                    }
                } else {
                    Class<?> cls2 = Class.forName(str3);
                    if (Parcelable.class.isAssignableFrom(cls2)) {
                        return new o(cls2);
                    }
                    if (Enum.class.isAssignableFrom(cls2)) {
                        return new m(cls2);
                    }
                    if (Serializable.class.isAssignableFrom(cls2)) {
                        return new q(cls2);
                    }
                }
                throw new IllegalArgumentException(str3 + " is not Serializable or Parcelable.");
            } catch (ClassNotFoundException e6) {
                throw new RuntimeException(e6);
            }
        }

        /* renamed from: b */
        public final AbstractC1069n<Object> m5724b(String value) {
            C2706h.m14205f(value, "value");
            try {
                try {
                    try {
                        try {
                            AbstractC1069n<Integer> abstractC1069n = AbstractC1069n.f4684d;
                            abstractC1069n.mo5726h(value);
                            return abstractC1069n;
                        } catch (IllegalArgumentException unused) {
                            AbstractC1069n<Boolean> abstractC1069n2 = AbstractC1069n.f4691k;
                            abstractC1069n2.mo5726h(value);
                            return abstractC1069n2;
                        }
                    } catch (IllegalArgumentException unused2) {
                        return AbstractC1069n.f4693m;
                    }
                } catch (IllegalArgumentException unused3) {
                    AbstractC1069n<Long> abstractC1069n3 = AbstractC1069n.f4687g;
                    abstractC1069n3.mo5726h(value);
                    return abstractC1069n3;
                }
            } catch (IllegalArgumentException unused4) {
                AbstractC1069n<Float> abstractC1069n4 = AbstractC1069n.f4689i;
                abstractC1069n4.mo5726h(value);
                return abstractC1069n4;
            }
        }

        /* renamed from: c */
        public final AbstractC1069n<Object> m5725c(Object obj) {
            AbstractC1069n<Object> qVar;
            if (obj instanceof Integer) {
                return AbstractC1069n.f4684d;
            }
            if (obj instanceof int[]) {
                return AbstractC1069n.f4686f;
            }
            if (obj instanceof Long) {
                return AbstractC1069n.f4687g;
            }
            if (obj instanceof long[]) {
                return AbstractC1069n.f4688h;
            }
            if (obj instanceof Float) {
                return AbstractC1069n.f4689i;
            }
            if (obj instanceof float[]) {
                return AbstractC1069n.f4690j;
            }
            if (obj instanceof Boolean) {
                return AbstractC1069n.f4691k;
            }
            if (obj instanceof boolean[]) {
                return AbstractC1069n.f4692l;
            }
            if ((obj instanceof String) || obj == null) {
                return AbstractC1069n.f4693m;
            }
            if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                return AbstractC1069n.f4694n;
            }
            if (obj.getClass().isArray()) {
                Class<?> componentType = obj.getClass().getComponentType();
                C2706h.m14202c(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Class<?> componentType2 = obj.getClass().getComponentType();
                    if (componentType2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                    }
                    qVar = new n<>(componentType2);
                    return qVar;
                }
            }
            if (obj.getClass().isArray()) {
                Class<?> componentType3 = obj.getClass().getComponentType();
                C2706h.m14202c(componentType3);
                if (Serializable.class.isAssignableFrom(componentType3)) {
                    Class<?> componentType4 = obj.getClass().getComponentType();
                    if (componentType4 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                    }
                    qVar = new p<>(componentType4);
                    return qVar;
                }
            }
            if (obj instanceof Parcelable) {
                qVar = new o<>(obj.getClass());
            } else if (obj instanceof Enum) {
                qVar = new m<>(obj.getClass());
            } else {
                if (!(obj instanceof Serializable)) {
                    throw new IllegalArgumentException("Object of type " + obj.getClass().getName() + " is not supported for navigation arguments.");
                }
                qVar = new q<>(obj.getClass());
            }
            return qVar;
        }
    }

    /* renamed from: androidx.navigation.n$m */
    public static final class m<D extends Enum<?>> extends q<D> {

        /* renamed from: p */
        private final Class<D> f4697p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Class<D> type) {
            super(false, type);
            C2706h.m14205f(type, "type");
            if (type.isEnum()) {
                this.f4697p = type;
                return;
            }
            throw new IllegalArgumentException((type + " is not an Enum type.").toString());
        }

        @Override // androidx.navigation.AbstractC1069n.q, androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            String name = this.f4697p.getName();
            C2706h.m14204e(name, "type.name");
            return name;
        }

        @Override // androidx.navigation.AbstractC1069n.q
        /* renamed from: j, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public D mo5726h(String value) {
            D d6;
            boolean m14436q;
            C2706h.m14205f(value, "value");
            D[] enumConstants = this.f4697p.getEnumConstants();
            C2706h.m14204e(enumConstants, "type.enumConstants");
            int length = enumConstants.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    d6 = null;
                    break;
                }
                d6 = enumConstants[i6];
                m14436q = C2749s.m14436q(d6.name(), value, true);
                if (m14436q) {
                    break;
                }
                i6++;
            }
            D d7 = d6;
            if (d7 != null) {
                return d7;
            }
            throw new IllegalArgumentException("Enum value " + value + " not found for type " + this.f4697p.getName() + '.');
        }
    }

    /* renamed from: androidx.navigation.n$n */
    public static final class n<D extends Parcelable> extends AbstractC1069n<D[]> {

        /* renamed from: o */
        private final Class<D[]> f4698o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Class<D> type) {
            super(true);
            C2706h.m14205f(type, "type");
            if (!Parcelable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Parcelable.").toString());
            }
            try {
                this.f4698o = (Class<D[]>) Class.forName("[L" + type.getName() + ';');
            } catch (ClassNotFoundException e6) {
                throw new RuntimeException(e6);
            }
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            String name = this.f4698o.getName();
            C2706h.m14204e(name, "arrayType.name");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !C2706h.m14200a(n.class, obj.getClass())) {
                return false;
            }
            return C2706h.m14200a(this.f4698o, ((n) obj).f4698o);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public D[] mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            return (D[]) ((Parcelable[]) bundle.get(key));
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public D[] mo5726h(String value) {
            C2706h.m14205f(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        public int hashCode() {
            return this.f4698o.hashCode();
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo5689f(Bundle bundle, String key, D[] dArr) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            this.f4698o.cast(dArr);
            bundle.putParcelableArray(key, dArr);
        }
    }

    /* renamed from: androidx.navigation.n$o */
    public static final class o<D> extends AbstractC1069n<D> {

        /* renamed from: o */
        private final Class<D> f4699o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Class<D> type) {
            super(true);
            C2706h.m14205f(type, "type");
            boolean z5 = true;
            if (!Parcelable.class.isAssignableFrom(type) && !Serializable.class.isAssignableFrom(type)) {
                z5 = false;
            }
            if (z5) {
                this.f4699o = type;
                return;
            }
            throw new IllegalArgumentException((type + " does not implement Parcelable or Serializable.").toString());
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: a */
        public D mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            return (D) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            String name = this.f4699o.getName();
            C2706h.m14204e(name, "type.name");
            return name;
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: e */
        public D mo5726h(String value) {
            C2706h.m14205f(value, "value");
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !C2706h.m14200a(o.class, obj.getClass())) {
                return false;
            }
            return C2706h.m14200a(this.f4699o, ((o) obj).f4699o);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: f */
        public void mo5689f(Bundle bundle, String key, D d6) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            this.f4699o.cast(d6);
            if (d6 == null || (d6 instanceof Parcelable)) {
                bundle.putParcelable(key, (Parcelable) d6);
            } else if (d6 instanceof Serializable) {
                bundle.putSerializable(key, (Serializable) d6);
            }
        }

        public int hashCode() {
            return this.f4699o.hashCode();
        }
    }

    /* renamed from: androidx.navigation.n$p */
    public static final class p<D extends Serializable> extends AbstractC1069n<D[]> {

        /* renamed from: o */
        private final Class<D[]> f4700o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Class<D> type) {
            super(true);
            C2706h.m14205f(type, "type");
            if (!Serializable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
            }
            try {
                this.f4700o = (Class<D[]>) Class.forName("[L" + type.getName() + ';');
            } catch (ClassNotFoundException e6) {
                throw new RuntimeException(e6);
            }
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            String name = this.f4700o.getName();
            C2706h.m14204e(name, "arrayType.name");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !C2706h.m14200a(p.class, obj.getClass())) {
                return false;
            }
            return C2706h.m14200a(this.f4700o, ((p) obj).f4700o);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public D[] mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            return (D[]) ((Serializable[]) bundle.get(key));
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public D[] mo5726h(String value) {
            C2706h.m14205f(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        public int hashCode() {
            return this.f4700o.hashCode();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo5689f(Bundle bundle, String key, D[] dArr) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            this.f4700o.cast(dArr);
            bundle.putSerializable(key, dArr);
        }
    }

    /* renamed from: androidx.navigation.n$q */
    public static class q<D extends Serializable> extends AbstractC1069n<D> {

        /* renamed from: o */
        private final Class<D> f4701o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Class<D> type) {
            super(true);
            C2706h.m14205f(type, "type");
            if (!Serializable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
            }
            if (true ^ type.isEnum()) {
                this.f4701o = type;
                return;
            }
            throw new IllegalArgumentException((type + " is an Enum. You should use EnumType instead.").toString());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(boolean z5, Class<D> type) {
            super(z5);
            C2706h.m14205f(type, "type");
            if (Serializable.class.isAssignableFrom(type)) {
                this.f4701o = type;
                return;
            }
            throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: b */
        public String mo5685b() {
            String name = this.f4701o.getName();
            C2706h.m14204e(name, "type.name");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof q) {
                return C2706h.m14200a(this.f4701o, ((q) obj).f4701o);
            }
            return false;
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public D mo5684a(Bundle bundle, String key) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            return (D) bundle.get(key);
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: h */
        public D mo5726h(String value) {
            C2706h.m14205f(value, "value");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        public int hashCode() {
            return this.f4701o.hashCode();
        }

        @Override // androidx.navigation.AbstractC1069n
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo5689f(Bundle bundle, String key, D value) {
            C2706h.m14205f(bundle, "bundle");
            C2706h.m14205f(key, "key");
            C2706h.m14205f(value, "value");
            this.f4701o.cast(value);
            bundle.putSerializable(key, value);
        }
    }

    public AbstractC1069n(boolean z5) {
        this.f4695a = z5;
    }

    /* renamed from: a */
    public abstract T mo5684a(Bundle bundle, String str);

    /* renamed from: b */
    public abstract String mo5685b();

    /* renamed from: c */
    public boolean m5686c() {
        return this.f4695a;
    }

    /* renamed from: d */
    public final T m5687d(Bundle bundle, String key, String value) {
        C2706h.m14205f(bundle, "bundle");
        C2706h.m14205f(key, "key");
        C2706h.m14205f(value, "value");
        T mo5726h = mo5726h(value);
        mo5689f(bundle, key, mo5726h);
        return mo5726h;
    }

    /* renamed from: e */
    public abstract T mo5726h(String str);

    /* renamed from: f */
    public abstract void mo5689f(Bundle bundle, String str, T t5);

    public String toString() {
        return mo5685b();
    }
}
