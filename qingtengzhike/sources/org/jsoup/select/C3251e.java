package org.jsoup.select;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.helper.C3121a;
import org.jsoup.parser.C3244g;
import org.jsoup.select.AbstractC3248b;
import org.jsoup.select.AbstractC3249c;
import org.jsoup.select.AbstractC3252f;
import org.jsoup.select.Selector;
import p105o5.C3067a;
import p105o5.C3068b;

/* renamed from: org.jsoup.select.e */
/* loaded from: classes.dex */
public class C3251e {

    /* renamed from: d */
    private static final String[] f14056d = {",", ">", "+", "~", " "};

    /* renamed from: e */
    private static final String[] f14057e = {"=", "!=", "^=", "$=", "*=", "~="};

    /* renamed from: f */
    private static final Pattern f14058f = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);

    /* renamed from: g */
    private static final Pattern f14059g = Pattern.compile("([+-])?(\\d+)");

    /* renamed from: a */
    private C3244g f14060a;

    /* renamed from: b */
    private String f14061b;

    /* renamed from: c */
    private List<AbstractC3249c> f14062c = new ArrayList();

    private C3251e(String str) {
        C3121a.m16007g(str);
        String trim = str.trim();
        this.f14061b = trim;
        this.f14060a = new C3244g(trim);
    }

    /* renamed from: a */
    private void m16485a() {
        this.f14062c.add(new AbstractC3249c.a());
    }

    /* renamed from: b */
    private void m16486b() {
        List<AbstractC3249c> list;
        AbstractC3249c hVar;
        List<AbstractC3249c> list2;
        AbstractC3249c bVar;
        C3244g c3244g = new C3244g(this.f14060a.m16415a('[', ']'));
        String m16422h = c3244g.m16422h(f14057e);
        C3121a.m16007g(m16422h);
        c3244g.m16423i();
        if (c3244g.m16424j()) {
            if (m16422h.startsWith("^")) {
                list2 = this.f14062c;
                bVar = new AbstractC3249c.d(m16422h.substring(1));
            } else {
                list2 = this.f14062c;
                bVar = new AbstractC3249c.b(m16422h);
            }
            list2.add(bVar);
            return;
        }
        if (c3244g.m16425k("=")) {
            list = this.f14062c;
            hVar = new AbstractC3249c.e(m16422h, c3244g.m16431q());
        } else if (c3244g.m16425k("!=")) {
            list = this.f14062c;
            hVar = new AbstractC3249c.i(m16422h, c3244g.m16431q());
        } else if (c3244g.m16425k("^=")) {
            list = this.f14062c;
            hVar = new AbstractC3249c.j(m16422h, c3244g.m16431q());
        } else if (c3244g.m16425k("$=")) {
            list = this.f14062c;
            hVar = new AbstractC3249c.g(m16422h, c3244g.m16431q());
        } else if (c3244g.m16425k("*=")) {
            list = this.f14062c;
            hVar = new AbstractC3249c.f(m16422h, c3244g.m16431q());
        } else {
            if (!c3244g.m16425k("~=")) {
                throw new Selector.SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", this.f14061b, c3244g.m16431q());
            }
            list = this.f14062c;
            hVar = new AbstractC3249c.h(m16422h, Pattern.compile(c3244g.m16431q()));
        }
        list.add(hVar);
    }

    /* renamed from: c */
    private void m16487c() {
        String m16419e = this.f14060a.m16419e();
        C3121a.m16007g(m16419e);
        this.f14062c.add(new AbstractC3249c.k(m16419e.trim()));
    }

    /* renamed from: d */
    private void m16488d() {
        String m16419e = this.f14060a.m16419e();
        C3121a.m16007g(m16419e);
        this.f14062c.add(new AbstractC3249c.p(m16419e));
    }

    /* renamed from: e */
    private void m16489e() {
        String m15323b = C3067a.m15323b(this.f14060a.m16420f());
        C3121a.m16007g(m15323b);
        if (m15323b.startsWith("*|")) {
            this.f14062c.add(new AbstractC3248b.b(new AbstractC3249c.j0(m15323b), new AbstractC3249c.k0(m15323b.replace("*|", ":"))));
            return;
        }
        if (m15323b.contains("|")) {
            m15323b = m15323b.replace("|", ":");
        }
        this.f14062c.add(new AbstractC3249c.j0(m15323b));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m16490f(char r11) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.select.C3251e.m16490f(char):void");
    }

    /* renamed from: g */
    private int m16491g() {
        String trim = this.f14060a.m16416b(")").trim();
        C3121a.m16004d(C3068b.m15332h(trim), "Index must be numeric");
        return Integer.parseInt(trim);
    }

    /* renamed from: h */
    private String m16492h() {
        String str;
        StringBuilder m15326b = C3068b.m15326b();
        while (!this.f14060a.m16424j()) {
            if (this.f14060a.m16426l("(")) {
                m15326b.append("(");
                m15326b.append(this.f14060a.m16415a('(', ')'));
                str = ")";
            } else if (this.f14060a.m16426l("[")) {
                m15326b.append("[");
                m15326b.append(this.f14060a.m16415a('[', ']'));
                str = "]";
            } else {
                if (this.f14060a.m16428n(f14056d)) {
                    break;
                }
                m15326b.append(this.f14060a.m16417c());
            }
            m15326b.append(str);
        }
        return C3068b.m15337m(m15326b);
    }

    /* renamed from: i */
    private void m16493i(boolean z5) {
        List<AbstractC3249c> list;
        AbstractC3249c nVar;
        this.f14060a.m16418d(z5 ? ":containsOwn" : ":contains");
        String m16414s = C3244g.m16414s(this.f14060a.m16415a('(', ')'));
        C3121a.m16008h(m16414s, ":contains(text) query must not be empty");
        if (z5) {
            list = this.f14062c;
            nVar = new AbstractC3249c.m(m16414s);
        } else {
            list = this.f14062c;
            nVar = new AbstractC3249c.n(m16414s);
        }
        list.add(nVar);
    }

    /* renamed from: j */
    private void m16494j() {
        this.f14060a.m16418d(":containsData");
        String m16414s = C3244g.m16414s(this.f14060a.m16415a('(', ')'));
        C3121a.m16008h(m16414s, ":containsData(text) query must not be empty");
        this.f14062c.add(new AbstractC3249c.l(m16414s));
    }

    /* renamed from: k */
    private void m16495k(boolean z5, boolean z6) {
        List<AbstractC3249c> list;
        AbstractC3249c zVar;
        String m15323b = C3067a.m15323b(this.f14060a.m16416b(")"));
        Matcher matcher = f14058f.matcher(m15323b);
        Matcher matcher2 = f14059g.matcher(m15323b);
        int i6 = 2;
        int i7 = 1;
        if (!"odd".equals(m15323b)) {
            if ("even".equals(m15323b)) {
                i7 = 0;
            } else if (matcher.matches()) {
                int parseInt = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                i7 = matcher.group(4) != null ? Integer.parseInt(matcher.group(4).replaceFirst("^\\+", "")) : 0;
                i6 = parseInt;
            } else {
                if (!matcher2.matches()) {
                    throw new Selector.SelectorParseException("Could not parse nth-index '%s': unexpected format", m15323b);
                }
                i7 = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                i6 = 0;
            }
        }
        if (z6) {
            if (z5) {
                list = this.f14062c;
                zVar = new AbstractC3249c.b0(i6, i7);
            } else {
                list = this.f14062c;
                zVar = new AbstractC3249c.c0(i6, i7);
            }
        } else if (z5) {
            list = this.f14062c;
            zVar = new AbstractC3249c.a0(i6, i7);
        } else {
            list = this.f14062c;
            zVar = new AbstractC3249c.z(i6, i7);
        }
        list.add(zVar);
    }

    /* renamed from: l */
    private void m16496l() {
        List<AbstractC3249c> list;
        AbstractC3249c g0Var;
        if (this.f14060a.m16425k("#")) {
            m16488d();
            return;
        }
        if (this.f14060a.m16425k(".")) {
            m16487c();
            return;
        }
        if (this.f14060a.m16430p() || this.f14060a.m16426l("*|")) {
            m16489e();
            return;
        }
        if (this.f14060a.m16426l("[")) {
            m16486b();
            return;
        }
        if (this.f14060a.m16425k("*")) {
            m16485a();
            return;
        }
        if (this.f14060a.m16425k(":lt(")) {
            m16500p();
            return;
        }
        if (this.f14060a.m16425k(":gt(")) {
            m16499o();
            return;
        }
        if (this.f14060a.m16425k(":eq(")) {
            m16498n();
            return;
        }
        if (this.f14060a.m16426l(":has(")) {
            m16497m();
            return;
        }
        if (this.f14060a.m16426l(":contains(")) {
            m16493i(false);
            return;
        }
        if (this.f14060a.m16426l(":containsOwn(")) {
            m16493i(true);
            return;
        }
        if (this.f14060a.m16426l(":containsData(")) {
            m16494j();
            return;
        }
        if (this.f14060a.m16426l(":matches(")) {
            m16501q(false);
            return;
        }
        if (this.f14060a.m16426l(":matchesOwn(")) {
            m16501q(true);
            return;
        }
        if (this.f14060a.m16426l(":not(")) {
            m16502r();
            return;
        }
        if (this.f14060a.m16425k(":nth-child(")) {
            m16495k(false, false);
            return;
        }
        if (this.f14060a.m16425k(":nth-last-child(")) {
            m16495k(true, false);
            return;
        }
        if (this.f14060a.m16425k(":nth-of-type(")) {
            m16495k(false, true);
            return;
        }
        if (this.f14060a.m16425k(":nth-last-of-type(")) {
            m16495k(true, true);
            return;
        }
        if (this.f14060a.m16425k(":first-child")) {
            list = this.f14062c;
            g0Var = new AbstractC3249c.v();
        } else if (this.f14060a.m16425k(":last-child")) {
            list = this.f14062c;
            g0Var = new AbstractC3249c.x();
        } else if (this.f14060a.m16425k(":first-of-type")) {
            list = this.f14062c;
            g0Var = new AbstractC3249c.w();
        } else if (this.f14060a.m16425k(":last-of-type")) {
            list = this.f14062c;
            g0Var = new AbstractC3249c.y();
        } else if (this.f14060a.m16425k(":only-child")) {
            list = this.f14062c;
            g0Var = new AbstractC3249c.d0();
        } else if (this.f14060a.m16425k(":only-of-type")) {
            list = this.f14062c;
            g0Var = new AbstractC3249c.e0();
        } else if (this.f14060a.m16425k(":empty")) {
            list = this.f14062c;
            g0Var = new AbstractC3249c.u();
        } else if (this.f14060a.m16425k(":root")) {
            list = this.f14062c;
            g0Var = new AbstractC3249c.f0();
        } else {
            if (!this.f14060a.m16425k(":matchText")) {
                throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.f14061b, this.f14060a.m16431q());
            }
            list = this.f14062c;
            g0Var = new AbstractC3249c.g0();
        }
        list.add(g0Var);
    }

    /* renamed from: m */
    private void m16497m() {
        this.f14060a.m16418d(":has");
        String m16415a = this.f14060a.m16415a('(', ')');
        C3121a.m16008h(m16415a, ":has(el) subselect must not be empty");
        this.f14062c.add(new AbstractC3252f.a(m16503t(m16415a)));
    }

    /* renamed from: n */
    private void m16498n() {
        this.f14062c.add(new AbstractC3249c.q(m16491g()));
    }

    /* renamed from: o */
    private void m16499o() {
        this.f14062c.add(new AbstractC3249c.s(m16491g()));
    }

    /* renamed from: p */
    private void m16500p() {
        this.f14062c.add(new AbstractC3249c.t(m16491g()));
    }

    /* renamed from: q */
    private void m16501q(boolean z5) {
        List<AbstractC3249c> list;
        AbstractC3249c h0Var;
        this.f14060a.m16418d(z5 ? ":matchesOwn" : ":matches");
        String m16415a = this.f14060a.m16415a('(', ')');
        C3121a.m16008h(m16415a, ":matches(regex) query must not be empty");
        if (z5) {
            list = this.f14062c;
            h0Var = new AbstractC3249c.i0(Pattern.compile(m16415a));
        } else {
            list = this.f14062c;
            h0Var = new AbstractC3249c.h0(Pattern.compile(m16415a));
        }
        list.add(h0Var);
    }

    /* renamed from: r */
    private void m16502r() {
        this.f14060a.m16418d(":not");
        String m16415a = this.f14060a.m16415a('(', ')');
        C3121a.m16008h(m16415a, ":not(selector) subselect must not be empty");
        this.f14062c.add(new AbstractC3252f.d(m16503t(m16415a)));
    }

    /* renamed from: t */
    public static AbstractC3249c m16503t(String str) {
        try {
            return new C3251e(str).m16504s();
        } catch (IllegalArgumentException e6) {
            throw new Selector.SelectorParseException(e6.getMessage(), new Object[0]);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0026, code lost:
    
        m16496l();
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0041 -> B:5:0x001f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x003c -> B:4:0x0019). Please report as a decompilation issue!!! */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    org.jsoup.select.AbstractC3249c m16504s() {
        /*
            r3 = this;
            org.jsoup.parser.g r0 = r3.f14060a
            r0.m16423i()
            org.jsoup.parser.g r0 = r3.f14060a
            java.lang.String[] r1 = org.jsoup.select.C3251e.f14056d
            boolean r0 = r0.m16428n(r1)
            if (r0 == 0) goto L23
            java.util.List<org.jsoup.select.c> r0 = r3.f14062c
            org.jsoup.select.f$g r1 = new org.jsoup.select.f$g
            r1.<init>()
            r0.add(r1)
        L19:
            org.jsoup.parser.g r0 = r3.f14060a
            char r0 = r0.m16417c()
        L1f:
            r3.m16490f(r0)
            goto L26
        L23:
            r3.m16496l()
        L26:
            org.jsoup.parser.g r0 = r3.f14060a
            boolean r0 = r0.m16424j()
            if (r0 != 0) goto L44
            org.jsoup.parser.g r0 = r3.f14060a
            boolean r0 = r0.m16423i()
            org.jsoup.parser.g r1 = r3.f14060a
            java.lang.String[] r2 = org.jsoup.select.C3251e.f14056d
            boolean r1 = r1.m16428n(r2)
            if (r1 == 0) goto L3f
            goto L19
        L3f:
            if (r0 == 0) goto L23
            r0 = 32
            goto L1f
        L44:
            java.util.List<org.jsoup.select.c> r0 = r3.f14062c
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L57
            java.util.List<org.jsoup.select.c> r0 = r3.f14062c
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            org.jsoup.select.c r0 = (org.jsoup.select.AbstractC3249c) r0
            return r0
        L57:
            org.jsoup.select.b$a r0 = new org.jsoup.select.b$a
            java.util.List<org.jsoup.select.c> r1 = r3.f14062c
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.select.C3251e.m16504s():org.jsoup.select.c");
    }
}
