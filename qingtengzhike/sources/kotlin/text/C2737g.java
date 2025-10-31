package kotlin.text;

import kotlin.jvm.internal.C2706h;
import p124r4.C3305c;

/* renamed from: kotlin.text.g */
/* loaded from: classes.dex */
public final class C2737g {

    /* renamed from: a */
    private final String f12520a;

    /* renamed from: b */
    private final C3305c f12521b;

    public C2737g(String value, C3305c range) {
        C2706h.m14205f(value, "value");
        C2706h.m14205f(range, "range");
        this.f12520a = value;
        this.f12521b = range;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2737g)) {
            return false;
        }
        C2737g c2737g = (C2737g) obj;
        return C2706h.m14200a(this.f12520a, c2737g.f12520a) && C2706h.m14200a(this.f12521b, c2737g.f12521b);
    }

    public int hashCode() {
        return (this.f12520a.hashCode() * 31) + this.f12521b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.f12520a + ", range=" + this.f12521b + ')';
    }
}
