package androidx.appcompat.app;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.AbstractC0148b;
import androidx.appcompat.view.C0150d;
import androidx.appcompat.view.C0152f;
import androidx.appcompat.view.C0153g;
import androidx.appcompat.view.WindowCallbackC0157k;
import androidx.appcompat.view.menu.C0166e;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.view.menu.InterfaceC0174m;
import androidx.appcompat.view.menu.InterfaceC0175n;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0285g;
import androidx.appcompat.widget.C0312m2;
import androidx.appcompat.widget.C0348v2;
import androidx.appcompat.widget.C0352w2;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.InterfaceC0303k1;
import androidx.core.app.C0475b;
import androidx.core.app.C0492s;
import androidx.core.content.C0502a;
import androidx.core.content.res.C0517h;
import androidx.core.util.C0617c;
import androidx.core.view.C0664b1;
import androidx.core.view.C0672c3;
import androidx.core.view.C0684e3;
import androidx.core.view.C0708i3;
import androidx.core.view.C0757s;
import androidx.core.view.C0762t;
import androidx.core.view.InterfaceC0758s0;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import p014c.C1358a;
import p014c.C1360c;
import p014c.C1363f;
import p014c.C1364g;
import p014c.C1366i;
import p014c.C1367j;
import p022d.C2348a;
import p071k.C2613g;

/* loaded from: classes.dex */
class AppCompatDelegateImpl extends AbstractC0133d implements C0168g.a, LayoutInflater.Factory2 {

    /* renamed from: f0 */
    private static final C2613g<String, Integer> f363f0 = new C2613g<>();

    /* renamed from: g0 */
    private static final boolean f364g0 = false;

    /* renamed from: h0 */
    private static final int[] f365h0 = {R.attr.windowBackground};

    /* renamed from: i0 */
    private static final boolean f366i0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: j0 */
    private static final boolean f367j0 = true;

    /* renamed from: A */
    private TextView f368A;

    /* renamed from: B */
    private View f369B;

    /* renamed from: C */
    private boolean f370C;

    /* renamed from: D */
    private boolean f371D;

    /* renamed from: E */
    boolean f372E;

    /* renamed from: F */
    boolean f373F;

    /* renamed from: G */
    boolean f374G;

    /* renamed from: H */
    boolean f375H;

    /* renamed from: I */
    boolean f376I;

    /* renamed from: J */
    private boolean f377J;

    /* renamed from: K */
    private PanelFeatureState[] f378K;

    /* renamed from: L */
    private PanelFeatureState f379L;

    /* renamed from: M */
    private boolean f380M;

    /* renamed from: N */
    private boolean f381N;

    /* renamed from: O */
    private boolean f382O;

    /* renamed from: P */
    boolean f383P;

    /* renamed from: Q */
    private Configuration f384Q;

    /* renamed from: R */
    private int f385R;

    /* renamed from: S */
    private int f386S;

    /* renamed from: T */
    private boolean f387T;

    /* renamed from: U */
    private boolean f388U;

    /* renamed from: V */
    private AbstractC0125o f389V;

    /* renamed from: W */
    private AbstractC0125o f390W;

    /* renamed from: X */
    boolean f391X;

    /* renamed from: Y */
    int f392Y;

    /* renamed from: Z */
    private final Runnable f393Z;

    /* renamed from: a0 */
    private boolean f394a0;

    /* renamed from: b0 */
    private Rect f395b0;

    /* renamed from: c0 */
    private Rect f396c0;

    /* renamed from: d0 */
    private C0141l f397d0;

    /* renamed from: e0 */
    private C0142m f398e0;

    /* renamed from: h */
    final Object f399h;

    /* renamed from: i */
    final Context f400i;

    /* renamed from: j */
    Window f401j;

    /* renamed from: k */
    private C0123m f402k;

    /* renamed from: l */
    final InterfaceC0132c f403l;

    /* renamed from: m */
    ActionBar f404m;

    /* renamed from: n */
    MenuInflater f405n;

    /* renamed from: o */
    private CharSequence f406o;

    /* renamed from: p */
    private InterfaceC0303k1 f407p;

    /* renamed from: q */
    private C0117g f408q;

    /* renamed from: r */
    private C0129s f409r;

    /* renamed from: s */
    AbstractC0148b f410s;

    /* renamed from: t */
    ActionBarContextView f411t;

    /* renamed from: u */
    PopupWindow f412u;

    /* renamed from: v */
    Runnable f413v;

    /* renamed from: w */
    C0672c3 f414w;

    /* renamed from: x */
    private boolean f415x;

    /* renamed from: y */
    private boolean f416y;

    /* renamed from: z */
    ViewGroup f417z;

    protected static final class PanelFeatureState {

        /* renamed from: a */
        int f418a;

        /* renamed from: b */
        int f419b;

        /* renamed from: c */
        int f420c;

        /* renamed from: d */
        int f421d;

        /* renamed from: e */
        int f422e;

        /* renamed from: f */
        int f423f;

        /* renamed from: g */
        ViewGroup f424g;

        /* renamed from: h */
        View f425h;

        /* renamed from: i */
        View f426i;

        /* renamed from: j */
        C0168g f427j;

        /* renamed from: k */
        C0166e f428k;

        /* renamed from: l */
        Context f429l;

        /* renamed from: m */
        boolean f430m;

        /* renamed from: n */
        boolean f431n;

        /* renamed from: o */
        boolean f432o;

        /* renamed from: p */
        public boolean f433p;

        /* renamed from: q */
        boolean f434q = false;

        /* renamed from: r */
        boolean f435r;

        /* renamed from: s */
        Bundle f436s;

        @SuppressLint({"BanParcelableUsage"})
        private static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new C0110a();

            /* renamed from: c */
            int f437c;

            /* renamed from: f */
            boolean f438f;

            /* renamed from: g */
            Bundle f439g;

            /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState$a */
            class C0110a implements Parcelable.ClassLoaderCreator<SavedState> {
                C0110a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.m413f(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.m413f(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i6) {
                    return new SavedState[i6];
                }
            }

            SavedState() {
            }

            /* renamed from: f */
            static SavedState m413f(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f437c = parcel.readInt();
                boolean z5 = parcel.readInt() == 1;
                savedState.f438f = z5;
                if (z5) {
                    savedState.f439g = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i6) {
                parcel.writeInt(this.f437c);
                parcel.writeInt(this.f438f ? 1 : 0);
                if (this.f438f) {
                    parcel.writeBundle(this.f439g);
                }
            }
        }

        PanelFeatureState(int i6) {
            this.f418a = i6;
        }

        /* renamed from: a */
        InterfaceC0175n m409a(InterfaceC0174m.a aVar) {
            if (this.f427j == null) {
                return null;
            }
            if (this.f428k == null) {
                C0166e c0166e = new C0166e(this.f429l, C1364g.abc_list_menu_item_layout);
                this.f428k = c0166e;
                c0166e.mo640m(aVar);
                this.f427j.m723b(this.f428k);
            }
            return this.f428k.m679c(this.f424g);
        }

        /* renamed from: b */
        public boolean m410b() {
            if (this.f425h == null) {
                return false;
            }
            return this.f426i != null || this.f428k.m678a().getCount() > 0;
        }

        /* renamed from: c */
        void m411c(C0168g c0168g) {
            C0166e c0166e;
            C0168g c0168g2 = this.f427j;
            if (c0168g == c0168g2) {
                return;
            }
            if (c0168g2 != null) {
                c0168g2.m712Q(this.f428k);
            }
            this.f427j = c0168g;
            if (c0168g == null || (c0166e = this.f428k) == null) {
                return;
            }
            c0168g.m723b(c0166e);
        }

