package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.core.view.r0 */
/* loaded from: classes.dex */
public class C0753r0 {

    /* renamed from: a */
    private int f3494a;

    /* renamed from: b */
    private int f3495b;

    public C0753r0(ViewGroup viewGroup) {
    }

    /* renamed from: a */
    public int m4039a() {
        return this.f3494a | this.f3495b;
    }

    /* renamed from: b */
    public void m4040b(View view, View view2, int i6) {
        m4041c(view, view2, i6, 0);
    }

    /* renamed from: c */
    public void m4041c(View view, View view2, int i6, int i7) {
        if (i7 == 1) {
            this.f3495b = i6;
        } else {
            this.f3494a = i6;
        }
    }

    /* renamed from: d */
    public void m4042d(View view) {
        m4043e(view, 0);
    }

    /* renamed from: e */
    public void m4043e(View view, int i6) {
        if (i6 == 1) {
            this.f3495b = 0;
        } else {
            this.f3494a = 0;
        }
    }
}
