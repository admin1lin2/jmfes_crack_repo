package org.jsoup.parser;

import java.util.HashMap;
import java.util.Map;
import org.jsoup.helper.C3121a;
import p105o5.C3067a;

/* renamed from: org.jsoup.parser.f */
/* loaded from: classes.dex */
public class C3243f implements Cloneable {

    /* renamed from: o */
    private static final String[] f13982o;

    /* renamed from: c */
    private String f13989c;

    /* renamed from: f */
    private String f13990f;

    /* renamed from: g */
    private boolean f13991g = true;

    /* renamed from: h */
    private boolean f13992h = true;

    /* renamed from: i */
    private boolean f13993i = false;

    /* renamed from: j */
    private boolean f13994j = false;

    /* renamed from: k */
    private boolean f13995k = false;

    /* renamed from: l */
    private boolean f13996l = false;

    /* renamed from: m */
    private boolean f13997m = false;

    /* renamed from: n */
    private static final Map<String, C3243f> f13981n = new HashMap();

    /* renamed from: p */
    private static final String[] f13983p = {"object", "base", "font", "tt", "i", "b", "u", "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", "ruby", "rt", "rp", "a", "img", "br", "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", "label", "button", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", "source", "track", "summary", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track", "data", "bdi", "s"};

    /* renamed from: q */
    private static final String[] f13984q = {"meta", "link", "base", "frame", "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track"};

    /* renamed from: r */
    private static final String[] f13985r = {"title", "a", "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style", "ins", "del", "s"};

    /* renamed from: s */
    private static final String[] f13986s = {"pre", "plaintext", "title", "textarea"};

    /* renamed from: t */
    private static final String[] f13987t = {"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};

    /* renamed from: u */
    private static final String[] f13988u = {"input", "keygen", "object", "select", "textarea"};

    static {
        String[] strArr = {"html", "head", "body", "frameset", "script", "noscript", "style", "meta", "link", "title", "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", "details", "menu", "plaintext", "template", "article", "main", "svg", "math", "center"};
        f13982o = strArr;
        for (String str : strArr) {
            m16398m(new C3243f(str));
        }
        for (String str2 : f13983p) {
            C3243f c3243f = new C3243f(str2);
            c3243f.f13991g = false;
            c3243f.f13992h = false;
            m16398m(c3243f);
        }
        for (String str3 : f13984q) {
            C3243f c3243f2 = f13981n.get(str3);
            C3121a.m16009i(c3243f2);
            c3243f2.f13993i = true;
        }
        for (String str4 : f13985r) {
            C3243f c3243f3 = f13981n.get(str4);
            C3121a.m16009i(c3243f3);
            c3243f3.f13992h = false;
        }
        for (String str5 : f13986s) {
            C3243f c3243f4 = f13981n.get(str5);
            C3121a.m16009i(c3243f4);
            c3243f4.f13995k = true;
        }
        for (String str6 : f13987t) {
            C3243f c3243f5 = f13981n.get(str6);
            C3121a.m16009i(c3243f5);
            c3243f5.f13996l = true;
        }
        for (String str7 : f13988u) {
            C3243f c3243f6 = f13981n.get(str7);
            C3121a.m16009i(c3243f6);
            c3243f6.f13997m = true;
        }
    }

    private C3243f(String str) {
        this.f13989c = str;
        this.f13990f = C3067a.m15322a(str);
    }

    /* renamed from: m */
    private static void m16398m(C3243f c3243f) {
        f13981n.put(c3243f.f13989c, c3243f);
    }

    /* renamed from: o */
    public static C3243f m16399o(String str) {
        return m16400p(str, C3241d.f13975d);
    }

    /* renamed from: p */
    public static C3243f m16400p(String str, C3241d c3241d) {
        C3121a.m16009i(str);
        Map<String, C3243f> map = f13981n;
        C3243f c3243f = map.get(str);
        if (c3243f != null) {
            return c3243f;
        }
        String m16391c = c3241d.m16391c(str);
        C3121a.m16007g(m16391c);
        String m15322a = C3067a.m15322a(m16391c);
        C3243f c3243f2 = map.get(m15322a);
        if (c3243f2 == null) {
            C3243f c3243f3 = new C3243f(m16391c);
            c3243f3.f13991g = false;
            return c3243f3;
        }
        if (!c3241d.m16393e() || m16391c.equals(m15322a)) {
            return c3243f2;
        }
        C3243f clone = c3243f2.clone();
        clone.f13989c = m16391c;
        return clone;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C3243f clone() {
        try {
            return (C3243f) super.clone();
        } catch (CloneNotSupportedException e6) {
            throw new RuntimeException(e6);
        }
    }

    /* renamed from: b */
    public boolean m16402b() {
        return this.f13992h;
    }

    /* renamed from: c */
    public String m16403c() {
        return this.f13989c;
    }

    /* renamed from: d */
    public boolean m16404d() {
        return this.f13991g;
    }

    /* renamed from: e */
    public boolean m16405e() {
        return this.f13993i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3243f)) {
            return false;
        }
        C3243f c3243f = (C3243f) obj;
        return this.f13989c.equals(c3243f.f13989c) && this.f13993i == c3243f.f13993i && this.f13992h == c3243f.f13992h && this.f13991g == c3243f.f13991g && this.f13995k == c3243f.f13995k && this.f13994j == c3243f.f13994j && this.f13996l == c3243f.f13996l && this.f13997m == c3243f.f13997m;
    }

    /* renamed from: g */
    public boolean m16406g() {
        return this.f13996l;
    }

    /* renamed from: h */
    public boolean m16407h() {
        return !this.f13991g;
    }

    public int hashCode() {
        return (((((((((((((this.f13989c.hashCode() * 31) + (this.f13991g ? 1 : 0)) * 31) + (this.f13992h ? 1 : 0)) * 31) + (this.f13993i ? 1 : 0)) * 31) + (this.f13994j ? 1 : 0)) * 31) + (this.f13995k ? 1 : 0)) * 31) + (this.f13996l ? 1 : 0)) * 31) + (this.f13997m ? 1 : 0);
    }

    /* renamed from: i */
    public boolean m16408i() {
        return f13981n.containsKey(this.f13989c);
    }

    /* renamed from: j */
    public boolean m16409j() {
        return this.f13993i || this.f13994j;
    }

    /* renamed from: k */
    public String m16410k() {
        return this.f13990f;
    }

    /* renamed from: l */
    public boolean m16411l() {
        return this.f13995k;
    }

    /* renamed from: n */
    C3243f m16412n() {
        this.f13994j = true;
        return this;
    }

    public String toString() {
        return this.f13989c;
    }
}
