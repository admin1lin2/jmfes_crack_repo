package androidx.appcompat.widget;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.core.graphics.drawable.InterfaceC0554r;

/* renamed from: androidx.appcompat.widget.e0 */
/* loaded from: classes.dex */
class C0278e0 {

    /* renamed from: c */
    private static final int[] f1379c = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* renamed from: a */
    private final ProgressBar f1380a;

    /* renamed from: b */
    private Bitmap f1381b;

    /* renamed from: androidx.appcompat.widget.e0$a */
    private static class a {
        /* renamed from: a */
        public static void m1196a(LayerDrawable layerDrawable, LayerDrawable layerDrawable2, int i6) {
            int layerGravity;
            int layerWidth;
            int layerHeight;
            int layerInsetLeft;
            int layerInsetRight;
            int layerInsetTop;
            int layerInsetBottom;
            int layerInsetStart;
            int layerInsetEnd;
            layerGravity = layerDrawable.getLayerGravity(i6);
            layerDrawable2.setLayerGravity(i6, layerGravity);
            layerWidth = layerDrawable.getLayerWidth(i6);
            layerDrawable2.setLayerWidth(i6, layerWidth);
            layerHeight = layerDrawable.getLayerHeight(i6);
            layerDrawable2.setLayerHeight(i6, layerHeight);
            layerInsetLeft = layerDrawable.getLayerInsetLeft(i6);
            layerDrawable2.setLayerInsetLeft(i6, layerInsetLeft);
            layerInsetRight = layerDrawable.getLayerInsetRight(i6);
            layerDrawable2.setLayerInsetRight(i6, layerInsetRight);
            layerInsetTop = layerDrawable.getLayerInsetTop(i6);
            layerDrawable2.setLayerInsetTop(i6, layerInsetTop);
            layerInsetBottom = layerDrawable.getLayerInsetBottom(i6);
            layerDrawable2.setLayerInsetBottom(i6, layerInsetBottom);
            layerInsetStart = layerDrawable.getLayerInsetStart(i6);
            layerDrawable2.setLayerInsetStart(i6, layerInsetStart);
            layerInsetEnd = layerDrawable.getLayerInsetEnd(i6);
            layerDrawable2.setLayerInsetEnd(i6, layerInsetEnd);
        }
    }

    C0278e0(ProgressBar progressBar) {
        this.f1380a = progressBar;
    }

    /* renamed from: a */
    private Shape m1191a() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    /* renamed from: e */
    private Drawable m1192e(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i6 = 0; i6 < numberOfFrames; i6++) {
            Drawable m1195d = m1195d(animationDrawable.getFrame(i6), true);
            m1195d.setLevel(10000);
            animationDrawable2.addFrame(m1195d, animationDrawable.getDuration(i6));
        }
        animationDrawable2.setLevel(10000);
        return animationDrawable2;
    }

    /* renamed from: b */
    Bitmap m1193b() {
        return this.f1381b;
    }

    /* renamed from: c */
    void mo1194c(AttributeSet attributeSet, int i6) {
        C0312m2 m1332v = C0312m2.m1332v(this.f1380a.getContext(), attributeSet, f1379c, i6, 0);
        Drawable m1340h = m1332v.m1340h(0);
        if (m1340h != null) {
            this.f1380a.setIndeterminateDrawable(m1192e(m1340h));
        }
        Drawable m1340h2 = m1332v.m1340h(1);
        if (m1340h2 != null) {
            this.f1380a.setProgressDrawable(m1195d(m1340h2, false));
        }
        m1332v.m1352w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    Drawable m1195d(Drawable drawable, boolean z5) {
        if (drawable instanceof InterfaceC0554r) {
            InterfaceC0554r interfaceC0554r = (InterfaceC0554r) drawable;
            Drawable mo3147b = interfaceC0554r.mo3147b();
            if (mo3147b != null) {
                interfaceC0554r.mo3146a(m1195d(mo3147b, z5));
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i6 = 0; i6 < numberOfLayers; i6++) {
                    int id = layerDrawable.getId(i6);
                    drawableArr[i6] = m1195d(layerDrawable.getDrawable(i6), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i7 = 0; i7 < numberOfLayers; i7++) {
                    layerDrawable2.setId(i7, layerDrawable.getId(i7));
                    if (Build.VERSION.SDK_INT >= 23) {
                        a.m1196a(layerDrawable, layerDrawable2, i7);
                    }
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.f1381b == null) {
                    this.f1381b = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(m1191a());
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z5 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }
}
