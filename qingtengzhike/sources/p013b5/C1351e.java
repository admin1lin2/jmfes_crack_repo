package p013b5;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import okhttp3.C3075a0;
import okhttp3.C3083g;
import okhttp3.C3106n;
import okhttp3.C3112t;
import okhttp3.C3113u;
import okhttp3.InterfaceC3107o;
import okio.ByteString;
import p035e5.C2427m;
import p063i5.C2557c;
import p160x4.C3479d;

/* renamed from: b5.e */
/* loaded from: classes.dex */
public final class C1351e {

    /* renamed from: a */
    private static final ByteString f6057a;

    /* renamed from: b */
    private static final ByteString f6058b;

    static {
        ByteString.C3119a c3119a = ByteString.Companion;
        f6057a = c3119a.m15989d("\"\\");
        f6058b = c3119a.m15989d("\t ,=");
    }

    /* renamed from: a */
    public static final List<C3083g> m7487a(C3112t c3112t, String headerName) {
        boolean m14436q;
        C2706h.m14205f(c3112t, "<this>");
        C2706h.m14205f(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = c3112t.size();
        for (int i6 = 0; i6 < size; i6++) {
            m14436q = C2749s.m14436q(headerName, c3112t.m15806b(i6), true);
            if (m14436q) {
                try {
                    m7489c(new C2557c().mo13700x(c3112t.m15808d(i6)), arrayList);
                } catch (EOFException e6) {
                    C2427m.f11771a.m13216g().m13206j("Unable to parse challenge", 5, e6);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final boolean m7488b(C3075a0 c3075a0) {
        boolean m14436q;
        C2706h.m14205f(c3075a0, "<this>");
        if (C2706h.m14200a(c3075a0.m15381H().m15961g(), "HEAD")) {
            return false;
        }
        int m15387j = c3075a0.m15387j();
        if (((m15387j >= 100 && m15387j < 200) || m15387j == 204 || m15387j == 304) && C3479d.m17170u(c3075a0) == -1) {
            m14436q = C2749s.m14436q("chunked", C3075a0.m15375s(c3075a0, "Transfer-Encoding", null, 2, null), true);
            if (!m14436q) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ba, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ba, code lost:
    
        continue;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void m7489c(p063i5.C2557c r7, java.util.List<okhttp3.C3083g> r8) {
        /*
            r0 = 0
        L1:
            r1 = r0
        L2:
            if (r1 != 0) goto Le
            m7493g(r7)
            java.lang.String r1 = m7491e(r7)
            if (r1 != 0) goto Le
            return
        Le:
            boolean r2 = m7493g(r7)
            java.lang.String r3 = m7491e(r7)
            if (r3 != 0) goto L2c
            boolean r7 = r7.mo13690m()
            if (r7 != 0) goto L1f
            return
        L1f:
            okhttp3.g r7 = new okhttp3.g
            java.util.Map r0 = kotlin.collections.C2673x.m14144d()
            r7.<init>(r1, r0)
            r8.add(r7)
            return
        L2c:
            r4 = 61
            int r5 = p160x4.C3479d.m17134J(r7, r4)
            boolean r6 = m7493g(r7)
            if (r2 != 0) goto L67
            if (r6 != 0) goto L40
            boolean r2 = r7.mo13690m()
            if (r2 == 0) goto L67
        L40:
            okhttp3.g r2 = new okhttp3.g
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            java.lang.String r3 = "="
            java.lang.String r3 = kotlin.text.C2741k.m14417u(r3, r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.util.Map r3 = java.util.Collections.singletonMap(r0, r3)
            java.lang.String r4 = "singletonMap<String, Str…ek + \"=\".repeat(eqCount))"
            kotlin.jvm.internal.C2706h.m14204e(r3, r4)
            r2.<init>(r1, r3)
            r8.add(r2)
            goto L1
        L67:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r6 = p160x4.C3479d.m17134J(r7, r4)
            int r5 = r5 + r6
        L71:
            if (r3 != 0) goto L81
            java.lang.String r3 = m7491e(r7)
            boolean r5 = m7493g(r7)
            if (r5 != 0) goto Lba
            int r5 = p160x4.C3479d.m17134J(r7, r4)
        L81:
            if (r5 == 0) goto Lba
            r6 = 1
            if (r5 <= r6) goto L87
            return
        L87:
            boolean r6 = m7493g(r7)
            if (r6 == 0) goto L8e
            return
        L8e:
            r6 = 34
            boolean r6 = m7494h(r7, r6)
            if (r6 == 0) goto L9b
            java.lang.String r6 = m7490d(r7)
            goto L9f
        L9b:
            java.lang.String r6 = m7491e(r7)
        L9f:
            if (r6 != 0) goto La2
            return
        La2:
            java.lang.Object r3 = r2.put(r3, r6)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto Lab
            return
        Lab:
            boolean r3 = m7493g(r7)
            if (r3 != 0) goto Lb8
            boolean r3 = r7.mo13690m()
            if (r3 != 0) goto Lb8
            return
        Lb8:
            r3 = r0
            goto L71
        Lba:
            okhttp3.g r4 = new okhttp3.g
            r4.<init>(r1, r2)
            r8.add(r4)
            r1 = r3
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: p013b5.C1351e.m7489c(i5.c, java.util.List):void");
    }

    /* renamed from: d */
    private static final String m7490d(C2557c c2557c) {
        if (!(c2557c.readByte() == 34)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        C2557c c2557c2 = new C2557c();
        while (true) {
            long m13696s = c2557c.m13696s(f6057a);
            if (m13696s == -1) {
                return null;
            }
            if (c2557c.m13693p(m13696s) == 34) {
                c2557c2.mo7624v(c2557c, m13696s);
                c2557c.readByte();
                return c2557c2.m13663H();
            }
            if (c2557c.size() == m13696s + 1) {
                return null;
            }
            c2557c2.mo7624v(c2557c, m13696s);
            c2557c.readByte();
            c2557c2.mo7624v(c2557c, 1L);
        }
    }

    /* renamed from: e */
    private static final String m7491e(C2557c c2557c) {
        long m13696s = c2557c.m13696s(f6058b);
        if (m13696s == -1) {
            m13696s = c2557c.size();
        }
        if (m13696s != 0) {
            return c2557c.m13664I(m13696s);
        }
        return null;
    }

    /* renamed from: f */
    public static final void m7492f(InterfaceC3107o interfaceC3107o, C3113u url, C3112t headers) {
        C2706h.m14205f(interfaceC3107o, "<this>");
        C2706h.m14205f(url, "url");
        C2706h.m14205f(headers, "headers");
        if (interfaceC3107o == InterfaceC3107o.f13698b) {
            return;
        }
        List<C3106n> m15764e = C3106n.f13683j.m15764e(url, headers);
        if (m15764e.isEmpty()) {
            return;
        }
        interfaceC3107o.mo15766b(url, m15764e);
    }

    /* renamed from: g */
    private static final boolean m7493g(C2557c c2557c) {
        boolean z5 = false;
        while (!c2557c.mo13690m()) {
            byte m13693p = c2557c.m13693p(0L);
            boolean z6 = true;
            if (m13693p != 44) {
                if (m13693p != 32 && m13693p != 9) {
                    z6 = false;
                }
                if (!z6) {
                    break;
                }
                c2557c.readByte();
            } else {
                c2557c.readByte();
                z5 = true;
            }
        }
        return z5;
    }

    /* renamed from: h */
    private static final boolean m7494h(C2557c c2557c, byte b6) {
        return !c2557c.mo13690m() && c2557c.m13693p(0L) == b6;
    }
}
