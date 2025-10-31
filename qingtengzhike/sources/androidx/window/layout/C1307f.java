package androidx.window.layout;

import android.graphics.Point;
import android.view.Display;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.window.layout.f */
/* loaded from: classes.dex */
public final class C1307f {

    /* renamed from: a */
    public static final C1307f f5974a = new C1307f();

    private C1307f() {
    }

    /* renamed from: a */
    public final void m7373a(Display display, Point point) {
        C2706h.m14205f(display, "display");
        C2706h.m14205f(point, "point");
        display.getRealSize(point);
    }
}
