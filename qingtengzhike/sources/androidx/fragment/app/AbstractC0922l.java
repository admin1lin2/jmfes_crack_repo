package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.content.C0502a;
import androidx.core.util.C0622h;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: androidx.fragment.app.l */
/* loaded from: classes.dex */
public abstract class AbstractC0922l<E> extends AbstractC0919i {

    /* renamed from: c */
    private final Activity f4095c;

    /* renamed from: f */
    private final Context f4096f;

    /* renamed from: g */
    private final Handler f4097g;

    /* renamed from: h */
    private final int f4098h;

    /* renamed from: i */
    final FragmentManager f4099i;

    AbstractC0922l(Activity activity, Context context, Handler handler, int i6) {
        this.f4099i = new C0932t();
        this.f4095c = activity;
        this.f4096f = (Context) C0622h.m3362g(context, "context == null");
        this.f4097g = (Handler) C0622h.m3362g(handler, "handler == null");
        this.f4098h = i6;
    }

    AbstractC0922l(FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, new Handler(), 0);
    }

    /* renamed from: A */
    public void mo4695A() {
    }

    @Override // androidx.fragment.app.AbstractC0919i
    /* renamed from: h */
    public View mo4677h(int i6) {
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0919i
    /* renamed from: i */
    public boolean mo4678i() {
        return true;
    }

    /* renamed from: m */
    Activity m4992m() {
        return this.f4095c;
    }

    /* renamed from: n */
    Context m4993n() {
        return this.f4096f;
    }

    /* renamed from: s */
    public Handler m4994s() {
        return this.f4097g;
    }

    /* renamed from: v */
    public void mo4699v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    /* renamed from: x */
    public abstract E mo4700x();

    /* renamed from: y */
    public LayoutInflater mo4701y() {
        return LayoutInflater.from(this.f4096f);
    }

    /* renamed from: z */
    public void m4995z(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i6, Bundle bundle) {
        if (i6 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        C0502a.m2906k(this.f4096f, intent, bundle);
    }
}
