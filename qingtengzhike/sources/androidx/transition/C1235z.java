package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* renamed from: androidx.transition.z */
/* loaded from: classes.dex */
class C1235z implements InterfaceC1201a0 {

    /* renamed from: a */
    private final ViewOverlay f5616a;

    C1235z(View view) {
        this.f5616a = view.getOverlay();
    }

    @Override // androidx.transition.InterfaceC1201a0
    /* renamed from: a */
    public void mo6950a(Drawable drawable) {
        this.f5616a.add(drawable);
    }

    @Override // androidx.transition.InterfaceC1201a0
    /* renamed from: b */
    public void mo6951b(Drawable drawable) {
        this.f5616a.remove(drawable);
    }
}
