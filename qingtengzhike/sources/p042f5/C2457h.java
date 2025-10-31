package p042f5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2734d;
import kotlin.text.C2749s;
import okhttp3.Protocol;
import p035e5.C2419e;
import p035e5.C2427m;
import p042f5.C2461l;

/* renamed from: f5.h */
/* loaded from: classes.dex */
public class C2457h implements InterfaceC2462m {

    /* renamed from: f */
    public static final a f11837f;

    /* renamed from: g */
    private static final C2461l.a f11838g;

    /* renamed from: a */
    private final Class<? super SSLSocket> f11839a;

    /* renamed from: b */
    private final Method f11840b;

    /* renamed from: c */
    private final Method f11841c;

    /* renamed from: d */
    private final Method f11842d;

    /* renamed from: e */
    private final Method f11843e;

    /* renamed from: f5.h$a */
    public static final class a {

        /* renamed from: f5.h$a$a, reason: collision with other inner class name */
        public static final class C3532a implements C2461l.a {

            /* renamed from: a */
            final /* synthetic */ String f11844a;

            C3532a(String str) {
                this.f11844a = str;
            }

            @Override // p042f5.C2461l.a
            /* renamed from: a */
            public boolean mo13298a(SSLSocket sslSocket) {
                C2706h.m14205f(sslSocket, "sslSocket");
                String name = sslSocket.getClass().getName();
                C2706h.m14204e(name, "sslSocket.javaClass.name");
                return C2749s.m14431C(name, this.f11844a + '.', false, 2, null);
            }

            @Override // p042f5.C2461l.a
            /* renamed from: b */
            public InterfaceC2462m mo13299b(SSLSocket sslSocket) {
                C2706h.m14205f(sslSocket, "sslSocket");
                return C2457h.f11837f.m13295b(sslSocket.getClass());
            }
        }

        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final C2457h m13295b(Class<? super SSLSocket> cls) {
            Class<? super SSLSocket> cls2 = cls;
            while (cls2 != null && !C2706h.m14200a(cls2.getSimpleName(), "OpenSSLSocketImpl")) {
                cls2 = cls2.getSuperclass();
                if (cls2 == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            C2706h.m14202c(cls2);
            return new C2457h(cls2);
        }

        /* renamed from: c */
        public final C2461l.a m13296c(String packageName) {
            C2706h.m14205f(packageName, "packageName");
            return new C3532a(packageName);
        }

        /* renamed from: d */
        public final C2461l.a m13297d() {
            return C2457h.f11838g;
        }
    }

    static {
        a aVar = new a(null);
        f11837f = aVar;
        f11838g = aVar.m13296c("com.google.android.gms.org.conscrypt");
    }

    public C2457h(Class<? super SSLSocket> sslSocketClass) {
        C2706h.m14205f(sslSocketClass, "sslSocketClass");
        this.f11839a = sslSocketClass;
        Method declaredMethod = sslSocketClass.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        C2706h.m14204e(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f11840b = declaredMethod;
        this.f11841c = sslSocketClass.getMethod("setHostname", String.class);
        this.f11842d = sslSocketClass.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f11843e = sslSocketClass.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: a */
    public boolean mo13279a(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
        return this.f11839a.isInstance(sslSocket);
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: b */
    public String mo13280b(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
        if (!mo13279a(sslSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f11842d.invoke(sslSocket, new Object[0]);
            if (bArr != null) {
                return new String(bArr, C2734d.f12502b);
            }
            return null;
        } catch (IllegalAccessException e6) {
            throw new AssertionError(e6);
        } catch (InvocationTargetException e7) {
            Throwable cause = e7.getCause();
            if ((cause instanceof NullPointerException) && C2706h.m14200a(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e7);
        }
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: c */
    public boolean mo13281c() {
        return C2419e.f11744f.m13180b();
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: d */
    public void mo13282d(SSLSocket sslSocket, String str, List<? extends Protocol> protocols) {
        C2706h.m14205f(sslSocket, "sslSocket");
        C2706h.m14205f(protocols, "protocols");
        if (mo13279a(sslSocket)) {
            try {
                this.f11840b.invoke(sslSocket, Boolean.TRUE);
                if (str != null) {
                    this.f11841c.invoke(sslSocket, str);
                }
                this.f11843e.invoke(sslSocket, C2427m.f11771a.m13215c(protocols));
            } catch (IllegalAccessException e6) {
                throw new AssertionError(e6);
            } catch (InvocationTargetException e7) {
                throw new AssertionError(e7);
            }
        }
    }
}
