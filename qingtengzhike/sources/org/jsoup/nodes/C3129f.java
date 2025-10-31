package org.jsoup.nodes;

import org.jsoup.helper.C3121a;
import org.jsoup.nodes.Document;
import p105o5.C3068b;

/* renamed from: org.jsoup.nodes.f */
/* loaded from: classes.dex */
public class C3129f extends AbstractC3132i {
    public C3129f(String str, String str2, String str3) {
        C3121a.m16009i(str);
        C3121a.m16009i(str2);
        C3121a.m16009i(str3);
        mo16171h("name", str);
        mo16171h("publicId", str2);
        mo16171h("systemId", str3);
        m16169f0();
    }

    /* renamed from: d0 */
    private boolean m16168d0(String str) {
        return !C3068b.m15330f(mo16164g(str));
    }

    /* renamed from: f0 */
    private void m16169f0() {
        String str;
        if (m16168d0("publicId")) {
            str = "PUBLIC";
        } else if (!m16168d0("systemId")) {
            return;
        } else {
            str = "SYSTEM";
        }
        mo16171h("pubSysKey", str);
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: B */
    public String mo16012B() {
        return "#doctype";
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: F */
    void mo16054F(Appendable appendable, int i6, Document.OutputSettings outputSettings) {
        appendable.append((outputSettings.m16035l() != Document.OutputSettings.Syntax.html || m16168d0("publicId") || m16168d0("systemId")) ? "<!DOCTYPE" : "<!doctype");
        if (m16168d0("name")) {
            appendable.append(" ").append(mo16164g("name"));
        }
        if (m16168d0("pubSysKey")) {
            appendable.append(" ").append(mo16164g("pubSysKey"));
        }
        if (m16168d0("publicId")) {
            appendable.append(" \"").append(mo16164g("publicId")).append('\"');
        }
        if (m16168d0("systemId")) {
            appendable.append(" \"").append(mo16164g("systemId")).append('\"');
        }
        appendable.append('>');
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

    /* renamed from: e0 */
    public void m16170e0(String str) {
        if (str != null) {
            mo16171h("pubSysKey", str);
        }
    }

    @Override // org.jsoup.nodes.AbstractC3132i, org.jsoup.nodes.AbstractC3133j
    /* renamed from: g */
    public /* bridge */ /* synthetic */ String mo16164g(String str) {
        return super.mo16164g(str);
    }

    @Override // org.jsoup.nodes.AbstractC3132i, org.jsoup.nodes.AbstractC3133j
    /* renamed from: h */
    public /* bridge */ /* synthetic */ AbstractC3133j mo16171h(String str, String str2) {
        return super.mo16171h(str, str2);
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

    @Override // org.jsoup.nodes.AbstractC3132i, org.jsoup.nodes.AbstractC3133j
    /* renamed from: w */
    public /* bridge */ /* synthetic */ boolean mo16165w(String str) {
        return super.mo16165w(str);
    }
}
