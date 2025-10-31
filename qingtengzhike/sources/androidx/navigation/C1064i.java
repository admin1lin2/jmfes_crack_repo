package androidx.navigation;

import android.content.Context;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.C0982g0;
import androidx.lifecycle.InterfaceC0992n;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.navigation.i */
/* loaded from: classes.dex */
public class C1064i extends NavController {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1064i(Context context) {
        super(context);
        C2706h.m14205f(context, "context");
    }

    @Override // androidx.navigation.NavController
    /* renamed from: g0 */
    public final void mo5520g0(InterfaceC0992n owner) {
        C2706h.m14205f(owner, "owner");
        super.mo5520g0(owner);
    }

    @Override // androidx.navigation.NavController
    /* renamed from: h0 */
    public final void mo5521h0(OnBackPressedDispatcher dispatcher) {
        C2706h.m14205f(dispatcher, "dispatcher");
        super.mo5521h0(dispatcher);
    }

    @Override // androidx.navigation.NavController
    /* renamed from: i0 */
    public final void mo5522i0(C0982g0 viewModelStore) {
        C2706h.m14205f(viewModelStore, "viewModelStore");
        super.mo5522i0(viewModelStore);
    }

    @Override // androidx.navigation.NavController
    /* renamed from: s */
    public final void mo5526s(boolean z5) {
        super.mo5526s(z5);
    }
}
