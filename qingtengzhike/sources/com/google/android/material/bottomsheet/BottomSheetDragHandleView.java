package com.google.android.material.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.InterfaceC0640f0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p040f3.C2441a;
import p088m2.C2969c;
import p088m2.C2977k;
import p088m2.C2978l;

/* loaded from: classes.dex */
public class BottomSheetDragHandleView extends AppCompatImageView implements AccessibilityManager.AccessibilityStateChangeListener {

    /* renamed from: q */
    private static final int f7286q = C2978l.Widget_Material3_BottomSheet_DragHandle;

    /* renamed from: h */
    private final AccessibilityManager f7287h;

    /* renamed from: i */
    private BottomSheetBehavior<?> f7288i;

    /* renamed from: j */
    private boolean f7289j;

    /* renamed from: k */
    private boolean f7290k;

    /* renamed from: l */
    private boolean f7291l;

    /* renamed from: m */
    private final String f7292m;

    /* renamed from: n */
    private final String f7293n;

    /* renamed from: o */
    private final String f7294o;

    /* renamed from: p */
    private final BottomSheetBehavior.AbstractC1572f f7295p;

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetDragHandleView$a */
    class C1574a extends BottomSheetBehavior.AbstractC1572f {
        C1574a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC1572f
        /* renamed from: b */
        public void mo8819b(View view, float f6) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC1572f
        /* renamed from: c */
        public void mo8820c(View view, int i6) {
            BottomSheetDragHandleView.this.m8832k(i6);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetDragHandleView$b */
    class C1575b extends C0623a {
        C1575b() {
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: h */
        public void mo3372h(View view, AccessibilityEvent accessibilityEvent) {
            super.mo3372h(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 1) {
                BottomSheetDragHandleView.this.m8828g();
            }
        }
    }

    public BottomSheetDragHandleView(Context context) {
        this(context, null);
    }

    public BottomSheetDragHandleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.bottomSheetDragHandleStyle);
    }

    public BottomSheetDragHandleView(Context context, AttributeSet attributeSet, int i6) {
        super(C2441a.m13271c(context, attributeSet, i6, f7286q), attributeSet, i6);
        this.f7292m = getResources().getString(C2977k.bottomsheet_action_expand);
        this.f7293n = getResources().getString(C2977k.bottomsheet_action_collapse);
        this.f7294o = getResources().getString(C2977k.bottomsheet_drag_handle_clicked);
        this.f7295p = new C1574a();
        this.f7287h = (AccessibilityManager) getContext().getSystemService("accessibility");
        m8833l();
        C0664b1.m3638u0(this, new C1575b());
    }

    /* renamed from: f */
    private void m8827f(String str) {
        if (this.f7287h == null) {
            return;
        }
        AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
        obtain.getText().add(str);
        this.f7287h.sendAccessibilityEvent(obtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m8828g() {
        boolean z5 = false;
        if (!this.f7290k) {
            return false;
        }
        m8827f(this.f7294o);
        if (!this.f7288i.m8807q0() && !this.f7288i.m8800V0()) {
            z5 = true;
        }
        int m8806m0 = this.f7288i.m8806m0();
        int i6 = 6;
        if (m8806m0 == 4) {
            if (!z5) {
                i6 = 3;
            }
        } else if (m8806m0 != 3) {
            i6 = this.f7291l ? 3 : 4;
        } else if (!z5) {
            i6 = 4;
        }
        this.f7288i.m8796P0(i6);
        return true;
    }

    /* renamed from: h */
    private BottomSheetBehavior<?> m8829h() {
        View view = this;
        while (true) {
            view = m8830i(view);
            if (view == null) {
                return null;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0459e) {
                CoordinatorLayout.Behavior m2765f = ((CoordinatorLayout.C0459e) layoutParams).m2765f();
                if (m2765f instanceof BottomSheetBehavior) {
                    return (BottomSheetBehavior) m2765f;
                }
            }
        }
    }

    /* renamed from: i */
    private static View m8830i(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public /* synthetic */ boolean m8831j(View view, InterfaceC0640f0.a aVar) {
        return m8828g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m8832k(int r3) {
        /*
            r2 = this;
            r0 = 4
            if (r3 != r0) goto L7
            r3 = 1
        L4:
            r2.f7291l = r3
            goto Lc
        L7:
            r0 = 3
            if (r3 != r0) goto Lc
            r3 = 0
            goto L4
        Lc:
            androidx.core.view.accessibility.c0$a r3 = androidx.core.view.accessibility.C0634c0.a.f3371i
            boolean r0 = r2.f7291l
            if (r0 == 0) goto L15
            java.lang.String r0 = r2.f7292m
            goto L17
        L15:
            java.lang.String r0 = r2.f7293n
        L17:
            p2.a r1 = new p2.a
            r1.<init>()
            androidx.core.view.C0664b1.m3630q0(r2, r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetDragHandleView.m8832k(int):void");
    }

    /* renamed from: l */
    private void m8833l() {
        this.f7290k = this.f7289j && this.f7288i != null;
        C0664b1.m3560F0(this, this.f7288i == null ? 2 : 1);
        setClickable(this.f7290k);
    }

    private void setBottomSheetBehavior(BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior<?> bottomSheetBehavior2 = this.f7288i;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.m8812w0(this.f7295p);
            this.f7288i.m8782B0(null);
        }
        this.f7288i = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.m8782B0(this);
            m8832k(this.f7288i.m8806m0());
            this.f7288i.m8802Y(this.f7295p);
        }
        m8833l();
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean z5) {
        this.f7289j = z5;
        m8833l();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setBottomSheetBehavior(m8829h());
        AccessibilityManager accessibilityManager = this.f7287h;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            onAccessibilityStateChanged(this.f7287h.isEnabled());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.f7287h;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior(null);
        super.onDetachedFromWindow();
    }
}
