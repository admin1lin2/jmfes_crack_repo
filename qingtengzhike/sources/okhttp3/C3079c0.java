package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.jvm.internal.C2706h;

/* renamed from: okhttp3.c0 */
/* loaded from: classes.dex */
public final class C3079c0 {

    /* renamed from: a */
    private final C3074a f13294a;

    /* renamed from: b */
    private final Proxy f13295b;

    /* renamed from: c */
    private final InetSocketAddress f13296c;

    public C3079c0(C3074a address, Proxy proxy, InetSocketAddress socketAddress) {
        C2706h.m14205f(address, "address");
        C2706h.m14205f(proxy, "proxy");
        C2706h.m14205f(socketAddress, "socketAddress");
        this.f13294a = address;
        this.f13295b = proxy;
        this.f13296c = socketAddress;
    }

    /* renamed from: a */
    public final C3074a m15419a() {
        return this.f13294a;
    }

    /* renamed from: b */
    public final Proxy m15420b() {
        return this.f13295b;
    }

    /* renamed from: c */
    public final boolean m15421c() {
        return this.f13294a.m15373k() != null && this.f13295b.type() == Proxy.Type.HTTP;
    }

    /* renamed from: d */
    public final InetSocketAddress m15422d() {
        return this.f13296c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3079c0) {
            C3079c0 c3079c0 = (C3079c0) obj;
            if (C2706h.m14200a(c3079c0.f13294a, this.f13294a) && C2706h.m14200a(c3079c0.f13295b, this.f13295b) && C2706h.m14200a(c3079c0.f13296c, this.f13296c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f13294a.hashCode()) * 31) + this.f13295b.hashCode()) * 31) + this.f13296c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f13296c + '}';
    }
}
