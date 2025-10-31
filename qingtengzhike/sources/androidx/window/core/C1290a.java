package androidx.window.core;

import android.util.Log;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.window.core.a */
/* loaded from: classes.dex */
public final class C1290a implements InterfaceC1294e {

    /* renamed from: a */
    public static final C1290a f5927a = new C1290a();

    private C1290a() {
    }

    @Override // androidx.window.core.InterfaceC1294e
    /* renamed from: a */
    public void mo7307a(String tag, String message) {
        C2706h.m14205f(tag, "tag");
        C2706h.m14205f(message, "message");
        Log.d(tag, message);
    }
}
