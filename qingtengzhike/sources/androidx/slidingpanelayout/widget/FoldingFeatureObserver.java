package androidx.slidingpanelayout.widget;

import android.app.Activity;
import androidx.window.layout.C1324w;
import androidx.window.layout.InterfaceC1309h;
import androidx.window.layout.InterfaceC1314m;
import androidx.window.layout.InterfaceC1320s;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.C2772f0;
import kotlinx.coroutines.C2801h;
import kotlinx.coroutines.C2907z0;
import kotlinx.coroutines.InterfaceC2800g1;

/* loaded from: classes.dex */
public final class FoldingFeatureObserver {

    /* renamed from: a */
    private final InterfaceC1320s f5203a;

    /* renamed from: b */
    private final Executor f5204b;

    /* renamed from: c */
    private InterfaceC2800g1 f5205c;

    /* renamed from: d */
    private InterfaceC1135a f5206d;

    /* renamed from: androidx.slidingpanelayout.widget.FoldingFeatureObserver$a */
    public interface InterfaceC1135a {
        /* renamed from: a */
        void mo6690a(InterfaceC1314m interfaceC1314m);
    }

    public FoldingFeatureObserver(InterfaceC1320s windowInfoTracker, Executor executor) {
        C2706h.m14205f(windowInfoTracker, "windowInfoTracker");
        C2706h.m14205f(executor, "executor");
        this.f5203a = windowInfoTracker;
        this.f5204b = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final InterfaceC1314m m6685d(C1324w c1324w) {
        Object obj;
        Iterator<T> it = c1324w.m7415a().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((InterfaceC1309h) obj) instanceof InterfaceC1314m) {
                break;
            }
        }
        if (obj instanceof InterfaceC1314m) {
            return (InterfaceC1314m) obj;
        }
        return null;
    }

    /* renamed from: e */
    public final void m6686e(Activity activity) {
        InterfaceC2800g1 m14579b;
        C2706h.m14205f(activity, "activity");
        InterfaceC2800g1 interfaceC2800g1 = this.f5205c;
        if (interfaceC2800g1 != null) {
            InterfaceC2800g1.a.m14572a(interfaceC2800g1, null, 1, null);
        }
        m14579b = C2801h.m14579b(C2772f0.m14477a(C2907z0.m14965a(this.f5204b)), null, null, new FoldingFeatureObserver$registerLayoutStateChangeCallback$1(this, activity, null), 3, null);
        this.f5205c = m14579b;
    }

    /* renamed from: f */
    public final void m6687f(InterfaceC1135a onFoldingFeatureChangeListener) {
        C2706h.m14205f(onFoldingFeatureChangeListener, "onFoldingFeatureChangeListener");
        this.f5206d = onFoldingFeatureChangeListener;
    }

    /* renamed from: g */
    public final void m6688g() {
        InterfaceC2800g1 interfaceC2800g1 = this.f5205c;
        if (interfaceC2800g1 == null) {
            return;
        }
        InterfaceC2800g1.a.m14572a(interfaceC2800g1, null, 1, null);
    }
}
