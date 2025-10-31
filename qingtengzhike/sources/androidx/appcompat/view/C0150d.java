package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import p014c.C1366i;

/* renamed from: androidx.appcompat.view.d */
/* loaded from: classes.dex */
public class C0150d extends ContextWrapper {

    /* renamed from: f */
    private static Configuration f551f;

    /* renamed from: a */
    private int f552a;

    /* renamed from: b */
    private Resources.Theme f553b;

    /* renamed from: c */
    private LayoutInflater f554c;

    /* renamed from: d */
    private Configuration f555d;

    /* renamed from: e */
    private Resources f556e;

    /* renamed from: androidx.appcompat.view.d$a */
    static class a {
        /* renamed from: a */
        static Context m576a(C0150d c0150d, Configuration configuration) {
            return c0150d.createConfigurationContext(configuration);
        }
    }

    public C0150d() {
        super(null);
    }

    public C0150d(Context context, int i6) {
        super(context);
        this.f552a = i6;
    }

    public C0150d(Context context, Resources.Theme theme) {
        super(context);
        this.f553b = theme;
    }

    /* renamed from: b */
    private Resources m570b() {
        if (this.f556e == null) {
            Configuration configuration = this.f555d;
            this.f556e = (configuration == null || (Build.VERSION.SDK_INT >= 26 && m572e(configuration))) ? super.getResources() : a.m576a(this, this.f555d).getResources();
        }
        return this.f556e;
    }

    /* renamed from: d */
    private void m571d() {
        boolean z5 = this.f553b == null;
        if (z5) {
            this.f553b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f553b.setTo(theme);
            }
        }
        m575f(this.f553b, this.f552a, z5);
    }

    /* renamed from: e */
    private static boolean m572e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f551f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f551f = configuration2;
        }
        return configuration.equals(f551f);
    }

    /* renamed from: a */
    public void m573a(Configuration configuration) {
        if (this.f556e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f555d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f555d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* renamed from: c */
    public int m574c() {
        return this.f552a;
    }

    /* renamed from: f */
    protected void m575f(Resources.Theme theme, int i6, boolean z5) {
        theme.applyStyle(i6, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m570b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f554c == null) {
            this.f554c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f554c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f553b;
        if (theme != null) {
            return theme;
        }
        if (this.f552a == 0) {
            this.f552a = C1366i.Theme_AppCompat_Light;
        }
        m571d();
        return this.f553b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i6) {
        if (this.f552a != i6) {
            this.f552a = i6;
            m571d();
        }
    }
}
