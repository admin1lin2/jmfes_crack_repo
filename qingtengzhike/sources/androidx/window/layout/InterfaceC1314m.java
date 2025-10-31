package androidx.window.layout;

import kotlin.jvm.internal.C2704f;

/* renamed from: androidx.window.layout.m */
/* loaded from: classes.dex */
public interface InterfaceC1314m extends InterfaceC1309h {

    /* renamed from: androidx.window.layout.m$a */
    public static final class a {

        /* renamed from: b */
        public static final C3520a f5986b = new C3520a(null);

        /* renamed from: c */
        public static final a f5987c = new a("VERTICAL");

        /* renamed from: d */
        public static final a f5988d = new a("HORIZONTAL");

        /* renamed from: a */
        private final String f5989a;

        /* renamed from: androidx.window.layout.m$a$a, reason: collision with other inner class name */
        public static final class C3520a {
            private C3520a() {
            }

            public /* synthetic */ C3520a(C2704f c2704f) {
                this();
            }
        }

        private a(String str) {
            this.f5989a = str;
        }

        public String toString() {
            return this.f5989a;
        }
    }

    /* renamed from: androidx.window.layout.m$b */
    public static final class b {

        /* renamed from: b */
        public static final a f5990b = new a(null);

        /* renamed from: c */
        public static final b f5991c = new b("FLAT");

        /* renamed from: d */
        public static final b f5992d = new b("HALF_OPENED");

        /* renamed from: a */
        private final String f5993a;

        /* renamed from: androidx.window.layout.m$b$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(C2704f c2704f) {
                this();
            }
        }

        private b(String str) {
            this.f5993a = str;
        }

        public String toString() {
            return this.f5993a;
        }
    }

    /* renamed from: a */
    a mo7388a();

    /* renamed from: b */
    boolean mo7389b();
}
