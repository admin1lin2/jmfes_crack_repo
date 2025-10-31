package org.jsoup.nodes;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import org.jsoup.SerializationException;
import org.jsoup.helper.C3121a;
import org.jsoup.nodes.Document;
import p105o5.C3068b;

/* renamed from: org.jsoup.nodes.a */
/* loaded from: classes.dex */
public class C3124a implements Map.Entry<String, String>, Cloneable {

    /* renamed from: h */
    private static final String[] f13860h = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};

    /* renamed from: c */
    private String f13861c;

    /* renamed from: f */
    private String f13862f;

    /* renamed from: g */
    C3125b f13863g;

    public C3124a(String str, String str2, C3125b c3125b) {
        C3121a.m16009i(str);
        String trim = str.trim();
        C3121a.m16007g(trim);
        this.f13861c = trim;
        this.f13862f = str2;
        this.f13863g = c3125b;
    }

    /* renamed from: g */
    protected static void m16121g(String str, String str2, Appendable appendable, Document.OutputSettings outputSettings) {
        appendable.append(str);
        if (m16123j(str, str2, outputSettings)) {
            return;
        }
        appendable.append("=\"");
        Entities.m16117e(appendable, C3125b.m16135i(str2), outputSettings, true, false, false);
        appendable.append('\"');
    }

    /* renamed from: h */
    protected static boolean m16122h(String str) {
        return Arrays.binarySearch(f13860h, str) >= 0;
    }

    /* renamed from: j */
    protected static boolean m16123j(String str, String str2, Document.OutputSettings outputSettings) {
        return outputSettings.m16035l() == Document.OutputSettings.Syntax.html && (str2 == null || (("".equals(str2) || str2.equalsIgnoreCase(str)) && m16122h(str)));
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C3124a clone() {
        try {
            return (C3124a) super.clone();
        } catch (CloneNotSupportedException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // java.util.Map.Entry
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String getKey() {
        return this.f13861c;
    }

    @Override // java.util.Map.Entry
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public String getValue() {
        return C3125b.m16135i(this.f13862f);
    }

    /* renamed from: d */
    public String m16127d() {
        StringBuilder m15326b = C3068b.m15326b();
        try {
            m16128e(m15326b, new Document("").m16017p1());
            return C3068b.m15337m(m15326b);
        } catch (IOException e6) {
            throw new SerializationException(e6);
        }
    }

    /* renamed from: e */
    protected void m16128e(Appendable appendable, Document.OutputSettings outputSettings) {
        m16121g(this.f13861c, this.f13862f, appendable, outputSettings);
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3124a c3124a = (C3124a) obj;
        String str = this.f13861c;
        if (str == null ? c3124a.f13861c != null : !str.equals(c3124a.f13861c)) {
            return false;
        }
        String str2 = this.f13862f;
        String str3 = c3124a.f13862f;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        String str = this.f13861c;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f13862f;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public String setValue(String str) {
        String str2 = this.f13862f;
        C3125b c3125b = this.f13863g;
        if (c3125b != null) {
            str2 = c3125b.m16147m(this.f13861c);
            int m16153s = this.f13863g.m16153s(this.f13861c);
            if (m16153s != -1) {
                this.f13863g.f13867g[m16153s] = str;
            }
        }
        this.f13862f = str;
        return C3125b.m16135i(str2);
    }

    public String toString() {
        return m16127d();
    }
}
