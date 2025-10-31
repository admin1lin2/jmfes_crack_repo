package org.jsoup.parser;

import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.helper.C3121a;
import org.jsoup.nodes.AbstractC3133j;
import org.jsoup.nodes.C3125b;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Token;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.jsoup.parser.i */
/* loaded from: classes.dex */
public abstract class AbstractC3246i {

    /* renamed from: a */
    protected C3242e f14019a;

    /* renamed from: b */
    C3238a f14020b;

    /* renamed from: c */
    C3245h f14021c;

    /* renamed from: d */
    protected Document f14022d;

    /* renamed from: e */
    protected ArrayList<Element> f14023e;

    /* renamed from: f */
    protected String f14024f;

    /* renamed from: g */
    protected Token f14025g;

    /* renamed from: h */
    protected C3241d f14026h;

    /* renamed from: i */
    private Token.C3169h f14027i = new Token.C3169h();

    /* renamed from: j */
    private Token.C3168g f14028j = new Token.C3168g();

    AbstractC3246i() {
    }

    /* renamed from: a */
    protected Element m16454a() {
        int size = this.f14023e.size();
        if (size > 0) {
            return this.f14023e.get(size - 1);
        }
        return null;
    }

    /* renamed from: b */
    abstract C3241d mo16347b();

    /* renamed from: c */
    protected void m16455c(String str) {
        ParseErrorList m16395a = this.f14019a.m16395a();
        if (m16395a.canAddError()) {
            m16395a.add(new C3240c(this.f14020b.m16286H(), str));
        }
    }

    /* renamed from: d */
    protected void mo16349d(Reader reader, String str, C3242e c3242e) {
        C3121a.m16010j(reader, "String input must not be null");
        C3121a.m16010j(str, "BaseURI must not be null");
        Document document = new Document(str);
        this.f14022d = document;
        document.m16020r1(c3242e);
        this.f14019a = c3242e;
        this.f14026h = c3242e.m16397d();
        this.f14020b = new C3238a(reader);
        this.f14025g = null;
        this.f14021c = new C3245h(this.f14020b, c3242e.m16395a());
        this.f14023e = new ArrayList<>(32);
        this.f14024f = str;
    }

    /* renamed from: e */
    Document m16456e(Reader reader, String str, C3242e c3242e) {
        mo16349d(reader, str, c3242e);
        m16459k();
        this.f14020b.m16291d();
        this.f14020b = null;
        this.f14021c = null;
        this.f14023e = null;
        return this.f14022d;
    }

    /* renamed from: f */
    abstract List<AbstractC3133j> mo16352f(String str, Element element, String str2, C3242e c3242e);

    /* renamed from: g */
    protected abstract boolean mo16354g(Token token);

    /* renamed from: h */
    protected boolean m16457h(String str) {
        Token token = this.f14025g;
        Token.C3168g c3168g = this.f14028j;
        return mo16354g((token == c3168g ? new Token.C3168g() : c3168g.mo16238m()).m16255B(str));
    }

    /* renamed from: i */
    protected boolean m16458i(String str) {
        Token.C3169h c3169h = this.f14027i;
        return mo16354g((this.f14025g == c3169h ? new Token.C3169h() : c3169h.mo16238m()).m16255B(str));
    }

    /* renamed from: j */
    public boolean mo16358j(String str, C3125b c3125b) {
        Token.C3169h c3169h = this.f14027i;
        if (this.f14025g == c3169h) {
            return mo16354g(new Token.C3169h().m16252G(str, c3125b));
        }
        c3169h.mo16238m();
        c3169h.m16252G(str, c3125b);
        return mo16354g(c3169h);
    }

    /* renamed from: k */
    protected void m16459k() {
        Token m16452u;
        C3245h c3245h = this.f14021c;
        Token.TokenType tokenType = Token.TokenType.EOF;
        do {
            m16452u = c3245h.m16452u();
            mo16354g(m16452u);
            m16452u.mo16238m();
        } while (m16452u.f13921a != tokenType);
    }
}
