package androidx.vectordrawable.graphics.drawable;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* renamed from: androidx.vectordrawable.graphics.drawable.b */
/* loaded from: classes.dex */
public abstract class AbstractC1237b {

    /* renamed from: a */
    Animatable2.AnimationCallback f5629a;

    /* renamed from: androidx.vectordrawable.graphics.drawable.b$a */
    class a extends Animatable2.AnimationCallback {
        a() {
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationEnd(Drawable drawable) {
            AbstractC1237b.this.mo7029b(drawable);
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationStart(Drawable drawable) {
            AbstractC1237b.this.mo7030c(drawable);
        }
    }

    /* renamed from: a */
    Animatable2.AnimationCallback m7028a() {
        if (this.f5629a == null) {
            this.f5629a = new a();
        }
        return this.f5629a;
    }

    /* renamed from: b */
    public void mo7029b(Drawable drawable) {
    }

    /* renamed from: c */
    public void mo7030c(Drawable drawable) {
    }
}
