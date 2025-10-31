package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.C0664b1;
import p088m2.C2969c;
import p088m2.C2973g;
import p095n2.C3008b;
import p164y2.C3488a;

/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout implements InterfaceC1811a {

    /* renamed from: c */
    private TextView f8638c;

    /* renamed from: f */
    private Button f8639f;

    /* renamed from: g */
    private final TimeInterpolator f8640g;

    /* renamed from: h */
    private int f8641h;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8640g = C3488a.m17281g(context, C2969c.motionEasingEmphasizedInterpolator, C3008b.f13145b);
    }

    /* renamed from: c */
    private static void m10446c(View view, int i6, int i7) {
        if (C0664b1.m3598a0(view)) {
            C0664b1.m3570K0(view, C0664b1.m3567J(view), i6, C0664b1.m3565I(view), i7);
        } else {
            view.setPadding(view.getPaddingLeft(), i6, view.getPaddingRight(), i7);
        }
    }

    /* renamed from: d */
    private boolean m10447d(int i6, int i7, int i8) {
        boolean z5;
        if (i6 != getOrientation()) {
            setOrientation(i6);
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f8638c.getPaddingTop() == i7 && this.f8638c.getPaddingBottom() == i8) {
            return z5;
        }
        m10446c(this.f8638c, i7, i8);
        return true;
    }

    @Override // com.google.android.material.snackbar.InterfaceC1811a
    /* renamed from: a */
    public void mo10448a(int i6, int i7) {
        this.f8638c.setAlpha(0.0f);
        long j6 = i7;
        long j7 = i6;
        this.f8638c.animate().alpha(1.0f).setDuration(j6).setInterpolator(this.f8640g).setStartDelay(j7).start();
        if (this.f8639f.getVisibility() == 0) {
            this.f8639f.setAlpha(0.0f);
            this.f8639f.animate().alpha(1.0f).setDuration(j6).setInterpolator(this.f8640g).setStartDelay(j7).start();
        }
    }

    @Override // com.google.android.material.snackbar.InterfaceC1811a
    /* renamed from: b */
    public void mo10449b(int i6, int i7) {
        this.f8638c.setAlpha(1.0f);
        long j6 = i7;
        long j7 = i6;
        this.f8638c.animate().alpha(0.0f).setDuration(j6).setInterpolator(this.f8640g).setStartDelay(j7).start();
        if (this.f8639f.getVisibility() == 0) {
            this.f8639f.setAlpha(1.0f);
            this.f8639f.animate().alpha(0.0f).setDuration(j6).setInterpolator(this.f8640g).setStartDelay(j7).start();
        }
    }

    public Button getActionView() {
        return this.f8639f;
    }

    public TextView getMessageView() {
        return this.f8638c;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f8638c = (TextView) findViewById(C2973g.snackbar_text);
        this.f8639f = (Button) findViewById(C2973g.snackbar_action);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        if (m10447d(1, r0, r0 - r2) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        if (r1 == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        super.onMeasure(r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (m10447d(0, r0, r0) != false) goto L26;
     */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r8, int r9) {
        /*
            r7 = this;
            super.onMeasure(r8, r9)
            int r0 = r7.getOrientation()
            r1 = 1
            if (r0 != r1) goto Lb
            return
        Lb:
            android.content.res.Resources r0 = r7.getResources()
            int r2 = p088m2.C2971e.design_snackbar_padding_vertical_2lines
            int r0 = r0.getDimensionPixelSize(r2)
            android.content.res.Resources r2 = r7.getResources()
            int r3 = p088m2.C2971e.design_snackbar_padding_vertical
            int r2 = r2.getDimensionPixelSize(r3)
            android.widget.TextView r3 = r7.f8638c
            android.text.Layout r3 = r3.getLayout()
            r4 = 0
            if (r3 == 0) goto L30
            int r3 = r3.getLineCount()
            if (r3 <= r1) goto L30
            r3 = 1
            goto L31
        L30:
            r3 = 0
        L31:
            if (r3 == 0) goto L4a
            int r5 = r7.f8641h
            if (r5 <= 0) goto L4a
            android.widget.Button r5 = r7.f8639f
            int r5 = r5.getMeasuredWidth()
            int r6 = r7.f8641h
            if (r5 <= r6) goto L4a
            int r2 = r0 - r2
            boolean r0 = r7.m10447d(r1, r0, r2)
            if (r0 == 0) goto L55
            goto L56
        L4a:
            if (r3 == 0) goto L4d
            goto L4e
        L4d:
            r0 = r2
        L4e:
            boolean r0 = r7.m10447d(r4, r0, r0)
            if (r0 == 0) goto L55
            goto L56
        L55:
            r1 = 0
        L56:
            if (r1 == 0) goto L5b
            super.onMeasure(r8, r9)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.snackbar.SnackbarContentLayout.onMeasure(int, int):void");
    }

    public void setMaxInlineActionWidth(int i6) {
        this.f8641h = i6;
    }
}
