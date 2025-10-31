package com.google.android.material.internal;

import android.widget.Checkable;
import com.google.android.material.internal.InterfaceC1703j;

/* renamed from: com.google.android.material.internal.j */
/* loaded from: classes.dex */
public interface InterfaceC1703j<T extends InterfaceC1703j<T>> extends Checkable {

    /* renamed from: com.google.android.material.internal.j$a */
    public interface a<C> {
        /* renamed from: a */
        void mo9668a(C c6, boolean z5);
    }

    int getId();

    void setInternalOnCheckedChangeListener(a<T> aVar);
}
