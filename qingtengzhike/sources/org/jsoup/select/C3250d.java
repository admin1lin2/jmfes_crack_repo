package org.jsoup.select;

import java.util.Iterator;
import org.jsoup.helper.C3121a;
import org.jsoup.nodes.AbstractC3133j;
import org.jsoup.nodes.Element;
import org.jsoup.select.NodeFilter;
import p112p5.InterfaceC3268a;

/* renamed from: org.jsoup.select.d */
/* loaded from: classes.dex */
public class C3250d {
    /* renamed from: a */
    public static NodeFilter.FilterResult m16481a(NodeFilter nodeFilter, AbstractC3133j abstractC3133j) {
        AbstractC3133j abstractC3133j2 = abstractC3133j;
        int i6 = 0;
        while (abstractC3133j2 != null) {
            NodeFilter.FilterResult mo16464a = nodeFilter.mo16464a(abstractC3133j2, i6);
            if (mo16464a == NodeFilter.FilterResult.STOP) {
                return mo16464a;
            }
            if (mo16464a != NodeFilter.FilterResult.CONTINUE || abstractC3133j2.mo16094n() <= 0) {
                while (abstractC3133j2.m16181A() == null && i6 > 0) {
                    NodeFilter.FilterResult filterResult = NodeFilter.FilterResult.CONTINUE;
                    if ((mo16464a == filterResult || mo16464a == NodeFilter.FilterResult.SKIP_CHILDREN) && (mo16464a = nodeFilter.mo16465b(abstractC3133j2, i6)) == NodeFilter.FilterResult.STOP) {
                        return mo16464a;
                    }
                    AbstractC3133j m16184J = abstractC3133j2.m16184J();
                    i6--;
                    if (mo16464a == NodeFilter.FilterResult.REMOVE) {
                        abstractC3133j2.m16186M();
                    }
                    mo16464a = filterResult;
                    abstractC3133j2 = m16184J;
                }
                if ((mo16464a == NodeFilter.FilterResult.CONTINUE || mo16464a == NodeFilter.FilterResult.SKIP_CHILDREN) && (mo16464a = nodeFilter.mo16465b(abstractC3133j2, i6)) == NodeFilter.FilterResult.STOP) {
                    return mo16464a;
                }
                if (abstractC3133j2 == abstractC3133j) {
                    return mo16464a;
                }
                AbstractC3133j m16181A = abstractC3133j2.m16181A();
                if (mo16464a == NodeFilter.FilterResult.REMOVE) {
                    abstractC3133j2.m16186M();
                }
                abstractC3133j2 = m16181A;
            } else {
                abstractC3133j2 = abstractC3133j2.m16203m(0);
                i6++;
            }
        }
        return NodeFilter.FilterResult.CONTINUE;
    }

    /* renamed from: b */
    public static void m16482b(NodeFilter nodeFilter, Elements elements) {
        C3121a.m16009i(nodeFilter);
        C3121a.m16009i(elements);
        Iterator<Element> it = elements.iterator();
        while (it.hasNext() && m16481a(nodeFilter, it.next()) != NodeFilter.FilterResult.STOP) {
        }
    }

    /* renamed from: c */
    public static void m16483c(InterfaceC3268a interfaceC3268a, AbstractC3133j abstractC3133j) {
        AbstractC3133j abstractC3133j2 = abstractC3133j;
        int i6 = 0;
        while (abstractC3133j2 != null) {
            interfaceC3268a.mo16111a(abstractC3133j2, i6);
            if (abstractC3133j2.mo16094n() > 0) {
                abstractC3133j2 = abstractC3133j2.m16203m(0);
                i6++;
            } else {
                while (abstractC3133j2.m16181A() == null && i6 > 0) {
                    interfaceC3268a.mo16112b(abstractC3133j2, i6);
                    abstractC3133j2 = abstractC3133j2.m16184J();
                    i6--;
                }
                interfaceC3268a.mo16112b(abstractC3133j2, i6);
                if (abstractC3133j2 == abstractC3133j) {
                    return;
                } else {
                    abstractC3133j2 = abstractC3133j2.m16181A();
                }
            }
        }
    }

    /* renamed from: d */
    public static void m16484d(InterfaceC3268a interfaceC3268a, Elements elements) {
        C3121a.m16009i(interfaceC3268a);
        C3121a.m16009i(elements);
        Iterator<Element> it = elements.iterator();
        while (it.hasNext()) {
            m16483c(interfaceC3268a, it.next());
        }
    }
}
