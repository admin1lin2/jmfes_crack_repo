package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.AbstractC0148b;
import p014c.C1367j;

/* loaded from: classes.dex */
public abstract class ActionBar {

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f244a;

        public LayoutParams(int i6, int i7) {
            super(i6, i7);
            this.f244a = 8388627;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f244a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1367j.ActionBarLayout);
            this.f244a = obtainStyledAttributes.getInt(C1367j.ActionBarLayout_android_layout_gravity, 0);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f244a = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f244a = 0;
            this.f244a = layoutParams.f244a;
        }
    }

    /* renamed from: androidx.appcompat.app.ActionBar$a */
    public interface InterfaceC0098a {
        void onMenuVisibilityChanged(boolean z5);
    }

    @Deprecated
    /* renamed from: androidx.appcompat.app.ActionBar$b */
    public static abstract class AbstractC0099b {
        /* renamed from: a */
        public abstract CharSequence m273a();

        /* renamed from: b */
        public abstract View m274b();

        /* renamed from: c */
        public abstract Drawable m275c();

        /* renamed from: d */
        public abstract CharSequence m276d();

        /* renamed from: e */
        public abstract void m277e();
    }

    /* renamed from: g */
    public boolean m254g() {
        return false;
    }

    /* renamed from: h */
    public abstract boolean mo255h();

    /* renamed from: i */
    public abstract void mo256i(boolean z5);

    /* renamed from: j */
    public abstract int mo257j();

    /* renamed from: k */
    public abstract Context mo258k();

    /* renamed from: l */
    public boolean m259l() {
        return false;
    }

    /* renamed from: m */
    public abstract void mo260m(Configuration configuration);

    /* renamed from: n */
    void m261n() {
    }

    /* renamed from: o */
    public abstract boolean mo262o(int i6, KeyEvent keyEvent);

    /* renamed from: p */
    public boolean m263p(KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: q */
    public boolean m264q() {
        return false;
    }

    /* renamed from: r */
    public abstract void mo265r(boolean z5);

    /* renamed from: s */
    public abstract void mo266s(boolean z5);

    /* renamed from: t */
    public abstract void mo267t(int i6);

    /* renamed from: u */
    public abstract void mo268u(Drawable drawable);

    /* renamed from: v */
    public abstract void mo269v(boolean z5);

    /* renamed from: w */
    public abstract void mo270w(CharSequence charSequence);

    /* renamed from: x */
    public abstract void mo271x(CharSequence charSequence);

    /* renamed from: y */
    public abstract AbstractC0148b mo272y(AbstractC0148b.a aVar);
}
