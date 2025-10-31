package org.jsoup.parser;

import org.jsoup.nodes.C3125b;
import p105o5.C3067a;

/* renamed from: org.jsoup.parser.d */
/* loaded from: classes.dex */
public class C3241d {

    /* renamed from: c */
    public static final C3241d f13974c = new C3241d(false, false);

    /* renamed from: d */
    public static final C3241d f13975d = new C3241d(true, true);

    /* renamed from: a */
    private final boolean f13976a;

    /* renamed from: b */
    private final boolean f13977b;

    public C3241d(boolean z5, boolean z6) {
        this.f13976a = z5;
        this.f13977b = z6;
    }

    /* renamed from: a */
    public String m16389a(String str) {
        String trim = str.trim();
        return !this.f13977b ? C3067a.m15322a(trim) : trim;
    }

    /* renamed from: b */
    C3125b m16390b(C3125b c3125b) {
        if (c3125b != null && !this.f13977b) {
            c3125b.m16154w();
        }
        return c3125b;
    }

    /* renamed from: c */
    public String m16391c(String str) {
        String trim = str.trim();
        return !this.f13976a ? C3067a.m15322a(trim) : trim;
    }

    /* renamed from: d */
    public boolean m16392d() {
        return this.f13977b;
    }

    /* renamed from: e */
    public boolean m16393e() {
        return this.f13976a;
    }
}
