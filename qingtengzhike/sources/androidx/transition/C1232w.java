package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* renamed from: androidx.transition.w */
/* loaded from: classes.dex */
class C1232w implements InterfaceC1233x {

    /* renamed from: a */
    private final ViewGroupOverlay f5612a;

    C1232w(ViewGroup viewGroup) {
        this.f5612a = viewGroup.getOverlay();
    }

    @Override // androidx.transition.InterfaceC1201a0
    /* renamed from: a */
    public void mo6950a(Drawable drawable) {
        this.f5612a.add(drawable);
    }

    @Override // androidx.transition.InterfaceC1201a0
    /* renamed from: b */
    public void mo6951b(Drawable drawable) {
        this.f5612a.remove(drawable);
    }

    @Override // androidx.transition.InterfaceC1233x
    /* renamed from: c */
    public void mo7022c(View view) {
        this.f5612a.add(view);
    }

    @Override // androidx.transition.InterfaceC1233x
    /* renamed from: d */
    public void mo7023d(View view) {
        this.f5612a.remove(view);
    }
}
