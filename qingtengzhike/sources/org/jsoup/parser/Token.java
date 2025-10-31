package org.jsoup.parser;

import org.jsoup.helper.C3121a;
import org.jsoup.nodes.C3125b;
import p105o5.C3067a;

/* loaded from: classes.dex */
abstract class Token {

    /* renamed from: a */
    TokenType f13921a;

    public enum TokenType {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        EOF
    }

    /* renamed from: org.jsoup.parser.Token$b */
    static final class C3163b extends C3164c {
        C3163b(String str) {
            m16240p(str);
        }

        @Override // org.jsoup.parser.Token.C3164c
        public String toString() {
            return "<![CDATA[" + m16241q() + "]]>";
        }
    }

    /* renamed from: org.jsoup.parser.Token$c */
    static class C3164c extends Token {

        /* renamed from: b */
        private String f13923b;

        C3164c() {
            super();
            this.f13921a = TokenType.Character;
        }

        @Override // org.jsoup.parser.Token
        /* renamed from: m */
        Token mo16238m() {
            this.f13923b = null;
            return this;
        }

        /* renamed from: p */
        C3164c m16240p(String str) {
            this.f13923b = str;
            return this;
        }

        /* renamed from: q */
        String m16241q() {
            return this.f13923b;
        }

        public String toString() {
            return m16241q();
        }
    }

    /* renamed from: org.jsoup.parser.Token$d */
    static final class C3165d extends Token {

        /* renamed from: b */
        private final StringBuilder f13924b;

        /* renamed from: c */
        private String f13925c;

        /* renamed from: d */
        boolean f13926d;

        C3165d() {
            super();
            this.f13924b = new StringBuilder();
            this.f13926d = false;
            this.f13921a = TokenType.Comment;
        }

        /* renamed from: r */
        private void m16242r() {
            String str = this.f13925c;
            if (str != null) {
                this.f13924b.append(str);
                this.f13925c = null;
            }
        }

        @Override // org.jsoup.parser.Token
        /* renamed from: m */
        Token mo16238m() {
            Token.m16225n(this.f13924b);
            this.f13925c = null;
            this.f13926d = false;
            return this;
        }

        /* renamed from: p */
        final C3165d m16243p(char c6) {
            m16242r();
            this.f13924b.append(c6);
            return this;
        }

        /* renamed from: q */
        final C3165d m16244q(String str) {
            m16242r();
            if (this.f13924b.length() == 0) {
                this.f13925c = str;
            } else {
                this.f13924b.append(str);
            }
            return this;
        }

        /* renamed from: s */
        String m16245s() {
            String str = this.f13925c;
            return str != null ? str : this.f13924b.toString();
        }

        public String toString() {
            return "<!--" + m16245s() + "-->";
        }
    }

    /* renamed from: org.jsoup.parser.Token$e */
    static final class C3166e extends Token {

        /* renamed from: b */
        final StringBuilder f13927b;

        /* renamed from: c */
        String f13928c;

        /* renamed from: d */
        final StringBuilder f13929d;

        /* renamed from: e */
        final StringBuilder f13930e;

        /* renamed from: f */
        boolean f13931f;

        C3166e() {
            super();
            this.f13927b = new StringBuilder();
            this.f13928c = null;
            this.f13929d = new StringBuilder();
            this.f13930e = new StringBuilder();
            this.f13931f = false;
            this.f13921a = TokenType.Doctype;
        }

        @Override // org.jsoup.parser.Token
        /* renamed from: m */
        Token mo16238m() {
            Token.m16225n(this.f13927b);
            this.f13928c = null;
            Token.m16225n(this.f13929d);
            Token.m16225n(this.f13930e);
            this.f13931f = false;
            return this;
        }

        /* renamed from: p */
        String m16246p() {
            return this.f13927b.toString();
        }

        /* renamed from: q */
        String m16247q() {
            return this.f13928c;
        }

        /* renamed from: r */
        String m16248r() {
            return this.f13929d.toString();
        }

        /* renamed from: s */
        public String m16249s() {
            return this.f13930e.toString();
        }

        /* renamed from: t */
        public boolean m16250t() {
            return this.f13931f;
        }
    }

    /* renamed from: org.jsoup.parser.Token$f */
    static final class C3167f extends Token {
        C3167f() {
            super();
            this.f13921a = TokenType.EOF;
        }

        @Override // org.jsoup.parser.Token
        /* renamed from: m */
        Token mo16238m() {
            return this;
        }
    }

    /* renamed from: org.jsoup.parser.Token$g */
    static final class C3168g extends AbstractC3170i {
        C3168g() {
            this.f13921a = TokenType.EndTag;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("</");
            String str = this.f13932b;
            if (str == null) {
                str = "(unset)";
            }
            sb.append(str);
            sb.append(">");
            return sb.toString();
        }
    }

    /* renamed from: org.jsoup.parser.Token$h */
    static final class C3169h extends AbstractC3170i {
        C3169h() {
            this.f13921a = TokenType.StartTag;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.jsoup.parser.Token.AbstractC3170i, org.jsoup.parser.Token
        /* renamed from: E, reason: merged with bridge method [inline-methods] */
        public AbstractC3170i mo16238m() {
            super.mo16238m();
            this.f13940j = null;
            return this;
        }

        /* renamed from: G */
        C3169h m16252G(String str, C3125b c3125b) {
            this.f13932b = str;
            this.f13940j = c3125b;
            this.f13933c = C3067a.m15322a(str);
            return this;
        }

        public String toString() {
            StringBuilder sb;
            String m16254A;
            C3125b c3125b = this.f13940j;
            if (c3125b == null || c3125b.size() <= 0) {
                sb = new StringBuilder();
                sb.append("<");
                m16254A = m16254A();
            } else {
                sb = new StringBuilder();
                sb.append("<");
                sb.append(m16254A());
                sb.append(" ");
                m16254A = this.f13940j.toString();
            }
            sb.append(m16254A);
            sb.append(">");
            return sb.toString();
        }
    }

