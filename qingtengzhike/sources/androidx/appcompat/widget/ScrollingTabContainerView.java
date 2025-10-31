package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.C0147a;
import androidx.appcompat.widget.LinearLayoutCompat;
import p014c.C1358a;

/* loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: p */
    private static final Interpolator f1144p = new DecelerateInterpolator();

    /* renamed from: c */
    Runnable f1145c;

    /* renamed from: f */
    private ViewOnClickListenerC0230c f1146f;

    /* renamed from: g */
    LinearLayoutCompat f1147g;

    /* renamed from: h */
    private Spinner f1148h;

    /* renamed from: i */
    private boolean f1149i;

    /* renamed from: j */
    int f1150j;

    /* renamed from: k */
    int f1151k;

    /* renamed from: l */
    private int f1152l;

    /* renamed from: m */
    private int f1153m;

    /* renamed from: n */
    protected ViewPropertyAnimator f1154n;

    /* renamed from: o */
    protected final C0232e f1155o;

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$a */
    class RunnableC0228a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ View f1156c;

        RunnableC0228a(View view) {
            this.f1156c = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollingTabContainerView.this.smoothScrollTo(this.f1156c.getLeft() - ((ScrollingTabContainerView.this.getWidth() - this.f1156c.getWidth()) / 2), 0);
            ScrollingTabContainerView.this.f1145c = null;
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$b */
    private class C0229b extends BaseAdapter {
        C0229b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f1147g.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i6) {
            return ((C0231d) ScrollingTabContainerView.this.f1147g.getChildAt(i6)).m1007b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i6) {
            return i6;
        }

        @Override // android.widget.Adapter
        public View getView(int i6, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.m1005d((ActionBar.AbstractC0099b) getItem(i6), true);
            }
            ((C0231d) view).m1006a((ActionBar.AbstractC0099b) getItem(i6));
            return view;
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$c */
    private class ViewOnClickListenerC0230c implements View.OnClickListener {
        ViewOnClickListenerC0230c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((C0231d) view).m1007b().m277e();
            int childCount = ScrollingTabContainerView.this.f1147g.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = ScrollingTabContainerView.this.f1147g.getChildAt(i6);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$d */
    private class C0231d extends LinearLayout {

        /* renamed from: c */
        private final int[] f1160c;

        /* renamed from: f */
        private ActionBar.AbstractC0099b f1161f;

        /* renamed from: g */
        private TextView f1162g;

        /* renamed from: h */
        private ImageView f1163h;

        /* renamed from: i */
        private View f1164i;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C0231d(android.content.Context r6, androidx.appcompat.app.ActionBar.AbstractC0099b r7, boolean r8) {
            /*
                r4 = this;
                androidx.appcompat.widget.ScrollingTabContainerView.this = r5
                int r5 = p014c.C1358a.actionBarTabStyle
                r0 = 0
                r4.<init>(r6, r0, r5)
                r1 = 1
                int[] r1 = new int[r1]
                r2 = 16842964(0x10100d4, float:2.3694152E-38)
                r3 = 0
                r1[r3] = r2
                r4.f1160c = r1
                r4.f1161f = r7
                androidx.appcompat.widget.m2 r5 = androidx.appcompat.widget.C0312m2.m1332v(r6, r0, r1, r5, r3)
                boolean r6 = r5.m1351s(r3)
                if (r6 == 0) goto L26
                android.graphics.drawable.Drawable r6 = r5.m1339g(r3)
                r4.setBackgroundDrawable(r6)
            L26:
                r5.m1352w()
                if (r8 == 0) goto L31
                r5 = 8388627(0x800013, float:1.175497E-38)
                r4.setGravity(r5)
            L31:
                r4.m1008c()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ScrollingTabContainerView.C0231d.<init>(androidx.appcompat.widget.ScrollingTabContainerView, android.content.Context, androidx.appcompat.app.ActionBar$b, boolean):void");
        }

        /* renamed from: a */
        public void m1006a(ActionBar.AbstractC0099b abstractC0099b) {
            this.f1161f = abstractC0099b;
            m1008c();
        }

        /* renamed from: b */
        public ActionBar.AbstractC0099b m1007b() {
            return this.f1161f;
        }

        /* renamed from: c */
        public void m1008c() {
            ActionBar.AbstractC0099b abstractC0099b = this.f1161f;
            View m274b = abstractC0099b.m274b();
            if (m274b != null) {
                ViewParent parent = m274b.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(m274b);
                    }
                    addView(m274b);
                }
                this.f1164i = m274b;
                TextView textView = this.f1162g;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1163h;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1163h.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1164i;
            if (view != null) {
                removeView(view);
                this.f1164i = null;
            }
            Drawable m275c = abstractC0099b.m275c();
            CharSequence m276d = abstractC0099b.m276d();
            if (m275c != null) {
                if (this.f1163h == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f1163h = appCompatImageView;
                }
                this.f1163h.setImageDrawable(m275c);
                this.f1163h.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1163h;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1163h.setImageDrawable(null);
                }
            }
            boolean z5 = !TextUtils.isEmpty(m276d);
            if (z5) {
                if (this.f1162g == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, C1358a.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f1162g = appCompatTextView;
                }
                this.f1162g.setText(m276d);
                this.f1162g.setVisibility(0);
            } else {
                TextView textView2 = this.f1162g;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1162g.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f1163h;
            if (imageView3 != null) {
                imageView3.setContentDescription(abstractC0099b.m273a());
            }
            C0328q2.m1423a(this, z5 ? null : abstractC0099b.m273a());
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i6, int i7) {
            super.onMeasure(i6, i7);
            if (ScrollingTabContainerView.this.f1150j > 0) {
                int measuredWidth = getMeasuredWidth();
                int i8 = ScrollingTabContainerView.this.f1150j;
                if (measuredWidth > i8) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), i7);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z5) {
            boolean z6 = isSelected() != z5;
            super.setSelected(z5);
            if (z6 && z5) {
                sendAccessibilityEvent(4);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$e */
    protected class C0232e extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f1166a = false;

        /* renamed from: b */
        private int f1167b;

        protected C0232e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f1166a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f1166a) {
                return;
            }
            ScrollingTabContainerView scrollingTabContainerView = ScrollingTabContainerView.this;
            scrollingTabContainerView.f1154n = null;
            scrollingTabContainerView.setVisibility(this.f1167b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScrollingTabContainerView.this.setVisibility(0);
            this.f1166a = false;
        }
    }

    public ScrollingTabContainerView(Context context) {
        super(context);
        this.f1155o = new C0232e();
        setHorizontalScrollBarEnabled(false);
        C0147a m559b = C0147a.m559b(context);
        setContentHeight(m559b.m564f());
        this.f1151k = m559b.m563e();
        LinearLayoutCompat m1000c = m1000c();
        this.f1147g = m1000c;
        addView(m1000c, new ViewGroup.LayoutParams(-2, -1));
    }

    /* renamed from: b */
    private Spinner m999b() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, C1358a.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    /* renamed from: c */
    private LinearLayoutCompat m1000c() {
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, C1358a.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        return linearLayoutCompat;
    }

    /* renamed from: e */
    private boolean m1001e() {
        Spinner spinner = this.f1148h;
        return spinner != null && spinner.getParent() == this;
    }

    /* renamed from: f */
    private void m1002f() {
        if (m1001e()) {
            return;
        }
        if (this.f1148h == null) {
            this.f1148h = m999b();
        }
        removeView(this.f1147g);
        addView(this.f1148h, new ViewGroup.LayoutParams(-2, -1));
        if (this.f1148h.getAdapter() == null) {
            this.f1148h.setAdapter((SpinnerAdapter) new C0229b());
        }
        Runnable runnable = this.f1145c;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f1145c = null;
        }
        this.f1148h.setSelection(this.f1153m);
    }

    /* renamed from: g */
    private boolean m1003g() {
        if (!m1001e()) {
            return false;
        }
        removeView(this.f1148h);
        addView(this.f1147g, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1148h.getSelectedItemPosition());
        return false;
    }

    /* renamed from: a */
    public void m1004a(int i6) {
        View childAt = this.f1147g.getChildAt(i6);
        Runnable runnable = this.f1145c;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        RunnableC0228a runnableC0228a = new RunnableC0228a(childAt);
        this.f1145c = runnableC0228a;
        post(runnableC0228a);
    }

    /* renamed from: d */
    C0231d m1005d(ActionBar.AbstractC0099b abstractC0099b, boolean z5) {
        C0231d c0231d = new C0231d(this, getContext(), abstractC0099b, z5);
        if (z5) {
            c0231d.setBackgroundDrawable(null);
            c0231d.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1152l));
        } else {
            c0231d.setFocusable(true);
            if (this.f1146f == null) {
                this.f1146f = new ViewOnClickListenerC0230c();
            }
            c0231d.setOnClickListener(this.f1146f);
        }
        return c0231d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1145c;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0147a m559b = C0147a.m559b(getContext());
        setContentHeight(m559b.m564f());
        this.f1151k = m559b.m563e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1145c;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i6, long j6) {
        ((C0231d) view).m1007b().m277e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i6, int i7) {
        int i8;
        int mode = View.MeasureSpec.getMode(i6);
        boolean z5 = mode == 1073741824;
        setFillViewport(z5);
        int childCount = this.f1147g.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            i8 = -1;
        } else {
            if (childCount > 2) {
                this.f1150j = (int) (View.MeasureSpec.getSize(i6) * 0.4f);
            } else {
                this.f1150j = View.MeasureSpec.getSize(i6) / 2;
            }
            i8 = Math.min(this.f1150j, this.f1151k);
        }
        this.f1150j = i8;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1152l, 1073741824);
        if (!z5 && this.f1149i) {
            this.f1147g.measure(0, makeMeasureSpec);
            if (this.f1147g.getMeasuredWidth() > View.MeasureSpec.getSize(i6)) {
                m1002f();
                int measuredWidth = getMeasuredWidth();
                super.onMeasure(i6, makeMeasureSpec);
                int measuredWidth2 = getMeasuredWidth();
                if (z5 || measuredWidth == measuredWidth2) {
                }
                setTabSelected(this.f1153m);
                return;
            }
        }
        m1003g();
        int measuredWidth3 = getMeasuredWidth();
        super.onMeasure(i6, makeMeasureSpec);
        int measuredWidth22 = getMeasuredWidth();
        if (z5) {
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z5) {
        this.f1149i = z5;
    }

    public void setContentHeight(int i6) {
        this.f1152l = i6;
        requestLayout();
    }

    public void setTabSelected(int i6) {
        this.f1153m = i6;
        int childCount = this.f1147g.getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = this.f1147g.getChildAt(i7);
            boolean z5 = i7 == i6;
            childAt.setSelected(z5);
            if (z5) {
                m1004a(i6);
            }
            i7++;
        }
        Spinner spinner = this.f1148h;
        if (spinner == null || i6 < 0) {
            return;
        }
        spinner.setSelection(i6);
    }
}
