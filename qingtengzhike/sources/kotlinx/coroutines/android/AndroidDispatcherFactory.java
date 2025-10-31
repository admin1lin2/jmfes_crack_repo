package kotlinx.coroutines.android;

import android.os.Looper;
import java.util.List;
import kotlinx.coroutines.AbstractC2861p1;
import kotlinx.coroutines.internal.InterfaceC2831q;
import p136t4.C3366a;
import p136t4.C3368c;

/* loaded from: classes.dex */
public final class AndroidDispatcherFactory implements InterfaceC2831q {
    @Override // kotlinx.coroutines.internal.InterfaceC2831q
    public AbstractC2861p1 createDispatcher(List<? extends InterfaceC2831q> list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new C3366a(C3368c.m16884a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // kotlinx.coroutines.internal.InterfaceC2831q
    public int getLoadPriority() {
        return 1073741823;
    }

    @Override // kotlinx.coroutines.internal.InterfaceC2831q
    public String hintOnError() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }
}
