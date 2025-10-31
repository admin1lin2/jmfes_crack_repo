package p080l1;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
import p045g1.InterfaceC2468b;
import p169z1.C3505j;

/* renamed from: l1.g */
/* loaded from: classes.dex */
public class C2917g implements InterfaceC2468b {

    /* renamed from: b */
    private final InterfaceC2918h f12788b;

    /* renamed from: c */
    private final URL f12789c;

    /* renamed from: d */
    private final String f12790d;

    /* renamed from: e */
    private String f12791e;

    /* renamed from: f */
    private URL f12792f;

    /* renamed from: g */
    private volatile byte[] f12793g;

    /* renamed from: h */
    private int f12794h;

    public C2917g(String str) {
        this(str, InterfaceC2918h.f12796b);
    }

    public C2917g(String str, InterfaceC2918h interfaceC2918h) {
        this.f12789c = null;
        this.f12790d = C3505j.m17335b(str);
        this.f12788b = (InterfaceC2918h) C3505j.m17337d(interfaceC2918h);
    }

    public C2917g(URL url) {
        this(url, InterfaceC2918h.f12796b);
    }

    public C2917g(URL url, InterfaceC2918h interfaceC2918h) {
        this.f12789c = (URL) C3505j.m17337d(url);
        this.f12790d = null;
        this.f12788b = (InterfaceC2918h) C3505j.m17337d(interfaceC2918h);
    }

    /* renamed from: d */
    private byte[] m14996d() {
        if (this.f12793g == null) {
            this.f12793g = m14999c().getBytes(InterfaceC2468b.f11859a);
        }
        return this.f12793g;
    }

    /* renamed from: f */
    private String m14997f() {
        if (TextUtils.isEmpty(this.f12791e)) {
            String str = this.f12790d;
            if (TextUtils.isEmpty(str)) {
                str = ((URL) C3505j.m17337d(this.f12789c)).toString();
            }
            this.f12791e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f12791e;
    }

    /* renamed from: g */
    private URL m14998g() {
        if (this.f12792f == null) {
            this.f12792f = new URL(m14997f());
        }
        return this.f12792f;
    }

    @Override // p045g1.InterfaceC2468b
    /* renamed from: b */
    public void mo7828b(MessageDigest messageDigest) {
        messageDigest.update(m14996d());
    }

    /* renamed from: c */
    public String m14999c() {
        String str = this.f12790d;
        return str != null ? str : ((URL) C3505j.m17337d(this.f12789c)).toString();
    }

    /* renamed from: e */
    public Map<String, String> m15000e() {
        return this.f12788b.mo15002a();
    }

    @Override // p045g1.InterfaceC2468b
    public boolean equals(Object obj) {
        if (!(obj instanceof C2917g)) {
            return false;
        }
        C2917g c2917g = (C2917g) obj;
        return m14999c().equals(c2917g.m14999c()) && this.f12788b.equals(c2917g.f12788b);
    }

    /* renamed from: h */
    public URL m15001h() {
        return m14998g();
    }

    @Override // p045g1.InterfaceC2468b
    public int hashCode() {
        if (this.f12794h == 0) {
            int hashCode = m14999c().hashCode();
            this.f12794h = hashCode;
            this.f12794h = (hashCode * 31) + this.f12788b.hashCode();
        }
        return this.f12794h;
    }

    public String toString() {
        return m14999c();
    }
}
