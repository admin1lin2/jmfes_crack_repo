package com.jmfes.digitalpen;

import android.util.Log;
import com.google.gson.C1906d;
import com.tstudy.blepenlib.data.BleDevice;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import okhttp3.AbstractC3118z;
import okhttp3.C3075a0;
import okhttp3.C3115w;
import okhttp3.C3116x;
import okhttp3.C3117y;
import okhttp3.InterfaceC3081e;
import okhttp3.InterfaceC3082f;

/* renamed from: com.jmfes.digitalpen.t */
/* loaded from: classes.dex */
public class C2294t {

    /* renamed from: l */
    private static C2294t f11056l;

    /* renamed from: m */
    public static final C3115w f11057m = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: a */
    List<QuestionBean> f11058a;

    /* renamed from: b */
    List<PdfFileBean> f11059b;

    /* renamed from: f */
    Long f11063f;

    /* renamed from: g */
    String f11064g;

    /* renamed from: c */
    private Boolean f11060c = Boolean.FALSE;

    /* renamed from: d */
    private Boolean f11061d = Boolean.TRUE;

    /* renamed from: e */
    String f11062e = "";

    /* renamed from: h */
    private BleDevice f11065h = null;

    /* renamed from: i */
    private UserBean f11066i = new UserBean();

    /* renamed from: j */
    private String f11067j = null;

    /* renamed from: k */
    final C3116x f11068k = new C3116x();

    /* renamed from: com.jmfes.digitalpen.t$a */
    class a implements InterfaceC3082f {
        a() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    private C2294t() {
    }

    /* renamed from: d */
    public static synchronized C2294t m12374d() {
        C2294t c2294t;
        synchronized (C2294t.class) {
            if (f11056l == null) {
                f11056l = new C2294t();
            }
            c2294t = f11056l;
        }
        return c2294t;
    }

    /* renamed from: t */
    private void m12375t() {
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", this.f11066i.getAccount());
        hashMap.put("blePenMac", this.f11066i.getBlePenMac());
        String m11022r = c1906d.m11022r(hashMap);
        Log.e("formdata", m11022r.toString());
        this.f11062e = this.f11062e;
        this.f11068k.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/setUserMac").m15964a("Authorization", "bearer " + this.f11062e).m15969f(AbstractC3118z.m15973c(m11022r, f11057m)).m15965b()).mo15439f(new a());
    }

    /* renamed from: a */
    public Long m12376a() {
        return this.f11063f;
    }

    /* renamed from: b */
    public BleDevice m12377b() {
        return this.f11065h;
    }

    /* renamed from: c */
    public Boolean m12378c() {
        return this.f11060c;
    }

    /* renamed from: e */
    public Boolean m12379e() {
        return this.f11061d;
    }

    /* renamed from: f */
    public List<PdfFileBean> m12380f() {
        return this.f11059b;
    }

    /* renamed from: g */
    public List<QuestionBean> m12381g() {
        return this.f11058a;
    }

    /* renamed from: h */
    public String m12382h() {
        return this.f11064g;
    }

    /* renamed from: i */
    public String m12383i() {
        return this.f11067j;
    }

    /* renamed from: j */
    public String m12384j() {
        return this.f11062e;
    }

    /* renamed from: k */
    public UserBean m12385k() {
        return this.f11066i;
    }

    /* renamed from: l */
    public void m12386l(Long l6) {
        this.f11063f = l6;
    }

    /* renamed from: m */
    public void m12387m(BleDevice bleDevice) {
        this.f11065h = bleDevice;
        this.f11066i.setBlePenMac(bleDevice.m12534o());
        m12375t();
    }

    /* renamed from: n */
    public void m12388n(Boolean bool) {
        this.f11060c = bool;
    }

    /* renamed from: o */
    public void m12389o(Boolean bool) {
        this.f11061d = bool;
    }

    /* renamed from: p */
    public void m12390p(List<PdfFileBean> list) {
        this.f11059b = list;
    }

    /* renamed from: q */
    public void m12391q(List<QuestionBean> list) {
        this.f11058a = list;
    }

    /* renamed from: r */
    public void m12392r(String str) {
        this.f11064g = str;
    }

    /* renamed from: s */
    public void m12393s(String str) {
        this.f11067j = str;
    }

    /* renamed from: u */
    public void m12394u(String str) {
        this.f11062e = str;
    }

    /* renamed from: v */
    public void m12395v(UserBean userBean) {
        this.f11066i = userBean;
    }
}
