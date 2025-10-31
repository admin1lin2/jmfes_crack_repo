package org.jsoup.parser;

import java.util.ArrayList;
import org.jsoup.nodes.AbstractC3133j;
import org.jsoup.nodes.C3129f;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Token;
import p105o5.C3068b;

/* loaded from: classes.dex */
enum HtmlTreeBuilderState {
    Initial { // from class: org.jsoup.parser.HtmlTreeBuilderState.1
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            if (HtmlTreeBuilderState.m16216d(token)) {
                return true;
            }
            if (token.m16233h()) {
                c3239b.m16338Q(token.m16227b());
            } else {
                if (!token.m16234i()) {
                    c3239b.m16327D0(HtmlTreeBuilderState.BeforeHtml);
                    return c3239b.mo16354g(token);
                }
                Token.C3166e m16228c = token.m16228c();
                C3129f c3129f = new C3129f(c3239b.f14026h.m16391c(m16228c.m16246p()), m16228c.m16248r(), m16228c.m16249s());
                c3129f.m16170e0(m16228c.m16247q());
                c3239b.m16385y().m16082g0(c3129f);
                if (m16228c.m16250t()) {
                    c3239b.m16385y().m16024u1(Document.QuirksMode.quirks);
                }
                c3239b.m16327D0(HtmlTreeBuilderState.BeforeHtml);
            }
            return true;
        }
    },
    BeforeHtml { // from class: org.jsoup.parser.HtmlTreeBuilderState.2
        private boolean anythingElse(Token token, C3239b c3239b) {
            c3239b.m16344X("html");
            c3239b.m16327D0(HtmlTreeBuilderState.BeforeHead);
            return c3239b.mo16354g(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            if (token.m16234i()) {
                c3239b.m16372r(this);
                return false;
            }
            if (token.m16233h()) {
                c3239b.m16338Q(token.m16227b());
                return true;
            }
            if (HtmlTreeBuilderState.m16216d(token)) {
                c3239b.m16337P(token.m16226a());
                return true;
            }
            if (token.m16237l() && token.m16230e().m16257D().equals("html")) {
                c3239b.m16335N(token.m16230e());
                c3239b.m16327D0(HtmlTreeBuilderState.BeforeHead);
                return true;
            }
            if ((!token.m16236k() || !C3068b.m15328d(token.m16229d().m16257D(), C3161b.f13899e)) && token.m16236k()) {
                c3239b.m16372r(this);
                return false;
            }
            return anythingElse(token, c3239b);
        }
    },
    BeforeHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.3
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            if (HtmlTreeBuilderState.m16216d(token)) {
                c3239b.m16337P(token.m16226a());
                return true;
            }
            if (token.m16233h()) {
                c3239b.m16338Q(token.m16227b());
                return true;
            }
            if (token.m16234i()) {
                c3239b.m16372r(this);
                return false;
            }
            if (token.m16237l() && token.m16230e().m16257D().equals("html")) {
                return HtmlTreeBuilderState.InBody.process(token, c3239b);
            }
            if (token.m16237l() && token.m16230e().m16257D().equals("head")) {
                c3239b.m16323B0(c3239b.m16335N(token.m16230e()));
                c3239b.m16327D0(HtmlTreeBuilderState.InHead);
                return true;
            }
            if (token.m16236k() && C3068b.m15328d(token.m16229d().m16257D(), C3161b.f13899e)) {
                c3239b.m16458i("head");
                return c3239b.mo16354g(token);
            }
            if (token.m16236k()) {
                c3239b.m16372r(this);
                return false;
            }
            c3239b.m16458i("head");
            return c3239b.mo16354g(token);
        }
    },
    InHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.4
        /* renamed from: e */
        private boolean m16221e(Token token, AbstractC3246i abstractC3246i) {
            abstractC3246i.m16457h("head");
            return abstractC3246i.mo16354g(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            HtmlTreeBuilderState htmlTreeBuilderState;
            if (HtmlTreeBuilderState.m16216d(token)) {
                c3239b.m16337P(token.m16226a());
                return true;
            }
            int i6 = C3160a.f13882a[token.f13921a.ordinal()];
            if (i6 == 1) {
                c3239b.m16338Q(token.m16227b());
            } else {
                if (i6 == 2) {
                    c3239b.m16372r(this);
                    return false;
                }
                if (i6 == 3) {
                    Token.C3169h m16230e = token.m16230e();
                    String m16257D = m16230e.m16257D();
                    if (m16257D.equals("html")) {
                        return HtmlTreeBuilderState.InBody.process(token, c3239b);
                    }
                    if (C3068b.m15328d(m16257D, C3161b.f13895a)) {
                        Element m16339R = c3239b.m16339R(m16230e);
                        if (m16257D.equals("base") && m16339R.mo16165w("href")) {
                            c3239b.m16355g0(m16339R);
                        }
                    } else if (m16257D.equals("meta")) {
                        c3239b.m16339R(m16230e);
                    } else if (m16257D.equals("title")) {
                        HtmlTreeBuilderState.m16214b(m16230e, c3239b);
                    } else if (C3068b.m15328d(m16257D, C3161b.f13896b)) {
                        HtmlTreeBuilderState.m16213a(m16230e, c3239b);
                    } else if (m16257D.equals("noscript")) {
                        c3239b.m16335N(m16230e);
                        htmlTreeBuilderState = HtmlTreeBuilderState.InHeadNoscript;
                    } else {
                        if (!m16257D.equals("script")) {
                            if (!m16257D.equals("head")) {
                                return m16221e(token, c3239b);
                            }
                            c3239b.m16372r(this);
                            return false;
                        }
                        c3239b.f14021c.m16453v(TokeniserState.ScriptData);
                        c3239b.m16353f0();
                        c3239b.m16327D0(HtmlTreeBuilderState.Text);
                        c3239b.m16335N(m16230e);
                    }
                } else {
                    if (i6 != 4) {
                        return m16221e(token, c3239b);
                    }
                    String m16257D2 = token.m16229d().m16257D();
                    if (!m16257D2.equals("head")) {
                        if (C3068b.m15328d(m16257D2, C3161b.f13897c)) {
                            return m16221e(token, c3239b);
                        }
                        c3239b.m16372r(this);
                        return false;
                    }
                    c3239b.m16360k0();
                    htmlTreeBuilderState = HtmlTreeBuilderState.AfterHead;
                }
                c3239b.m16327D0(htmlTreeBuilderState);
            }
            return true;
        }
    },
    InHeadNoscript { // from class: org.jsoup.parser.HtmlTreeBuilderState.5
        private boolean anythingElse(Token token, C3239b c3239b) {
            c3239b.m16372r(this);
            c3239b.m16337P(new Token.C3164c().m16240p(token.toString()));
            return true;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            if (token.m16234i()) {
                c3239b.m16372r(this);
                return true;
            }
            if (token.m16237l() && token.m16230e().m16257D().equals("html")) {
                return c3239b.m16367o0(token, HtmlTreeBuilderState.InBody);
            }
            if (token.m16236k() && token.m16229d().m16257D().equals("noscript")) {
                c3239b.m16360k0();
                c3239b.m16327D0(HtmlTreeBuilderState.InHead);
                return true;
            }
            if (HtmlTreeBuilderState.m16216d(token) || token.m16233h() || (token.m16237l() && C3068b.m15328d(token.m16230e().m16257D(), C3161b.f13900f))) {
                return c3239b.m16367o0(token, HtmlTreeBuilderState.InHead);
            }
            if (token.m16236k() && token.m16229d().m16257D().equals("br")) {
                return anythingElse(token, c3239b);
            }
            if ((!token.m16237l() || !C3068b.m15328d(token.m16230e().m16257D(), C3161b.f13893K)) && !token.m16236k()) {
                return anythingElse(token, c3239b);
            }
            c3239b.m16372r(this);
            return false;
        }
    },
    AfterHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.6
        private boolean anythingElse(Token token, C3239b c3239b) {
            c3239b.m16458i("body");
            c3239b.m16374s(true);
            return c3239b.mo16354g(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            HtmlTreeBuilderState htmlTreeBuilderState;
            if (HtmlTreeBuilderState.m16216d(token)) {
                c3239b.m16337P(token.m16226a());
                return true;
            }
            if (token.m16233h()) {
                c3239b.m16338Q(token.m16227b());
                return true;
            }
            if (token.m16234i()) {
                c3239b.m16372r(this);
                return true;
            }
            if (token.m16237l()) {
                Token.C3169h m16230e = token.m16230e();
                String m16257D = m16230e.m16257D();
                if (m16257D.equals("html")) {
                    return c3239b.m16367o0(token, HtmlTreeBuilderState.InBody);
                }
                if (m16257D.equals("body")) {
                    c3239b.m16335N(m16230e);
                    c3239b.m16374s(false);
                    htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                } else if (m16257D.equals("frameset")) {
                    c3239b.m16335N(m16230e);
                    htmlTreeBuilderState = HtmlTreeBuilderState.InFrameset;
                } else {
                    if (C3068b.m15328d(m16257D, C3161b.f13901g)) {
                        c3239b.m16372r(this);
                        Element m16322B = c3239b.m16322B();
                        c3239b.m16369p0(m16322B);
                        c3239b.m16367o0(token, HtmlTreeBuilderState.InHead);
                        c3239b.m16377t0(m16322B);
                        return true;
                    }
                    if (m16257D.equals("head")) {
                        c3239b.m16372r(this);
                        return false;
                    }
                }
                c3239b.m16327D0(htmlTreeBuilderState);
                return true;
            }
            if (token.m16236k() && !C3068b.m15328d(token.m16229d().m16257D(), C3161b.f13898d)) {
                c3239b.m16372r(this);
                return false;
            }
            anythingElse(token, c3239b);
            return true;
        }
    },
    InBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.7
        /* JADX WARN: Code restructure failed: missing block: B:108:0x01b5, code lost:
        
            if (r10.m16454a().m16062N0().equals(r1) == false) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:122:0x01fb, code lost:
        
            if (r10.m16454a().m16062N0().equals(r1) == false) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:130:0x0225, code lost:
        
            if (r10.m16454a().m16062N0().equals(r1) == false) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x010e, code lost:
        
            if (r10.m16454a().m16062N0().equals(r1) == false) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x01ba, code lost:
        
            r10.m16364m0(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x01b7, code lost:
        
            r10.m16372r(r8);
         */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private boolean m16222e(org.jsoup.parser.Token r9, org.jsoup.parser.C3239b r10) {
            /*
                Method dump skipped, instructions count: 656
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.C31577.m16222e(org.jsoup.parser.Token, org.jsoup.parser.b):boolean");
        }

        /* renamed from: f */
        private boolean m16223f(Token token, C3239b c3239b) {
            String m16257D = token.m16229d().m16257D();
            ArrayList<Element> m16326D = c3239b.m16326D();
            for (int i6 = 0; i6 < 8; i6++) {
                Element m16382w = c3239b.m16382w(m16257D);
                if (m16382w == null) {
                    return anyOtherEndTag(token, c3239b);
                }
                if (!c3239b.m16357i0(m16382w)) {
                    c3239b.m16372r(this);
                } else {
                    if (!c3239b.m16330G(m16382w.m16062N0())) {
                        c3239b.m16372r(this);
                        return false;
                    }
                    if (c3239b.m16454a() != m16382w) {
                        c3239b.m16372r(this);
                    }
                    int size = m16326D.size();
                    Element element = null;
                    Element element2 = null;
                    int i7 = 0;
                    boolean z5 = false;
                    while (true) {
                        if (i7 >= size || i7 >= 64) {
                            break;
                        }
                        Element element3 = m16326D.get(i7);
                        if (element3 == m16382w) {
                            element2 = m16326D.get(i7 - 1);
                            z5 = true;
                        } else if (z5 && c3239b.m16350d0(element3)) {
                            element = element3;
                            break;
                        }
                        i7++;
                    }
                    if (element == null) {
                        c3239b.m16364m0(m16382w.m16062N0());
                    } else {
                        Element element4 = element;
                        Element element5 = element4;
                        for (int i8 = 0; i8 < 3; i8++) {
                            if (c3239b.m16357i0(element4)) {
                                element4 = c3239b.m16361l(element4);
                            }
                            if (!c3239b.m16348b0(element4)) {
                                c3239b.m16377t0(element4);
                            } else {
                                if (element4 == m16382w) {
                                    break;
                                }
                                Element element6 = new Element(C3243f.m16400p(element4.mo16012B(), C3241d.f13975d), c3239b.m16383x());
                                c3239b.m16381v0(element4, element6);
                                c3239b.m16384x0(element4, element6);
                                if (element5.mo16058I() != null) {
                                    element5.m16186M();
                                }
                                element6.m16082g0(element5);
                                element4 = element6;
                                element5 = element4;
                            }
                        }
                        if (C3068b.m15328d(element2.m16062N0(), C3161b.f13914t)) {
                            if (element5.mo16058I() != null) {
                                element5.m16186M();
                            }
                            c3239b.m16341T(element5);
                        } else {
                            if (element5.mo16058I() != null) {
                                element5.m16186M();
                            }
                            element2.m16082g0(element5);
                        }
                        Element element7 = new Element(m16382w.m16075c1(), c3239b.m16383x());
                        element7.mo16084i().m16143e(m16382w.mo16084i());
                        for (AbstractC3133j abstractC3133j : (AbstractC3133j[]) element.m16204o().toArray(new AbstractC3133j[0])) {
                            element7.m16082g0(abstractC3133j);
                        }
                        element.m16082g0(element7);
                        c3239b.m16375s0(m16382w);
                        c3239b.m16377t0(m16382w);
                        c3239b.m16343W(element, element7);
                    }
                }
                c3239b.m16375s0(m16382w);
                return true;
            }
            return true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:179:0x039c, code lost:
        
            if (r19.m16339R(r2).mo16164g("type").equalsIgnoreCase("hidden") == false) goto L210;
         */
        /* JADX WARN: Code restructure failed: missing block: B:254:0x050a, code lost:
        
            if (r19.m16328E("p") != false) goto L276;
         */
        /* JADX WARN: Code restructure failed: missing block: B:255:0x050c, code lost:
        
            r19.m16457h("p");
         */
        /* JADX WARN: Code restructure failed: missing block: B:282:0x058b, code lost:
        
            if (r19.m16328E("p") != false) goto L276;
         */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private boolean m16224g(org.jsoup.parser.Token r18, org.jsoup.parser.C3239b r19) {
            /*
                Method dump skipped, instructions count: 1928
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.C31577.m16224g(org.jsoup.parser.Token, org.jsoup.parser.b):boolean");
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        boolean anyOtherEndTag(org.jsoup.parser.Token r6, org.jsoup.parser.C3239b r7) {
            /*
                r5 = this;
                org.jsoup.parser.Token$g r6 = r6.m16229d()
                java.lang.String r6 = r6.f13933c
                java.util.ArrayList r0 = r7.m16326D()
                int r1 = r0.size()
                r2 = 1
                int r1 = r1 - r2
            L10:
                if (r1 < 0) goto L48
                java.lang.Object r3 = r0.get(r1)
                org.jsoup.nodes.Element r3 = (org.jsoup.nodes.Element) r3
                java.lang.String r4 = r3.m16062N0()
                boolean r4 = r4.equals(r6)
                if (r4 == 0) goto L3a
                r7.m16380v(r6)
                org.jsoup.nodes.Element r0 = r7.m16454a()
                java.lang.String r0 = r0.m16062N0()
                boolean r0 = r6.equals(r0)
                if (r0 != 0) goto L36
                r7.m16372r(r5)
            L36:
                r7.m16364m0(r6)
                goto L48
            L3a:
                boolean r3 = r7.m16350d0(r3)
                if (r3 == 0) goto L45
                r7.m16372r(r5)
                r6 = 0
                return r6
            L45:
                int r1 = r1 + (-1)
                goto L10
            L48:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.C31577.anyOtherEndTag(org.jsoup.parser.Token, org.jsoup.parser.b):boolean");
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            int i6 = C3160a.f13882a[token.f13921a.ordinal()];
            if (i6 == 1) {
                c3239b.m16338Q(token.m16227b());
            } else {
                if (i6 == 2) {
                    c3239b.m16372r(this);
                    return false;
                }
                if (i6 == 3) {
                    return m16224g(token, c3239b);
                }
                if (i6 == 4) {
                    return m16222e(token, c3239b);
                }
                if (i6 == 5) {
                    Token.C3164c m16226a = token.m16226a();
                    if (m16226a.m16241q().equals(HtmlTreeBuilderState.f13880c)) {
                        c3239b.m16372r(this);
                        return false;
                    }
                    if (c3239b.m16376t() && HtmlTreeBuilderState.m16216d(m16226a)) {
                        c3239b.m16373r0();
                        c3239b.m16337P(m16226a);
                    } else {
                        c3239b.m16373r0();
                        c3239b.m16337P(m16226a);
                        c3239b.m16374s(false);
                    }
                }
            }
            return true;
        }
    },
    Text { // from class: org.jsoup.parser.HtmlTreeBuilderState.8
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            if (token.m16232g()) {
                c3239b.m16337P(token.m16226a());
                return true;
            }
            if (token.m16235j()) {
                c3239b.m16372r(this);
                c3239b.m16360k0();
                c3239b.m16327D0(c3239b.m16359j0());
                return c3239b.mo16354g(token);
            }
            if (!token.m16236k()) {
                return true;
            }
            c3239b.m16360k0();
            c3239b.m16327D0(c3239b.m16359j0());
            return true;
        }
    },
    InTable { // from class: org.jsoup.parser.HtmlTreeBuilderState.9
        boolean anythingElse(Token token, C3239b c3239b) {
            c3239b.m16372r(this);
            if (!C3068b.m15328d(c3239b.m16454a().m16062N0(), C3161b.f13885C)) {
                return c3239b.m16367o0(token, HtmlTreeBuilderState.InBody);
            }
            c3239b.m16321A0(true);
            boolean m16367o0 = c3239b.m16367o0(token, HtmlTreeBuilderState.InBody);
            c3239b.m16321A0(false);
            return m16367o0;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            HtmlTreeBuilderState htmlTreeBuilderState;
            if (token.m16232g()) {
                c3239b.m16356h0();
                c3239b.m16353f0();
                c3239b.m16327D0(HtmlTreeBuilderState.InTableText);
                return c3239b.mo16354g(token);
            }
            if (token.m16233h()) {
                c3239b.m16338Q(token.m16227b());
                return true;
            }
            if (token.m16234i()) {
                c3239b.m16372r(this);
                return false;
            }
            if (!token.m16237l()) {
                if (!token.m16236k()) {
                    if (!token.m16235j()) {
                        return anythingElse(token, c3239b);
                    }
                    if (c3239b.m16454a().m16062N0().equals("html")) {
                        c3239b.m16372r(this);
                    }
                    return true;
                }
                String m16257D = token.m16229d().m16257D();
                if (!m16257D.equals("table")) {
                    if (!C3068b.m15328d(m16257D, C3161b.f13884B)) {
                        return anythingElse(token, c3239b);
                    }
                    c3239b.m16372r(this);
                    return false;
                }
                if (!c3239b.m16334M(m16257D)) {
                    c3239b.m16372r(this);
                    return false;
                }
                c3239b.m16364m0("table");
                c3239b.m16386y0();
                return true;
            }
            Token.C3169h m16230e = token.m16230e();
            String m16257D2 = m16230e.m16257D();
            if (m16257D2.equals("caption")) {
                c3239b.m16368p();
                c3239b.m16342U();
                c3239b.m16335N(m16230e);
                htmlTreeBuilderState = HtmlTreeBuilderState.InCaption;
            } else if (m16257D2.equals("colgroup")) {
                c3239b.m16368p();
                c3239b.m16335N(m16230e);
                htmlTreeBuilderState = HtmlTreeBuilderState.InColumnGroup;
            } else {
                if (m16257D2.equals("col")) {
                    c3239b.m16458i("colgroup");
                    return c3239b.mo16354g(token);
                }
                if (!C3068b.m15328d(m16257D2, C3161b.f13915u)) {
                    if (C3068b.m15328d(m16257D2, C3161b.f13916v)) {
                        c3239b.m16458i("tbody");
                        return c3239b.mo16354g(token);
                    }
                    if (m16257D2.equals("table")) {
                        c3239b.m16372r(this);
                        if (c3239b.m16457h("table")) {
                            return c3239b.mo16354g(token);
                        }
                    } else {
                        if (C3068b.m15328d(m16257D2, C3161b.f13917w)) {
                            return c3239b.m16367o0(token, HtmlTreeBuilderState.InHead);
                        }
                        if (m16257D2.equals("input")) {
                            if (!m16230e.f13940j.m16147m("type").equalsIgnoreCase("hidden")) {
                                return anythingElse(token, c3239b);
                            }
                            c3239b.m16339R(m16230e);
                        } else {
                            if (!m16257D2.equals("form")) {
                                return anythingElse(token, c3239b);
                            }
                            c3239b.m16372r(this);
                            if (c3239b.m16387z() != null) {
                                return false;
                            }
                            c3239b.m16340S(m16230e, false);
                        }
                    }
                    return true;
                }
                c3239b.m16368p();
                c3239b.m16335N(m16230e);
                htmlTreeBuilderState = HtmlTreeBuilderState.InTableBody;
            }
            c3239b.m16327D0(htmlTreeBuilderState);
            return true;
        }
    },
    InTableText { // from class: org.jsoup.parser.HtmlTreeBuilderState.10
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            if (token.f13921a == Token.TokenType.Character) {
                Token.C3164c m16226a = token.m16226a();
                if (m16226a.m16241q().equals(HtmlTreeBuilderState.f13880c)) {
                    c3239b.m16372r(this);
                    return false;
                }
                c3239b.m16324C().add(m16226a.m16241q());
                return true;
            }
            if (c3239b.m16324C().size() > 0) {
                for (String str : c3239b.m16324C()) {
                    if (HtmlTreeBuilderState.m16215c(str)) {
                        c3239b.m16337P(new Token.C3164c().m16240p(str));
                    } else {
                        c3239b.m16372r(this);
                        if (C3068b.m15328d(c3239b.m16454a().m16062N0(), C3161b.f13885C)) {
                            c3239b.m16321A0(true);
                            c3239b.m16367o0(new Token.C3164c().m16240p(str), HtmlTreeBuilderState.InBody);
                            c3239b.m16321A0(false);
                        } else {
                            c3239b.m16367o0(new Token.C3164c().m16240p(str), HtmlTreeBuilderState.InBody);
                        }
                    }
                }
                c3239b.m16356h0();
            }
            c3239b.m16327D0(c3239b.m16359j0());
            return c3239b.mo16354g(token);
        }
    },
    InCaption { // from class: org.jsoup.parser.HtmlTreeBuilderState.11
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            if (token.m16236k() && token.m16229d().m16257D().equals("caption")) {
                if (!c3239b.m16334M(token.m16229d().m16257D())) {
                    c3239b.m16372r(this);
                    return false;
                }
                c3239b.m16378u();
                if (!c3239b.m16454a().m16062N0().equals("caption")) {
                    c3239b.m16372r(this);
                }
                c3239b.m16364m0("caption");
                c3239b.m16363m();
                c3239b.m16327D0(HtmlTreeBuilderState.InTable);
                return true;
            }
            if ((token.m16237l() && C3068b.m15328d(token.m16230e().m16257D(), C3161b.f13883A)) || (token.m16236k() && token.m16229d().m16257D().equals("table"))) {
                c3239b.m16372r(this);
                if (c3239b.m16457h("caption")) {
                    return c3239b.mo16354g(token);
                }
                return true;
            }
            if (!token.m16236k() || !C3068b.m15328d(token.m16229d().m16257D(), C3161b.f13894L)) {
                return c3239b.m16367o0(token, HtmlTreeBuilderState.InBody);
            }
            c3239b.m16372r(this);
            return false;
        }
    },
    InColumnGroup { // from class: org.jsoup.parser.HtmlTreeBuilderState.12
        /* renamed from: e */
        private boolean m16217e(Token token, AbstractC3246i abstractC3246i) {
            if (abstractC3246i.m16457h("colgroup")) {
                return abstractC3246i.mo16354g(token);
            }
            return true;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            if (HtmlTreeBuilderState.m16216d(token)) {
                c3239b.m16337P(token.m16226a());
                return true;
            }
            int i6 = C3160a.f13882a[token.f13921a.ordinal()];
            if (i6 == 1) {
                c3239b.m16338Q(token.m16227b());
            } else if (i6 == 2) {
                c3239b.m16372r(this);
            } else if (i6 == 3) {
                Token.C3169h m16230e = token.m16230e();
                String m16257D = m16230e.m16257D();
                m16257D.hashCode();
                if (!m16257D.equals("col")) {
                    return !m16257D.equals("html") ? m16217e(token, c3239b) : c3239b.m16367o0(token, HtmlTreeBuilderState.InBody);
                }
                c3239b.m16339R(m16230e);
            } else {
                if (i6 != 4) {
                    if (i6 == 6 && c3239b.m16454a().m16062N0().equals("html")) {
                        return true;
                    }
                    return m16217e(token, c3239b);
                }
                if (!token.m16229d().f13933c.equals("colgroup")) {
                    return m16217e(token, c3239b);
                }
                if (c3239b.m16454a().m16062N0().equals("html")) {
                    c3239b.m16372r(this);
                    return false;
                }
                c3239b.m16360k0();
                c3239b.m16327D0(HtmlTreeBuilderState.InTable);
            }
            return true;
        }
    },
    InTableBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.13
        private boolean anythingElse(Token token, C3239b c3239b) {
            return c3239b.m16367o0(token, HtmlTreeBuilderState.InTable);
        }

        /* renamed from: e */
        private boolean m16218e(Token token, C3239b c3239b) {
            if (!c3239b.m16334M("tbody") && !c3239b.m16334M("thead") && !c3239b.m16330G("tfoot")) {
                c3239b.m16372r(this);
                return false;
            }
            c3239b.m16366o();
            c3239b.m16457h(c3239b.m16454a().m16062N0());
            return c3239b.mo16354g(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            HtmlTreeBuilderState htmlTreeBuilderState;
            int i6 = C3160a.f13882a[token.f13921a.ordinal()];
            if (i6 == 3) {
                Token.C3169h m16230e = token.m16230e();
                String m16257D = m16230e.m16257D();
                if (m16257D.equals("template")) {
                    c3239b.m16335N(m16230e);
                    return true;
                }
                if (!m16257D.equals("tr")) {
                    if (!C3068b.m15328d(m16257D, C3161b.f13918x)) {
                        return C3068b.m15328d(m16257D, C3161b.f13886D) ? m16218e(token, c3239b) : anythingElse(token, c3239b);
                    }
                    c3239b.m16372r(this);
                    c3239b.m16458i("tr");
                    return c3239b.mo16354g(m16230e);
                }
                c3239b.m16366o();
                c3239b.m16335N(m16230e);
                htmlTreeBuilderState = HtmlTreeBuilderState.InRow;
            } else {
                if (i6 != 4) {
                    return anythingElse(token, c3239b);
                }
                String m16257D2 = token.m16229d().m16257D();
                if (!C3068b.m15328d(m16257D2, C3161b.f13892J)) {
                    if (m16257D2.equals("table")) {
                        return m16218e(token, c3239b);
                    }
                    if (!C3068b.m15328d(m16257D2, C3161b.f13887E)) {
                        return anythingElse(token, c3239b);
                    }
                    c3239b.m16372r(this);
                    return false;
                }
                if (!c3239b.m16334M(m16257D2)) {
                    c3239b.m16372r(this);
                    return false;
                }
                c3239b.m16366o();
                c3239b.m16360k0();
                htmlTreeBuilderState = HtmlTreeBuilderState.InTable;
            }
            c3239b.m16327D0(htmlTreeBuilderState);
            return true;
        }
    },
    InRow { // from class: org.jsoup.parser.HtmlTreeBuilderState.14
        private boolean anythingElse(Token token, C3239b c3239b) {
            return c3239b.m16367o0(token, HtmlTreeBuilderState.InTable);
        }

        /* renamed from: e */
        private boolean m16219e(Token token, AbstractC3246i abstractC3246i) {
            if (abstractC3246i.m16457h("tr")) {
                return abstractC3246i.mo16354g(token);
            }
            return false;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            if (token.m16237l()) {
                Token.C3169h m16230e = token.m16230e();
                String m16257D = m16230e.m16257D();
                if (m16257D.equals("template")) {
                    c3239b.m16335N(m16230e);
                    return true;
                }
                if (!C3068b.m15328d(m16257D, C3161b.f13918x)) {
                    return C3068b.m15328d(m16257D, C3161b.f13888F) ? m16219e(token, c3239b) : anythingElse(token, c3239b);
                }
                c3239b.m16370q();
                c3239b.m16335N(m16230e);
                c3239b.m16327D0(HtmlTreeBuilderState.InCell);
                c3239b.m16342U();
                return true;
            }
            if (!token.m16236k()) {
                return anythingElse(token, c3239b);
            }
            String m16257D2 = token.m16229d().m16257D();
            if (m16257D2.equals("tr")) {
                if (!c3239b.m16334M(m16257D2)) {
                    c3239b.m16372r(this);
                    return false;
                }
                c3239b.m16370q();
                c3239b.m16360k0();
                c3239b.m16327D0(HtmlTreeBuilderState.InTableBody);
                return true;
            }
            if (m16257D2.equals("table")) {
                return m16219e(token, c3239b);
            }
            if (!C3068b.m15328d(m16257D2, C3161b.f13915u)) {
                if (!C3068b.m15328d(m16257D2, C3161b.f13889G)) {
                    return anythingElse(token, c3239b);
                }
                c3239b.m16372r(this);
                return false;
            }
            if (c3239b.m16334M(m16257D2)) {
                c3239b.m16457h("tr");
                return c3239b.mo16354g(token);
            }
            c3239b.m16372r(this);
            return false;
        }
    },
    InCell { // from class: org.jsoup.parser.HtmlTreeBuilderState.15
        private boolean anythingElse(Token token, C3239b c3239b) {
            return c3239b.m16367o0(token, HtmlTreeBuilderState.InBody);
        }

        /* renamed from: e */
        private void m16220e(C3239b c3239b) {
            c3239b.m16457h(c3239b.m16334M("td") ? "td" : "th");
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            if (token.m16236k()) {
                String m16257D = token.m16229d().m16257D();
                if (C3068b.m15328d(m16257D, C3161b.f13918x)) {
                    if (!c3239b.m16334M(m16257D)) {
                        c3239b.m16372r(this);
                        c3239b.m16327D0(HtmlTreeBuilderState.InRow);
                        return false;
                    }
                    c3239b.m16378u();
                    if (!c3239b.m16454a().m16062N0().equals(m16257D)) {
                        c3239b.m16372r(this);
                    }
                    c3239b.m16364m0(m16257D);
                    c3239b.m16363m();
                    c3239b.m16327D0(HtmlTreeBuilderState.InRow);
                    return true;
                }
                if (C3068b.m15328d(m16257D, C3161b.f13919y)) {
                    c3239b.m16372r(this);
                    return false;
                }
                if (!C3068b.m15328d(m16257D, C3161b.f13920z)) {
                    return anythingElse(token, c3239b);
                }
                if (!c3239b.m16334M(m16257D)) {
                    c3239b.m16372r(this);
                    return false;
                }
            } else {
                if (!token.m16237l() || !C3068b.m15328d(token.m16230e().m16257D(), C3161b.f13883A)) {
                    return anythingElse(token, c3239b);
                }
                if (!c3239b.m16334M("td") && !c3239b.m16334M("th")) {
                    c3239b.m16372r(this);
                    return false;
                }
            }
            m16220e(c3239b);
            return c3239b.mo16354g(token);
        }
    },
    InSelect { // from class: org.jsoup.parser.HtmlTreeBuilderState.16
        private boolean anythingElse(Token token, C3239b c3239b) {
            c3239b.m16372r(this);
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:37:0x00b9, code lost:
        
            if (r10.m16454a().m16062N0().equals("optgroup") != false) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00dc, code lost:
        
            r10.m16360k0();
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00da, code lost:
        
            if (r10.m16454a().m16062N0().equals("option") != false) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
        
            if (r10.m16454a().m16062N0().equals("html") == false) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
        
            r10.m16372r(r8);
         */
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        boolean process(org.jsoup.parser.Token r9, org.jsoup.parser.C3239b r10) {
            /*
                Method dump skipped, instructions count: 426
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.C314416.process(org.jsoup.parser.Token, org.jsoup.parser.b):boolean");
        }
    },
    InSelectInTable { // from class: org.jsoup.parser.HtmlTreeBuilderState.17
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            if (token.m16237l() && C3068b.m15328d(token.m16230e().m16257D(), C3161b.f13891I)) {
                c3239b.m16372r(this);
                c3239b.m16457h("select");
                return c3239b.mo16354g(token);
            }
            if (!token.m16236k() || !C3068b.m15328d(token.m16229d().m16257D(), C3161b.f13891I)) {
                return c3239b.m16367o0(token, HtmlTreeBuilderState.InSelect);
            }
            c3239b.m16372r(this);
            if (!c3239b.m16334M(token.m16229d().m16257D())) {
                return false;
            }
            c3239b.m16457h("select");
            return c3239b.mo16354g(token);
        }
    },
    AfterBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.18
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            if (HtmlTreeBuilderState.m16216d(token)) {
                c3239b.m16337P(token.m16226a());
                return true;
            }
            if (token.m16233h()) {
                c3239b.m16338Q(token.m16227b());
                return true;
            }
            if (token.m16234i()) {
                c3239b.m16372r(this);
                return false;
            }
            if (token.m16237l() && token.m16230e().m16257D().equals("html")) {
                return c3239b.m16367o0(token, HtmlTreeBuilderState.InBody);
            }
            if (token.m16236k() && token.m16229d().m16257D().equals("html")) {
                if (c3239b.m16346a0()) {
                    c3239b.m16372r(this);
                    return false;
                }
                c3239b.m16327D0(HtmlTreeBuilderState.AfterAfterBody);
                return true;
            }
            if (token.m16235j()) {
                return true;
            }
            c3239b.m16372r(this);
            c3239b.m16327D0(HtmlTreeBuilderState.InBody);
            return c3239b.mo16354g(token);
        }
    },
    InFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.19
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            Token.C3169h m16230e;
            HtmlTreeBuilderState htmlTreeBuilderState;
            if (HtmlTreeBuilderState.m16216d(token)) {
                c3239b.m16337P(token.m16226a());
            } else if (token.m16233h()) {
                c3239b.m16338Q(token.m16227b());
            } else {
                if (token.m16234i()) {
                    c3239b.m16372r(this);
                    return false;
                }
                if (token.m16237l()) {
                    m16230e = token.m16230e();
                    String m16257D = m16230e.m16257D();
                    m16257D.hashCode();
                    switch (m16257D) {
                        case "frameset":
                            c3239b.m16335N(m16230e);
                            break;
                        case "html":
                            htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                            break;
                        case "frame":
                            c3239b.m16339R(m16230e);
                            break;
                        case "noframes":
                            htmlTreeBuilderState = HtmlTreeBuilderState.InHead;
                            break;
                        default:
                            c3239b.m16372r(this);
                            break;
                    }
                    return false;
                }
                if (token.m16236k() && token.m16229d().m16257D().equals("frameset")) {
                    if (c3239b.m16454a().m16062N0().equals("html")) {
                        c3239b.m16372r(this);
                        return false;
                    }
                    c3239b.m16360k0();
                    if (!c3239b.m16346a0() && !c3239b.m16454a().m16062N0().equals("frameset")) {
                        c3239b.m16327D0(HtmlTreeBuilderState.AfterFrameset);
                    }
                } else {
                    if (!token.m16235j()) {
                        c3239b.m16372r(this);
                        return false;
                    }
                    if (!c3239b.m16454a().m16062N0().equals("html")) {
                        c3239b.m16372r(this);
                    }
                }
            }
            return true;
        }
    },
    AfterFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.20
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            HtmlTreeBuilderState htmlTreeBuilderState;
            if (HtmlTreeBuilderState.m16216d(token)) {
                c3239b.m16337P(token.m16226a());
                return true;
            }
            if (token.m16233h()) {
                c3239b.m16338Q(token.m16227b());
                return true;
            }
            if (token.m16234i()) {
                c3239b.m16372r(this);
                return false;
            }
            if (token.m16237l() && token.m16230e().m16257D().equals("html")) {
                htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
            } else {
                if (token.m16236k() && token.m16229d().m16257D().equals("html")) {
                    c3239b.m16327D0(HtmlTreeBuilderState.AfterAfterFrameset);
                    return true;
                }
                if (!token.m16237l() || !token.m16230e().m16257D().equals("noframes")) {
                    if (token.m16235j()) {
                        return true;
                    }
                    c3239b.m16372r(this);
                    return false;
                }
                htmlTreeBuilderState = HtmlTreeBuilderState.InHead;
            }
            return c3239b.m16367o0(token, htmlTreeBuilderState);
        }
    },
    AfterAfterBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.21
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            if (token.m16233h()) {
                c3239b.m16338Q(token.m16227b());
                return true;
            }
            if (token.m16234i() || (token.m16237l() && token.m16230e().m16257D().equals("html"))) {
                return c3239b.m16367o0(token, HtmlTreeBuilderState.InBody);
            }
            if (HtmlTreeBuilderState.m16216d(token)) {
                Element m16364m0 = c3239b.m16364m0("html");
                c3239b.m16337P(token.m16226a());
                c3239b.f14023e.add(m16364m0);
                c3239b.f14023e.add(m16364m0.m16073a1("body"));
                return true;
            }
            if (token.m16235j()) {
                return true;
            }
            c3239b.m16372r(this);
            c3239b.m16327D0(HtmlTreeBuilderState.InBody);
            return c3239b.mo16354g(token);
        }
    },
    AfterAfterFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.22
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            if (token.m16233h()) {
                c3239b.m16338Q(token.m16227b());
                return true;
            }
            if (token.m16234i() || HtmlTreeBuilderState.m16216d(token) || (token.m16237l() && token.m16230e().m16257D().equals("html"))) {
                return c3239b.m16367o0(token, HtmlTreeBuilderState.InBody);
            }
            if (token.m16235j()) {
                return true;
            }
            if (token.m16237l() && token.m16230e().m16257D().equals("noframes")) {
                return c3239b.m16367o0(token, HtmlTreeBuilderState.InHead);
            }
            c3239b.m16372r(this);
            return false;
        }
    },
    ForeignContent { // from class: org.jsoup.parser.HtmlTreeBuilderState.23
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C3239b c3239b) {
            return true;
        }
    };


    /* renamed from: c */
    private static final String f13880c = String.valueOf((char) 0);

    /* renamed from: org.jsoup.parser.HtmlTreeBuilderState$a */
    static /* synthetic */ class C3160a {

        /* renamed from: a */
        static final /* synthetic */ int[] f13882a;

        static {
            int[] iArr = new int[Token.TokenType.values().length];
            f13882a = iArr;
            try {
                iArr[Token.TokenType.Comment.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13882a[Token.TokenType.Doctype.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13882a[Token.TokenType.StartTag.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13882a[Token.TokenType.EndTag.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13882a[Token.TokenType.Character.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13882a[Token.TokenType.EOF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: org.jsoup.parser.HtmlTreeBuilderState$b */
    static final class C3161b {

        /* renamed from: a */
        static final String[] f13895a = {"base", "basefont", "bgsound", "command", "link"};

        /* renamed from: b */
        static final String[] f13896b = {"noframes", "style"};

        /* renamed from: c */
        static final String[] f13897c = {"body", "br", "html"};

        /* renamed from: d */
        static final String[] f13898d = {"body", "html"};

        /* renamed from: e */
        static final String[] f13899e = {"body", "br", "head", "html"};

        /* renamed from: f */
        static final String[] f13900f = {"basefont", "bgsound", "link", "meta", "noframes", "style"};

        /* renamed from: g */
        static final String[] f13901g = {"base", "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "title"};

        /* renamed from: h */
        static final String[] f13902h = {"address", "article", "aside", "blockquote", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", "summary", "ul"};

        /* renamed from: i */
        static final String[] f13903i = {"h1", "h2", "h3", "h4", "h5", "h6"};

        /* renamed from: j */
        static final String[] f13904j = {"address", "div", "p"};

        /* renamed from: k */
        static final String[] f13905k = {"dd", "dt"};

        /* renamed from: l */
        static final String[] f13906l = {"b", "big", "code", "em", "font", "i", "s", "small", "strike", "strong", "tt", "u"};

        /* renamed from: m */
        static final String[] f13907m = {"applet", "marquee", "object"};

        /* renamed from: n */
        static final String[] f13908n = {"area", "br", "embed", "img", "keygen", "wbr"};

        /* renamed from: o */
        static final String[] f13909o = {"param", "source", "track"};

        /* renamed from: p */
        static final String[] f13910p = {"action", "name", "prompt"};

        /* renamed from: q */
        static final String[] f13911q = {"caption", "col", "colgroup", "frame", "head", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* renamed from: r */
        static final String[] f13912r = {"address", "article", "aside", "blockquote", "button", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};

        /* renamed from: s */
        static final String[] f13913s = {"a", "b", "big", "code", "em", "font", "i", "nobr", "s", "small", "strike", "strong", "tt", "u"};

        /* renamed from: t */
        static final String[] f13914t = {"table", "tbody", "tfoot", "thead", "tr"};

        /* renamed from: u */
        static final String[] f13915u = {"tbody", "tfoot", "thead"};

        /* renamed from: v */
        static final String[] f13916v = {"td", "th", "tr"};

        /* renamed from: w */
        static final String[] f13917w = {"script", "style"};

        /* renamed from: x */
        static final String[] f13918x = {"td", "th"};

        /* renamed from: y */
        static final String[] f13919y = {"body", "caption", "col", "colgroup", "html"};

        /* renamed from: z */
        static final String[] f13920z = {"table", "tbody", "tfoot", "thead", "tr"};

        /* renamed from: A */
        static final String[] f13883A = {"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* renamed from: B */
        static final String[] f13884B = {"body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* renamed from: C */
        static final String[] f13885C = {"table", "tbody", "tfoot", "thead", "tr"};

        /* renamed from: D */
        static final String[] f13886D = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};

        /* renamed from: E */
        static final String[] f13887E = {"body", "caption", "col", "colgroup", "html", "td", "th", "tr"};

        /* renamed from: F */
        static final String[] f13888F = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};

        /* renamed from: G */
        static final String[] f13889G = {"body", "caption", "col", "colgroup", "html", "td", "th"};

        /* renamed from: H */
        static final String[] f13890H = {"input", "keygen", "textarea"};

        /* renamed from: I */
        static final String[] f13891I = {"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* renamed from: J */
        static final String[] f13892J = {"tbody", "tfoot", "thead"};

        /* renamed from: K */
        static final String[] f13893K = {"head", "noscript"};

        /* renamed from: L */
        static final String[] f13894L = {"body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m16213a(Token.C3169h c3169h, C3239b c3239b) {
        c3239b.f14021c.m16453v(TokeniserState.Rawtext);
        c3239b.m16353f0();
        c3239b.m16327D0(Text);
        c3239b.m16335N(c3169h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m16214b(Token.C3169h c3169h, C3239b c3239b) {
        c3239b.f14021c.m16453v(TokeniserState.Rcdata);
        c3239b.m16353f0();
        c3239b.m16327D0(Text);
        c3239b.m16335N(c3169h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static boolean m16215c(String str) {
        return C3068b.m15330f(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static boolean m16216d(Token token) {
        if (token.m16232g()) {
            return C3068b.m15330f(token.m16226a().m16241q());
        }
        return false;
    }

    abstract boolean process(Token token, C3239b c3239b);
}
