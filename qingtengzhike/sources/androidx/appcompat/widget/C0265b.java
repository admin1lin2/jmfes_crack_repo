package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* renamed from: androidx.appcompat.widget.b */
/* loaded from: classes.dex */
class C0265b extends Drawable {

    /* renamed from: a */
    final ActionBarContainer f1355a;

    /* renamed from: androidx.appcompat.widget.b$a */
    private static class a {
        /* renamed from: a */
        public static void m1131a(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }
    }

    public C0265b(ActionBarContainer actionBarContainer) {
        this.f1355a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f1355a;
        if (actionBarContainer.f863l) {
            Drawable drawable = actionBarContainer.f862k;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f860i;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.f1355a;
        Drawable drawable3 = actionBarContainer2.f861j;
        if (drawable3 == null || !actionBarContainer2.f864m) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable;
        ActionBarContainer actionBarContainer = this.f1355a;
        if (!actionBarContainer.f863l) {
            drawable = actionBarContainer.f860i;
            if (drawable == null) {
                return;
            }
        } else if (actionBarContainer.f862k == null) {
            return;
        } else {
            drawable = actionBarContainer.f860i;
        }
        a.m1131a(drawable, outline);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
