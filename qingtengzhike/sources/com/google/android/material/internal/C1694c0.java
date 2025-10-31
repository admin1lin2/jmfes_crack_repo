package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* renamed from: com.google.android.material.internal.c0 */
/* loaded from: classes.dex */
class C1694c0 implements InterfaceC1696d0 {

    /* renamed from: a */
    private final ViewOverlay f8060a;

    C1694c0(View view) {
        this.f8060a = view.getOverlay();
    }

    @Override // com.google.android.material.internal.InterfaceC1696d0
    /* renamed from: a */
    public void mo9782a(Drawable drawable) {
        this.f8060a.add(drawable);
    }

    @Override // com.google.android.material.internal.InterfaceC1696d0
    /* renamed from: b */
    public void mo9783b(Drawable drawable) {
        this.f8060a.remove(drawable);
    }
}
