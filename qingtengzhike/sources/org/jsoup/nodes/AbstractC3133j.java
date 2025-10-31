package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import org.jsoup.SerializationException;
import org.jsoup.helper.C3121a;
import org.jsoup.nodes.Document;
import org.jsoup.select.C3250d;
import org.jsoup.select.Elements;
import p105o5.C3068b;
import p112p5.InterfaceC3268a;

/* renamed from: org.jsoup.nodes.j */
/* loaded from: classes.dex */
public abstract class AbstractC3133j implements Cloneable {

    /* renamed from: c */
    AbstractC3133j f13876c;

    /* renamed from: f */
    int f13877f;

    /* renamed from: org.jsoup.nodes.j$a */
    private static class a implements InterfaceC3268a {

        /* renamed from: a */
        private Appendable f13878a;

        /* renamed from: b */
        private Document.OutputSettings f13879b;

        a(Appendable appendable, Document.OutputSettings outputSettings) {
            this.f13878a = appendable;
            this.f13879b = outputSettings;
            outputSettings.m16032i();
        }

        @Override // p112p5.InterfaceC3268a
        /* renamed from: a */
        public void mo16111a(AbstractC3133j abstractC3133j, int i6) {
            try {
                abstractC3133j.mo16054F(this.f13878a, i6, this.f13879b);
            } catch (IOException e6) {
                throw new SerializationException(e6);
            }
        }

        @Override // p112p5.InterfaceC3268a
        /* renamed from: b */
        public void mo16112b(AbstractC3133j abstractC3133j, int i6) {
            if (abstractC3133j.mo16012B().equals("#text")) {
                return;
            }
            try {
                abstractC3133j.mo16056G(this.f13878a, i6, this.f13879b);
            } catch (IOException e6) {
                throw new SerializationException(e6);
            }
        }
    }

    protected AbstractC3133j() {
    }

    /* renamed from: L */
    private void m16178L(int i6) {
        List<AbstractC3133j> mo16103u = mo16103u();
        while (i6 < mo16103u.size()) {
            mo16103u.get(i6).m16193V(i6);
            i6++;
        }
    }

    /* renamed from: d */
    private void m16179d(int i6, String str) {
        C3121a.m16009i(str);
        C3121a.m16009i(this.f13876c);
        this.f13876c.m16198b(i6, (AbstractC3133j[]) C3134k.m16209b(this).m16396c(str, mo16058I() instanceof Element ? (Element) mo16058I() : null, mo16086j()).toArray(new AbstractC3133j[0]));
    }

    /* renamed from: v */
    private Element m16180v(Element element) {
        Elements m16095o0 = element.m16095o0();
        return m16095o0.size() > 0 ? m16180v(m16095o0.get(0)) : element;
    }

    /* renamed from: A */
    public AbstractC3133j m16181A() {
        AbstractC3133j abstractC3133j = this.f13876c;
        if (abstractC3133j == null) {
            return null;
        }
        List<AbstractC3133j> mo16103u = abstractC3133j.mo16103u();
        int i6 = this.f13877f + 1;
        if (mo16103u.size() > i6) {
            return mo16103u.get(i6);
        }
        return null;
    }

    /* renamed from: B */
    public abstract String mo16012B();

    /* renamed from: C */
    void mo16050C() {
    }

    /* renamed from: D */
    public String mo16013D() {
        StringBuilder m15326b = C3068b.m15326b();
        m16182E(m15326b);
        return C3068b.m15337m(m15326b);
    }

    /* renamed from: E */
    protected void m16182E(Appendable appendable) {
        C3250d.m16483c(new a(appendable, C3134k.m16208a(this)), this);
    }

    /* renamed from: F */
    abstract void mo16054F(Appendable appendable, int i6, Document.OutputSettings outputSettings);

    /* renamed from: G */
    abstract void mo16056G(Appendable appendable, int i6, Document.OutputSettings outputSettings);

