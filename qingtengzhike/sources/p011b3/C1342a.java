package p011b3;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.InterfaceC0553q;
import p026d3.C2365h;
import p026d3.C2370m;
import p026d3.InterfaceC2373p;

/* renamed from: b3.a */
/* loaded from: classes.dex */
public class C1342a extends Drawable implements InterfaceC2373p, InterfaceC0553q {

    /* renamed from: c */
    private b f6032c;

    /* renamed from: b3.a$b */
    static final class b extends Drawable.ConstantState {

        /* renamed from: a */
        C2365h f6033a;

        /* renamed from: b */
        boolean f6034b;

        public b(b bVar) {
            this.f6033a = (C2365h) bVar.f6033a.getConstantState().newDrawable();
            this.f6034b = bVar.f6034b;
        }

        public b(C2365h c2365h) {
            this.f6033a = c2365h;
            this.f6034b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1342a newDrawable() {
            return new C1342a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }
    }

    private C1342a(b bVar) {
        this.f6032c = bVar;
    }

    public C1342a(C2370m c2370m) {
        this(new b(new C2365h(c2370m)));
    }

    @Override // android.graphics.drawable.Drawable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1342a mutate() {
        this.f6032c = new b(this.f6032c);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f6032c;
        if (bVar.f6034b) {
            bVar.f6033a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f6032c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f6032c.f6033a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f6032c.f6033a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f6032c.f6033a.setState(iArr)) {
            onStateChange = true;
        }
        boolean m7461f = C1343b.m7461f(iArr);
        b bVar = this.f6032c;
        if (bVar.f6034b == m7461f) {
            return onStateChange;
        }
        bVar.f6034b = m7461f;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f6032c.f6033a.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f6032c.f6033a.setColorFilter(colorFilter);
    }

    @Override // p026d3.InterfaceC2373p
    public void setShapeAppearanceModel(C2370m c2370m) {
        this.f6032c.f6033a.setShapeAppearanceModel(c2370m);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i6) {
        this.f6032c.f6033a.setTint(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f6032c.f6033a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f6032c.f6033a.setTintMode(mode);
    }
}
