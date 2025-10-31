package p080l1;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: l1.j */
/* loaded from: classes.dex */
public final class C2920j implements InterfaceC2918h {

    /* renamed from: c */
    private final Map<String, List<InterfaceC2919i>> f12797c;

    /* renamed from: d */
    private volatile Map<String, String> f12798d;

    /* renamed from: l1.j$a */
    public static final class a {

        /* renamed from: d */
        private static final String f12799d;

        /* renamed from: e */
        private static final Map<String, List<InterfaceC2919i>> f12800e;

        /* renamed from: a */
        private boolean f12801a = true;

        /* renamed from: b */
        private Map<String, List<InterfaceC2919i>> f12802b = f12800e;

        /* renamed from: c */
        private boolean f12803c = true;

        static {
            String m15006b = m15006b();
            f12799d = m15006b;
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(m15006b)) {
                hashMap.put("User-Agent", Collections.singletonList(new b(m15006b)));
            }
            f12800e = Collections.unmodifiableMap(hashMap);
        }

        /* renamed from: b */
        static String m15006b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i6 = 0; i6 < length; i6++) {
                char charAt = property.charAt(i6);
                if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                    charAt = '?';
                }
                sb.append(charAt);
            }
            return sb.toString();
        }

        /* renamed from: a */
        public C2920j m15007a() {
            this.f12801a = true;
            return new C2920j(this.f12802b);
        }
    }

    /* renamed from: l1.j$b */
    static final class b implements InterfaceC2919i {

        /* renamed from: a */
        private final String f12804a;

        b(String str) {
            this.f12804a = str;
        }

        @Override // p080l1.InterfaceC2919i
        /* renamed from: a */
        public String mo15003a() {
            return this.f12804a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f12804a.equals(((b) obj).f12804a);
            }
            return false;
        }

        public int hashCode() {
            return this.f12804a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f12804a + "'}";
        }
    }

    C2920j(Map<String, List<InterfaceC2919i>> map) {
        this.f12797c = Collections.unmodifiableMap(map);
    }

    /* renamed from: b */
    private String m15004b(List<InterfaceC2919i> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            String mo15003a = list.get(i6).mo15003a();
            if (!TextUtils.isEmpty(mo15003a)) {
                sb.append(mo15003a);
                if (i6 != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: c */
    private Map<String, String> m15005c() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<InterfaceC2919i>> entry : this.f12797c.entrySet()) {
            String m15004b = m15004b(entry.getValue());
            if (!TextUtils.isEmpty(m15004b)) {
                hashMap.put(entry.getKey(), m15004b);
            }
        }
        return hashMap;
    }

    @Override // p080l1.InterfaceC2918h
    /* renamed from: a */
    public Map<String, String> mo15002a() {
        if (this.f12798d == null) {
            synchronized (this) {
                if (this.f12798d == null) {
                    this.f12798d = Collections.unmodifiableMap(m15005c());
                }
            }
        }
        return this.f12798d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C2920j) {
            return this.f12797c.equals(((C2920j) obj).f12797c);
        }
        return false;
    }

    public int hashCode() {
        return this.f12797c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f12797c + '}';
    }
}
