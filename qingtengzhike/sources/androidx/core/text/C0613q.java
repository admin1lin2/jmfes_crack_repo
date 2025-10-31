package androidx.core.text;

import java.util.Locale;

/* renamed from: androidx.core.text.q */
/* loaded from: classes.dex */
public final class C0613q {

    /* renamed from: a */
    public static final InterfaceC0612p f3320a = new e(null, false);

    /* renamed from: b */
    public static final InterfaceC0612p f3321b = new e(null, true);

    /* renamed from: c */
    public static final InterfaceC0612p f3322c;

    /* renamed from: d */
    public static final InterfaceC0612p f3323d;

    /* renamed from: e */
    public static final InterfaceC0612p f3324e;

    /* renamed from: f */
    public static final InterfaceC0612p f3325f;

    /* renamed from: androidx.core.text.q$a */
    private static class a implements c {

        /* renamed from: b */
        static final a f3326b = new a(true);

        /* renamed from: a */
        private final boolean f3327a;

        private a(boolean z5) {
            this.f3327a = z5;
        }

        @Override // androidx.core.text.C0613q.c
        /* renamed from: a */
        public int mo3343a(CharSequence charSequence, int i6, int i7) {
            int i8 = i7 + i6;
            boolean z5 = false;
            while (i6 < i8) {
                int m3341a = C0613q.m3341a(Character.getDirectionality(charSequence.charAt(i6)));
                if (m3341a != 0) {
                    if (m3341a != 1) {
                        continue;
                        i6++;
                    } else if (!this.f3327a) {
                        return 1;
                    }
                } else if (this.f3327a) {
                    return 0;
                }
                z5 = true;
                i6++;
            }
            if (z5) {
                return this.f3327a ? 1 : 0;
            }
            return 2;
        }
    }

    /* renamed from: androidx.core.text.q$b */
    private static class b implements c {

        /* renamed from: a */
        static final b f3328a = new b();

        private b() {
        }

        @Override // androidx.core.text.C0613q.c
        /* renamed from: a */
        public int mo3343a(CharSequence charSequence, int i6, int i7) {
            int i8 = i7 + i6;
            int i9 = 2;
            while (i6 < i8 && i9 == 2) {
                i9 = C0613q.m3342b(Character.getDirectionality(charSequence.charAt(i6)));
                i6++;
            }
            return i9;
        }
    }

    /* renamed from: androidx.core.text.q$c */
    private interface c {
        /* renamed from: a */
        int mo3343a(CharSequence charSequence, int i6, int i7);
    }

    /* renamed from: androidx.core.text.q$d */
    private static abstract class d implements InterfaceC0612p {

        /* renamed from: a */
        private final c f3329a;

        d(c cVar) {
            this.f3329a = cVar;
        }

        /* renamed from: b */
        private boolean m3344b(CharSequence charSequence, int i6, int i7) {
            int mo3343a = this.f3329a.mo3343a(charSequence, i6, i7);
            if (mo3343a == 0) {
                return true;
            }
            if (mo3343a != 1) {
                return mo3345a();
            }
            return false;
        }

        /* renamed from: a */
        protected abstract boolean mo3345a();

        @Override // androidx.core.text.InterfaceC0612p
        public boolean isRtl(CharSequence charSequence, int i6, int i7) {
            if (charSequence == null || i6 < 0 || i7 < 0 || charSequence.length() - i7 < i6) {
                throw new IllegalArgumentException();
            }
            return this.f3329a == null ? mo3345a() : m3344b(charSequence, i6, i7);
        }
    }

    /* renamed from: androidx.core.text.q$e */
    private static class e extends d {

        /* renamed from: b */
        private final boolean f3330b;

        e(c cVar, boolean z5) {
            super(cVar);
            this.f3330b = z5;
        }

        @Override // androidx.core.text.C0613q.d
        /* renamed from: a */
        protected boolean mo3345a() {
            return this.f3330b;
        }
    }

    /* renamed from: androidx.core.text.q$f */
    private static class f extends d {

        /* renamed from: b */
        static final f f3331b = new f();

        f() {
            super(null);
        }

        @Override // androidx.core.text.C0613q.d
        /* renamed from: a */
        protected boolean mo3345a() {
            return C0614r.m3346a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f3328a;
        f3322c = new e(bVar, false);
        f3323d = new e(bVar, true);
        f3324e = new e(a.f3326b, false);
        f3325f = f.f3331b;
    }

    /* renamed from: a */
    static int m3341a(int i6) {
        if (i6 != 0) {
            return (i6 == 1 || i6 == 2) ? 0 : 2;
        }
        return 1;
    }

    /* renamed from: b */
    static int m3342b(int i6) {
        if (i6 != 0) {
            if (i6 == 1 || i6 == 2) {
                return 0;
            }
            switch (i6) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
