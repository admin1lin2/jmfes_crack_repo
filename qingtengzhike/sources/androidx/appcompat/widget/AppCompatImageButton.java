package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import p014c.C1358a;

/* loaded from: classes.dex */
public class AppCompatImageButton extends ImageButton {

    /* renamed from: c */
    private final C0273d f1014c;

    /* renamed from: f */
    private final C0301k f1015f;

    /* renamed from: g */
    private boolean f1016g;

    public AppCompatImageButton(Context context) {
        this(context, null);
    }

    public AppCompatImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1358a.imageButtonStyle);
    }

    public AppCompatImageButton(Context context, AttributeSet attributeSet, int i6) {
        super(C0300j2.m1290b(context), attributeSet, i6);
        this.f1016g = false;
        C0292h2.m1272a(this, getContext());
        C0273d c0273d = new C0273d(this);
        this.f1014c = c0273d;
        c0273d.m1175e(attributeSet, i6);
        C0301k c0301k = new C0301k(this);
        this.f1015f = c0301k;
        c0301k.m1298g(attributeSet, i6);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0273d c0273d = this.f1014c;
        if (c0273d != null) {
            c0273d.m1172b();
        }
        C0301k c0301k = this.f1015f;
        if (c0301k != null) {
            c0301k.m1294c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0273d c0273d = this.f1014c;
        if (c0273d != null) {
            return c0273d.m1173c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0273d c0273d = this.f1014c;
        if (c0273d != null) {
            return c0273d.m1174d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C0301k c0301k = this.f1015f;
        if (c0301k != null) {
            return c0301k.m1295d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0301k c0301k = this.f1015f;
        if (c0301k != null) {
            return c0301k.m1296e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f1015f.m1297f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0273d c0273d = this.f1014c;
        if (c0273d != null) {
            c0273d.m1176f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        C0273d c0273d = this.f1014c;
        if (c0273d != null) {
            c0273d.m1177g(i6);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0301k c0301k = this.f1015f;
        if (c0301k != null) {
            c0301k.m1294c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0301k c0301k = this.f1015f;
        if (c0301k != null && drawable != null && !this.f1016g) {
            c0301k.m1299h(drawable);
        }
        super.setImageDrawable(drawable);
        C0301k c0301k2 = this.f1015f;
        if (c0301k2 != null) {
            c0301k2.m1294c();
            if (this.f1016g) {
                return;
            }
            this.f1015f.m1293b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i6) {
        super.setImageLevel(i6);
        this.f1016g = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i6) {
        this.f1015f.m1300i(i6);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0301k c0301k = this.f1015f;
        if (c0301k != null) {
            c0301k.m1294c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0273d c0273d = this.f1014c;
        if (c0273d != null) {
            c0273d.m1179i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0273d c0273d = this.f1014c;
        if (c0273d != null) {
            c0273d.m1180j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0301k c0301k = this.f1015f;
        if (c0301k != null) {
            c0301k.m1301j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0301k c0301k = this.f1015f;
        if (c0301k != null) {
            c0301k.m1302k(mode);
        }
    }
}
