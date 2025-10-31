package okhttp3.internal.publicsuffix;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.C2661l;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.InterfaceC2720g;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import p035e5.C2427m;
import p041f4.C2449h;
import p063i5.C2563i;
import p063i5.C2566l;
import p063i5.InterfaceC2559e;
import p083l4.C2941a;
import p160x4.C3479d;

/* loaded from: classes.dex */
public final class PublicSuffixDatabase {

    /* renamed from: e */
    public static final C3101a f13659e = new C3101a(null);

    /* renamed from: f */
    private static final byte[] f13660f = {42};

    /* renamed from: g */
    private static final List<String> f13661g = C2661l.m14087b("*");

    /* renamed from: h */
    private static final PublicSuffixDatabase f13662h = new PublicSuffixDatabase();

    /* renamed from: a */
    private final AtomicBoolean f13663a = new AtomicBoolean(false);

    /* renamed from: b */
    private final CountDownLatch f13664b = new CountDownLatch(1);

    /* renamed from: c */
    private byte[] f13665c;

    /* renamed from: d */
    private byte[] f13666d;

    /* renamed from: okhttp3.internal.publicsuffix.PublicSuffixDatabase$a */
    public static final class C3101a {
        private C3101a() {
        }

        public /* synthetic */ C3101a(C2704f c2704f) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final String m15730b(byte[] bArr, byte[][] bArr2, int i6) {
            int i7;
            boolean z5;
            int m17153d;
            int m17153d2;
            int length = bArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = (i8 + length) / 2;
                while (i9 > -1 && bArr[i9] != 10) {
                    i9--;
                }
                int i10 = i9 + 1;
                int i11 = 1;
                while (true) {
                    i7 = i10 + i11;
                    if (bArr[i7] == 10) {
                        break;
                    }
                    i11++;
                }
                int i12 = i7 - i10;
                int i13 = i6;
                boolean z6 = false;
                int i14 = 0;
                int i15 = 0;
                while (true) {
                    if (z6) {
                        m17153d = 46;
                        z5 = false;
                    } else {
                        z5 = z6;
                        m17153d = C3479d.m17153d(bArr2[i13][i14], 255);
                    }
                    m17153d2 = m17153d - C3479d.m17153d(bArr[i10 + i15], 255);
                    if (m17153d2 != 0) {
                        break;
                    }
                    i15++;
                    i14++;
                    if (i15 == i12) {
                        break;
                    }
                    if (bArr2[i13].length != i14) {
                        z6 = z5;
                    } else {
                        if (i13 == bArr2.length - 1) {
                            break;
                        }
                        i13++;
                        z6 = true;
                        i14 = -1;
                    }
                }
                if (m17153d2 >= 0) {
                    if (m17153d2 <= 0) {
                        int i16 = i12 - i15;
                        int length2 = bArr2[i13].length - i14;
                        int length3 = bArr2.length;
                        for (int i17 = i13 + 1; i17 < length3; i17++) {
                            length2 += bArr2[i17].length;
                        }
                        if (length2 >= i16) {
                            if (length2 <= i16) {
                                Charset UTF_8 = StandardCharsets.UTF_8;
                                C2706h.m14204e(UTF_8, "UTF_8");
                                return new String(bArr, i10, i12, UTF_8);
                            }
                        }
                    }
                    i8 = i7 + 1;
                }
                length = i10 - 1;
            }
            return null;
        }

        /* renamed from: c */
        public final PublicSuffixDatabase m15731c() {
            return PublicSuffixDatabase.f13662h;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00de, code lost:
    
        r4 = kotlin.text.StringsKt__StringsKt.m14352l0(r8, new char[]{'.'}, false, 0, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f4, code lost:
    
        r1 = kotlin.text.StringsKt__StringsKt.m14352l0(r5, new char[]{'.'}, false, 0, 6, null);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.util.List<java.lang.String> m15724b(java.util.List<java.lang.String> r18) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.publicsuffix.PublicSuffixDatabase.m15724b(java.util.List):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, byte[]] */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, byte[]] */
    /* renamed from: d */
    private final void m15725d() {
        try {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream == null) {
                return;
            }
            InterfaceC2559e m13722b = C2566l.m13722b(new C2563i(C2566l.m13725e(resourceAsStream)));
            try {
                ref$ObjectRef.element = m13722b.mo13691n(m13722b.readInt());
                ref$ObjectRef2.element = m13722b.mo13691n(m13722b.readInt());
                C2449h c2449h = C2449h.f11828a;
                C2941a.m15101a(m13722b, null);
                synchronized (this) {
                    T t5 = ref$ObjectRef.element;
                    C2706h.m14202c(t5);
                    this.f13665c = (byte[]) t5;
                    T t6 = ref$ObjectRef2.element;
                    C2706h.m14202c(t6);
                    this.f13666d = (byte[]) t6;
                }
            } finally {
            }
        } finally {
            this.f13664b.countDown();
        }
    }

    /* renamed from: e */
    private final void m15726e() {
        boolean z5 = false;
        while (true) {
            try {
                try {
                    m15725d();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z5 = true;
                } catch (IOException e6) {
                    C2427m.f11771a.m13216g().m13206j("Failed to read public suffix list", 5, e6);
                    if (z5) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z5) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: f */
    private final List<String> m15727f(String str) {
        List<String> m14352l0;
        Object m14121K;
        List<String> m14112B;
        m14352l0 = StringsKt__StringsKt.m14352l0(str, new char[]{'.'}, false, 0, 6, null);
        m14121K = C2670u.m14121K(m14352l0);
        if (!C2706h.m14200a(m14121K, "")) {
            return m14352l0;
        }
        m14112B = C2670u.m14112B(m14352l0, 1);
        return m14112B;
    }

    /* renamed from: c */
    public final String m15728c(String domain) {
        InterfaceC2720g m14140z;
        InterfaceC2720g m14249h;
        String m14255n;
        C2706h.m14205f(domain, "domain");
        String unicodeDomain = IDN.toUnicode(domain);
        C2706h.m14204e(unicodeDomain, "unicodeDomain");
        List<String> m15727f = m15727f(unicodeDomain);
        List<String> m15724b = m15724b(m15727f);
        if (m15727f.size() == m15724b.size() && m15724b.get(0).charAt(0) != '!') {
            return null;
        }
        char charAt = m15724b.get(0).charAt(0);
        int size = m15727f.size();
        int size2 = m15724b.size();
        if (charAt != '!') {
            size2++;
        }
        m14140z = C2670u.m14140z(m15727f(domain));
        m14249h = SequencesKt___SequencesKt.m14249h(m14140z, size - size2);
        m14255n = SequencesKt___SequencesKt.m14255n(m14249h, ".", null, null, 0, null, null, 62, null);
        return m14255n;
    }
}
