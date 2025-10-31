package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import java.util.concurrent.locks.Lock;
import p059i1.C2525e;
import p059i1.InterfaceC2524d;

/* renamed from: com.bumptech.glide.load.resource.bitmap.p */
/* loaded from: classes.dex */
final class C1474p {

    /* renamed from: a */
    private static final InterfaceC2524d f6579a = new a();

    /* renamed from: com.bumptech.glide.load.resource.bitmap.p$a */
    class a extends C2525e {
        a() {
        }

        @Override // p059i1.C2525e, p059i1.InterfaceC2524d
        /* renamed from: d */
        public void mo8019d(Bitmap bitmap) {
        }
    }

    /* renamed from: a */
    static InterfaceC1436s<Bitmap> m8017a(InterfaceC2524d interfaceC2524d, Drawable drawable, int i6, int i7) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z5 = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmap = null;
        } else {
            bitmap = m8018b(interfaceC2524d, current, i6, i7);
            z5 = true;
        }
        if (!z5) {
            interfaceC2524d = f6579a;
        }
        return C1464f.m7977f(bitmap, interfaceC2524d);
    }

    /* renamed from: b */
    private static Bitmap m8018b(InterfaceC2524d interfaceC2524d, Drawable drawable, int i6, int i7) {
        if (i6 == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            return null;
        }
        if (i7 == Integer.MIN_VALUE && drawable.getIntrinsicHeight() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
            }
            return null;
        }
        if (drawable.getIntrinsicWidth() > 0) {
            i6 = drawable.getIntrinsicWidth();
        }
        if (drawable.getIntrinsicHeight() > 0) {
            i7 = drawable.getIntrinsicHeight();
        }
        Lock m8048c = C1484z.m8048c();
        m8048c.lock();
        Bitmap mo13425c = interfaceC2524d.mo13425c(i6, i7, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(mo13425c);
            drawable.setBounds(0, 0, i6, i7);
            drawable.draw(canvas);
            canvas.setBitmap(null);
            return mo13425c;
        } finally {
            m8048c.unlock();
        }
    }
}
