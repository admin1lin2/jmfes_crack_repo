package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;

/* renamed from: androidx.emoji2.text.o */
/* loaded from: classes.dex */
public final class C0862o extends AbstractC0856i {

    /* renamed from: j */
    private static Paint f3745j;

    public C0862o(C0854g c0854g) {
        super(c0854g);
    }

    /* renamed from: c */
    private static Paint m4527c() {
        if (f3745j == null) {
            TextPaint textPaint = new TextPaint();
            f3745j = textPaint;
            textPaint.setColor(C0852e.m4429b().m4436c());
            f3745j.setStyle(Paint.Style.FILL);
        }
        return f3745j;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i6, int i7, float f6, int i8, int i9, int i10, Paint paint) {
        if (C0852e.m4429b().m4438i()) {
            canvas.drawRect(f6, i8, f6 + m4486b(), i10, m4527c());
        }
        m4485a().m4457a(canvas, f6, i9, paint);
    }
}
