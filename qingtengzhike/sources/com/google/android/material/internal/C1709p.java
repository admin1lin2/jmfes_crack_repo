package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.view.menu.C0170i;

/* renamed from: com.google.android.material.internal.p */
/* loaded from: classes.dex */
public class C1709p extends C0168g {
    public C1709p(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.C0168g, android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, CharSequence charSequence) {
        C0170i c0170i = (C0170i) mo722a(i6, i7, i8, charSequence);
        C1711r c1711r = new C1711r(m744w(), this, c0170i);
        c0170i.m773x(c1711r);
        return c1711r;
    }
}
