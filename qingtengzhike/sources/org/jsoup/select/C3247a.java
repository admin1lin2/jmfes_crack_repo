package org.jsoup.select;

import org.jsoup.nodes.AbstractC3133j;
import org.jsoup.nodes.Element;
import org.jsoup.select.NodeFilter;
import p112p5.InterfaceC3268a;

/* renamed from: org.jsoup.select.a */
/* loaded from: classes.dex */
public class C3247a {

    /* renamed from: org.jsoup.select.a$a */
    private static class a implements InterfaceC3268a {

        /* renamed from: a */
        private final Element f14030a;

        /* renamed from: b */
        private final Elements f14031b;

        /* renamed from: c */
        private final AbstractC3249c f14032c;

        a(Element element, Elements elements, AbstractC3249c abstractC3249c) {
            this.f14030a = element;
            this.f14031b = elements;
            this.f14032c = abstractC3249c;
        }

        @Override // p112p5.InterfaceC3268a
        /* renamed from: a */
        public void mo16111a(AbstractC3133j abstractC3133j, int i6) {
            if (abstractC3133j instanceof Element) {
                Element element = (Element) abstractC3133j;
                if (this.f14032c.mo16477a(this.f14030a, element)) {
                    this.f14031b.add(element);
                }
            }
        }

        @Override // p112p5.InterfaceC3268a
        /* renamed from: b */
        public void mo16112b(AbstractC3133j abstractC3133j, int i6) {
        }
    }

    /* renamed from: org.jsoup.select.a$b */
    private static class b implements NodeFilter {

        /* renamed from: a */
        private final Element f14033a;

        /* renamed from: b */
        private Element f14034b = null;

        /* renamed from: c */
        private final AbstractC3249c f14035c;

        b(Element element, AbstractC3249c abstractC3249c) {
            this.f14033a = element;
            this.f14035c = abstractC3249c;
        }

        @Override // org.jsoup.select.NodeFilter
        /* renamed from: a */
        public NodeFilter.FilterResult mo16464a(AbstractC3133j abstractC3133j, int i6) {
            if (abstractC3133j instanceof Element) {
                Element element = (Element) abstractC3133j;
                if (this.f14035c.mo16477a(this.f14033a, element)) {
                    this.f14034b = element;
                    return NodeFilter.FilterResult.STOP;
                }
            }
            return NodeFilter.FilterResult.CONTINUE;
        }

        @Override // org.jsoup.select.NodeFilter
        /* renamed from: b */
        public NodeFilter.FilterResult mo16465b(AbstractC3133j abstractC3133j, int i6) {
            return NodeFilter.FilterResult.CONTINUE;
        }
    }

    /* renamed from: a */
    public static Elements m16471a(AbstractC3249c abstractC3249c, Element element) {
        Elements elements = new Elements();
        C3250d.m16483c(new a(element, elements, abstractC3249c), element);
        return elements;
    }

    /* renamed from: b */
    public static Element m16472b(AbstractC3249c abstractC3249c, Element element) {
        b bVar = new b(element, abstractC3249c);
        C3250d.m16481a(bVar, element);
        return bVar.f14034b;
    }
}
