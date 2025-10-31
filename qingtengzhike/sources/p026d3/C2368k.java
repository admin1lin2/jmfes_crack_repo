package p026d3;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: d3.k */
/* loaded from: classes.dex */
public final class C2368k implements InterfaceC2360c {

    /* renamed from: a */
    private final float f11468a;

    public C2368k(float f6) {
        this.f11468a = f6;
    }

    /* renamed from: b */
    private static float m12814b(RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // p026d3.InterfaceC2360c
    /* renamed from: a */
    public float mo12735a(RectF rectF) {
        return this.f11468a * m12814b(rectF);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2368k) && this.f11468a == ((C2368k) obj).f11468a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f11468a)});
    }
}
