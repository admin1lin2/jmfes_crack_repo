package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.C0976d0;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.C2706h;
import p065j0.AbstractC2585a;
import p114q0.C3277c;
import p114q0.InterfaceC3279e;

/* renamed from: androidx.lifecycle.a0 */
/* loaded from: classes.dex */
public final class C0970a0 extends C0976d0.d implements C0976d0.b {

    /* renamed from: a */
    private Application f4327a;

    /* renamed from: b */
    private final C0976d0.b f4328b;

    /* renamed from: c */
    private Bundle f4329c;

    /* renamed from: d */
    private Lifecycle f4330d;

    /* renamed from: e */
    private C3277c f4331e;

    public C0970a0() {
        this.f4328b = new C0976d0.a();
    }

    @SuppressLint({"LambdaLast"})
    public C0970a0(Application application, InterfaceC3279e owner, Bundle bundle) {
        C2706h.m14205f(owner, "owner");
        this.f4331e = owner.mo202d();
        this.f4330d = owner.mo200a();
        this.f4329c = bundle;
        this.f4327a = application;
        this.f4328b = application != null ? C0976d0.a.f4347e.m5294b(application) : new C0976d0.a();
    }

    @Override // androidx.lifecycle.C0976d0.b
    /* renamed from: a */
    public <T extends AbstractC0974c0> T mo5039a(Class<T> modelClass) {
        C2706h.m14205f(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return (T) m5266d(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.C0976d0.b
    /* renamed from: b */
    public <T extends AbstractC0974c0> T mo5040b(Class<T> modelClass, AbstractC2585a extras) {
        C2706h.m14205f(modelClass, "modelClass");
        C2706h.m14205f(extras, "extras");
        String str = (String) extras.mo13764a(C0976d0.c.f4354c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.mo13764a(SavedStateHandleSupport.f4312a) == null || extras.mo13764a(SavedStateHandleSupport.f4313b) == null) {
            if (this.f4330d != null) {
                return (T) m5266d(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.mo13764a(C0976d0.a.f4349g);
        boolean isAssignableFrom = C0971b.class.isAssignableFrom(modelClass);
        Constructor m5269c = C0972b0.m5269c(modelClass, (!isAssignableFrom || application == null) ? C0972b0.f4333b : C0972b0.f4332a);
        return m5269c == null ? (T) this.f4328b.mo5040b(modelClass, extras) : (!isAssignableFrom || application == null) ? (T) C0972b0.m5270d(modelClass, m5269c, SavedStateHandleSupport.m5255a(extras)) : (T) C0972b0.m5270d(modelClass, m5269c, application, SavedStateHandleSupport.m5255a(extras));
    }

    @Override // androidx.lifecycle.C0976d0.d
    /* renamed from: c */
    public void mo5264c(AbstractC0974c0 viewModel) {
        C2706h.m14205f(viewModel, "viewModel");
        Lifecycle lifecycle = this.f4330d;
        if (lifecycle != null) {
            LegacySavedStateHandleController.m5217a(viewModel, this.f4331e, lifecycle);
        }
    }

    /* renamed from: d */
    public final <T extends AbstractC0974c0> T m5266d(String key, Class<T> modelClass) {
        T t5;
        Application application;
        C2706h.m14205f(key, "key");
        C2706h.m14205f(modelClass, "modelClass");
        if (this.f4330d == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = C0971b.class.isAssignableFrom(modelClass);
        Constructor m5269c = C0972b0.m5269c(modelClass, (!isAssignableFrom || this.f4327a == null) ? C0972b0.f4333b : C0972b0.f4332a);
        if (m5269c == null) {
            return this.f4327a != null ? (T) this.f4328b.mo5039a(modelClass) : (T) C0976d0.c.f4352a.m5297a().mo5039a(modelClass);
        }
        SavedStateHandleController m5218b = LegacySavedStateHandleController.m5218b(this.f4331e, this.f4330d, key, this.f4329c);
        if (!isAssignableFrom || (application = this.f4327a) == null) {
            C1003y m5253i = m5218b.m5253i();
            C2706h.m14204e(m5253i, "controller.handle");
            t5 = (T) C0972b0.m5270d(modelClass, m5269c, m5253i);
        } else {
            C2706h.m14202c(application);
            C1003y m5253i2 = m5218b.m5253i();
            C2706h.m14204e(m5253i2, "controller.handle");
            t5 = (T) C0972b0.m5270d(modelClass, m5269c, application, m5253i2);
        }
        t5.m5282f("androidx.lifecycle.savedstate.vm.tag", m5218b);
        return t5;
    }
}
