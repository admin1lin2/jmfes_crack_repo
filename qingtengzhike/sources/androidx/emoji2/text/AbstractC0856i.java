package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.core.util.C0622h;

/* renamed from: androidx.emoji2.text.i */
/* loaded from: classes.dex */
public abstract class AbstractC0856i extends ReplacementSpan {

    /* renamed from: f */
    private final C0854g f3716f;

    /* renamed from: c */
    private final Paint.FontMetricsInt f3715c = new Paint.FontMetricsInt();

    /* renamed from: g */
    private short f3717g = -1;

    /* renamed from: h */
    private short f3718h = -1;

    /* renamed from: i */
    private float f3719i = 1.0f;

    AbstractC0856i(C0854g c0854g) {
        C0622h.m3362g(c0854g, "metadata cannot be null");
        this.f3716f = c0854g;
    }

    /* renamed from: a */
    public final C0854g m4485a() {
        return this.f3716f;
    }

    /* renamed from: b */
    final int m4486b() {
        return this.f3717g;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f3715c);
        Paint.FontMetricsInt fontMetricsInt2 = this.f3715c;
        this.f3719i = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f3716f.m4461e();
        this.f3718h = (short) (this.f3716f.m4461e() * this.f3719i);
        short m4464i = (short) (this.f3716f.m4464i() * this.f3719i);
        this.f3717g = m4464i;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f3715c;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return m4464i;
    }
}
