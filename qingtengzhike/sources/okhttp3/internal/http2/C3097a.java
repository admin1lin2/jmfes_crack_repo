package okhttp3.internal.http2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.C2657h;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okio.ByteString;
import p028d5.C2390a;
import p028d5.C2394e;
import p063i5.C2557c;
import p063i5.C2566l;
import p063i5.InterfaceC2559e;
import p063i5.InterfaceC2577w;
import p160x4.C3479d;

/* renamed from: okhttp3.internal.http2.a */
/* loaded from: classes.dex */
public final class C3097a {

    /* renamed from: a */
    public static final C3097a f13541a;

    /* renamed from: b */
    private static final C2390a[] f13542b;

    /* renamed from: c */
    private static final Map<ByteString, Integer> f13543c;

    /* renamed from: okhttp3.internal.http2.a$a */
    public static final class a {

        /* renamed from: a */
        private final int f13544a;

        /* renamed from: b */
        private int f13545b;

        /* renamed from: c */
        private final List<C2390a> f13546c;

        /* renamed from: d */
        private final InterfaceC2559e f13547d;

        /* renamed from: e */
        public C2390a[] f13548e;

        /* renamed from: f */
        private int f13549f;

        /* renamed from: g */
        public int f13550g;

        /* renamed from: h */
        public int f13551h;

        public a(InterfaceC2577w source, int i6, int i7) {
            C2706h.m14205f(source, "source");
            this.f13544a = i6;
            this.f13545b = i7;
            this.f13546c = new ArrayList();
            this.f13547d = C2566l.m13722b(source);
            this.f13548e = new C2390a[8];
            this.f13549f = r2.length - 1;
        }

        public /* synthetic */ a(InterfaceC2577w interfaceC2577w, int i6, int i7, int i8, C2704f c2704f) {
            this(interfaceC2577w, i6, (i8 & 4) != 0 ? i6 : i7);
        }

        /* renamed from: a */
        private final void m15578a() {
            int i6 = this.f13545b;
            int i7 = this.f13551h;
            if (i6 < i7) {
                if (i6 == 0) {
                    m15579b();
                } else {
                    m15581d(i7 - i6);
                }
            }
        }

        /* renamed from: b */
        private final void m15579b() {
            C2657h.m14034k(this.f13548e, null, 0, 0, 6, null);
            this.f13549f = this.f13548e.length - 1;
            this.f13550g = 0;
            this.f13551h = 0;
        }

        /* renamed from: c */
        private final int m15580c(int i6) {
            return this.f13549f + 1 + i6;
        }

        /* renamed from: d */
        private final int m15581d(int i6) {
            int i7;
            int i8 = 0;
            if (i6 > 0) {
                int length = this.f13548e.length;
                while (true) {
                    length--;
                    i7 = this.f13549f;
                    if (length < i7 || i6 <= 0) {
                        break;
                    }
                    C2390a c2390a = this.f13548e[length];
                    C2706h.m14202c(c2390a);
                    int i9 = c2390a.f11553c;
                    i6 -= i9;
                    this.f13551h -= i9;
                    this.f13550g--;
                    i8++;
                }
                C2390a[] c2390aArr = this.f13548e;
                System.arraycopy(c2390aArr, i7 + 1, c2390aArr, i7 + 1 + i8, this.f13550g);
                this.f13549f += i8;
            }
            return i8;
        }

        /* renamed from: f */
        private final ByteString m15582f(int i6) {
            C2390a c2390a;
            if (!m15584h(i6)) {
                int m15580c = m15580c(i6 - C3097a.f13541a.m15577c().length);
                if (m15580c >= 0) {
                    C2390a[] c2390aArr = this.f13548e;
                    if (m15580c < c2390aArr.length) {
                        c2390a = c2390aArr[m15580c];
                        C2706h.m14202c(c2390a);
                    }
                }
                throw new IOException("Header index too large " + (i6 + 1));
            }
            c2390a = C3097a.f13541a.m15577c()[i6];
            return c2390a.f11551a;
        }