    /* renamed from: H */
    public Document m16183H() {
        AbstractC3133j mo16066S = mo16066S();
        if (mo16066S instanceof Document) {
            return (Document) mo16066S;
        }
        return null;
    }

    /* renamed from: I */
    public AbstractC3133j mo16058I() {
        return this.f13876c;
    }

    /* renamed from: J */
    public final AbstractC3133j m16184J() {
        return this.f13876c;
    }

    /* renamed from: K */
    public AbstractC3133j m16185K() {
        AbstractC3133j abstractC3133j = this.f13876c;
        if (abstractC3133j != null && this.f13877f > 0) {
            return abstractC3133j.mo16103u().get(this.f13877f - 1);
        }
        return null;
    }

    /* renamed from: M */
    public void m16186M() {
        C3121a.m16009i(this.f13876c);
        this.f13876c.mo16172O(this);
    }

    /* renamed from: N */
    public AbstractC3133j m16187N(String str) {
        C3121a.m16009i(str);
        mo16084i().m16141C(str);
        return this;
    }

    /* renamed from: O */
    protected void mo16172O(AbstractC3133j abstractC3133j) {
        C3121a.m16003c(abstractC3133j.f13876c == this);
        int i6 = abstractC3133j.f13877f;
        mo16103u().remove(i6);
        m16178L(i6);
        abstractC3133j.f13876c = null;
    }

    /* renamed from: P */
    protected void m16188P(AbstractC3133j abstractC3133j) {
        abstractC3133j.m16192U(this);
    }

    /* renamed from: Q */
    protected void m16189Q(AbstractC3133j abstractC3133j, AbstractC3133j abstractC3133j2) {
        C3121a.m16003c(abstractC3133j.f13876c == this);
        C3121a.m16009i(abstractC3133j2);
        AbstractC3133j abstractC3133j3 = abstractC3133j2.f13876c;
        if (abstractC3133j3 != null) {
            abstractC3133j3.mo16172O(abstractC3133j2);
        }
        int i6 = abstractC3133j.f13877f;
        mo16103u().set(i6, abstractC3133j2);
        abstractC3133j2.f13876c = this;
        abstractC3133j2.m16193V(i6);
        abstractC3133j.f13876c = null;
    }

    /* renamed from: R */
    public void m16190R(AbstractC3133j abstractC3133j) {
        C3121a.m16009i(abstractC3133j);
        C3121a.m16009i(this.f13876c);
        this.f13876c.m16189Q(this, abstractC3133j);
    }

    /* renamed from: S */
    public AbstractC3133j mo16066S() {
        AbstractC3133j abstractC3133j = this;
        while (true) {
            AbstractC3133j abstractC3133j2 = abstractC3133j.f13876c;
            if (abstractC3133j2 == null) {
                return abstractC3133j;
            }
            abstractC3133j = abstractC3133j2;
        }
    }

    /* renamed from: T */
    public void m16191T(String str) {
        C3121a.m16009i(str);
        mo16100s(str);
    }

    /* renamed from: U */
    protected void m16192U(AbstractC3133j abstractC3133j) {
        C3121a.m16009i(abstractC3133j);
        AbstractC3133j abstractC3133j2 = this.f13876c;
        if (abstractC3133j2 != null) {
            abstractC3133j2.mo16172O(this);
        }
        this.f13876c = abstractC3133j;
    }

    /* renamed from: V */
    protected void m16193V(int i6) {
        this.f13877f = i6;
    }

    /* renamed from: W */
    public int m16194W() {
        return this.f13877f;
    }

    /* renamed from: X */
    public List<AbstractC3133j> m16195X() {
        AbstractC3133j abstractC3133j = this.f13876c;
        if (abstractC3133j == null) {
            return Collections.emptyList();
        }
        List<AbstractC3133j> mo16103u = abstractC3133j.mo16103u();
        ArrayList arrayList = new ArrayList(mo16103u.size() - 1);
        for (AbstractC3133j abstractC3133j2 : mo16103u) {
            if (abstractC3133j2 != this) {
                arrayList.add(abstractC3133j2);
            }
        }
        return arrayList;
    }

