package org.jsoup.select;

import java.util.Iterator;
import java.util.regex.Pattern;
import org.jsoup.helper.C3121a;
import org.jsoup.nodes.AbstractC3133j;
import org.jsoup.nodes.C3124a;
import org.jsoup.nodes.C3127d;
import org.jsoup.nodes.C3129f;
import org.jsoup.nodes.C3135l;
import org.jsoup.nodes.C3136m;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.C3243f;
import p105o5.C3067a;

/* renamed from: org.jsoup.select.c */
/* loaded from: classes.dex */
public abstract class AbstractC3249c {

    /* renamed from: org.jsoup.select.c$a */
    public static final class a extends AbstractC3249c {
        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return true;
        }

        public String toString() {
            return "*";
        }
    }

    /* renamed from: org.jsoup.select.c$a0 */
    public static final class a0 extends o {
        public a0(int i6, int i7) {
            super(i6, i7);
        }

        @Override // org.jsoup.select.AbstractC3249c.o
        /* renamed from: b */
        protected int mo16479b(Element element, Element element2) {
            return element2.mo16058I().m16095o0().size() - element2.m16105v0();
        }

        @Override // org.jsoup.select.AbstractC3249c.o
        /* renamed from: c */
        protected String mo16480c() {
            return "nth-last-child";
        }
    }

    /* renamed from: org.jsoup.select.c$b */
    public static final class b extends AbstractC3249c {

        /* renamed from: a */
        private String f14038a;

        public b(String str) {
            this.f14038a = str;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return element2.mo16165w(this.f14038a);
        }

        public String toString() {
            return String.format("[%s]", this.f14038a);
        }
    }

    /* renamed from: org.jsoup.select.c$b0 */
    public static class b0 extends o {
        public b0(int i6, int i7) {
            super(i6, i7);
        }

        @Override // org.jsoup.select.AbstractC3249c.o
        /* renamed from: b */
        protected int mo16479b(Element element, Element element2) {
            Elements m16095o0 = element2.mo16058I().m16095o0();
            int i6 = 0;
            for (int m16105v0 = element2.m16105v0(); m16105v0 < m16095o0.size(); m16105v0++) {
                if (m16095o0.get(m16105v0).m16075c1().equals(element2.m16075c1())) {
                    i6++;
                }
            }
            return i6;
        }

        @Override // org.jsoup.select.AbstractC3249c.o
        /* renamed from: c */
        protected String mo16480c() {
            return "nth-last-of-type";
        }
    }

    /* renamed from: org.jsoup.select.c$c */
    public static abstract class c extends AbstractC3249c {

        /* renamed from: a */
        String f14039a;

        /* renamed from: b */
        String f14040b;

        public c(String str, String str2) {
            this(str, str2, true);
        }

        public c(String str, String str2, boolean z5) {
            C3121a.m16007g(str);
            C3121a.m16007g(str2);
            this.f14039a = C3067a.m15323b(str);
            boolean z6 = (str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""));
            str2 = z6 ? str2.substring(1, str2.length() - 1) : str2;
            this.f14040b = z5 ? C3067a.m15323b(str2) : C3067a.m15324c(str2, z6);
        }
    }

    /* renamed from: org.jsoup.select.c$c0 */
    public static class c0 extends o {
        public c0(int i6, int i7) {
            super(i6, i7);
        }

        @Override // org.jsoup.select.AbstractC3249c.o
        /* renamed from: b */
        protected int mo16479b(Element element, Element element2) {
            Iterator<Element> it = element2.mo16058I().m16095o0().iterator();
            int i6 = 0;
            while (it.hasNext()) {
                Element next = it.next();
                if (next.m16075c1().equals(element2.m16075c1())) {
                    i6++;
                }
                if (next == element2) {
                    break;
                }
            }
            return i6;
        }

        @Override // org.jsoup.select.AbstractC3249c.o
        /* renamed from: c */
        protected String mo16480c() {
            return "nth-of-type";
        }
    }

    /* renamed from: org.jsoup.select.c$d */
    public static final class d extends AbstractC3249c {

        /* renamed from: a */
        private String f14041a;

        public d(String str) {
            C3121a.m16007g(str);
            this.f14041a = C3067a.m15322a(str);
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            Iterator<C3124a> it = element2.mo16084i().m16144g().iterator();
            while (it.hasNext()) {
                if (C3067a.m15322a(it.next().getKey()).startsWith(this.f14041a)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("[^%s]", this.f14041a);
        }
    }

    /* renamed from: org.jsoup.select.c$d0 */
    public static final class d0 extends AbstractC3249c {
        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            Element mo16058I = element2.mo16058I();
            return (mo16058I == null || (mo16058I instanceof Document) || !element2.m16074b1().isEmpty()) ? false : true;
        }

        public String toString() {
            return ":only-child";
        }
    }

    /* renamed from: org.jsoup.select.c$e */
    public static final class e extends c {
        public e(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return element2.mo16165w(this.f14039a) && this.f14040b.equalsIgnoreCase(element2.mo16164g(this.f14039a).trim());
        }

        public String toString() {
            return String.format("[%s=%s]", this.f14039a, this.f14040b);
        }
    }

    /* renamed from: org.jsoup.select.c$e0 */
    public static final class e0 extends AbstractC3249c {
        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            Element mo16058I = element2.mo16058I();
            if (mo16058I == null || (mo16058I instanceof Document)) {
                return false;
            }
            Iterator<Element> it = mo16058I.m16095o0().iterator();
            int i6 = 0;
            while (it.hasNext()) {
                if (it.next().m16075c1().equals(element2.m16075c1())) {
                    i6++;
                }
            }
            return i6 == 1;
        }

        public String toString() {
            return ":only-of-type";
        }
    }

    /* renamed from: org.jsoup.select.c$f */
    public static final class f extends c {
        public f(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return element2.mo16165w(this.f14039a) && C3067a.m15322a(element2.mo16164g(this.f14039a)).contains(this.f14040b);
        }

        public String toString() {
            return String.format("[%s*=%s]", this.f14039a, this.f14040b);
        }
    }

    /* renamed from: org.jsoup.select.c$f0 */
    public static final class f0 extends AbstractC3249c {
        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            if (element instanceof Document) {
                element = element.m16093m0(0);
            }
            return element2 == element;
        }

        public String toString() {
            return ":root";
        }
    }

    /* renamed from: org.jsoup.select.c$g */
    public static final class g extends c {
        public g(String str, String str2) {
            super(str, str2, false);
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return element2.mo16165w(this.f14039a) && C3067a.m15322a(element2.mo16164g(this.f14039a)).endsWith(this.f14040b);
        }

        public String toString() {
            return String.format("[%s$=%s]", this.f14039a, this.f14040b);
        }
    }

    /* renamed from: org.jsoup.select.c$g0 */
    public static final class g0 extends AbstractC3249c {
        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            if (element2 instanceof C3135l) {
                return true;
            }
            for (C3136m c3136m : element2.m16083h1()) {
                C3135l c3135l = new C3135l(C3243f.m16399o(element2.m16077d1()), element2.mo16086j(), element2.mo16084i());
                c3136m.m16190R(c3135l);
                c3135l.m16082g0(c3136m);
            }
            return false;
        }

        public String toString() {
            return ":matchText";
        }
    }

    /* renamed from: org.jsoup.select.c$h */
    public static final class h extends AbstractC3249c {

        /* renamed from: a */
        String f14042a;

        /* renamed from: b */
        Pattern f14043b;

        public h(String str, Pattern pattern) {
            this.f14042a = C3067a.m15323b(str);
            this.f14043b = pattern;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return element2.mo16165w(this.f14042a) && this.f14043b.matcher(element2.mo16164g(this.f14042a)).find();
        }

        public String toString() {
            return String.format("[%s~=%s]", this.f14042a, this.f14043b.toString());
        }
    }

    /* renamed from: org.jsoup.select.c$h0 */
    public static final class h0 extends AbstractC3249c {

        /* renamed from: a */
        private Pattern f14044a;

        public h0(Pattern pattern) {
            this.f14044a = pattern;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return this.f14044a.matcher(element2.m16081f1()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", this.f14044a);
        }
    }

    /* renamed from: org.jsoup.select.c$i */
    public static final class i extends c {
        public i(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return !this.f14040b.equalsIgnoreCase(element2.mo16164g(this.f14039a));
        }

        public String toString() {
            return String.format("[%s!=%s]", this.f14039a, this.f14040b);
        }
    }

    /* renamed from: org.jsoup.select.c$i0 */
    public static final class i0 extends AbstractC3249c {

        /* renamed from: a */
        private Pattern f14045a;

        public i0(Pattern pattern) {
            this.f14045a = pattern;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return this.f14045a.matcher(element2.m16063O0()).find();
        }

        public String toString() {
            return String.format(":matchesOwn(%s)", this.f14045a);
        }
    }

    /* renamed from: org.jsoup.select.c$j */
    public static final class j extends c {
        public j(String str, String str2) {
            super(str, str2, false);
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return element2.mo16165w(this.f14039a) && C3067a.m15322a(element2.mo16164g(this.f14039a)).startsWith(this.f14040b);
        }

        public String toString() {
            return String.format("[%s^=%s]", this.f14039a, this.f14040b);
        }
    }

    /* renamed from: org.jsoup.select.c$j0 */
    public static final class j0 extends AbstractC3249c {

        /* renamed from: a */
        private String f14046a;

        public j0(String str) {
            this.f14046a = str;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return element2.m16062N0().equals(this.f14046a);
        }

        public String toString() {
            return String.format("%s", this.f14046a);
        }
    }

    /* renamed from: org.jsoup.select.c$k */
    public static final class k extends AbstractC3249c {

        /* renamed from: a */
        private String f14047a;

        public k(String str) {
            this.f14047a = str;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return element2.m16048A0(this.f14047a);
        }

        public String toString() {
            return String.format(".%s", this.f14047a);
        }
    }

    /* renamed from: org.jsoup.select.c$k0 */
    public static final class k0 extends AbstractC3249c {

        /* renamed from: a */
        private String f14048a;

        public k0(String str) {
            this.f14048a = str;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return element2.m16062N0().endsWith(this.f14048a);
        }

        public String toString() {
            return String.format("%s", this.f14048a);
        }
    }

    /* renamed from: org.jsoup.select.c$l */
    public static final class l extends AbstractC3249c {

        /* renamed from: a */
        private String f14049a;

        public l(String str) {
            this.f14049a = C3067a.m15322a(str);
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return C3067a.m15322a(element2.m16102t0()).contains(this.f14049a);
        }

        public String toString() {
            return String.format(":containsData(%s)", this.f14049a);
        }
    }

    /* renamed from: org.jsoup.select.c$m */
    public static final class m extends AbstractC3249c {

        /* renamed from: a */
        private String f14050a;

        public m(String str) {
            this.f14050a = C3067a.m15322a(str);
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return C3067a.m15322a(element2.m16063O0()).contains(this.f14050a);
        }

        public String toString() {
            return String.format(":containsOwn(%s)", this.f14050a);
        }
    }

    /* renamed from: org.jsoup.select.c$n */
    public static final class n extends AbstractC3249c {

        /* renamed from: a */
        private String f14051a;

        public n(String str) {
            this.f14051a = C3067a.m15322a(str);
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return C3067a.m15322a(element2.m16081f1()).contains(this.f14051a);
        }

        public String toString() {
            return String.format(":contains(%s)", this.f14051a);
        }
    }

    /* renamed from: org.jsoup.select.c$o */
    public static abstract class o extends AbstractC3249c {

        /* renamed from: a */
        protected final int f14052a;

        /* renamed from: b */
        protected final int f14053b;

        public o(int i6, int i7) {
            this.f14052a = i6;
            this.f14053b = i7;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            Element mo16058I = element2.mo16058I();
            if (mo16058I == null || (mo16058I instanceof Document)) {
                return false;
            }
            int mo16479b = mo16479b(element, element2);
            int i6 = this.f14052a;
            if (i6 == 0) {
                return mo16479b == this.f14053b;
            }
            int i7 = this.f14053b;
            return (mo16479b - i7) * i6 >= 0 && (mo16479b - i7) % i6 == 0;
        }

        /* renamed from: b */
        protected abstract int mo16479b(Element element, Element element2);

        /* renamed from: c */
        protected abstract String mo16480c();

        public String toString() {
            return this.f14052a == 0 ? String.format(":%s(%d)", mo16480c(), Integer.valueOf(this.f14053b)) : this.f14053b == 0 ? String.format(":%s(%dn)", mo16480c(), Integer.valueOf(this.f14052a)) : String.format(":%s(%dn%+d)", mo16480c(), Integer.valueOf(this.f14052a), Integer.valueOf(this.f14053b));
        }
    }

    /* renamed from: org.jsoup.select.c$p */
    public static final class p extends AbstractC3249c {

        /* renamed from: a */
        private String f14054a;

        public p(String str) {
            this.f14054a = str;
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return this.f14054a.equals(element2.m16055F0());
        }

        public String toString() {
            return String.format("#%s", this.f14054a);
        }
    }

    /* renamed from: org.jsoup.select.c$q */
    public static final class q extends r {
        public q(int i6) {
            super(i6);
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return element2.m16105v0() == this.f14055a;
        }

        public String toString() {
            return String.format(":eq(%d)", Integer.valueOf(this.f14055a));
        }
    }

    /* renamed from: org.jsoup.select.c$r */
    public static abstract class r extends AbstractC3249c {

        /* renamed from: a */
        int f14055a;

        public r(int i6) {
            this.f14055a = i6;
        }
    }

    /* renamed from: org.jsoup.select.c$s */
    public static final class s extends r {
        public s(int i6) {
            super(i6);
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return element2.m16105v0() > this.f14055a;
        }

        public String toString() {
            return String.format(":gt(%d)", Integer.valueOf(this.f14055a));
        }
    }

    /* renamed from: org.jsoup.select.c$t */
    public static final class t extends r {
        public t(int i6) {
            super(i6);
        }

        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            return element != element2 && element2.m16105v0() < this.f14055a;
        }

        public String toString() {
            return String.format(":lt(%d)", Integer.valueOf(this.f14055a));
        }
    }

    /* renamed from: org.jsoup.select.c$u */
    public static final class u extends AbstractC3249c {
        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            for (AbstractC3133j abstractC3133j : element2.m16204o()) {
                if (!(abstractC3133j instanceof C3127d) && !(abstractC3133j instanceof C3129f)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return ":empty";
        }
    }

    /* renamed from: org.jsoup.select.c$v */
    public static final class v extends AbstractC3249c {
        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            Element mo16058I = element2.mo16058I();
            return (mo16058I == null || (mo16058I instanceof Document) || element2.m16105v0() != 0) ? false : true;
        }

        public String toString() {
            return ":first-child";
        }
    }

    /* renamed from: org.jsoup.select.c$w */
    public static final class w extends c0 {
        public w() {
            super(0, 1);
        }

        @Override // org.jsoup.select.AbstractC3249c.o
        public String toString() {
            return ":first-of-type";
        }
    }

    /* renamed from: org.jsoup.select.c$x */
    public static final class x extends AbstractC3249c {
        @Override // org.jsoup.select.AbstractC3249c
        /* renamed from: a */
        public boolean mo16477a(Element element, Element element2) {
            Element mo16058I = element2.mo16058I();
            return (mo16058I == null || (mo16058I instanceof Document) || element2.m16105v0() != mo16058I.m16095o0().size() - 1) ? false : true;
        }

        public String toString() {
            return ":last-child";
        }
    }

    /* renamed from: org.jsoup.select.c$y */
    public static final class y extends b0 {
        public y() {
            super(0, 1);
        }

        @Override // org.jsoup.select.AbstractC3249c.o
        public String toString() {
            return ":last-of-type";
        }
    }

    /* renamed from: org.jsoup.select.c$z */
    public static final class z extends o {
        public z(int i6, int i7) {
            super(i6, i7);
        }

        @Override // org.jsoup.select.AbstractC3249c.o
        /* renamed from: b */
        protected int mo16479b(Element element, Element element2) {
            return element2.m16105v0() + 1;
        }

        @Override // org.jsoup.select.AbstractC3249c.o
        /* renamed from: c */
        protected String mo16480c() {
            return "nth-child";
        }
    }

    protected AbstractC3249c() {
    }

    /* renamed from: a */
    public abstract boolean mo16477a(Element element, Element element2);
}
