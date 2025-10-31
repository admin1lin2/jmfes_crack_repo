package okhttp3;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C2663n;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import kotlin.text.C2751u;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import p063i5.C2557c;
import p124r4.C3303a;
import p124r4.C3305c;
import p124r4.C3308f;
import p160x4.C3476a;
import p160x4.C3479d;

/* renamed from: okhttp3.u */
/* loaded from: classes.dex */
public final class C3113u {

    /* renamed from: k */
    public static final b f13716k = new b(null);

    /* renamed from: l */
    private static final char[] f13717l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    private final String f13718a;

    /* renamed from: b */
    private final String f13719b;

    /* renamed from: c */
    private final String f13720c;

    /* renamed from: d */
    private final String f13721d;

    /* renamed from: e */
    private final int f13722e;

    /* renamed from: f */
    private final List<String> f13723f;

    /* renamed from: g */
    private final List<String> f13724g;

    /* renamed from: h */
    private final String f13725h;

    /* renamed from: i */
    private final String f13726i;

    /* renamed from: j */
    private final boolean f13727j;

    /* renamed from: okhttp3.u$a */
    public static final class a {

        /* renamed from: i */
        public static final C3542a f13728i = new C3542a(null);

        /* renamed from: a */
        private String f13729a;

        /* renamed from: d */
        private String f13732d;

        /* renamed from: f */
        private final List<String> f13734f;

        /* renamed from: g */
        private List<String> f13735g;

        /* renamed from: h */
        private String f13736h;

        /* renamed from: b */
        private String f13730b = "";

        /* renamed from: c */
        private String f13731c = "";

        /* renamed from: e */
        private int f13733e = -1;

        /* renamed from: okhttp3.u$a$a, reason: collision with other inner class name */
        public static final class C3542a {
            private C3542a() {
            }

