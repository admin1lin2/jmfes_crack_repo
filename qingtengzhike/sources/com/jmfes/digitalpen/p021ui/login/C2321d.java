package com.jmfes.digitalpen.p021ui.login;

import android.util.Patterns;
import androidx.lifecycle.AbstractC0974c0;
import androidx.lifecycle.C0997s;
import androidx.lifecycle.LiveData;
import com.jmfes.digitalpen.R;
import p089m3.C2981b;
import p089m3.C2982c;
import p096n3.C3019a;

/* renamed from: com.jmfes.digitalpen.ui.login.d */
/* loaded from: classes.dex */
public class C2321d extends AbstractC0974c0 {

    /* renamed from: d */
    private C0997s<C2319b> f11153d = new C0997s<>();

    /* renamed from: e */
    private C0997s<C2320c> f11154e = new C0997s<>();

    /* renamed from: f */
    private C2981b f11155f;

    C2321d(C2981b c2981b) {
        this.f11155f = c2981b;
    }

    /* renamed from: i */
    private boolean m12430i(String str) {
        return str != null && str.trim().length() > 5;
    }

    /* renamed from: j */
    private boolean m12431j(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("@") ? Patterns.EMAIL_ADDRESS.matcher(str).matches() : !str.trim().isEmpty();
    }

    /* renamed from: g */
    LiveData<C2319b> m12432g() {
        return this.f11153d;
    }

    /* renamed from: h */
    LiveData<C2320c> m12433h() {
        return this.f11154e;
    }

    /* renamed from: k */
    public void m12434k(String str, String str2) {
        C2982c<C3019a> m15209b = this.f11155f.m15209b(str, str2);
        if (!(m15209b instanceof C2982c.c)) {
            this.f11154e.mo5235j(new C2320c(Integer.valueOf(R.string.login_failed)));
        } else {
            this.f11154e.mo5235j(new C2320c(new C2318a(((C3019a) ((C2982c.c) m15209b).m15211a()).m15277a())));
        }
    }

    /* renamed from: l */
    public void m12435l(String str, String str2) {
        C0997s<C2319b> c0997s;
        C2319b c2319b;
        if (!m12431j(str)) {
            c0997s = this.f11153d;
            c2319b = new C2319b(Integer.valueOf(R.string.invalid_username), null);
        } else if (m12430i(str2)) {
            c0997s = this.f11153d;
            c2319b = new C2319b(true);
        } else {
            c0997s = this.f11153d;
            c2319b = new C2319b(null, Integer.valueOf(R.string.invalid_password));
        }
        c0997s.mo5235j(c2319b);
    }
}
