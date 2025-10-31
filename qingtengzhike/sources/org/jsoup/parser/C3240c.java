package org.jsoup.parser;

/* renamed from: org.jsoup.parser.c */
/* loaded from: classes.dex */
public class C3240c {

    /* renamed from: a */
    private int f13972a;

    /* renamed from: b */
    private String f13973b;

    C3240c(int i6, String str) {
        this.f13972a = i6;
        this.f13973b = str;
    }

    C3240c(int i6, String str, Object... objArr) {
        this.f13973b = String.format(str, objArr);
        this.f13972a = i6;
    }

    public String toString() {
        return this.f13972a + ": " + this.f13973b;
    }
}
