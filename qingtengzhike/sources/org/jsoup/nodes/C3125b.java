package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jsoup.SerializationException;
import org.jsoup.helper.C3121a;
import org.jsoup.nodes.Document;
import org.jsoup.parser.C3241d;
import p105o5.C3067a;
import p105o5.C3068b;

/* renamed from: org.jsoup.nodes.b */
/* loaded from: classes.dex */
public class C3125b implements Iterable<C3124a>, Cloneable {

    /* renamed from: h */
    private static final String[] f13864h = new String[0];

    /* renamed from: c */
    private int f13865c = 0;

    /* renamed from: f */
    String[] f13866f;

    /* renamed from: g */
    String[] f13867g;

    /* renamed from: org.jsoup.nodes.b$a */
    class a implements Iterator<C3124a> {

        /* renamed from: c */
        int f13868c = 0;

        a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3124a next() {
            C3125b c3125b = C3125b.this;
            String[] strArr = c3125b.f13866f;
            int i6 = this.f13868c;
            C3124a c3124a = new C3124a(strArr[i6], c3125b.f13867g[i6], c3125b);
            this.f13868c++;
            return c3124a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.f13868c < C3125b.this.f13865c) {
                C3125b c3125b = C3125b.this;
                if (!c3125b.m16139v(c3125b.f13866f[this.f13868c])) {
                    break;
                }
                this.f13868c++;
            }
            return this.f13868c < C3125b.this.f13865c;
        }

