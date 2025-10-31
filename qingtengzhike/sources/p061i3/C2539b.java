package p061i3;

import com.google.gson.AbstractC1931p;
import com.google.gson.C1906d;
import com.google.gson.InterfaceC1932q;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.C1918b;
import com.google.gson.internal.InterfaceC1921e;
import com.google.gson.stream.JsonToken;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import p075k3.C2621a;
import p082l3.C2939a;
import p082l3.C2940b;

/* renamed from: i3.b */
/* loaded from: classes.dex */
public final class C2539b implements InterfaceC1932q {

    /* renamed from: c */
    private final C1918b f11996c;

    /* renamed from: i3.b$a */
    private static final class a<E> extends AbstractC1931p<Collection<E>> {

        /* renamed from: a */
        private final AbstractC1931p<E> f11997a;

        /* renamed from: b */
        private final InterfaceC1921e<? extends Collection<E>> f11998b;

        public a(C1906d c1906d, Type type, AbstractC1931p<E> abstractC1931p, InterfaceC1921e<? extends Collection<E>> interfaceC1921e) {
            this.f11997a = new C2550m(c1906d, abstractC1931p, type);
            this.f11998b = interfaceC1921e;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection<E> mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() == JsonToken.NULL) {
                c2939a.mo13508K();
                return null;
            }
            Collection<E> mo11094a = this.f11998b.mo11094a();
            c2939a.mo13512c();
            while (c2939a.mo13518u()) {
                mo11094a.add(this.f11997a.mo11028b(c2939a));
            }
            c2939a.mo13515l();
            return mo11094a;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo11029d(C2940b c2940b, Collection<E> collection) {
            if (collection == null) {
                c2940b.mo13521D();
                return;
            }
            c2940b.mo13528g();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f11997a.mo11029d(c2940b, it.next());
            }
            c2940b.mo13530l();
        }
    }

    public C2539b(C1918b c1918b) {
        this.f11996c = c1918b;
    }

    @Override // com.google.gson.InterfaceC1932q
    /* renamed from: a */
    public <T> AbstractC1931p<T> mo11101a(C1906d c1906d, C2621a<T> c2621a) {
        Type m13922e = c2621a.m13922e();
        Class<? super T> m13921c = c2621a.m13921c();
        if (!Collection.class.isAssignableFrom(m13921c)) {
            return null;
        }
        Type m11064h = C$Gson$Types.m11064h(m13922e, m13921c);
        return new a(c1906d, m11064h, c1906d.m11017l(C2621a.m13919b(m11064h)), this.f11996c.m11093a(c2621a));
    }
}
