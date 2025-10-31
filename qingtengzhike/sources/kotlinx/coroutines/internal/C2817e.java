package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.InterfaceC2769e0;

/* renamed from: kotlinx.coroutines.internal.e */
/* loaded from: classes.dex */
public final class C2817e implements InterfaceC2769e0 {

    /* renamed from: c */
    private final CoroutineContext f12613c;

    public C2817e(CoroutineContext coroutineContext) {
        this.f12613c = coroutineContext;
    }

    @Override // kotlinx.coroutines.InterfaceC2769e0
    /* renamed from: e */
    public CoroutineContext mo5224e() {
        return this.f12613c;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + mo5224e() + ')';
    }
}
