package p160x4;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.collections.AbstractC2672w;
import kotlin.collections.C2644a0;
import kotlin.collections.C2658i;
import kotlin.collections.C2662m;
import kotlin.collections.C2663n;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2700b;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.C2710l;
import kotlin.text.C2734d;
import kotlin.text.C2749s;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.AbstractC3077b0;
import okhttp3.AbstractC3111s;
import okhttp3.AbstractC3118z;
import okhttp3.C3075a0;
import okhttp3.C3112t;
import okhttp3.C3113u;
import okhttp3.C3116x;
import okhttp3.InterfaceC3081e;
import okio.ByteString;
import p028d5.C2390a;
import p041f4.C2443b;
import p063i5.C2557c;
import p063i5.C2569o;
import p063i5.C2578x;
import p063i5.InterfaceC2558d;
import p063i5.InterfaceC2559e;
import p063i5.InterfaceC2577w;
import p124r4.C3305c;
import p124r4.C3308f;

/* renamed from: x4.d */
/* loaded from: classes.dex */
public final class C3479d {

    /* renamed from: a */
    public static final byte[] f14473a;

    /* renamed from: b */
    public static final C3112t f14474b = C3112t.f13713f.m15823g(new String[0]);

    /* renamed from: c */
    public static final AbstractC3077b0 f14475c;

    /* renamed from: d */
    public static final AbstractC3118z f14476d;

    /* renamed from: e */
    private static final C2569o f14477e;

    /* renamed from: f */
    public static final TimeZone f14478f;

    /* renamed from: g */
    private static final Regex f14479g;

    /* renamed from: h */
    public static final boolean f14480h;

    /* renamed from: i */
    public static final String f14481i;