        /* renamed from: g */
        private final void m15583g(int i6, C2390a c2390a) {
            this.f13546c.add(c2390a);
            int i7 = c2390a.f11553c;
            if (i6 != -1) {
                C2390a c2390a2 = this.f13548e[m15580c(i6)];
                C2706h.m14202c(c2390a2);
                i7 -= c2390a2.f11553c;
            }
            int i8 = this.f13545b;
            if (i7 > i8) {
                m15579b();
                return;
            }
            int m15581d = m15581d((this.f13551h + i7) - i8);
            if (i6 == -1) {
                int i9 = this.f13550g + 1;
                C2390a[] c2390aArr = this.f13548e;
                if (i9 > c2390aArr.length) {
                    C2390a[] c2390aArr2 = new C2390a[c2390aArr.length * 2];
                    System.arraycopy(c2390aArr, 0, c2390aArr2, c2390aArr.length, c2390aArr.length);
                    this.f13549f = this.f13548e.length - 1;
                    this.f13548e = c2390aArr2;
                }
                int i10 = this.f13549f;
                this.f13549f = i10 - 1;
                this.f13548e[i10] = c2390a;
                this.f13550g++;
            } else {
                this.f13548e[i6 + m15580c(i6) + m15581d] = c2390a;
            }
            this.f13551h += i7;
        }

        /* renamed from: h */
        private final boolean m15584h(int i6) {
            return i6 >= 0 && i6 <= C3097a.f13541a.m15577c().length - 1;
        }

        /* renamed from: i */
        private final int m15585i() {
            return C3479d.m17153d(this.f13547d.readByte(), 255);
        }

        /* renamed from: l */
        private final void m15586l(int i6) {
            if (m15584h(i6)) {
                this.f13546c.add(C3097a.f13541a.m15577c()[i6]);
                return;
            }
            int m15580c = m15580c(i6 - C3097a.f13541a.m15577c().length);
            if (m15580c >= 0) {
                C2390a[] c2390aArr = this.f13548e;
                if (m15580c < c2390aArr.length) {
                    List<C2390a> list = this.f13546c;
                    C2390a c2390a = c2390aArr[m15580c];
                    C2706h.m14202c(c2390a);
                    list.add(c2390a);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i6 + 1));
        }

        /* renamed from: n */
        private final void m15587n(int i6) {
            m15583g(-1, new C2390a(m15582f(i6), m15592j()));
        }

        /* renamed from: o */
        private final void m15588o() {
            m15583g(-1, new C2390a(C3097a.f13541a.m15575a(m15592j()), m15592j()));
        }

        /* renamed from: p */
        private final void m15589p(int i6) {
            this.f13546c.add(new C2390a(m15582f(i6), m15592j()));
        }

        /* renamed from: q */
        private final void m15590q() {
            this.f13546c.add(new C2390a(C3097a.f13541a.m15575a(m15592j()), m15592j()));
        }

        /* renamed from: e */
        public final List<C2390a> m15591e() {
            List<C2390a> m14134X = C2670u.m14134X(this.f13546c);
            this.f13546c.clear();
            return m14134X;
        }

        /* renamed from: j */
        public final ByteString m15592j() {
            int m15585i = m15585i();
            boolean z5 = (m15585i & 128) == 128;
            long m15594m = m15594m(m15585i, 127);
            if (!z5) {
                return this.f13547d.mo13684e(m15594m);
            }
            C2557c c2557c = new C2557c();
            C2394e.f11596a.m13016b(this.f13547d, m15594m, c2557c);
            return c2557c.m13658C();
        }

        /* renamed from: k */
        public final void m15593k() {
            while (!this.f13547d.mo13690m()) {
                int m17153d = C3479d.m17153d(this.f13547d.readByte(), 255);
                if (m17153d == 128) {
                    throw new IOException("index == 0");
                }
                if ((m17153d & 128) == 128) {
                    m15586l(m15594m(m17153d, 127) - 1);
                } else if (m17153d == 64) {
                    m15588o();
                } else if ((m17153d & 64) == 64) {
                    m15587n(m15594m(m17153d, 63) - 1);
                } else if ((m17153d & 32) == 32) {
                    int m15594m = m15594m(m17153d, 31);
                    this.f13545b = m15594m;
                    if (m15594m < 0 || m15594m > this.f13544a) {
                        throw new IOException("Invalid dynamic table size update " + this.f13545b);
                    }
                    m15578a();
                } else if (m17153d == 16 || m17153d == 0) {
                    m15590q();
                } else {
                    m15589p(m15594m(m17153d, 15) - 1);
                }
            }
        }

        /* renamed from: m */
        public final int m15594m(int i6, int i7) {
            int i8 = i6 & i7;
            if (i8 < i7) {
                return i8;
            }
            int i9 = 0;
            while (true) {
                int m15585i = m15585i();
                if ((m15585i & 128) == 0) {
                    return i7 + (m15585i << i9);
                }
                i7 += (m15585i & 127) << i9;
                i9 += 7;
            }
        }
    }

    /* renamed from: okhttp3.internal.http2.a$b */
    public static final class b {

        /* renamed from: a */
        public int f13552a;

        /* renamed from: b */
        private final boolean f13553b;

