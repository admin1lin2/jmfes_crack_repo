package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.C0664b1;

/* renamed from: com.google.android.material.appbar.i */
/* loaded from: classes.dex */
class C1538i {

    /* renamed from: a */
    private final View f7057a;

    /* renamed from: b */
    private int f7058b;

    /* renamed from: c */
    private int f7059c;

    /* renamed from: d */
    private int f7060d;

    /* renamed from: e */
    private int f7061e;

    /* renamed from: f */
    private boolean f7062f = true;

    /* renamed from: g */
    private boolean f7063g = true;

    public C1538i(View view) {
        this.f7057a = view;
    }

    /* renamed from: a */
    void m8509a() {
        View view = this.f7057a;
        C0664b1.m3608f0(view, this.f7060d - (view.getTop() - this.f7058b));
        View view2 = this.f7057a;
        C0664b1.m3606e0(view2, this.f7061e - (view2.getLeft() - this.f7059c));
    }

    /* renamed from: b */
    public int m8510b() {
        return this.f7058b;
    }

    /* renamed from: c */
    public int m8511c() {
        return this.f7060d;
    }

    /* renamed from: d */
    void m8512d() {
        this.f7058b = this.f7057a.getTop();
        this.f7059c = this.f7057a.getLeft();
    }

    /* renamed from: e */
    public boolean m8513e(int i6) {
        if (!this.f7063g || this.f7061e == i6) {
            return false;
        }
        this.f7061e = i6;
        m8509a();
        return true;
    }

    /* renamed from: f */
    public boolean m8514f(int i6) {
        if (!this.f7062f || this.f7060d == i6) {
            return false;
        }
        this.f7060d = i6;
        m8509a();
        return true;
    }
}
