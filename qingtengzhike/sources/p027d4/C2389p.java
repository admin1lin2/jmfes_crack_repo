package p027d4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import p012b4.C1344a;
import p012b4.C1345b;
import p012b4.C1346c;
import p019c4.C1382a;
import p019c4.C1383b;
import p019c4.C1384c;
import p034e4.C2414a;
import p098n5.C3043a;

/* renamed from: d4.p */
/* loaded from: classes.dex */
public class C2389p {

    /* renamed from: a */
    private static List<String> f11543a = Arrays.asList("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z");

    /* renamed from: g */
    private String m12953g(C1382a c1382a) {
        return !C2414a.m13163a(c1382a.m7584d()) ? "复合题" : c1382a.m7582b() != null ? "选择题" : "填空题";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static /* synthetic */ C1344a m12954h(Element element) {
        C1344a c1344a = new C1344a();
        boolean z5 = true;
        c1344a.m7468e(Boolean.valueOf(element.m16057H0(String.format(".%s", "qml-isop"))));
        if (!element.m16057H0(String.format(".%s", "qml-exact")) && !c1344a.m7465b().booleanValue()) {
            z5 = false;
        }
        c1344a.m7466c(Boolean.valueOf(z5));
        c1344a.m7467d(c1344a.m7465b().booleanValue() ? element.m16052D0() : element.mo16013D());
        return c1344a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static /* synthetic */ C1345b m12955i(Element element) {
        Stream map;
        Collector list;
        Object collect;
        C1345b c1345b = new C1345b();
        map = element.m16072Z0(String.format(".%s", "qml-an")).stream().map(new Function() { // from class: d4.m
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                C1344a m12954h;
                m12954h = C2389p.m12954h((Element) obj);
                return m12954h;
            }
        });
        list = Collectors.toList();
        collect = map.collect(list);
        c1345b.m7470b((List) collect);
        return c1345b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static /* synthetic */ boolean m12956j(Element element) {
        return (element.m16057H0(".qml-sq") || element.m16057H0(".qml-og") || element.m16057H0(".ques-no")) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static /* synthetic */ boolean m12957k(Element element) {
        return element.m16057H0(".qml-bk");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static /* synthetic */ void m12958l(C1382a c1382a, C1382a c1382a2) {
        c1382a2.m7589i(c1382a.m7583c());
    }

    /* renamed from: n */
    private C1383b m12959n(Element element) {
        String format;
        if (element == null) {
            return null;
        }
        Elements m16072Z0 = element.m16072Z0(String.format(".%s", "qml-op"));
        C1383b c1383b = new C1383b();
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < m16072Z0.size(); i6++) {
            arrayList.add(new C1384c(m16072Z0.get(i6).mo16013D(), f11543a.get(i6)));
        }
        c1383b.m7594c(arrayList);
        if (element.m16095o0().get(0).m16057H0("table")) {
            element = element.m16072Z0(">table>tbody>tr").get(0);
            format = "td";
        } else {
            format = String.format(".%s", "qml-op");
        }
        c1383b.m7593b(Integer.valueOf(element.m16072Z0(format).size()));
        return c1383b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public C1382a m12960p(Element element) {
        Stream stream;
        Stream map;
        Collector list;
        Object collect;
        Stream filter;
        Collector list2;
        Object collect2;
        Stream filter2;
        long count;
        Stream stream2;
        Stream map2;
        Collector joining;
        Object collect3;
        String str = null;
        if (element == null) {
            return null;
        }
        final C1382a c1382a = new C1382a();
        stream = element.m16072Z0(String.format(">.%s>.%s", "qml-sq", "qml-stem")).stream();
        map = stream.map(new Function() { // from class: d4.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                C1382a m12960p;
                m12960p = C2389p.this.m12960p((Element) obj);
                return m12960p;
            }
        });
        list = Collectors.toList();
        collect = map.collect(list);
        c1382a.m7590j((List) collect);
        c1382a.m7587g(m12959n(element.m16072Z0(String.format(">.%s", "qml-og")).first()));
        filter = element.m16095o0().stream().filter(new Predicate() { // from class: d4.k
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean m12956j;
                m12956j = C2389p.m12956j((Element) obj);
                return m12956j;
            }
        });
        list2 = Collectors.toList();
        collect2 = filter.collect(list2);
        List list3 = (List) collect2;
        if (list3.size() > 0) {
            stream2 = list3.stream();
            map2 = stream2.map(new Function() { // from class: d4.n
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((Element) obj).mo16013D();
                }
            });
            joining = Collectors.joining();
            collect3 = map2.collect(joining);
            str = (String) collect3;
        }
        c1382a.m7586f(str);
        c1382a.m7591k(m12953g(c1382a));
        filter2 = element.m16109y0("sq").stream().filter(new Predicate() { // from class: d4.o
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean m12957k;
                m12957k = C2389p.m12957k((Element) obj);
                return m12957k;
            }
        });
        count = filter2.count();
        c1382a.m7588h((int) count);
        c1382a.m7589i(element.m16110z0("id-container", "question").size() > 0 ? 1 : 0);
        if (c1382a.m7584d() != null && c1382a.m7584d().size() > 0) {
            c1382a.m7584d().forEach(new Consumer() { // from class: d4.i
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    C2389p.m12958l(C1382a.this, (C1382a) obj);
                }
            });
        }
        return c1382a;
    }

    /* renamed from: m */
    public C1346c m12961m(String str) {
        Stream stream;
        Stream map;
        Collector list;
        Object collect;
        Document m15278a = C3043a.m15278a(str);
        if (m15278a == null) {
            return null;
        }
        m15278a.m16019q1(new Document.OutputSettings().m16033j(false));
        C1346c c1346c = new C1346c();
        Element first = m15278a.m16072Z0(String.format(".%s", "qml-answer")).first();
        if (first == null) {
            return null;
        }
        stream = first.m16072Z0(String.format(".%s", "qml-an-sq")).stream();
        map = stream.map(new Function() { // from class: d4.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                C1345b m12955i;
                m12955i = C2389p.m12955i((Element) obj);
                return m12955i;
            }
        });
        list = Collectors.toList();
        collect = map.collect(list);
        c1346c.m7472b((List) collect);
        return c1346c;
    }

    /* renamed from: o */
    public C1382a m12962o(String str) {
        Document m15278a = C3043a.m15278a(str);
        if (m15278a == null) {
            return null;
        }
        m15278a.m16019q1(new Document.OutputSettings().m16033j(false));
        return m12960p(m15278a.m16072Z0(String.format("%s.%s", "div", "qml-stem")).first());
    }
}
