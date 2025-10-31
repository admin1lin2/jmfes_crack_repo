package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Method;

/* renamed from: androidx.core.graphics.drawable.t */
/* loaded from: classes.dex */
class C0556t extends C0555s {

    /* renamed from: l */
    private static Method f3200l;

    C0556t(Drawable drawable) {
        super(drawable);
        m3152g();
    }

    C0556t(C0557u c0557u, Resources resources) {
        super(c0557u, resources);
        m3152g();
    }

    /* renamed from: g */
    private void m3152g() {
        if (f3200l == null) {
            try {
                f3200l = Drawable.class.getDeclaredMethod("isProjected", new Class[0]);
            } catch (Exception e6) {
                Log.w("WrappedDrawableApi21", "Failed to retrieve Drawable#isProjected() method", e6);
            }
        }
    }

    @Override // androidx.core.graphics.drawable.C0555s
    /* renamed from: c */
    protected boolean mo3151c() {
        if (Build.VERSION.SDK_INT != 21) {
            return false;
        }
        Drawable drawable = this.f3199j;
        return (drawable instanceof GradientDrawable) || (drawable instanceof DrawableContainer) || (drawable instanceof InsetDrawable) || (drawable instanceof RippleDrawable);
    }

    @Override // android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        return this.f3199j.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.f3199j.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        Method method;
        Drawable drawable = this.f3199j;
        if (drawable != null && (method = f3200l) != null) {
            try {
                return ((Boolean) method.invoke(drawable, new Object[0])).booleanValue();
            } catch (Exception e6) {
                Log.w("WrappedDrawableApi21", "Error calling Drawable#isProjected() method", e6);
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f6, float f7) {
        this.f3199j.setHotspot(f6, f7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i6, int i7, int i8, int i9) {
        this.f3199j.setHotspotBounds(i6, i7, i8, i9);
    }

    @Override // androidx.core.graphics.drawable.C0555s, android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        if (!super.setState(iArr)) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // androidx.core.graphics.drawable.C0555s, android.graphics.drawable.Drawable
    public void setTint(int i6) {
        if (mo3151c()) {
            super.setTint(i6);
        } else {
            this.f3199j.setTint(i6);
        }
    }

    @Override // androidx.core.graphics.drawable.C0555s, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (mo3151c()) {
            super.setTintList(colorStateList);
        } else {
            this.f3199j.setTintList(colorStateList);
        }
    }

    @Override // androidx.core.graphics.drawable.C0555s, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (mo3151c()) {
            super.setTintMode(mode);
        } else {
            this.f3199j.setTintMode(mode);
        }
    }
}
