package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* renamed from: androidx.appcompat.widget.l2 */
/* loaded from: classes.dex */
class C0308l2 extends C0276d2 {

    /* renamed from: b */
    private final WeakReference<Context> f1459b;

    public C0308l2(Context context, Resources resources) {
        super(resources);
        this.f1459b = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i6) {
        Drawable m1183a = m1183a(i6);
        Context context = this.f1459b.get();
        if (m1183a != null && context != null) {
            C0272c2.m1144h().m1160x(context, i6, m1183a);
        }
        return m1183a;
    }
}
