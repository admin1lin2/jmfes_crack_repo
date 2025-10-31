package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p065j0.AbstractC2585a;
import p065j0.C2588d;

/* renamed from: androidx.lifecycle.d0 */
/* loaded from: classes.dex */
public class C0976d0 {

    /* renamed from: a */
    private final C0982g0 f4344a;

    /* renamed from: b */
    private final b f4345b;

    /* renamed from: c */
    private final AbstractC2585a f4346c;

    /* renamed from: androidx.lifecycle.d0$a */
    public static class a extends c {

        /* renamed from: f */
        private static a f4348f;

        /* renamed from: d */
        private final Application f4350d;

        /* renamed from: e */
        public static final C3516a f4347e = new C3516a(null);

        /* renamed from: g */
        public static final AbstractC2585a.b<Application> f4349g = C3516a.C3517a.f4351a;

        /* renamed from: androidx.lifecycle.d0$a$a, reason: collision with other inner class name */
        public static final class C3516a {

            /* renamed from: androidx.lifecycle.d0$a$a$a, reason: collision with other inner class name */
            private static final class C3517a implements AbstractC2585a.b<Application> {

                /* renamed from: a */
                public static final C3517a f4351a = new C3517a();

                private C3517a() {
                }
            }

            private C3516a() {
            }

            public /* synthetic */ C3516a(C2704f c2704f) {
                this();
            }

            /* renamed from: a */
            public final b m5293a(InterfaceC0984h0 owner) {
                C2706h.m14205f(owner, "owner");
                if (!(owner instanceof InterfaceC0985i)) {
                    return c.f4352a.m5297a();
                }
                b mo208m = ((InterfaceC0985i) owner).mo208m();
                C2706h.m14204e(mo208m, "owner.defaultViewModelProviderFactory");
                return mo208m;
            }

            /* renamed from: b */
            public final a m5294b(Application application) {
                C2706h.m14205f(application, "application");
                if (a.f4348f == null) {
                    a.f4348f = new a(application);
                }
                a aVar = a.f4348f;
                C2706h.m14202c(aVar);
                return aVar;
            }
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            C2706h.m14205f(application, "application");
        }

        private a(Application application, int i6) {
            this.f4350d = application;
        }

        /* renamed from: g */
        private final <T extends AbstractC0974c0> T m5292g(Class<T> cls, Application application) {
            if (!C0971b.class.isAssignableFrom(cls)) {
                return (T) super.mo5039a(cls);
            }
            try {
                T newInstance = cls.getConstructor(Application.class).newInstance(application);
                C2706h.m14204e(newInstance, "{\n                try {\n…          }\n            }");
                return newInstance;
            } catch (IllegalAccessException e6) {
                throw new RuntimeException("Cannot create an instance of " + cls, e6);
            } catch (InstantiationException e7) {
                throw new RuntimeException("Cannot create an instance of " + cls, e7);
            } catch (NoSuchMethodException e8) {
                throw new RuntimeException("Cannot create an instance of " + cls, e8);
            } catch (InvocationTargetException e9) {
                throw new RuntimeException("Cannot create an instance of " + cls, e9);
            }
        }

        @Override // androidx.lifecycle.C0976d0.c, androidx.lifecycle.C0976d0.b
        /* renamed from: a */
        public <T extends AbstractC0974c0> T mo5039a(Class<T> modelClass) {
            C2706h.m14205f(modelClass, "modelClass");
            Application application = this.f4350d;
            if (application != null) {
                return (T) m5292g(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.C0976d0.c, androidx.lifecycle.C0976d0.b
        /* renamed from: b */
        public <T extends AbstractC0974c0> T mo5040b(Class<T> modelClass, AbstractC2585a extras) {
            C2706h.m14205f(modelClass, "modelClass");
            C2706h.m14205f(extras, "extras");
            if (this.f4350d != null) {
                return (T) mo5039a(modelClass);
            }
            Application application = (Application) extras.mo13764a(f4349g);
            if (application != null) {
                return (T) m5292g(modelClass, application);
            }
            if (C0971b.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return (T) super.mo5039a(modelClass);
        }
    }

    /* renamed from: androidx.lifecycle.d0$b */
    public interface b {
        /* renamed from: a */
        <T extends AbstractC0974c0> T mo5039a(Class<T> cls);

        /* renamed from: b */
        <T extends AbstractC0974c0> T mo5040b(Class<T> cls, AbstractC2585a abstractC2585a);
    }

    /* renamed from: androidx.lifecycle.d0$c */
    public static class c implements b {

        /* renamed from: b */
        private static c f4353b;

        /* renamed from: a */
        public static final a f4352a = new a(null);

        /* renamed from: c */
        public static final AbstractC2585a.b<String> f4354c = a.C3518a.f4355a;

        /* renamed from: androidx.lifecycle.d0$c$a */
        public static final class a {

            /* renamed from: androidx.lifecycle.d0$c$a$a, reason: collision with other inner class name */
            private static final class C3518a implements AbstractC2585a.b<String> {

                /* renamed from: a */
                public static final C3518a f4355a = new C3518a();

                private C3518a() {
                }
            }

            private a() {
            }

            public /* synthetic */ a(C2704f c2704f) {
                this();
            }

            /* renamed from: a */
            public final c m5297a() {
                if (c.f4353b == null) {
                    c.f4353b = new c();
                }
                c cVar = c.f4353b;
                C2706h.m14202c(cVar);
                return cVar;
            }
        }

        @Override // androidx.lifecycle.C0976d0.b
        /* renamed from: a */
        public <T extends AbstractC0974c0> T mo5039a(Class<T> modelClass) {
            C2706h.m14205f(modelClass, "modelClass");
            try {
                T newInstance = modelClass.newInstance();
                C2706h.m14204e(newInstance, "{\n                modelC…wInstance()\n            }");
                return newInstance;
            } catch (IllegalAccessException e6) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e6);
            } catch (InstantiationException e7) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e7);
            }
        }

