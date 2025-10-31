package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.C2662m;
import kotlin.collections.C2667r;
import kotlin.jvm.internal.C2700b;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import kotlin.text.StringsKt__StringsKt;
import p041f4.C2447f;
import p062i4.C2554c;
import p104o4.InterfaceC3064a;
import p160x4.C3479d;

/* renamed from: okhttp3.t */
/* loaded from: classes.dex */
public final class C3112t implements Iterable<Pair<? extends String, ? extends String>>, InterfaceC3064a {

    /* renamed from: f */
    public static final b f13713f = new b(null);

    /* renamed from: c */
    private final String[] f13714c;

    /* renamed from: okhttp3.t$a */
    public static final class a {

        /* renamed from: a */
        private final List<String> f13715a = new ArrayList(20);

        /* renamed from: a */
        public final a m15810a(String name, String value) {
            C2706h.m14205f(name, "name");
            C2706h.m14205f(value, "value");
            b bVar = C3112t.f13713f;
            bVar.m15820d(name);
            bVar.m15821e(value, name);
            m15812c(name, value);
            return this;
        }

        /* renamed from: b */
        public final a m15811b(String line) {
            C2706h.m14205f(line, "line");
            int m14332R = StringsKt__StringsKt.m14332R(line, ':', 1, false, 4, null);
            if (m14332R != -1) {
                String substring = line.substring(0, m14332R);
                C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                String substring2 = line.substring(m14332R + 1);
                C2706h.m14204e(substring2, "this as java.lang.String).substring(startIndex)");
                m15812c(substring, substring2);
            } else {
                if (line.charAt(0) == ':') {
                    line = line.substring(1);
                    C2706h.m14204e(line, "this as java.lang.String).substring(startIndex)");
                }
                m15812c("", line);
            }
            return this;
        }

        /* renamed from: c */
        public final a m15812c(String name, String value) {
            CharSequence m14317B0;
            C2706h.m14205f(name, "name");
            C2706h.m14205f(value, "value");
            this.f13715a.add(name);
            List<String> list = this.f13715a;
            m14317B0 = StringsKt__StringsKt.m14317B0(value);
            list.add(m14317B0.toString());
            return this;
        }

        /* renamed from: d */
        public final C3112t m15813d() {
            return new C3112t((String[]) this.f13715a.toArray(new String[0]), null);
        }

        /* renamed from: e */
        public final List<String> m15814e() {
            return this.f13715a;
        }

        /* renamed from: f */
        public final a m15815f(String name) {
            boolean m14436q;
            C2706h.m14205f(name, "name");
            int i6 = 0;
            while (i6 < this.f13715a.size()) {
                m14436q = C2749s.m14436q(name, this.f13715a.get(i6), true);
                if (m14436q) {
                    this.f13715a.remove(i6);
                    this.f13715a.remove(i6);
                    i6 -= 2;
                }
                i6 += 2;
            }
            return this;
        }

        /* renamed from: g */
        public final a m15816g(String name, String value) {
            C2706h.m14205f(name, "name");
            C2706h.m14205f(value, "value");
            b bVar = C3112t.f13713f;
            bVar.m15820d(name);
            bVar.m15821e(value, name);
            m15815f(name);
            m15812c(name, value);
            return this;
        }
    }