    /* renamed from: Y */
    public AbstractC3133j m16196Y() {
        C3121a.m16009i(this.f13876c);
        List<AbstractC3133j> mo16103u = mo16103u();
        AbstractC3133j abstractC3133j = mo16103u.size() > 0 ? mo16103u.get(0) : null;
        this.f13876c.m16198b(this.f13877f, m16205p());
        m16186M();
        return abstractC3133j;
    }

    /* renamed from: Z */
    public AbstractC3133j m16197Z(String str) {
        C3121a.m16007g(str);
        List<AbstractC3133j> m16396c = C3134k.m16209b(this).m16396c(str, mo16058I() instanceof Element ? (Element) mo16058I() : null, mo16086j());
        AbstractC3133j abstractC3133j = m16396c.get(0);
        if (!(abstractC3133j instanceof Element)) {
            return null;
        }
        Element element = (Element) abstractC3133j;
        Element m16180v = m16180v(element);
        this.f13876c.m16189Q(this, element);
        m16180v.m16199c(this);
        if (m16396c.size() > 0) {
            for (int i6 = 0; i6 < m16396c.size(); i6++) {
                AbstractC3133j abstractC3133j2 = m16396c.get(i6);
                abstractC3133j2.f13876c.mo16172O(abstractC3133j2);
                element.m16082g0(abstractC3133j2);
            }
        }
        return this;
    }

    /* renamed from: a */
    public String mo16161a(String str) {
        C3121a.m16007g(str);
        return !mo16165w(str) ? "" : C3068b.m15338n(mo16086j(), mo16164g(str));
    }

    /* renamed from: b */
    protected void m16198b(int i6, AbstractC3133j... abstractC3133jArr) {
        C3121a.m16009i(abstractC3133jArr);
        if (abstractC3133jArr.length == 0) {
            return;
        }
        List<AbstractC3133j> mo16103u = mo16103u();
        AbstractC3133j mo16058I = abstractC3133jArr[0].mo16058I();
        if (mo16058I == null || mo16058I.mo16094n() != abstractC3133jArr.length) {
            C3121a.m16005e(abstractC3133jArr);
            for (AbstractC3133j abstractC3133j : abstractC3133jArr) {
                m16188P(abstractC3133j);
            }
            mo16103u.addAll(i6, Arrays.asList(abstractC3133jArr));
            m16178L(i6);
            return;
        }
        List<AbstractC3133j> m16204o = mo16058I.m16204o();
        int length = abstractC3133jArr.length;
        while (true) {
            int i7 = length - 1;
            if (length <= 0 || abstractC3133jArr[i7] != m16204o.get(i7)) {
                break;
            } else {
                length = i7;
            }
        }
        mo16058I.mo16101t();
        mo16103u.addAll(i6, Arrays.asList(abstractC3133jArr));
        int length2 = abstractC3133jArr.length;
        while (true) {
            int i8 = length2 - 1;
            if (length2 <= 0) {
                m16178L(i6);
                return;
            } else {
                abstractC3133jArr[i8].f13876c = this;
                length2 = i8;
            }
        }
    }

    /* renamed from: c */
    protected void m16199c(AbstractC3133j... abstractC3133jArr) {
        List<AbstractC3133j> mo16103u = mo16103u();
        for (AbstractC3133j abstractC3133j : abstractC3133jArr) {
            m16188P(abstractC3133j);
            mo16103u.add(abstractC3133j);
            abstractC3133j.m16193V(mo16103u.size() - 1);
        }
    }

