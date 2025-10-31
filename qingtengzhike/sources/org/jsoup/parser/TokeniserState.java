package org.jsoup.parser;

import org.jsoup.parser.Token;

/* loaded from: classes.dex */
enum TokeniserState {
    Data { // from class: org.jsoup.parser.TokeniserState.1
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16306s = c3238a.m16306s();
            if (m16306s == 0) {
                c3245h.m16450s(this);
                c3245h.m16441j(c3238a.m16292e());
                return;
            }
            if (m16306s == '&') {
                tokeniserState = TokeniserState.CharacterReferenceInData;
            } else {
                if (m16306s != '<') {
                    if (m16306s != 65535) {
                        c3245h.m16442k(c3238a.m16293f());
                        return;
                    } else {
                        c3245h.m16443l(new Token.C3167f());
                        return;
                    }
                }
                tokeniserState = TokeniserState.TagOpen;
            }
            c3245h.m16433a(tokeniserState);
        }
    },
    CharacterReferenceInData { // from class: org.jsoup.parser.TokeniserState.2
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState.m16271c(c3245h, TokeniserState.Data);
        }
    },
    Rcdata { // from class: org.jsoup.parser.TokeniserState.3
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16306s = c3238a.m16306s();
            if (m16306s == 0) {
                c3245h.m16450s(this);
                c3238a.m16290a();
                c3245h.m16441j((char) 65533);
                return;
            }
            if (m16306s == '&') {
                tokeniserState = TokeniserState.CharacterReferenceInRcdata;
            } else {
                if (m16306s != '<') {
                    if (m16306s != 65535) {
                        c3245h.m16442k(c3238a.m16293f());
                        return;
                    } else {
                        c3245h.m16443l(new Token.C3167f());
                        return;
                    }
                }
                tokeniserState = TokeniserState.RcdataLessthanSign;
            }
            c3245h.m16433a(tokeniserState);
        }
    },
    CharacterReferenceInRcdata { // from class: org.jsoup.parser.TokeniserState.4
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState.m16271c(c3245h, TokeniserState.Rcdata);
        }
    },
    Rawtext { // from class: org.jsoup.parser.TokeniserState.5
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState.m16273e(c3245h, c3238a, this, TokeniserState.RawtextLessthanSign);
        }
    },
    ScriptData { // from class: org.jsoup.parser.TokeniserState.6
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState.m16273e(c3245h, c3238a, this, TokeniserState.ScriptDataLessthanSign);
        }
    },
    PLAINTEXT { // from class: org.jsoup.parser.TokeniserState.7
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            char m16306s = c3238a.m16306s();
            if (m16306s == 0) {
                c3245h.m16450s(this);
                c3238a.m16290a();
                c3245h.m16441j((char) 65533);
            } else if (m16306s != 65535) {
                c3245h.m16442k(c3238a.m16300m((char) 0));
            } else {
                c3245h.m16443l(new Token.C3167f());
            }
        }
    },
    TagOpen { // from class: org.jsoup.parser.TokeniserState.8
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            TokeniserState tokeniserState2;
            char m16306s = c3238a.m16306s();
            if (m16306s == '!') {
                tokeniserState = TokeniserState.MarkupDeclarationOpen;
            } else if (m16306s == '/') {
                tokeniserState = TokeniserState.EndTagOpen;
            } else {
                if (m16306s != '?') {
                    if (c3238a.m16283E()) {
                        c3245h.m16439h(true);
                        tokeniserState2 = TokeniserState.TagName;
                    } else {
                        c3245h.m16450s(this);
                        c3245h.m16441j('<');
                        tokeniserState2 = TokeniserState.Data;
                    }
                    c3245h.m16453v(tokeniserState2);
                    return;
                }
                c3245h.m16436e();
                tokeniserState = TokeniserState.BogusComment;
            }
            c3245h.m16433a(tokeniserState);
        }
    },
    EndTagOpen { // from class: org.jsoup.parser.TokeniserState.9
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            TokeniserState tokeniserState2;
            if (c3238a.m16307t()) {
                c3245h.m16448q(this);
                c3245h.m16442k("</");
                tokeniserState2 = TokeniserState.Data;
            } else {
                if (!c3238a.m16283E()) {
                    boolean m16311y = c3238a.m16311y('>');
                    c3245h.m16450s(this);
                    if (m16311y) {
                        tokeniserState = TokeniserState.Data;
                    } else {
                        c3245h.m16436e();
                        tokeniserState = TokeniserState.BogusComment;
                    }
                    c3245h.m16433a(tokeniserState);
                    return;
                }
                c3245h.m16439h(false);
                tokeniserState2 = TokeniserState.TagName;
            }
            c3245h.m16453v(tokeniserState2);
        }
    },
    TagName { // from class: org.jsoup.parser.TokeniserState.10
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            c3245h.f14010i.m16265v(c3238a.m16299l());
            char m16292e = c3238a.m16292e();
            if (m16292e == 0) {
                c3245h.f14010i.m16265v(TokeniserState.f13941c);
                return;
            }
            if (m16292e != ' ') {
                if (m16292e != '/') {
                    if (m16292e == '<') {
                        c3238a.m16288K();
                        c3245h.m16450s(this);
                    } else if (m16292e != '>') {
                        if (m16292e == 65535) {
                            c3245h.m16448q(this);
                            tokeniserState = TokeniserState.Data;
                        } else if (m16292e != '\t' && m16292e != '\n' && m16292e != '\f' && m16292e != '\r') {
                            c3245h.f14010i.m16264u(m16292e);
                            return;
                        }
                    }
                    c3245h.m16447p();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.SelfClosingStartTag;
                }
                c3245h.m16453v(tokeniserState);
            }
            tokeniserState = TokeniserState.BeforeAttributeName;
            c3245h.m16453v(tokeniserState);
        }
    },
    RcdataLessthanSign { // from class: org.jsoup.parser.TokeniserState.11
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            if (c3238a.m16311y('/')) {
                c3245h.m16440i();
                c3245h.m16433a(TokeniserState.RCDATAEndTagOpen);
                return;
            }
            if (c3238a.m16283E() && c3245h.m16434b() != null) {
                if (!c3238a.m16305r("</" + c3245h.m16434b())) {
                    c3245h.f14010i = c3245h.m16439h(false).m16255B(c3245h.m16434b());
                    c3245h.m16447p();
                    c3238a.m16288K();
                    tokeniserState = TokeniserState.Data;
                    c3245h.m16453v(tokeniserState);
                }
            }
            c3245h.m16442k("<");
            tokeniserState = TokeniserState.Rcdata;
            c3245h.m16453v(tokeniserState);
        }
    },
    RCDATAEndTagOpen { // from class: org.jsoup.parser.TokeniserState.12
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            if (!c3238a.m16283E()) {
                c3245h.m16442k("</");
                c3245h.m16453v(TokeniserState.Rcdata);
            } else {
                c3245h.m16439h(false);
                c3245h.f14010i.m16264u(c3238a.m16306s());
                c3245h.f14009h.append(c3238a.m16306s());
                c3245h.m16433a(TokeniserState.RCDATAEndTagName);
            }
        }
    },
    RCDATAEndTagName { // from class: org.jsoup.parser.TokeniserState.13
        /* renamed from: f */
        private void m16274f(C3245h c3245h, C3238a c3238a) {
            c3245h.m16442k("</" + c3245h.f14009h.toString());
            c3238a.m16288K();
            c3245h.m16453v(TokeniserState.Rcdata);
        }

        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            if (c3238a.m16283E()) {
                String m16296i = c3238a.m16296i();
                c3245h.f14010i.m16265v(m16296i);
                c3245h.f14009h.append(m16296i);
                return;
            }
            char m16292e = c3238a.m16292e();
            if (m16292e == '\t' || m16292e == '\n' || m16292e == '\f' || m16292e == '\r' || m16292e == ' ') {
                if (c3245h.m16451t()) {
                    tokeniserState = TokeniserState.BeforeAttributeName;
                    c3245h.m16453v(tokeniserState);
                    return;
                }
                m16274f(c3245h, c3238a);
            }
            if (m16292e == '/') {
                if (c3245h.m16451t()) {
                    tokeniserState = TokeniserState.SelfClosingStartTag;
                    c3245h.m16453v(tokeniserState);
                    return;
                }
                m16274f(c3245h, c3238a);
            }
            if (m16292e == '>' && c3245h.m16451t()) {
                c3245h.m16447p();
                tokeniserState = TokeniserState.Data;
                c3245h.m16453v(tokeniserState);
                return;
            }
            m16274f(c3245h, c3238a);
        }
    },
    RawtextLessthanSign { // from class: org.jsoup.parser.TokeniserState.14
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            if (c3238a.m16311y('/')) {
                c3245h.m16440i();
                c3245h.m16433a(TokeniserState.RawtextEndTagOpen);
            } else {
                c3245h.m16441j('<');
                c3245h.m16453v(TokeniserState.Rawtext);
            }
        }
    },
    RawtextEndTagOpen { // from class: org.jsoup.parser.TokeniserState.15
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState.m16272d(c3245h, c3238a, TokeniserState.RawtextEndTagName, TokeniserState.Rawtext);
        }
    },
    RawtextEndTagName { // from class: org.jsoup.parser.TokeniserState.16
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState.m16270b(c3245h, c3238a, TokeniserState.Rawtext);
        }
    },
    ScriptDataLessthanSign { // from class: org.jsoup.parser.TokeniserState.17
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e == '!') {
                c3245h.m16442k("<!");
                tokeniserState = TokeniserState.ScriptDataEscapeStart;
            } else if (m16292e != '/') {
                c3245h.m16442k("<");
                if (m16292e != 65535) {
                    c3238a.m16288K();
                    tokeniserState = TokeniserState.ScriptData;
                } else {
                    c3245h.m16448q(this);
                    tokeniserState = TokeniserState.Data;
                }
            } else {
                c3245h.m16440i();
                tokeniserState = TokeniserState.ScriptDataEndTagOpen;
            }
            c3245h.m16453v(tokeniserState);
        }
    },
    ScriptDataEndTagOpen { // from class: org.jsoup.parser.TokeniserState.18
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState.m16272d(c3245h, c3238a, TokeniserState.ScriptDataEndTagName, TokeniserState.ScriptData);
        }
    },
    ScriptDataEndTagName { // from class: org.jsoup.parser.TokeniserState.19
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState.m16270b(c3245h, c3238a, TokeniserState.ScriptData);
        }
    },
    ScriptDataEscapeStart { // from class: org.jsoup.parser.TokeniserState.20
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            if (!c3238a.m16311y('-')) {
                c3245h.m16453v(TokeniserState.ScriptData);
            } else {
                c3245h.m16441j('-');
                c3245h.m16433a(TokeniserState.ScriptDataEscapeStartDash);
            }
        }
    },
    ScriptDataEscapeStartDash { // from class: org.jsoup.parser.TokeniserState.21
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            if (!c3238a.m16311y('-')) {
                c3245h.m16453v(TokeniserState.ScriptData);
            } else {
                c3245h.m16441j('-');
                c3245h.m16433a(TokeniserState.ScriptDataEscapedDashDash);
            }
        }
    },
    ScriptDataEscaped { // from class: org.jsoup.parser.TokeniserState.22
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            if (c3238a.m16307t()) {
                c3245h.m16448q(this);
                c3245h.m16453v(TokeniserState.Data);
                return;
            }
            char m16306s = c3238a.m16306s();
            if (m16306s == 0) {
                c3245h.m16450s(this);
                c3238a.m16290a();
                c3245h.m16441j((char) 65533);
                return;
            }
            if (m16306s == '-') {
                c3245h.m16441j('-');
                tokeniserState = TokeniserState.ScriptDataEscapedDash;
            } else {
                if (m16306s != '<') {
                    c3245h.m16442k(c3238a.m16302o('-', '<', 0));
                    return;
                }
                tokeniserState = TokeniserState.ScriptDataEscapedLessthanSign;
            }
            c3245h.m16433a(tokeniserState);
        }
    },
    ScriptDataEscapedDash { // from class: org.jsoup.parser.TokeniserState.23
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            if (c3238a.m16307t()) {
                c3245h.m16448q(this);
                c3245h.m16453v(TokeniserState.Data);
                return;
            }
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e == '-') {
                    c3245h.m16441j(m16292e);
                    tokeniserState = TokeniserState.ScriptDataEscapedDashDash;
                } else if (m16292e == '<') {
                    tokeniserState = TokeniserState.ScriptDataEscapedLessthanSign;
                }
                c3245h.m16453v(tokeniserState);
            }
            c3245h.m16450s(this);
            m16292e = 65533;
            c3245h.m16441j(m16292e);
            tokeniserState = TokeniserState.ScriptDataEscaped;
            c3245h.m16453v(tokeniserState);
        }
    },
    ScriptDataEscapedDashDash { // from class: org.jsoup.parser.TokeniserState.24
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            if (c3238a.m16307t()) {
                c3245h.m16448q(this);
                c3245h.m16453v(TokeniserState.Data);
                return;
            }
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e == '-') {
                    c3245h.m16441j(m16292e);
                    return;
                }
                if (m16292e != '<') {
                    c3245h.m16441j(m16292e);
                    if (m16292e == '>') {
                        tokeniserState = TokeniserState.ScriptData;
                    }
                } else {
                    tokeniserState = TokeniserState.ScriptDataEscapedLessthanSign;
                }
                c3245h.m16453v(tokeniserState);
            }
            c3245h.m16450s(this);
            c3245h.m16441j((char) 65533);
            tokeniserState = TokeniserState.ScriptDataEscaped;
            c3245h.m16453v(tokeniserState);
        }
    },
    ScriptDataEscapedLessthanSign { // from class: org.jsoup.parser.TokeniserState.25
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            if (c3238a.m16283E()) {
                c3245h.m16440i();
                c3245h.f14009h.append(c3238a.m16306s());
                c3245h.m16442k("<" + c3238a.m16306s());
                tokeniserState = TokeniserState.ScriptDataDoubleEscapeStart;
            } else if (!c3238a.m16311y('/')) {
                c3245h.m16441j('<');
                c3245h.m16453v(TokeniserState.ScriptDataEscaped);
                return;
            } else {
                c3245h.m16440i();
                tokeniserState = TokeniserState.ScriptDataEscapedEndTagOpen;
            }
            c3245h.m16433a(tokeniserState);
        }
    },
    ScriptDataEscapedEndTagOpen { // from class: org.jsoup.parser.TokeniserState.26
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            if (!c3238a.m16283E()) {
                c3245h.m16442k("</");
                c3245h.m16453v(TokeniserState.ScriptDataEscaped);
            } else {
                c3245h.m16439h(false);
                c3245h.f14010i.m16264u(c3238a.m16306s());
                c3245h.f14009h.append(c3238a.m16306s());
                c3245h.m16433a(TokeniserState.ScriptDataEscapedEndTagName);
            }
        }
    },
    ScriptDataEscapedEndTagName { // from class: org.jsoup.parser.TokeniserState.27
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState.m16270b(c3245h, c3238a, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscapeStart { // from class: org.jsoup.parser.TokeniserState.28
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState.m16269a(c3245h, c3238a, TokeniserState.ScriptDataDoubleEscaped, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscaped { // from class: org.jsoup.parser.TokeniserState.29
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16306s = c3238a.m16306s();
            if (m16306s == 0) {
                c3245h.m16450s(this);
                c3238a.m16290a();
                c3245h.m16441j((char) 65533);
                return;
            }
            if (m16306s == '-') {
                c3245h.m16441j(m16306s);
                tokeniserState = TokeniserState.ScriptDataDoubleEscapedDash;
            } else {
                if (m16306s != '<') {
                    if (m16306s != 65535) {
                        c3245h.m16442k(c3238a.m16302o('-', '<', 0));
                        return;
                    } else {
                        c3245h.m16448q(this);
                        c3245h.m16453v(TokeniserState.Data);
                        return;
                    }
                }
                c3245h.m16441j(m16306s);
                tokeniserState = TokeniserState.ScriptDataDoubleEscapedLessthanSign;
            }
            c3245h.m16433a(tokeniserState);
        }
    },
    ScriptDataDoubleEscapedDash { // from class: org.jsoup.parser.TokeniserState.30
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e == '-') {
                    c3245h.m16441j(m16292e);
                    tokeniserState = TokeniserState.ScriptDataDoubleEscapedDashDash;
                } else if (m16292e == '<') {
                    c3245h.m16441j(m16292e);
                    tokeniserState = TokeniserState.ScriptDataDoubleEscapedLessthanSign;
                } else if (m16292e == 65535) {
                    c3245h.m16448q(this);
                    tokeniserState = TokeniserState.Data;
                }
                c3245h.m16453v(tokeniserState);
            }
            c3245h.m16450s(this);
            m16292e = 65533;
            c3245h.m16441j(m16292e);
            tokeniserState = TokeniserState.ScriptDataDoubleEscaped;
            c3245h.m16453v(tokeniserState);
        }
    },
    ScriptDataDoubleEscapedDashDash { // from class: org.jsoup.parser.TokeniserState.31
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e == '-') {
                    c3245h.m16441j(m16292e);
                    return;
                }
                if (m16292e == '<') {
                    c3245h.m16441j(m16292e);
                    tokeniserState = TokeniserState.ScriptDataDoubleEscapedLessthanSign;
                } else if (m16292e == '>') {
                    c3245h.m16441j(m16292e);
                    tokeniserState = TokeniserState.ScriptData;
                } else if (m16292e == 65535) {
                    c3245h.m16448q(this);
                    tokeniserState = TokeniserState.Data;
                }
                c3245h.m16453v(tokeniserState);
            }
            c3245h.m16450s(this);
            m16292e = 65533;
            c3245h.m16441j(m16292e);
            tokeniserState = TokeniserState.ScriptDataDoubleEscaped;
            c3245h.m16453v(tokeniserState);
        }
    },
    ScriptDataDoubleEscapedLessthanSign { // from class: org.jsoup.parser.TokeniserState.32
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            if (!c3238a.m16311y('/')) {
                c3245h.m16453v(TokeniserState.ScriptDataDoubleEscaped);
                return;
            }
            c3245h.m16441j('/');
            c3245h.m16440i();
            c3245h.m16433a(TokeniserState.ScriptDataDoubleEscapeEnd);
        }
    },
    ScriptDataDoubleEscapeEnd { // from class: org.jsoup.parser.TokeniserState.33
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState.m16269a(c3245h, c3238a, TokeniserState.ScriptDataEscaped, TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    BeforeAttributeName { // from class: org.jsoup.parser.TokeniserState.34
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to find 'out' block for switch in B:21:0x002b. Please report as an issue. */
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e == 0) {
                c3238a.m16288K();
                c3245h.m16450s(this);
                c3245h.f14010i.m16256C();
            } else {
                if (m16292e == ' ') {
                    return;
                }
                if (m16292e != '\"' && m16292e != '\'') {
                    if (m16292e != '/') {
                        if (m16292e == 65535) {
                            c3245h.m16448q(this);
                        } else if (m16292e != '\t' && m16292e != '\n' && m16292e != '\f' && m16292e != '\r') {
                            switch (m16292e) {
                                case '<':
                                    c3238a.m16288K();
                                    c3245h.m16450s(this);
                                    c3245h.m16447p();
                                    break;
                                case '=':
                                    break;
                                case '>':
                                    c3245h.m16447p();
                                    break;
                                default:
                                    c3245h.f14010i.m16256C();
                                    c3238a.m16288K();
                                    break;
                            }
                        } else {
                            return;
                        }
                        tokeniserState = TokeniserState.Data;
                    } else {
                        tokeniserState = TokeniserState.SelfClosingStartTag;
                    }
                    c3245h.m16453v(tokeniserState);
                }
                c3245h.m16450s(this);
                c3245h.f14010i.m16256C();
                c3245h.f14010i.m16259p(m16292e);
            }
            tokeniserState = TokeniserState.AttributeName;
            c3245h.m16453v(tokeniserState);
        }
    },
    AttributeName { // from class: org.jsoup.parser.TokeniserState.35
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            Token.AbstractC3170i abstractC3170i;
            TokeniserState tokeniserState;
            c3245h.f14010i.m16260q(c3238a.m16303p(TokeniserState.attributeNameCharsSorted));
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e != ' ') {
                    if (m16292e != '\"' && m16292e != '\'') {
                        if (m16292e != '/') {
                            if (m16292e == 65535) {
                                c3245h.m16448q(this);
                            } else if (m16292e != '\t' && m16292e != '\n' && m16292e != '\f' && m16292e != '\r') {
                                switch (m16292e) {
                                    case '<':
                                        break;
                                    case '=':
                                        tokeniserState = TokeniserState.BeforeAttributeValue;
                                        break;
                                    case '>':
                                        c3245h.m16447p();
                                        break;
                                    default:
                                        abstractC3170i = c3245h.f14010i;
                                        break;
                                }
                            }
                            tokeniserState = TokeniserState.Data;
                        } else {
                            tokeniserState = TokeniserState.SelfClosingStartTag;
                        }
                        c3245h.m16453v(tokeniserState);
                        return;
                    }
                    c3245h.m16450s(this);
                    abstractC3170i = c3245h.f14010i;
                }
                tokeniserState = TokeniserState.AfterAttributeName;
                c3245h.m16453v(tokeniserState);
                return;
            }
            c3245h.m16450s(this);
            abstractC3170i = c3245h.f14010i;
            m16292e = 65533;
            abstractC3170i.m16259p(m16292e);
        }
    },
    AfterAttributeName { // from class: org.jsoup.parser.TokeniserState.36
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            Token.AbstractC3170i abstractC3170i;
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e == 0) {
                c3245h.m16450s(this);
                abstractC3170i = c3245h.f14010i;
                m16292e = 65533;
            } else {
                if (m16292e == ' ') {
                    return;
                }
                if (m16292e != '\"' && m16292e != '\'') {
                    if (m16292e != '/') {
                        if (m16292e == 65535) {
                            c3245h.m16448q(this);
                        } else if (m16292e != '\t' && m16292e != '\n' && m16292e != '\f' && m16292e != '\r') {
                            switch (m16292e) {
                                case '<':
                                    break;
                                case '=':
                                    tokeniserState = TokeniserState.BeforeAttributeValue;
                                    break;
                                case '>':
                                    c3245h.m16447p();
                                    break;
                                default:
                                    c3245h.f14010i.m16256C();
                                    c3238a.m16288K();
                                    tokeniserState = TokeniserState.AttributeName;
                                    break;
                            }
                        } else {
                            return;
                        }
                        tokeniserState = TokeniserState.Data;
                    } else {
                        tokeniserState = TokeniserState.SelfClosingStartTag;
                    }
                    c3245h.m16453v(tokeniserState);
                }
                c3245h.m16450s(this);
                c3245h.f14010i.m16256C();
                abstractC3170i = c3245h.f14010i;
            }
            abstractC3170i.m16259p(m16292e);
            tokeniserState = TokeniserState.AttributeName;
            c3245h.m16453v(tokeniserState);
        }
    },
    BeforeAttributeValue { // from class: org.jsoup.parser.TokeniserState.37
        /* JADX WARN: Failed to find 'out' block for switch in B:23:0x002f. Please report as an issue. */
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            Token.AbstractC3170i abstractC3170i;
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e != ' ') {
                    if (m16292e != '\"') {
                        if (m16292e != '`') {
                            if (m16292e == 65535) {
                                c3245h.m16448q(this);
                            } else {
                                if (m16292e == '\t' || m16292e == '\n' || m16292e == '\f' || m16292e == '\r') {
                                    return;
                                }
                                if (m16292e != '&') {
                                    if (m16292e != '\'') {
                                        switch (m16292e) {
                                            case '>':
                                                c3245h.m16450s(this);
                                                break;
                                        }
                                    } else {
                                        tokeniserState = TokeniserState.AttributeValue_singleQuoted;
                                    }
                                }
                                c3238a.m16288K();
                                tokeniserState = TokeniserState.AttributeValue_unquoted;
                            }
                            c3245h.m16447p();
                            tokeniserState = TokeniserState.Data;
                        }
                        c3245h.m16450s(this);
                        abstractC3170i = c3245h.f14010i;
                    } else {
                        tokeniserState = TokeniserState.AttributeValue_doubleQuoted;
                    }
                    c3245h.m16453v(tokeniserState);
                }
                return;
            }
            c3245h.m16450s(this);
            abstractC3170i = c3245h.f14010i;
            m16292e = 65533;
            abstractC3170i.m16261r(m16292e);
            tokeniserState = TokeniserState.AttributeValue_unquoted;
            c3245h.m16453v(tokeniserState);
        }
    },
    AttributeValue_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.38
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            Token.AbstractC3170i abstractC3170i;
            TokeniserState tokeniserState;
            String m16303p = c3238a.m16303p(TokeniserState.attributeDoubleValueCharsSorted);
            if (m16303p.length() > 0) {
                c3245h.f14010i.m16262s(m16303p);
            } else {
                c3245h.f14010i.m16258F();
            }
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e == '\"') {
                    tokeniserState = TokeniserState.AfterAttributeValue_quoted;
                } else {
                    if (m16292e == '&') {
                        int[] m16435d = c3245h.m16435d('\"', true);
                        Token.AbstractC3170i abstractC3170i2 = c3245h.f14010i;
                        if (m16435d != null) {
                            abstractC3170i2.m16263t(m16435d);
                            return;
                        } else {
                            abstractC3170i2.m16261r('&');
                            return;
                        }
                    }
                    if (m16292e != 65535) {
                        abstractC3170i = c3245h.f14010i;
                    } else {
                        c3245h.m16448q(this);
                        tokeniserState = TokeniserState.Data;
                    }
                }
                c3245h.m16453v(tokeniserState);
                return;
            }
            c3245h.m16450s(this);
            abstractC3170i = c3245h.f14010i;
            m16292e = 65533;
            abstractC3170i.m16261r(m16292e);
        }
    },
    AttributeValue_singleQuoted { // from class: org.jsoup.parser.TokeniserState.39
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            Token.AbstractC3170i abstractC3170i;
            TokeniserState tokeniserState;
            String m16303p = c3238a.m16303p(TokeniserState.attributeSingleValueCharsSorted);
            if (m16303p.length() > 0) {
                c3245h.f14010i.m16262s(m16303p);
            } else {
                c3245h.f14010i.m16258F();
            }
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e == 65535) {
                    c3245h.m16448q(this);
                    tokeniserState = TokeniserState.Data;
                } else {
                    if (m16292e == '&') {
                        int[] m16435d = c3245h.m16435d('\'', true);
                        Token.AbstractC3170i abstractC3170i2 = c3245h.f14010i;
                        if (m16435d != null) {
                            abstractC3170i2.m16263t(m16435d);
                            return;
                        } else {
                            abstractC3170i2.m16261r('&');
                            return;
                        }
                    }
                    if (m16292e != '\'') {
                        abstractC3170i = c3245h.f14010i;
                    } else {
                        tokeniserState = TokeniserState.AfterAttributeValue_quoted;
                    }
                }
                c3245h.m16453v(tokeniserState);
                return;
            }
            c3245h.m16450s(this);
            abstractC3170i = c3245h.f14010i;
            m16292e = 65533;
            abstractC3170i.m16261r(m16292e);
        }
    },
    AttributeValue_unquoted { // from class: org.jsoup.parser.TokeniserState.40
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            Token.AbstractC3170i abstractC3170i;
            TokeniserState tokeniserState;
            String m16303p = c3238a.m16303p(TokeniserState.attributeValueUnquoted);
            if (m16303p.length() > 0) {
                c3245h.f14010i.m16262s(m16303p);
            }
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e != ' ') {
                    if (m16292e != '\"' && m16292e != '`') {
                        if (m16292e == 65535) {
                            c3245h.m16448q(this);
                        } else if (m16292e != '\t' && m16292e != '\n' && m16292e != '\f' && m16292e != '\r') {
                            if (m16292e == '&') {
                                int[] m16435d = c3245h.m16435d('>', true);
                                Token.AbstractC3170i abstractC3170i2 = c3245h.f14010i;
                                if (m16435d != null) {
                                    abstractC3170i2.m16263t(m16435d);
                                    return;
                                } else {
                                    abstractC3170i2.m16261r('&');
                                    return;
                                }
                            }
                            if (m16292e != '\'') {
                                switch (m16292e) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        c3245h.m16447p();
                                        break;
                                    default:
                                        abstractC3170i = c3245h.f14010i;
                                        break;
                                }
                            }
                        }
                        tokeniserState = TokeniserState.Data;
                        c3245h.m16453v(tokeniserState);
                        return;
                    }
                    c3245h.m16450s(this);
                    abstractC3170i = c3245h.f14010i;
                }
                tokeniserState = TokeniserState.BeforeAttributeName;
                c3245h.m16453v(tokeniserState);
                return;
            }
            c3245h.m16450s(this);
            abstractC3170i = c3245h.f14010i;
            m16292e = 65533;
            abstractC3170i.m16261r(m16292e);
        }
    },
    AfterAttributeValue_quoted { // from class: org.jsoup.parser.TokeniserState.41
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e != '\t' && m16292e != '\n' && m16292e != '\f' && m16292e != '\r' && m16292e != ' ') {
                if (m16292e != '/') {
                    if (m16292e == '>') {
                        c3245h.m16447p();
                    } else if (m16292e != 65535) {
                        c3238a.m16288K();
                        c3245h.m16450s(this);
                    } else {
                        c3245h.m16448q(this);
                    }
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.SelfClosingStartTag;
                }
                c3245h.m16453v(tokeniserState);
            }
            tokeniserState = TokeniserState.BeforeAttributeName;
            c3245h.m16453v(tokeniserState);
        }
    },
    SelfClosingStartTag { // from class: org.jsoup.parser.TokeniserState.42
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e == '>') {
                c3245h.f14010i.f13939i = true;
                c3245h.m16447p();
            } else {
                if (m16292e != 65535) {
                    c3238a.m16288K();
                    c3245h.m16450s(this);
                    tokeniserState = TokeniserState.BeforeAttributeName;
                    c3245h.m16453v(tokeniserState);
                }
                c3245h.m16448q(this);
            }
            tokeniserState = TokeniserState.Data;
            c3245h.m16453v(tokeniserState);
        }
    },
    BogusComment { // from class: org.jsoup.parser.TokeniserState.43
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            c3238a.m16288K();
            c3245h.f14015n.m16244q(c3238a.m16300m('>'));
            char m16292e = c3238a.m16292e();
            if (m16292e == '>' || m16292e == 65535) {
                c3245h.m16445n();
                c3245h.m16453v(TokeniserState.Data);
            }
        }
    },
    MarkupDeclarationOpen { // from class: org.jsoup.parser.TokeniserState.44
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            if (c3238a.m16309w("--")) {
                c3245h.m16437f();
                tokeniserState = TokeniserState.CommentStart;
            } else if (c3238a.m16310x("DOCTYPE")) {
                tokeniserState = TokeniserState.Doctype;
            } else {
                if (!c3238a.m16309w("[CDATA[")) {
                    c3245h.m16450s(this);
                    c3245h.m16436e();
                    c3245h.m16433a(TokeniserState.BogusComment);
                    return;
                }
                c3245h.m16440i();
                tokeniserState = TokeniserState.CdataSection;
            }
            c3245h.m16453v(tokeniserState);
        }
    },
    CommentStart { // from class: org.jsoup.parser.TokeniserState.45
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e != '-') {
                    if (m16292e == '>') {
                        c3245h.m16450s(this);
                    } else if (m16292e != 65535) {
                        c3238a.m16288K();
                    } else {
                        c3245h.m16448q(this);
                    }
                    c3245h.m16445n();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.CommentStartDash;
                }
                c3245h.m16453v(tokeniserState);
            }
            c3245h.m16450s(this);
            c3245h.f14015n.m16243p((char) 65533);
            tokeniserState = TokeniserState.Comment;
            c3245h.m16453v(tokeniserState);
        }
    },
    CommentStartDash { // from class: org.jsoup.parser.TokeniserState.46
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e != '-') {
                    if (m16292e == '>') {
                        c3245h.m16450s(this);
                    } else if (m16292e != 65535) {
                        c3245h.f14015n.m16243p(m16292e);
                    } else {
                        c3245h.m16448q(this);
                    }
                    c3245h.m16445n();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.CommentStartDash;
                }
                c3245h.m16453v(tokeniserState);
            }
            c3245h.m16450s(this);
            c3245h.f14015n.m16243p((char) 65533);
            tokeniserState = TokeniserState.Comment;
            c3245h.m16453v(tokeniserState);
        }
    },
    Comment { // from class: org.jsoup.parser.TokeniserState.47
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            char m16306s = c3238a.m16306s();
            if (m16306s == 0) {
                c3245h.m16450s(this);
                c3238a.m16290a();
                c3245h.f14015n.m16243p((char) 65533);
            } else if (m16306s == '-') {
                c3245h.m16433a(TokeniserState.CommentEndDash);
            } else {
                if (m16306s != 65535) {
                    c3245h.f14015n.m16244q(c3238a.m16302o('-', 0));
                    return;
                }
                c3245h.m16448q(this);
                c3245h.m16445n();
                c3245h.m16453v(TokeniserState.Data);
            }
        }
    },
    CommentEndDash { // from class: org.jsoup.parser.TokeniserState.48
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e == '-') {
                    tokeniserState = TokeniserState.CommentEnd;
                } else if (m16292e != 65535) {
                    c3245h.f14015n.m16243p('-').m16243p(m16292e);
                } else {
                    c3245h.m16448q(this);
                    c3245h.m16445n();
                    tokeniserState = TokeniserState.Data;
                }
                c3245h.m16453v(tokeniserState);
            }
            c3245h.m16450s(this);
            c3245h.f14015n.m16243p('-').m16243p((char) 65533);
            tokeniserState = TokeniserState.Comment;
            c3245h.m16453v(tokeniserState);
        }
    },
    CommentEnd { // from class: org.jsoup.parser.TokeniserState.49
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e == '!') {
                    c3245h.m16450s(this);
                    tokeniserState = TokeniserState.CommentEndBang;
                } else {
                    if (m16292e == '-') {
                        c3245h.m16450s(this);
                        c3245h.f14015n.m16243p('-');
                        return;
                    }
                    if (m16292e != '>') {
                        if (m16292e != 65535) {
                            c3245h.m16450s(this);
                            c3245h.f14015n.m16244q("--").m16243p(m16292e);
                        } else {
                            c3245h.m16448q(this);
                        }
                    }
                    c3245h.m16445n();
                    tokeniserState = TokeniserState.Data;
                }
                c3245h.m16453v(tokeniserState);
            }
            c3245h.m16450s(this);
            c3245h.f14015n.m16244q("--").m16243p((char) 65533);
            tokeniserState = TokeniserState.Comment;
            c3245h.m16453v(tokeniserState);
        }
    },
    CommentEndBang { // from class: org.jsoup.parser.TokeniserState.50
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e != '-') {
                    if (m16292e != '>') {
                        if (m16292e != 65535) {
                            c3245h.f14015n.m16244q("--!").m16243p(m16292e);
                        } else {
                            c3245h.m16448q(this);
                        }
                    }
                    c3245h.m16445n();
                    tokeniserState = TokeniserState.Data;
                } else {
                    c3245h.f14015n.m16244q("--!");
                    tokeniserState = TokeniserState.CommentEndDash;
                }
                c3245h.m16453v(tokeniserState);
            }
            c3245h.m16450s(this);
            c3245h.f14015n.m16244q("--!").m16243p((char) 65533);
            tokeniserState = TokeniserState.Comment;
            c3245h.m16453v(tokeniserState);
        }
    },
    Doctype { // from class: org.jsoup.parser.TokeniserState.51
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e != '\t' && m16292e != '\n' && m16292e != '\f' && m16292e != '\r' && m16292e != ' ') {
                if (m16292e != '>') {
                    if (m16292e != 65535) {
                        c3245h.m16450s(this);
                    } else {
                        c3245h.m16448q(this);
                    }
                }
                c3245h.m16450s(this);
                c3245h.m16438g();
                c3245h.f14014m.f13931f = true;
                c3245h.m16446o();
                tokeniserState = TokeniserState.Data;
                c3245h.m16453v(tokeniserState);
            }
            tokeniserState = TokeniserState.BeforeDoctypeName;
            c3245h.m16453v(tokeniserState);
        }
    },
    BeforeDoctypeName { // from class: org.jsoup.parser.TokeniserState.52
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            if (c3238a.m16283E()) {
                c3245h.m16438g();
                c3245h.m16453v(TokeniserState.DoctypeName);
                return;
            }
            char m16292e = c3238a.m16292e();
            if (m16292e == 0) {
                c3245h.m16450s(this);
                c3245h.m16438g();
                c3245h.f14014m.f13927b.append((char) 65533);
            } else {
                if (m16292e == ' ') {
                    return;
                }
                if (m16292e == 65535) {
                    c3245h.m16448q(this);
                    c3245h.m16438g();
                    c3245h.f14014m.f13931f = true;
                    c3245h.m16446o();
                    tokeniserState = TokeniserState.Data;
                    c3245h.m16453v(tokeniserState);
                }
                if (m16292e == '\t' || m16292e == '\n' || m16292e == '\f' || m16292e == '\r') {
                    return;
                }
                c3245h.m16438g();
                c3245h.f14014m.f13927b.append(m16292e);
            }
            tokeniserState = TokeniserState.DoctypeName;
            c3245h.m16453v(tokeniserState);
        }
    },
    DoctypeName { // from class: org.jsoup.parser.TokeniserState.53
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            StringBuilder sb;
            TokeniserState tokeniserState;
            if (c3238a.m16283E()) {
                c3245h.f14014m.f13927b.append(c3238a.m16296i());
                return;
            }
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e != ' ') {
                    if (m16292e != '>') {
                        if (m16292e == 65535) {
                            c3245h.m16448q(this);
                            c3245h.f14014m.f13931f = true;
                        } else if (m16292e != '\t' && m16292e != '\n' && m16292e != '\f' && m16292e != '\r') {
                            sb = c3245h.f14014m.f13927b;
                        }
                    }
                    c3245h.m16446o();
                    tokeniserState = TokeniserState.Data;
                    c3245h.m16453v(tokeniserState);
                    return;
                }
                tokeniserState = TokeniserState.AfterDoctypeName;
                c3245h.m16453v(tokeniserState);
                return;
            }
            c3245h.m16450s(this);
            sb = c3245h.f14014m.f13927b;
            m16292e = 65533;
            sb.append(m16292e);
        }
    },
    AfterDoctypeName { // from class: org.jsoup.parser.TokeniserState.54
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            TokeniserState tokeniserState2;
            if (c3238a.m16307t()) {
                c3245h.m16448q(this);
                c3245h.f14014m.f13931f = true;
                c3245h.m16446o();
                c3245h.m16453v(TokeniserState.Data);
                return;
            }
            if (c3238a.m16279A('\t', '\n', '\r', '\f', ' ')) {
                c3238a.m16290a();
                return;
            }
            if (!c3238a.m16311y('>')) {
                if (c3238a.m16310x("PUBLIC")) {
                    c3245h.f14014m.f13928c = "PUBLIC";
                    tokeniserState2 = TokeniserState.AfterDoctypePublicKeyword;
                } else if (c3238a.m16310x("SYSTEM")) {
                    c3245h.f14014m.f13928c = "SYSTEM";
                    tokeniserState2 = TokeniserState.AfterDoctypeSystemKeyword;
                } else {
                    c3245h.m16450s(this);
                    c3245h.f14014m.f13931f = true;
                    tokeniserState = TokeniserState.BogusDoctype;
                }
                c3245h.m16453v(tokeniserState2);
                return;
            }
            c3245h.m16446o();
            tokeniserState = TokeniserState.Data;
            c3245h.m16433a(tokeniserState);
        }
    },
    AfterDoctypePublicKeyword { // from class: org.jsoup.parser.TokeniserState.55
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e == '\t' || m16292e == '\n' || m16292e == '\f' || m16292e == '\r' || m16292e == ' ') {
                tokeniserState = TokeniserState.BeforeDoctypePublicIdentifier;
            } else if (m16292e == '\"') {
                c3245h.m16450s(this);
                tokeniserState = TokeniserState.DoctypePublicIdentifier_doubleQuoted;
            } else if (m16292e != '\'') {
                if (m16292e == '>') {
                    c3245h.m16450s(this);
                } else if (m16292e != 65535) {
                    c3245h.m16450s(this);
                    c3245h.f14014m.f13931f = true;
                    tokeniserState = TokeniserState.BogusDoctype;
                } else {
                    c3245h.m16448q(this);
                }
                c3245h.f14014m.f13931f = true;
                c3245h.m16446o();
                tokeniserState = TokeniserState.Data;
            } else {
                c3245h.m16450s(this);
                tokeniserState = TokeniserState.DoctypePublicIdentifier_singleQuoted;
            }
            c3245h.m16453v(tokeniserState);
        }
    },
    BeforeDoctypePublicIdentifier { // from class: org.jsoup.parser.TokeniserState.56
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e == '\t' || m16292e == '\n' || m16292e == '\f' || m16292e == '\r' || m16292e == ' ') {
                return;
            }
            if (m16292e == '\"') {
                tokeniserState = TokeniserState.DoctypePublicIdentifier_doubleQuoted;
            } else if (m16292e != '\'') {
                if (m16292e == '>') {
                    c3245h.m16450s(this);
                } else if (m16292e != 65535) {
                    c3245h.m16450s(this);
                    c3245h.f14014m.f13931f = true;
                    tokeniserState = TokeniserState.BogusDoctype;
                } else {
                    c3245h.m16448q(this);
                }
                c3245h.f14014m.f13931f = true;
                c3245h.m16446o();
                tokeniserState = TokeniserState.Data;
            } else {
                tokeniserState = TokeniserState.DoctypePublicIdentifier_singleQuoted;
            }
            c3245h.m16453v(tokeniserState);
        }
    },
    DoctypePublicIdentifier_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.57
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            StringBuilder sb;
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e != '\"') {
                    if (m16292e == '>') {
                        c3245h.m16450s(this);
                    } else if (m16292e != 65535) {
                        sb = c3245h.f14014m.f13929d;
                    } else {
                        c3245h.m16448q(this);
                    }
                    c3245h.f14014m.f13931f = true;
                    c3245h.m16446o();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.AfterDoctypePublicIdentifier;
                }
                c3245h.m16453v(tokeniserState);
                return;
            }
            c3245h.m16450s(this);
            sb = c3245h.f14014m.f13929d;
            m16292e = 65533;
            sb.append(m16292e);
        }
    },
    DoctypePublicIdentifier_singleQuoted { // from class: org.jsoup.parser.TokeniserState.58
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            StringBuilder sb;
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e != '\'') {
                    if (m16292e == '>') {
                        c3245h.m16450s(this);
                    } else if (m16292e != 65535) {
                        sb = c3245h.f14014m.f13929d;
                    } else {
                        c3245h.m16448q(this);
                    }
                    c3245h.f14014m.f13931f = true;
                    c3245h.m16446o();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.AfterDoctypePublicIdentifier;
                }
                c3245h.m16453v(tokeniserState);
                return;
            }
            c3245h.m16450s(this);
            sb = c3245h.f14014m.f13929d;
            m16292e = 65533;
            sb.append(m16292e);
        }
    },
    AfterDoctypePublicIdentifier { // from class: org.jsoup.parser.TokeniserState.59
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e == '\t' || m16292e == '\n' || m16292e == '\f' || m16292e == '\r' || m16292e == ' ') {
                tokeniserState = TokeniserState.BetweenDoctypePublicAndSystemIdentifiers;
            } else if (m16292e == '\"') {
                c3245h.m16450s(this);
                tokeniserState = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
            } else if (m16292e != '\'') {
                if (m16292e != '>') {
                    if (m16292e != 65535) {
                        c3245h.m16450s(this);
                        c3245h.f14014m.f13931f = true;
                        tokeniserState = TokeniserState.BogusDoctype;
                    } else {
                        c3245h.m16448q(this);
                        c3245h.f14014m.f13931f = true;
                    }
                }
                c3245h.m16446o();
                tokeniserState = TokeniserState.Data;
            } else {
                c3245h.m16450s(this);
                tokeniserState = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
            }
            c3245h.m16453v(tokeniserState);
        }
    },
    BetweenDoctypePublicAndSystemIdentifiers { // from class: org.jsoup.parser.TokeniserState.60
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e == '\t' || m16292e == '\n' || m16292e == '\f' || m16292e == '\r' || m16292e == ' ') {
                return;
            }
            if (m16292e == '\"') {
                c3245h.m16450s(this);
                tokeniserState = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
            } else if (m16292e != '\'') {
                if (m16292e != '>') {
                    if (m16292e != 65535) {
                        c3245h.m16450s(this);
                        c3245h.f14014m.f13931f = true;
                        tokeniserState = TokeniserState.BogusDoctype;
                    } else {
                        c3245h.m16448q(this);
                        c3245h.f14014m.f13931f = true;
                    }
                }
                c3245h.m16446o();
                tokeniserState = TokeniserState.Data;
            } else {
                c3245h.m16450s(this);
                tokeniserState = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
            }
            c3245h.m16453v(tokeniserState);
        }
    },
    AfterDoctypeSystemKeyword { // from class: org.jsoup.parser.TokeniserState.61
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e == '\t' || m16292e == '\n' || m16292e == '\f' || m16292e == '\r' || m16292e == ' ') {
                tokeniserState = TokeniserState.BeforeDoctypeSystemIdentifier;
            } else if (m16292e == '\"') {
                c3245h.m16450s(this);
                tokeniserState = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
            } else if (m16292e != '\'') {
                if (m16292e == '>') {
                    c3245h.m16450s(this);
                } else {
                    if (m16292e != 65535) {
                        c3245h.m16450s(this);
                        c3245h.f14014m.f13931f = true;
                        c3245h.m16446o();
                        return;
                    }
                    c3245h.m16448q(this);
                }
                c3245h.f14014m.f13931f = true;
                c3245h.m16446o();
                tokeniserState = TokeniserState.Data;
            } else {
                c3245h.m16450s(this);
                tokeniserState = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
            }
            c3245h.m16453v(tokeniserState);
        }
    },
    BeforeDoctypeSystemIdentifier { // from class: org.jsoup.parser.TokeniserState.62
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e == '\t' || m16292e == '\n' || m16292e == '\f' || m16292e == '\r' || m16292e == ' ') {
                return;
            }
            if (m16292e == '\"') {
                tokeniserState = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
            } else if (m16292e != '\'') {
                if (m16292e == '>') {
                    c3245h.m16450s(this);
                } else if (m16292e != 65535) {
                    c3245h.m16450s(this);
                    c3245h.f14014m.f13931f = true;
                    tokeniserState = TokeniserState.BogusDoctype;
                } else {
                    c3245h.m16448q(this);
                }
                c3245h.f14014m.f13931f = true;
                c3245h.m16446o();
                tokeniserState = TokeniserState.Data;
            } else {
                tokeniserState = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
            }
            c3245h.m16453v(tokeniserState);
        }
    },
    DoctypeSystemIdentifier_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.63
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            StringBuilder sb;
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e != '\"') {
                    if (m16292e == '>') {
                        c3245h.m16450s(this);
                    } else if (m16292e != 65535) {
                        sb = c3245h.f14014m.f13930e;
                    } else {
                        c3245h.m16448q(this);
                    }
                    c3245h.f14014m.f13931f = true;
                    c3245h.m16446o();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.AfterDoctypeSystemIdentifier;
                }
                c3245h.m16453v(tokeniserState);
                return;
            }
            c3245h.m16450s(this);
            sb = c3245h.f14014m.f13930e;
            m16292e = 65533;
            sb.append(m16292e);
        }
    },
    DoctypeSystemIdentifier_singleQuoted { // from class: org.jsoup.parser.TokeniserState.64
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            StringBuilder sb;
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e != 0) {
                if (m16292e != '\'') {
                    if (m16292e == '>') {
                        c3245h.m16450s(this);
                    } else if (m16292e != 65535) {
                        sb = c3245h.f14014m.f13930e;
                    } else {
                        c3245h.m16448q(this);
                    }
                    c3245h.f14014m.f13931f = true;
                    c3245h.m16446o();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.AfterDoctypeSystemIdentifier;
                }
                c3245h.m16453v(tokeniserState);
                return;
            }
            c3245h.m16450s(this);
            sb = c3245h.f14014m.f13930e;
            m16292e = 65533;
            sb.append(m16292e);
        }
    },
    AfterDoctypeSystemIdentifier { // from class: org.jsoup.parser.TokeniserState.65
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            TokeniserState tokeniserState;
            char m16292e = c3238a.m16292e();
            if (m16292e == '\t' || m16292e == '\n' || m16292e == '\f' || m16292e == '\r' || m16292e == ' ') {
                return;
            }
            if (m16292e != '>') {
                if (m16292e != 65535) {
                    c3245h.m16450s(this);
                    tokeniserState = TokeniserState.BogusDoctype;
                    c3245h.m16453v(tokeniserState);
                }
                c3245h.m16448q(this);
                c3245h.f14014m.f13931f = true;
            }
            c3245h.m16446o();
            tokeniserState = TokeniserState.Data;
            c3245h.m16453v(tokeniserState);
        }
    },
    BogusDoctype { // from class: org.jsoup.parser.TokeniserState.66
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            char m16292e = c3238a.m16292e();
            if (m16292e == '>' || m16292e == 65535) {
                c3245h.m16446o();
                c3245h.m16453v(TokeniserState.Data);
            }
        }
    },
    CdataSection { // from class: org.jsoup.parser.TokeniserState.67
        @Override // org.jsoup.parser.TokeniserState
        void read(C3245h c3245h, C3238a c3238a) {
            c3245h.f14009h.append(c3238a.m16301n("]]>"));
            if (c3238a.m16309w("]]>") || c3238a.m16307t()) {
                c3245h.m16443l(new Token.C3163b(c3245h.f14009h.toString()));
                c3245h.m16453v(TokeniserState.Data);
            }
        }
    };

    static final char nullChar = 0;
    static final char[] attributeSingleValueCharsSorted = {0, '&', '\''};
    static final char[] attributeDoubleValueCharsSorted = {0, '\"', '&'};
    static final char[] attributeNameCharsSorted = {0, '\t', '\n', '\f', '\r', ' ', '\"', '\'', '/', '<', '=', '>'};
    static final char[] attributeValueUnquoted = {0, '\t', '\n', '\f', '\r', ' ', '\"', '&', '\'', '<', '=', '>', '`'};

    /* renamed from: c */
    private static final String f13941c = String.valueOf((char) 65533);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m16269a(C3245h c3245h, C3238a c3238a, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (c3238a.m16283E()) {
            String m16296i = c3238a.m16296i();
            c3245h.f14009h.append(m16296i);
            c3245h.m16442k(m16296i);
            return;
        }
        char m16292e = c3238a.m16292e();
        if (m16292e != '\t' && m16292e != '\n' && m16292e != '\f' && m16292e != '\r' && m16292e != ' ' && m16292e != '/' && m16292e != '>') {
            c3238a.m16288K();
            c3245h.m16453v(tokeniserState2);
        } else {
            if (c3245h.f14009h.toString().equals("script")) {
                c3245h.m16453v(tokeniserState);
            } else {
                c3245h.m16453v(tokeniserState2);
            }
            c3245h.m16441j(m16292e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m16270b(C3245h c3245h, C3238a c3238a, TokeniserState tokeniserState) {
        TokeniserState tokeniserState2;
        if (c3238a.m16283E()) {
            String m16296i = c3238a.m16296i();
            c3245h.f14010i.m16265v(m16296i);
            c3245h.f14009h.append(m16296i);
            return;
        }
        boolean z5 = true;
        if (c3245h.m16451t() && !c3238a.m16307t()) {
            char m16292e = c3238a.m16292e();
            if (m16292e == '\t' || m16292e == '\n' || m16292e == '\f' || m16292e == '\r' || m16292e == ' ') {
                tokeniserState2 = BeforeAttributeName;
            } else if (m16292e == '/') {
                tokeniserState2 = SelfClosingStartTag;
            } else if (m16292e != '>') {
                c3245h.f14009h.append(m16292e);
            } else {
                c3245h.m16447p();
                tokeniserState2 = Data;
            }
            c3245h.m16453v(tokeniserState2);
            z5 = false;
        }
        if (z5) {
            c3245h.m16442k("</" + c3245h.f14009h.toString());
            c3245h.m16453v(tokeniserState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m16271c(C3245h c3245h, TokeniserState tokeniserState) {
        int[] m16435d = c3245h.m16435d(null, false);
        if (m16435d == null) {
            c3245h.m16441j('&');
        } else {
            c3245h.m16444m(m16435d);
        }
        c3245h.m16453v(tokeniserState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m16272d(C3245h c3245h, C3238a c3238a, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (c3238a.m16283E()) {
            c3245h.m16439h(false);
            c3245h.m16453v(tokeniserState);
        } else {
            c3245h.m16442k("</");
            c3245h.m16453v(tokeniserState2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static void m16273e(C3245h c3245h, C3238a c3238a, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        char m16306s = c3238a.m16306s();
        if (m16306s == 0) {
            c3245h.m16450s(tokeniserState);
            c3238a.m16290a();
            c3245h.m16441j((char) 65533);
        } else if (m16306s == '<') {
            c3245h.m16433a(tokeniserState2);
        } else if (m16306s != 65535) {
            c3245h.m16442k(c3238a.m16298k());
        } else {
            c3245h.m16443l(new Token.C3167f());
        }
    }

    abstract void read(C3245h c3245h, C3238a c3238a);
}
