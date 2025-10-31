package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import kotlin.collections.C2658i;
import kotlin.jvm.internal.C2706h;

/* renamed from: okhttp3.r */
/* loaded from: classes.dex */
public interface InterfaceC3110r {

    /* renamed from: a */
    public static final a f13708a = a.f13710a;

    /* renamed from: b */
    public static final InterfaceC3110r f13709b = new a.C3541a();

    /* renamed from: okhttp3.r$a */
    public static final class a {

        /* renamed from: a */
        static final /* synthetic */ a f13710a = new a();

        /* renamed from: okhttp3.r$a$a, reason: collision with other inner class name */
        private static final class C3541a implements InterfaceC3110r {
            @Override // okhttp3.InterfaceC3110r
            /* renamed from: a */
            public List<InetAddress> mo15775a(String hostname) {
                List<InetAddress> m14045v;
                C2706h.m14205f(hostname, "hostname");
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(hostname);
                    C2706h.m14204e(allByName, "getAllByName(hostname)");
                    m14045v = C2658i.m14045v(allByName);
                    return m14045v;
                } catch (NullPointerException e6) {
                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of " + hostname);
                    unknownHostException.initCause(e6);
                    throw unknownHostException;
                }
            }
        }

        private a() {
        }
    }

    /* renamed from: a */
    List<InetAddress> mo15775a(String str);
}
