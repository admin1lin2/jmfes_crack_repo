package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import p014c.C1361d;
import p014c.C1363f;
import p014c.C1364g;
import p014c.C1366i;

/* renamed from: androidx.appcompat.widget.u2 */
/* loaded from: classes.dex */
class C0344u2 {

    /* renamed from: a */
    private final Context f1563a;

    /* renamed from: b */
    private final View f1564b;

    /* renamed from: c */
    private final TextView f1565c;

    /* renamed from: d */
    private final WindowManager.LayoutParams f1566d;

    /* renamed from: e */
    private final Rect f1567e;

    /* renamed from: f */
    private final int[] f1568f;

    /* renamed from: g */
    private final int[] f1569g;

    C0344u2(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f1566d = layoutParams;
        this.f1567e = new Rect();
        this.f1568f = new int[2];
        this.f1569g = new int[2];
        this.f1563a = context;
        View inflate = LayoutInflater.from(context).inflate(C1364g.abc_tooltip, (ViewGroup) null);
        this.f1564b = inflate;
        this.f1565c = (TextView) inflate.findViewById(C1363f.message);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = C1366i.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    /* renamed from: a */
    private void m1467a(View view, int i6, int i7, boolean z5, WindowManager.LayoutParams layoutParams) {
        int height;
        int i8;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f1563a.getResources().getDimensionPixelOffset(C1361d.tooltip_precise_anchor_threshold);
        if (view.getWidth() < dimensionPixelOffset) {
            i6 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f1563a.getResources().getDimensionPixelOffset(C1361d.tooltip_precise_anchor_extra_offset);
            height = i7 + dimensionPixelOffset2;
            i8 = i7 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i8 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f1563a.getResources().getDimensionPixelOffset(z5 ? C1361d.tooltip_y_offset_touch : C1361d.tooltip_y_offset_non_touch);
        View m1468b = m1468b(view);
        if (m1468b == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        m1468b.getWindowVisibleDisplayFrame(this.f1567e);
        Rect rect = this.f1567e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f1563a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f1567e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        m1468b.getLocationOnScreen(this.f1569g);
        view.getLocationOnScreen(this.f1568f);
        int[] iArr = this.f1568f;
        int i9 = iArr[0];
        int[] iArr2 = this.f1569g;
        int i10 = i9 - iArr2[0];
        iArr[0] = i10;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i10 + i6) - (m1468b.getWidth() / 2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f1564b.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredHeight = this.f1564b.getMeasuredHeight();
        int i11 = this.f1568f[1];
        int i12 = ((i8 + i11) - dimensionPixelOffset3) - measuredHeight;
        int i13 = i11 + height + dimensionPixelOffset3;
        if (!z5 ? measuredHeight + i13 <= this.f1567e.height() : i12 < 0) {
            layoutParams.y = i12;
        } else {
            layoutParams.y = i13;
        }
    }

    /* renamed from: b */
    private static View m1468b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }

    /* renamed from: c */
    void m1469c() {
        if (m1470d()) {
            ((WindowManager) this.f1563a.getSystemService("window")).removeView(this.f1564b);
        }
    }

    /* renamed from: d */
    boolean m1470d() {
        return this.f1564b.getParent() != null;
    }

    /* renamed from: e */
    void m1471e(View view, int i6, int i7, boolean z5, CharSequence charSequence) {
        if (m1470d()) {
            m1469c();
        }
        this.f1565c.setText(charSequence);
        m1467a(view, i6, i7, z5, this.f1566d);
        ((WindowManager) this.f1563a.getSystemService("window")).addView(this.f1564b, this.f1566d);
    }
}
