package kotlin.text;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.AbstractC2672w;
import kotlin.collections.C2657h;
import kotlin.collections.C2658i;
import kotlin.collections.C2661l;
import kotlin.collections.C2663n;
import kotlin.jvm.internal.C2706h;
import kotlin.sequences.InterfaceC2720g;
import kotlin.sequences.SequencesKt___SequencesKt;
import p041f4.C2447f;
import p097n4.InterfaceC3031l;
import p097n4.InterfaceC3035p;
import p124r4.C3303a;
import p124r4.C3305c;
import p124r4.C3308f;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class StringsKt__StringsKt extends C2749s {
    /* renamed from: A0 */
    public static /* synthetic */ String m14316A0(String str, String str2, String str3, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str3 = str;
        }
        return m14365y0(str, str2, str3);
    }

    /* renamed from: B0 */
    public static CharSequence m14317B0(CharSequence charSequence) {
        C2706h.m14205f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i6 = 0;
        boolean z5 = false;
        while (i6 <= length) {
            boolean m14370c = C2732b.m14370c(charSequence.charAt(!z5 ? i6 : length));
            if (z5) {
                if (!m14370c) {
                    break;
                }
                length--;
            } else if (m14370c) {
                i6++;
            } else {
                z5 = true;
            }
        }
        return charSequence.subSequence(i6, length + 1);
    }

    /* renamed from: E */
    public static final boolean m14319E(CharSequence charSequence, char c6, boolean z5) {
        C2706h.m14205f(charSequence, "<this>");
        return m14332R(charSequence, c6, 0, z5, 2, null) >= 0;
    }

    /* renamed from: F */
    public static final boolean m14320F(CharSequence charSequence, CharSequence other, boolean z5) {
        C2706h.m14205f(charSequence, "<this>");
        C2706h.m14205f(other, "other");
        if (other instanceof String) {
            if (m14333S(charSequence, (String) other, 0, z5, 2, null) >= 0) {
                return true;
            }
        } else if (m14331Q(charSequence, other, 0, charSequence.length(), z5, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: G */
    public static /* synthetic */ boolean m14321G(CharSequence charSequence, char c6, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return m14319E(charSequence, c6, z5);
    }

    /* renamed from: H */
    public static /* synthetic */ boolean m14322H(CharSequence charSequence, CharSequence charSequence2, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return m14320F(charSequence, charSequence2, z5);
    }

    /* renamed from: I */
    public static final boolean m14323I(CharSequence charSequence, CharSequence suffix, boolean z5) {
        C2706h.m14205f(charSequence, "<this>");
        C2706h.m14205f(suffix, "suffix");
        return (!z5 && (charSequence instanceof String) && (suffix instanceof String)) ? C2749s.m14435p((String) charSequence, (String) suffix, false, 2, null) : m14346f0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z5);
    }

    /* renamed from: J */
    public static /* synthetic */ boolean m14324J(CharSequence charSequence, CharSequence charSequence2, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return m14323I(charSequence, charSequence2, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0091, code lost:
    
        return p041f4.C2447f.m13276a(java.lang.Integer.valueOf(r12), r9);
     */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Pair<java.lang.Integer, java.lang.String> m14325K(java.lang.CharSequence r10, java.util.Collection<java.lang.String> r11, int r12, boolean r13, boolean r14) {
        /*
            r0 = 0
            if (r13 != 0) goto L2d
            int r1 = r11.size()
            r2 = 1
            if (r1 != r2) goto L2d
            java.lang.Object r11 = kotlin.collections.C2660k.m14062S(r11)
            java.lang.String r11 = (java.lang.String) r11
            r4 = 0
            r5 = 4
            r6 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            if (r14 != 0) goto L1d
            int r10 = kotlin.text.C2741k.m14399S(r1, r2, r3, r4, r5, r6)
            goto L21
        L1d:
            int r10 = kotlin.text.C2741k.m14401X(r1, r2, r3, r4, r5, r6)
        L21:
            if (r10 >= 0) goto L24
            goto L2c
        L24:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            kotlin.Pair r0 = p041f4.C2447f.m13276a(r10, r11)
        L2c:
            return r0
        L2d:
            r1 = 0
            if (r14 != 0) goto L3e
            r4.c r14 = new r4.c
            int r12 = p124r4.C3306d.m16634b(r12, r1)
            int r1 = r10.length()
            r14.<init>(r12, r1)
            goto L4a
        L3e:
            int r14 = m14327M(r10)
            int r12 = p124r4.C3306d.m16636d(r12, r14)
            r4.a r14 = p124r4.C3306d.m16639g(r12, r1)
        L4a:
            boolean r12 = r10 instanceof java.lang.String
            if (r12 == 0) goto L96
            int r12 = r14.m16624a()
            int r1 = r14.m16625b()
            int r14 = r14.m16626c()
            if (r14 <= 0) goto L5e
            if (r12 <= r1) goto L62
        L5e:
            if (r14 >= 0) goto Ld4
            if (r1 > r12) goto Ld4
        L62:
            java.util.Iterator r8 = r11.iterator()
        L66:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L84
            java.lang.Object r9 = r8.next()
            r2 = r9
            java.lang.String r2 = (java.lang.String) r2
            r3 = 0
            r4 = r10
            java.lang.String r4 = (java.lang.String) r4
            int r6 = r2.length()
            r5 = r12
            r7 = r13
            boolean r2 = kotlin.text.C2749s.m14438s(r2, r3, r4, r5, r6, r7)
            if (r2 == 0) goto L66
            goto L85
        L84:
            r9 = r0
        L85:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L92
        L89:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)
            kotlin.Pair r10 = p041f4.C2447f.m13276a(r10, r9)
            return r10
        L92:
            if (r12 == r1) goto Ld4
            int r12 = r12 + r14
            goto L62
        L96:
            int r12 = r14.m16624a()
            int r1 = r14.m16625b()
            int r14 = r14.m16626c()
            if (r14 <= 0) goto La6
            if (r12 <= r1) goto Laa
        La6:
            if (r14 >= 0) goto Ld4
            if (r1 > r12) goto Ld4
        Laa:
            java.util.Iterator r8 = r11.iterator()
        Lae:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto Lca
            java.lang.Object r9 = r8.next()
            r2 = r9
            java.lang.String r2 = (java.lang.String) r2
            r3 = 0
            int r6 = r2.length()
            r4 = r10
            r5 = r12
            r7 = r13
            boolean r2 = m14346f0(r2, r3, r4, r5, r6, r7)
            if (r2 == 0) goto Lae
            goto Lcb
        Lca:
            r9 = r0
        Lcb:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto Ld0
            goto L89
        Ld0:
            if (r12 == r1) goto Ld4
            int r12 = r12 + r14
            goto Laa
        Ld4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.StringsKt__StringsKt.m14325K(java.lang.CharSequence, java.util.Collection, int, boolean, boolean):kotlin.Pair");
    }

    /* renamed from: L */
    public static final C3305c m14326L(CharSequence charSequence) {
        C2706h.m14205f(charSequence, "<this>");
        return new C3305c(0, charSequence.length() - 1);
    }

    /* renamed from: M */
    public static final int m14327M(CharSequence charSequence) {
        C2706h.m14205f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* renamed from: N */
    public static final int m14328N(CharSequence charSequence, char c6, int i6, boolean z5) {
        C2706h.m14205f(charSequence, "<this>");
        return (z5 || !(charSequence instanceof String)) ? m14334T(charSequence, new char[]{c6}, i6, z5) : ((String) charSequence).indexOf(c6, i6);
    }

    /* renamed from: O */
    public static final int m14329O(CharSequence charSequence, String string, int i6, boolean z5) {
        C2706h.m14205f(charSequence, "<this>");
        C2706h.m14205f(string, "string");
        return (z5 || !(charSequence instanceof String)) ? m14331Q(charSequence, string, i6, charSequence.length(), z5, false, 16, null) : ((String) charSequence).indexOf(string, i6);
    }

    /* renamed from: P */
    private static final int m14330P(CharSequence charSequence, CharSequence charSequence2, int i6, int i7, boolean z5, boolean z6) {
        int m16645d;
        int m16643b;
        C3303a m16648g;
        int m16643b2;
        int m16645d2;
        if (z6) {
            m16645d = C3308f.m16645d(i6, m14327M(charSequence));
            m16643b = C3308f.m16643b(i7, 0);
            m16648g = C3308f.m16648g(m16645d, m16643b);
        } else {
            m16643b2 = C3308f.m16643b(i6, 0);
            m16645d2 = C3308f.m16645d(i7, charSequence.length());
            m16648g = new C3305c(m16643b2, m16645d2);
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int m16624a = m16648g.m16624a();
            int m16625b = m16648g.m16625b();
            int m16626c = m16648g.m16626c();
            if ((m16626c <= 0 || m16624a > m16625b) && (m16626c >= 0 || m16625b > m16624a)) {
                return -1;
            }
            while (!C2749s.m14438s((String) charSequence2, 0, (String) charSequence, m16624a, charSequence2.length(), z5)) {
                if (m16624a == m16625b) {
                    return -1;
                }
                m16624a += m16626c;
            }
            return m16624a;
        }
        int m16624a2 = m16648g.m16624a();
        int m16625b2 = m16648g.m16625b();
        int m16626c2 = m16648g.m16626c();
        if ((m16626c2 <= 0 || m16624a2 > m16625b2) && (m16626c2 >= 0 || m16625b2 > m16624a2)) {
            return -1;
        }
        while (!m14346f0(charSequence2, 0, charSequence, m16624a2, charSequence2.length(), z5)) {
            if (m16624a2 == m16625b2) {
                return -1;
            }
            m16624a2 += m16626c2;
        }
        return m16624a2;
    }

    /* renamed from: Q */
    static /* synthetic */ int m14331Q(CharSequence charSequence, CharSequence charSequence2, int i6, int i7, boolean z5, boolean z6, int i8, Object obj) {
        return m14330P(charSequence, charSequence2, i6, i7, z5, (i8 & 16) != 0 ? false : z6);
    }

    /* renamed from: R */
    public static /* synthetic */ int m14332R(CharSequence charSequence, char c6, int i6, boolean z5, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        if ((i7 & 4) != 0) {
            z5 = false;
        }
        return m14328N(charSequence, c6, i6, z5);
    }

    /* renamed from: S */
    public static /* synthetic */ int m14333S(CharSequence charSequence, String str, int i6, boolean z5, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        if ((i7 & 4) != 0) {
            z5 = false;
        }
        return m14329O(charSequence, str, i6, z5);
    }

    /* renamed from: T */
    public static final int m14334T(CharSequence charSequence, char[] chars, int i6, boolean z5) {
        int m16643b;
        boolean z6;
        char m14042s;
        C2706h.m14205f(charSequence, "<this>");
        C2706h.m14205f(chars, "chars");
        if (!z5 && chars.length == 1 && (charSequence instanceof String)) {
            m14042s = C2658i.m14042s(chars);
            return ((String) charSequence).indexOf(m14042s, i6);
        }
        m16643b = C3308f.m16643b(i6, 0);
        AbstractC2672w it = new C3305c(m16643b, m14327M(charSequence)).iterator();
        while (it.hasNext()) {
            int nextInt = it.nextInt();
            char charAt = charSequence.charAt(nextInt);
            int length = chars.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    z6 = false;
                    break;
                }
                if (C2733c.m14371d(chars[i7], charAt, z5)) {
                    z6 = true;
                    break;
                }
                i7++;
            }
            if (z6) {
                return nextInt;
            }
        }
        return -1;
    }

    /* renamed from: U */
    public static final int m14335U(CharSequence charSequence, char c6, int i6, boolean z5) {
        C2706h.m14205f(charSequence, "<this>");
        return (z5 || !(charSequence instanceof String)) ? m14339Y(charSequence, new char[]{c6}, i6, z5) : ((String) charSequence).lastIndexOf(c6, i6);
    }

    /* renamed from: V */
    public static final int m14336V(CharSequence charSequence, String string, int i6, boolean z5) {
        C2706h.m14205f(charSequence, "<this>");
        C2706h.m14205f(string, "string");
        return (z5 || !(charSequence instanceof String)) ? m14330P(charSequence, string, i6, 0, z5, true) : ((String) charSequence).lastIndexOf(string, i6);
    }

    /* renamed from: W */
    public static /* synthetic */ int m14337W(CharSequence charSequence, char c6, int i6, boolean z5, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = m14327M(charSequence);
        }
        if ((i7 & 4) != 0) {
            z5 = false;
        }
        return m14335U(charSequence, c6, i6, z5);
    }

    /* renamed from: X */
    public static /* synthetic */ int m14338X(CharSequence charSequence, String str, int i6, boolean z5, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = m14327M(charSequence);
        }
        if ((i7 & 4) != 0) {
            z5 = false;
        }
        return m14336V(charSequence, str, i6, z5);
    }

    /* renamed from: Y */
    public static final int m14339Y(CharSequence charSequence, char[] chars, int i6, boolean z5) {
        int m16645d;
        char m14042s;
        C2706h.m14205f(charSequence, "<this>");
        C2706h.m14205f(chars, "chars");
        if (!z5 && chars.length == 1 && (charSequence instanceof String)) {
            m14042s = C2658i.m14042s(chars);
            return ((String) charSequence).lastIndexOf(m14042s, i6);
        }
        for (m16645d = C3308f.m16645d(i6, m14327M(charSequence)); -1 < m16645d; m16645d--) {
            char charAt = charSequence.charAt(m16645d);
            int length = chars.length;
            boolean z6 = false;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    break;
                }
                if (C2733c.m14371d(chars[i7], charAt, z5)) {
                    z6 = true;
                    break;
                }
                i7++;
            }
            if (z6) {
                return m16645d;
            }
        }
        return -1;
    }

    /* renamed from: Z */
    public static final InterfaceC2720g<String> m14340Z(CharSequence charSequence) {
        C2706h.m14205f(charSequence, "<this>");
        return m14354n0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    /* renamed from: a0 */
    public static final List<String> m14341a0(CharSequence charSequence) {
        List<String> m14261t;
        C2706h.m14205f(charSequence, "<this>");
        m14261t = SequencesKt___SequencesKt.m14261t(m14340Z(charSequence));
        return m14261t;
    }

    /* renamed from: b0 */
    private static final InterfaceC2720g<C3305c> m14342b0(CharSequence charSequence, final char[] cArr, int i6, final boolean z5, int i7) {
        m14349i0(i7);
        return new C2735e(charSequence, i6, i7, new InterfaceC3035p<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>>() { // from class: kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // p097n4.InterfaceC3035p
            public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> invoke(CharSequence charSequence2, Integer num) {
                return invoke(charSequence2, num.intValue());
            }

            public final Pair<Integer, Integer> invoke(CharSequence $receiver, int i8) {
                C2706h.m14205f($receiver, "$this$$receiver");
                int m14334T = StringsKt__StringsKt.m14334T($receiver, cArr, i8, z5);
                if (m14334T < 0) {
                    return null;
                }
                return C2447f.m13276a(Integer.valueOf(m14334T), 1);
            }
        });
    }

    /* renamed from: c0 */
    private static final InterfaceC2720g<C3305c> m14343c0(CharSequence charSequence, String[] strArr, int i6, final boolean z5, int i7) {
        final List m14026c;
        m14349i0(i7);
        m14026c = C2657h.m14026c(strArr);
        return new C2735e(charSequence, i6, i7, new InterfaceC3035p<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>>() { // from class: kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // p097n4.InterfaceC3035p
            public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> invoke(CharSequence charSequence2, Integer num) {
                return invoke(charSequence2, num.intValue());
            }

            public final Pair<Integer, Integer> invoke(CharSequence $receiver, int i8) {
                Pair m14325K;
                C2706h.m14205f($receiver, "$this$$receiver");
                m14325K = StringsKt__StringsKt.m14325K($receiver, m14026c, i8, z5, false);
                if (m14325K != null) {
                    return C2447f.m13276a(m14325K.getFirst(), Integer.valueOf(((String) m14325K.getSecond()).length()));
                }
                return null;
            }
        });
    }

    /* renamed from: d0 */
    static /* synthetic */ InterfaceC2720g m14344d0(CharSequence charSequence, char[] cArr, int i6, boolean z5, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            z5 = false;
        }
        if ((i8 & 8) != 0) {
            i7 = 0;
        }
        return m14342b0(charSequence, cArr, i6, z5, i7);
    }

    /* renamed from: e0 */
    static /* synthetic */ InterfaceC2720g m14345e0(CharSequence charSequence, String[] strArr, int i6, boolean z5, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            z5 = false;
        }
        if ((i8 & 8) != 0) {
            i7 = 0;
        }
        return m14343c0(charSequence, strArr, i6, z5, i7);
    }

    /* renamed from: f0 */
    public static final boolean m14346f0(CharSequence charSequence, int i6, CharSequence other, int i7, int i8, boolean z5) {
        C2706h.m14205f(charSequence, "<this>");
        C2706h.m14205f(other, "other");
        if (i7 < 0 || i6 < 0 || i6 > charSequence.length() - i8 || i7 > other.length() - i8) {
            return false;
        }
        for (int i9 = 0; i9 < i8; i9++) {
            if (!C2733c.m14371d(charSequence.charAt(i6 + i9), other.charAt(i7 + i9), z5)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g0 */
    public static String m14347g0(String str, CharSequence prefix) {
        C2706h.m14205f(str, "<this>");
        C2706h.m14205f(prefix, "prefix");
        if (!m14356p0(str, prefix, false, 2, null)) {
            return str;
        }
        String substring = str.substring(prefix.length());
        C2706h.m14204e(substring, "this as java.lang.String).substring(startIndex)");
        return substring;
    }

    /* renamed from: h0 */
    public static String m14348h0(String str, CharSequence suffix) {
        C2706h.m14205f(str, "<this>");
        C2706h.m14205f(suffix, "suffix");
        if (!m14324J(str, suffix, false, 2, null)) {
            return str;
        }
        String substring = str.substring(0, str.length() - suffix.length());
        C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: i0 */
    public static final void m14349i0(int i6) {
        if (i6 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i6).toString());
    }

    /* renamed from: j0 */
    public static final List<String> m14350j0(CharSequence charSequence, char[] delimiters, boolean z5, int i6) {
        Iterable m14248g;
        C2706h.m14205f(charSequence, "<this>");
        C2706h.m14205f(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return m14351k0(charSequence, String.valueOf(delimiters[0]), z5, i6);
        }
        m14248g = SequencesKt___SequencesKt.m14248g(m14344d0(charSequence, delimiters, 0, z5, i6, 2, null));
        ArrayList arrayList = new ArrayList(C2663n.m14101p(m14248g, 10));
        Iterator it = m14248g.iterator();
        while (it.hasNext()) {
            arrayList.add(m14357q0(charSequence, (C3305c) it.next()));
        }
        return arrayList;
    }

    /* renamed from: k0 */
    private static final List<String> m14351k0(CharSequence charSequence, String str, boolean z5, int i6) {
        m14349i0(i6);
        int i7 = 0;
        int m14329O = m14329O(charSequence, str, 0, z5);
        if (m14329O == -1 || i6 == 1) {
            return C2661l.m14087b(charSequence.toString());
        }
        boolean z6 = i6 > 0;
        ArrayList arrayList = new ArrayList(z6 ? C3308f.m16645d(i6, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(i7, m14329O).toString());
            i7 = str.length() + m14329O;
            if (z6 && arrayList.size() == i6 - 1) {
                break;
            }
            m14329O = m14329O(charSequence, str, i7, z5);
        } while (m14329O != -1);
        arrayList.add(charSequence.subSequence(i7, charSequence.length()).toString());
        return arrayList;
    }

    /* renamed from: l0 */
    public static /* synthetic */ List m14352l0(CharSequence charSequence, char[] cArr, boolean z5, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z5 = false;
        }
        if ((i7 & 4) != 0) {
            i6 = 0;
        }
        return m14350j0(charSequence, cArr, z5, i6);
    }

    /* renamed from: m0 */
    public static final InterfaceC2720g<String> m14353m0(final CharSequence charSequence, String[] delimiters, boolean z5, int i6) {
        InterfaceC2720g<String> m14257p;
        C2706h.m14205f(charSequence, "<this>");
        C2706h.m14205f(delimiters, "delimiters");
        m14257p = SequencesKt___SequencesKt.m14257p(m14345e0(charSequence, delimiters, 0, z5, i6, 2, null), new InterfaceC3031l<C3305c, String>() { // from class: kotlin.text.StringsKt__StringsKt$splitToSequence$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // p097n4.InterfaceC3031l
            public final String invoke(C3305c it) {
                C2706h.m14205f(it, "it");
                return StringsKt__StringsKt.m14357q0(charSequence, it);
            }
        });
        return m14257p;
    }

    /* renamed from: n0 */
    public static /* synthetic */ InterfaceC2720g m14354n0(CharSequence charSequence, String[] strArr, boolean z5, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z5 = false;
        }
        if ((i7 & 4) != 0) {
            i6 = 0;
        }
        return m14353m0(charSequence, strArr, z5, i6);
    }

    /* renamed from: o0 */
    public static final boolean m14355o0(CharSequence charSequence, CharSequence prefix, boolean z5) {
        C2706h.m14205f(charSequence, "<this>");
        C2706h.m14205f(prefix, "prefix");
        return (!z5 && (charSequence instanceof String) && (prefix instanceof String)) ? C2749s.m14431C((String) charSequence, (String) prefix, false, 2, null) : m14346f0(charSequence, 0, prefix, 0, prefix.length(), z5);
    }

    /* renamed from: p0 */
    public static /* synthetic */ boolean m14356p0(CharSequence charSequence, CharSequence charSequence2, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return m14355o0(charSequence, charSequence2, z5);
    }

    /* renamed from: q0 */
    public static final String m14357q0(CharSequence charSequence, C3305c range) {
        C2706h.m14205f(charSequence, "<this>");
        C2706h.m14205f(range, "range");
        return charSequence.subSequence(range.m16632h().intValue(), range.m16631g().intValue() + 1).toString();
    }

    /* renamed from: r0 */
    public static final String m14358r0(String str, char c6, String missingDelimiterValue) {
        C2706h.m14205f(str, "<this>");
        C2706h.m14205f(missingDelimiterValue, "missingDelimiterValue");
        int m14332R = m14332R(str, c6, 0, false, 6, null);
        if (m14332R == -1) {
            return missingDelimiterValue;
        }
        String substring = str.substring(m14332R + 1, str.length());
        C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: s0 */
    public static final String m14359s0(String str, String delimiter, String missingDelimiterValue) {
        C2706h.m14205f(str, "<this>");
        C2706h.m14205f(delimiter, "delimiter");
        C2706h.m14205f(missingDelimiterValue, "missingDelimiterValue");
        int m14333S = m14333S(str, delimiter, 0, false, 6, null);
        if (m14333S == -1) {
            return missingDelimiterValue;
        }
        String substring = str.substring(m14333S + delimiter.length(), str.length());
        C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: t0 */
    public static /* synthetic */ String m14360t0(String str, char c6, String str2, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str2 = str;
        }
        return m14358r0(str, c6, str2);
    }

    /* renamed from: u0 */
    public static /* synthetic */ String m14361u0(String str, String str2, String str3, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str3 = str;
        }
        return m14359s0(str, str2, str3);
    }

    /* renamed from: v0 */
    public static final String m14362v0(String str, char c6, String missingDelimiterValue) {
        C2706h.m14205f(str, "<this>");
        C2706h.m14205f(missingDelimiterValue, "missingDelimiterValue");
        int m14337W = m14337W(str, c6, 0, false, 6, null);
        if (m14337W == -1) {
            return missingDelimiterValue;
        }
        String substring = str.substring(m14337W + 1, str.length());
        C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: w0 */
    public static /* synthetic */ String m14363w0(String str, char c6, String str2, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str2 = str;
        }
        return m14362v0(str, c6, str2);
    }

    /* renamed from: x0 */
    public static final String m14364x0(String str, char c6, String missingDelimiterValue) {
        C2706h.m14205f(str, "<this>");
        C2706h.m14205f(missingDelimiterValue, "missingDelimiterValue");
        int m14332R = m14332R(str, c6, 0, false, 6, null);
        if (m14332R == -1) {
            return missingDelimiterValue;
        }
        String substring = str.substring(0, m14332R);
        C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: y0 */
    public static final String m14365y0(String str, String delimiter, String missingDelimiterValue) {
        C2706h.m14205f(str, "<this>");
        C2706h.m14205f(delimiter, "delimiter");
        C2706h.m14205f(missingDelimiterValue, "missingDelimiterValue");
        int m14333S = m14333S(str, delimiter, 0, false, 6, null);
        if (m14333S == -1) {
            return missingDelimiterValue;
        }
        String substring = str.substring(0, m14333S);
        C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: z0 */
    public static /* synthetic */ String m14366z0(String str, char c6, String str2, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str2 = str;
        }
        return m14364x0(str, c6, str2);
    }
}
