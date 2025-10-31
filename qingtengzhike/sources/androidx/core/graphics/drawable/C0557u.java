package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* renamed from: androidx.core.graphics.drawable.u */
/* loaded from: classes.dex */
final class C0557u extends Drawable.ConstantState {

    /* renamed from: a */
    int f3201a;

    /* renamed from: b */
    Drawable.ConstantState f3202b;

    /* renamed from: c */
    ColorStateList f3203c;

    /* renamed from: d */
    PorterDuff.Mode f3204d;

    C0557u(C0557u c0557u) {
        this.f3203c = null;
        this.f3204d = C0555s.f3193k;
        if (c0557u != null) {
            this.f3201a = c0557u.f3201a;
            this.f3202b = c0557u.f3202b;
            this.f3203c = c0557u.f3203c;
            this.f3204d = c0557u.f3204d;
        }
    }

    /* renamed from: a */
    boolean m3153a() {
        return this.f3202b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i6 = this.f3201a;
        Drawable.ConstantState constantState = this.f3202b;
        return i6 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new C0556t(this, resources);
    }
}
