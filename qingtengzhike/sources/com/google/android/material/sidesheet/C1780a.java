package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import p161y.C3483d;

/* renamed from: com.google.android.material.sidesheet.a */
/* loaded from: classes.dex */
final class C1780a extends AbstractC1782c {

    /* renamed from: a */
    final SideSheetBehavior<? extends View> f8503a;

    C1780a(SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f8503a = sideSheetBehavior;
    }

    /* renamed from: i */
    private boolean m10295i(View view) {
        return view.getLeft() > (mo10300d() - mo10299c()) / 2;
    }

    /* renamed from: j */
    private boolean m10296j(float f6, float f7) {
        return C1783d.m10308a(f6, f7) && f7 > ((float) this.f8503a.m10282e0());
    }

    @Override // com.google.android.material.sidesheet.AbstractC1782c
    /* renamed from: a */
    float mo10297a(int i6) {
        float mo10300d = mo10300d();
        return (mo10300d - i6) / (mo10300d - mo10299c());
    }

    @Override // com.google.android.material.sidesheet.AbstractC1782c
    /* renamed from: b */
    int mo10298b(View view, float f6, float f7) {
        if (f6 < 0.0f) {
            return 3;
        }
        if (m10305k(view, f6)) {
            if (!m10296j(f6, f7) && !m10295i(view)) {
                return 3;
            }
        } else if (f6 == 0.0f || !C1783d.m10308a(f6, f7)) {
            int left = view.getLeft();
            if (Math.abs(left - mo10299c()) < Math.abs(left - mo10300d())) {
                return 3;
            }
        }
        return 5;
    }

    @Override // com.google.android.material.sidesheet.AbstractC1782c
    /* renamed from: c */
    int mo10299c() {
        return Math.max(0, mo10300d() - this.f8503a.m10275W());
    }

    @Override // com.google.android.material.sidesheet.AbstractC1782c
    /* renamed from: d */
    int mo10300d() {
        return this.f8503a.m10281d0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC1782c
    /* renamed from: e */
    <V extends View> int mo10301e(V v5) {
        return v5.getLeft();
    }

    @Override // com.google.android.material.sidesheet.AbstractC1782c
    /* renamed from: f */
    int mo10302f() {
        return 0;
    }

    @Override // com.google.android.material.sidesheet.AbstractC1782c
    /* renamed from: g */
    boolean mo10303g(View view, int i6, boolean z5) {
        int m10280c0 = this.f8503a.m10280c0(i6);
        C3483d m10283f0 = this.f8503a.m10283f0();
        return m10283f0 != null && (!z5 ? !m10283f0.m17261R(view, m10280c0, view.getTop()) : !m10283f0.m17259P(m10280c0, view.getTop()));
    }

    @Override // com.google.android.material.sidesheet.AbstractC1782c
    /* renamed from: h */
    void mo10304h(ViewGroup.MarginLayoutParams marginLayoutParams, int i6, int i7) {
        int m10281d0 = this.f8503a.m10281d0();
        if (i6 <= m10281d0) {
            marginLayoutParams.rightMargin = m10281d0 - i6;
        }
    }

    /* renamed from: k */
    boolean m10305k(View view, float f6) {
        return Math.abs(((float) view.getRight()) + (f6 * this.f8503a.m10278a0())) > this.f8503a.m10279b0();
    }
}
