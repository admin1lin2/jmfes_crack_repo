package p042f5;

import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p035e5.C2427m;

/* renamed from: f5.n */
/* loaded from: classes.dex */
public final class C2463n extends C2457h {

    /* renamed from: j */
    public static final a f11855j = new a(null);

    /* renamed from: h */
    private final Class<? super SSLSocketFactory> f11856h;

    /* renamed from: i */
    private final Class<?> f11857i;

    /* renamed from: f5.n$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ InterfaceC2462m m13308b(a aVar, String str, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return aVar.m13309a(str);
        }

        /* renamed from: a */
        public final InterfaceC2462m m13309a(String packageName) {
            C2706h.m14205f(packageName, "packageName");
            try {
                Class<?> cls = Class.forName(packageName + ".OpenSSLSocketImpl");
                C2706h.m14203d(cls, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocket>");
                Class<?> cls2 = Class.forName(packageName + ".OpenSSLSocketFactoryImpl");
                C2706h.m14203d(cls2, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocketFactory>");
                Class<?> paramsClass = Class.forName(packageName + ".SSLParametersImpl");
                C2706h.m14204e(paramsClass, "paramsClass");
                return new C2463n(cls, cls2, paramsClass);
            } catch (Exception e6) {
                C2427m.f11771a.m13216g().m13206j("unable to load android socket classes", 5, e6);
                return null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2463n(Class<? super SSLSocket> sslSocketClass, Class<? super SSLSocketFactory> sslSocketFactoryClass, Class<?> paramClass) {
        super(sslSocketClass);
        C2706h.m14205f(sslSocketClass, "sslSocketClass");
        C2706h.m14205f(sslSocketFactoryClass, "sslSocketFactoryClass");
        C2706h.m14205f(paramClass, "paramClass");
        this.f11856h = sslSocketFactoryClass;
        this.f11857i = paramClass;
    }
}
