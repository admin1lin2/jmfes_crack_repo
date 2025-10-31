package org.jsoup.nodes;

import org.jsoup.nodes.Document;
import org.jsoup.parser.C3239b;
import org.jsoup.parser.C3242e;

/* renamed from: org.jsoup.nodes.k */
/* loaded from: classes.dex */
final class C3134k {
    /* renamed from: a */
    static Document.OutputSettings m16208a(AbstractC3133j abstractC3133j) {
        Document m16183H = abstractC3133j.m16183H();
        if (m16183H == null) {
            m16183H = new Document("");
        }
        return m16183H.m16017p1();
    }

    /* renamed from: b */
    static C3242e m16209b(AbstractC3133j abstractC3133j) {
        Document m16183H = abstractC3133j.m16183H();
        return (m16183H == null || m16183H.m16022s1() == null) ? new C3242e(new C3239b()) : m16183H.m16022s1();
    }
}