        /* renamed from: c */
        private final C2557c f13554c;

        /* renamed from: d */
        private int f13555d;

        /* renamed from: e */
        private boolean f13556e;

        /* renamed from: f */
        public int f13557f;

        /* renamed from: g */
        public C2390a[] f13558g;

        /* renamed from: h */
        private int f13559h;

        /* renamed from: i */
        public int f13560i;

        /* renamed from: j */
        public int f13561j;

        public b(int i6, boolean z5, C2557c out) {
            C2706h.m14205f(out, "out");
            this.f13552a = i6;
            this.f13553b = z5;
            this.f13554c = out;
            this.f13555d = Integer.MAX_VALUE;
            this.f13557f = i6;
            this.f13558g = new C2390a[8];
            this.f13559h = r2.length - 1;
        }

        public /* synthetic */ b(int i6, boolean z5, C2557c c2557c, int i7, C2704f c2704f) {
            this((i7 & 1) != 0 ? 4096 : i6, (i7 & 2) != 0 ? true : z5, c2557c);
        }

        /* renamed from: a */
        private final void m15595a() {
            int i6 = this.f13557f;
            int i7 = this.f13561j;
            if (i6 < i7) {
                if (i6 == 0) {
                    m15596b();
                } else {
                    m15597c(i7 - i6);
                }
            }
        }

        /* renamed from: b */
        private final void m15596b() {
            C2657h.m14034k(this.f13558g, null, 0, 0, 6, null);
            this.f13559h = this.f13558g.length - 1;
            this.f13560i = 0;
            this.f13561j = 0;
        }

        /* renamed from: c */
        private final int m15597c(int i6) {
            int i7;
            int i8 = 0;
            if (i6 > 0) {
                int length = this.f13558g.length;
                while (true) {
                    length--;
                    i7 = this.f13559h;
                    if (length < i7 || i6 <= 0) {
                        break;
                    }
                    C2390a c2390a = this.f13558g[length];
                    C2706h.m14202c(c2390a);
                    i6 -= c2390a.f11553c;
                    int i9 = this.f13561j;
                    C2390a c2390a2 = this.f13558g[length];
                    C2706h.m14202c(c2390a2);
                    this.f13561j = i9 - c2390a2.f11553c;
                    this.f13560i--;
                    i8++;
                }
                C2390a[] c2390aArr = this.f13558g;
                System.arraycopy(c2390aArr, i7 + 1, c2390aArr, i7 + 1 + i8, this.f13560i);
                C2390a[] c2390aArr2 = this.f13558g;
                int i10 = this.f13559h;
                Arrays.fill(c2390aArr2, i10 + 1, i10 + 1 + i8, (Object) null);
                this.f13559h += i8;
            }
            return i8;
        }

        /* renamed from: d */
        private final void m15598d(C2390a c2390a) {
            int i6 = c2390a.f11553c;
            int i7 = this.f13557f;
            if (i6 > i7) {
                m15596b();
                return;
            }
            m15597c((this.f13561j + i6) - i7);
            int i8 = this.f13560i + 1;
            C2390a[] c2390aArr = this.f13558g;
            if (i8 > c2390aArr.length) {
                C2390a[] c2390aArr2 = new C2390a[c2390aArr.length * 2];
                System.arraycopy(c2390aArr, 0, c2390aArr2, c2390aArr.length, c2390aArr.length);
                this.f13559h = this.f13558g.length - 1;
                this.f13558g = c2390aArr2;
            }
            int i9 = this.f13559h;
            this.f13559h = i9 - 1;
            this.f13558g[i9] = c2390a;
            this.f13560i++;
            this.f13561j += i6;
        }

        /* renamed from: e */
        public final void m15599e(int i6) {
            this.f13552a = i6;
            int min = Math.min(i6, 16384);
            int i7 = this.f13557f;
            if (i7 == min) {
                return;
            }
            if (min < i7) {
                this.f13555d = Math.min(this.f13555d, min);
            }
            this.f13556e = true;
            this.f13557f = min;
            m15595a();
        }

