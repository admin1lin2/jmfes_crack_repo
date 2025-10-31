package org.jsoup.nodes;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import org.jsoup.helper.C3121a;
import org.jsoup.nodes.Entities;
import org.jsoup.parser.C3241d;
import org.jsoup.parser.C3242e;
import org.jsoup.parser.C3243f;

/* loaded from: classes.dex */
public class Document extends Element {

    /* renamed from: n */
    private OutputSettings f13830n;

    /* renamed from: o */
    private C3242e f13831o;

    /* renamed from: p */
    private QuirksMode f13832p;

    /* renamed from: q */
    private String f13833q;

    /* renamed from: r */
    private boolean f13834r;

    public static class OutputSettings implements Cloneable {

        /* renamed from: f */
        private Charset f13836f;

        /* renamed from: h */
        Entities.CoreCharset f13838h;

        /* renamed from: c */
        private Entities.EscapeMode f13835c = Entities.EscapeMode.base;

        /* renamed from: g */
        private ThreadLocal<CharsetEncoder> f13837g = new ThreadLocal<>();

        /* renamed from: i */
        private boolean f13839i = true;

        /* renamed from: j */
        private boolean f13840j = false;

        /* renamed from: k */
        private int f13841k = 1;

        /* renamed from: l */
        private Syntax f13842l = Syntax.html;

        public enum Syntax {
            html,
            xml
        }

        public OutputSettings() {
            m16026b(Charset.forName("UTF8"));
        }

        /* renamed from: a */
        public OutputSettings m16025a(String str) {
            m16026b(Charset.forName(str));
            return this;
        }

        /* renamed from: b */
        public OutputSettings m16026b(Charset charset) {
            this.f13836f = charset;
            return this;
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public OutputSettings clone() {
            try {
                OutputSettings outputSettings = (OutputSettings) super.clone();
                outputSettings.m16025a(this.f13836f.name());
                outputSettings.f13835c = Entities.EscapeMode.valueOf(this.f13835c.name());
                return outputSettings;
            } catch (CloneNotSupportedException e6) {
                throw new RuntimeException(e6);
            }
        }

        /* renamed from: d */
        CharsetEncoder m16028d() {
            CharsetEncoder charsetEncoder = this.f13837g.get();
            return charsetEncoder != null ? charsetEncoder : m16032i();
        }

        /* renamed from: e */
        public Entities.EscapeMode m16029e() {
            return this.f13835c;
        }

        /* renamed from: g */
        public int m16030g() {
            return this.f13841k;
        }

        /* renamed from: h */
        public boolean m16031h() {
            return this.f13840j;
        }

        /* renamed from: i */
        CharsetEncoder m16032i() {
            CharsetEncoder newEncoder = this.f13836f.newEncoder();
            this.f13837g.set(newEncoder);
            this.f13838h = Entities.CoreCharset.byName(newEncoder.charset().name());
            return newEncoder;
        }

        /* renamed from: j */
        public OutputSettings m16033j(boolean z5) {
            this.f13839i = z5;
            return this;
        }

        /* renamed from: k */
        public boolean m16034k() {
            return this.f13839i;
        }

        /* renamed from: l */
        public Syntax m16035l() {
            return this.f13842l;
        }
    }

    public enum QuirksMode {
        noQuirks,
        quirks,
        limitedQuirks
    }

    public Document(String str) {
        super(C3243f.m16400p("#root", C3241d.f13974c), str);
        this.f13830n = new OutputSettings();
        this.f13832p = QuirksMode.noQuirks;
        this.f13834r = false;
        this.f13833q = str;
    }

    /* renamed from: o1 */
    private Element m16011o1(String str, AbstractC3133j abstractC3133j) {
        if (abstractC3133j.mo16012B().equals(str)) {
            return (Element) abstractC3133j;
        }
        int mo16094n = abstractC3133j.mo16094n();
        for (int i6 = 0; i6 < mo16094n; i6++) {
            Element m16011o1 = m16011o1(str, abstractC3133j.m16203m(i6));
            if (m16011o1 != null) {
                return m16011o1;
            }
        }
        return null;
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.AbstractC3133j
    /* renamed from: B */
    public String mo16012B() {
        return "#document";
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: D */
    public String mo16013D() {
        return super.m16052D0();
    }

    @Override // org.jsoup.nodes.Element
    /* renamed from: g1 */
    public Element mo16014g1(String str) {
        m16015m1().mo16014g1(str);
        return this;
    }

    /* renamed from: m1 */
    public Element m16015m1() {
        return m16011o1("body", this);
    }

    @Override // org.jsoup.nodes.Element
    /* renamed from: n1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public Document mo16018q() {
        Document document = (Document) super.mo16018q();
        document.f13830n = this.f13830n.clone();
        return document;
    }

    /* renamed from: p1 */
    public OutputSettings m16017p1() {
        return this.f13830n;
    }

    /* renamed from: q1 */
    public Document m16019q1(OutputSettings outputSettings) {
        C3121a.m16009i(outputSettings);
        this.f13830n = outputSettings;
        return this;
    }

    /* renamed from: r1 */
    public Document m16020r1(C3242e c3242e) {
        this.f13831o = c3242e;
        return this;
    }

    /* renamed from: s1 */
    public C3242e m16022s1() {
        return this.f13831o;
    }

    /* renamed from: t1 */
    public QuirksMode m16023t1() {
        return this.f13832p;
    }

    /* renamed from: u1 */
    public Document m16024u1(QuirksMode quirksMode) {
        this.f13832p = quirksMode;
        return this;
    }
}
