package org.jsoup.nodes;

import org.jsoup.parser.C3243f;
import org.jsoup.select.Elements;

/* renamed from: org.jsoup.nodes.h */
/* loaded from: classes.dex */
public class C3131h extends Element {

    /* renamed from: n */
    private final Elements f13873n;

    public C3131h(C3243f c3243f, String str, C3125b c3125b) {
        super(c3243f, str, c3125b);
        this.f13873n = new Elements();
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: O */
    protected void mo16172O(AbstractC3133j abstractC3133j) {
        super.mo16172O(abstractC3133j);
        this.f13873n.remove(abstractC3133j);
    }

    /* renamed from: m1 */
    public C3131h m16173m1(Element element) {
        this.f13873n.add(element);
        return this;
    }

    @Override // org.jsoup.nodes.Element
    /* renamed from: n1, reason: merged with bridge method [inline-methods] */
    public C3131h mo16021s0() {
        return (C3131h) super.mo16021s0();
    }
}
