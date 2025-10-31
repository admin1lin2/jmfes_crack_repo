package org.jsoup.nodes;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.jsoup.helper.C3121a;
import org.jsoup.helper.ChangeNotifyingArrayList;
import org.jsoup.nodes.Document;
import org.jsoup.parser.C3243f;
import org.jsoup.select.AbstractC3249c;
import org.jsoup.select.C3247a;
import org.jsoup.select.C3250d;
import org.jsoup.select.C3251e;
import org.jsoup.select.Elements;
import org.jsoup.select.Selector;
import p105o5.C3068b;
import p112p5.InterfaceC3268a;

/* loaded from: classes.dex */
public class Element extends AbstractC3133j {

    /* renamed from: k */
    private static final List<AbstractC3133j> f13845k = Collections.emptyList();

    /* renamed from: l */
    private static final Pattern f13846l = Pattern.compile("\\s+");

    /* renamed from: m */
    private static final String f13847m = C3125b.m16138u("baseUri");

    /* renamed from: g */
    private C3243f f13848g;

    /* renamed from: h */
    private WeakReference<List<Element>> f13849h;

    /* renamed from: i */
    List<AbstractC3133j> f13850i;

    /* renamed from: j */
    private C3125b f13851j;

    private static final class NodeList extends ChangeNotifyingArrayList<AbstractC3133j> {
        private final Element owner;

        NodeList(Element element, int i6) {
            super(i6);
            this.owner = element;
        }

        @Override // org.jsoup.helper.ChangeNotifyingArrayList
        public void onContentsChanged() {
            this.owner.mo16050C();
        }
    }

    /* renamed from: org.jsoup.nodes.Element$a */
    class C3122a implements InterfaceC3268a {

        /* renamed from: a */
        final /* synthetic */ StringBuilder f13852a;

        C3122a(StringBuilder sb) {
            this.f13852a = sb;
        }

        @Override // p112p5.InterfaceC3268a
        /* renamed from: a */
        public void mo16111a(AbstractC3133j abstractC3133j, int i6) {
            if (abstractC3133j instanceof C3136m) {
                Element.m16045h0(this.f13852a, (C3136m) abstractC3133j);
            } else if (abstractC3133j instanceof Element) {
                Element element = (Element) abstractC3133j;
                if (this.f13852a.length() > 0) {
                    if ((element.m16060J0() || element.f13848g.m16403c().equals("br")) && !C3136m.m16210g0(this.f13852a)) {
                        this.f13852a.append(' ');
                    }
                }
            }
        }

        @Override // p112p5.InterfaceC3268a
        /* renamed from: b */
        public void mo16112b(AbstractC3133j abstractC3133j, int i6) {
            if ((abstractC3133j instanceof Element) && ((Element) abstractC3133j).m16060J0() && (abstractC3133j.m16181A() instanceof C3136m) && !C3136m.m16210g0(this.f13852a)) {
                this.f13852a.append(' ');
            }
        }
    }

    public Element(C3243f c3243f, String str) {
        this(c3243f, str, null);
    }

    public Element(C3243f c3243f, String str, C3125b c3125b) {
        C3121a.m16009i(c3243f);
        this.f13850i = f13845k;
        this.f13851j = c3125b;
        this.f13848g = c3243f;
        if (str != null) {
            m16191T(str);
        }
    }

