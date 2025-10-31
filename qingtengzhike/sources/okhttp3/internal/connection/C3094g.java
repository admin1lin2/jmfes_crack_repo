package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C2706h;
import okhttp3.C3079c0;

/* renamed from: okhttp3.internal.connection.g */
/* loaded from: classes.dex */
public final class C3094g {

    /* renamed from: a */
    private final Set<C3079c0> f13528a = new LinkedHashSet();

    /* renamed from: a */
    public final synchronized void m15558a(C3079c0 route) {
        C2706h.m14205f(route, "route");
        this.f13528a.remove(route);
    }

    /* renamed from: b */
    public final synchronized void m15559b(C3079c0 failedRoute) {
        C2706h.m14205f(failedRoute, "failedRoute");
        this.f13528a.add(failedRoute);
    }

    /* renamed from: c */
    public final synchronized boolean m15560c(C3079c0 route) {
        C2706h.m14205f(route, "route");
        return this.f13528a.contains(route);
    }
}
