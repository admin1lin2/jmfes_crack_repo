package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.C2704f;

/* renamed from: kotlinx.coroutines.w */
/* loaded from: classes.dex */
public class C2897w {

    /* renamed from: b */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f12754b = AtomicIntegerFieldUpdater.newUpdater(C2897w.class, "_handled");
    private volatile /* synthetic */ int _handled;

    /* renamed from: a */
    public final Throwable f12755a;

    public C2897w(Throwable th, boolean z5) {
        this.f12755a = th;
        this._handled = z5 ? 1 : 0;
    }

    public /* synthetic */ C2897w(Throwable th, boolean z5, int i6, C2704f c2704f) {
        this(th, (i6 & 2) != 0 ? false : z5);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    /* renamed from: a */
    public final boolean m14949a() {
        return this._handled;
    }

    /* renamed from: b */
    public final boolean m14950b() {
        return f12754b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return C2799g0.m14565a(this) + '[' + this.f12755a + ']';
    }
}
