package org.jsoup.parser;

import java.util.Arrays;
import org.jsoup.helper.C3121a;
import org.jsoup.nodes.Entities;
import org.jsoup.parser.Token;

/* renamed from: org.jsoup.parser.h */
/* loaded from: classes.dex */
final class C3245h {

    /* renamed from: r */
    private static final char[] f14000r;

    /* renamed from: s */
    static final int[] f14001s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};

    /* renamed from: a */
    private final C3238a f14002a;

    /* renamed from: b */
    private final ParseErrorList f14003b;

    /* renamed from: d */
    private Token f14005d;

    /* renamed from: i */
    Token.AbstractC3170i f14010i;

    /* renamed from: o */
    private String f14016o;

    /* renamed from: c */
    private TokeniserState f14004c = TokeniserState.Data;

    /* renamed from: e */
    private boolean f14006e = false;

    /* renamed from: f */
    private String f14007f = null;

    /* renamed from: g */
    private StringBuilder f14008g = new StringBuilder(1024);

    /* renamed from: h */
    StringBuilder f14009h = new StringBuilder(1024);

    /* renamed from: j */
    Token.C3169h f14011j = new Token.C3169h();

    /* renamed from: k */
    Token.C3168g f14012k = new Token.C3168g();

    /* renamed from: l */
    Token.C3164c f14013l = new Token.C3164c();

    /* renamed from: m */
    Token.C3166e f14014m = new Token.C3166e();

    /* renamed from: n */
    Token.C3165d f14015n = new Token.C3165d();

    /* renamed from: p */
    private final int[] f14017p = new int[1];

    /* renamed from: q */
    private final int[] f14018q = new int[2];

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        f14000r = cArr;
        Arrays.sort(cArr);
    }

    C3245h(C3238a c3238a, ParseErrorList parseErrorList) {
        this.f14002a = c3238a;
        this.f14003b = parseErrorList;
    }

    /* renamed from: c */
    private void m16432c(String str) {
        if (this.f14003b.canAddError()) {
            this.f14003b.add(new C3240c(this.f14002a.m16286H(), "Invalid character reference: %s", str));
        }
    }

    /* renamed from: a */
    void m16433a(TokeniserState tokeniserState) {
        this.f14002a.m16290a();
        this.f14004c = tokeniserState;
    }

    /* renamed from: b */
    String m16434b() {
        return this.f14016o;
    }

    /* renamed from: d */
    int[] m16435d(Character ch, boolean z5) {
        int i6;
        if (this.f14002a.m16307t()) {
            return null;
        }
        if ((ch != null && ch.charValue() == this.f14002a.m16306s()) || this.f14002a.m16280B(f14000r)) {
            return null;
        }
        int[] iArr = this.f14017p;
        this.f14002a.m16308v();
        if (this.f14002a.m16309w("#")) {
            boolean m16310x = this.f14002a.m16310x("X");
            C3238a c3238a = this.f14002a;
            String m16295h = m16310x ? c3238a.m16295h() : c3238a.m16294g();
            if (m16295h.length() != 0) {
                this.f14002a.m16289L();
                if (!this.f14002a.m16309w(";")) {
                    m16432c("missing semicolon");
                }
                try {
                    i6 = Integer.valueOf(m16295h, m16310x ? 16 : 10).intValue();
                } catch (NumberFormatException unused) {
                    i6 = -1;
                }
                if (i6 == -1 || ((i6 >= 55296 && i6 <= 57343) || i6 > 1114111)) {
                    m16432c("character outside of valid range");
                    iArr[0] = 65533;
                    return iArr;
                }
                if (i6 >= 128) {
                    int[] iArr2 = f14001s;
                    if (i6 < iArr2.length + 128) {
                        m16432c("character is not a valid unicode code point");
                        i6 = iArr2[i6 - 128];
                    }
                }
                iArr[0] = i6;
                return iArr;
            }
            m16432c("numeric reference with no numerals");
        } else {
            String m16297j = this.f14002a.m16297j();
            boolean m16311y = this.f14002a.m16311y(';');
            if (!(Entities.m16118f(m16297j) || (Entities.m16119g(m16297j) && m16311y))) {
                this.f14002a.m16287J();
                if (m16311y) {
                    m16432c("invalid named reference");
                }
                return null;
            }
            if (!z5 || (!this.f14002a.m16283E() && !this.f14002a.m16281C() && !this.f14002a.m16279A('=', '-', '_'))) {
                this.f14002a.m16289L();
                if (!this.f14002a.m16309w(";")) {
                    m16432c("missing semicolon");
                }
                int m16116d = Entities.m16116d(m16297j, this.f14018q);
                if (m16116d == 1) {
                    iArr[0] = this.f14018q[0];
                    return iArr;
                }
                if (m16116d == 2) {
                    return this.f14018q;
                }
                C3121a.m16001a("Unexpected characters returned for " + m16297j);
                return this.f14018q;
            }
        }
        this.f14002a.m16287J();
        return null;
    }

    /* renamed from: e */
    void m16436e() {
        this.f14015n.mo16238m();
        this.f14015n.f13926d = true;
    }

    /* renamed from: f */
    void m16437f() {
        this.f14015n.mo16238m();
    }

    /* renamed from: g */
    void m16438g() {
        this.f14014m.mo16238m();
    }

    /* renamed from: h */
    Token.AbstractC3170i m16439h(boolean z5) {
        Token.AbstractC3170i mo16238m = z5 ? this.f14011j.mo16238m() : this.f14012k.mo16238m();
        this.f14010i = mo16238m;
        return mo16238m;
    }

    /* renamed from: i */
    void m16440i() {
        Token.m16225n(this.f14009h);
    }

    /* renamed from: j */
    void m16441j(char c6) {
        m16442k(String.valueOf(c6));
    }

    /* renamed from: k */
    void m16442k(String str) {
        if (this.f14007f == null) {
            this.f14007f = str;
            return;
        }
        if (this.f14008g.length() == 0) {
            this.f14008g.append(this.f14007f);
        }
        this.f14008g.append(str);
    }

    /* renamed from: l */
    void m16443l(Token token) {
        C3121a.m16002b(this.f14006e);
        this.f14005d = token;
        this.f14006e = true;
        Token.TokenType tokenType = token.f13921a;
        if (tokenType == Token.TokenType.StartTag) {
            this.f14016o = ((Token.C3169h) token).f13932b;
        } else {
            if (tokenType != Token.TokenType.EndTag || ((Token.C3168g) token).f13940j == null) {
                return;
            }
            m16449r("Attributes incorrectly present on end tag");
        }
    }

    /* renamed from: m */
    void m16444m(int[] iArr) {
        m16442k(new String(iArr, 0, iArr.length));
    }

    /* renamed from: n */
    void m16445n() {
        m16443l(this.f14015n);
    }

    /* renamed from: o */
    void m16446o() {
        m16443l(this.f14014m);
    }

    /* renamed from: p */
    void m16447p() {
        this.f14010i.m16266x();
        m16443l(this.f14010i);
    }

    /* renamed from: q */
    void m16448q(TokeniserState tokeniserState) {
        if (this.f14003b.canAddError()) {
            this.f14003b.add(new C3240c(this.f14002a.m16286H(), "Unexpectedly reached end of file (EOF) in input state [%s]", tokeniserState));
        }
    }

    /* renamed from: r */
    void m16449r(String str) {
        if (this.f14003b.canAddError()) {
            this.f14003b.add(new C3240c(this.f14002a.m16286H(), str));
        }
    }

    /* renamed from: s */
    void m16450s(TokeniserState tokeniserState) {
        if (this.f14003b.canAddError()) {
            this.f14003b.add(new C3240c(this.f14002a.m16286H(), "Unexpected character '%s' in input state [%s]", Character.valueOf(this.f14002a.m16306s()), tokeniserState));
        }
    }

    /* renamed from: t */
    boolean m16451t() {
        return this.f14016o != null && this.f14010i.m16254A().equalsIgnoreCase(this.f14016o);
    }

    /* renamed from: u */
    Token m16452u() {
        while (!this.f14006e) {
            this.f14004c.read(this, this.f14002a);
        }
        StringBuilder sb = this.f14008g;
        if (sb.length() != 0) {
            String sb2 = sb.toString();
            sb.delete(0, sb.length());
            this.f14007f = null;
            return this.f14013l.m16240p(sb2);
        }
        String str = this.f14007f;
        if (str == null) {
            this.f14006e = false;
            return this.f14005d;
        }
        Token.C3164c m16240p = this.f14013l.m16240p(str);
        this.f14007f = null;
        return m16240p;
    }

    /* renamed from: v */
    void m16453v(TokeniserState tokeniserState) {
        this.f14004c = tokeniserState;
    }
}