    /* renamed from: G0 */
    private static <E extends Element> int m16036G0(Element element, List<E> list) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (list.get(i6) == element) {
                return i6;
            }
        }
        return 0;
    }

    /* renamed from: K0 */
    private boolean m16037K0(Document.OutputSettings outputSettings) {
        return this.f13848g.m16402b() || (mo16058I() != null && mo16058I().m16075c1().m16402b()) || outputSettings.m16031h();
    }

    /* renamed from: L0 */
    private boolean m16038L0(Document.OutputSettings outputSettings) {
        return (!m16075c1().m16407h() || m16075c1().m16405e() || !mo16058I().m16060J0() || m16185K() == null || outputSettings.m16031h()) ? false : true;
    }

    /* renamed from: P0 */
    private void m16039P0(StringBuilder sb) {
        for (AbstractC3133j abstractC3133j : this.f13850i) {
            if (abstractC3133j instanceof C3136m) {
                m16045h0(sb, (C3136m) abstractC3133j);
            } else if (abstractC3133j instanceof Element) {
                m16046i0((Element) abstractC3133j, sb);
            }
        }
    }

    /* renamed from: T0 */
    static boolean m16040T0(AbstractC3133j abstractC3133j) {
        if (abstractC3133j instanceof Element) {
            Element element = (Element) abstractC3133j;
            int i6 = 0;
            while (!element.f13848g.m16411l()) {
                element = element.mo16058I();
                i6++;
                if (i6 < 6 && element != null) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: Y0 */
    private static String m16041Y0(Element element, String str) {
        while (element != null) {
            if (element.mo16107x() && element.f13851j.m16149o(str)) {
                return element.f13851j.m16147m(str);
            }
            element = element.mo16058I();
        }
        return "";
    }

    /* renamed from: c0 */
    private static void m16044c0(Element element, Elements elements) {
        Element mo16058I = element.mo16058I();
        if (mo16058I == null || mo16058I.m16077d1().equals("#root")) {
            return;
        }
        elements.add(mo16058I);
        m16044c0(mo16058I, elements);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h0 */
    public static void m16045h0(StringBuilder sb, C3136m c3136m) {
        String m16211e0 = c3136m.m16211e0();
        if (m16040T0(c3136m.f13876c) || (c3136m instanceof C3126c)) {
            sb.append(m16211e0);
        } else {
            C3068b.m15325a(sb, m16211e0, C3136m.m16210g0(sb));
        }
    }

    /* renamed from: i0 */
    private static void m16046i0(Element element, StringBuilder sb) {
        if (!element.f13848g.m16403c().equals("br") || C3136m.m16210g0(sb)) {
            return;
        }
        sb.append(" ");
    }

    /* renamed from: n0 */
    private List<Element> m16047n0() {
        List<Element> list;
        WeakReference<List<Element>> weakReference = this.f13849h;
        if (weakReference != null && (list = weakReference.get()) != null) {
            return list;
        }
        int size = this.f13850i.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i6 = 0; i6 < size; i6++) {
            AbstractC3133j abstractC3133j = this.f13850i.get(i6);
            if (abstractC3133j instanceof Element) {
                arrayList.add((Element) abstractC3133j);
            }
        }
        this.f13849h = new WeakReference<>(arrayList);
        return arrayList;
    }

    /* renamed from: A0 */
    public boolean m16048A0(String str) {
        if (!mo16107x()) {
            return false;
        }
        String m16148n = this.f13851j.m16148n("class");
        int length = m16148n.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(m16148n);
            }
            boolean z5 = false;
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                if (Character.isWhitespace(m16148n.charAt(i7))) {
                    if (!z5) {
                        continue;
                    } else {
                        if (i7 - i6 == length2 && m16148n.regionMatches(true, i6, str, 0, length2)) {
                            return true;
                        }
                        z5 = false;
                    }
                } else if (!z5) {
                    i6 = i7;
                    z5 = true;
                }
            }
            if (z5 && length - i6 == length2) {
                return m16148n.regionMatches(true, i6, str, 0, length2);
            }
        }
        return false;
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: B */
    public String mo16012B() {
        return this.f13848g.m16403c();
    }

    /* renamed from: B0 */
    public boolean m16049B0() {
        for (AbstractC3133j abstractC3133j : this.f13850i) {
            if (abstractC3133j instanceof C3136m) {
                if (!((C3136m) abstractC3133j).m16212f0()) {
                    return true;
                }
            } else if ((abstractC3133j instanceof Element) && ((Element) abstractC3133j).m16049B0()) {
                return true;
            }
        }
        return false;
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: C */
    void mo16050C() {
        super.mo16050C();
        this.f13849h = null;
    }

    /* renamed from: C0 */
    public <T extends Appendable> T m16051C0(T t5) {
        int size = this.f13850i.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f13850i.get(i6).m16182E(t5);
        }
        return t5;
    }

    /* renamed from: D0 */
    public String m16052D0() {
        StringBuilder m15326b = C3068b.m15326b();
        m16051C0(m15326b);
        String m15337m = C3068b.m15337m(m15326b);
        return C3134k.m16208a(this).m16034k() ? m15337m.trim() : m15337m;
    }

    /* renamed from: E0 */
    public Element m16053E0(String str) {
        mo16101t();
        m16080f0(str);
        return this;
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: F */
    void mo16054F(Appendable appendable, int i6, Document.OutputSettings outputSettings) {
        if (outputSettings.m16034k() && m16037K0(outputSettings) && !m16038L0(outputSettings) && (!(appendable instanceof StringBuilder) || ((StringBuilder) appendable).length() > 0)) {
            m16207z(appendable, i6, outputSettings);
        }
        appendable.append('<').append(m16077d1());
        C3125b c3125b = this.f13851j;
        if (c3125b != null) {
            c3125b.m16152r(appendable, outputSettings);
        }
        if (this.f13850i.isEmpty() && this.f13848g.m16409j() && (outputSettings.m16035l() != Document.OutputSettings.Syntax.html || !this.f13848g.m16405e())) {
            appendable.append(" />");
        } else {
            appendable.append('>');
        }
    }

    /* renamed from: F0 */
    public String m16055F0() {
        return mo16107x() ? this.f13851j.m16148n("id") : "";
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: G */
    void mo16056G(Appendable appendable, int i6, Document.OutputSettings outputSettings) {
        if (this.f13850i.isEmpty() && this.f13848g.m16409j()) {
            return;
        }
        if (outputSettings.m16034k() && !this.f13850i.isEmpty() && (this.f13848g.m16402b() || (outputSettings.m16031h() && (this.f13850i.size() > 1 || (this.f13850i.size() == 1 && !(this.f13850i.get(0) instanceof C3136m)))))) {
            m16207z(appendable, i6, outputSettings);
        }
        appendable.append("</").append(m16077d1()).append('>');
    }

    /* renamed from: H0 */
    public boolean m16057H0(String str) {
        return m16059I0(C3251e.m16503t(str));
    }

    /* renamed from: I0 */
    public boolean m16059I0(AbstractC3249c abstractC3249c) {
        return abstractC3249c.mo16477a(mo16066S(), this);
    }

    /* renamed from: J0 */
    public boolean m16060J0() {
        return this.f13848g.m16404d();
    }

    /* renamed from: M0 */
    public Element m16061M0() {
        if (this.f13876c == null) {
            return null;
        }
        List<Element> m16047n0 = mo16058I().m16047n0();
        int m16036G0 = m16036G0(this, m16047n0) + 1;
        if (m16047n0.size() > m16036G0) {
            return m16047n0.get(m16036G0);
        }
        return null;
    }

    /* renamed from: N0 */
    public String m16062N0() {
        return this.f13848g.m16410k();
    }

    /* renamed from: O0 */
    public String m16063O0() {
        StringBuilder m15326b = C3068b.m15326b();
        m16039P0(m15326b);
        return C3068b.m15337m(m15326b).trim();
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public final Element mo16058I() {
        return (Element) this.f13876c;
    }

    /* renamed from: R0 */
    public Elements m16065R0() {
        Elements elements = new Elements();
        m16044c0(this, elements);
        return elements;
    }

    /* renamed from: S0 */
    public Element m16067S0(String str) {
        C3121a.m16009i(str);
        m16198b(0, (AbstractC3133j[]) C3134k.m16209b(this).m16396c(str, this, mo16086j()).toArray(new AbstractC3133j[0]));
        return this;
    }

    /* renamed from: U0 */
    public Element m16068U0() {
        List<Element> m16047n0;
        int m16036G0;
        if (this.f13876c != null && (m16036G0 = m16036G0(this, (m16047n0 = mo16058I().m16047n0()))) > 0) {
            return m16047n0.get(m16036G0 - 1);
        }
        return null;
    }

    /* renamed from: V0 */
    public Element m16069V0(String str) {
        return (Element) super.m16187N(str);
    }

    /* renamed from: W0 */
    public Element m16070W0(String str) {
        C3121a.m16009i(str);
        Set<String> m16097q0 = m16097q0();
        m16097q0.remove(str);
        m16099r0(m16097q0);
        return this;
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public Element mo16066S() {
        return (Element) super.mo16066S();
    }

    /* renamed from: Z0 */
    public Elements m16072Z0(String str) {
        return Selector.m16468c(str, this);
    }

    /* renamed from: a1 */
    public Element m16073a1(String str) {
        return Selector.m16470e(str, this);
    }

    /* renamed from: b1 */
    public Elements m16074b1() {
        if (this.f13876c == null) {
            return new Elements(0);
        }
        List<Element> m16047n0 = mo16058I().m16047n0();
        Elements elements = new Elements(m16047n0.size() - 1);
        for (Element element : m16047n0) {
            if (element != this) {
                elements.add(element);
            }
        }
        return elements;
    }

    /* renamed from: c1 */
    public C3243f m16075c1() {
        return this.f13848g;
    }

    /* renamed from: d0 */
    public Element m16076d0(String str) {
        C3121a.m16009i(str);
        Set<String> m16097q0 = m16097q0();
        m16097q0.add(str);
        m16099r0(m16097q0);
        return this;
    }

    /* renamed from: d1 */
    public String m16077d1() {
        return this.f13848g.m16403c();
    }

    /* renamed from: e0 */
    public Element m16078e0(String str) {
        return (Element) super.m16200e(str);
    }

    /* renamed from: e1 */
    public Element m16079e1(String str) {
        C3121a.m16008h(str, "Tag name must not be empty.");
        this.f13848g = C3243f.m16400p(str, C3134k.m16209b(this).m16397d());
        return this;
    }

    /* renamed from: f0 */
    public Element m16080f0(String str) {
        C3121a.m16009i(str);
        m16199c((AbstractC3133j[]) C3134k.m16209b(this).m16396c(str, this, mo16086j()).toArray(new AbstractC3133j[0]));
        return this;
    }

    /* renamed from: f1 */
    public String m16081f1() {
        StringBuilder m15326b = C3068b.m15326b();
        C3250d.m16483c(new C3122a(m15326b), this);
        return C3068b.m15337m(m15326b).trim();
    }

    /* renamed from: g0 */
    public Element m16082g0(AbstractC3133j abstractC3133j) {
        C3121a.m16009i(abstractC3133j);
        m16188P(abstractC3133j);
        mo16103u();
        this.f13850i.add(abstractC3133j);
        abstractC3133j.m16193V(this.f13850i.size() - 1);
        return this;
    }

    /* renamed from: g1 */
    public Element mo16014g1(String str) {
        C3121a.m16009i(str);
        mo16101t();
        m16082g0(new C3136m(str));
        return this;
    }

    /* renamed from: h1 */
    public List<C3136m> m16083h1() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC3133j abstractC3133j : this.f13850i) {
            if (abstractC3133j instanceof C3136m) {
                arrayList.add((C3136m) abstractC3133j);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: i */
    public C3125b mo16084i() {
        if (!mo16107x()) {
            this.f13851j = new C3125b();
        }
        return this.f13851j;
    }

    /* renamed from: i1 */
    public Element m16085i1(String str) {
        C3121a.m16009i(str);
        Set<String> m16097q0 = m16097q0();
        if (m16097q0.contains(str)) {
            m16097q0.remove(str);
        } else {
            m16097q0.add(str);
        }
        m16099r0(m16097q0);
        return this;
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: j */
    public String mo16086j() {
        return m16041Y0(this, f13847m);
    }

    /* renamed from: j0 */
    public Element m16087j0(String str, String str2) {
        super.mo16171h(str, str2);
        return this;
    }

    /* renamed from: j1 */
    public String m16088j1() {
        return m16062N0().equals("textarea") ? m16081f1() : mo16164g("value");
    }

    /* renamed from: k0 */
    public Element m16089k0(String str) {
        return (Element) super.m16201k(str);
    }

    /* renamed from: k1 */
    public Element m16090k1(String str) {
        if (m16062N0().equals("textarea")) {
            mo16014g1(str);
        } else {
            m16087j0("value", str);
        }
        return this;
    }

    /* renamed from: l0 */
    public Element m16091l0(AbstractC3133j abstractC3133j) {
        return (Element) super.m16202l(abstractC3133j);
    }

    /* renamed from: l1 */
    public Element m16092l1(String str) {
        return (Element) super.m16197Z(str);
    }

    /* renamed from: m0 */
    public Element m16093m0(int i6) {
        return m16047n0().get(i6);
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: n */
    public int mo16094n() {
        return this.f13850i.size();
    }

    /* renamed from: o0 */
    public Elements m16095o0() {
        return new Elements(m16047n0());
    }

    /* renamed from: p0 */
    public String m16096p0() {
        return mo16164g("class").trim();
    }

    /* renamed from: q0 */
    public Set<String> m16097q0() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(f13846l.split(m16096p0())));
        linkedHashSet.remove("");
        return linkedHashSet;
    }

    /* renamed from: r0 */
    public Element m16099r0(Set<String> set) {
        C3121a.m16009i(set);
        if (set.isEmpty()) {
            mo16084i().m16140B("class");
        } else {
            mo16084i().m16155x("class", C3068b.m15334j(set, " "));
        }
        return this;
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: s */
    protected void mo16100s(String str) {
        mo16084i().m16155x(f13847m, str);
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: s0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public Element mo16021s0() {
        return (Element) super.mo16021s0();
    }

    /* renamed from: t0 */
    public String m16102t0() {
        String m16167e0;
        StringBuilder m15326b = C3068b.m15326b();
        for (AbstractC3133j abstractC3133j : this.f13850i) {
            if (abstractC3133j instanceof C3128e) {
                m16167e0 = ((C3128e) abstractC3133j).m16167e0();
            } else if (abstractC3133j instanceof C3127d) {
                m16167e0 = ((C3127d) abstractC3133j).m16163e0();
            } else if (abstractC3133j instanceof Element) {
                m16167e0 = ((Element) abstractC3133j).m16102t0();
            } else if (abstractC3133j instanceof C3126c) {
                m16167e0 = ((C3126c) abstractC3133j).m16211e0();
            }
            m15326b.append(m16167e0);
        }
        return C3068b.m15337m(m15326b);
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: u */
    protected List<AbstractC3133j> mo16103u() {
        if (this.f13850i == f13845k) {
            this.f13850i = new NodeList(this, 4);
        }
        return this.f13850i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public Element mo16098r(AbstractC3133j abstractC3133j) {
        Element element = (Element) super.mo16098r(abstractC3133j);
        C3125b c3125b = this.f13851j;
        element.f13851j = c3125b != null ? c3125b.clone() : null;
        NodeList nodeList = new NodeList(element, this.f13850i.size());
        element.f13850i = nodeList;
        nodeList.addAll(this.f13850i);
        element.m16191T(mo16086j());
        return element;
    }

    /* renamed from: v0 */
    public int m16105v0() {
        if (mo16058I() == null) {
            return 0;
        }
        return m16036G0(this, mo16058I().m16047n0());
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public Element mo16101t() {
        this.f13850i.clear();
        return this;
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: x */
    protected boolean mo16107x() {
        return this.f13851j != null;
    }

    /* renamed from: x0 */
    public Elements m16108x0() {
        return C3247a.m16471a(new AbstractC3249c.a(), this);
    }

    /* renamed from: y0 */
    public Elements m16109y0(String str) {
        C3121a.m16007g(str);
        return C3247a.m16471a(new AbstractC3249c.b(str.trim()), this);
    }

    /* renamed from: z0 */
    public Elements m16110z0(String str, String str2) {
        return C3247a.m16471a(new AbstractC3249c.e(str, str2), this);
    }
}