        /* renamed from: f */
        public final void m15600f(ByteString data) {
            int size;
            int i6;
            C2706h.m14205f(data, "data");
            if (this.f13553b) {
                C2394e c2394e = C2394e.f11596a;
                if (c2394e.m13018d(data) < data.size()) {
                    C2557c c2557c = new C2557c();
                    c2394e.m13017c(data, c2557c);
                    data = c2557c.m13658C();
                    size = data.size();
                    i6 = 128;
                    m15602h(size, 127, i6);
                    this.f13554c.mo13692o(data);
                }
            }
            size = data.size();
            i6 = 0;
            m15602h(size, 127, i6);
            this.f13554c.mo13692o(data);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00ca  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00d2  */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m15601g(java.util.List<p028d5.C2390a> r14) {
            /*
                Method dump skipped, instructions count: 265
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.C3097a.b.m15601g(java.util.List):void");
        }

        /* renamed from: h */
        public final void m15602h(int i6, int i7, int i8) {
            int i9;
            C2557c c2557c;
            if (i6 < i7) {
                c2557c = this.f13554c;
                i9 = i6 | i8;
            } else {
                this.f13554c.writeByte(i8 | i7);
                i9 = i6 - i7;
                while (i9 >= 128) {
                    this.f13554c.writeByte(128 | (i9 & 127));
                    i9 >>>= 7;
                }
                c2557c = this.f13554c;
            }
            c2557c.writeByte(i9);
        }
    }

    static {
        C3097a c3097a = new C3097a();
        f13541a = c3097a;
        ByteString byteString = C2390a.f11547g;
        ByteString byteString2 = C2390a.f11548h;
        ByteString byteString3 = C2390a.f11549i;
        ByteString byteString4 = C2390a.f11546f;
        f13542b = new C2390a[]{new C2390a(C2390a.f11550j, ""), new C2390a(byteString, "GET"), new C2390a(byteString, "POST"), new C2390a(byteString2, "/"), new C2390a(byteString2, "/index.html"), new C2390a(byteString3, "http"), new C2390a(byteString3, "https"), new C2390a(byteString4, "200"), new C2390a(byteString4, "204"), new C2390a(byteString4, "206"), new C2390a(byteString4, "304"), new C2390a(byteString4, "400"), new C2390a(byteString4, "404"), new C2390a(byteString4, "500"), new C2390a("accept-charset", ""), new C2390a("accept-encoding", "gzip, deflate"), new C2390a("accept-language", ""), new C2390a("accept-ranges", ""), new C2390a("accept", ""), new C2390a("access-control-allow-origin", ""), new C2390a("age", ""), new C2390a("allow", ""), new C2390a("authorization", ""), new C2390a("cache-control", ""), new C2390a("content-disposition", ""), new C2390a("content-encoding", ""), new C2390a("content-language", ""), new C2390a("content-length", ""), new C2390a("content-location", ""), new C2390a("content-range", ""), new C2390a("content-type", ""), new C2390a("cookie", ""), new C2390a("date", ""), new C2390a("etag", ""), new C2390a("expect", ""), new C2390a("expires", ""), new C2390a("from", ""), new C2390a("host", ""), new C2390a("if-match", ""), new C2390a("if-modified-since", ""), new C2390a("if-none-match", ""), new C2390a("if-range", ""), new C2390a("if-unmodified-since", ""), new C2390a("last-modified", ""), new C2390a("link", ""), new C2390a("location", ""), new C2390a("max-forwards", ""), new C2390a("proxy-authenticate", ""), new C2390a("proxy-authorization", ""), new C2390a("range", ""), new C2390a("referer", ""), new C2390a("refresh", ""), new C2390a("retry-after", ""), new C2390a("server", ""), new C2390a("set-cookie", ""), new C2390a("strict-transport-security", ""), new C2390a("transfer-encoding", ""), new C2390a("user-agent", ""), new C2390a("vary", ""), new C2390a("via", ""), new C2390a("www-authenticate", "")};
        f13543c = c3097a.m15574d();
    }

    private C3097a() {
    }

    /* renamed from: d */
    private final Map<ByteString, Integer> m15574d() {
        C2390a[] c2390aArr = f13542b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(c2390aArr.length);
        int length = c2390aArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            C2390a[] c2390aArr2 = f13542b;
            if (!linkedHashMap.containsKey(c2390aArr2[i6].f11551a)) {
                linkedHashMap.put(c2390aArr2[i6].f11551a, Integer.valueOf(i6));
            }
        }
        Map<ByteString, Integer> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C2706h.m14204e(unmodifiableMap, "unmodifiableMap(result)");
        return unmodifiableMap;
    }

    /* renamed from: a */
    public final ByteString m15575a(ByteString name) {
        C2706h.m14205f(name, "name");
        int size = name.size();
        for (int i6 = 0; i6 < size; i6++) {
            byte b6 = name.getByte(i6);
            if (65 <= b6 && b6 < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + name.utf8());
            }
        }
        return name;
    }

    /* renamed from: b */
    public final Map<ByteString, Integer> m15576b() {
        return f13543c;
    }

    /* renamed from: c */
    public final C2390a[] m15577c() {
        return f13542b;
    }
}
