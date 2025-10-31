package org.jsoup.select;

import java.util.Iterator;
import org.jsoup.nodes.Element;

/* renamed from: org.jsoup.select.f */
/* loaded from: classes.dex */
abstract class AbstractC3252f extends AbstractC3249c {

    /* renamed from: a */
    AbstractC3249c f14063a;

    /* renamed from: org.jsoup.select.f$a */
    static class a extends AbstractC3252f {
        public a(AbstractC3249c abstractC3249c) {
            this.f14063a = abstractC3249c;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            Iterator<Element> it = element2.m16108x0().iterator();
            while (it.hasNext()) {
                Element next = it.next();
                if (next != element2 && this.f14063a.mo16477a(element2, next)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format(":has(%s)", this.f14063a);
        }
    }

    /* renamed from: org.jsoup.select.f$b */
    static class b extends AbstractC3252f {
        public b(AbstractC3249c abstractC3249c) {
            this.f14063a = abstractC3249c;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            Element mo16058I;
            return (element == element2 || (mo16058I = element2.mo16058I()) == null || !this.f14063a.mo16477a(element, mo16058I)) ? false : true;
        }

        public String toString() {
            return String.format(":ImmediateParent%s", this.f14063a);
        }
    }

    /* renamed from: org.jsoup.select.f$c */
    static class c extends AbstractC3252f {
        public c(AbstractC3249c abstractC3249c) {
            this.f14063a = abstractC3249c;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            Element m16068U0;
            return (element == element2 || (m16068U0 = element2.m16068U0()) == null || !this.f14063a.mo16477a(element, m16068U0)) ? false : true;
        }

        public String toString() {
            return String.format(":prev%s", this.f14063a);
        }
    }

    /* renamed from: org.jsoup.select.f$d */
    static class d extends AbstractC3252f {
        public d(AbstractC3249c abstractC3249c) {
            this.f14063a = abstractC3249c;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return !this.f14063a.mo16477a(element, element2);
        }

        public String toString() {
            return String.format(":not%s", this.f14063a);
        }
    }

    /* renamed from: org.jsoup.select.f$e */
    static class e extends AbstractC3252f {
        public e(AbstractC3249c abstractC3249c) {
            this.f14063a = abstractC3249c;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            if (element == element2) {
                return false;
            }
            do {
                element2 = element2.mo16058I();
                if (this.f14063a.mo16477a(element, element2)) {
                    return true;
                }
            } while (element2 != element);
            return false;
        }

        public String toString() {
            return String.format(":parent%s", this.f14063a);
        }
    }

    /* renamed from: org.jsoup.select.f$f */
    static class f extends AbstractC3252f {
        public f(AbstractC3249c abstractC3249c) {
            this.f14063a = abstractC3249c;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            if (element == element2) {
                return false;
            }
            do {
                element2 = element2.m16068U0();
                if (element2 == null) {
                    return false;
                }
            } while (!this.f14063a.mo16477a(element, element2));
            return true;
        }

        public String toString() {
            return String.format(":prev*%s", this.f14063a);
        }
    }

    /* renamed from: org.jsoup.select.f$g */
    static class g extends AbstractC3249c {
        g() {
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return element == element2;
        }
    }

    AbstractC3252f() {
    }
}
