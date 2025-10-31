package androidx.emoji2.text;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.core.text.C0611o;
import java.util.stream.IntStream;

/* renamed from: androidx.emoji2.text.r */
/* loaded from: classes.dex */
class C0865r implements Spannable {

    /* renamed from: c */
    private boolean f3746c = false;

    /* renamed from: f */
    private Spannable f3747f;

    /* renamed from: androidx.emoji2.text.r$a */
    private static class a {
        /* renamed from: a */
        static IntStream m4533a(CharSequence charSequence) {
            IntStream chars;
            chars = charSequence.chars();
            return chars;
        }

        /* renamed from: b */
        static IntStream m4534b(CharSequence charSequence) {
            IntStream codePoints;
            codePoints = charSequence.codePoints();
            return codePoints;
        }
    }

    /* renamed from: androidx.emoji2.text.r$b */
    static class b {
        b() {
        }

        /* renamed from: a */
        boolean mo4535a(CharSequence charSequence) {
            return charSequence instanceof C0611o;
        }
    }

    /* renamed from: androidx.emoji2.text.r$c */
    static class c extends b {
        c() {
        }

        @Override // androidx.emoji2.text.C0865r.b
        /* renamed from: a */
        boolean mo4535a(CharSequence charSequence) {
            return (charSequence instanceof PrecomputedText) || (charSequence instanceof C0611o);
        }
    }

    C0865r(Spannable spannable) {
        this.f3747f = spannable;
    }

    C0865r(CharSequence charSequence) {
        this.f3747f = new SpannableString(charSequence);
    }

    /* renamed from: a */
    private void m4530a() {
        Spannable spannable = this.f3747f;
        if (!this.f3746c && m4531c().mo4535a(spannable)) {
            this.f3747f = new SpannableString(spannable);
        }
        this.f3746c = true;
    }

    /* renamed from: c */
    static b m4531c() {
        return Build.VERSION.SDK_INT < 28 ? new b() : new c();
    }

    /* renamed from: b */
    Spannable m4532b() {
        return this.f3747f;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i6) {
        return this.f3747f.charAt(i6);
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return a.m4533a(this.f3747f);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return a.m4534b(this.f3747f);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f3747f.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f3747f.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f3747f.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i6, int i7, Class<T> cls) {
        return (T[]) this.f3747f.getSpans(i6, i7, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f3747f.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i6, int i7, Class cls) {
        return this.f3747f.nextSpanTransition(i6, i7, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        m4530a();
        this.f3747f.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i6, int i7, int i8) {
        m4530a();
        this.f3747f.setSpan(obj, i6, i7, i8);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i6, int i7) {
        return this.f3747f.subSequence(i6, i7);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f3747f.toString();
    }
}
