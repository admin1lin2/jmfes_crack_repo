package p026d3;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: d3.b */
/* loaded from: classes.dex */
public final class C2359b implements InterfaceC2360c {

    /* renamed from: a */
    private final InterfaceC2360c f11412a;

    /* renamed from: b */
    private final float f11413b;

    public C2359b(float f6, InterfaceC2360c interfaceC2360c) {
        while (interfaceC2360c instanceof C2359b) {
            interfaceC2360c = ((C2359b) interfaceC2360c).f11412a;
            f6 += ((C2359b) interfaceC2360c).f11413b;
        }
        this.f11412a = interfaceC2360c;
        this.f11413b = f6;
    }

    @Override // p026d3.InterfaceC2360c
    /* renamed from: a */
    public float mo12735a(RectF rectF) {
        return Math.max(0.0f, this.f11412a.mo12735a(rectF) + this.f11413b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2359b)) {
            return false;
        }
        C2359b c2359b = (C2359b) obj;
        return this.f11412a.equals(c2359b.f11412a) && this.f11413b == c2359b.f11413b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11412a, Float.valueOf(this.f11413b)});
    }
}
