package androidx.window.layout;

import android.app.Activity;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.flow.C2778c;
import kotlinx.coroutines.flow.InterfaceC2776a;

/* loaded from: classes.dex */
public final class WindowInfoTrackerImpl implements InterfaceC1320s {

    /* renamed from: d */
    public static final C1301a f5969d = new C1301a(null);

    /* renamed from: b */
    private final InterfaceC1326y f5970b;

    /* renamed from: c */
    private final InterfaceC1318q f5971c;

    /* renamed from: androidx.window.layout.WindowInfoTrackerImpl$a */
    public static final class C1301a {
        private C1301a() {
        }

        public /* synthetic */ C1301a(C2704f c2704f) {
            this();
        }
    }

    public WindowInfoTrackerImpl(InterfaceC1326y windowMetricsCalculator, InterfaceC1318q windowBackend) {
        C2706h.m14205f(windowMetricsCalculator, "windowMetricsCalculator");
        C2706h.m14205f(windowBackend, "windowBackend");
        this.f5970b = windowMetricsCalculator;
        this.f5971c = windowBackend;
    }

    @Override // androidx.window.layout.InterfaceC1320s
    /* renamed from: a */
    public InterfaceC2776a<C1324w> mo7365a(Activity activity) {
        C2706h.m14205f(activity, "activity");
        return C2778c.m14529d(new WindowInfoTrackerImpl$windowLayoutInfo$1(this, activity, null));
    }
}
