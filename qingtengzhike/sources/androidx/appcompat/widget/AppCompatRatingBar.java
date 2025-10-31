package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import p014c.C1358a;

/* loaded from: classes.dex */
public class AppCompatRatingBar extends RatingBar {

    /* renamed from: c */
    private final C0278e0 f1028c;

    public AppCompatRatingBar(Context context) {
        this(context, null);
    }

    public AppCompatRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1358a.ratingBarStyle);
    }

    public AppCompatRatingBar(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        C0292h2.m1272a(this, getContext());
        C0278e0 c0278e0 = new C0278e0(this);
        this.f1028c = c0278e0;
        c0278e0.mo1194c(attributeSet, i6);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        Bitmap m1193b = this.f1028c.m1193b();
        if (m1193b != null) {
            setMeasuredDimension(View.resolveSizeAndState(m1193b.getWidth() * getNumStars(), i6, 0), getMeasuredHeight());
        }
    }
}
