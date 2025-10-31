package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C2706h;
import okhttp3.internal.connection.C3093f;
import p006a5.C0027e;

/* renamed from: okhttp3.j */
/* loaded from: classes.dex */
public final class C3102j {

    /* renamed from: a */
    private final C3093f f13667a;

    public C3102j() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3102j(int i6, long j6, TimeUnit timeUnit) {
        this(new C3093f(C0027e.f165i, i6, j6, timeUnit));
        C2706h.m14205f(timeUnit, "timeUnit");
    }

    public C3102j(C3093f delegate) {
        C2706h.m14205f(delegate, "delegate");
        this.f13667a = delegate;
    }

    /* renamed from: a */
    public final C3093f m15732a() {
        return this.f13667a;
    }
}
