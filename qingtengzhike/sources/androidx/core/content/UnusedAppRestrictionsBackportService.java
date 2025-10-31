package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import p131t.InterfaceC3333a;
import p131t.InterfaceC3334b;

/* loaded from: classes.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {

    /* renamed from: c */
    private InterfaceC3334b.a f3110c = new BinderC0501a();

    /* renamed from: androidx.core.content.UnusedAppRestrictionsBackportService$a */
    class BinderC0501a extends InterfaceC3334b.a {
        BinderC0501a() {
        }

        @Override // p131t.InterfaceC3334b
        /* renamed from: a */
        public void mo2895a(InterfaceC3333a interfaceC3333a) {
            if (interfaceC3333a == null) {
                return;
            }
            UnusedAppRestrictionsBackportService.this.m2894a(new C0509h(interfaceC3333a));
        }
    }

    /* renamed from: a */
    protected abstract void m2894a(C0509h c0509h);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f3110c;
    }
}
