package p169z1;

import p071k.C2607a;
import p071k.C2613g;

/* renamed from: z1.b */
/* loaded from: classes.dex */
public final class C3497b<K, V> extends C2607a<K, V> {

    /* renamed from: m */
    private int f14548m;

    @Override // p071k.C2613g, java.util.Map
    public void clear() {
        this.f14548m = 0;
        super.clear();
    }

    @Override // p071k.C2613g, java.util.Map
    public int hashCode() {
        if (this.f14548m == 0) {
            this.f14548m = super.hashCode();
        }
        return this.f14548m;
    }

    @Override // p071k.C2613g
    /* renamed from: j */
    public void mo13883j(C2613g<? extends K, ? extends V> c2613g) {
        this.f14548m = 0;
        super.mo13883j(c2613g);
    }

    @Override // p071k.C2613g
    /* renamed from: k */
    public V mo13884k(int i6) {
        this.f14548m = 0;
        return (V) super.mo13884k(i6);
    }

    @Override // p071k.C2613g
    /* renamed from: l */
    public V mo13885l(int i6, V v5) {
        this.f14548m = 0;
        return (V) super.mo13885l(i6, v5);
    }

    @Override // p071k.C2613g, java.util.Map
    public V put(K k6, V v5) {
        this.f14548m = 0;
        return (V) super.put(k6, v5);
    }
}
