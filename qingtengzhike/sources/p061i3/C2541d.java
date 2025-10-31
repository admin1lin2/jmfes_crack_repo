package p061i3;

import com.google.gson.AbstractC1931p;
import com.google.gson.C1906d;
import com.google.gson.InterfaceC1910h;
import com.google.gson.InterfaceC1930o;
import com.google.gson.InterfaceC1932q;
import com.google.gson.internal.C1918b;
import p054h3.InterfaceC2508b;
import p075k3.C2621a;

/* renamed from: i3.d */
/* loaded from: classes.dex */
public final class C2541d implements InterfaceC1932q {

    /* renamed from: c */
    private final C1918b f12002c;

    public C2541d(C1918b c1918b) {
        this.f12002c = c1918b;
    }

    @Override // com.google.gson.InterfaceC1932q
    /* renamed from: a */
    public <T> AbstractC1931p<T> mo11101a(C1906d c1906d, C2621a<T> c2621a) {
        InterfaceC2508b interfaceC2508b = (InterfaceC2508b) c2621a.m13921c().getAnnotation(InterfaceC2508b.class);
        if (interfaceC2508b == null) {
            return null;
        }
        return (AbstractC1931p<T>) m13497b(this.f12002c, c1906d, c2621a, interfaceC2508b);
    }

    /* renamed from: b */
    AbstractC1931p<?> m13497b(C1918b c1918b, C1906d c1906d, C2621a<?> c2621a, InterfaceC2508b interfaceC2508b) {
        AbstractC1931p<?> c2549l;
        Object mo11094a = c1918b.m11093a(C2621a.m13918a(interfaceC2508b.value())).mo11094a();
        if (mo11094a instanceof AbstractC1931p) {
            c2549l = (AbstractC1931p) mo11094a;
        } else if (mo11094a instanceof InterfaceC1932q) {
            c2549l = ((InterfaceC1932q) mo11094a).mo11101a(c1906d, c2621a);
        } else {
            boolean z5 = mo11094a instanceof InterfaceC1930o;
            if (!z5 && !(mo11094a instanceof InterfaceC1910h)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + mo11094a.getClass().getName() + " as a @JsonAdapter for " + c2621a.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            c2549l = new C2549l<>(z5 ? (InterfaceC1930o) mo11094a : null, mo11094a instanceof InterfaceC1910h ? (InterfaceC1910h) mo11094a : null, c1906d, c2621a, null);
        }
        return (c2549l == null || !interfaceC2508b.nullSafe()) ? c2549l : c2549l.m11132a();
    }
}
