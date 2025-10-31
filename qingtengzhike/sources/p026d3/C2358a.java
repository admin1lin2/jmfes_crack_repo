package p026d3;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: d3.a */
/* loaded from: classes.dex */
public final class C2358a implements InterfaceC2360c {

    /* renamed from: a */
    private final float f11411a;

    public C2358a(float f6) {
        this.f11411a = f6;
    }

    @Override // p026d3.InterfaceC2360c
    /* renamed from: a */
    public float mo12735a(RectF rectF) {
        return this.f11411a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2358a) && this.f11411a == ((C2358a) obj).f11411a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f11411a)});
    }
}
