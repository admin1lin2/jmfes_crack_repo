package androidx.core.view;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.C0697g4;
import p071k.C2613g;

/* renamed from: androidx.core.view.g4 */
/* loaded from: classes.dex */
public final class C0697g4 {

    /* renamed from: a */
    private final e f3447a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.core.view.g4$a */
    static class a extends e {

        /* renamed from: a */
        protected final Window f3448a;

        /* renamed from: b */
        private final View f3449b;

        a(Window window, View view) {
            this.f3448a = window;
            this.f3449b = view;
        }

        /* renamed from: f */
        private void m3858f(int i6) {
            if (i6 == 1) {
                m3863h(4);
            } else if (i6 == 2) {
                m3863h(2);
            } else {
                if (i6 != 8) {
                    return;
                }
                ((InputMethodManager) this.f3448a.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f3448a.getDecorView().getWindowToken(), 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public static /* synthetic */ void m3859g(View view) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
        }

        /* renamed from: j */
        private void m3860j(int i6) {
            if (i6 == 1) {
                m3865k(4);
                m3866l(1024);
                return;
            }
            if (i6 == 2) {
                m3865k(2);
                return;
            }
            if (i6 != 8) {
                return;
            }
            final View view = this.f3449b;
            if (view.isInEditMode() || view.onCheckIsTextEditor()) {
                view.requestFocus();
            } else {
                view = this.f3448a.getCurrentFocus();
            }
            if (view == null) {
                view = this.f3448a.findViewById(R.id.content);
            }
            if (view == null || !view.hasWindowFocus()) {
                return;
            }
            view.post(new Runnable() { // from class: androidx.core.view.f4
                @Override // java.lang.Runnable
                public final void run() {
                    C0697g4.a.m3859g(view);
                }
            });
        }

        @Override // androidx.core.view.C0697g4.e
        /* renamed from: a */
        void mo3861a(int i6) {
            for (int i7 = 1; i7 <= 256; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    m3858f(i7);
                }
            }
        }

        @Override // androidx.core.view.C0697g4.e
        /* renamed from: d */
        void mo3862d(int i6) {
            for (int i7 = 1; i7 <= 256; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    m3860j(i7);
                }
            }
        }

        /* renamed from: h */
        protected void m3863h(int i6) {
            View decorView = this.f3448a.getDecorView();
            decorView.setSystemUiVisibility(i6 | decorView.getSystemUiVisibility());
        }

        /* renamed from: i */
        protected void m3864i(int i6) {
            this.f3448a.addFlags(i6);
        }

        /* renamed from: k */
        protected void m3865k(int i6) {
            View decorView = this.f3448a.getDecorView();
            decorView.setSystemUiVisibility((~i6) & decorView.getSystemUiVisibility());
        }

        /* renamed from: l */
        protected void m3866l(int i6) {
            this.f3448a.clearFlags(i6);
        }
    }

    /* renamed from: androidx.core.view.g4$b */
    private static class b extends a {
        b(Window window, View view) {
            super(window, view);
        }

        @Override // androidx.core.view.C0697g4.e
        /* renamed from: c */
        public void mo3867c(boolean z5) {
            if (!z5) {
                m3865k(8192);
                return;
            }
            m3866l(67108864);
            m3864i(Integer.MIN_VALUE);
            m3863h(8192);
        }
    }

    /* renamed from: androidx.core.view.g4$c */
    private static class c extends b {
        c(Window window, View view) {
            super(window, view);
        }

        @Override // androidx.core.view.C0697g4.e
        /* renamed from: b */
        public void mo3868b(boolean z5) {
            if (!z5) {
                m3865k(16);
                return;
            }
            m3866l(134217728);
            m3864i(Integer.MIN_VALUE);
            m3863h(16);
        }
    }

    /* renamed from: androidx.core.view.g4$d */
    private static class d extends e {

        /* renamed from: a */
        final C0697g4 f3450a;

