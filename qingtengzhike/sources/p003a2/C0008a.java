package p003a2;

import android.util.Log;
import androidx.core.util.C0621g;
import androidx.core.util.InterfaceC0619e;
import java.util.ArrayList;
import java.util.List;

/* renamed from: a2.a */
/* loaded from: classes.dex */
public final class C0008a {

    /* renamed from: a */
    private static final g<Object> f119a = new a();

    /* renamed from: a2.a$a */
    class a implements g<Object> {
        a() {
        }

        @Override // p003a2.C0008a.g
        /* renamed from: a */
        public void mo76a(Object obj) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: a2.a$b */
    class b<T> implements d<List<T>> {
        b() {
        }

        @Override // p003a2.C0008a.d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public List<T> mo77a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: a2.a$c */
    class c<T> implements g<List<T>> {
        c() {
        }

        @Override // p003a2.C0008a.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo76a(List<T> list) {
            list.clear();
        }
    }

    /* renamed from: a2.a$d */
    public interface d<T> {
        /* renamed from: a */
        T mo77a();
    }

    /* renamed from: a2.a$e */
    private static final class e<T> implements InterfaceC0619e<T> {

        /* renamed from: a */
        private final d<T> f120a;

        /* renamed from: b */
        private final g<T> f121b;

        /* renamed from: c */
        private final InterfaceC0619e<T> f122c;

        e(InterfaceC0619e<T> interfaceC0619e, d<T> dVar, g<T> gVar) {
            this.f122c = interfaceC0619e;
            this.f120a = dVar;
            this.f121b = gVar;
        }

        @Override // androidx.core.util.InterfaceC0619e
        /* renamed from: a */
        public boolean mo80a(T t5) {
            if (t5 instanceof f) {
                ((f) t5).mo82d().mo88b(true);
            }
            this.f121b.mo76a(t5);
            return this.f122c.mo80a(t5);
        }

        @Override // androidx.core.util.InterfaceC0619e
        /* renamed from: b */
        public T mo81b() {
            T mo81b = this.f122c.mo81b();
            if (mo81b == null) {
                mo81b = this.f120a.mo77a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + mo81b.getClass());
                }
            }
            if (mo81b instanceof f) {
                mo81b.mo82d().mo88b(false);
            }
            return (T) mo81b;
        }
    }

    /* renamed from: a2.a$f */
    public interface f {
        /* renamed from: d */
        AbstractC0010c mo82d();
    }

    /* renamed from: a2.a$g */
    public interface g<T> {
        /* renamed from: a */
        void mo76a(T t5);
    }

    /* renamed from: a */
    private static <T extends f> InterfaceC0619e<T> m70a(InterfaceC0619e<T> interfaceC0619e, d<T> dVar) {
        return m71b(interfaceC0619e, dVar, m72c());
    }

    /* renamed from: b */
    private static <T> InterfaceC0619e<T> m71b(InterfaceC0619e<T> interfaceC0619e, d<T> dVar, g<T> gVar) {
        return new e(interfaceC0619e, dVar, gVar);
    }

    /* renamed from: c */
    private static <T> g<T> m72c() {
        return (g<T>) f119a;
    }

    /* renamed from: d */
    public static <T extends f> InterfaceC0619e<T> m73d(int i6, d<T> dVar) {
        return m70a(new C0621g(i6), dVar);
    }

    /* renamed from: e */
    public static <T> InterfaceC0619e<List<T>> m74e() {
        return m75f(20);
    }

    /* renamed from: f */
    public static <T> InterfaceC0619e<List<T>> m75f(int i6) {
        return m71b(new C0621g(i6), new b(), new c());
    }
}