    /* renamed from: e */
    public AbstractC3133j m16200e(String str) {
        m16179d(this.f13877f + 1, str);
        return this;
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    /* renamed from: g */
    public String mo16164g(String str) {
        C3121a.m16009i(str);
        if (!mo16107x()) {
            return "";
        }
        String m16148n = mo16084i().m16148n(str);
        return m16148n.length() > 0 ? m16148n : str.startsWith("abs:") ? mo16161a(str.substring(4)) : "";
    }

    /* renamed from: h */
    public AbstractC3133j mo16171h(String str, String str2) {
        mo16084i().m16157z(C3134k.m16209b(this).m16397d().m16389a(str), str2);
        return this;
    }

    /* renamed from: i */
    public abstract C3125b mo16084i();

    /* renamed from: j */
    public abstract String mo16086j();

    /* renamed from: k */
    public AbstractC3133j m16201k(String str) {
        m16179d(this.f13877f, str);
        return this;
    }

    /* renamed from: l */
    public AbstractC3133j m16202l(AbstractC3133j abstractC3133j) {
        C3121a.m16009i(abstractC3133j);
        C3121a.m16009i(this.f13876c);
        this.f13876c.m16198b(this.f13877f, abstractC3133j);
        return this;
    }

    /* renamed from: m */
    public AbstractC3133j m16203m(int i6) {
        return mo16103u().get(i6);
    }

    /* renamed from: n */
    public abstract int mo16094n();

    /* renamed from: o */
    public List<AbstractC3133j> m16204o() {
        return Collections.unmodifiableList(mo16103u());
    }

    /* renamed from: p */
    protected AbstractC3133j[] m16205p() {
        return (AbstractC3133j[]) mo16103u().toArray(new AbstractC3133j[0]);
    }

    @Override // 
    /* renamed from: q */
    public AbstractC3133j mo16021s0() {
        AbstractC3133j mo16098r = mo16098r(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(mo16098r);
        while (!linkedList.isEmpty()) {
            AbstractC3133j abstractC3133j = (AbstractC3133j) linkedList.remove();
            int mo16094n = abstractC3133j.mo16094n();
            for (int i6 = 0; i6 < mo16094n; i6++) {
                List<AbstractC3133j> mo16103u = abstractC3133j.mo16103u();
                AbstractC3133j mo16098r2 = mo16103u.get(i6).mo16098r(abstractC3133j);
                mo16103u.set(i6, mo16098r2);
                linkedList.add(mo16098r2);
            }
        }
        return mo16098r;
    }

    /* renamed from: r */
    protected AbstractC3133j mo16098r(AbstractC3133j abstractC3133j) {
        try {
            AbstractC3133j abstractC3133j2 = (AbstractC3133j) super.clone();
            abstractC3133j2.f13876c = abstractC3133j;
            abstractC3133j2.f13877f = abstractC3133j == null ? 0 : this.f13877f;
            return abstractC3133j2;
        } catch (CloneNotSupportedException e6) {
            throw new RuntimeException(e6);
        }
    }

    /* renamed from: s */
    protected abstract void mo16100s(String str);

    /* renamed from: t */
    public abstract AbstractC3133j mo16101t();

    public String toString() {
        return mo16013D();
    }

    /* renamed from: u */
    protected abstract List<AbstractC3133j> mo16103u();

    /* renamed from: w */
    public boolean mo16165w(String str) {
        C3121a.m16009i(str);
        if (str.startsWith("abs:")) {
            String substring = str.substring(4);
            if (mo16084i().m16150p(substring) && !mo16161a(substring).equals("")) {
                return true;
            }
        }
        return mo16084i().m16150p(str);
    }

    /* renamed from: x */
    protected abstract boolean mo16107x();

    /* renamed from: y */
    public boolean m16206y() {
        return this.f13876c != null;
    }

    /* renamed from: z */
    protected void m16207z(Appendable appendable, int i6, Document.OutputSettings outputSettings) {
        appendable.append('\n').append(C3068b.m15336l(i6 * outputSettings.m16030g()));
    }
}
