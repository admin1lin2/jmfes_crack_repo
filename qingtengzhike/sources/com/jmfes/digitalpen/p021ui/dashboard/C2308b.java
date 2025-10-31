package com.jmfes.digitalpen.p021ui.dashboard;

import androidx.lifecycle.AbstractC0974c0;
import androidx.lifecycle.C0997s;
import androidx.lifecycle.LiveData;

/* renamed from: com.jmfes.digitalpen.ui.dashboard.b */
/* loaded from: classes.dex */
public class C2308b extends AbstractC0974c0 {

    /* renamed from: d */
    private final C0997s<String> f11110d;

    public C2308b() {
        C0997s<String> c0997s = new C0997s<>();
        this.f11110d = c0997s;
        c0997s.mo5235j("This is dashboard fragment");
    }

    /* renamed from: g */
    public LiveData<String> m12409g() {
        return this.f11110d;
    }
}
