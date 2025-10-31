package p095n2;

import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.WeakHashMap;

/* renamed from: n2.f */
/* loaded from: classes.dex */
public class C3012f extends Property<Drawable, Integer> {

    /* renamed from: b */
    public static final Property<Drawable, Integer> f13151b = new C3012f();

    /* renamed from: a */
    private final WeakHashMap<Drawable, Integer> f13152a;

    private C3012f() {
        super(Integer.class, "drawableAlphaCompat");
        this.f13152a = new WeakHashMap<>();
    }

    @Override // android.util.Property
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer get(Drawable drawable) {
        return Integer.valueOf(drawable.getAlpha());
    }

    @Override // android.util.Property
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(Drawable drawable, Integer num) {
        drawable.setAlpha(num.intValue());
    }
}
