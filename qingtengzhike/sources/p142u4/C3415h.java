package p142u4;

import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

/* renamed from: u4.h */
/* loaded from: classes.dex */
public final class C3415h<T> {

    /* renamed from: a */
    public static final b f14333a = new b(null);

    /* renamed from: b */
    private static final c f14334b = new c();

    /* renamed from: u4.h$a */
    public static final class a extends c {

        /* renamed from: a */
        public final Throwable f14335a;

        public a(Throwable th) {
            this.f14335a = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && C2706h.m14200a(this.f14335a, ((a) obj).f14335a);
        }

        public int hashCode() {
            Throwable th = this.f14335a;
            if (th == null) {
                return 0;
            }
            return th.hashCode();
        }

        @Override // p142u4.C3415h.c
        public String toString() {
            return "Closed(" + this.f14335a + ')';
        }
    }

    /* renamed from: u4.h$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final <E> Object m16964a(Throwable th) {
            return C3415h.m16963b(new a(th));
        }

        /* renamed from: b */
        public final <E> Object m16965b() {
            return C3415h.m16963b(C3415h.f14334b);
        }

        /* renamed from: c */
        public final <E> Object m16966c(E e6) {
            return C3415h.m16963b(e6);
        }
    }

    /* renamed from: u4.h$c */
    public static class c {
        public String toString() {
            return "Failed";
        }
    }

    /* renamed from: b */
    public static <T> Object m16963b(Object obj) {
        return obj;
    }
}
