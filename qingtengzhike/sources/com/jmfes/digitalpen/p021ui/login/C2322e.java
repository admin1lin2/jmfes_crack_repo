package com.jmfes.digitalpen.p021ui.login;

import androidx.lifecycle.AbstractC0974c0;
import androidx.lifecycle.C0976d0;
import androidx.lifecycle.C0978e0;
import p065j0.AbstractC2585a;
import p089m3.C2980a;
import p089m3.C2981b;

/* renamed from: com.jmfes.digitalpen.ui.login.e */
/* loaded from: classes.dex */
public class C2322e implements C0976d0.b {
    @Override // androidx.lifecycle.C0976d0.b
    /* renamed from: a */
    public <T extends AbstractC0974c0> T mo5039a(Class<T> cls) {
        if (cls.isAssignableFrom(C2321d.class)) {
            return new C2321d(C2981b.m15207a(new C2980a()));
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }

    @Override // androidx.lifecycle.C0976d0.b
    /* renamed from: b */
    public /* synthetic */ AbstractC0974c0 mo5040b(Class cls, AbstractC2585a abstractC2585a) {
        return C0978e0.m5299b(this, cls, abstractC2585a);
    }
}
