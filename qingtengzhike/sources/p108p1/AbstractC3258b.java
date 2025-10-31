package p108p1;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.InterfaceC1432o;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import p121r1.C3293c;
import p169z1.C3505j;

/* renamed from: p1.b */
/* loaded from: classes.dex */
public abstract class AbstractC3258b<T extends Drawable> implements InterfaceC1436s<T>, InterfaceC1432o {

    /* renamed from: c */
    protected final T f14065c;

    public AbstractC3258b(T t5) {
        this.f14065c = (T) C3505j.m17337d(t5);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1432o
    /* renamed from: b */
    public void mo7907b() {
        Bitmap m16587e;
        T t5 = this.f14065c;
        if (t5 instanceof BitmapDrawable) {
            m16587e = ((BitmapDrawable) t5).getBitmap();
        } else if (!(t5 instanceof C3293c)) {
            return;
        } else {
            m16587e = ((C3293c) t5).m16587e();
        }
        m16587e.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.f14065c.getConstantState();
        return constantState == null ? this.f14065c : (T) constantState.newDrawable();
    }
}
