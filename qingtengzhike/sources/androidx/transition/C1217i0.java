package androidx.transition;

import android.view.View;
import android.view.WindowId;

/* renamed from: androidx.transition.i0 */
/* loaded from: classes.dex */
class C1217i0 implements InterfaceC1219j0 {

    /* renamed from: a */
    private final WindowId f5566a;

    C1217i0(View view) {
        this.f5566a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1217i0) && ((C1217i0) obj).f5566a.equals(this.f5566a);
    }

    public int hashCode() {
        return this.f5566a.hashCode();
    }
}
