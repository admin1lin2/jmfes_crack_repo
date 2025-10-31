package androidx.core.provider;

import android.util.Base64;
import androidx.core.util.C0622h;
import java.util.List;

/* renamed from: androidx.core.provider.e */
/* loaded from: classes.dex */
public final class C0593e {

    /* renamed from: a */
    private final String f3252a;

    /* renamed from: b */
    private final String f3253b;

    /* renamed from: c */
    private final String f3254c;

    /* renamed from: d */
    private final List<List<byte[]>> f3255d;

    /* renamed from: e */
    private final int f3256e = 0;

    /* renamed from: f */
    private final String f3257f;

    public C0593e(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f3252a = (String) C0622h.m3361f(str);
        this.f3253b = (String) C0622h.m3361f(str2);
        this.f3254c = (String) C0622h.m3361f(str3);
        this.f3255d = (List) C0622h.m3361f(list);
        this.f3257f = m3262a(str, str2, str3);
    }

    /* renamed from: a */
    private String m3262a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    /* renamed from: b */
    public List<List<byte[]>> m3263b() {
        return this.f3255d;
    }

    /* renamed from: c */
    public int m3264c() {
        return this.f3256e;
    }

    /* renamed from: d */
    String m3265d() {
        return this.f3257f;
    }

    /* renamed from: e */
    public String m3266e() {
        return this.f3252a;
    }

    /* renamed from: f */
    public String m3267f() {
        return this.f3253b;
    }

    /* renamed from: g */
    public String m3268g() {
        return this.f3254c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f3252a + ", mProviderPackage: " + this.f3253b + ", mQuery: " + this.f3254c + ", mCertificates:");
        for (int i6 = 0; i6 < this.f3255d.size(); i6++) {
            sb.append(" [");
            List<byte[]> list = this.f3255d.get(i6);
            for (int i7 = 0; i7 < list.size(); i7++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i7), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f3256e);
        return sb.toString();
    }
}
