package okhttp3;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.C2706h;

/* renamed from: okhttp3.g */
/* loaded from: classes.dex */
public final class C3083g {

    /* renamed from: a */
    private final String f13321a;

    /* renamed from: b */
    private final Map<String, String> f13322b;

    public C3083g(String scheme, Map<String, String> authParams) {
        String str;
        C2706h.m14205f(scheme, "scheme");
        C2706h.m14205f(authParams, "authParams");
        this.f13321a = scheme;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : authParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null) {
                Locale US = Locale.US;
                C2706h.m14204e(US, "US");
                str = key.toLowerCase(US);
                C2706h.m14204e(str, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
            linkedHashMap.put(str, value);
        }
        Map<String, String> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C2706h.m14204e(unmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f13322b = unmodifiableMap;
    }

    /* renamed from: a */
    public final Charset m15440a() {
        String str = this.f13322b.get("charset");
        if (str != null) {
            try {
                Charset forName = Charset.forName(str);
                C2706h.m14204e(forName, "forName(charset)");
                return forName;
            } catch (Exception unused) {
            }
        }
        Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
        C2706h.m14204e(ISO_8859_1, "ISO_8859_1");
        return ISO_8859_1;
    }

    /* renamed from: b */
    public final String m15441b() {
        return this.f13322b.get("realm");
    }

    /* renamed from: c */
    public final String m15442c() {
        return this.f13321a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3083g) {
            C3083g c3083g = (C3083g) obj;
            if (C2706h.m14200a(c3083g.f13321a, this.f13321a) && C2706h.m14200a(c3083g.f13322b, this.f13322b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f13321a.hashCode()) * 31) + this.f13322b.hashCode();
    }

    public String toString() {
        return this.f13321a + " authParams=" + this.f13322b;
    }
}
