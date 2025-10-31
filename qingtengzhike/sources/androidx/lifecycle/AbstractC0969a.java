package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.C0976d0;
import p065j0.AbstractC2585a;
import p114q0.C3277c;
import p114q0.InterfaceC3279e;

/* renamed from: androidx.lifecycle.a */
/* loaded from: classes.dex */
public abstract class AbstractC0969a extends C0976d0.d implements C0976d0.b {

    /* renamed from: a */
    private C3277c f4324a;

    /* renamed from: b */
    private Lifecycle f4325b;

    /* renamed from: c */
    private Bundle f4326c;

    @SuppressLint({"LambdaLast"})
    public AbstractC0969a(InterfaceC3279e interfaceC3279e, Bundle bundle) {
        this.f4324a = interfaceC3279e.mo202d();
        this.f4325b = interfaceC3279e.mo200a();
        this.f4326c = bundle;
    }

    /* renamed from: d */
    private <T extends AbstractC0974c0> T m5263d(String str, Class<T> cls) {
        SavedStateHandleController m5218b = LegacySavedStateHandleController.m5218b(this.f4324a, this.f4325b, str, this.f4326c);
        T t5 = (T) mo5265e(str, cls, m5218b.m5253i());
        t5.m5282f("androidx.lifecycle.savedstate.vm.tag", m5218b);
        return t5;
    }

    @Override // androidx.lifecycle.C0976d0.b
    /* renamed from: a */
    public final <T extends AbstractC0974c0> T mo5039a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        if (this.f4325b != null) {
            return (T) m5263d(canonicalName, cls);
        }
        throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.C0976d0.b
    /* renamed from: b */
    public final <T extends AbstractC0974c0> T mo5040b(Class<T> cls, AbstractC2585a abstractC2585a) {
        String str = (String) abstractC2585a.mo13764a(C0976d0.c.f4354c);
        if (str != null) {
            return this.f4324a != null ? (T) m5263d(str, cls) : (T) mo5265e(str, cls, SavedStateHandleSupport.m5255a(abstractC2585a));
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @Override // androidx.lifecycle.C0976d0.d
    /* renamed from: c */
    public void mo5264c(AbstractC0974c0 abstractC0974c0) {
        C3277c c3277c = this.f4324a;
        if (c3277c != null) {
            LegacySavedStateHandleController.m5217a(abstractC0974c0, c3277c, this.f4325b);
        }
    }

    /* renamed from: e */
    protected abstract <T extends AbstractC0974c0> T mo5265e(String str, Class<T> cls, C1003y c1003y);
}