    static {
        String m14347g0;
        String m14348h0;
        byte[] bArr = new byte[0];
        f14473a = bArr;
        f14475c = AbstractC3077b0.a.m15416c(AbstractC3077b0.f13290c, bArr, null, 1, null);
        f14476d = AbstractC3118z.a.m15979c(AbstractC3118z.f13816a, bArr, null, 0, 0, 7, null);
        C2569o.a aVar = C2569o.f12166g;
        ByteString.C3119a c3119a = ByteString.Companion;
        f14477e = aVar.m13743d(c3119a.m15987b("efbbbf"), c3119a.m15987b("feff"), c3119a.m15987b("fffe"), c3119a.m15987b("0000ffff"), c3119a.m15987b("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        C2706h.m14202c(timeZone);
        f14478f = timeZone;
        f14479g = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f14480h = false;
        String name = C3116x.class.getName();
        C2706h.m14204e(name, "OkHttpClient::class.java.name");
        m14347g0 = StringsKt__StringsKt.m14347g0(name, "okhttp3.");
        m14348h0 = StringsKt__StringsKt.m14348h0(m14347g0, "Client");
        f14481i = m14348h0;
    }

    /* renamed from: A */
    public static final int m17125A(String str, int i6, int i7) {
        C2706h.m14205f(str, "<this>");
        int i8 = i7 - 1;
        if (i6 <= i8) {
            while (true) {
                char charAt = str.charAt(i8);
                if (!((((charAt == '\t' || charAt == '\n') || charAt == '\f') || charAt == '\r') || charAt == ' ')) {
                    return i8 + 1;
                }
                if (i8 == i6) {
                    break;
                }
                i8--;
            }
        }
        return i6;
    }

    /* renamed from: B */
    public static /* synthetic */ int m17126B(String str, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        return m17125A(str, i6, i7);
    }

    /* renamed from: C */
    public static final int m17127C(String str, int i6) {
        C2706h.m14205f(str, "<this>");
        int length = str.length();
        while (i6 < length) {
            char charAt = str.charAt(i6);
            if (charAt != ' ' && charAt != '\t') {
                return i6;
            }
            i6++;
        }
        return str.length();
    }

    /* renamed from: D */
    public static final String[] m17128D(String[] strArr, String[] other, Comparator<? super String> comparator) {
        C2706h.m14205f(strArr, "<this>");
        C2706h.m14205f(other, "other");
        C2706h.m14205f(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = other.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                if (comparator.compare(str, other[i6]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i6++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: E */
    public static final boolean m17129E(Socket socket, InterfaceC2559e source) {
        C2706h.m14205f(socket, "<this>");
        C2706h.m14205f(source, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                boolean z5 = !source.mo13690m();
                socket.setSoTimeout(soTimeout);
                return z5;
            } catch (Throwable th) {
                socket.setSoTimeout(soTimeout);
                throw th;
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    /* renamed from: F */
    public static final boolean m17130F(String name) {
        boolean m14436q;
        boolean m14436q2;
        boolean m14436q3;
        boolean m14436q4;
        C2706h.m14205f(name, "name");
        m14436q = C2749s.m14436q(name, "Authorization", true);
        if (m14436q) {
            return true;
        }
        m14436q2 = C2749s.m14436q(name, "Cookie", true);
        if (m14436q2) {
            return true;
        }
        m14436q3 = C2749s.m14436q(name, "Proxy-Authorization", true);
        if (m14436q3) {
            return true;
        }
        m14436q4 = C2749s.m14436q(name, "Set-Cookie", true);
        return m14436q4;
    }

    /* renamed from: G */
    public static final int m17131G(char c6) {
        if ('0' <= c6 && c6 < ':') {
            return c6 - '0';
        }
        char c7 = 'a';
        if (!('a' <= c6 && c6 < 'g')) {
            c7 = 'A';
            if (!('A' <= c6 && c6 < 'G')) {
                return -1;
            }
        }
        return (c6 - c7) + 10;
    }

    /* renamed from: H */
    public static final Charset m17132H(InterfaceC2559e interfaceC2559e, Charset charset) {
        Charset charset2;
        String str;
        C2706h.m14205f(interfaceC2559e, "<this>");
        C2706h.m14205f(charset, "default");
        int mo13697t = interfaceC2559e.mo13697t(f14477e);
        if (mo13697t == -1) {
            return charset;
        }
        if (mo13697t == 0) {
            charset2 = StandardCharsets.UTF_8;
            str = "UTF_8";
        } else if (mo13697t == 1) {
            charset2 = StandardCharsets.UTF_16BE;
            str = "UTF_16BE";
        } else {
            if (mo13697t != 2) {
                if (mo13697t == 3) {
                    return C2734d.f12501a.m14372a();
                }
                if (mo13697t == 4) {
                    return C2734d.f12501a.m14373b();
                }
                throw new AssertionError();
            }
            charset2 = StandardCharsets.UTF_16LE;
            str = "UTF_16LE";
        }
        C2706h.m14204e(charset2, str);
        return charset2;
    }

    /* renamed from: I */
    public static final int m17133I(InterfaceC2559e interfaceC2559e) {
        C2706h.m14205f(interfaceC2559e, "<this>");
        return m17153d(interfaceC2559e.readByte(), 255) | (m17153d(interfaceC2559e.readByte(), 255) << 16) | (m17153d(interfaceC2559e.readByte(), 255) << 8);
    }

    /* renamed from: J */
    public static final int m17134J(C2557c c2557c, byte b6) {
        C2706h.m14205f(c2557c, "<this>");
        int i6 = 0;
        while (!c2557c.mo13690m() && c2557c.m13693p(0L) == b6) {
            i6++;
            c2557c.readByte();
        }
        return i6;
    }

    /* renamed from: K */
    public static final boolean m17135K(InterfaceC2577w interfaceC2577w, int i6, TimeUnit timeUnit) {
        C2706h.m14205f(interfaceC2577w, "<this>");
        C2706h.m14205f(timeUnit, "timeUnit");
        long nanoTime = System.nanoTime();
        long mo13707c = interfaceC2577w.mo7618b().mo13709e() ? interfaceC2577w.mo7618b().mo13707c() - nanoTime : Long.MAX_VALUE;
        interfaceC2577w.mo7618b().mo13708d(Math.min(mo13707c, timeUnit.toNanos(i6)) + nanoTime);
        try {
            C2557c c2557c = new C2557c();
            while (interfaceC2577w.mo7622k(c2557c, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
                c2557c.m13682c();
            }
            C2578x mo7618b = interfaceC2577w.mo7618b();
            if (mo13707c == Long.MAX_VALUE) {
                mo7618b.mo13705a();
            } else {
                mo7618b.mo13708d(nanoTime + mo13707c);
            }
            return true;
        } catch (InterruptedIOException unused) {
            C2578x mo7618b2 = interfaceC2577w.mo7618b();
            if (mo13707c == Long.MAX_VALUE) {
                mo7618b2.mo13705a();
            } else {
                mo7618b2.mo13708d(nanoTime + mo13707c);
            }
            return false;
        } catch (Throwable th) {
            C2578x mo7618b3 = interfaceC2577w.mo7618b();
            if (mo13707c == Long.MAX_VALUE) {
                mo7618b3.mo13705a();
            } else {
                mo7618b3.mo13708d(nanoTime + mo13707c);
            }
            throw th;
        }
    }

    /* renamed from: L */
    public static final ThreadFactory m17136L(final String name, final boolean z5) {
        C2706h.m14205f(name, "name");
        return new ThreadFactory() { // from class: x4.b
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread m17137M;
                m17137M = C3479d.m17137M(name, z5, runnable);
                return m17137M;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public static final Thread m17137M(String name, boolean z5, Runnable runnable) {
        C2706h.m14205f(name, "$name");
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(z5);
        return thread;
    }

    /* renamed from: N */
    public static final List<C2390a> m17138N(C3112t c3112t) {
        C3305c m16650i;
        C2706h.m14205f(c3112t, "<this>");
        m16650i = C3308f.m16650i(0, c3112t.size());
        ArrayList arrayList = new ArrayList(C2663n.m14101p(m16650i, 10));
        Iterator<Integer> it = m16650i.iterator();
        while (it.hasNext()) {
            int nextInt = ((AbstractC2672w) it).nextInt();
            arrayList.add(new C2390a(c3112t.m15806b(nextInt), c3112t.m15808d(nextInt)));
        }
        return arrayList;
    }

    /* renamed from: O */
    public static final C3112t m17139O(List<C2390a> list) {
        C2706h.m14205f(list, "<this>");
        C3112t.a aVar = new C3112t.a();
        for (C2390a c2390a : list) {
            aVar.m15812c(c2390a.m12963a().utf8(), c2390a.m12964b().utf8());
        }
        return aVar.m15813d();
    }

    /* renamed from: P */
    public static final String m17140P(C3113u c3113u, boolean z5) {
        boolean m14322H;
        String m15831h;
        C2706h.m14205f(c3113u, "<this>");
        m14322H = StringsKt__StringsKt.m14322H(c3113u.m15831h(), ":", false, 2, null);
        if (m14322H) {
            m15831h = '[' + c3113u.m15831h() + ']';
        } else {
            m15831h = c3113u.m15831h();
        }
        if (!z5 && c3113u.m15835l() == C3113u.f13716k.m15878c(c3113u.m15839p())) {
            return m15831h;
        }
        return m15831h + ':' + c3113u.m15835l();
    }

    /* renamed from: Q */
    public static /* synthetic */ String m17141Q(C3113u c3113u, boolean z5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = false;
        }
        return m17140P(c3113u, z5);
    }

    /* renamed from: R */
    public static final <T> List<T> m17142R(List<? extends T> list) {
        C2706h.m14205f(list, "<this>");
        List<T> unmodifiableList = Collections.unmodifiableList(C2670u.m14136Z(list));
        C2706h.m14204e(unmodifiableList, "unmodifiableList(toMutableList())");
        return unmodifiableList;
    }

    /* renamed from: S */
    public static final <K, V> Map<K, V> m17143S(Map<K, ? extends V> map) {
        Map<K, V> m13981d;
        C2706h.m14205f(map, "<this>");
        if (map.isEmpty()) {
            m13981d = C2644a0.m13981d();
            return m13981d;
        }
        Map<K, V> unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        C2706h.m14204e(unmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        return unmodifiableMap;
    }

    /* renamed from: T */
    public static final long m17144T(String str, long j6) {
        C2706h.m14205f(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j6;
        }
    }

    /* renamed from: U */
    public static final int m17145U(String str, int i6) {
        if (str != null) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong > 2147483647L) {
                    return Integer.MAX_VALUE;
                }
                if (parseLong < 0) {
                    return 0;
                }
                return (int) parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        return i6;
    }

    /* renamed from: V */
    public static final String m17146V(String str, int i6, int i7) {
        C2706h.m14205f(str, "<this>");
        int m17174y = m17174y(str, i6, i7);
        String substring = str.substring(m17174y, m17125A(str, m17174y, i7));
        C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: W */
    public static /* synthetic */ String m17147W(String str, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        return m17146V(str, i6, i7);
    }

    /* renamed from: X */
    public static final Throwable m17148X(Exception exc, List<? extends Exception> suppressed) {
        C2706h.m14205f(exc, "<this>");
        C2706h.m14205f(suppressed, "suppressed");
        Iterator<? extends Exception> it = suppressed.iterator();
        while (it.hasNext()) {
            C2443b.m13273a(exc, it.next());
        }
        return exc;
    }

    /* renamed from: Y */
    public static final void m17149Y(InterfaceC2558d interfaceC2558d, int i6) {
        C2706h.m14205f(interfaceC2558d, "<this>");
        interfaceC2558d.writeByte((i6 >>> 16) & 255);
        interfaceC2558d.writeByte((i6 >>> 8) & 255);
        interfaceC2558d.writeByte(i6 & 255);
    }

    /* renamed from: c */
    public static final <E> void m17152c(List<E> list, E e6) {
        C2706h.m14205f(list, "<this>");
        if (list.contains(e6)) {
            return;
        }
        list.add(e6);
    }

    /* renamed from: d */
    public static final int m17153d(byte b6, int i6) {
        return b6 & i6;
    }

    /* renamed from: e */
    public static final int m17154e(short s5, int i6) {
        return s5 & i6;
    }

    /* renamed from: f */
    public static final long m17155f(int i6, long j6) {
        return i6 & j6;
    }

    /* renamed from: g */
    public static final AbstractC3111s.c m17156g(final AbstractC3111s abstractC3111s) {
        C2706h.m14205f(abstractC3111s, "<this>");
        return new AbstractC3111s.c() { // from class: x4.c
            @Override // okhttp3.AbstractC3111s.c
            /* renamed from: a */
            public final AbstractC3111s mo15804a(InterfaceC3081e interfaceC3081e) {
                AbstractC3111s m17157h;
                m17157h = C3479d.m17157h(AbstractC3111s.this, interfaceC3081e);
                return m17157h;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static final AbstractC3111s m17157h(AbstractC3111s this_asFactory, InterfaceC3081e it) {
        C2706h.m14205f(this_asFactory, "$this_asFactory");
        C2706h.m14205f(it, "it");
        return this_asFactory;
    }

    /* renamed from: i */
    public static final boolean m17158i(String str) {
        C2706h.m14205f(str, "<this>");
        return f14479g.matches(str);
    }

    /* renamed from: j */
    public static final boolean m17159j(C3113u c3113u, C3113u other) {
        C2706h.m14205f(c3113u, "<this>");
        C2706h.m14205f(other, "other");
        return C2706h.m14200a(c3113u.m15831h(), other.m15831h()) && c3113u.m15835l() == other.m15835l() && C2706h.m14200a(c3113u.m15839p(), other.m15839p());
    }

    /* renamed from: k */
    public static final void m17160k(long j6, long j7, long j8) {
        if ((j7 | j8) < 0 || j7 > j6 || j6 - j7 < j8) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: l */
    public static final void m17161l(Closeable closeable) {
        C2706h.m14205f(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e6) {
            throw e6;
        } catch (Exception unused) {
        }
    }

    /* renamed from: m */
    public static final void m17162m(Socket socket) {
        C2706h.m14205f(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e6) {
            throw e6;
        } catch (RuntimeException e7) {
            if (!C2706h.m14200a(e7.getMessage(), "bio == null")) {
                throw e7;
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: n */
    public static final String[] m17163n(String[] strArr, String value) {
        int m14039p;
        C2706h.m14205f(strArr, "<this>");
        C2706h.m14205f(value, "value");
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length + 1);
        C2706h.m14204e(copyOf, "copyOf(this, newSize)");
        String[] strArr2 = (String[]) copyOf;
        m14039p = C2658i.m14039p(strArr2);
        strArr2[m14039p] = value;
        return strArr2;
    }

    /* renamed from: o */
    public static final int m17164o(String str, char c6, int i6, int i7) {
        C2706h.m14205f(str, "<this>");
        while (i6 < i7) {
            if (str.charAt(i6) == c6) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    /* renamed from: p */
    public static final int m17165p(String str, String delimiters, int i6, int i7) {
        boolean m14321G;
        C2706h.m14205f(str, "<this>");
        C2706h.m14205f(delimiters, "delimiters");
        while (i6 < i7) {
            m14321G = StringsKt__StringsKt.m14321G(delimiters, str.charAt(i6), false, 2, null);
            if (m14321G) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    /* renamed from: q */
    public static /* synthetic */ int m17166q(String str, char c6, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = str.length();
        }
        return m17164o(str, c6, i6, i7);
    }

    /* renamed from: r */
    public static final boolean m17167r(InterfaceC2577w interfaceC2577w, int i6, TimeUnit timeUnit) {
        C2706h.m14205f(interfaceC2577w, "<this>");
        C2706h.m14205f(timeUnit, "timeUnit");
        try {
            return m17135K(interfaceC2577w, i6, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: s */
    public static final String m17168s(String format, Object... args) {
        C2706h.m14205f(format, "format");
        C2706h.m14205f(args, "args");
        C2710l c2710l = C2710l.f12456a;
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(args, args.length);
        String format2 = String.format(locale, format, Arrays.copyOf(copyOf, copyOf.length));
        C2706h.m14204e(format2, "format(locale, format, *args)");
        return format2;
    }

    /* renamed from: t */
    public static final boolean m17169t(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        C2706h.m14205f(strArr, "<this>");
        C2706h.m14205f(comparator, "comparator");
        if (!(strArr.length == 0) && strArr2 != null) {
            if (!(strArr2.length == 0)) {
                for (String str : strArr) {
                    Iterator m14193a = C2700b.m14193a(strArr2);
                    while (m14193a.hasNext()) {
                        if (comparator.compare(str, (String) m14193a.next()) == 0) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: u */
    public static final long m17170u(C3075a0 c3075a0) {
        C2706h.m14205f(c3075a0, "<this>");
        String m15805a = c3075a0.m15391u().m15805a("Content-Length");
        if (m15805a != null) {
            return m17144T(m15805a, -1L);
        }
        return -1L;
    }

    @SafeVarargs
    /* renamed from: v */
    public static final <T> List<T> m17171v(T... elements) {
        List m14094i;
        C2706h.m14205f(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        m14094i = C2662m.m14094i(Arrays.copyOf(objArr, objArr.length));
        List<T> unmodifiableList = Collections.unmodifiableList(m14094i);
        C2706h.m14204e(unmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return unmodifiableList;
    }

    /* renamed from: w */
    public static final int m17172w(String[] strArr, String value, Comparator<String> comparator) {
        C2706h.m14205f(strArr, "<this>");
        C2706h.m14205f(value, "value");
        C2706h.m14205f(comparator, "comparator");
        int length = strArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (comparator.compare(strArr[i6], value) == 0) {
                return i6;
            }
        }
        return -1;
    }

    /* renamed from: x */
    public static final int m17173x(String str) {
        C2706h.m14205f(str, "<this>");
        int length = str.length();
        for (int i6 = 0; i6 < length; i6++) {
            char charAt = str.charAt(i6);
            if (C2706h.m14207h(charAt, 31) <= 0 || C2706h.m14207h(charAt, 127) >= 0) {
                return i6;
            }
        }
        return -1;
    }

    /* renamed from: y */
    public static final int m17174y(String str, int i6, int i7) {
        C2706h.m14205f(str, "<this>");
        while (i6 < i7) {
            char charAt = str.charAt(i6);
            if (!((((charAt == '\t' || charAt == '\n') || charAt == '\f') || charAt == '\r') || charAt == ' ')) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    /* renamed from: z */
    public static /* synthetic */ int m17175z(String str, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = str.length();
        }
        return m17174y(str, i6, i7);
    }
}
