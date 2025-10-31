package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.UncheckedIOException;
import org.jsoup.nodes.Document;

/* renamed from: org.jsoup.nodes.c */
/* loaded from: classes.dex */
public class C3126c extends C3136m {
    public C3126c(String str) {
        super(str);
    }

    @Override // org.jsoup.nodes.C3136m, org.jsoup.nodes.AbstractC3133j
    /* renamed from: B */
    public String mo16012B() {
        return "#cdata";
    }

    @Override // org.jsoup.nodes.C3136m, org.jsoup.nodes.AbstractC3133j
    /* renamed from: F */
    void mo16054F(Appendable appendable, int i6, Document.OutputSettings outputSettings) {
        appendable.append("<![CDATA[").append(m16211e0());
    }

    @Override // org.jsoup.nodes.C3136m, org.jsoup.nodes.AbstractC3133j
    /* renamed from: G */
    void mo16056G(Appendable appendable, int i6, Document.OutputSettings outputSettings) {
        try {
            appendable.append("]]>");
        } catch (IOException e6) {
            throw new UncheckedIOException(e6);
        }
    }

    @Override // org.jsoup.nodes.C3136m, org.jsoup.nodes.AbstractC3133j
    /* renamed from: h0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C3126c mo16021s0() {
        return (C3126c) super.mo16021s0();
    }
}