        /* renamed from: d */
        void m412d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(C1358a.actionBarPopupTheme, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                newTheme.applyStyle(i6, true);
            }
            newTheme.resolveAttribute(C1358a.panelMenuListTheme, typedValue, true);
            int i7 = typedValue.resourceId;
            if (i7 == 0) {
                i7 = C1366i.Theme_AppCompat_CompactMenu;
            }
            newTheme.applyStyle(i7, true);
            C0150d c0150d = new C0150d(context, 0);
            c0150d.getTheme().setTo(newTheme);
            this.f429l = c0150d;
            TypedArray obtainStyledAttributes = c0150d.obtainStyledAttributes(C1367j.AppCompatTheme);
            this.f419b = obtainStyledAttributes.getResourceId(C1367j.AppCompatTheme_panelBackground, 0);
            this.f423f = obtainStyledAttributes.getResourceId(C1367j.AppCompatTheme_android_windowAnimationStyle, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$a */
    class RunnableC0111a implements Runnable {
        RunnableC0111a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.f392Y & 1) != 0) {
                appCompatDelegateImpl.m373V(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.f392Y & 4096) != 0) {
                appCompatDelegateImpl2.m373V(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.f391X = false;
            appCompatDelegateImpl3.f392Y = 0;
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$b */
    class C0112b implements InterfaceC0758s0 {
        C0112b() {
        }

        @Override // androidx.core.view.InterfaceC0758s0
        /* renamed from: a */
        public C0708i3 mo417a(View view, C0708i3 c0708i3) {
            int m3895l = c0708i3.m3895l();
            int m367M0 = AppCompatDelegateImpl.this.m367M0(c0708i3, null);
            if (m3895l != m367M0) {
                c0708i3 = c0708i3.m3899q(c0708i3.m3893j(), m367M0, c0708i3.m3894k(), c0708i3.m3892i());
            }
            return C0664b1.m3610g0(view, c0708i3);
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$c */
    class C0113c implements ContentFrameLayout.InterfaceC0215a {
        C0113c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.InterfaceC0215a
        /* renamed from: a */
        public void mo418a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.InterfaceC0215a
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.m371T();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$d */
    class RunnableC0114d implements Runnable {

        /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$d$a */
        class a extends C0684e3 {
            a() {
            }

            @Override // androidx.core.view.InterfaceC0678d3
            /* renamed from: b */
            public void mo419b(View view) {
                AppCompatDelegateImpl.this.f411t.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f414w.m3823h(null);
                AppCompatDelegateImpl.this.f414w = null;
            }

            @Override // androidx.core.view.C0684e3, androidx.core.view.InterfaceC0678d3
            /* renamed from: c */
            public void mo420c(View view) {
                AppCompatDelegateImpl.this.f411t.setVisibility(0);
            }
        }

        RunnableC0114d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.f412u.showAtLocation(appCompatDelegateImpl.f411t, 55, 0, 0);
            AppCompatDelegateImpl.this.m374W();
            if (!AppCompatDelegateImpl.this.m360E0()) {
                AppCompatDelegateImpl.this.f411t.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f411t.setVisibility(0);
            } else {
                AppCompatDelegateImpl.this.f411t.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f414w = C0664b1.m3605e(appCompatDelegateImpl2.f411t).m3818b(1.0f);
                AppCompatDelegateImpl.this.f414w.m3823h(new a());
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$e */
    class C0115e extends C0684e3 {
        C0115e() {
        }

        @Override // androidx.core.view.InterfaceC0678d3
        /* renamed from: b */
        public void mo419b(View view) {
            AppCompatDelegateImpl.this.f411t.setAlpha(1.0f);
            AppCompatDelegateImpl.this.f414w.m3823h(null);
            AppCompatDelegateImpl.this.f414w = null;
        }

        @Override // androidx.core.view.C0684e3, androidx.core.view.InterfaceC0678d3
        /* renamed from: c */
        public void mo420c(View view) {
            AppCompatDelegateImpl.this.f411t.setVisibility(0);
            if (AppCompatDelegateImpl.this.f411t.getParent() instanceof View) {
                C0664b1.m3632r0((View) AppCompatDelegateImpl.this.f411t.getParent());
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$f */
    private class C0116f implements InterfaceC0130a {
        C0116f() {
        }

        @Override // androidx.appcompat.app.InterfaceC0130a
        /* renamed from: a */
        public void mo421a(Drawable drawable, int i6) {
            ActionBar mo388n = AppCompatDelegateImpl.this.mo388n();
            if (mo388n != null) {
                mo388n.mo268u(drawable);
                mo388n.mo267t(i6);
            }
        }

        @Override // androidx.appcompat.app.InterfaceC0130a
        /* renamed from: b */
        public Context mo422b() {
            return AppCompatDelegateImpl.this.m378b0();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$g */
    private final class C0117g implements InterfaceC0174m.a {
        C0117g() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m.a
        /* renamed from: b */
        public void mo423b(C0168g c0168g, boolean z5) {
            AppCompatDelegateImpl.this.m366M(c0168g);
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m.a
        /* renamed from: c */
        public boolean mo424c(C0168g c0168g) {
            Window.Callback m383g0 = AppCompatDelegateImpl.this.m383g0();
            if (m383g0 == null) {
                return true;
            }
            m383g0.onMenuOpened(108, c0168g);
            return true;
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$h */
    class C0118h implements AbstractC0148b.a {

        /* renamed from: a */
        private AbstractC0148b.a f448a;

        /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$h$a */
        class a extends C0684e3 {
            a() {
            }

            @Override // androidx.core.view.InterfaceC0678d3
            /* renamed from: b */
            public void mo419b(View view) {
                AppCompatDelegateImpl.this.f411t.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.f412u;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.f411t.getParent() instanceof View) {
                    C0664b1.m3632r0((View) AppCompatDelegateImpl.this.f411t.getParent());
                }
                AppCompatDelegateImpl.this.f411t.m816k();
                AppCompatDelegateImpl.this.f414w.m3823h(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f414w = null;
                C0664b1.m3632r0(appCompatDelegateImpl2.f417z);
            }
        }

        public C0118h(AbstractC0148b.a aVar) {
            this.f448a = aVar;
        }

        @Override // androidx.appcompat.view.AbstractC0148b.a
        /* renamed from: a */
        public boolean mo425a(AbstractC0148b abstractC0148b, Menu menu) {
            C0664b1.m3632r0(AppCompatDelegateImpl.this.f417z);
            return this.f448a.mo425a(abstractC0148b, menu);
        }

        @Override // androidx.appcompat.view.AbstractC0148b.a
        /* renamed from: b */
        public void mo426b(AbstractC0148b abstractC0148b) {
            this.f448a.mo426b(abstractC0148b);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.f412u != null) {
                appCompatDelegateImpl.f401j.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f413v);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f411t != null) {
                appCompatDelegateImpl2.m374W();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f414w = C0664b1.m3605e(appCompatDelegateImpl3.f411t).m3818b(0.0f);
                AppCompatDelegateImpl.this.f414w.m3823h(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            InterfaceC0132c interfaceC0132c = appCompatDelegateImpl4.f403l;
            if (interfaceC0132c != null) {
                interfaceC0132c.mo317i(appCompatDelegateImpl4.f410s);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.f410s = null;
            C0664b1.m3632r0(appCompatDelegateImpl5.f417z);
        }

        @Override // androidx.appcompat.view.AbstractC0148b.a
        /* renamed from: c */
        public boolean mo427c(AbstractC0148b abstractC0148b, MenuItem menuItem) {
            return this.f448a.mo427c(abstractC0148b, menuItem);
        }

        @Override // androidx.appcompat.view.AbstractC0148b.a
        /* renamed from: d */
        public boolean mo428d(AbstractC0148b abstractC0148b, Menu menu) {
            return this.f448a.mo428d(abstractC0148b, menu);
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$i */
    static class C0119i {
        /* renamed from: a */
        static Context m429a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        /* renamed from: b */
        static void m430b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i6 = configuration.densityDpi;
            int i7 = configuration2.densityDpi;
            if (i6 != i7) {
                configuration3.densityDpi = i7;
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$j */
    static class C0120j {
        /* renamed from: a */
        static boolean m431a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$k */
    static class C0121k {
        /* renamed from: a */
        static void m432a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales;
            LocaleList locales2;
            boolean equals;
            locales = configuration.getLocales();
            locales2 = configuration2.getLocales();
            equals = locales.equals(locales2);
            if (equals) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$l */
    static class C0122l {
        /* renamed from: a */
        static void m433a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i6;
            int i7;
            int i8;
            int i9;
            int i10;
            int i11;
            int i12;
            int i13;
            i6 = configuration.colorMode;
            int i14 = i6 & 3;
            i7 = configuration2.colorMode;
            if (i14 != (i7 & 3)) {
                i12 = configuration3.colorMode;
                i13 = configuration2.colorMode;
                configuration3.colorMode = i12 | (i13 & 3);
            }
            i8 = configuration.colorMode;
            int i15 = i8 & 12;
            i9 = configuration2.colorMode;
            if (i15 != (i9 & 12)) {
                i10 = configuration3.colorMode;
                i11 = configuration2.colorMode;
                configuration3.colorMode = i10 | (i11 & 12);
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$m */
    class C0123m extends WindowCallbackC0157k {

        /* renamed from: f */
        private boolean f451f;

        /* renamed from: g */
        private boolean f452g;

        /* renamed from: h */
        private boolean f453h;

        C0123m(Window.Callback callback) {
            super(callback);
        }

        /* renamed from: b */
        public boolean m434b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f452g = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f452g = false;
            }
        }

        /* renamed from: c */
        public void m435c(Window.Callback callback) {
            try {
                this.f451f = true;
                callback.onContentChanged();
            } finally {
                this.f451f = false;
            }
        }

        /* renamed from: d */
        public void m436d(Window.Callback callback, int i6, Menu menu) {
            try {
                this.f453h = true;
                callback.onPanelClosed(i6, menu);
            } finally {
                this.f453h = false;
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackC0157k, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.f452g ? m602a().dispatchKeyEvent(keyEvent) : AppCompatDelegateImpl.this.m372U(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackC0157k, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.m398s0(keyEvent.getKeyCode(), keyEvent);
        }

        /* renamed from: e */
        final ActionMode m437e(ActionMode.Callback callback) {
            C0152f.a aVar = new C0152f.a(AppCompatDelegateImpl.this.f400i, callback);
            AbstractC0148b m363G0 = AppCompatDelegateImpl.this.m363G0(aVar);
            if (m363G0 != null) {
                return aVar.m578e(m363G0);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f451f) {
                m602a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackC0157k, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i6, Menu menu) {
            if (i6 != 0 || (menu instanceof C0168g)) {
                return super.onCreatePanelMenu(i6, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.WindowCallbackC0157k, android.view.Window.Callback
        public View onCreatePanelView(int i6) {
            return super.onCreatePanelView(i6);
        }

        @Override // androidx.appcompat.view.WindowCallbackC0157k, android.view.Window.Callback
        public boolean onMenuOpened(int i6, Menu menu) {
            super.onMenuOpened(i6, menu);
            AppCompatDelegateImpl.this.m403v0(i6);
            return true;
        }

        @Override // androidx.appcompat.view.WindowCallbackC0157k, android.view.Window.Callback
        public void onPanelClosed(int i6, Menu menu) {
            if (this.f453h) {
                m602a().onPanelClosed(i6, menu);
            } else {
                super.onPanelClosed(i6, menu);
                AppCompatDelegateImpl.this.m405w0(i6);
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackC0157k, android.view.Window.Callback
        public boolean onPreparePanel(int i6, View view, Menu menu) {
            C0168g c0168g = menu instanceof C0168g ? (C0168g) menu : null;
            if (i6 == 0 && c0168g == null) {
                return false;
            }
            if (c0168g != null) {
                c0168g.m730e0(true);
            }
            boolean onPreparePanel = super.onPreparePanel(i6, view, menu);
            if (c0168g != null) {
                c0168g.m730e0(false);
            }
            return onPreparePanel;
        }

        @Override // androidx.appcompat.view.WindowCallbackC0157k, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i6) {
            C0168g c0168g;
            PanelFeatureState m380e0 = AppCompatDelegateImpl.this.m380e0(0, true);
            if (m380e0 == null || (c0168g = m380e0.f427j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i6);
            } else {
                super.onProvideKeyboardShortcuts(list, c0168g, i6);
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackC0157k, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return AppCompatDelegateImpl.this.m389n0() ? m437e(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // androidx.appcompat.view.WindowCallbackC0157k, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i6) {
            return (AppCompatDelegateImpl.this.m389n0() && i6 == 0) ? m437e(callback) : super.onWindowStartingActionMode(callback, i6);
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$n */
    private class C0124n extends AbstractC0125o {

        /* renamed from: c */
        private final PowerManager f455c;

        C0124n(Context context) {
            super();
            this.f455c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0125o
        /* renamed from: b */
        IntentFilter mo438b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0125o
        /* renamed from: c */
        public int mo439c() {
            return C0120j.m431a(this.f455c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0125o
        /* renamed from: d */
        public void mo440d() {
            AppCompatDelegateImpl.this.m362G();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$o */
    abstract class AbstractC0125o {

        /* renamed from: a */
        private BroadcastReceiver f457a;

        /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$o$a */
        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                AbstractC0125o.this.mo440d();
            }
        }

        AbstractC0125o() {
        }

        /* renamed from: a */
        void m441a() {
            BroadcastReceiver broadcastReceiver = this.f457a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f400i.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f457a = null;
            }
        }

        /* renamed from: b */
        abstract IntentFilter mo438b();

        /* renamed from: c */
        abstract int mo439c();

        /* renamed from: d */
        abstract void mo440d();

        /* renamed from: e */
        void m442e() {
            m441a();
            IntentFilter mo438b = mo438b();
            if (mo438b == null || mo438b.countActions() == 0) {
                return;
            }
            if (this.f457a == null) {
                this.f457a = new a();
            }
            AppCompatDelegateImpl.this.f400i.registerReceiver(this.f457a, mo438b);
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$p */
    private class C0126p extends AbstractC0125o {

        /* renamed from: c */
        private final C0145p f460c;

        C0126p(C0145p c0145p) {
            super();
            this.f460c = c0145p;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0125o
        /* renamed from: b */
        IntentFilter mo438b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0125o
        /* renamed from: c */
        public int mo439c() {
            return this.f460c.m519d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0125o
        /* renamed from: d */
        public void mo440d() {
            AppCompatDelegateImpl.this.m362G();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$q */
    private static class C0127q {
        /* renamed from: a */
        static void m443a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$r */
    private class C0128r extends ContentFrameLayout {
        public C0128r(Context context) {
            super(context);
        }

        /* renamed from: a */
        private boolean m444a(int i6, int i7) {
            return i6 < -5 || i7 < -5 || i6 > getWidth() + 5 || i7 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m372U(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m444a((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.m368O(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i6) {
            setBackgroundDrawable(C2348a.m12578b(getContext(), i6));
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$s */
    private final class C0129s implements InterfaceC0174m.a {
        C0129s() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m.a
        /* renamed from: b */
        public void mo423b(C0168g c0168g, boolean z5) {
            C0168g mo702F = c0168g.mo702F();
            boolean z6 = mo702F != c0168g;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z6) {
                c0168g = mo702F;
            }
            PanelFeatureState m375Z = appCompatDelegateImpl.m375Z(c0168g);
            if (m375Z != null) {
                if (!z6) {
                    AppCompatDelegateImpl.this.m369P(m375Z, z5);
                } else {
                    AppCompatDelegateImpl.this.m365L(m375Z.f418a, m375Z, mo702F);
                    AppCompatDelegateImpl.this.m369P(m375Z, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m.a
        /* renamed from: c */
        public boolean mo424c(C0168g c0168g) {
            Window.Callback m383g0;
            if (c0168g != c0168g.mo702F()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.f372E || (m383g0 = appCompatDelegateImpl.m383g0()) == null || AppCompatDelegateImpl.this.f383P) {
                return true;
            }
            m383g0.onMenuOpened(108, c0168g);
            return true;
        }
    }

    AppCompatDelegateImpl(Activity activity, InterfaceC0132c interfaceC0132c) {
        this(activity, null, interfaceC0132c, activity);
    }

    AppCompatDelegateImpl(Dialog dialog, InterfaceC0132c interfaceC0132c) {
        this(dialog.getContext(), dialog.getWindow(), interfaceC0132c, dialog);
    }

    private AppCompatDelegateImpl(Context context, Window window, InterfaceC0132c interfaceC0132c, Object obj) {
        C2613g<String, Integer> c2613g;
        Integer num;
        AppCompatActivity m333J0;
        this.f414w = null;
        this.f415x = true;
        this.f385R = -100;
        this.f393Z = new RunnableC0111a();
        this.f400i = context;
        this.f403l = interfaceC0132c;
        this.f399h = obj;
        if (this.f385R == -100 && (obj instanceof Dialog) && (m333J0 = m333J0()) != null) {
            this.f385R = m333J0.m310b0().mo386l();
        }
        if (this.f385R == -100 && (num = (c2613g = f363f0).get(obj.getClass().getName())) != null) {
            this.f385R = num.intValue();
            c2613g.remove(obj.getClass().getName());
        }
        if (window != null) {
            m332J(window);
        }
        C0285g.m1219h();
    }

    /* renamed from: A0 */
    private boolean m324A0(PanelFeatureState panelFeatureState, int i6, KeyEvent keyEvent, int i7) {
        C0168g c0168g;
        boolean z5 = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f430m || m325B0(panelFeatureState, keyEvent)) && (c0168g = panelFeatureState.f427j) != null) {
            z5 = c0168g.performShortcut(i6, keyEvent, i7);
        }
        if (z5 && (i7 & 1) == 0 && this.f407p == null) {
            m369P(panelFeatureState, true);
        }
        return z5;
    }

    /* renamed from: B0 */
    private boolean m325B0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        InterfaceC0303k1 interfaceC0303k1;
        InterfaceC0303k1 interfaceC0303k12;
        InterfaceC0303k1 interfaceC0303k13;
        if (this.f383P) {
            return false;
        }
        if (panelFeatureState.f430m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.f379L;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            m369P(panelFeatureState2, false);
        }
        Window.Callback m383g0 = m383g0();
        if (m383g0 != null) {
            panelFeatureState.f426i = m383g0.onCreatePanelView(panelFeatureState.f418a);
        }
        int i6 = panelFeatureState.f418a;
        boolean z5 = i6 == 0 || i6 == 108;
        if (z5 && (interfaceC0303k13 = this.f407p) != null) {
            interfaceC0303k13.setMenuPrepared();
        }
        if (panelFeatureState.f426i == null) {
            if (z5) {
                m408z0();
            }
            C0168g c0168g = panelFeatureState.f427j;
            if (c0168g == null || panelFeatureState.f435r) {
                if (c0168g == null && (!m349k0(panelFeatureState) || panelFeatureState.f427j == null)) {
                    return false;
                }
                if (z5 && this.f407p != null) {
                    if (this.f408q == null) {
                        this.f408q = new C0117g();
                    }
                    this.f407p.setMenu(panelFeatureState.f427j, this.f408q);
                }
                panelFeatureState.f427j.m734h0();
                if (!m383g0.onCreatePanelMenu(panelFeatureState.f418a, panelFeatureState.f427j)) {
                    panelFeatureState.m411c(null);
                    if (z5 && (interfaceC0303k1 = this.f407p) != null) {
                        interfaceC0303k1.setMenu(null, this.f408q);
                    }
                    return false;
                }
                panelFeatureState.f435r = false;
            }
            panelFeatureState.f427j.m734h0();
            Bundle bundle = panelFeatureState.f436s;
            if (bundle != null) {
                panelFeatureState.f427j.m713R(bundle);
                panelFeatureState.f436s = null;
            }
            if (!m383g0.onPreparePanel(0, panelFeatureState.f426i, panelFeatureState.f427j)) {
                if (z5 && (interfaceC0303k12 = this.f407p) != null) {
                    interfaceC0303k12.setMenu(null, this.f408q);
                }
                panelFeatureState.f427j.m732g0();
                return false;
            }
            boolean z6 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.f433p = z6;
            panelFeatureState.f427j.setQwertyMode(z6);
            panelFeatureState.f427j.m732g0();
        }
        panelFeatureState.f430m = true;
        panelFeatureState.f431n = false;
        this.f379L = panelFeatureState;
        return true;
    }

    /* renamed from: C0 */
    private void m326C0(boolean z5) {
        InterfaceC0303k1 interfaceC0303k1 = this.f407p;
        if (interfaceC0303k1 == null || !interfaceC0303k1.mo830e() || (ViewConfiguration.get(this.f400i).hasPermanentMenuKey() && !this.f407p.mo827b())) {
            PanelFeatureState m380e0 = m380e0(0, true);
            m380e0.f434q = true;
            m369P(m380e0, false);
            m354y0(m380e0, null);
            return;
        }
        Window.Callback m383g0 = m383g0();
        if (this.f407p.mo826a() && z5) {
            this.f407p.mo828c();
            if (this.f383P) {
                return;
            }
            m383g0.onPanelClosed(108, m380e0(0, true).f427j);
            return;
        }
        if (m383g0 == null || this.f383P) {
            return;
        }
        if (this.f391X && (this.f392Y & 1) != 0) {
            this.f401j.getDecorView().removeCallbacks(this.f393Z);
            this.f393Z.run();
        }
        PanelFeatureState m380e02 = m380e0(0, true);
        C0168g c0168g = m380e02.f427j;
        if (c0168g == null || m380e02.f435r || !m383g0.onPreparePanel(0, m380e02.f426i, c0168g)) {
            return;
        }
        m383g0.onMenuOpened(108, m380e02.f427j);
        this.f407p.mo829d();
    }

    /* renamed from: D0 */
    private int m327D0(int i6) {
        if (i6 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i6 != 9) {
            return i6;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    /* renamed from: F0 */
    private boolean m328F0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f401j.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || C0664b1.m3594X((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    /* renamed from: H */
    private boolean m329H(boolean z5) {
        if (this.f383P) {
            return false;
        }
        int m334K = m334K();
        boolean m335K0 = m335K0(m391o0(this.f400i, m334K), z5);
        if (m334K == 0) {
            m345d0(this.f400i).m442e();
        } else {
            AbstractC0125o abstractC0125o = this.f389V;
            if (abstractC0125o != null) {
                abstractC0125o.m441a();
            }
        }
        if (m334K == 3) {
            m344c0(this.f400i).m442e();
        } else {
            AbstractC0125o abstractC0125o2 = this.f390W;
            if (abstractC0125o2 != null) {
                abstractC0125o2.m441a();
            }
        }
        return m335K0;
    }

    /* renamed from: I */
    private void m330I() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f417z.findViewById(R.id.content);
        View decorView = this.f401j.getDecorView();
        contentFrameLayout.setDecorPadding(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f400i.obtainStyledAttributes(C1367j.AppCompatTheme);
        obtainStyledAttributes.getValue(C1367j.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(C1367j.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        int i6 = C1367j.AppCompatTheme_windowFixedWidthMajor;
        if (obtainStyledAttributes.hasValue(i6)) {
            obtainStyledAttributes.getValue(i6, contentFrameLayout.getFixedWidthMajor());
        }
        int i7 = C1367j.AppCompatTheme_windowFixedWidthMinor;
        if (obtainStyledAttributes.hasValue(i7)) {
            obtainStyledAttributes.getValue(i7, contentFrameLayout.getFixedWidthMinor());
        }
        int i8 = C1367j.AppCompatTheme_windowFixedHeightMajor;
        if (obtainStyledAttributes.hasValue(i8)) {
            obtainStyledAttributes.getValue(i8, contentFrameLayout.getFixedHeightMajor());
        }
        int i9 = C1367j.AppCompatTheme_windowFixedHeightMinor;
        if (obtainStyledAttributes.hasValue(i9)) {
            obtainStyledAttributes.getValue(i9, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    /* renamed from: I0 */
    private void m331I0() {
        if (this.f416y) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* renamed from: J */
    private void m332J(Window window) {
        if (this.f401j != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof C0123m) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        C0123m c0123m = new C0123m(callback);
        this.f402k = c0123m;
        window.setCallback(c0123m);
        C0312m2 m1331u = C0312m2.m1331u(this.f400i, null, f365h0);
        Drawable m1340h = m1331u.m1340h(0);
        if (m1340h != null) {
            window.setBackgroundDrawable(m1340h);
        }
        m1331u.m1352w();
        this.f401j = window;
    }

    /* renamed from: J0 */
    private AppCompatActivity m333J0() {
        for (Context context = this.f400i; context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof AppCompatActivity) {
                return (AppCompatActivity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* renamed from: K */
    private int m334K() {
        int i6 = this.f385R;
        return i6 != -100 ? i6 : AbstractC0133d.m465j();
    }

    /* renamed from: K0 */
    private boolean m335K0(int i6, boolean z5) {
        boolean z6 = false;
        Configuration m339Q = m339Q(this.f400i, i6, null, false);
        boolean m351m0 = m351m0(this.f400i);
        Configuration configuration = this.f384Q;
        if (configuration == null) {
            configuration = this.f400i.getResources().getConfiguration();
        }
        int i7 = configuration.uiMode & 48;
        int i8 = m339Q.uiMode & 48;
        boolean z7 = true;
        if (i7 != i8 && z5 && !m351m0 && this.f381N && (f366i0 || this.f382O)) {
            Object obj = this.f399h;
            if ((obj instanceof Activity) && !((Activity) obj).isChild()) {
                C0475b.m2818o((Activity) this.f399h);
                z6 = true;
            }
        }
        if (z6 || i7 == i8) {
            z7 = z6;
        } else {
            m336L0(i8, m351m0, null);
        }
        if (z7) {
            Object obj2 = this.f399h;
            if (obj2 instanceof AppCompatActivity) {
                ((AppCompatActivity) obj2).m314g0(i6);
            }
        }
        return z7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: L0 */
    private void m336L0(int i6, boolean z5, Configuration configuration) {
        Resources resources = this.f400i.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i6 | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration2, null);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 26) {
            C0143n.m506a(resources);
        }
        int i8 = this.f386S;
        if (i8 != 0) {
            this.f400i.setTheme(i8);
            if (i7 >= 23) {
                this.f400i.getTheme().applyStyle(this.f386S, true);
            }
        }
        if (z5) {
            Object obj = this.f399h;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof InterfaceC0992n) {
                    if (!((InterfaceC0992n) activity).mo200a().mo5222b().isAtLeast(Lifecycle.State.CREATED)) {
                        return;
                    }
                } else if (!this.f382O || this.f383P) {
                    return;
                }
                activity.onConfigurationChanged(configuration2);
            }
        }
    }

    /* renamed from: N */
    private void m337N() {
        AbstractC0125o abstractC0125o = this.f389V;
        if (abstractC0125o != null) {
            abstractC0125o.m441a();
        }
        AbstractC0125o abstractC0125o2 = this.f390W;
        if (abstractC0125o2 != null) {
            abstractC0125o2.m441a();
        }
    }

    /* renamed from: N0 */
    private void m338N0(View view) {
        Context context;
        int i6;
        if ((C0664b1.m3581Q(view) & 8192) != 0) {
            context = this.f400i;
            i6 = C1360c.abc_decor_view_status_guard_light;
        } else {
            context = this.f400i;
            i6 = C1360c.abc_decor_view_status_guard;
        }
        view.setBackgroundColor(C0502a.m2897b(context, i6));
    }

    /* renamed from: Q */
    private Configuration m339Q(Context context, int i6, Configuration configuration, boolean z5) {
        int i7 = i6 != 1 ? i6 != 2 ? z5 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i7 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    /* renamed from: R */
    private ViewGroup m340R() {
        ViewGroup viewGroup;
        TypedArray obtainStyledAttributes = this.f400i.obtainStyledAttributes(C1367j.AppCompatTheme);
        int i6 = C1367j.AppCompatTheme_windowActionBar;
        if (!obtainStyledAttributes.hasValue(i6)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (obtainStyledAttributes.getBoolean(C1367j.AppCompatTheme_windowNoTitle, false)) {
            mo355A(1);
        } else if (obtainStyledAttributes.getBoolean(i6, false)) {
            mo355A(108);
        }
        if (obtainStyledAttributes.getBoolean(C1367j.AppCompatTheme_windowActionBarOverlay, false)) {
            mo355A(109);
        }
        if (obtainStyledAttributes.getBoolean(C1367j.AppCompatTheme_windowActionModeOverlay, false)) {
            mo355A(10);
        }
        this.f375H = obtainStyledAttributes.getBoolean(C1367j.AppCompatTheme_android_windowIsFloating, false);
        obtainStyledAttributes.recycle();
        m342Y();
        this.f401j.getDecorView();
        LayoutInflater from = LayoutInflater.from(this.f400i);
        if (this.f376I) {
            viewGroup = (ViewGroup) from.inflate(this.f374G ? C1364g.abc_screen_simple_overlay_action_mode : C1364g.abc_screen_simple, (ViewGroup) null);
        } else if (this.f375H) {
            viewGroup = (ViewGroup) from.inflate(C1364g.abc_dialog_title_material, (ViewGroup) null);
            this.f373F = false;
            this.f372E = false;
        } else if (this.f372E) {
            TypedValue typedValue = new TypedValue();
            this.f400i.getTheme().resolveAttribute(C1358a.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C0150d(this.f400i, typedValue.resourceId) : this.f400i).inflate(C1364g.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC0303k1 interfaceC0303k1 = (InterfaceC0303k1) viewGroup.findViewById(C1363f.decor_content_parent);
            this.f407p = interfaceC0303k1;
            interfaceC0303k1.setWindowCallback(m383g0());
            if (this.f373F) {
                this.f407p.mo834i(109);
            }
            if (this.f370C) {
                this.f407p.mo834i(2);
            }
            if (this.f371D) {
                this.f407p.mo834i(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f372E + ", windowActionBarOverlay: " + this.f373F + ", android:windowIsFloating: " + this.f375H + ", windowActionModeOverlay: " + this.f374G + ", windowNoTitle: " + this.f376I + " }");
        }
        C0664b1.m3568J0(viewGroup, new C0112b());
        if (this.f407p == null) {
            this.f368A = (TextView) viewGroup.findViewById(C1363f.title);
        }
        C0352w2.m1513c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(C1363f.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f401j.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f401j.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C0113c());
        return viewGroup;
    }

    /* renamed from: X */
    private void m341X() {
        if (this.f416y) {
            return;
        }
        this.f417z = m340R();
        CharSequence m382f0 = m382f0();
        if (!TextUtils.isEmpty(m382f0)) {
            InterfaceC0303k1 interfaceC0303k1 = this.f407p;
            if (interfaceC0303k1 != null) {
                interfaceC0303k1.setWindowTitle(m382f0);
            } else if (m408z0() != null) {
                m408z0().mo271x(m382f0);
            } else {
                TextView textView = this.f368A;
                if (textView != null) {
                    textView.setText(m382f0);
                }
            }
        }
        m330I();
        m407x0(this.f417z);
        this.f416y = true;
        PanelFeatureState m380e0 = m380e0(0, false);
        if (this.f383P) {
            return;
        }
        if (m380e0 == null || m380e0.f427j == null) {
            m350l0(108);
        }
    }

    /* renamed from: Y */
    private void m342Y() {
        if (this.f401j == null) {
            Object obj = this.f399h;
            if (obj instanceof Activity) {
                m332J(((Activity) obj).getWindow());
            }
        }
        if (this.f401j == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* renamed from: a0 */
    private static Configuration m343a0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f6 = configuration.fontScale;
            float f7 = configuration2.fontScale;
            if (f6 != f7) {
                configuration3.fontScale = f7;
            }
            int i6 = configuration.mcc;
            int i7 = configuration2.mcc;
            if (i6 != i7) {
                configuration3.mcc = i7;
            }
            int i8 = configuration.mnc;
            int i9 = configuration2.mnc;
            if (i8 != i9) {
                configuration3.mnc = i9;
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 24) {
                C0121k.m432a(configuration, configuration2, configuration3);
            } else if (!C0617c.m3349a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i11 = configuration.touchscreen;
            int i12 = configuration2.touchscreen;
            if (i11 != i12) {
                configuration3.touchscreen = i12;
            }
            int i13 = configuration.keyboard;
            int i14 = configuration2.keyboard;
            if (i13 != i14) {
                configuration3.keyboard = i14;
            }
            int i15 = configuration.keyboardHidden;
            int i16 = configuration2.keyboardHidden;
            if (i15 != i16) {
                configuration3.keyboardHidden = i16;
            }
            int i17 = configuration.navigation;
            int i18 = configuration2.navigation;
            if (i17 != i18) {
                configuration3.navigation = i18;
            }
            int i19 = configuration.navigationHidden;
            int i20 = configuration2.navigationHidden;
            if (i19 != i20) {
                configuration3.navigationHidden = i20;
            }
            int i21 = configuration.orientation;
            int i22 = configuration2.orientation;
            if (i21 != i22) {
                configuration3.orientation = i22;
            }
            int i23 = configuration.screenLayout & 15;
            int i24 = configuration2.screenLayout;
            if (i23 != (i24 & 15)) {
                configuration3.screenLayout |= i24 & 15;
            }
            int i25 = configuration.screenLayout & 192;
            int i26 = configuration2.screenLayout;
            if (i25 != (i26 & 192)) {
                configuration3.screenLayout |= i26 & 192;
            }
            int i27 = configuration.screenLayout & 48;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 48)) {
                configuration3.screenLayout |= i28 & 48;
            }
            int i29 = configuration.screenLayout & 768;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 768)) {
                configuration3.screenLayout |= i30 & 768;
            }
            if (i10 >= 26) {
                C0122l.m433a(configuration, configuration2, configuration3);
            }
            int i31 = configuration.uiMode & 15;
            int i32 = configuration2.uiMode;
            if (i31 != (i32 & 15)) {
                configuration3.uiMode |= i32 & 15;
            }
            int i33 = configuration.uiMode & 48;
            int i34 = configuration2.uiMode;
            if (i33 != (i34 & 48)) {
                configuration3.uiMode |= i34 & 48;
            }
            int i35 = configuration.screenWidthDp;
            int i36 = configuration2.screenWidthDp;
            if (i35 != i36) {
                configuration3.screenWidthDp = i36;
            }
            int i37 = configuration.screenHeightDp;
            int i38 = configuration2.screenHeightDp;
            if (i37 != i38) {
                configuration3.screenHeightDp = i38;
            }
            int i39 = configuration.smallestScreenWidthDp;
            int i40 = configuration2.smallestScreenWidthDp;
            if (i39 != i40) {
                configuration3.smallestScreenWidthDp = i40;
            }
            C0119i.m430b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    /* renamed from: c0 */
    private AbstractC0125o m344c0(Context context) {
        if (this.f390W == null) {
            this.f390W = new C0124n(context);
        }
        return this.f390W;
    }

    /* renamed from: d0 */
    private AbstractC0125o m345d0(Context context) {
        if (this.f389V == null) {
            this.f389V = new C0126p(C0145p.m514a(context));
        }
        return this.f389V;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m346h0() {
        /*
            r3 = this;
            r3.m341X()
            boolean r0 = r3.f372E
            if (r0 == 0) goto L37
            androidx.appcompat.app.ActionBar r0 = r3.f404m
            if (r0 == 0) goto Lc
            goto L37
        Lc:
            java.lang.Object r0 = r3.f399h
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L20
            androidx.appcompat.app.q r0 = new androidx.appcompat.app.q
            java.lang.Object r1 = r3.f399h
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r2 = r3.f373F
            r0.<init>(r1, r2)
        L1d:
            r3.f404m = r0
            goto L2e
        L20:
            boolean r0 = r0 instanceof android.app.Dialog
            if (r0 == 0) goto L2e
            androidx.appcompat.app.q r0 = new androidx.appcompat.app.q
            java.lang.Object r1 = r3.f399h
            android.app.Dialog r1 = (android.app.Dialog) r1
            r0.<init>(r1)
            goto L1d
        L2e:
            androidx.appcompat.app.ActionBar r0 = r3.f404m
            if (r0 == 0) goto L37
            boolean r1 = r3.f394a0
            r0.mo265r(r1)
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m346h0():void");
    }

    /* renamed from: i0 */
    private boolean m347i0(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.f426i;
        if (view != null) {
            panelFeatureState.f425h = view;
            return true;
        }
        if (panelFeatureState.f427j == null) {
            return false;
        }
        if (this.f409r == null) {
            this.f409r = new C0129s();
        }
        View view2 = (View) panelFeatureState.m409a(this.f409r);
        panelFeatureState.f425h = view2;
        return view2 != null;
    }

    /* renamed from: j0 */
    private boolean m348j0(PanelFeatureState panelFeatureState) {
        panelFeatureState.m412d(m378b0());
        panelFeatureState.f424g = new C0128r(panelFeatureState.f429l);
        panelFeatureState.f420c = 81;
        return true;
    }

    /* renamed from: k0 */
    private boolean m349k0(PanelFeatureState panelFeatureState) {
        Resources.Theme theme;
        Context context = this.f400i;
        int i6 = panelFeatureState.f418a;
        if ((i6 == 0 || i6 == 108) && this.f407p != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme2 = context.getTheme();
            theme2.resolveAttribute(C1358a.actionBarTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                theme = context.getResources().newTheme();
                theme.setTo(theme2);
                theme.applyStyle(typedValue.resourceId, true);
                theme.resolveAttribute(C1358a.actionBarWidgetTheme, typedValue, true);
            } else {
                theme2.resolveAttribute(C1358a.actionBarWidgetTheme, typedValue, true);
                theme = null;
            }
            if (typedValue.resourceId != 0) {
                if (theme == null) {
                    theme = context.getResources().newTheme();
                    theme.setTo(theme2);
                }
                theme.applyStyle(typedValue.resourceId, true);
            }
            if (theme != null) {
                C0150d c0150d = new C0150d(context, 0);
                c0150d.getTheme().setTo(theme);
                context = c0150d;
            }
        }
        C0168g c0168g = new C0168g(context);
        c0168g.mo717V(this);
        panelFeatureState.m411c(c0168g);
        return true;
    }

    /* renamed from: l0 */
    private void m350l0(int i6) {
        this.f392Y = (1 << i6) | this.f392Y;
        if (this.f391X) {
            return;
        }
        C0664b1.m3622m0(this.f401j.getDecorView(), this.f393Z);
        this.f391X = true;
    }

    /* renamed from: m0 */
    private boolean m351m0(Context context) {
        if (!this.f388U && (this.f399h instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                int i6 = Build.VERSION.SDK_INT;
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f399h.getClass()), i6 >= 29 ? 269221888 : i6 >= 24 ? 786432 : 0);
                this.f387T = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e6) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e6);
                this.f387T = false;
            }
        }
        this.f388U = true;
        return this.f387T;
    }

    /* renamed from: r0 */
    private boolean m352r0(int i6, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState m380e0 = m380e0(i6, true);
        if (m380e0.f432o) {
            return false;
        }
        return m325B0(m380e0, keyEvent);
    }

    /* renamed from: u0 */
    private boolean m353u0(int i6, KeyEvent keyEvent) {
        boolean z5;
        InterfaceC0303k1 interfaceC0303k1;
        if (this.f410s != null) {
            return false;
        }
        boolean z6 = true;
        PanelFeatureState m380e0 = m380e0(i6, true);
        if (i6 != 0 || (interfaceC0303k1 = this.f407p) == null || !interfaceC0303k1.mo830e() || ViewConfiguration.get(this.f400i).hasPermanentMenuKey()) {
            boolean z7 = m380e0.f432o;
            if (z7 || m380e0.f431n) {
                m369P(m380e0, true);
                z6 = z7;
            } else {
                if (m380e0.f430m) {
                    if (m380e0.f435r) {
                        m380e0.f430m = false;
                        z5 = m325B0(m380e0, keyEvent);
                    } else {
                        z5 = true;
                    }
                    if (z5) {
                        m354y0(m380e0, keyEvent);
                    }
                }
                z6 = false;
            }
        } else if (this.f407p.mo826a()) {
            z6 = this.f407p.mo828c();
        } else {
            if (!this.f383P && m325B0(m380e0, keyEvent)) {
                z6 = this.f407p.mo829d();
            }
            z6 = false;
        }
        if (z6) {
            AudioManager audioManager = (AudioManager) this.f400i.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
        }
        return z6;
    }

    /* renamed from: y0 */
    private void m354y0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i6;
        ViewGroup.LayoutParams layoutParams;
        if (panelFeatureState.f432o || this.f383P) {
            return;
        }
        if (panelFeatureState.f418a == 0) {
            if ((this.f400i.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback m383g0 = m383g0();
        if (m383g0 != null && !m383g0.onMenuOpened(panelFeatureState.f418a, panelFeatureState.f427j)) {
            m369P(panelFeatureState, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f400i.getSystemService("window");
        if (windowManager != null && m325B0(panelFeatureState, keyEvent)) {
            ViewGroup viewGroup = panelFeatureState.f424g;
            if (viewGroup == null || panelFeatureState.f434q) {
                if (viewGroup == null) {
                    if (!m348j0(panelFeatureState) || panelFeatureState.f424g == null) {
                        return;
                    }
                } else if (panelFeatureState.f434q && viewGroup.getChildCount() > 0) {
                    panelFeatureState.f424g.removeAllViews();
                }
                if (!m347i0(panelFeatureState) || !panelFeatureState.m410b()) {
                    panelFeatureState.f434q = true;
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = panelFeatureState.f425h.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                }
                panelFeatureState.f424g.setBackgroundResource(panelFeatureState.f419b);
                ViewParent parent = panelFeatureState.f425h.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(panelFeatureState.f425h);
                }
                panelFeatureState.f424g.addView(panelFeatureState.f425h, layoutParams2);
                if (!panelFeatureState.f425h.hasFocus()) {
                    panelFeatureState.f425h.requestFocus();
                }
            } else {
                View view = panelFeatureState.f426i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i6 = -1;
                    panelFeatureState.f431n = false;
                    WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i6, -2, panelFeatureState.f421d, panelFeatureState.f422e, 1002, 8519680, -3);
                    layoutParams3.gravity = panelFeatureState.f420c;
                    layoutParams3.windowAnimations = panelFeatureState.f423f;
                    windowManager.addView(panelFeatureState.f424g, layoutParams3);
                    panelFeatureState.f432o = true;
                }
            }
            i6 = -2;
            panelFeatureState.f431n = false;
            WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i6, -2, panelFeatureState.f421d, panelFeatureState.f422e, 1002, 8519680, -3);
            layoutParams32.gravity = panelFeatureState.f420c;
            layoutParams32.windowAnimations = panelFeatureState.f423f;
            windowManager.addView(panelFeatureState.f424g, layoutParams32);
            panelFeatureState.f432o = true;
        }
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: A */
    public boolean mo355A(int i6) {
        int m327D0 = m327D0(i6);
        if (this.f376I && m327D0 == 108) {
            return false;
        }
        if (this.f372E && m327D0 == 1) {
            this.f372E = false;
        }
        if (m327D0 == 1) {
            m331I0();
            this.f376I = true;
            return true;
        }
        if (m327D0 == 2) {
            m331I0();
            this.f370C = true;
            return true;
        }
        if (m327D0 == 5) {
            m331I0();
            this.f371D = true;
            return true;
        }
        if (m327D0 == 10) {
            m331I0();
            this.f374G = true;
            return true;
        }
        if (m327D0 == 108) {
            m331I0();
            this.f372E = true;
            return true;
        }
        if (m327D0 != 109) {
            return this.f401j.requestFeature(m327D0);
        }
        m331I0();
        this.f373F = true;
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: B */
    public void mo356B(int i6) {
        m341X();
        ViewGroup viewGroup = (ViewGroup) this.f417z.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f400i).inflate(i6, viewGroup);
        this.f402k.m435c(this.f401j.getCallback());
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: C */
    public void mo357C(View view) {
        m341X();
        ViewGroup viewGroup = (ViewGroup) this.f417z.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f402k.m435c(this.f401j.getCallback());
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: D */
    public void mo358D(View view, ViewGroup.LayoutParams layoutParams) {
        m341X();
        ViewGroup viewGroup = (ViewGroup) this.f417z.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f402k.m435c(this.f401j.getCallback());
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: E */
    public void mo359E(int i6) {
        this.f386S = i6;
    }

    /* renamed from: E0 */
    final boolean m360E0() {
        ViewGroup viewGroup;
        return this.f416y && (viewGroup = this.f417z) != null && C0664b1.m3595Y(viewGroup);
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: F */
    public final void mo361F(CharSequence charSequence) {
        this.f406o = charSequence;
        InterfaceC0303k1 interfaceC0303k1 = this.f407p;
        if (interfaceC0303k1 != null) {
            interfaceC0303k1.setWindowTitle(charSequence);
            return;
        }
        if (m408z0() != null) {
            m408z0().mo271x(charSequence);
            return;
        }
        TextView textView = this.f368A;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: G */
    public boolean m362G() {
        return m329H(true);
    }

    /* renamed from: G0 */
    public AbstractC0148b m363G0(AbstractC0148b.a aVar) {
        InterfaceC0132c interfaceC0132c;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        AbstractC0148b abstractC0148b = this.f410s;
        if (abstractC0148b != null) {
            abstractC0148b.mo544c();
        }
        C0118h c0118h = new C0118h(aVar);
        ActionBar mo388n = mo388n();
        if (mo388n != null) {
            AbstractC0148b mo272y = mo388n.mo272y(c0118h);
            this.f410s = mo272y;
            if (mo272y != null && (interfaceC0132c = this.f403l) != null) {
                interfaceC0132c.mo315h(mo272y);
            }
        }
        if (this.f410s == null) {
            this.f410s = m364H0(c0118h);
        }
        return this.f410s;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002a  */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.appcompat.view.AbstractC0148b m364H0(androidx.appcompat.view.AbstractC0148b.a r8) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m364H0(androidx.appcompat.view.b$a):androidx.appcompat.view.b");
    }

    /* renamed from: L */
    void m365L(int i6, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i6 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.f378K;
                if (i6 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i6];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f427j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f432o) && !this.f383P) {
            this.f402k.m436d(this.f401j.getCallback(), i6, menu);
        }
    }

    /* renamed from: M */
    void m366M(C0168g c0168g) {
        if (this.f377J) {
            return;
        }
        this.f377J = true;
        this.f407p.mo835j();
        Window.Callback m383g0 = m383g0();
        if (m383g0 != null && !this.f383P) {
            m383g0.onPanelClosed(108, c0168g);
        }
        this.f377J = false;
    }

    /* renamed from: M0 */
    final int m367M0(C0708i3 c0708i3, Rect rect) {
        boolean z5;
        boolean z6;
        int m3895l = c0708i3 != null ? c0708i3.m3895l() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.f411t;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z5 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f411t.getLayoutParams();
            if (this.f411t.isShown()) {
                if (this.f395b0 == null) {
                    this.f395b0 = new Rect();
                    this.f396c0 = new Rect();
                }
                Rect rect2 = this.f395b0;
                Rect rect3 = this.f396c0;
                if (c0708i3 == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(c0708i3.m3893j(), c0708i3.m3895l(), c0708i3.m3894k(), c0708i3.m3892i());
                }
                C0352w2.m1511a(this.f417z, rect2, rect3);
                int i6 = rect2.top;
                int i7 = rect2.left;
                int i8 = rect2.right;
                C0708i3 m3571L = C0664b1.m3571L(this.f417z);
                int m3893j = m3571L == null ? 0 : m3571L.m3893j();
                int m3894k = m3571L == null ? 0 : m3571L.m3894k();
                if (marginLayoutParams.topMargin == i6 && marginLayoutParams.leftMargin == i7 && marginLayoutParams.rightMargin == i8) {
                    z6 = false;
                } else {
                    marginLayoutParams.topMargin = i6;
                    marginLayoutParams.leftMargin = i7;
                    marginLayoutParams.rightMargin = i8;
                    z6 = true;
                }
                if (i6 <= 0 || this.f369B != null) {
                    View view = this.f369B;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i9 = marginLayoutParams2.height;
                        int i10 = marginLayoutParams.topMargin;
                        if (i9 != i10 || marginLayoutParams2.leftMargin != m3893j || marginLayoutParams2.rightMargin != m3894k) {
                            marginLayoutParams2.height = i10;
                            marginLayoutParams2.leftMargin = m3893j;
                            marginLayoutParams2.rightMargin = m3894k;
                            this.f369B.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f400i);
                    this.f369B = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = m3893j;
                    layoutParams.rightMargin = m3894k;
                    this.f417z.addView(this.f369B, -1, layoutParams);
                }
                View view3 = this.f369B;
                r5 = view3 != null;
                if (r5 && view3.getVisibility() != 0) {
                    m338N0(this.f369B);
                }
                if (!this.f374G && r5) {
                    m3895l = 0;
                }
                z5 = r5;
                r5 = z6;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z5 = false;
            } else {
                z5 = false;
                r5 = false;
            }
            if (r5) {
                this.f411t.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f369B;
        if (view4 != null) {
            view4.setVisibility(z5 ? 0 : 8);
        }
        return m3895l;
    }

    /* renamed from: O */
    void m368O(int i6) {
        m369P(m380e0(i6, true), true);
    }

    /* renamed from: P */
    void m369P(PanelFeatureState panelFeatureState, boolean z5) {
        ViewGroup viewGroup;
        InterfaceC0303k1 interfaceC0303k1;
        if (z5 && panelFeatureState.f418a == 0 && (interfaceC0303k1 = this.f407p) != null && interfaceC0303k1.mo826a()) {
            m366M(panelFeatureState.f427j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f400i.getSystemService("window");
        if (windowManager != null && panelFeatureState.f432o && (viewGroup = panelFeatureState.f424g) != null) {
            windowManager.removeView(viewGroup);
            if (z5) {
                m365L(panelFeatureState.f418a, panelFeatureState, null);
            }
        }
        panelFeatureState.f430m = false;
        panelFeatureState.f431n = false;
        panelFeatureState.f432o = false;
        panelFeatureState.f425h = null;
        panelFeatureState.f434q = true;
        if (this.f379L == panelFeatureState) {
            this.f379L = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: S */
    public View m370S(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z5;
        C0141l c0141l;
        boolean z6 = false;
        if (this.f397d0 == null) {
            String string = this.f400i.obtainStyledAttributes(C1367j.AppCompatTheme).getString(C1367j.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                c0141l = new C0141l();
            } else {
                try {
                    this.f397d0 = (C0141l) this.f400i.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    c0141l = new C0141l();
                }
            }
            this.f397d0 = c0141l;
        }
        boolean z7 = f364g0;
        if (z7) {
            if (this.f398e0 == null) {
                this.f398e0 = new C0142m();
            }
            if (this.f398e0.m505a(attributeSet)) {
                z5 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    z6 = m328F0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    z6 = true;
                }
                z5 = z6;
            }
        } else {
            z5 = false;
        }
        return this.f397d0.m500r(view, str, context, attributeSet, z5, z7, true, C0348v2.m1476c());
    }

    /* renamed from: T */
    void m371T() {
        C0168g c0168g;
        InterfaceC0303k1 interfaceC0303k1 = this.f407p;
        if (interfaceC0303k1 != null) {
            interfaceC0303k1.mo835j();
        }
        if (this.f412u != null) {
            this.f401j.getDecorView().removeCallbacks(this.f413v);
            if (this.f412u.isShowing()) {
                try {
                    this.f412u.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f412u = null;
        }
        m374W();
        PanelFeatureState m380e0 = m380e0(0, false);
        if (m380e0 == null || (c0168g = m380e0.f427j) == null) {
            return;
        }
        c0168g.close();
    }

    /* renamed from: U */
    boolean m372U(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f399h;
        if (((obj instanceof C0757s.a) || (obj instanceof DialogC0140k)) && (decorView = this.f401j.getDecorView()) != null && C0757s.m4050d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f402k.m434b(this.f401j.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? m395q0(keyCode, keyEvent) : m400t0(keyCode, keyEvent);
    }

    /* renamed from: V */
    void m373V(int i6) {
        PanelFeatureState m380e0;
        PanelFeatureState m380e02 = m380e0(i6, true);
        if (m380e02.f427j != null) {
            Bundle bundle = new Bundle();
            m380e02.f427j.m715T(bundle);
            if (bundle.size() > 0) {
                m380e02.f436s = bundle;
            }
            m380e02.f427j.m734h0();
            m380e02.f427j.clear();
        }
        m380e02.f435r = true;
        m380e02.f434q = true;
        if ((i6 != 108 && i6 != 0) || this.f407p == null || (m380e0 = m380e0(0, false)) == null) {
            return;
        }
        m380e0.f430m = false;
        m325B0(m380e0, null);
    }

    /* renamed from: W */
    void m374W() {
        C0672c3 c0672c3 = this.f414w;
        if (c0672c3 != null) {
            c0672c3.m3819c();
        }
    }

    /* renamed from: Z */
    PanelFeatureState m375Z(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.f378K;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i6 = 0; i6 < length; i6++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i6];
            if (panelFeatureState != null && panelFeatureState.f427j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.C0168g.a
    /* renamed from: a */
    public boolean mo376a(C0168g c0168g, MenuItem menuItem) {
        PanelFeatureState m375Z;
        Window.Callback m383g0 = m383g0();
        if (m383g0 == null || this.f383P || (m375Z = m375Z(c0168g.mo702F())) == null) {
            return false;
        }
        return m383g0.onMenuItemSelected(m375Z.f418a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0168g.a
    /* renamed from: b */
    public void mo377b(C0168g c0168g) {
        m326C0(true);
    }

    /* renamed from: b0 */
    final Context m378b0() {
        ActionBar mo388n = mo388n();
        Context mo258k = mo388n != null ? mo388n.mo258k() : null;
        return mo258k == null ? this.f400i : mo258k;
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: d */
    public void mo379d(View view, ViewGroup.LayoutParams layoutParams) {
        m341X();
        ((ViewGroup) this.f417z.findViewById(R.id.content)).addView(view, layoutParams);
        this.f402k.m435c(this.f401j.getCallback());
    }

    /* renamed from: e0 */
    protected PanelFeatureState m380e0(int i6, boolean z5) {
        PanelFeatureState[] panelFeatureStateArr = this.f378K;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i6) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i6 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.f378K = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i6];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i6);
        panelFeatureStateArr[i6] = panelFeatureState2;
        return panelFeatureState2;
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: f */
    public Context mo381f(Context context) {
        this.f381N = true;
        int m391o0 = m391o0(context, m334K());
        boolean z5 = false;
        if (f367j0 && (context instanceof ContextThemeWrapper)) {
            try {
                C0127q.m443a((ContextThemeWrapper) context, m339Q(context, m391o0, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof C0150d) {
            try {
                ((C0150d) context).m573a(m339Q(context, m391o0, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f366i0) {
            return super.mo381f(context);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = C0119i.m429a(context, configuration).getResources().getConfiguration();
        Configuration configuration3 = context.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration m339Q = m339Q(context, m391o0, configuration2.equals(configuration3) ? null : m343a0(configuration2, configuration3), true);
        C0150d c0150d = new C0150d(context, C1366i.Theme_AppCompat_Empty);
        c0150d.m573a(m339Q);
        try {
            z5 = context.getTheme() != null;
        } catch (NullPointerException unused3) {
        }
        if (z5) {
            C0517h.f.m3020a(c0150d.getTheme());
        }
        return super.mo381f(c0150d);
    }

    /* renamed from: f0 */
    final CharSequence m382f0() {
        Object obj = this.f399h;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f406o;
    }

    /* renamed from: g0 */
    final Window.Callback m383g0() {
        return this.f401j.getCallback();
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: i */
    public <T extends View> T mo384i(int i6) {
        m341X();
        return (T) this.f401j.findViewById(i6);
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: k */
    public final InterfaceC0130a mo385k() {
        return new C0116f();
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: l */
    public int mo386l() {
        return this.f385R;
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: m */
    public MenuInflater mo387m() {
        if (this.f405n == null) {
            m346h0();
            ActionBar actionBar = this.f404m;
            this.f405n = new C0153g(actionBar != null ? actionBar.mo258k() : this.f400i);
        }
        return this.f405n;
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: n */
    public ActionBar mo388n() {
        m346h0();
        return this.f404m;
    }

    /* renamed from: n0 */
    public boolean m389n0() {
        return this.f415x;
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: o */
    public void mo390o() {
        LayoutInflater from = LayoutInflater.from(this.f400i);
        if (from.getFactory() == null) {
            C0762t.m4056a(from, this);
        } else {
            if (from.getFactory2() instanceof AppCompatDelegateImpl) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* renamed from: o0 */
    int m391o0(Context context, int i6) {
        AbstractC0125o m345d0;
        if (i6 == -100) {
            return -1;
        }
        if (i6 != -1) {
            if (i6 != 0) {
                if (i6 != 1 && i6 != 2) {
                    if (i6 != 3) {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                    m345d0 = m344c0(context);
                }
            } else {
                if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                m345d0 = m345d0(context);
            }
            return m345d0.mo439c();
        }
        return i6;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return m370S(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: p */
    public void mo392p() {
        if (m408z0() == null || mo388n().m259l()) {
            return;
        }
        m350l0(0);
    }

    /* renamed from: p0 */
    boolean m393p0() {
        AbstractC0148b abstractC0148b = this.f410s;
        if (abstractC0148b != null) {
            abstractC0148b.mo544c();
            return true;
        }
        ActionBar mo388n = mo388n();
        return mo388n != null && mo388n.mo255h();
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: q */
    public void mo394q(Configuration configuration) {
        ActionBar mo388n;
        if (this.f372E && this.f416y && (mo388n = mo388n()) != null) {
            mo388n.mo260m(configuration);
        }
        C0285g.m1217b().m1224g(this.f400i);
        this.f384Q = new Configuration(this.f400i.getResources().getConfiguration());
        m329H(false);
        configuration.updateFrom(this.f400i.getResources().getConfiguration());
    }

    /* renamed from: q0 */
    boolean m395q0(int i6, KeyEvent keyEvent) {
        if (i6 == 4) {
            this.f380M = (keyEvent.getFlags() & 128) != 0;
        } else if (i6 == 82) {
            m352r0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: r */
    public void mo396r(Bundle bundle) {
        String str;
        this.f381N = true;
        m329H(false);
        m342Y();
        Object obj = this.f399h;
        if (obj instanceof Activity) {
            try {
                str = C0492s.m2867c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                ActionBar m408z0 = m408z0();
                if (m408z0 == null) {
                    this.f394a0 = true;
                } else {
                    m408z0.mo265r(true);
                }
            }
            AbstractC0133d.m462c(this);
        }
        this.f384Q = new Configuration(this.f400i.getResources().getConfiguration());
        this.f382O = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo397s() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f399h
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.AbstractC0133d.m466y(r3)
        L9:
            boolean r0 = r3.f391X
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.f401j
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f393Z
            r0.removeCallbacks(r1)
        L18:
            r0 = 1
            r3.f383P = r0
            int r0 = r3.f385R
            r1 = -100
            if (r0 == r1) goto L45
            java.lang.Object r0 = r3.f399h
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L45
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L45
            k.g<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.AppCompatDelegateImpl.f363f0
            java.lang.Object r1 = r3.f399h
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f385R
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L54
        L45:
            k.g<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.AppCompatDelegateImpl.f363f0
            java.lang.Object r1 = r3.f399h
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L54:
            androidx.appcompat.app.ActionBar r0 = r3.f404m
            if (r0 == 0) goto L5b
            r0.m261n()
        L5b:
            r3.m337N()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.mo397s():void");
    }

    /* renamed from: s0 */
    boolean m398s0(int i6, KeyEvent keyEvent) {
        ActionBar mo388n = mo388n();
        if (mo388n != null && mo388n.mo262o(i6, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.f379L;
        if (panelFeatureState != null && m324A0(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.f379L;
            if (panelFeatureState2 != null) {
                panelFeatureState2.f431n = true;
            }
            return true;
        }
        if (this.f379L == null) {
            PanelFeatureState m380e0 = m380e0(0, true);
            m325B0(m380e0, keyEvent);
            boolean m324A0 = m324A0(m380e0, keyEvent.getKeyCode(), keyEvent, 1);
            m380e0.f430m = false;
            if (m324A0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: t */
    public void mo399t(Bundle bundle) {
        m341X();
    }

    /* renamed from: t0 */
    boolean m400t0(int i6, KeyEvent keyEvent) {
        if (i6 == 4) {
            boolean z5 = this.f380M;
            this.f380M = false;
            PanelFeatureState m380e0 = m380e0(0, false);
            if (m380e0 != null && m380e0.f432o) {
                if (!z5) {
                    m369P(m380e0, true);
                }
                return true;
            }
            if (m393p0()) {
                return true;
            }
        } else if (i6 == 82) {
            m353u0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: u */
    public void mo401u() {
        ActionBar mo388n = mo388n();
        if (mo388n != null) {
            mo388n.mo269v(true);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: v */
    public void mo402v(Bundle bundle) {
    }

    /* renamed from: v0 */
    void m403v0(int i6) {
        ActionBar mo388n;
        if (i6 != 108 || (mo388n = mo388n()) == null) {
            return;
        }
        mo388n.mo256i(true);
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: w */
    public void mo404w() {
        m362G();
    }

    /* renamed from: w0 */
    void m405w0(int i6) {
        if (i6 == 108) {
            ActionBar mo388n = mo388n();
            if (mo388n != null) {
                mo388n.mo256i(false);
                return;
            }
            return;
        }
        if (i6 == 0) {
            PanelFeatureState m380e0 = m380e0(i6, true);
            if (m380e0.f432o) {
                m369P(m380e0, false);
            }
        }
    }

    @Override // androidx.appcompat.app.AbstractC0133d
    /* renamed from: x */
    public void mo406x() {
        ActionBar mo388n = mo388n();
        if (mo388n != null) {
            mo388n.mo269v(false);
        }
    }

    /* renamed from: x0 */
    void m407x0(ViewGroup viewGroup) {
    }

    /* renamed from: z0 */
    final ActionBar m408z0() {
        return this.f404m;
    }
}
