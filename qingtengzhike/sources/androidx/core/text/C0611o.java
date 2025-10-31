package androidx.core.text;

import android.os.Build;
import android.os.LocaleList;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import androidx.core.util.C0617c;

/* renamed from: androidx.core.text.o */
/* loaded from: classes.dex */
public class C0611o implements Spannable {

    /* renamed from: h */
    private static final Object f3307h = new Object();

    /* renamed from: c */
    private final Spannable f3308c;

    /* renamed from: f */
    private final a f3309f;

    /* renamed from: g */
    private final PrecomputedText f3310g;

    /* renamed from: androidx.core.text.o$a */
    public static final class a {

        /* renamed from: a */
        private final TextPaint f3311a;

        /* renamed from: b */
        private final TextDirectionHeuristic f3312b;

        /* renamed from: c */
        private final int f3313c;

        /* renamed from: d */
        private final int f3314d;

        /* renamed from: e */
        final PrecomputedText.Params f3315e;

        /* renamed from: androidx.core.text.o$a$a, reason: collision with other inner class name */
        public static class C3514a {

            /* renamed from: a */
            private final TextPaint f3316a;

            /* renamed from: b */
            private TextDirectionHeuristic f3317b;

            /* renamed from: c */
            private int f3318c;

            /* renamed from: d */
            private int f3319d;

            public C3514a(TextPaint textPaint) {
                this.f3316a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f3318c = 1;
                    this.f3319d = 1;
                } else {
                    this.f3319d = 0;
                    this.f3318c = 0;
                }
                this.f3317b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            }

            /* renamed from: a */
            public a m3337a() {
                return new a(this.f3316a, this.f3317b, this.f3318c, this.f3319d);
            }

            /* renamed from: b */
            public C3514a m3338b(int i6) {
                this.f3318c = i6;
                return this;
            }

            /* renamed from: c */
            public C3514a m3339c(int i6) {
                this.f3319d = i6;
                return this;
            }

