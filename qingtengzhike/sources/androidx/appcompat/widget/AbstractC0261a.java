package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0664b1;
import androidx.core.view.C0672c3;
import androidx.core.view.InterfaceC0678d3;
import p014c.C1358a;
import p014c.C1367j;

/* renamed from: androidx.appcompat.widget.a */
/* loaded from: classes.dex */
abstract class AbstractC0261a extends ViewGroup {

    /* renamed from: c */
    protected final a f1344c;

    /* renamed from: f */
    protected final Context f1345f;

    /* renamed from: g */
    protected ActionMenuView f1346g;

    /* renamed from: h */
    protected ActionMenuPresenter f1347h;

    /* renamed from: i */
    protected int f1348i;

    /* renamed from: j */
    protected C0672c3 f1349j;

    /* renamed from: k */
    private boolean f1350k;

    /* renamed from: l */
    private boolean f1351l;

    /* renamed from: androidx.appcompat.widget.a$a */
    protected class a implements InterfaceC0678d3 {

        /* renamed from: a */
        private boolean f1352a = false;

        /* renamed from: b */
        int f1353b;

        protected a() {
        }

        @Override // androidx.core.view.InterfaceC0678d3
        /* renamed from: a */
        public void mo1126a(View view) {
            this.f1352a = true;
        }

        @Override // androidx.core.view.InterfaceC0678d3
        /* renamed from: b */
        public void mo419b(View view) {
            if (this.f1352a) {
                return;
            }
            AbstractC0261a abstractC0261a = AbstractC0261a.this;
            abstractC0261a.f1349j = null;
            AbstractC0261a.super.setVisibility(this.f1353b);
        }

        @Override // androidx.core.view.InterfaceC0678d3
        /* renamed from: c */
        public void mo420c(View view) {
            AbstractC0261a.super.setVisibility(0);
            this.f1352a = false;
        }

        /* renamed from: d */
        public a m1127d(C0672c3 c0672c3, int i6) {
            AbstractC0261a.this.f1349j = c0672c3;
            this.f1353b = i6;
            return this;
        }
    }

    AbstractC0261a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    AbstractC0261a(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1344c = new a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(C1358a.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f1345f = context;
        } else {
            this.f1345f = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    /* renamed from: d */
    protected static int m1123d(int i6, int i7, boolean z5) {
        return z5 ? i6 - i7 : i6 + i7;
    }

    /* renamed from: c */
    protected int m1124c(View view, int i6, int i7, int i8) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), i7);
        return Math.max(0, (i6 - view.getMeasuredWidth()) - i8);
    }

    /* renamed from: e */
    protected int m1125e(View view, int i6, int i7, int i8, boolean z5) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i9 = i7 + ((i8 - measuredHeight) / 2);
        if (z5) {
            view.layout(i6 - measuredWidth, i9, i6, measuredHeight + i9);
        } else {
            view.layout(i6, i9, i6 + measuredWidth, measuredHeight + i9);
        }
        return z5 ? -measuredWidth : measuredWidth;
    }

    /* renamed from: f */
    public C0672c3 mo812f(int i6, long j6) {
        C0672c3 m3818b;
        C0672c3 c0672c3 = this.f1349j;
        if (c0672c3 != null) {
            c0672c3.m3819c();
        }
        if (i6 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            m3818b = C0664b1.m3605e(this).m3818b(1.0f);
        } else {
            m3818b = C0664b1.m3605e(this).m3818b(0.0f);
        }
        m3818b.m3821f(j6);
        m3818b.m3823h(this.f1344c.m1127d(m3818b, i6));
        return m3818b;
    }

    public int getAnimatedVisibility() {
        return this.f1349j != null ? this.f1344c.f1353b : getVisibility();
    }

    public int getContentHeight() {
        return this.f1348i;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, C1367j.ActionBar, C1358a.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(C1367j.ActionBar_height, 0));
        obtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f1347h;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m858I(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1351l = false;
        }
        if (!this.f1351l) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f1351l = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1351l = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1350k = false;
        }
        if (!this.f1350k) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f1350k = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1350k = false;
        }
        return true;
    }

    public void setContentHeight(int i6) {
        this.f1348i = i6;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        if (i6 != getVisibility()) {
            C0672c3 c0672c3 = this.f1349j;
            if (c0672c3 != null) {
                c0672c3.m3819c();
            }
            super.setVisibility(i6);
        }
    }
}
