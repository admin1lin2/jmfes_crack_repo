package org.jsoup.select;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import org.jsoup.nodes.Element;
import p105o5.C3068b;

/* renamed from: org.jsoup.select.b */
/* loaded from: classes.dex */
abstract class AbstractC3248b extends AbstractC3249c {

    /* renamed from: a */
    final ArrayList<AbstractC3249c> f14036a;

    /* renamed from: b */
    int f14037b;

    /* renamed from: org.jsoup.select.b$a */
    static final class a extends AbstractC3248b {
        a(Collection<AbstractC3249c> collection) {
            super(collection);
        }

        a(AbstractC3249c... abstractC3249cArr) {
            this(Arrays.asList(abstractC3249cArr));
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            for (int i6 = 0; i6 < this.f14037b; i6++) {
                if (!this.f14036a.get(i6).mo16477a(element, element2)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return C3068b.m15334j(this.f14036a, " ");
        }
    }

    /* renamed from: org.jsoup.select.b$b */
    static final class b extends AbstractC3248b {
        b() {
        }

        b(Collection<AbstractC3249c> collection) {
            if (this.f14037b > 1) {
                this.f14036a.add(new a(collection));
            } else {
                this.f14036a.addAll(collection);
            }
            m16476d();
        }

        b(AbstractC3249c... abstractC3249cArr) {
            this(Arrays.asList(abstractC3249cArr));
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            for (int i6 = 0; i6 < this.f14037b; i6++) {
                if (this.f14036a.get(i6).mo16477a(element, element2)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: e */
        public void m16478e(AbstractC3249c abstractC3249c) {
            this.f14036a.add(abstractC3249c);
            m16476d();
        }

        public String toString() {
            return C3068b.m15334j(this.f14036a, ", ");
        }
    }

    AbstractC3248b() {
        this.f14037b = 0;
        this.f14036a = new ArrayList<>();
    }

    AbstractC3248b(Collection<AbstractC3249c> collection) {
        this();
        this.f14036a.addAll(collection);
        m16476d();
    }

    /* renamed from: b */
    void m16474b(AbstractC3249c abstractC3249c) {
        this.f14036a.set(this.f14037b - 1, abstractC3249c);
    }

    /* renamed from: c */
    AbstractC3249c m16475c() {
        int i6 = this.f14037b;
        if (i6 > 0) {
            return this.f14036a.get(i6 - 1);
        }
        return null;
    }

    /* renamed from: d */
    void m16476d() {
        this.f14037b = this.f14036a.size();
    }
}
