package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.view.menu.C0170i;

/* renamed from: com.google.android.material.navigation.a */
/* loaded from: classes.dex */
public final class C1735a extends C0168g {

    /* renamed from: B */
    private final Class<?> f8258B;

    /* renamed from: C */
    private final int f8259C;

    public C1735a(Context context, Class<?> cls, int i6) {
        super(context);
        this.f8258B = cls;
        this.f8259C = i6;
    }

    @Override // androidx.appcompat.view.menu.C0168g
    /* renamed from: a */
    protected MenuItem mo722a(int i6, int i7, int i8, CharSequence charSequence) {
        if (size() + 1 <= this.f8259C) {
            m734h0();
            MenuItem mo722a = super.mo722a(i6, i7, i8, charSequence);
            if (mo722a instanceof C0170i) {
                ((C0170i) mo722a).m769t(true);
            }
            m732g0();
            return mo722a;
        }
        String simpleName = this.f8258B.getSimpleName();
        throw new IllegalArgumentException("Maximum number of items supported by " + simpleName + " is " + this.f8259C + ". Limit can be checked with " + simpleName + "#getMaxItemCount()");
    }

    @Override // androidx.appcompat.view.menu.C0168g, android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f8258B.getSimpleName() + " does not support submenus");
    }
}