        /* renamed from: b */
        final WindowInsetsController f3451b;

        /* renamed from: c */
        private final C2613g<Object, WindowInsetsController.OnControllableInsetsChangedListener> f3452c;

        /* renamed from: d */
        protected Window f3453d;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        d(android.view.Window r2, androidx.core.view.C0697g4 r3) {
            /*
                r1 = this;
                android.view.WindowInsetsController r0 = androidx.core.view.C0709i4.m3946a(r2)
                r1.<init>(r0, r3)
                r1.f3453d = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.C0697g4.d.<init>(android.view.Window, androidx.core.view.g4):void");
        }

        d(WindowInsetsController windowInsetsController, C0697g4 c0697g4) {
            this.f3452c = new C2613g<>();
            this.f3451b = windowInsetsController;
            this.f3450a = c0697g4;
        }

        @Override // androidx.core.view.C0697g4.e
        /* renamed from: a */
        void mo3861a(int i6) {
            this.f3451b.hide(i6);
        }

        @Override // androidx.core.view.C0697g4.e
        /* renamed from: b */
        public void mo3868b(boolean z5) {
            if (z5) {
                if (this.f3453d != null) {
                    m3869e(16);
                }
                this.f3451b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f3453d != null) {
                    m3870f(16);
                }
                this.f3451b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.C0697g4.e
        /* renamed from: c */
        public void mo3867c(boolean z5) {
            if (z5) {
                if (this.f3453d != null) {
                    m3869e(8192);
                }
                this.f3451b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f3453d != null) {
                    m3870f(8192);
                }
                this.f3451b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // androidx.core.view.C0697g4.e
        /* renamed from: d */
        void mo3862d(int i6) {
            Window window = this.f3453d;
            if (window != null && (i6 & 8) != 0 && Build.VERSION.SDK_INT < 32) {
                ((InputMethodManager) window.getContext().getSystemService("input_method")).isActive();
            }
            this.f3451b.show(i6);
        }

        /* renamed from: e */
        protected void m3869e(int i6) {
            View decorView = this.f3453d.getDecorView();
            decorView.setSystemUiVisibility(i6 | decorView.getSystemUiVisibility());
        }

        /* renamed from: f */
        protected void m3870f(int i6) {
            View decorView = this.f3453d.getDecorView();
            decorView.setSystemUiVisibility((~i6) & decorView.getSystemUiVisibility());
        }
    }

    /* renamed from: androidx.core.view.g4$e */
    private static class e {
        e() {
        }

        /* renamed from: a */
        void mo3861a(int i6) {
            throw null;
        }

        /* renamed from: b */
        public void mo3868b(boolean z5) {
        }

        /* renamed from: c */
        public void mo3867c(boolean z5) {
        }

        /* renamed from: d */
        void mo3862d(int i6) {
            throw null;
        }
    }

    public C0697g4(Window window, View view) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            this.f3447a = new d(window, this);
        } else {
            this.f3447a = i6 >= 26 ? new c(window, view) : i6 >= 23 ? new b(window, view) : new a(window, view);
        }
    }

    @Deprecated
    private C0697g4(WindowInsetsController windowInsetsController) {
        this.f3447a = new d(windowInsetsController, this);
    }

    @Deprecated
    /* renamed from: e */
    public static C0697g4 m3852e(WindowInsetsController windowInsetsController) {
        return new C0697g4(windowInsetsController);
    }

    /* renamed from: a */
    public void m3853a(int i6) {
        this.f3447a.mo3861a(i6);
    }

    /* renamed from: b */
    public void m3854b(boolean z5) {
        this.f3447a.mo3868b(z5);
    }

    /* renamed from: c */
    public void m3855c(boolean z5) {
        this.f3447a.mo3867c(z5);
    }

    /* renamed from: d */
    public void m3856d(int i6) {
        this.f3447a.mo3862d(i6);
    }
}
