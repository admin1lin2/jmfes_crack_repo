package org.jsoup.select;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.jsoup.helper.C3121a;
import org.jsoup.nodes.AbstractC3133j;
import org.jsoup.nodes.C3127d;
import org.jsoup.nodes.C3128e;
import org.jsoup.nodes.C3131h;
import org.jsoup.nodes.C3136m;
import org.jsoup.nodes.Element;
import p105o5.C3068b;
import p112p5.InterfaceC3268a;

/* loaded from: classes.dex */
public class Elements extends ArrayList<Element> {
    public Elements() {
    }

    public Elements(int i6) {
        super(i6);
    }

    public Elements(Collection<Element> collection) {
        super(collection);
    }

    public Elements(List<Element> list) {
        super(list);
    }

    public Elements(Element... elementArr) {
        super(Arrays.asList(elementArr));
    }

    /* renamed from: a */
    private <T extends AbstractC3133j> List<T> m16460a(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            Element next = it.next();
            if (next.getClass().isInstance(cls)) {
                arrayList.add(cls.cast(next));
            } else if (AbstractC3133j.class.isAssignableFrom(cls)) {
                for (int i6 = 0; i6 < next.mo16094n(); i6++) {
                    AbstractC3133j m16203m = next.m16203m(i6);
                    if (cls.isInstance(m16203m)) {
                        arrayList.add(cls.cast(m16203m));
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    private Elements m16461b(String str, boolean z5, boolean z6) {
        Elements elements = new Elements();
        AbstractC3249c m16503t = str != null ? C3251e.m16503t(str) : null;
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            Element next = it.next();
            do {
                next = z5 ? next.m16061M0() : next.m16068U0();
                if (next != null) {
                    if (m16503t == null || next.m16059I0(m16503t)) {
                        elements.add(next);
                    }
                }
            } while (z6);
        }
        return elements;
    }

    public Elements addClass(String str) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16076d0(str);
        }
        return this;
    }

    public Elements after(String str) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16078e0(str);
        }
        return this;
    }

    public Elements append(String str) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16080f0(str);
        }
        return this;
    }

    public String attr(String str) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            Element next = it.next();
            if (next.mo16165w(str)) {
                return next.mo16164g(str);
            }
        }
        return "";
    }

    public Elements attr(String str, String str2) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16087j0(str, str2);
        }
        return this;
    }

    public Elements before(String str) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16089k0(str);
        }
        return this;
    }

    @Override // java.util.ArrayList
    public Elements clone() {
        Elements elements = new Elements(size());
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            elements.add(it.next().mo16021s0());
        }
        return elements;
    }

    public List<C3127d> comments() {
        return m16460a(C3127d.class);
    }

    public List<C3128e> dataNodes() {
        return m16460a(C3128e.class);
    }

    public List<String> eachAttr(String str) {
        ArrayList arrayList = new ArrayList(size());
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            Element next = it.next();
            if (next.mo16165w(str)) {
                arrayList.add(next.mo16164g(str));
            }
        }
        return arrayList;
    }

    public List<String> eachText() {
        ArrayList arrayList = new ArrayList(size());
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            Element next = it.next();
            if (next.m16049B0()) {
                arrayList.add(next.m16081f1());
            }
        }
        return arrayList;
    }

    public Elements empty() {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().mo16101t();
        }
        return this;
    }

    /* renamed from: eq */
    public Elements m16462eq(int i6) {
        return size() > i6 ? new Elements(get(i6)) : new Elements();
    }

    public Elements filter(NodeFilter nodeFilter) {
        C3250d.m16482b(nodeFilter, this);
        return this;
    }

    public Element first() {
        if (isEmpty()) {
            return null;
        }
        return get(0);
    }

    public List<C3131h> forms() {
        return m16460a(C3131h.class);
    }

    public boolean hasAttr(String str) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            if (it.next().mo16165w(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasClass(String str) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            if (it.next().m16048A0(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasText() {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            if (it.next().m16049B0()) {
                return true;
            }
        }
        return false;
    }

    public String html() {
        StringBuilder m15326b = C3068b.m15326b();
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            Element next = it.next();
            if (m15326b.length() != 0) {
                m15326b.append("\n");
            }
            m15326b.append(next.m16052D0());
        }
        return C3068b.m15337m(m15326b);
    }

    public Elements html(String str) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16053E0(str);
        }
        return this;
    }

    /* renamed from: is */
    public boolean m16463is(String str) {
        AbstractC3249c m16503t = C3251e.m16503t(str);
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            if (it.next().m16059I0(m16503t)) {
                return true;
            }
        }
        return false;
    }

    public Element last() {
        if (isEmpty()) {
            return null;
        }
        return get(size() - 1);
    }

    public Elements next() {
        return m16461b(null, true, false);
    }

    public Elements next(String str) {
        return m16461b(str, true, false);
    }

    public Elements nextAll() {
        return m16461b(null, true, true);
    }

    public Elements nextAll(String str) {
        return m16461b(str, true, true);
    }

    public Elements not(String str) {
        return Selector.m16466a(this, Selector.m16467b(str, this));
    }

    public String outerHtml() {
        StringBuilder m15326b = C3068b.m15326b();
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            Element next = it.next();
            if (m15326b.length() != 0) {
                m15326b.append("\n");
            }
            m15326b.append(next.mo16013D());
        }
        return C3068b.m15337m(m15326b);
    }

    public Elements parents() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            linkedHashSet.addAll(it.next().m16065R0());
        }
        return new Elements(linkedHashSet);
    }

    public Elements prepend(String str) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16067S0(str);
        }
        return this;
    }

    public Elements prev() {
        return m16461b(null, false, false);
    }

    public Elements prev(String str) {
        return m16461b(str, false, false);
    }

    public Elements prevAll() {
        return m16461b(null, false, true);
    }

    public Elements prevAll(String str) {
        return m16461b(str, false, true);
    }

    public Elements remove() {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16186M();
        }
        return this;
    }

    public Elements removeAttr(String str) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16069V0(str);
        }
        return this;
    }

    public Elements removeClass(String str) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16070W0(str);
        }
        return this;
    }

    public Elements select(String str) {
        return Selector.m16467b(str, this);
    }

    public Elements tagName(String str) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16079e1(str);
        }
        return this;
    }

    public String text() {
        StringBuilder m15326b = C3068b.m15326b();
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            Element next = it.next();
            if (m15326b.length() != 0) {
                m15326b.append(" ");
            }
            m15326b.append(next.m16081f1());
        }
        return C3068b.m15337m(m15326b);
    }

    public List<C3136m> textNodes() {
        return m16460a(C3136m.class);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return outerHtml();
    }

    public Elements toggleClass(String str) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16085i1(str);
        }
        return this;
    }

    public Elements traverse(InterfaceC3268a interfaceC3268a) {
        C3250d.m16484d(interfaceC3268a, this);
        return this;
    }

    public Elements unwrap() {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16196Y();
        }
        return this;
    }

    public String val() {
        return size() > 0 ? first().m16088j1() : "";
    }

    public Elements val(String str) {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16090k1(str);
        }
        return this;
    }

    public Elements wrap(String str) {
        C3121a.m16007g(str);
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m16092l1(str);
        }
        return this;
    }
}