        @Override // java.util.Iterator
        public void remove() {
            C3125b c3125b = C3125b.this;
            int i6 = this.f13868c - 1;
            this.f13868c = i6;
            c3125b.m16130A(i6);
        }
    }

    public C3125b() {
        String[] strArr = f13864h;
        this.f13866f = strArr;
        this.f13867g = strArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public void m16130A(int i6) {
        C3121a.m16002b(i6 >= this.f13865c);
        int i7 = (this.f13865c - i6) - 1;
        if (i7 > 0) {
            String[] strArr = this.f13866f;
            int i8 = i6 + 1;
            System.arraycopy(strArr, i8, strArr, i6, i7);
            String[] strArr2 = this.f13867g;
            System.arraycopy(strArr2, i8, strArr2, i6, i7);
        }
        int i9 = this.f13865c - 1;
        this.f13865c = i9;
        this.f13866f[i9] = null;
        this.f13867g[i9] = null;
    }

    /* renamed from: h */
    private void m16134h(int i6) {
        C3121a.m16003c(i6 >= this.f13865c);
        String[] strArr = this.f13866f;
        int length = strArr.length;
        if (length >= i6) {
            return;
        }
        int i7 = length >= 2 ? this.f13865c * 2 : 2;
        if (i6 <= i7) {
            i6 = i7;
        }
        this.f13866f = m16136k(strArr, i6);
        this.f13867g = m16136k(this.f13867g, i6);
    }

    /* renamed from: i */
    static String m16135i(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: k */
    private static String[] m16136k(String[] strArr, int i6) {
        String[] strArr2 = new String[i6];
        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i6));
        return strArr2;
    }

    /* renamed from: t */
    private int m16137t(String str) {
        C3121a.m16009i(str);
        for (int i6 = 0; i6 < this.f13865c; i6++) {
            if (str.equalsIgnoreCase(this.f13866f[i6])) {
                return i6;
            }
        }
        return -1;
    }

    /* renamed from: u */
    static String m16138u(String str) {
        return '/' + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public boolean m16139v(String str) {
        return str != null && str.length() > 1 && str.charAt(0) == '/';
    }

    /* renamed from: B */
    public void m16140B(String str) {
        int m16153s = m16153s(str);
        if (m16153s != -1) {
            m16130A(m16153s);
        }
    }

    /* renamed from: C */
    public void m16141C(String str) {
        int m16137t = m16137t(str);
        if (m16137t != -1) {
            m16130A(m16137t);
        }
    }

    /* renamed from: d */
    public C3125b m16142d(String str, String str2) {
        m16134h(this.f13865c + 1);
        String[] strArr = this.f13866f;
        int i6 = this.f13865c;
        strArr[i6] = str;
        this.f13867g[i6] = str2;
        this.f13865c = i6 + 1;
        return this;
    }

    /* renamed from: e */
    public void m16143e(C3125b c3125b) {
        if (c3125b.size() == 0) {
            return;
        }
        m16134h(this.f13865c + c3125b.f13865c);
        Iterator<C3124a> it = c3125b.iterator();
        while (it.hasNext()) {
            m16156y(it.next());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3125b c3125b = (C3125b) obj;
        if (this.f13865c == c3125b.f13865c && Arrays.equals(this.f13866f, c3125b.f13866f)) {
            return Arrays.equals(this.f13867g, c3125b.f13867g);
        }
        return false;
    }

    /* renamed from: g */
    public List<C3124a> m16144g() {
        ArrayList arrayList = new ArrayList(this.f13865c);
        for (int i6 = 0; i6 < this.f13865c; i6++) {
            if (!m16139v(this.f13866f[i6])) {
                arrayList.add(new C3124a(this.f13866f[i6], this.f13867g[i6], this));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int hashCode() {
        return (((this.f13865c * 31) + Arrays.hashCode(this.f13866f)) * 31) + Arrays.hashCode(this.f13867g);
    }

    public boolean isEmpty() {
        return this.f13865c == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<C3124a> iterator() {
        return new a();
    }

    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public C3125b clone() {
        try {
            C3125b c3125b = (C3125b) super.clone();
            c3125b.f13865c = this.f13865c;
            this.f13866f = m16136k(this.f13866f, this.f13865c);
            this.f13867g = m16136k(this.f13867g, this.f13865c);
            return c3125b;
        } catch (CloneNotSupportedException e6) {
            throw new RuntimeException(e6);
        }
    }

    /* renamed from: l */
    public int m16146l(C3241d c3241d) {
        String str;
        int i6 = 0;
        if (isEmpty()) {
            return 0;
        }
        boolean m16392d = c3241d.m16392d();
        int i7 = 0;
        while (i6 < this.f13866f.length) {
            int i8 = i6 + 1;
            int i9 = i8;
            while (true) {
                String[] strArr = this.f13866f;
                if (i9 < strArr.length && (str = strArr[i9]) != null) {
                    if (!m16392d || !strArr[i6].equals(str)) {
                        if (!m16392d) {
                            String[] strArr2 = this.f13866f;
                            if (!strArr2[i6].equalsIgnoreCase(strArr2[i9])) {
                            }
                        }
                        i9++;
                    }
                    i7++;
                    m16130A(i9);
                    i9--;
                    i9++;
                }
            }
            i6 = i8;
        }
        return i7;
    }

    /* renamed from: m */
    public String m16147m(String str) {
        int m16153s = m16153s(str);
        return m16153s == -1 ? "" : m16135i(this.f13867g[m16153s]);
    }

    /* renamed from: n */
    public String m16148n(String str) {
        int m16137t = m16137t(str);
        return m16137t == -1 ? "" : m16135i(this.f13867g[m16137t]);
    }

    /* renamed from: o */
    public boolean m16149o(String str) {
        return m16153s(str) != -1;
    }

    /* renamed from: p */
    public boolean m16150p(String str) {
        return m16137t(str) != -1;
    }

    /* renamed from: q */
    public String m16151q() {
        StringBuilder m15326b = C3068b.m15326b();
        try {
            m16152r(m15326b, new Document("").m16017p1());
            return C3068b.m15337m(m15326b);
        } catch (IOException e6) {
            throw new SerializationException(e6);
        }
    }

    /* renamed from: r */
    final void m16152r(Appendable appendable, Document.OutputSettings outputSettings) {
        int i6 = this.f13865c;
        for (int i7 = 0; i7 < i6; i7++) {
            if (!m16139v(this.f13866f[i7])) {
                String str = this.f13866f[i7];
                String str2 = this.f13867g[i7];
                appendable.append(' ').append(str);
                if (!C3124a.m16123j(str, str2, outputSettings)) {
                    appendable.append("=\"");
                    if (str2 == null) {
                        str2 = "";
                    }
                    Entities.m16117e(appendable, str2, outputSettings, true, false, false);
                    appendable.append('\"');
                }
            }
        }
    }

    /* renamed from: s */
    int m16153s(String str) {
        C3121a.m16009i(str);
        for (int i6 = 0; i6 < this.f13865c; i6++) {
            if (str.equals(this.f13866f[i6])) {
                return i6;
            }
        }
        return -1;
    }

    public int size() {
        int i6 = 0;
        for (int i7 = 0; i7 < this.f13865c; i7++) {
            if (!m16139v(this.f13866f[i7])) {
                i6++;
            }
        }
        return i6;
    }

    public String toString() {
        return m16151q();
    }

    /* renamed from: w */
    public void m16154w() {
        for (int i6 = 0; i6 < this.f13865c; i6++) {
            String[] strArr = this.f13866f;
            strArr[i6] = C3067a.m15322a(strArr[i6]);
        }
    }

    /* renamed from: x */
    public C3125b m16155x(String str, String str2) {
        C3121a.m16009i(str);
        int m16153s = m16153s(str);
        if (m16153s != -1) {
            this.f13867g[m16153s] = str2;
        } else {
            m16142d(str, str2);
        }
        return this;
    }

    /* renamed from: y */
    public C3125b m16156y(C3124a c3124a) {
        C3121a.m16009i(c3124a);
        m16155x(c3124a.getKey(), c3124a.getValue());
        c3124a.f13863g = this;
        return this;
    }

    /* renamed from: z */
    void m16157z(String str, String str2) {
        int m16137t = m16137t(str);
        if (m16137t == -1) {
            m16142d(str, str2);
            return;
        }
        this.f13867g[m16137t] = str2;
        if (this.f13866f[m16137t].equals(str)) {
            return;
        }
        this.f13866f[m16137t] = str;
    }
}
