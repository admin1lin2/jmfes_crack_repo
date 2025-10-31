package org.jsoup.nodes;

import org.jsoup.nodes.Document;
import p105o5.C3068b;

/* renamed from: org.jsoup.nodes.m */
/* loaded from: classes.dex */
public class C3136m extends AbstractC3132i {
    public C3136m(String str) {
        this.f13875g = str;
    }

    /* renamed from: g0 */
    static boolean m16210g0(StringBuilder sb) {
        return sb.length() != 0 && sb.charAt(sb.length() - 1) == ' ';
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: B */
    public String mo16012B() {
        return "#text";
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (m16212f0() == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        m16207z(r10, r11, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        if (m16212f0() == false) goto L18;
     */
    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void mo16054F(java.lang.Appendable r10, int r11, org.jsoup.nodes.Document.OutputSettings r12) {
        /*
            r9 = this;
            boolean r0 = r12.m16034k()
            if (r0 == 0) goto L3d
            int r1 = r9.m16194W()
            if (r1 != 0) goto L24
            org.jsoup.nodes.j r1 = r9.f13876c
            boolean r2 = r1 instanceof org.jsoup.nodes.Element
            if (r2 == 0) goto L24
            org.jsoup.nodes.Element r1 = (org.jsoup.nodes.Element) r1
            org.jsoup.parser.f r1 = r1.m16075c1()
            boolean r1 = r1.m16402b()
            if (r1 == 0) goto L24
            boolean r1 = r9.m16212f0()
            if (r1 == 0) goto L3a
        L24:
            boolean r1 = r12.m16031h()
            if (r1 == 0) goto L3d
            java.util.List r1 = r9.m16195X()
            int r1 = r1.size()
            if (r1 <= 0) goto L3d
            boolean r1 = r9.m16212f0()
            if (r1 != 0) goto L3d
        L3a:
            r9.m16207z(r10, r11, r12)
        L3d:
            r11 = 1
            r1 = 0
            if (r0 == 0) goto L4b
            org.jsoup.nodes.j r2 = r9.f13876c
            boolean r2 = org.jsoup.nodes.Element.m16040T0(r2)
            if (r2 != 0) goto L4b
            r7 = 1
            goto L4c
        L4b:
            r7 = 0
        L4c:
            if (r0 == 0) goto L56
            org.jsoup.nodes.j r0 = r9.f13876c
            boolean r0 = r0 instanceof org.jsoup.nodes.Document
            if (r0 == 0) goto L56
            r8 = 1
            goto L57
        L56:
            r8 = 0
        L57:
            java.lang.String r4 = r9.m16176a0()
            r6 = 0
            r3 = r10
            r5 = r12
            org.jsoup.nodes.Entities.m16117e(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.nodes.C3136m.mo16054F(java.lang.Appendable, int, org.jsoup.nodes.Document$OutputSettings):void");
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: G */
    void mo16056G(Appendable appendable, int i6, Document.OutputSettings outputSettings) {
    }

    @Override // org.jsoup.nodes.AbstractC3132i, org.jsoup.nodes.AbstractC3133j
    /* renamed from: a */
    public /* bridge */ /* synthetic */ String mo16161a(String str) {
        return super.mo16161a(str);
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public C3136m mo16021s0() {
        return (C3136m) super.mo16021s0();
    }

    /* renamed from: e0 */
    public String m16211e0() {
        return m16176a0();
    }

    /* renamed from: f0 */
    public boolean m16212f0() {
        return C3068b.m15330f(m16176a0());
    }

    @Override // org.jsoup.nodes.AbstractC3132i, org.jsoup.nodes.AbstractC3133j
    /* renamed from: g */
    public /* bridge */ /* synthetic */ String mo16164g(String str) {
        return super.mo16164g(str);
    }

    @Override // org.jsoup.nodes.AbstractC3132i, org.jsoup.nodes.AbstractC3133j
    /* renamed from: j */
    public /* bridge */ /* synthetic */ String mo16086j() {
        return super.mo16086j();
    }

    @Override // org.jsoup.nodes.AbstractC3132i, org.jsoup.nodes.AbstractC3133j
    /* renamed from: n */
    public /* bridge */ /* synthetic */ int mo16094n() {
        return super.mo16094n();
    }

    @Override // org.jsoup.nodes.AbstractC3132i, org.jsoup.nodes.AbstractC3133j
    /* renamed from: t */
    public /* bridge */ /* synthetic */ AbstractC3133j mo16101t() {
        return super.mo16101t();
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    public String toString() {
        return mo16013D();
    }

    @Override // org.jsoup.nodes.AbstractC3132i, org.jsoup.nodes.AbstractC3133j
    /* renamed from: w */
    public /* bridge */ /* synthetic */ boolean mo16165w(String str) {
        return super.mo16165w(str);
    }
}
