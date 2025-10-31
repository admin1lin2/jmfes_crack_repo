package p131t;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: t.a */
/* loaded from: classes.dex */
public interface InterfaceC3333a extends IInterface {

    /* renamed from: t.a$a */
    public static abstract class a extends Binder implements InterfaceC3333a {

        /* renamed from: t.a$a$a, reason: collision with other inner class name */
        private static class C3544a implements InterfaceC3333a {

            /* renamed from: a */
            private IBinder f14275a;

            C3544a(IBinder iBinder) {
                this.f14275a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f14275a;
            }
        }

        /* renamed from: b */
        public static InterfaceC3333a m16828b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC3333a)) ? new C3544a(iBinder) : (InterfaceC3333a) queryLocalInterface;
        }
    }
}
