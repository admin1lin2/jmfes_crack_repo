package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* renamed from: androidx.core.graphics.drawable.s */
/* loaded from: classes.dex */
class C0555s extends Drawable implements Drawable.Callback, InterfaceC0554r, InterfaceC0553q {

    /* renamed from: k */
    static final PorterDuff.Mode f3193k = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    private int f3194c;

    /* renamed from: f */
    private PorterDuff.Mode f3195f;

    /* renamed from: g */
    private boolean f3196g;

    /* renamed from: h */
    C0557u f3197h;

    /* renamed from: i */
    private boolean f3198i;

    /* renamed from: j */
    Drawable f3199j;

    C0555s(Drawable drawable) {
        this.f3197h = m3148d();
        mo3146a(drawable);
    }

    C0555s(C0557u c0557u, Resources resources) {
        this.f3197h = c0557u;
        m3149e(resources);
    }

    /* renamed from: d */
    private C0557u m3148d() {
        return new C0557u(this.f3197h);
    }

    /* renamed from: e */
    private void m3149e(Resources resources) {
        Drawable.ConstantState constantState;
        C0557u c0557u = this.f3197h;
        if (c0557u == null || (constantState = c0557u.f3202b) == null) {
            return;
        }
        mo3146a(constantState.newDrawable(resources));
    }

    /* renamed from: f */
    private boolean m3150f(int[] iArr) {
        if (!mo3151c()) {
            return false;
        }
        C0557u c0557u = this.f3197h;
        ColorStateList colorStateList = c0557u.f3203c;
        PorterDuff.Mode mode = c0557u.f3204d;
        if (colorStateList == null || mode == null) {
            this.f3196g = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.f3196g || colorForState != this.f3194c || mode != this.f3195f) {
                setColorFilter(colorForState, mode);
                this.f3194c = colorForState;
                this.f3195f = mode;
                this.f3196g = true;
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.graphics.drawable.InterfaceC0554r
    /* renamed from: a */
    public final void mo3146a(Drawable drawable) {
        Drawable drawable2 = this.f3199j;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f3199j = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            C0557u c0557u = this.f3197h;
            if (c0557u != null) {
                c0557u.f3202b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // androidx.core.graphics.drawable.InterfaceC0554r
    /* renamed from: b */
    public final Drawable mo3147b() {
        return this.f3199j;
    }

    /* renamed from: c */
    protected boolean mo3151c() {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f3199j.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        C0557u c0557u = this.f3197h;
        return changingConfigurations | (c0557u != null ? c0557u.getChangingConfigurations() : 0) | this.f3199j.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        C0557u c0557u = this.f3197h;
        if (c0557u == null || !c0557u.m3153a()) {
            return null;
        }
        this.f3197h.f3201a = getChangingConfigurations();
        return this.f3197h;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f3199j.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f3199j.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f3199j.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getLayoutDirection() {
        return C0537a.m3102f(this.f3199j);
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f3199j.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f3199j.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f3199j.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f3199j.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.f3199j.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f3199j.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return C0537a.m3104h(this.f3199j);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C0557u c0557u;
        ColorStateList colorStateList = (!mo3151c() || (c0557u = this.f3197h) == null) ? null : c0557u.f3203c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f3199j.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f3199j.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f3198i && super.mutate() == this) {
            this.f3197h = m3148d();
            Drawable drawable = this.f3199j;
            if (drawable != null) {
                drawable.mutate();
            }
            C0557u c0557u = this.f3197h;
            if (c0557u != null) {
                Drawable drawable2 = this.f3199j;
                c0557u.f3202b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f3198i = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f3199j;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i6) {
        return C0537a.m3109m(this.f3199j, i6);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i6) {
        return this.f3199j.setLevel(i6);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        scheduleSelf(runnable, j6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f3199j.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z5) {
        C0537a.m3106j(this.f3199j, z5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i6) {
        this.f3199j.setChangingConfigurations(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3199j.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z5) {
        this.f3199j.setDither(z5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z5) {
        this.f3199j.setFilterBitmap(z5);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return m3150f(iArr) || this.f3199j.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i6) {
        setTintList(ColorStateList.valueOf(i6));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f3197h.f3203c = colorStateList;
        m3150f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f3197h.f3204d = mode;
        m3150f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        return super.setVisible(z5, z6) || this.f3199j.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
