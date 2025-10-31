package p136t4;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.C2843j1;
import kotlinx.coroutines.C2857o0;

/* renamed from: t4.a */
/* loaded from: classes.dex */
public final class C3366a extends AbstractC3367b {
    private volatile C3366a _immediate;

    /* renamed from: f */
    private final Handler f14298f;

    /* renamed from: g */
    private final String f14299g;

    /* renamed from: h */
    private final boolean f14300h;

    /* renamed from: i */
    private final C3366a f14301i;

    public C3366a(Handler handler, String str) {
        this(handler, str, false);
    }

    public /* synthetic */ C3366a(Handler handler, String str, int i6, C2704f c2704f) {
        this(handler, (i6 & 2) != 0 ? null : str);
    }

    private C3366a(Handler handler, String str, boolean z5) {
        super(null);
        this.f14298f = handler;
        this.f14299g = str;
        this.f14300h = z5;
        this._immediate = z5 ? this : null;
        C3366a c3366a = this._immediate;
        if (c3366a == null) {
            c3366a = new C3366a(handler, str, true);
            this._immediate = c3366a;
        }
        this.f14301i = c3366a;
    }

    /* renamed from: I */
    private final void m16882I(CoroutineContext coroutineContext, Runnable runnable) {
        C2843j1.m14725c(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C2857o0.m14852b().mo14454D(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: D */
    public void mo14454D(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.f14298f.post(runnable)) {
            return;
        }
        m16882I(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: E */
    public boolean mo14455E(CoroutineContext coroutineContext) {
        return (this.f14300h && C2706h.m14200a(Looper.myLooper(), this.f14298f.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.AbstractC2861p1
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public C3366a mo14713G() {
        return this.f14301i;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C3366a) && ((C3366a) obj).f14298f == this.f14298f;
    }

    public int hashCode() {
        return System.identityHashCode(this.f14298f);
    }

    @Override // kotlinx.coroutines.AbstractC2861p1, kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        String m14855H = m14855H();
        if (m14855H != null) {
            return m14855H;
        }
        String str = this.f14299g;
        if (str == null) {
            str = this.f14298f.toString();
        }
        return this.f14300h ? C2706h.m14211l(str, ".immediate") : str;
    }
}
