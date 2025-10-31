package org.jsoup.parser;

import java.io.StringReader;
import java.util.List;
import org.jsoup.nodes.AbstractC3133j;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

/* renamed from: org.jsoup.parser.e */
/* loaded from: classes.dex */
public class C3242e {

    /* renamed from: a */
    private AbstractC3246i f13978a;

    /* renamed from: b */
    private ParseErrorList f13979b = ParseErrorList.noTracking();

    /* renamed from: c */
    private C3241d f13980c;

    public C3242e(AbstractC3246i abstractC3246i) {
        this.f13978a = abstractC3246i;
        this.f13980c = abstractC3246i.mo16347b();
    }

    /* renamed from: b */
    public static Document m16394b(String str, String str2) {
        C3239b c3239b = new C3239b();
        return c3239b.m16456e(new StringReader(str), str2, new C3242e(c3239b));
    }

    /* renamed from: a */
    public ParseErrorList m16395a() {
        return this.f13979b;
    }

    /* renamed from: c */
    public List<AbstractC3133j> m16396c(String str, Element element, String str2) {
        return this.f13978a.mo16352f(str, element, str2, this);
    }

    /* renamed from: d */
    public C3241d m16397d() {
        return this.f13980c;
    }
}