    /* renamed from: org.jsoup.parser.Token$i */
    static abstract class AbstractC3170i extends Token {

        /* renamed from: b */
        protected String f13932b;

        /* renamed from: c */
        protected String f13933c;

        /* renamed from: d */
        private String f13934d;

        /* renamed from: e */
        private StringBuilder f13935e;

        /* renamed from: f */
        private String f13936f;

        /* renamed from: g */
        private boolean f13937g;

        /* renamed from: h */
        private boolean f13938h;

        /* renamed from: i */
        boolean f13939i;

        /* renamed from: j */
        C3125b f13940j;

        AbstractC3170i() {
            super();
            this.f13935e = new StringBuilder();
            this.f13937g = false;
            this.f13938h = false;
            this.f13939i = false;
        }

        /* renamed from: w */
        private void m16253w() {
            this.f13938h = true;
            String str = this.f13936f;
            if (str != null) {
                this.f13935e.append(str);
                this.f13936f = null;
            }
        }

        /* renamed from: A */
        final String m16254A() {
            String str = this.f13932b;
            C3121a.m16002b(str == null || str.length() == 0);
            return this.f13932b;
        }

        /* renamed from: B */
        final AbstractC3170i m16255B(String str) {
            this.f13932b = str;
            this.f13933c = C3067a.m15322a(str);
            return this;
        }

        /* renamed from: C */
        final void m16256C() {
            if (this.f13940j == null) {
                this.f13940j = new C3125b();
            }
            String str = this.f13934d;
            if (str != null) {
                String trim = str.trim();
                this.f13934d = trim;
                if (trim.length() > 0) {
                    this.f13940j.m16142d(this.f13934d, this.f13938h ? this.f13935e.length() > 0 ? this.f13935e.toString() : this.f13936f : this.f13937g ? "" : null);
                }
            }
            this.f13934d = null;
            this.f13937g = false;
            this.f13938h = false;
            Token.m16225n(this.f13935e);
            this.f13936f = null;
        }

        /* renamed from: D */
        final String m16257D() {
            return this.f13933c;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.jsoup.parser.Token
        /* renamed from: E */
        public AbstractC3170i mo16238m() {
            this.f13932b = null;
            this.f13933c = null;
            this.f13934d = null;
            Token.m16225n(this.f13935e);
            this.f13936f = null;
            this.f13937g = false;
            this.f13938h = false;
            this.f13939i = false;
            this.f13940j = null;
            return this;
        }

        /* renamed from: F */
        final void m16258F() {
            this.f13937g = true;
        }

        /* renamed from: p */
        final void m16259p(char c6) {
            m16260q(String.valueOf(c6));
        }

        /* renamed from: q */
        final void m16260q(String str) {
            String str2 = this.f13934d;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.f13934d = str;
        }

        /* renamed from: r */
        final void m16261r(char c6) {
            m16253w();
            this.f13935e.append(c6);
        }

        /* renamed from: s */
        final void m16262s(String str) {
            m16253w();
            if (this.f13935e.length() == 0) {
                this.f13936f = str;
            } else {
                this.f13935e.append(str);
            }
        }

        /* renamed from: t */
        final void m16263t(int[] iArr) {
            m16253w();
            for (int i6 : iArr) {
                this.f13935e.appendCodePoint(i6);
            }
        }

        /* renamed from: u */
        final void m16264u(char c6) {
            m16265v(String.valueOf(c6));
        }

        /* renamed from: v */
        final void m16265v(String str) {
            String str2 = this.f13932b;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.f13932b = str;
            this.f13933c = C3067a.m15322a(str);
        }

        /* renamed from: x */
        final void m16266x() {
            if (this.f13934d != null) {
                m16256C();
            }
        }

        /* renamed from: y */
        final C3125b m16267y() {
            if (this.f13940j == null) {
                this.f13940j = new C3125b();
            }
            return this.f13940j;
        }

        /* renamed from: z */
        final boolean m16268z() {
            return this.f13939i;
        }
    }

    private Token() {
    }

    /* renamed from: n */
    static void m16225n(StringBuilder sb) {
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    /* renamed from: a */
    final C3164c m16226a() {
        return (C3164c) this;
    }

    /* renamed from: b */
    final C3165d m16227b() {
        return (C3165d) this;
    }

    /* renamed from: c */
    final C3166e m16228c() {
        return (C3166e) this;
    }

    /* renamed from: d */
    final C3168g m16229d() {
        return (C3168g) this;
    }

    /* renamed from: e */
    final C3169h m16230e() {
        return (C3169h) this;
    }

    /* renamed from: f */
    final boolean m16231f() {
        return this instanceof C3163b;
    }

    /* renamed from: g */
    final boolean m16232g() {
        return this.f13921a == TokenType.Character;
    }

    /* renamed from: h */
    final boolean m16233h() {
        return this.f13921a == TokenType.Comment;
    }

    /* renamed from: i */
    final boolean m16234i() {
        return this.f13921a == TokenType.Doctype;
    }

    /* renamed from: j */
    final boolean m16235j() {
        return this.f13921a == TokenType.EOF;
    }

    /* renamed from: k */
    final boolean m16236k() {
        return this.f13921a == TokenType.EndTag;
    }

    /* renamed from: l */
    final boolean m16237l() {
        return this.f13921a == TokenType.StartTag;
    }

    /* renamed from: m */
    abstract Token mo16238m();

    /* renamed from: o */
    String m16239o() {
        return getClass().getSimpleName();
    }
}