            public /* synthetic */ C3542a(C2704f c2704f) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: e */
            public final int m15868e(String str, int i6, int i7) {
                try {
                    int parseInt = Integer.parseInt(b.m15872b(C3113u.f13716k, str, i6, i7, "", false, false, false, false, null, 248, null));
                    boolean z5 = false;
                    if (1 <= parseInt && parseInt < 65536) {
                        z5 = true;
                    }
                    if (z5) {
                        return parseInt;
                    }
                    return -1;
                } catch (NumberFormatException unused) {
                    return -1;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: f */
            public final int m15869f(String str, int i6, int i7) {
                while (i6 < i7) {
                    char charAt = str.charAt(i6);
                    if (charAt == '[') {
                        do {
                            i6++;
                            if (i6 < i7) {
                            }
                        } while (str.charAt(i6) != ']');
                    } else if (charAt == ':') {
                        return i6;
                    }
                    i6++;
                }
                return i7;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: g */
            public final int m15870g(String str, int i6, int i7) {
                if (i7 - i6 < 2) {
                    return -1;
                }
                char charAt = str.charAt(i6);
                if ((C2706h.m14207h(charAt, 97) >= 0 && C2706h.m14207h(charAt, 122) <= 0) || (C2706h.m14207h(charAt, 65) >= 0 && C2706h.m14207h(charAt, 90) <= 0)) {
                    for (int i8 = i6 + 1; i8 < i7; i8++) {
                        char charAt2 = str.charAt(i8);
                        if (!(((((('a' <= charAt2 && charAt2 < '{') || ('A' <= charAt2 && charAt2 < '[')) || ('0' <= charAt2 && charAt2 < ':')) || charAt2 == '+') || charAt2 == '-') || charAt2 == '.')) {
                            if (charAt2 == ':') {
                                return i8;
                            }
                            return -1;
                        }
                    }
                }
                return -1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public final int m15871h(String str, int i6, int i7) {
                int i8 = 0;
                while (i6 < i7) {
                    char charAt = str.charAt(i6);
                    if (charAt != '\\' && charAt != '/') {
                        break;
                    }
                    i8++;
                    i6++;
                }
                return i8;
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f13734f = arrayList;
            arrayList.add("");
        }

        /* renamed from: b */
        private final int m15842b() {
            int i6 = this.f13733e;
            if (i6 != -1) {
                return i6;
            }
            b bVar = C3113u.f13716k;
            String str = this.f13729a;
            C2706h.m14202c(str);
            return bVar.m15878c(str);
        }

        /* renamed from: f */
        private final boolean m15843f(String str) {
            boolean m14436q;
            if (C2706h.m14200a(str, ".")) {
                return true;
            }
            m14436q = C2749s.m14436q(str, "%2e", true);
            return m14436q;
        }

        /* renamed from: g */
        private final boolean m15844g(String str) {
            boolean m14436q;
            boolean m14436q2;
            boolean m14436q3;
            if (C2706h.m14200a(str, "..")) {
                return true;
            }
            m14436q = C2749s.m14436q(str, "%2e.", true);
            if (m14436q) {
                return true;
            }
            m14436q2 = C2749s.m14436q(str, ".%2e", true);
            if (m14436q2) {
                return true;
            }
            m14436q3 = C2749s.m14436q(str, "%2e%2e", true);
            return m14436q3;
        }

        /* renamed from: j */
        private final void m15845j() {
            List<String> list = this.f13734f;
            if (!(list.remove(list.size() - 1).length() == 0) || !(!this.f13734f.isEmpty())) {
                this.f13734f.add("");
            } else {
                List<String> list2 = this.f13734f;
                list2.set(list2.size() - 1, "");
            }
        }

        /* renamed from: l */
        private final void m15846l(String str, int i6, int i7, boolean z5, boolean z6) {
            String m15872b = b.m15872b(C3113u.f13716k, str, i6, i7, " \"<>^`{}|/\\?#", z6, false, false, false, null, 240, null);
            if (m15843f(m15872b)) {
                return;
            }
            if (m15844g(m15872b)) {
                m15845j();
                return;
            }
            List<String> list = this.f13734f;
            if (list.get(list.size() - 1).length() == 0) {
                List<String> list2 = this.f13734f;
                list2.set(list2.size() - 1, m15872b);
            } else {
                this.f13734f.add(m15872b);
            }
            if (z5) {
                this.f13734f.add("");
            }
        }

        /* renamed from: n */
        private final void m15847n(String str, int i6, int i7) {
            if (i6 == i7) {
                return;
            }
            char charAt = str.charAt(i6);
            if (charAt == '/' || charAt == '\\') {
                this.f13734f.clear();
                this.f13734f.add("");
                i6++;
            } else {
                List<String> list = this.f13734f;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i8 = i6;
                while (i8 < i7) {
                    i6 = C3479d.m17165p(str, "/\\", i8, i7);
                    boolean z5 = i6 < i7;
                    m15846l(str, i8, i6, z5, true);
                    if (z5) {
                        i8 = i6 + 1;
                    }
                }
                return;
            }
        }

        /* renamed from: a */
        public final C3113u m15848a() {
            ArrayList arrayList;
            String str = this.f13729a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            b bVar = C3113u.f13716k;
            String m15874g = b.m15874g(bVar, this.f13730b, 0, 0, false, 7, null);
            String m15874g2 = b.m15874g(bVar, this.f13731c, 0, 0, false, 7, null);
            String str2 = this.f13732d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int m15842b = m15842b();
            List<String> list = this.f13734f;
            ArrayList arrayList2 = new ArrayList(C2663n.m14101p(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(b.m15874g(C3113u.f13716k, (String) it.next(), 0, 0, false, 7, null));
            }
            List<String> list2 = this.f13735g;
            if (list2 != null) {
                arrayList = new ArrayList(C2663n.m14101p(list2, 10));
                for (String str3 : list2) {
                    arrayList.add(str3 != null ? b.m15874g(C3113u.f13716k, str3, 0, 0, true, 3, null) : null);
                }
            } else {
                arrayList = null;
            }
            String str4 = this.f13736h;
            return new C3113u(str, m15874g, m15874g2, str2, m15842b, arrayList2, arrayList, str4 != null ? b.m15874g(C3113u.f13716k, str4, 0, 0, false, 7, null) : null, toString());
        }

        /* renamed from: c */
        public final a m15849c(String str) {
            List<String> list;
            if (str != null) {
                b bVar = C3113u.f13716k;
                String m15872b = b.m15872b(bVar, str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null);
                if (m15872b != null) {
                    list = bVar.m15882i(m15872b);
                    this.f13735g = list;
                    return this;
                }
            }
            list = null;
            this.f13735g = list;
            return this;
        }

        /* renamed from: d */
        public final List<String> m15850d() {
            return this.f13734f;
        }

        /* renamed from: e */
        public final a m15851e(String host) {
            C2706h.m14205f(host, "host");
            String m17124e = C3476a.m17124e(b.m15874g(C3113u.f13716k, host, 0, 0, false, 7, null));
            if (m17124e != null) {
                this.f13732d = m17124e;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + host);
        }

        /* renamed from: h */
        public final a m15852h(C3113u c3113u, String str) {
            String m14447D0;
            int m17165p;
            int i6;
            int i7;
            String str2;
            int i8;
            String str3;
            int i9;
            boolean z5;
            String input = str;
            C2706h.m14205f(input, "input");
            int m17175z = C3479d.m17175z(input, 0, 0, 3, null);
            int m17126B = C3479d.m17126B(input, m17175z, 0, 2, null);
            C3542a c3542a = f13728i;
            int m15870g = c3542a.m15870g(input, m17175z, m17126B);
            String str4 = "this as java.lang.String…ing(startIndex, endIndex)";
            char c6 = 65535;
            if (m15870g != -1) {
                if (C2749s.m14445z(input, "https:", m17175z, true)) {
                    this.f13729a = "https";
                    m17175z += 6;
                } else {
                    if (!C2749s.m14445z(input, "http:", m17175z, true)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected URL scheme 'http' or 'https' but was '");
                        String substring = input.substring(0, m15870g);
                        C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb.append(substring);
                        sb.append('\'');
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.f13729a = "http";
                    m17175z += 5;
                }
            } else {
                if (c3113u == null) {
                    if (str.length() > 6) {
                        StringBuilder sb2 = new StringBuilder();
                        m14447D0 = C2751u.m14447D0(input, 6);
                        sb2.append(m14447D0);
                        sb2.append("...");
                        input = sb2.toString();
                    }
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for " + input);
                }
                this.f13729a = c3113u.m15839p();
            }
            int m15871h = c3542a.m15871h(input, m17175z, m17126B);
            char c7 = '?';
            char c8 = '#';
            if (m15871h >= 2 || c3113u == null || !C2706h.m14200a(c3113u.m15839p(), this.f13729a)) {
                int i10 = m17175z + m15871h;
                boolean z6 = false;
                boolean z7 = false;
                while (true) {
                    m17165p = C3479d.m17165p(input, "@/\\?#", i10, m17126B);
                    char charAt = m17165p != m17126B ? input.charAt(m17165p) : (char) 65535;
                    if (charAt == c6 || charAt == c8 || charAt == '/' || charAt == '\\' || charAt == c7) {
                        break;
                    }
                    if (charAt == '@') {
                        if (z6) {
                            i8 = m17126B;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(this.f13731c);
                            sb3.append("%40");
                            str3 = str4;
                            i9 = m17165p;
                            sb3.append(b.m15872b(C3113u.f13716k, str, i10, m17165p, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.f13731c = sb3.toString();
                        } else {
                            int m17164o = C3479d.m17164o(input, ':', i10, m17165p);
                            b bVar = C3113u.f13716k;
                            i8 = m17126B;
                            String str5 = str4;
                            String m15872b = b.m15872b(bVar, str, i10, m17164o, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z7) {
                                m15872b = this.f13730b + "%40" + m15872b;
                            }
                            this.f13730b = m15872b;
                            if (m17164o != m17165p) {
                                this.f13731c = b.m15872b(bVar, str, m17164o + 1, m17165p, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z5 = true;
                            } else {
                                z5 = z6;
                            }
                            z6 = z5;
                            str3 = str5;
                            z7 = true;
                            i9 = m17165p;
                        }
                        i10 = i9 + 1;
                        str4 = str3;
                        m17126B = i8;
                        c8 = '#';
                        c7 = '?';
                        c6 = 65535;
                    }
                }
                String str6 = str4;
                i6 = m17126B;
                C3542a c3542a2 = f13728i;
                int m15869f = c3542a2.m15869f(input, i10, m17165p);
                int i11 = m15869f + 1;
                if (i11 < m17165p) {
                    i7 = i10;
                    this.f13732d = C3476a.m17124e(b.m15874g(C3113u.f13716k, str, i10, m15869f, false, 4, null));
                    int m15868e = c3542a2.m15868e(input, i11, m17165p);
                    this.f13733e = m15868e;
                    if (!(m15868e != -1)) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Invalid URL port: \"");
                        String substring2 = input.substring(i11, m17165p);
                        C2706h.m14204e(substring2, str6);
                        sb4.append(substring2);
                        sb4.append('\"');
                        throw new IllegalArgumentException(sb4.toString().toString());
                    }
                    str2 = str6;
                } else {
                    i7 = i10;
                    str2 = str6;
                    b bVar2 = C3113u.f13716k;
                    this.f13732d = C3476a.m17124e(b.m15874g(bVar2, str, i7, m15869f, false, 4, null));
                    String str7 = this.f13729a;
                    C2706h.m14202c(str7);
                    this.f13733e = bVar2.m15878c(str7);
                }
                if (!(this.f13732d != null)) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("Invalid URL host: \"");
                    String substring3 = input.substring(i7, m15869f);
                    C2706h.m14204e(substring3, str2);
                    sb5.append(substring3);
                    sb5.append('\"');
                    throw new IllegalArgumentException(sb5.toString().toString());
                }
                m17175z = m17165p;
            } else {
                this.f13730b = c3113u.m15830g();
                this.f13731c = c3113u.m15826c();
                this.f13732d = c3113u.m15831h();
                this.f13733e = c3113u.m15835l();
                this.f13734f.clear();
                this.f13734f.addAll(c3113u.m15828e());
                if (m17175z == m17126B || input.charAt(m17175z) == '#') {
                    m15849c(c3113u.m15829f());
                }
                i6 = m17126B;
            }
            int i12 = i6;
            int m17165p2 = C3479d.m17165p(input, "?#", m17175z, i12);
            m15847n(input, m17175z, m17165p2);
            if (m17165p2 < i12 && input.charAt(m17165p2) == '?') {
                int m17164o2 = C3479d.m17164o(input, '#', m17165p2, i12);
                b bVar3 = C3113u.f13716k;
                this.f13735g = bVar3.m15882i(b.m15872b(bVar3, str, m17165p2 + 1, m17164o2, " \"'<>#", true, false, true, false, null, 208, null));
                m17165p2 = m17164o2;
            }
            if (m17165p2 < i12 && input.charAt(m17165p2) == '#') {
                this.f13736h = b.m15872b(C3113u.f13716k, str, m17165p2 + 1, i12, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        /* renamed from: i */
        public final a m15853i(String password) {
            C2706h.m14205f(password, "password");
            this.f13731c = b.m15872b(C3113u.f13716k, password, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        /* renamed from: k */
        public final a m15854k(int i6) {
            boolean z5 = false;
            if (1 <= i6 && i6 < 65536) {
                z5 = true;
            }
            if (z5) {
                this.f13733e = i6;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i6).toString());
        }

        /* renamed from: m */
        public final a m15855m() {
            String str = this.f13732d;
            this.f13732d = str != null ? new Regex("[\"<>^`{|}]").replace(str, "") : null;
            int size = this.f13734f.size();
            for (int i6 = 0; i6 < size; i6++) {
                List<String> list = this.f13734f;
                list.set(i6, b.m15872b(C3113u.f13716k, list.get(i6), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List<String> list2 = this.f13735g;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    String str2 = list2.get(i7);
                    list2.set(i7, str2 != null ? b.m15872b(C3113u.f13716k, str2, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            String str3 = this.f13736h;
            this.f13736h = str3 != null ? b.m15872b(C3113u.f13716k, str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null) : null;
            return this;
        }

        /* renamed from: o */
        public final a m15856o(String scheme) {
            boolean m14436q;
            boolean m14436q2;
            C2706h.m14205f(scheme, "scheme");
            String str = "http";
            m14436q = C2749s.m14436q(scheme, "http", true);
            if (!m14436q) {
                str = "https";
                m14436q2 = C2749s.m14436q(scheme, "https", true);
                if (!m14436q2) {
                    throw new IllegalArgumentException("unexpected scheme: " + scheme);
                }
            }
            this.f13729a = str;
            return this;
        }

        /* renamed from: p */
        public final void m15857p(String str) {
            this.f13736h = str;
        }

        /* renamed from: q */
        public final void m15858q(String str) {
            C2706h.m14205f(str, "<set-?>");
            this.f13731c = str;
        }

        /* renamed from: r */
        public final void m15859r(String str) {
            C2706h.m14205f(str, "<set-?>");
            this.f13730b = str;
        }

        /* renamed from: s */
        public final void m15860s(String str) {
            this.f13732d = str;
        }

        /* renamed from: t */
        public final void m15861t(int i6) {
            this.f13733e = i6;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
        
            if ((r6.f13731c.length() > 0) != false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x008e, code lost:
        
            if (r1 != r3.m15878c(r2)) goto L38;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String toString() {
            /*
                r6 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r6.f13729a
                if (r1 == 0) goto Lf
                r0.append(r1)
                java.lang.String r1 = "://"
                goto L11
            Lf:
                java.lang.String r1 = "//"
            L11:
                r0.append(r1)
                java.lang.String r1 = r6.f13730b
                int r1 = r1.length()
                r2 = 1
                r3 = 0
                if (r1 <= 0) goto L20
                r1 = 1
                goto L21
            L20:
                r1 = 0
            L21:
                r4 = 58
                if (r1 != 0) goto L32
                java.lang.String r1 = r6.f13731c
                int r1 = r1.length()
                if (r1 <= 0) goto L2f
                r1 = 1
                goto L30
            L2f:
                r1 = 0
            L30:
                if (r1 == 0) goto L50
            L32:
                java.lang.String r1 = r6.f13730b
                r0.append(r1)
                java.lang.String r1 = r6.f13731c
                int r1 = r1.length()
                if (r1 <= 0) goto L40
                goto L41
            L40:
                r2 = 0
            L41:
                if (r2 == 0) goto L4b
                r0.append(r4)
                java.lang.String r1 = r6.f13731c
                r0.append(r1)
            L4b:
                r1 = 64
                r0.append(r1)
            L50:
                java.lang.String r1 = r6.f13732d
                if (r1 == 0) goto L74
                kotlin.jvm.internal.C2706h.m14202c(r1)
                r2 = 2
                r5 = 0
                boolean r1 = kotlin.text.C2741k.m14396G(r1, r4, r3, r2, r5)
                if (r1 == 0) goto L6f
                r1 = 91
                r0.append(r1)
                java.lang.String r1 = r6.f13732d
                r0.append(r1)
                r1 = 93
                r0.append(r1)
                goto L74
            L6f:
                java.lang.String r1 = r6.f13732d
                r0.append(r1)
            L74:
                int r1 = r6.f13733e
                r2 = -1
                if (r1 != r2) goto L7d
                java.lang.String r1 = r6.f13729a
                if (r1 == 0) goto L96
            L7d:
                int r1 = r6.m15842b()
                java.lang.String r2 = r6.f13729a
                if (r2 == 0) goto L90
                okhttp3.u$b r3 = okhttp3.C3113u.f13716k
                kotlin.jvm.internal.C2706h.m14202c(r2)
                int r2 = r3.m15878c(r2)
                if (r1 == r2) goto L96
            L90:
                r0.append(r4)
                r0.append(r1)
            L96:
                okhttp3.u$b r1 = okhttp3.C3113u.f13716k
                java.util.List<java.lang.String> r2 = r6.f13734f
                r1.m15881h(r2, r0)
                java.util.List<java.lang.String> r2 = r6.f13735g
                if (r2 == 0) goto Lae
                r2 = 63
                r0.append(r2)
                java.util.List<java.lang.String> r2 = r6.f13735g
                kotlin.jvm.internal.C2706h.m14202c(r2)
                r1.m15883j(r2, r0)
            Lae:
                java.lang.String r1 = r6.f13736h
                if (r1 == 0) goto Lbc
                r1 = 35
                r0.append(r1)
                java.lang.String r1 = r6.f13736h
                r0.append(r1)
            Lbc:
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
                kotlin.jvm.internal.C2706h.m14204e(r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.C3113u.a.toString():java.lang.String");
        }

        /* renamed from: u */
        public final void m15862u(String str) {
            this.f13729a = str;
        }

        /* renamed from: v */
        public final a m15863v(String username) {
            C2706h.m14205f(username, "username");
            this.f13730b = b.m15872b(C3113u.f13716k, username, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }
    }

    /* renamed from: okhttp3.u$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ String m15872b(b bVar, String str, int i6, int i7, String str2, boolean z5, boolean z6, boolean z7, boolean z8, Charset charset, int i8, Object obj) {
            return bVar.m15877a(str, (i8 & 1) != 0 ? 0 : i6, (i8 & 2) != 0 ? str.length() : i7, str2, (i8 & 8) != 0 ? false : z5, (i8 & 16) != 0 ? false : z6, (i8 & 32) != 0 ? false : z7, (i8 & 64) != 0 ? false : z8, (i8 & 128) != 0 ? null : charset);
        }

        /* renamed from: e */
        private final boolean m15873e(String str, int i6, int i7) {
            int i8 = i6 + 2;
            return i8 < i7 && str.charAt(i6) == '%' && C3479d.m17131G(str.charAt(i6 + 1)) != -1 && C3479d.m17131G(str.charAt(i8)) != -1;
        }

        /* renamed from: g */
        public static /* synthetic */ String m15874g(b bVar, String str, int i6, int i7, boolean z5, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i6 = 0;
            }
            if ((i8 & 2) != 0) {
                i7 = str.length();
            }
            if ((i8 & 4) != 0) {
                z5 = false;
            }
            return bVar.m15880f(str, i6, i7, z5);
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x005f, code lost:
        
            if (m15873e(r16, r5, r18) == false) goto L41;
         */
        /* renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final void m15875k(p063i5.C2557c r15, java.lang.String r16, int r17, int r18, java.lang.String r19, boolean r20, boolean r21, boolean r22, boolean r23, java.nio.charset.Charset r24) {
            /*
                r14 = this;
                r0 = r15
                r1 = r16
                r2 = r18
                r3 = r24
                r4 = 0
                r5 = r17
                r6 = r4
            Lb:
                if (r5 >= r2) goto Lb9
                int r7 = r1.codePointAt(r5)
                if (r20 == 0) goto L28
                r8 = 9
                if (r7 == r8) goto L23
                r8 = 10
                if (r7 == r8) goto L23
                r8 = 12
                if (r7 == r8) goto L23
                r8 = 13
                if (r7 != r8) goto L28
            L23:
                r8 = r14
                r12 = r19
                goto Lb2
            L28:
                r8 = 43
                if (r7 != r8) goto L39
                if (r22 == 0) goto L39
                if (r20 == 0) goto L33
                java.lang.String r8 = "+"
                goto L35
            L33:
                java.lang.String r8 = "%2B"
            L35:
                r15.mo13700x(r8)
                goto L23
            L39:
                r8 = 32
                r9 = 37
                if (r7 < r8) goto L69
                r8 = 127(0x7f, float:1.78E-43)
                if (r7 == r8) goto L69
                r8 = 128(0x80, float:1.8E-43)
                if (r7 < r8) goto L49
                if (r23 == 0) goto L69
            L49:
                char r8 = (char) r7
                r10 = 0
                r11 = 2
                r12 = r19
                boolean r8 = kotlin.text.C2741k.m14396G(r12, r8, r10, r11, r4)
                if (r8 != 0) goto L67
                if (r7 != r9) goto L62
                if (r20 == 0) goto L67
                if (r21 == 0) goto L62
                r8 = r14
                boolean r10 = r14.m15873e(r1, r5, r2)
                if (r10 != 0) goto L63
                goto L6c
            L62:
                r8 = r14
            L63:
                r15.m13680Y(r7)
                goto Lb2
            L67:
                r8 = r14
                goto L6c
            L69:
                r8 = r14
                r12 = r19
            L6c:
                if (r6 != 0) goto L73
                i5.c r6 = new i5.c
                r6.<init>()
            L73:
                if (r3 == 0) goto L87
                java.nio.charset.Charset r10 = java.nio.charset.StandardCharsets.UTF_8
                boolean r10 = kotlin.jvm.internal.C2706h.m14200a(r3, r10)
                if (r10 == 0) goto L7e
                goto L87
            L7e:
                int r10 = java.lang.Character.charCount(r7)
                int r10 = r10 + r5
                r6.m13677V(r1, r5, r10, r3)
                goto L8a
            L87:
                r6.m13680Y(r7)
            L8a:
                boolean r10 = r6.mo13690m()
                if (r10 != 0) goto Lb2
                byte r10 = r6.readByte()
                r10 = r10 & 255(0xff, float:3.57E-43)
                r15.writeByte(r9)
                char[] r11 = okhttp3.C3113u.m15824a()
                int r13 = r10 >> 4
                r13 = r13 & 15
                char r11 = r11[r13]
                r15.writeByte(r11)
                char[] r11 = okhttp3.C3113u.m15824a()
                r10 = r10 & 15
                char r10 = r11[r10]
                r15.writeByte(r10)
                goto L8a
            Lb2:
                int r7 = java.lang.Character.charCount(r7)
                int r5 = r5 + r7
                goto Lb
            Lb9:
                r8 = r14
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.C3113u.b.m15875k(i5.c, java.lang.String, int, int, java.lang.String, boolean, boolean, boolean, boolean, java.nio.charset.Charset):void");
        }

        /* renamed from: l */
        private final void m15876l(C2557c c2557c, String str, int i6, int i7, boolean z5) {
            int i8;
            while (i6 < i7) {
                int codePointAt = str.codePointAt(i6);
                if (codePointAt != 37 || (i8 = i6 + 2) >= i7) {
                    if (codePointAt == 43 && z5) {
                        c2557c.writeByte(32);
                        i6++;
                    }
                    c2557c.m13680Y(codePointAt);
                    i6 += Character.charCount(codePointAt);
                } else {
                    int m17131G = C3479d.m17131G(str.charAt(i6 + 1));
                    int m17131G2 = C3479d.m17131G(str.charAt(i8));
                    if (m17131G != -1 && m17131G2 != -1) {
                        c2557c.writeByte((m17131G << 4) + m17131G2);
                        i6 = Character.charCount(codePointAt) + i8;
                    }
                    c2557c.m13680Y(codePointAt);
                    i6 += Character.charCount(codePointAt);
                }
            }
        }

        /* renamed from: a */
        public final String m15877a(String str, int i6, int i7, String encodeSet, boolean z5, boolean z6, boolean z7, boolean z8, Charset charset) {
            boolean m14321G;
            C2706h.m14205f(str, "<this>");
            C2706h.m14205f(encodeSet, "encodeSet");
            int i8 = i6;
            while (i8 < i7) {
                int codePointAt = str.codePointAt(i8);
                if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || z8)) {
                    m14321G = StringsKt__StringsKt.m14321G(encodeSet, (char) codePointAt, false, 2, null);
                    if (!m14321G) {
                        if (codePointAt == 37) {
                            if (z5) {
                                if (z6) {
                                    if (!m15873e(str, i8, i7)) {
                                        C2557c c2557c = new C2557c();
                                        c2557c.m13679X(str, i6, i8);
                                        m15875k(c2557c, str, i8, i7, encodeSet, z5, z6, z7, z8, charset);
                                        return c2557c.m13663H();
                                    }
                                    if (codePointAt != 43 && z7) {
                                        C2557c c2557c2 = new C2557c();
                                        c2557c2.m13679X(str, i6, i8);
                                        m15875k(c2557c2, str, i8, i7, encodeSet, z5, z6, z7, z8, charset);
                                        return c2557c2.m13663H();
                                    }
                                    i8 += Character.charCount(codePointAt);
                                }
                            }
                        }
                        if (codePointAt != 43) {
                        }
                        i8 += Character.charCount(codePointAt);
                    }
                }
                C2557c c2557c22 = new C2557c();
                c2557c22.m13679X(str, i6, i8);
                m15875k(c2557c22, str, i8, i7, encodeSet, z5, z6, z7, z8, charset);
                return c2557c22.m13663H();
            }
            String substring = str.substring(i6, i7);
            C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }

        /* renamed from: c */
        public final int m15878c(String scheme) {
            C2706h.m14205f(scheme, "scheme");
            if (C2706h.m14200a(scheme, "http")) {
                return 80;
            }
            return C2706h.m14200a(scheme, "https") ? 443 : -1;
        }

        /* renamed from: d */
        public final C3113u m15879d(String str) {
            C2706h.m14205f(str, "<this>");
            return new a().m15852h(null, str).m15848a();
        }

        /* renamed from: f */
        public final String m15880f(String str, int i6, int i7, boolean z5) {
            C2706h.m14205f(str, "<this>");
            for (int i8 = i6; i8 < i7; i8++) {
                char charAt = str.charAt(i8);
                if (charAt == '%' || (charAt == '+' && z5)) {
                    C2557c c2557c = new C2557c();
                    c2557c.m13679X(str, i6, i8);
                    m15876l(c2557c, str, i8, i7, z5);
                    return c2557c.m13663H();
                }
            }
            String substring = str.substring(i6, i7);
            C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }

        /* renamed from: h */
        public final void m15881h(List<String> list, StringBuilder out) {
            C2706h.m14205f(list, "<this>");
            C2706h.m14205f(out, "out");
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                out.append('/');
                out.append(list.get(i6));
            }
        }

        /* renamed from: i */
        public final List<String> m15882i(String str) {
            String str2;
            C2706h.m14205f(str, "<this>");
            ArrayList arrayList = new ArrayList();
            int i6 = 0;
            while (i6 <= str.length()) {
                int m14332R = StringsKt__StringsKt.m14332R(str, '&', i6, false, 4, null);
                if (m14332R == -1) {
                    m14332R = str.length();
                }
                int i7 = m14332R;
                int m14332R2 = StringsKt__StringsKt.m14332R(str, '=', i6, false, 4, null);
                if (m14332R2 == -1 || m14332R2 > i7) {
                    String substring = str.substring(i6, i7);
                    C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring);
                    str2 = null;
                } else {
                    String substring2 = str.substring(i6, m14332R2);
                    C2706h.m14204e(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring2);
                    str2 = str.substring(m14332R2 + 1, i7);
                    C2706h.m14204e(str2, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                arrayList.add(str2);
                i6 = i7 + 1;
            }
            return arrayList;
        }

        /* renamed from: j */
        public final void m15883j(List<String> list, StringBuilder out) {
            C3305c m16650i;
            C3303a m16649h;
            C2706h.m14205f(list, "<this>");
            C2706h.m14205f(out, "out");
            m16650i = C3308f.m16650i(0, list.size());
            m16649h = C3308f.m16649h(m16650i, 2);
            int m16624a = m16649h.m16624a();
            int m16625b = m16649h.m16625b();
            int m16626c = m16649h.m16626c();
            if ((m16626c <= 0 || m16624a > m16625b) && (m16626c >= 0 || m16625b > m16624a)) {
                return;
            }
            while (true) {
                String str = list.get(m16624a);
                String str2 = list.get(m16624a + 1);
                if (m16624a > 0) {
                    out.append('&');
                }
                out.append(str);
                if (str2 != null) {
                    out.append('=');
                    out.append(str2);
                }
                if (m16624a == m16625b) {
                    return;
                } else {
                    m16624a += m16626c;
                }
            }
        }
    }

    public C3113u(String scheme, String username, String password, String host, int i6, List<String> pathSegments, List<String> list, String str, String url) {
        C2706h.m14205f(scheme, "scheme");
        C2706h.m14205f(username, "username");
        C2706h.m14205f(password, "password");
        C2706h.m14205f(host, "host");
        C2706h.m14205f(pathSegments, "pathSegments");
        C2706h.m14205f(url, "url");
        this.f13718a = scheme;
        this.f13719b = username;
        this.f13720c = password;
        this.f13721d = host;
        this.f13722e = i6;
        this.f13723f = pathSegments;
        this.f13724g = list;
        this.f13725h = str;
        this.f13726i = url;
        this.f13727j = C2706h.m14200a(scheme, "https");
    }

    /* renamed from: b */
    public final String m15825b() {
        if (this.f13725h == null) {
            return null;
        }
        String substring = this.f13726i.substring(StringsKt__StringsKt.m14332R(this.f13726i, '#', 0, false, 6, null) + 1);
        C2706h.m14204e(substring, "this as java.lang.String).substring(startIndex)");
        return substring;
    }

    /* renamed from: c */
    public final String m15826c() {
        if (this.f13720c.length() == 0) {
            return "";
        }
        String substring = this.f13726i.substring(StringsKt__StringsKt.m14332R(this.f13726i, ':', this.f13718a.length() + 3, false, 4, null) + 1, StringsKt__StringsKt.m14332R(this.f13726i, '@', 0, false, 6, null));
        C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: d */
    public final String m15827d() {
        int m14332R = StringsKt__StringsKt.m14332R(this.f13726i, '/', this.f13718a.length() + 3, false, 4, null);
        String str = this.f13726i;
        String substring = this.f13726i.substring(m14332R, C3479d.m17165p(str, "?#", m14332R, str.length()));
        C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: e */
    public final List<String> m15828e() {
        int m14332R = StringsKt__StringsKt.m14332R(this.f13726i, '/', this.f13718a.length() + 3, false, 4, null);
        String str = this.f13726i;
        int m17165p = C3479d.m17165p(str, "?#", m14332R, str.length());
        ArrayList arrayList = new ArrayList();
        while (m14332R < m17165p) {
            int i6 = m14332R + 1;
            int m17164o = C3479d.m17164o(this.f13726i, '/', i6, m17165p);
            String substring = this.f13726i.substring(i6, m17164o);
            C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(substring);
            m14332R = m17164o;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C3113u) && C2706h.m14200a(((C3113u) obj).f13726i, this.f13726i);
    }

    /* renamed from: f */
    public final String m15829f() {
        if (this.f13724g == null) {
            return null;
        }
        int m14332R = StringsKt__StringsKt.m14332R(this.f13726i, '?', 0, false, 6, null) + 1;
        String str = this.f13726i;
        String substring = this.f13726i.substring(m14332R, C3479d.m17164o(str, '#', m14332R, str.length()));
        C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: g */
    public final String m15830g() {
        if (this.f13719b.length() == 0) {
            return "";
        }
        int length = this.f13718a.length() + 3;
        String str = this.f13726i;
        String substring = this.f13726i.substring(length, C3479d.m17165p(str, ":@", length, str.length()));
        C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: h */
    public final String m15831h() {
        return this.f13721d;
    }

    public int hashCode() {
        return this.f13726i.hashCode();
    }

    /* renamed from: i */
    public final boolean m15832i() {
        return this.f13727j;
    }

    /* renamed from: j */
    public final a m15833j() {
        a aVar = new a();
        aVar.m15862u(this.f13718a);
        aVar.m15859r(m15830g());
        aVar.m15858q(m15826c());
        aVar.m15860s(this.f13721d);
        aVar.m15861t(this.f13722e != f13716k.m15878c(this.f13718a) ? this.f13722e : -1);
        aVar.m15850d().clear();
        aVar.m15850d().addAll(m15828e());
        aVar.m15849c(m15829f());
        aVar.m15857p(m15825b());
        return aVar;
    }

    /* renamed from: k */
    public final a m15834k(String link) {
        C2706h.m14205f(link, "link");
        try {
            return new a().m15852h(this, link);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: l */
    public final int m15835l() {
        return this.f13722e;
    }

    /* renamed from: m */
    public final String m15836m() {
        if (this.f13724g == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        f13716k.m15883j(this.f13724g, sb);
        return sb.toString();
    }

    /* renamed from: n */
    public final String m15837n() {
        a m15834k = m15834k("/...");
        C2706h.m14202c(m15834k);
        return m15834k.m15863v("").m15853i("").m15848a().toString();
    }

    /* renamed from: o */
    public final C3113u m15838o(String link) {
        C2706h.m14205f(link, "link");
        a m15834k = m15834k(link);
        if (m15834k != null) {
            return m15834k.m15848a();
        }
        return null;
    }

    /* renamed from: p */
    public final String m15839p() {
        return this.f13718a;
    }

    /* renamed from: q */
    public final URI m15840q() {
        String aVar = m15833j().m15855m().toString();
        try {
            return new URI(aVar);
        } catch (URISyntaxException e6) {
            try {
                URI create = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(aVar, ""));
                C2706h.m14204e(create, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e6);
            }
        }
    }

    /* renamed from: r */
    public final URL m15841r() {
        try {
            return new URL(this.f13726i);
        } catch (MalformedURLException e6) {
            throw new RuntimeException(e6);
        }
    }

    public String toString() {
        return this.f13726i;
    }
}
