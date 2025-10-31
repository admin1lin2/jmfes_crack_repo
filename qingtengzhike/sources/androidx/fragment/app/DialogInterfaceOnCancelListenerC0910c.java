package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.DialogC0087f;
import androidx.lifecycle.C0986i0;
import androidx.lifecycle.C0988j0;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.InterfaceC0998t;
import p114q0.C3280f;

/* renamed from: androidx.fragment.app.c */
/* loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC0910c extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: g0 */
    private Handler f4053g0;

    /* renamed from: p0 */
    private boolean f4062p0;

    /* renamed from: r0 */
    private Dialog f4064r0;

    /* renamed from: s0 */
    private boolean f4065s0;

    /* renamed from: t0 */
    private boolean f4066t0;

    /* renamed from: u0 */
    private boolean f4067u0;

    /* renamed from: h0 */
    private Runnable f4054h0 = new a();

    /* renamed from: i0 */
    private DialogInterface.OnCancelListener f4055i0 = new b();

    /* renamed from: j0 */
    private DialogInterface.OnDismissListener f4056j0 = new c();

    /* renamed from: k0 */
    private int f4057k0 = 0;

    /* renamed from: l0 */
    private int f4058l0 = 0;

    /* renamed from: m0 */
    private boolean f4059m0 = true;

    /* renamed from: n0 */
    private boolean f4060n0 = true;

    /* renamed from: o0 */
    private int f4061o0 = -1;

    /* renamed from: q0 */
    private InterfaceC0998t<InterfaceC0992n> f4063q0 = new d();

    /* renamed from: v0 */
    private boolean f4068v0 = false;

    /* renamed from: androidx.fragment.app.c$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            DialogInterfaceOnCancelListenerC0910c.this.f4056j0.onDismiss(DialogInterfaceOnCancelListenerC0910c.this.f4064r0);
        }
    }

    /* renamed from: androidx.fragment.app.c$b */
    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC0910c.this.f4064r0 != null) {
                DialogInterfaceOnCancelListenerC0910c dialogInterfaceOnCancelListenerC0910c = DialogInterfaceOnCancelListenerC0910c.this;
                dialogInterfaceOnCancelListenerC0910c.onCancel(dialogInterfaceOnCancelListenerC0910c.f4064r0);
            }
        }
    }

    /* renamed from: androidx.fragment.app.c$c */
    class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC0910c.this.f4064r0 != null) {
                DialogInterfaceOnCancelListenerC0910c dialogInterfaceOnCancelListenerC0910c = DialogInterfaceOnCancelListenerC0910c.this;
                dialogInterfaceOnCancelListenerC0910c.onDismiss(dialogInterfaceOnCancelListenerC0910c.f4064r0);
            }
        }
    }

    /* renamed from: androidx.fragment.app.c$d */
    class d implements InterfaceC0998t<InterfaceC0992n> {
        d() {
        }

        @Override // androidx.lifecycle.InterfaceC0998t
        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4961a(InterfaceC0992n interfaceC0992n) {
            if (interfaceC0992n == null || !DialogInterfaceOnCancelListenerC0910c.this.f4060n0) {
                return;
            }
            View m4650r1 = DialogInterfaceOnCancelListenerC0910c.this.m4650r1();
            if (m4650r1.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (DialogInterfaceOnCancelListenerC0910c.this.f4064r0 != null) {
                if (FragmentManager.m4705J0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + DialogInterfaceOnCancelListenerC0910c.this.f4064r0);
                }
                DialogInterfaceOnCancelListenerC0910c.this.f4064r0.setContentView(m4650r1);
            }
        }
    }

    /* renamed from: androidx.fragment.app.c$e */
    class e extends AbstractC0919i {

        /* renamed from: c */
        final /* synthetic */ AbstractC0919i f4073c;

        e(AbstractC0919i abstractC0919i) {
            this.f4073c = abstractC0919i;
        }

        @Override // androidx.fragment.app.AbstractC0919i
        /* renamed from: h */
        public View mo4677h(int i6) {
            return this.f4073c.mo4678i() ? this.f4073c.mo4677h(i6) : DialogInterfaceOnCancelListenerC0910c.this.m4956N1(i6);
        }

        @Override // androidx.fragment.app.AbstractC0919i
        /* renamed from: i */
        public boolean mo4678i() {
            return this.f4073c.mo4678i() || DialogInterfaceOnCancelListenerC0910c.this.m4957O1();
        }
    }

    /* renamed from: J1 */
    private void m4950J1(boolean z5, boolean z6, boolean z7) {
        if (this.f4066t0) {
            return;
        }
        this.f4066t0 = true;
        this.f4067u0 = false;
        Dialog dialog = this.f4064r0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f4064r0.dismiss();
            if (!z6) {
                if (Looper.myLooper() == this.f4053g0.getLooper()) {
                    onDismiss(this.f4064r0);
                } else {
                    this.f4053g0.post(this.f4054h0);
                }
            }
        }
        this.f4065s0 = true;
        if (this.f4061o0 >= 0) {
            if (z7) {
                m4567G().m4791d1(this.f4061o0, 1);
            } else {
                m4567G().m4787a1(this.f4061o0, 1, z5);
            }
            this.f4061o0 = -1;
            return;
        }
        AbstractC0937y m4809o = m4567G().m4809o();
        m4809o.m5102u(true);
        m4809o.mo4897p(this);
        if (z7) {
            m4809o.mo4893k();
        } else if (z5) {
            m4809o.mo4892j();
        } else {
            m4809o.mo4891i();
        }
    }

    /* renamed from: P1 */
    private void m4951P1(Bundle bundle) {
        if (this.f4060n0 && !this.f4068v0) {
            try {
                this.f4062p0 = true;
                Dialog mo4955M1 = mo4955M1(bundle);
                this.f4064r0 = mo4955M1;
                if (this.f4060n0) {
                    m4959R1(mo4955M1, this.f4057k0);
                    Context m4645q = m4645q();
                    if (m4645q instanceof Activity) {
                        this.f4064r0.setOwnerActivity((Activity) m4645q);
                    }
                    this.f4064r0.setCancelable(this.f4059m0);
                    this.f4064r0.setOnCancelListener(this.f4055i0);
                    this.f4064r0.setOnDismissListener(this.f4056j0);
                    this.f4068v0 = true;
                } else {
                    this.f4064r0 = null;
                }
            } finally {
                this.f4062p0 = false;
            }
        }
    }

    /* renamed from: I1 */
    public void m4952I1() {
        m4950J1(false, false, false);
    }

    /* renamed from: K1 */
    public Dialog m4953K1() {
        return this.f4064r0;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: L0 */
    public void mo4578L0(Bundle bundle) {
        super.mo4578L0(bundle);
        Dialog dialog = this.f4064r0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i6 = this.f4057k0;
        if (i6 != 0) {
            bundle.putInt("android:style", i6);
        }
        int i7 = this.f4058l0;
        if (i7 != 0) {
            bundle.putInt("android:theme", i7);
        }
        boolean z5 = this.f4059m0;
        if (!z5) {
            bundle.putBoolean("android:cancelable", z5);
        }
        boolean z6 = this.f4060n0;
        if (!z6) {
            bundle.putBoolean("android:showsDialog", z6);
        }
        int i8 = this.f4061o0;
        if (i8 != -1) {
            bundle.putInt("android:backStackId", i8);
        }
    }

    /* renamed from: L1 */
    public int m4954L1() {
        return this.f4058l0;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M0 */
    public void mo4580M0() {
        super.mo4580M0();
        Dialog dialog = this.f4064r0;
        if (dialog != null) {
            this.f4065s0 = false;
            dialog.show();
            View decorView = this.f4064r0.getWindow().getDecorView();
            C0986i0.m5306a(decorView, this);
            C0988j0.m5307a(decorView, this);
            C3280f.m16566a(decorView, this);
        }
    }

    /* renamed from: M1 */
    public Dialog mo4955M1(Bundle bundle) {
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new DialogC0087f(m4647q1(), m4954L1());
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: N0 */
    public void mo4582N0() {
        super.mo4582N0();
        Dialog dialog = this.f4064r0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    /* renamed from: N1 */
    View m4956N1(int i6) {
        Dialog dialog = this.f4064r0;
        if (dialog != null) {
            return dialog.findViewById(i6);
        }
        return null;
    }

    /* renamed from: O1 */
    boolean m4957O1() {
        return this.f4068v0;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: P0 */
    public void mo4586P0(Bundle bundle) {
        Bundle bundle2;
        super.mo4586P0(bundle);
        if (this.f4064r0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f4064r0.onRestoreInstanceState(bundle2);
    }

    /* renamed from: Q1 */
    public final Dialog m4958Q1() {
        Dialog m4953K1 = m4953K1();
        if (m4953K1 != null) {
            return m4953K1;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    /* renamed from: R1 */
    public void m4959R1(Dialog dialog, int i6) {
        if (i6 != 1 && i6 != 2) {
            if (i6 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    /* renamed from: S1 */
    public void m4960S1(FragmentManager fragmentManager, String str) {
        this.f4066t0 = false;
        this.f4067u0 = true;
        AbstractC0937y m4809o = fragmentManager.m4809o();
        m4809o.m5102u(true);
        m4809o.m5093d(this, str);
        m4809o.mo4891i();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: W0 */
    void mo4599W0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.mo4599W0(layoutInflater, viewGroup, bundle);
        if (this.f3777M != null || this.f4064r0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f4064r0.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: e */
    AbstractC0919i mo4613e() {
        return new e(super.mo4613e());
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated
    /* renamed from: j0 */
    public void mo4628j0(Bundle bundle) {
        super.mo4628j0(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: m0 */
    public void mo4636m0(Context context) {
        super.mo4636m0(context);
        m4600X().m5231f(this.f4063q0);
        if (this.f4067u0) {
            return;
        }
        this.f4066t0 = false;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f4065s0) {
            return;
        }
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        m4950J1(true, true, false);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: p0 */
    public void mo4643p0(Bundle bundle) {
        super.mo4643p0(bundle);
        this.f4053g0 = new Handler();
        this.f4060n0 = this.f3767C == 0;
        if (bundle != null) {
            this.f4057k0 = bundle.getInt("android:style", 0);
            this.f4058l0 = bundle.getInt("android:theme", 0);
            this.f4059m0 = bundle.getBoolean("android:cancelable", true);
            this.f4060n0 = bundle.getBoolean("android:showsDialog", this.f4060n0);
            this.f4061o0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: w0 */
    public void mo4662w0() {
        super.mo4662w0();
        Dialog dialog = this.f4064r0;
        if (dialog != null) {
            this.f4065s0 = true;
            dialog.setOnDismissListener(null);
            this.f4064r0.dismiss();
            if (!this.f4066t0) {
                onDismiss(this.f4064r0);
            }
            this.f4064r0 = null;
            this.f4068v0 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: x0 */
    public void mo4665x0() {
        super.mo4665x0();
        if (!this.f4067u0 && !this.f4066t0) {
            this.f4066t0 = true;
        }
        m4600X().mo5234i(this.f4063q0);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: y0 */
    public LayoutInflater mo4668y0(Bundle bundle) {
        StringBuilder sb;
        String str;
        LayoutInflater mo4668y0 = super.mo4668y0(bundle);
        if (this.f4060n0 && !this.f4062p0) {
            m4951P1(bundle);
            if (FragmentManager.m4705J0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f4064r0;
            return dialog != null ? mo4668y0.cloneInContext(dialog.getContext()) : mo4668y0;
        }
        if (FragmentManager.m4705J0(2)) {
            String str2 = "getting layout inflater for DialogFragment " + this;
            if (this.f4060n0) {
                sb = new StringBuilder();
                str = "mCreatingDialog = true: ";
            } else {
                sb = new StringBuilder();
                str = "mShowsDialog = false: ";
            }
            sb.append(str);
            sb.append(str2);
            Log.d("FragmentManager", sb.toString());
        }
        return mo4668y0;
    }
}
