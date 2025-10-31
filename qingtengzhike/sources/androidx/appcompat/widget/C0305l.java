package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.widget.C0822n;
import p014c.C1367j;

/* renamed from: androidx.appcompat.widget.l */
/* loaded from: classes.dex */
class C0305l extends PopupWindow {

    /* renamed from: b */
    private static final boolean f1457b = false;

    /* renamed from: a */
    private boolean f1458a;

    public C0305l(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        m1305a(context, attributeSet, i6, i7);
    }

    /* renamed from: a */
    private void m1305a(Context context, AttributeSet attributeSet, int i6, int i7) {
        C0312m2 m1332v = C0312m2.m1332v(context, attributeSet, C1367j.PopupWindow, i6, i7);
        int i8 = C1367j.PopupWindow_overlapAnchor;
        if (m1332v.m1351s(i8)) {
            m1306b(m1332v.m1333a(i8, false));
        }
        setBackgroundDrawable(m1332v.m1339g(C1367j.PopupWindow_android_popupBackground));
        m1332v.m1352w();
    }

    /* renamed from: b */
    private void m1306b(boolean z5) {
        if (f1457b) {
            this.f1458a = z5;
        } else {
            C0822n.m4255a(this, z5);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i6, int i7) {
        if (f1457b && this.f1458a) {
            i7 -= view.getHeight();
        }
        super.showAsDropDown(view, i6, i7);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i6, int i7, int i8) {
        if (f1457b && this.f1458a) {
            i7 -= view.getHeight();
        }
        super.showAsDropDown(view, i6, i7, i8);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i6, int i7, int i8, int i9) {
        if (f1457b && this.f1458a) {
            i7 -= view.getHeight();
        }
        super.update(view, i6, i7, i8, i9);
    }
}
