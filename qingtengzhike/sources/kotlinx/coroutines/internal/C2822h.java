package kotlinx.coroutines.internal;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import kotlin.collections.C2663n;
import kotlin.collections.C2667r;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import kotlin.text.StringsKt__StringsKt;
import p041f4.C2443b;
import p083l4.C2941a;

/* renamed from: kotlinx.coroutines.internal.h */
/* loaded from: classes.dex */
public final class C2822h {

    /* renamed from: a */
    public static final C2822h f12625a = new C2822h();

    private C2822h() {
    }

    /* renamed from: a */
    private final <S> S m14672a(String str, ClassLoader classLoader, Class<S> cls) {
        Class<?> cls2 = Class.forName(str, false, classLoader);
        if (cls.isAssignableFrom(cls2)) {
            return cls.cast(cls2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
        }
        throw new IllegalArgumentException(("Expected service of class " + cls + ", but found " + cls2).toString());
    }

    /* renamed from: b */
    private final <S> List<S> m14673b(Class<S> cls, ClassLoader classLoader) {
        try {
            return m14677d(cls, classLoader);
        } catch (Throwable unused) {
            return C2670u.m14134X(ServiceLoader.load(cls, classLoader));
        }
    }

    /* renamed from: e */
    private final List<String> m14674e(URL url) {
        BufferedReader bufferedReader;
        String m14361u0;
        String m14366z0;
        String m14361u02;
        String url2 = url.toString();
        if (!C2749s.m14431C(url2, "jar", false, 2, null)) {
            bufferedReader = new BufferedReader(new InputStreamReader(url.openStream()));
            try {
                List<String> m14675f = f12625a.m14675f(bufferedReader);
                C2941a.m15101a(bufferedReader, null);
                return m14675f;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                }
            }
        }
        m14361u0 = StringsKt__StringsKt.m14361u0(url2, "jar:file:", null, 2, null);
        m14366z0 = StringsKt__StringsKt.m14366z0(m14361u0, '!', null, 2, null);
        m14361u02 = StringsKt__StringsKt.m14361u0(url2, "!/", null, 2, null);
        JarFile jarFile = new JarFile(m14366z0, false);
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(jarFile.getInputStream(new ZipEntry(m14361u02)), "UTF-8"));
            try {
                List<String> m14675f2 = f12625a.m14675f(bufferedReader);
                C2941a.m15101a(bufferedReader, null);
                jarFile.close();
                return m14675f2;
            } finally {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    jarFile.close();
                    throw th3;
                } catch (Throwable th4) {
                    C2443b.m13273a(th2, th4);
                    throw th2;
                }
            }
        }
    }

    /* renamed from: f */
    private final List<String> m14675f(BufferedReader bufferedReader) {
        String m14316A0;
        CharSequence m14317B0;
        boolean z5;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return C2670u.m14134X(linkedHashSet);
            }
            m14316A0 = StringsKt__StringsKt.m14316A0(readLine, "#", null, 2, null);
            m14317B0 = StringsKt__StringsKt.m14317B0(m14316A0);
            String obj = m14317B0.toString();
            int i6 = 0;
            while (true) {
                if (i6 >= obj.length()) {
                    z5 = true;
                    break;
                }
                char charAt = obj.charAt(i6);
                i6++;
                if (!(charAt == '.' || Character.isJavaIdentifierPart(charAt))) {
                    z5 = false;
                    break;
                }
            }
            if (!z5) {
                throw new IllegalArgumentException(C2706h.m14211l("Illegal service provider class name: ", obj).toString());
            }
            if (obj.length() > 0) {
                linkedHashSet.add(obj);
            }
        }
    }

    /* renamed from: c */
    public final List<InterfaceC2831q> m14676c() {
        InterfaceC2831q interfaceC2831q;
        if (!C2823i.m14678a()) {
            return m14673b(InterfaceC2831q.class, InterfaceC2831q.class.getClassLoader());
        }
        try {
            ArrayList arrayList = new ArrayList(2);
            InterfaceC2831q interfaceC2831q2 = null;
            try {
                interfaceC2831q = (InterfaceC2831q) InterfaceC2831q.class.cast(Class.forName("kotlinx.coroutines.android.AndroidDispatcherFactory", true, InterfaceC2831q.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused) {
                interfaceC2831q = null;
            }
            if (interfaceC2831q != null) {
                arrayList.add(interfaceC2831q);
            }
            try {
                interfaceC2831q2 = (InterfaceC2831q) InterfaceC2831q.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, InterfaceC2831q.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused2) {
            }
            if (interfaceC2831q2 == null) {
                return arrayList;
            }
            arrayList.add(interfaceC2831q2);
            return arrayList;
        } catch (Throwable unused3) {
            return m14673b(InterfaceC2831q.class, InterfaceC2831q.class.getClassLoader());
        }
    }

    /* renamed from: d */
    public final <S> List<S> m14677d(Class<S> cls, ClassLoader classLoader) {
        Set m14138b0;
        ArrayList list = Collections.list(classLoader.getResources(C2706h.m14211l("META-INF/services/", cls.getName())));
        C2706h.m14204e(list, "list(this)");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2667r.m14103r(arrayList, f12625a.m14674e((URL) it.next()));
        }
        m14138b0 = C2670u.m14138b0(arrayList);
        if (!(!m14138b0.isEmpty())) {
            throw new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString());
        }
        ArrayList arrayList2 = new ArrayList(C2663n.m14101p(m14138b0, 10));
        Iterator it2 = m14138b0.iterator();
        while (it2.hasNext()) {
            arrayList2.add(f12625a.m14672a((String) it2.next(), classLoader, cls));
        }
        return arrayList2;
    }
}
