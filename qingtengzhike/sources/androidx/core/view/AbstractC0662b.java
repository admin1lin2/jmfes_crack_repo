package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: androidx.core.view.b */
/* loaded from: classes.dex */
public abstract class AbstractC0662b {

    /* renamed from: a */
    private final Context f3399a;

    /* renamed from: b */
    private a f3400b;

    /* renamed from: c */
    private b f3401c;

    /* renamed from: androidx.core.view.b$a */
    public interface a {
        /* renamed from: a */
        void mo864a(boolean z5);
    }

    /* renamed from: androidx.core.view.b$b */
    public interface b {
        void onActionProviderVisibilityChanged(boolean z5);
    }

    public AbstractC0662b(Context context) {
        this.f3399a = context;
    }

    /* renamed from: a */
    public boolean mo777a() {
        return false;
    }

    /* renamed from: b */
    public boolean mo781b() {
        return true;
    }

    /* renamed from: c */
    public abstract View mo778c();

    /* renamed from: d */
    public View mo782d(MenuItem menuItem) {
        return mo778c();
    }

    /* renamed from: e */
    public boolean mo779e() {
        return false;
    }

    /* renamed from: f */
    public void mo780f(SubMenu subMenu) {
    }

    /* renamed from: g */
    public boolean mo783g() {
        return false;
    }

    /* renamed from: h */
    public void m3545h() {
        this.f3401c = null;
        this.f3400b = null;
    }

    /* renamed from: i */
    public void m3546i(a aVar) {
        this.f3400b = aVar;
    }

    /* renamed from: j */
    public void mo784j(b bVar) {
        if (this.f3401c != null && bVar != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f3401c = bVar;
    }

    /* renamed from: k */
    public void m3547k(boolean z5) {
        a aVar = this.f3400b;
        if (aVar != null) {
            aVar.mo864a(z5);
        }
    }
}
