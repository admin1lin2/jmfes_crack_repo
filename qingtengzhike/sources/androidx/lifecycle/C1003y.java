package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.core.os.C0585d;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.C2644a0;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.flow.InterfaceC2782g;
import p041f4.C2447f;
import p114q0.C3277c;

/* renamed from: androidx.lifecycle.y */
/* loaded from: classes.dex */
public final class C1003y {

    /* renamed from: f */
    public static final a f4383f = new a(null);

    /* renamed from: g */
    private static final Class<? extends Object>[] f4384g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a */
    private final Map<String, Object> f4385a;

    /* renamed from: b */
    private final Map<String, C3277c.c> f4386b;

    /* renamed from: c */
    private final Map<String, Object> f4387c;

    /* renamed from: d */
    private final Map<String, InterfaceC2782g<Object>> f4388d;

    /* renamed from: e */
    private final C3277c.c f4389e;

    /* renamed from: androidx.lifecycle.y$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C1003y m5346a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new C1003y();
                }
                HashMap hashMap = new HashMap();
                for (String key : bundle2.keySet()) {
                    C2706h.m14204e(key, "key");
                    hashMap.put(key, bundle2.get(key));
                }
                return new C1003y(hashMap);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (!((parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) ? false : true)) {
                throw new IllegalStateException("Invalid bundle passed as restored state".toString());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                Object obj = parcelableArrayList.get(i6);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i6));
            }
            return new C1003y(linkedHashMap);
        }

        /* renamed from: b */
        public final boolean m5347b(Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : C1003y.f4384g) {
                C2706h.m14202c(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C1003y() {
        this.f4385a = new LinkedHashMap();
        this.f4386b = new LinkedHashMap();
        this.f4387c = new LinkedHashMap();
        this.f4388d = new LinkedHashMap();
        this.f4389e = new C3277c.c() { // from class: androidx.lifecycle.x
            @Override // p114q0.C3277c.c
            /* renamed from: a */
            public final Bundle mo223a() {
                Bundle m5343e;
                m5343e = C1003y.m5343e(C1003y.this);
                return m5343e;
            }
        };
    }

    public C1003y(Map<String, ? extends Object> initialState) {
        C2706h.m14205f(initialState, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f4385a = linkedHashMap;
        this.f4386b = new LinkedHashMap();
        this.f4387c = new LinkedHashMap();
        this.f4388d = new LinkedHashMap();
        this.f4389e = new C3277c.c() { // from class: androidx.lifecycle.x
            @Override // p114q0.C3277c.c
            /* renamed from: a */
            public final Bundle mo223a() {
                Bundle m5343e;
                m5343e = C1003y.m5343e(C1003y.this);
                return m5343e;
            }
        };
        linkedHashMap.putAll(initialState);
    }

    /* renamed from: c */
    public static final C1003y m5342c(Bundle bundle, Bundle bundle2) {
        return f4383f.m5346a(bundle, bundle2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final Bundle m5343e(C1003y this$0) {
        Map m13986i;
        C2706h.m14205f(this$0, "this$0");
        m13986i = C2644a0.m13986i(this$0.f4386b);
        for (Map.Entry entry : m13986i.entrySet()) {
            this$0.m5345f((String) entry.getKey(), ((C3277c.c) entry.getValue()).mo223a());
        }
        Set<String> keySet = this$0.f4385a.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : keySet) {
            arrayList.add(str);
            arrayList2.add(this$0.f4385a.get(str));
        }
        return C0585d.m3238a(C2447f.m13276a("keys", arrayList), C2447f.m13276a("values", arrayList2));
    }

    /* renamed from: d */
    public final C3277c.c m5344d() {
        return this.f4389e;
    }

    /* renamed from: f */
    public final <T> void m5345f(String key, T t5) {
        C2706h.m14205f(key, "key");
        if (!f4383f.m5347b(t5)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Can't put value with type ");
            C2706h.m14202c(t5);
            sb.append(t5.getClass());
            sb.append(" into saved state");
            throw new IllegalArgumentException(sb.toString());
        }
        Object obj = this.f4387c.get(key);
        C0997s c0997s = obj instanceof C0997s ? (C0997s) obj : null;
        if (c0997s != null) {
            c0997s.mo5235j(t5);
        } else {
            this.f4385a.put(key, t5);
        }
        InterfaceC2782g<Object> interfaceC2782g = this.f4388d.get(key);
        if (interfaceC2782g == null) {
            return;
        }
        interfaceC2782g.setValue(t5);
    }
}
