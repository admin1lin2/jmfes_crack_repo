package org.jsoup.select;

import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import org.jsoup.helper.C3121a;
import org.jsoup.nodes.Element;

/* loaded from: classes.dex */
public class Selector {

    public static class SelectorParseException extends IllegalStateException {
        public SelectorParseException(String str, Object... objArr) {
            super(String.format(str, objArr));
        }
    }

    /* renamed from: a */
    static Elements m16466a(Collection<Element> collection, Collection<Element> collection2) {
        boolean z5;
        Elements elements = new Elements();
        for (Element element : collection) {
            Iterator<Element> it = collection2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z5 = false;
                    break;
                }
                if (element.equals(it.next())) {
                    z5 = true;
                    break;
                }
            }
            if (!z5) {
                elements.add(element);
            }
        }
        return elements;
    }

    /* renamed from: b */
    public static Elements m16467b(String str, Iterable<Element> iterable) {
        C3121a.m16007g(str);
        C3121a.m16009i(iterable);
        AbstractC3249c m16503t = C3251e.m16503t(str);
        ArrayList arrayList = new ArrayList();
        IdentityHashMap identityHashMap = new IdentityHashMap();
        Iterator<Element> it = iterable.iterator();
        while (it.hasNext()) {
            Iterator<Element> it2 = m16469d(m16503t, it.next()).iterator();
            while (it2.hasNext()) {
                Element next = it2.next();
                if (!identityHashMap.containsKey(next)) {
                    arrayList.add(next);
                    identityHashMap.put(next, Boolean.TRUE);
                }
            }
        }
        return new Elements((List<Element>) arrayList);
    }

    /* renamed from: c */
    public static Elements m16468c(String str, Element element) {
        C3121a.m16007g(str);
        return m16469d(C3251e.m16503t(str), element);
    }

    /* renamed from: d */
    public static Elements m16469d(AbstractC3249c abstractC3249c, Element element) {
        C3121a.m16009i(abstractC3249c);
        C3121a.m16009i(element);
        return C3247a.m16471a(abstractC3249c, element);
    }

    /* renamed from: e */
    public static Element m16470e(String str, Element element) {
        C3121a.m16007g(str);
        return C3247a.m16472b(C3251e.m16503t(str), element);
    }
}
