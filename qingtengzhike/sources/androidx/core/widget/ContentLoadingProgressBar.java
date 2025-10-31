package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* renamed from: c */
    long f3510c;

    /* renamed from: f */
    boolean f3511f;

    /* renamed from: g */
    boolean f3512g;

    /* renamed from: h */
    boolean f3513h;

    /* renamed from: i */
    private final Runnable f3514i;

    /* renamed from: j */
    private final Runnable f3515j;

    public ContentLoadingProgressBar(Context context) {
        this(context, null);
    }

    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f3510c = -1L;
        this.f3511f = false;
        this.f3512g = false;
        this.f3513h = false;
        this.f3514i = new Runnable() { // from class: androidx.core.widget.f
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar.this.m4127c();
            }
        };
        this.f3515j = new Runnable() { // from class: androidx.core.widget.g
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar.this.m4128d();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m4127c() {
        this.f3511f = false;
        this.f3510c = -1L;
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m4128d() {
        this.f3512g = false;
        if (this.f3513h) {
            return;
        }
        this.f3510c = System.currentTimeMillis();
        setVisibility(0);
    }

    /* renamed from: e */
    private void m4129e() {
        removeCallbacks(this.f3514i);
        removeCallbacks(this.f3515j);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m4129e();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m4129e();
    }
}
