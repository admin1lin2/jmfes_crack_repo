package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.C0986i0;
import androidx.lifecycle.C0993o;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.activity.f */
/* loaded from: classes.dex */
public class DialogC0087f extends Dialog implements InterfaceC0992n, InterfaceC0089h {

    /* renamed from: c */
    private C0993o f215c;

    /* renamed from: f */
    private final OnBackPressedDispatcher f216f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC0087f(Context context, int i6) {
        super(context, i6);
        C2706h.m14205f(context, "context");
        this.f216f = new OnBackPressedDispatcher(new Runnable() { // from class: androidx.activity.e
            @Override // java.lang.Runnable
            public final void run() {
                DialogC0087f.m227g(DialogC0087f.this);
            }
        });
    }

    /* renamed from: e */
    private final C0993o m225e() {
        C0993o c0993o = this.f215c;
        if (c0993o != null) {
            return c0993o;
        }
        C0993o c0993o2 = new C0993o(this);
        this.f215c = c0993o2;
        return c0993o2;
    }

    /* renamed from: f */
    private final void m226f() {
        Window window = getWindow();
        C2706h.m14202c(window);
        C0986i0.m5306a(window.getDecorView(), this);
        Window window2 = getWindow();
        C2706h.m14202c(window2);
        View decorView = window2.getDecorView();
        C2706h.m14204e(decorView, "window!!.decorView");
        C0091j.m234a(decorView, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final void m227g(DialogC0087f this$0) {
        C2706h.m14205f(this$0, "this$0");
        super.onBackPressed();
    }

    @Override // androidx.lifecycle.InterfaceC0992n
    /* renamed from: a */
    public final Lifecycle mo200a() {
        return m225e();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        C2706h.m14205f(view, "view");
        m226f();
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.activity.InterfaceC0089h
    /* renamed from: c */
    public final OnBackPressedDispatcher mo201c() {
        return this.f216f;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f216f.m222c();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m225e().m5319h(Lifecycle.Event.ON_CREATE);
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        m225e().m5319h(Lifecycle.Event.ON_RESUME);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        m225e().m5319h(Lifecycle.Event.ON_DESTROY);
        this.f215c = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i6) {
        m226f();
        super.setContentView(i6);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        C2706h.m14205f(view, "view");
        m226f();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        C2706h.m14205f(view, "view");
        m226f();
        super.setContentView(view, layoutParams);
    }
}
