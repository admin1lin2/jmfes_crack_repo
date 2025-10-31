package p035e5;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.Protocol;

/* renamed from: e5.h */
/* loaded from: classes.dex */
public final class C2422h extends C2427m {

    /* renamed from: i */
    public static final b f11757i = new b(null);

    /* renamed from: d */
    private final Method f11758d;

    /* renamed from: e */
    private final Method f11759e;

    /* renamed from: f */
    private final Method f11760f;

    /* renamed from: g */
    private final Class<?> f11761g;

    /* renamed from: h */
    private final Class<?> f11762h;

    /* renamed from: e5.h$a */
    private static final class a implements InvocationHandler {

        /* renamed from: a */
        private final List<String> f11763a;

        /* renamed from: b */
        private boolean f11764b;

        /* renamed from: c */
        private String f11765c;

        public a(List<String> protocols) {
            C2706h.m14205f(protocols, "protocols");
            this.f11763a = protocols;
        }

        /* renamed from: a */
        public final String m13193a() {
            return this.f11765c;
        }

        /* renamed from: b */
        public final boolean m13194b() {
            return this.f11764b;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method method, Object[] objArr) {
            C2706h.m14205f(proxy, "proxy");
            C2706h.m14205f(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (C2706h.m14200a(name, "supports") && C2706h.m14200a(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (C2706h.m14200a(name, "unsupported") && C2706h.m14200a(Void.TYPE, returnType)) {
                this.f11764b = true;
                return null;
            }
            if (C2706h.m14200a(name, "protocols")) {
                if (objArr.length == 0) {
                    return this.f11763a;
                }
            }
            if ((C2706h.m14200a(name, "selectProtocol") || C2706h.m14200a(name, "select")) && C2706h.m14200a(String.class, returnType) && objArr.length == 1) {
                Object obj = objArr[0];
                if (obj instanceof List) {
                    C2706h.m14203d(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    List list = (List) obj;
                    int size = list.size();
                    if (size >= 0) {
                        int i6 = 0;
                        while (true) {
                            Object obj2 = list.get(i6);
                            C2706h.m14203d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj2;
                            if (!this.f11763a.contains(str)) {
                                if (i6 == size) {
                                    break;
                                }
                                i6++;
                            } else {
                                this.f11765c = str;
                                return str;
                            }
                        }
                    }
                    String str2 = this.f11763a.get(0);
                    this.f11765c = str2;
                    return str2;
                }
            }
            if ((!C2706h.m14200a(name, "protocolSelected") && !C2706h.m14200a(name, "selected")) || objArr.length != 1) {
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            }
            Object obj3 = objArr[0];
            C2706h.m14203d(obj3, "null cannot be cast to non-null type kotlin.String");
            this.f11765c = (String) obj3;
            return null;
        }
    }

    /* renamed from: e5.h$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C2427m m13195a() {
            String jvmVersion = System.getProperty("java.specification.version", "unknown");
            try {
                C2706h.m14204e(jvmVersion, "jvmVersion");
                if (Integer.parseInt(jvmVersion) >= 9) {
                    return null;
                }
            } catch (NumberFormatException unused) {
            }
            try {
                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                Class<?> clientProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                Class<?> serverProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                Method putMethod = cls.getMethod("put", SSLSocket.class, cls2);
                Method getMethod = cls.getMethod("get", SSLSocket.class);
                Method removeMethod = cls.getMethod("remove", SSLSocket.class);
                C2706h.m14204e(putMethod, "putMethod");
                C2706h.m14204e(getMethod, "getMethod");
                C2706h.m14204e(removeMethod, "removeMethod");
                C2706h.m14204e(clientProviderClass, "clientProviderClass");
                C2706h.m14204e(serverProviderClass, "serverProviderClass");
                return new C2422h(putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }
    }

    public C2422h(Method putMethod, Method getMethod, Method removeMethod, Class<?> clientProviderClass, Class<?> serverProviderClass) {
        C2706h.m14205f(putMethod, "putMethod");
        C2706h.m14205f(getMethod, "getMethod");
        C2706h.m14205f(removeMethod, "removeMethod");
        C2706h.m14205f(clientProviderClass, "clientProviderClass");
        C2706h.m14205f(serverProviderClass, "serverProviderClass");
        this.f11758d = putMethod;
        this.f11759e = getMethod;
        this.f11760f = removeMethod;
        this.f11761g = clientProviderClass;
        this.f11762h = serverProviderClass;
    }

    @Override // p035e5.C2427m
    /* renamed from: b */
    public void mo13192b(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
        try {
            this.f11760f.invoke(null, sslSocket);
        } catch (IllegalAccessException e6) {
            throw new AssertionError("failed to remove ALPN", e6);
        } catch (InvocationTargetException e7) {
            throw new AssertionError("failed to remove ALPN", e7);
        }
    }

    @Override // p035e5.C2427m
    /* renamed from: e */
    public void mo13168e(SSLSocket sslSocket, String str, List<? extends Protocol> protocols) {
        C2706h.m14205f(sslSocket, "sslSocket");
        C2706h.m14205f(protocols, "protocols");
        try {
            this.f11758d.invoke(null, sslSocket, Proxy.newProxyInstance(C2427m.class.getClassLoader(), new Class[]{this.f11761g, this.f11762h}, new a(C2427m.f11771a.m13214b(protocols))));
        } catch (IllegalAccessException e6) {
            throw new AssertionError("failed to set ALPN", e6);
        } catch (InvocationTargetException e7) {
            throw new AssertionError("failed to set ALPN", e7);
        }
    }

    @Override // p035e5.C2427m
    /* renamed from: g */
    public String mo13169g(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f11759e.invoke(null, sslSocket));
            C2706h.m14203d(invocationHandler, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            a aVar = (a) invocationHandler;
            if (!aVar.m13194b() && aVar.m13193a() == null) {
                C2427m.m13205k(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                return null;
            }
            if (aVar.m13194b()) {
                return null;
            }
            return aVar.m13193a();
        } catch (IllegalAccessException e6) {
            throw new AssertionError("failed to get ALPN selected protocol", e6);
        } catch (InvocationTargetException e7) {
            throw new AssertionError("failed to get ALPN selected protocol", e7);
        }
    }
}
