package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.InterfaceC0990l;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
class FragmentStateAdapter$5 implements InterfaceC0990l {

    /* renamed from: c */
    final /* synthetic */ Handler f5847c;

    /* renamed from: f */
    final /* synthetic */ Runnable f5848f;

    @Override // androidx.lifecycle.InterfaceC0990l
    /* renamed from: d */
    public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f5847c.removeCallbacks(this.f5848f);
            interfaceC0992n.mo200a().mo5223c(this);
        }
    }
}
