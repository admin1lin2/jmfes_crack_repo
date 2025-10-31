package androidx.window.layout;

import android.app.Activity;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.window.layout.b */
/* loaded from: classes.dex */
public final class C1303b {

    /* renamed from: a */
    public static final C1303b f5972a = new C1303b();

    private C1303b() {
    }

    /* renamed from: a */
    public final boolean m7369a(Activity activity) {
        boolean isInMultiWindowMode;
        C2706h.m14205f(activity, "activity");
        isInMultiWindowMode = activity.isInMultiWindowMode();
        return isInMultiWindowMode;
    }
}
