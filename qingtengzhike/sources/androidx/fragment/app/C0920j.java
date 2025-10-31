package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.core.util.C0622h;

/* renamed from: androidx.fragment.app.j */
/* loaded from: classes.dex */
public class C0920j {

    /* renamed from: a */
    private final AbstractC0922l<?> f4093a;

    private C0920j(AbstractC0922l<?> abstractC0922l) {
        this.f4093a = abstractC0922l;
    }

    /* renamed from: b */
    public static C0920j m4975b(AbstractC0922l<?> abstractC0922l) {
        return new C0920j((AbstractC0922l) C0622h.m3362g(abstractC0922l, "callbacks == null"));
    }

    /* renamed from: a */
    public void m4976a(Fragment fragment) {
        AbstractC0922l<?> abstractC0922l = this.f4093a;
        abstractC0922l.f4099i.m4806m(abstractC0922l, abstractC0922l, fragment);
    }

    /* renamed from: c */
    public void m4977c() {
        this.f4093a.f4099i.m4827x();
    }

    /* renamed from: d */
    public boolean m4978d(MenuItem menuItem) {
        return this.f4093a.f4099i.m4748A(menuItem);
    }

    /* renamed from: e */
    public void m4979e() {
        this.f4093a.f4099i.m4750B();
    }

    /* renamed from: f */
    public void m4980f() {
        this.f4093a.f4099i.m4754D();
    }

    /* renamed from: g */
    public void m4981g() {
        this.f4093a.f4099i.m4767M();
    }

    /* renamed from: h */
    public void m4982h() {
        this.f4093a.f4099i.m4775Q();
    }

    /* renamed from: i */
    public void m4983i() {
        this.f4093a.f4099i.m4777R();
    }

    /* renamed from: j */
    public void m4984j() {
        this.f4093a.f4099i.m4778T();
    }

    /* renamed from: k */
    public boolean m4985k() {
        return this.f4093a.f4099i.m4786a0(true);
    }

    /* renamed from: l */
    public FragmentManager m4986l() {
        return this.f4093a.f4099i;
    }

    /* renamed from: m */
    public void m4987m() {
        this.f4093a.f4099i.m4782X0();
    }

    /* renamed from: n */
    public View m4988n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f4093a.f4099i.m4828x0().onCreateView(view, str, context, attributeSet);
    }
}
