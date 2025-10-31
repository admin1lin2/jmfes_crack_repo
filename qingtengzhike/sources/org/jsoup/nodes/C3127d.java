package org.jsoup.nodes;

import org.jsoup.nodes.Document;

/* renamed from: org.jsoup.nodes.d */
/* loaded from: classes.dex */
public class C3127d extends AbstractC3132i {
    public C3127d(String str) {
        this.f13875g = str;
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: B */
    public String mo16012B() {
        return "#comment";
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if (r5.m16031h() != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (((org.jsoup.nodes.Element) r0).m16075c1().m16402b() != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        m16207z(r3, r4, r5);
     */
    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void mo16054F(java.lang.Appendable r3, int r4, org.jsoup.nodes.Document.OutputSettings r5) {
        /*
            r2 = this;
            boolean r0 = r5.m16034k()
            if (r0 == 0) goto L27
            int r0 = r2.m16194W()
            if (r0 != 0) goto L1e
            org.jsoup.nodes.j r0 = r2.f13876c
            boolean r1 = r0 instanceof org.jsoup.nodes.Element
            if (r1 == 0) goto L1e
            org.jsoup.nodes.Element r0 = (org.jsoup.nodes.Element) r0
            org.jsoup.parser.f r0 = r0.m16075c1()
            boolean r0 = r0.m16402b()
            if (r0 != 0) goto L24
        L1e:
            boolean r0 = r5.m16031h()
            if (r0 == 0) goto L27
        L24:
            r2.m16207z(r3, r4, r5)
        L27:
            java.lang.String r4 = "<!--"
            java.lang.Appendable r3 = r3.append(r4)
            java.lang.String r4 = r2.m16163e0()
            java.lang.Appendable r3 = r3.append(r4)
            java.lang.String r4 = "-->"
            r3.append(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.nodes.C3127d.mo16054F(java.lang.Appendable, int, org.jsoup.nodes.Document$OutputSettings):void");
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
    /* renamed from: d0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C3127d mo16021s0() {
        return (C3127d) super.mo16021s0();
    }

    /* renamed from: e0 */
    public String m16163e0() {
        return m16176a0();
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