    /* renamed from: okhttp3.t$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public final void m15820d(String str) {
            if (!(str.length() > 0)) {
                throw new IllegalArgumentException("name is empty".toString());
            }
            int length = str.length();
            for (int i6 = 0; i6 < length; i6++) {
                char charAt = str.charAt(i6);
                if (!('!' <= charAt && charAt < 127)) {
                    throw new IllegalArgumentException(C3479d.m17168s("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i6), str).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:13:0x006f A[LOOP:0: B:2:0x0006->B:13:0x006f, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0024 A[SYNTHETIC] */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m15821e(java.lang.String r7, java.lang.String r8) {
            /*
                r6 = this;
                int r0 = r7.length()
                r1 = 0
                r2 = 0
            L6:
                if (r2 >= r0) goto L72
                char r3 = r7.charAt(r2)
                r4 = 9
                r5 = 1
                if (r3 == r4) goto L21
                r4 = 32
                if (r4 > r3) goto L1b
                r4 = 127(0x7f, float:1.78E-43)
                if (r3 >= r4) goto L1b
                r4 = 1
                goto L1c
            L1b:
                r4 = 0
            L1c:
                if (r4 == 0) goto L1f
                goto L21
            L1f:
                r4 = 0
                goto L22
            L21:
                r4 = 1
            L22:
                if (r4 != 0) goto L6f
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r4 = 3
                java.lang.Object[] r4 = new java.lang.Object[r4]
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r4[r1] = r3
                java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                r4[r5] = r1
                r1 = 2
                r4[r1] = r8
                java.lang.String r1 = "Unexpected char %#04x at %d in %s value"
                java.lang.String r1 = p160x4.C3479d.m17168s(r1, r4)
                r0.append(r1)
                boolean r8 = p160x4.C3479d.m17130F(r8)
                if (r8 == 0) goto L4d
                java.lang.String r7 = ""
                goto L5e
            L4d:
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r1 = ": "
                r8.append(r1)
                r8.append(r7)
                java.lang.String r7 = r8.toString()
            L5e:
                r0.append(r7)
                java.lang.String r7 = r0.toString()
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                java.lang.String r7 = r7.toString()
                r8.<init>(r7)
                throw r8
            L6f:
                int r2 = r2 + 1
                goto L6
            L72:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.C3112t.b.m15821e(java.lang.String, java.lang.String):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Incorrect condition in loop: B:4:0x0012 */
        /* renamed from: f */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String m15822f(java.lang.String[] r5, java.lang.String r6) {
            /*
                r4 = this;
                int r0 = r5.length
                int r0 = r0 + (-2)
                r1 = 0
                r2 = -2
                int r1 = p062i4.C2554c.m13618b(r0, r1, r2)
                if (r1 > r0) goto L1d
            Lb:
                r2 = r5[r0]
                r3 = 1
                boolean r2 = kotlin.text.C2741k.m14413q(r6, r2, r3)
                if (r2 == 0) goto L18
                int r0 = r0 + r3
                r5 = r5[r0]
                return r5
            L18:
                if (r0 == r1) goto L1d
                int r0 = r0 + (-2)
                goto Lb
            L1d:
                r5 = 0
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.C3112t.b.m15822f(java.lang.String[], java.lang.String):java.lang.String");
        }

        /* renamed from: g */
        public final C3112t m15823g(String... namesAndValues) {
            CharSequence m14317B0;
            C2706h.m14205f(namesAndValues, "namesAndValues");
            int i6 = 0;
            if (!(namesAndValues.length % 2 == 0)) {
                throw new IllegalArgumentException("Expected alternating header names and values".toString());
            }
            String[] strArr = (String[]) namesAndValues.clone();
            int length = strArr.length;
            for (int i7 = 0; i7 < length; i7++) {
                String str = strArr[i7];
                if (!(str != null)) {
                    throw new IllegalArgumentException("Headers cannot be null".toString());
                }
                m14317B0 = StringsKt__StringsKt.m14317B0(str);
                strArr[i7] = m14317B0.toString();
            }
            int m13618b = C2554c.m13618b(0, strArr.length - 1, 2);
            if (m13618b >= 0) {
                while (true) {
                    String str2 = strArr[i6];
                    String str3 = strArr[i6 + 1];
                    m15820d(str2);
                    m15821e(str3, str2);
                    if (i6 == m13618b) {
                        break;
                    }
                    i6 += 2;
                }
            }
            return new C3112t(strArr, null);
        }
    }

    private C3112t(String[] strArr) {
        this.f13714c = strArr;
    }

    public /* synthetic */ C3112t(String[] strArr, C2704f c2704f) {
        this(strArr);
    }

    /* renamed from: a */
    public final String m15805a(String name) {
        C2706h.m14205f(name, "name");
        return f13713f.m15822f(this.f13714c, name);
    }

    /* renamed from: b */
    public final String m15806b(int i6) {
        return this.f13714c[i6 * 2];
    }

    /* renamed from: c */
    public final a m15807c() {
        a aVar = new a();
        C2667r.m14104s(aVar.m15814e(), this.f13714c);
        return aVar;
    }

    /* renamed from: d */
    public final String m15808d(int i6) {
        return this.f13714c[(i6 * 2) + 1];
    }

    /* renamed from: e */
    public final List<String> m15809e(String name) {
        boolean m14436q;
        C2706h.m14205f(name, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i6 = 0; i6 < size; i6++) {
            m14436q = C2749s.m14436q(name, m15806b(i6), true);
            if (m14436q) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m15808d(i6));
            }
        }
        if (arrayList == null) {
            return C2662m.m14091f();
        }
        List<String> unmodifiableList = Collections.unmodifiableList(arrayList);
        C2706h.m14204e(unmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return unmodifiableList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C3112t) && Arrays.equals(this.f13714c, ((C3112t) obj).f13714c);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f13714c);
    }

    @Override // java.lang.Iterable
    public Iterator<Pair<? extends String, ? extends String>> iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i6 = 0; i6 < size; i6++) {
            pairArr[i6] = C2447f.m13276a(m15806b(i6), m15808d(i6));
        }
        return C2700b.m14193a(pairArr);
    }

    public final int size() {
        return this.f13714c.length / 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            String m15806b = m15806b(i6);
            String m15808d = m15808d(i6);
            sb.append(m15806b);
            sb.append(": ");
            if (C3479d.m17130F(m15806b)) {
                m15808d = "██";
            }
            sb.append(m15808d);
            sb.append("\n");
        }
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
