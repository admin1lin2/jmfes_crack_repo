package p168z0;

import android.content.Context;
import p002a1.C0007a;
import p009b1.InterfaceC1339d;
import p024d1.ViewOnClickListenerC2352b;

/* renamed from: z0.a */
/* loaded from: classes.dex */
public class C3494a {

    /* renamed from: a */
    private C0007a f14540a;

    public C3494a(Context context, InterfaceC1339d interfaceC1339d) {
        C0007a c0007a = new C0007a(1);
        this.f14540a = c0007a;
        c0007a.f69N = context;
        c0007a.f82a = interfaceC1339d;
    }

    /* renamed from: a */
    public <T> ViewOnClickListenerC2352b<T> m17288a() {
        return new ViewOnClickListenerC2352b<>(this.f14540a);
    }

    /* renamed from: b */
    public C3494a m17289b(int i6) {
        this.f14540a.f80Y = i6;
        return this;
    }

    /* renamed from: c */
    public C3494a m17290c(boolean z5) {
        this.f14540a.f93f0 = z5;
        return this;
    }

    /* renamed from: d */
    public C3494a m17291d(int i6) {
        this.f14540a.f79X = i6;
        return this;
    }

    /* renamed from: e */
    public C3494a m17292e(String str) {
        this.f14540a.f72Q = str;
        return this;
    }
}
