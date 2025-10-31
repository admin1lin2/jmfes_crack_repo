package kotlinx.coroutines.internal;

import kotlin.KotlinNothingValueException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.AbstractC2861p1;
import kotlinx.coroutines.InterfaceC2842j0;

/* renamed from: kotlinx.coroutines.internal.t */
/* loaded from: classes.dex */
final class C2834t extends AbstractC2861p1 implements InterfaceC2842j0 {

    /* renamed from: f */
    private final Throwable f12648f;

    /* renamed from: g */
    private final String f12649g;

    public C2834t(Throwable th, String str) {
        this.f12648f = th;
        this.f12649g = str;
    }

    /* renamed from: J */
    private final Void m14712J() {
        String m14211l;
        if (this.f12648f == null) {
            C2833s.m14710d();
            throw new KotlinNothingValueException();
        }
        String str = this.f12649g;
        String str2 = "";
        if (str != null && (m14211l = C2706h.m14211l(". ", str)) != null) {
            str2 = m14211l;
        }
        throw new IllegalStateException(C2706h.m14211l("Module with the Main dispatcher had failed to initialize", str2), this.f12648f);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: E */
    public boolean mo14455E(CoroutineContext coroutineContext) {
        m14712J();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.AbstractC2861p1
    /* renamed from: G */
    public AbstractC2861p1 mo14713G() {
        return this;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public Void mo14454D(CoroutineContext coroutineContext, Runnable runnable) {
        m14712J();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.AbstractC2861p1, kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Dispatchers.Main[missing");
        Throwable th = this.f12648f;
        sb.append(th != null ? C2706h.m14211l(", cause=", th) : "");
        sb.append(']');
        return sb.toString();
    }
}
