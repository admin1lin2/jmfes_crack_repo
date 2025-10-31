package p131t;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p131t.InterfaceC3333a;

/* renamed from: t.b */
/* loaded from: classes.dex */
public interface InterfaceC3334b extends IInterface {

    /* renamed from: t.b$a */
    public static abstract class a extends Binder implements InterfaceC3334b {
        public a() {
            attachInterface(this, "androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
            if (i6 == 1) {
                parcel.enforceInterface("androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService");
                mo2895a(InterfaceC3333a.a.m16828b(parcel.readStrongBinder()));
                return true;
            }
            if (i6 != 1598968902) {
                return super.onTransact(i6, parcel, parcel2, i7);
            }
            parcel2.writeString("androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService");
            return true;
        }
    }

    /* renamed from: a */
    void mo2895a(InterfaceC3333a interfaceC3333a);
}