            /* renamed from: d */
            public C3514a m3340d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f3317b = textDirectionHeuristic;
                return this;
            }
        }

        public a(PrecomputedText.Params params) {
            TextPaint textPaint;
            TextDirectionHeuristic textDirection;
            int breakStrategy;
            int hyphenationFrequency;
            textPaint = params.getTextPaint();
            this.f3311a = textPaint;
            textDirection = params.getTextDirection();
            this.f3312b = textDirection;
            breakStrategy = params.getBreakStrategy();
            this.f3313c = breakStrategy;
            hyphenationFrequency = params.getHyphenationFrequency();
            this.f3314d = hyphenationFrequency;
            this.f3315e = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i6, int i7) {
            PrecomputedText.Params params;
            PrecomputedText.Params.Builder breakStrategy;
            PrecomputedText.Params.Builder hyphenationFrequency;
            PrecomputedText.Params.Builder textDirection;
            if (Build.VERSION.SDK_INT >= 29) {
                breakStrategy = new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i6);
                hyphenationFrequency = breakStrategy.setHyphenationFrequency(i7);
                textDirection = hyphenationFrequency.setTextDirection(textDirectionHeuristic);
                params = textDirection.build();
            } else {
                params = null;
            }
            this.f3315e = params;
            this.f3311a = textPaint;
            this.f3312b = textDirectionHeuristic;
            this.f3313c = i6;
            this.f3314d = i7;
        }

        /* renamed from: a */
        public boolean m3332a(a aVar) {
            LocaleList textLocales;
            LocaleList textLocales2;
            boolean equals;
            int i6 = Build.VERSION.SDK_INT;
            if ((i6 >= 23 && (this.f3313c != aVar.m3333b() || this.f3314d != aVar.m3334c())) || this.f3311a.getTextSize() != aVar.m3336e().getTextSize() || this.f3311a.getTextScaleX() != aVar.m3336e().getTextScaleX() || this.f3311a.getTextSkewX() != aVar.m3336e().getTextSkewX() || this.f3311a.getLetterSpacing() != aVar.m3336e().getLetterSpacing() || !TextUtils.equals(this.f3311a.getFontFeatureSettings(), aVar.m3336e().getFontFeatureSettings()) || this.f3311a.getFlags() != aVar.m3336e().getFlags()) {
                return false;
            }
            if (i6 >= 24) {
                textLocales = this.f3311a.getTextLocales();
                textLocales2 = aVar.m3336e().getTextLocales();
                equals = textLocales.equals(textLocales2);
                if (!equals) {
                    return false;
                }
            } else if (!this.f3311a.getTextLocale().equals(aVar.m3336e().getTextLocale())) {
                return false;
            }
            return this.f3311a.getTypeface() == null ? aVar.m3336e().getTypeface() == null : this.f3311a.getTypeface().equals(aVar.m3336e().getTypeface());
        }

        /* renamed from: b */
        public int m3333b() {
            return this.f3313c;
        }

        /* renamed from: c */
        public int m3334c() {
            return this.f3314d;
        }

        /* renamed from: d */
        public TextDirectionHeuristic m3335d() {
            return this.f3312b;
        }

        /* renamed from: e */
        public TextPaint m3336e() {
            return this.f3311a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m3332a(aVar) && this.f3312b == aVar.m3335d();
        }

        public int hashCode() {
            LocaleList textLocales;
            if (Build.VERSION.SDK_INT < 24) {
                return C0617c.m3350b(Float.valueOf(this.f3311a.getTextSize()), Float.valueOf(this.f3311a.getTextScaleX()), Float.valueOf(this.f3311a.getTextSkewX()), Float.valueOf(this.f3311a.getLetterSpacing()), Integer.valueOf(this.f3311a.getFlags()), this.f3311a.getTextLocale(), this.f3311a.getTypeface(), Boolean.valueOf(this.f3311a.isElegantTextHeight()), this.f3312b, Integer.valueOf(this.f3313c), Integer.valueOf(this.f3314d));
            }
            textLocales = this.f3311a.getTextLocales();
            return C0617c.m3350b(Float.valueOf(this.f3311a.getTextSize()), Float.valueOf(this.f3311a.getTextScaleX()), Float.valueOf(this.f3311a.getTextSkewX()), Float.valueOf(this.f3311a.getLetterSpacing()), Integer.valueOf(this.f3311a.getFlags()), textLocales, this.f3311a.getTypeface(), Boolean.valueOf(this.f3311a.isElegantTextHeight()), this.f3312b, Integer.valueOf(this.f3313c), Integer.valueOf(this.f3314d));
        }

        public String toString() {
            StringBuilder sb;
            Object textLocale;
            String fontVariationSettings;
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f3311a.getTextSize());
            sb2.append(", textScaleX=" + this.f3311a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f3311a.getTextSkewX());
            int i6 = Build.VERSION.SDK_INT;
            sb2.append(", letterSpacing=" + this.f3311a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f3311a.isElegantTextHeight());
            if (i6 >= 24) {
                sb = new StringBuilder();
                sb.append(", textLocale=");
                textLocale = this.f3311a.getTextLocales();
            } else {
                sb = new StringBuilder();
                sb.append(", textLocale=");
                textLocale = this.f3311a.getTextLocale();
            }
            sb.append(textLocale);
            sb2.append(sb.toString());
            sb2.append(", typeface=" + this.f3311a.getTypeface());
            if (i6 >= 26) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(", variationSettings=");
                fontVariationSettings = this.f3311a.getFontVariationSettings();
                sb3.append(fontVariationSettings);
                sb2.append(sb3.toString());
            }
            sb2.append(", textDir=" + this.f3312b);
            sb2.append(", breakStrategy=" + this.f3313c);
            sb2.append(", hyphenationFrequency=" + this.f3314d);
            sb2.append("}");
            return sb2.toString();
        }
    }

    /* renamed from: a */
    public a m3330a() {
        return this.f3309f;
    }

    /* renamed from: b */
    public PrecomputedText m3331b() {
        Spannable spannable = this.f3308c;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i6) {
        return this.f3308c.charAt(i6);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f3308c.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f3308c.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f3308c.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i6, int i7, Class<T> cls) {
        Object[] spans;
        if (Build.VERSION.SDK_INT < 29) {
            return (T[]) this.f3308c.getSpans(i6, i7, cls);
        }
        spans = this.f3310g.getSpans(i6, i7, cls);
        return (T[]) spans;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f3308c.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i6, int i7, Class cls) {
        return this.f3308c.nextSpanTransition(i6, i7, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f3310g.removeSpan(obj);
        } else {
            this.f3308c.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i6, int i7, int i8) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f3310g.setSpan(obj, i6, i7, i8);
        } else {
            this.f3308c.setSpan(obj, i6, i7, i8);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i6, int i7) {
        return this.f3308c.subSequence(i6, i7);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f3308c.toString();
    }
}
