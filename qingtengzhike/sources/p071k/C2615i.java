package p071k;

import java.util.Iterator;
import kotlin.jvm.internal.C2706h;
import p104o4.InterfaceC3064a;

/* renamed from: k.i */
/* loaded from: classes.dex */
public final class C2615i {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: k.i$a */
    public static final class a<T> implements Iterator<T>, InterfaceC3064a {

        /* renamed from: c */
        private int f12298c;

        /* renamed from: f */
        final /* synthetic */ C2614h f12299f;

        a(C2614h<T> c2614h) {
            this.f12299f = c2614h;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12298c < this.f12299f.m13901p();
        }

        @Override // java.util.Iterator
        public T next() {
            C2614h c2614h = this.f12299f;
            int i6 = this.f12298c;
            this.f12298c = i6 + 1;
            return (T) c2614h.m13902q(i6);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: a */
    public static final <T> Iterator<T> m13903a(C2614h<T> receiver$0) {
        C2706h.m14206g(receiver$0, "receiver$0");
        return new a(receiver$0);
    }
}
