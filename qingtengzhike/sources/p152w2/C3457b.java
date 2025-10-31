package p152w2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: w2.b */
/* loaded from: classes.dex */
public final class C3457b {

    /* renamed from: a */
    private final View f14398a;

    /* renamed from: b */
    private boolean f14399b = false;

    /* renamed from: c */
    private int f14400c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public C3457b(InterfaceC3456a interfaceC3456a) {
        this.f14398a = (View) interfaceC3456a;
    }

    /* renamed from: a */
    private void m17058a() {
        ViewParent parent = this.f14398a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).m2714p(this.f14398a);
        }
    }

    /* renamed from: b */
    public int m17059b() {
        return this.f14400c;
    }

    /* renamed from: c */
    public boolean m17060c() {
        return this.f14399b;
    }

    /* renamed from: d */
    public void m17061d(Bundle bundle) {
        this.f14399b = bundle.getBoolean("expanded", false);
        this.f14400c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f14399b) {
            m17058a();
        }
    }

    /* renamed from: e */
    public Bundle m17062e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f14399b);
        bundle.putInt("expandedComponentIdHint", this.f14400c);
        return bundle;
    }

    /* renamed from: f */
    public void m17063f(int i6) {
        this.f14400c = i6;
    }
}
