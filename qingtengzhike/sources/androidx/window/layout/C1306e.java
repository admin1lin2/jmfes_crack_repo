package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;
import android.view.WindowMetrics;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.window.layout.e */
/* loaded from: classes.dex */
public final class C1306e {

    /* renamed from: a */
    public static final C1306e f5973a = new C1306e();

    private C1306e() {
    }

    /* renamed from: a */
    public final Rect m7372a(Activity activity) {
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        C2706h.m14205f(activity, "activity");
        currentWindowMetrics = activity.getWindowManager().getCurrentWindowMetrics();
        bounds = currentWindowMetrics.getBounds();
        C2706h.m14204e(bounds, "activity.windowManager.currentWindowMetrics.bounds");
        return bounds;
    }
}