        @Override // androidx.lifecycle.C0976d0.b
        /* renamed from: b */
        public /* synthetic */ AbstractC0974c0 mo5040b(Class cls, AbstractC2585a abstractC2585a) {
            return C0978e0.m5299b(this, cls, abstractC2585a);
        }
    }

    /* renamed from: androidx.lifecycle.d0$d */
    public static class d {
        /* renamed from: c */
        public void mo5264c(AbstractC0974c0 viewModel) {
            C2706h.m14205f(viewModel, "viewModel");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0976d0(C0982g0 store, b factory) {
        this(store, factory, null, 4, null);
        C2706h.m14205f(store, "store");
        C2706h.m14205f(factory, "factory");
    }

    public C0976d0(C0982g0 store, b factory, AbstractC2585a defaultCreationExtras) {
        C2706h.m14205f(store, "store");
        C2706h.m14205f(factory, "factory");
        C2706h.m14205f(defaultCreationExtras, "defaultCreationExtras");
        this.f4344a = store;
        this.f4345b = factory;
        this.f4346c = defaultCreationExtras;
    }

    public /* synthetic */ C0976d0(C0982g0 c0982g0, b bVar, AbstractC2585a abstractC2585a, int i6, C2704f c2704f) {
        this(c0982g0, bVar, (i6 & 4) != 0 ? AbstractC2585a.a.f12198b : abstractC2585a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C0976d0(androidx.lifecycle.InterfaceC0984h0 r3) {
        /*
            r2 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.C2706h.m14205f(r3, r0)
            androidx.lifecycle.g0 r0 = r3.mo214t()
            java.lang.String r1 = "owner.viewModelStore"
            kotlin.jvm.internal.C2706h.m14204e(r0, r1)
            androidx.lifecycle.d0$a$a r1 = androidx.lifecycle.C0976d0.a.f4347e
            androidx.lifecycle.d0$b r1 = r1.m5293a(r3)
            j0.a r3 = androidx.lifecycle.C0980f0.m5300a(r3)
            r2.<init>(r0, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0976d0.<init>(androidx.lifecycle.h0):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C0976d0(androidx.lifecycle.InterfaceC0984h0 r3, androidx.lifecycle.C0976d0.b r4) {
        /*
            r2 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.C2706h.m14205f(r3, r0)
            java.lang.String r0 = "factory"
            kotlin.jvm.internal.C2706h.m14205f(r4, r0)
            androidx.lifecycle.g0 r0 = r3.mo214t()
            java.lang.String r1 = "owner.viewModelStore"
            kotlin.jvm.internal.C2706h.m14204e(r0, r1)
            j0.a r3 = androidx.lifecycle.C0980f0.m5300a(r3)
            r2.<init>(r0, r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0976d0.<init>(androidx.lifecycle.h0, androidx.lifecycle.d0$b):void");
    }

    /* renamed from: a */
    public <T extends AbstractC0974c0> T m5288a(Class<T> modelClass) {
        C2706h.m14205f(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) m5289b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, modelClass);
    }

    /* renamed from: b */
    public <T extends AbstractC0974c0> T m5289b(String key, Class<T> modelClass) {
        T t5;
        C2706h.m14205f(key, "key");
        C2706h.m14205f(modelClass, "modelClass");
        T viewModel = (T) this.f4344a.m5302b(key);
        if (!modelClass.isInstance(viewModel)) {
            C2588d c2588d = new C2588d(this.f4346c);
            c2588d.m13768c(c.f4354c, key);
            try {
                t5 = (T) this.f4345b.mo5040b(modelClass, c2588d);
            } catch (AbstractMethodError unused) {
                t5 = (T) this.f4345b.mo5039a(modelClass);
            }
            this.f4344a.m5304d(key, t5);
            return t5;
        }
        Object obj = this.f4345b;
        d dVar = obj instanceof d ? (d) obj : null;
        if (dVar != null) {
            C2706h.m14204e(viewModel, "viewModel");
            dVar.mo5264c(viewModel);
        }
        if (viewModel != null) {
            return viewModel;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
    }
}
