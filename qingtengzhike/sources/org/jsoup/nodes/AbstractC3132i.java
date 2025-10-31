package org.jsoup.nodes;

import java.util.Collections;
import java.util.List;
import org.jsoup.helper.C3121a;

/* renamed from: org.jsoup.nodes.i */
/* loaded from: classes.dex */
abstract class AbstractC3132i extends AbstractC3133j {

    /* renamed from: h */
    private static final List<AbstractC3133j> f13874h = Collections.emptyList();

    /* renamed from: g */
    Object f13875g;

    AbstractC3132i() {
    }

    /* renamed from: c0 */
    private void m16175c0() {
        if (mo16107x()) {
            return;
        }
        Object obj = this.f13875g;
        C3125b c3125b = new C3125b();
        this.f13875g = c3125b;
        if (obj != null) {
            c3125b.m16155x(mo16012B(), (String) obj);
        }
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: a */
    public String mo16161a(String str) {
        m16175c0();
        return super.mo16161a(str);
    }

    /* renamed from: a0 */
    String m16176a0() {
        return mo16164g(mo16012B());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public AbstractC3132i mo16098r(AbstractC3133j abstractC3133j) {
        AbstractC3132i abstractC3132i = (AbstractC3132i) super.mo16098r(abstractC3133j);
        if (mo16107x()) {
            abstractC3132i.f13875g = ((C3125b) this.f13875g).clone();
        }
        return abstractC3132i;
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: g */
    public String mo16164g(String str) {
        C3121a.m16009i(str);
        return !mo16107x() ? str.equals(mo16012B()) ? (String) this.f13875g : "" : super.mo16164g(str);
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: h */
    public AbstractC3133j mo16171h(String str, String str2) {
        if (mo16107x() || !str.equals(mo16012B())) {
            m16175c0();
            super.mo16171h(str, str2);
        } else {
            this.f13875g = str2;
        }
        return this;
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: i */
    public final C3125b mo16084i() {
        m16175c0();
        return (C3125b) this.f13875g;
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: j */
    public String mo16086j() {
        return m16206y() ? mo16058I().mo16086j() : "";
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: n */
    public int mo16094n() {
        return 0;
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: s */
    protected void mo16100s(String str) {
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: t */
    public AbstractC3133j mo16101t() {
        return this;
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: u */
    protected List<AbstractC3133j> mo16103u() {
        return f13874h;
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: w */
    public boolean mo16165w(String str) {
        m16175c0();
        return super.mo16165w(str);
    }

    @Override // org.jsoup.nodes.AbstractC3133j
    /* renamed from: x */
    protected final boolean mo16107x() {
        return this.f13875g instanceof C3125b;
    }
}
