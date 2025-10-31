package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.fragment.app.m */
/* loaded from: classes.dex */
class LayoutInflaterFactory2C0923m implements LayoutInflater.Factory2 {

    /* renamed from: c */
    final FragmentManager f4100c;

    /* renamed from: androidx.fragment.app.m$a */
    class a implements View.OnAttachStateChangeListener {

        /* renamed from: c */
        final /* synthetic */ C0935w f4101c;

        a(C0935w c0935w) {
            this.f4101c = c0935w;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment m5053k = this.f4101c.m5053k();
            this.f4101c.m5054m();
            SpecialEffectsController.m4858n((ViewGroup) m5053k.f3777M.getParent(), LayoutInflaterFactory2C0923m.this.f4100c).m4867j();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    LayoutInflaterFactory2C0923m(FragmentManager fragmentManager) {
        this.f4100c = fragmentManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016d  */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onCreateView(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.LayoutInflaterFactory2C0923m.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
