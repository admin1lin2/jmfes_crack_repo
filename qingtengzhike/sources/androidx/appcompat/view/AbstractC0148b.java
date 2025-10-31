package androidx.appcompat.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* renamed from: androidx.appcompat.view.b */
/* loaded from: classes.dex */
public abstract class AbstractC0148b {

    /* renamed from: c */
    private Object f549c;

    /* renamed from: f */
    private boolean f550f;

    /* renamed from: androidx.appcompat.view.b$a */
    public interface a {
        /* renamed from: a */
        boolean mo425a(AbstractC0148b abstractC0148b, Menu menu);

        /* renamed from: b */
        void mo426b(AbstractC0148b abstractC0148b);

        /* renamed from: c */
        boolean mo427c(AbstractC0148b abstractC0148b, MenuItem menuItem);

        /* renamed from: d */
        boolean mo428d(AbstractC0148b abstractC0148b, Menu menu);
    }

    /* renamed from: c */
    public abstract void mo544c();

    /* renamed from: d */
    public abstract View mo545d();

    /* renamed from: e */
    public abstract Menu mo546e();

    /* renamed from: f */
    public abstract MenuInflater mo547f();

    /* renamed from: g */
    public abstract CharSequence mo548g();

    /* renamed from: h */
    public Object m567h() {
        return this.f549c;
    }

    /* renamed from: i */
    public abstract CharSequence mo549i();

    /* renamed from: j */
    public boolean m568j() {
        return this.f550f;
    }

    /* renamed from: k */
    public abstract void mo550k();

    /* renamed from: l */
    public abstract boolean mo551l();

    /* renamed from: m */
    public abstract void mo552m(View view);

    /* renamed from: n */
    public abstract void mo553n(int i6);

    /* renamed from: o */
    public abstract void mo554o(CharSequence charSequence);

    /* renamed from: p */
    public void m569p(Object obj) {
        this.f549c = obj;
    }

    /* renamed from: q */
    public abstract void mo555q(int i6);

    /* renamed from: r */
    public abstract void mo556r(CharSequence charSequence);

    /* renamed from: s */
    public void mo557s(boolean z5) {
        this.f550f = z5;
    }
}
