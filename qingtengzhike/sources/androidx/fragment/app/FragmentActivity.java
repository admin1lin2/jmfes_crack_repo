package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.InterfaceC0089h;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.AbstractC0096c;
import androidx.activity.result.InterfaceC0097d;
import androidx.core.app.C0475b;
import androidx.core.app.C0491r;
import androidx.core.app.C0495v;
import androidx.core.app.InterfaceC0493t;
import androidx.core.app.InterfaceC0494u;
import androidx.core.content.InterfaceC0506e;
import androidx.core.content.InterfaceC0507f;
import androidx.core.util.InterfaceC0615a;
import androidx.core.view.InterfaceC0723l0;
import androidx.core.view.InterfaceC0772v;
import androidx.lifecycle.C0982g0;
import androidx.lifecycle.C0993o;
import androidx.lifecycle.InterfaceC0984h0;
import androidx.lifecycle.Lifecycle;
import androidx.loader.app.AbstractC1005a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p000a.InterfaceC0001b;
import p114q0.C3277c;
import p114q0.InterfaceC3279e;

/* loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements C0475b.e, C0475b.f {

    /* renamed from: x */
    boolean f3848x;

    /* renamed from: y */
    boolean f3849y;

    /* renamed from: v */
    final C0920j f3846v = C0920j.m4975b(new C0878a());

    /* renamed from: w */
    final C0993o f3847w = new C0993o(this);

    /* renamed from: z */
    boolean f3850z = true;

    /* renamed from: androidx.fragment.app.FragmentActivity$a */
    class C0878a extends AbstractC0922l<FragmentActivity> implements InterfaceC0506e, InterfaceC0507f, InterfaceC0493t, InterfaceC0494u, InterfaceC0984h0, InterfaceC0089h, InterfaceC0097d, InterfaceC3279e, InterfaceC0934v, InterfaceC0772v {
        public C0878a() {
            super(FragmentActivity.this);
        }

        @Override // androidx.fragment.app.AbstractC0922l
        /* renamed from: A */
        public void mo4695A() {
            m4696B();
        }

        /* renamed from: B */
        public void m4696B() {
            FragmentActivity.this.invalidateOptionsMenu();
        }

        @Override // androidx.fragment.app.AbstractC0922l
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public FragmentActivity mo4700x() {
            return FragmentActivity.this;
        }

        @Override // androidx.lifecycle.InterfaceC0992n
        /* renamed from: a */
        public Lifecycle mo200a() {
            return FragmentActivity.this.f3847w;
        }

        @Override // androidx.fragment.app.InterfaceC0934v
        /* renamed from: b */
        public void mo4698b(FragmentManager fragmentManager, Fragment fragment) {
            FragmentActivity.this.m4693Z(fragment);
        }

        @Override // androidx.activity.InterfaceC0089h
        /* renamed from: c */
        public OnBackPressedDispatcher mo201c() {
            return FragmentActivity.this.mo201c();
        }

        @Override // p114q0.InterfaceC3279e
        /* renamed from: d */
        public C3277c mo202d() {
            return FragmentActivity.this.mo202d();
        }

        @Override // androidx.core.view.InterfaceC0772v
        /* renamed from: e */
        public void mo203e(InterfaceC0723l0 interfaceC0723l0) {
            FragmentActivity.this.mo203e(interfaceC0723l0);
        }

        @Override // androidx.core.content.InterfaceC0506e
        /* renamed from: g */
        public void mo204g(InterfaceC0615a<Configuration> interfaceC0615a) {
            FragmentActivity.this.mo204g(interfaceC0615a);
        }

        @Override // androidx.fragment.app.AbstractC0922l, androidx.fragment.app.AbstractC0919i
        /* renamed from: h */
        public View mo4677h(int i6) {
            return FragmentActivity.this.findViewById(i6);
        }

        @Override // androidx.fragment.app.AbstractC0922l, androidx.fragment.app.AbstractC0919i
        /* renamed from: i */
        public boolean mo4678i() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.core.app.InterfaceC0494u
        /* renamed from: j */
        public void mo205j(InterfaceC0615a<C0495v> interfaceC0615a) {
            FragmentActivity.this.mo205j(interfaceC0615a);
        }

        @Override // androidx.core.content.InterfaceC0507f
        /* renamed from: k */
        public void mo206k(InterfaceC0615a<Integer> interfaceC0615a) {
            FragmentActivity.this.mo206k(interfaceC0615a);
        }

        @Override // androidx.core.content.InterfaceC0507f
        /* renamed from: l */
        public void mo207l(InterfaceC0615a<Integer> interfaceC0615a) {
            FragmentActivity.this.mo207l(interfaceC0615a);
        }

        @Override // androidx.core.app.InterfaceC0494u
        /* renamed from: o */
        public void mo210o(InterfaceC0615a<C0495v> interfaceC0615a) {
            FragmentActivity.this.mo210o(interfaceC0615a);
        }

        @Override // androidx.core.view.InterfaceC0772v
        /* renamed from: p */
        public void mo211p(InterfaceC0723l0 interfaceC0723l0) {
            FragmentActivity.this.mo211p(interfaceC0723l0);
        }

        @Override // androidx.activity.result.InterfaceC0097d
        /* renamed from: q */
        public AbstractC0096c mo212q() {
            return FragmentActivity.this.mo212q();
        }

        @Override // androidx.core.app.InterfaceC0493t
        /* renamed from: r */
        public void mo213r(InterfaceC0615a<C0491r> interfaceC0615a) {
            FragmentActivity.this.mo213r(interfaceC0615a);
        }

        @Override // androidx.lifecycle.InterfaceC0984h0
        /* renamed from: t */
        public C0982g0 mo214t() {
            return FragmentActivity.this.mo214t();
        }

        @Override // androidx.core.app.InterfaceC0493t
        /* renamed from: u */
        public void mo215u(InterfaceC0615a<C0491r> interfaceC0615a) {
            FragmentActivity.this.mo215u(interfaceC0615a);
        }

        @Override // androidx.fragment.app.AbstractC0922l
        /* renamed from: v */
        public void mo4699v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.core.content.InterfaceC0506e
        /* renamed from: w */
        public void mo216w(InterfaceC0615a<Configuration> interfaceC0615a) {
            FragmentActivity.this.mo216w(interfaceC0615a);
        }

        @Override // androidx.fragment.app.AbstractC0922l
        /* renamed from: y */
        public LayoutInflater mo4701y() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }
    }

    public FragmentActivity() {
        m4684S();
    }

    /* renamed from: S */
    private void m4684S() {
        mo202d().m16558h("android:support:lifecycle", new C3277c.c() { // from class: androidx.fragment.app.d
            @Override // p114q0.C3277c.c
            /* renamed from: a */
            public final Bundle mo223a() {
                Bundle m4685T;
                m4685T = FragmentActivity.this.m4685T();
                return m4685T;
            }
        });
        mo204g(new InterfaceC0615a() { // from class: androidx.fragment.app.e
            @Override // androidx.core.util.InterfaceC0615a
            public final void accept(Object obj) {
                FragmentActivity.this.m4686U((Configuration) obj);
            }
        });
        m196F(new InterfaceC0615a() { // from class: androidx.fragment.app.f
            @Override // androidx.core.util.InterfaceC0615a
            public final void accept(Object obj) {
                FragmentActivity.this.m4687V((Intent) obj);
            }
        });
        m195E(new InterfaceC0001b() { // from class: androidx.fragment.app.g
            @Override // p000a.InterfaceC0001b
            /* renamed from: a */
            public final void mo3a(Context context) {
                FragmentActivity.this.m4688W(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public /* synthetic */ Bundle m4685T() {
        m4692X();
        this.f3847w.m5319h(Lifecycle.Event.ON_STOP);
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public /* synthetic */ void m4686U(Configuration configuration) {
        this.f3846v.m4987m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public /* synthetic */ void m4687V(Intent intent) {
        this.f3846v.m4987m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public /* synthetic */ void m4688W(Context context) {
        this.f3846v.m4976a(null);
    }

    /* renamed from: Y */
    private static boolean m4689Y(FragmentManager fragmentManager, Lifecycle.State state) {
        boolean z5 = false;
        for (Fragment fragment : fragmentManager.m4823v0()) {
            if (fragment != null) {
                if (fragment.m4551A() != null) {
                    z5 |= m4689Y(fragment.m4642p(), state);
                }
                C0911c0 c0911c0 = fragment.f3788X;
                if (c0911c0 != null && c0911c0.mo200a().mo5222b().isAtLeast(Lifecycle.State.STARTED)) {
                    fragment.f3788X.m4968i(state);
                    z5 = true;
                }
                if (fragment.f3787W.mo5222b().isAtLeast(Lifecycle.State.STARTED)) {
                    fragment.f3787W.m5321o(state);
                    z5 = true;
                }
            }
        }
        return z5;
    }

    /* renamed from: Q */
    final View m4690Q(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f3846v.m4988n(view, str, context, attributeSet);
    }

    /* renamed from: R */
    public FragmentManager m4691R() {
        return this.f3846v.m4986l();
    }

    /* renamed from: X */
    void m4692X() {
        while (m4689Y(m4691R(), Lifecycle.State.CREATED)) {
        }
    }

    @Deprecated
    /* renamed from: Z */
    public void m4693Z(Fragment fragment) {
    }

    /* renamed from: a0 */
    protected void m4694a0() {
        this.f3847w.m5319h(Lifecycle.Event.ON_RESUME);
        this.f3846v.m4982h();
    }

    @Override // androidx.core.app.C0475b.f
    @Deprecated
    /* renamed from: b */
    public final void mo2829b(int i6) {
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (m2795z(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.f3848x);
            printWriter.print(" mResumed=");
            printWriter.print(this.f3849y);
            printWriter.print(" mStopped=");
            printWriter.print(this.f3850z);
            if (getApplication() != null) {
                AbstractC1005a.m5349b(this).mo5350a(str2, fileDescriptor, printWriter, strArr);
            }
            this.f3846v.m4986l().m4780W(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i6, int i7, Intent intent) {
        this.f3846v.m4987m();
        super.onActivityResult(i6, i7, intent);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f3847w.m5319h(Lifecycle.Event.ON_CREATE);
        this.f3846v.m4979e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View m4690Q = m4690Q(view, str, context, attributeSet);
        return m4690Q == null ? super.onCreateView(view, str, context, attributeSet) : m4690Q;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View m4690Q = m4690Q(null, str, context, attributeSet);
        return m4690Q == null ? super.onCreateView(str, context, attributeSet) : m4690Q;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f3846v.m4980f();
        this.f3847w.m5319h(Lifecycle.Event.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        if (super.onMenuItemSelected(i6, menuItem)) {
            return true;
        }
        if (i6 == 6) {
            return this.f3846v.m4978d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f3849y = false;
        this.f3846v.m4981g();
        this.f3847w.m5319h(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        m4694a0();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        this.f3846v.m4987m();
        super.onRequestPermissionsResult(i6, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.f3846v.m4987m();
        super.onResume();
        this.f3849y = true;
        this.f3846v.m4985k();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.f3846v.m4987m();
        super.onStart();
        this.f3850z = false;
        if (!this.f3848x) {
            this.f3848x = true;
            this.f3846v.m4977c();
        }
        this.f3846v.m4985k();
        this.f3847w.m5319h(Lifecycle.Event.ON_START);
        this.f3846v.m4983i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f3846v.m4987m();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.f3850z = true;
        m4692X();
        this.f3846v.m4984j();
        this.f3847w.m5319h(Lifecycle.Event.ON_STOP);
    }
}
