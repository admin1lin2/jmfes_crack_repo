package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2681c;

/* renamed from: kotlin.coroutines.jvm.internal.b */
/* loaded from: classes.dex */
public final class C2691b implements InterfaceC2681c<Object> {

    /* renamed from: c */
    public static final C2691b f12431c = new C2691b();

    private C2691b() {
    }

    @Override // kotlin.coroutines.InterfaceC2681c
    public CoroutineContext getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // kotlin.coroutines.InterfaceC2681c
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
