package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.widget.C0828t;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.Locale;

@ViewPager.InterfaceC1258e
/* loaded from: classes.dex */
public class PagerTitleStrip extends ViewGroup {

    /* renamed from: s */
    private static final int[] f5748s = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};

    /* renamed from: t */
    private static final int[] f5749t = {R.attr.textAllCaps};

    /* renamed from: c */
    ViewPager f5750c;

    /* renamed from: f */
    TextView f5751f;

    /* renamed from: g */
    TextView f5752g;

    /* renamed from: h */
    TextView f5753h;

    /* renamed from: i */
    private int f5754i;

    /* renamed from: j */
    float f5755j;

    /* renamed from: k */
    private int f5756k;

    /* renamed from: l */
    private int f5757l;

    /* renamed from: m */
    private boolean f5758m;

    /* renamed from: n */
    private boolean f5759n;

    /* renamed from: o */
    private final C1251a f5760o;

    /* renamed from: p */
    private WeakReference<AbstractC1266a> f5761p;

    /* renamed from: q */
    private int f5762q;

    /* renamed from: r */
    int f5763r;

    /* renamed from: androidx.viewpager.widget.PagerTitleStrip$a */
    private class C1251a extends DataSetObserver implements ViewPager.InterfaceC1262i, ViewPager.InterfaceC1261h {

        /* renamed from: a */
        private int f5764a;

        C1251a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1262i
        /* renamed from: a */
        public void mo7149a(int i6, float f6, int i7) {
            if (f6 > 0.5f) {
                i6++;
            }
            PagerTitleStrip.this.mo7146c(i6, f6, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1262i
        /* renamed from: b */
        public void mo7150b(int i6) {
            this.f5764a = i6;
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1262i
        /* renamed from: c */
        public void mo7151c(int i6) {
            if (this.f5764a == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.m7148b(pagerTitleStrip.f5750c.getCurrentItem(), PagerTitleStrip.this.f5750c.getAdapter());
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                float f6 = pagerTitleStrip2.f5755j;
                if (f6 < 0.0f) {
                    f6 = 0.0f;
                }
                pagerTitleStrip2.mo7146c(pagerTitleStrip2.f5750c.getCurrentItem(), f6, true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1261h
        /* renamed from: d */
        public void mo7152d(ViewPager viewPager, AbstractC1266a abstractC1266a, AbstractC1266a abstractC1266a2) {
            PagerTitleStrip.this.m7147a(abstractC1266a, abstractC1266a2);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.m7148b(pagerTitleStrip.f5750c.getCurrentItem(), PagerTitleStrip.this.f5750c.getAdapter());
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            float f6 = pagerTitleStrip2.f5755j;
            if (f6 < 0.0f) {
                f6 = 0.0f;
            }
            pagerTitleStrip2.mo7146c(pagerTitleStrip2.f5750c.getCurrentItem(), f6, true);
        }
    }

    /* renamed from: androidx.viewpager.widget.PagerTitleStrip$b */
    private static class C1252b extends SingleLineTransformationMethod {

        /* renamed from: c */
        private Locale f5766c;

        C1252b(Context context) {
            this.f5766c = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f5766c);
            }
            return null;
        }
    }

    public PagerTitleStrip(Context context) {
        this(context, null);
    }

    public PagerTitleStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5754i = -1;
        this.f5755j = -1.0f;
        this.f5760o = new C1251a();
        TextView textView = new TextView(context);
        this.f5751f = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f5752g = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f5753h = textView3;
        addView(textView3);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f5748s);
        boolean z5 = false;
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            C0828t.m4282o(this.f5751f, resourceId);
            C0828t.m4282o(this.f5752g, resourceId);
            C0828t.m4282o(this.f5753h, resourceId);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            setTextSize(0, dimensionPixelSize);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            int color = obtainStyledAttributes.getColor(2, 0);
            this.f5751f.setTextColor(color);
            this.f5752g.setTextColor(color);
            this.f5753h.setTextColor(color);
        }
        this.f5757l = obtainStyledAttributes.getInteger(3, 80);
        obtainStyledAttributes.recycle();
        this.f5763r = this.f5752g.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        this.f5751f.setEllipsize(TextUtils.TruncateAt.END);
        this.f5752g.setEllipsize(TextUtils.TruncateAt.END);
        this.f5753h.setEllipsize(TextUtils.TruncateAt.END);
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f5749t);
            z5 = obtainStyledAttributes2.getBoolean(0, false);
            obtainStyledAttributes2.recycle();
        }
        TextView textView4 = this.f5751f;
        if (z5) {
            setSingleLineAllCaps(textView4);
            setSingleLineAllCaps(this.f5752g);
            setSingleLineAllCaps(this.f5753h);
        } else {
            textView4.setSingleLine();
            this.f5752g.setSingleLine();
            this.f5753h.setSingleLine();
        }
        this.f5756k = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new C1252b(textView.getContext()));
    }

    /* renamed from: a */
    void m7147a(AbstractC1266a abstractC1266a, AbstractC1266a abstractC1266a2) {
        if (abstractC1266a != null) {
            abstractC1266a.m7222u(this.f5760o);
            this.f5761p = null;
        }
        if (abstractC1266a2 != null) {
            abstractC1266a2.m7214m(this.f5760o);
            this.f5761p = new WeakReference<>(abstractC1266a2);
        }
        ViewPager viewPager = this.f5750c;
        if (viewPager != null) {
            this.f5754i = -1;
            this.f5755j = -1.0f;
            m7148b(viewPager.getCurrentItem(), abstractC1266a2);
            requestLayout();
        }
    }

    /* renamed from: b */
    void m7148b(int i6, AbstractC1266a abstractC1266a) {
        int mo7206e = abstractC1266a != null ? abstractC1266a.mo7206e() : 0;
        this.f5758m = true;
        CharSequence charSequence = null;
        this.f5751f.setText((i6 < 1 || abstractC1266a == null) ? null : abstractC1266a.m7208g(i6 - 1));
        this.f5752g.setText((abstractC1266a == null || i6 >= mo7206e) ? null : abstractC1266a.m7208g(i6));
        int i7 = i6 + 1;
        if (i7 < mo7206e && abstractC1266a != null) {
            charSequence = abstractC1266a.m7208g(i7);
        }
        this.f5753h.setText(charSequence);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.f5751f.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f5752g.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f5753h.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f5754i = i6;
        if (!this.f5759n) {
            mo7146c(i6, this.f5755j, false);
        }
        this.f5758m = false;
    }

    /* renamed from: c */
    void mo7146c(int i6, float f6, boolean z5) {
        int i7;
        int i8;
        int i9;
        int i10;
        if (i6 != this.f5754i) {
            m7148b(i6, this.f5750c.getAdapter());
        } else if (!z5 && f6 == this.f5755j) {
            return;
        }
        this.f5759n = true;
        int measuredWidth = this.f5751f.getMeasuredWidth();
        int measuredWidth2 = this.f5752g.getMeasuredWidth();
        int measuredWidth3 = this.f5753h.getMeasuredWidth();
        int i11 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i12 = paddingRight + i11;
        int i13 = (width - (paddingLeft + i11)) - i12;
        float f7 = 0.5f + f6;
        if (f7 > 1.0f) {
            f7 -= 1.0f;
        }
        int i14 = ((width - i12) - ((int) (i13 * f7))) - i11;
        int i15 = measuredWidth2 + i14;
        int baseline = this.f5751f.getBaseline();
        int baseline2 = this.f5752g.getBaseline();
        int baseline3 = this.f5753h.getBaseline();
        int max = Math.max(Math.max(baseline, baseline2), baseline3);
        int i16 = max - baseline;
        int i17 = max - baseline2;
        int i18 = max - baseline3;
        int max2 = Math.max(Math.max(this.f5751f.getMeasuredHeight() + i16, this.f5752g.getMeasuredHeight() + i17), this.f5753h.getMeasuredHeight() + i18);
        int i19 = this.f5757l & 112;
        if (i19 == 16) {
            i7 = (((height - paddingTop) - paddingBottom) - max2) / 2;
        } else {
            if (i19 != 80) {
                i8 = i16 + paddingTop;
                i9 = i17 + paddingTop;
                i10 = paddingTop + i18;
                TextView textView = this.f5752g;
                textView.layout(i14, i9, i15, textView.getMeasuredHeight() + i9);
                int min = Math.min(paddingLeft, (i14 - this.f5756k) - measuredWidth);
                TextView textView2 = this.f5751f;
                textView2.layout(min, i8, measuredWidth + min, textView2.getMeasuredHeight() + i8);
                int max3 = Math.max((width - paddingRight) - measuredWidth3, i15 + this.f5756k);
                TextView textView3 = this.f5753h;
                textView3.layout(max3, i10, max3 + measuredWidth3, textView3.getMeasuredHeight() + i10);
                this.f5755j = f6;
                this.f5759n = false;
            }
            i7 = (height - paddingBottom) - max2;
        }
        i8 = i16 + i7;
        i9 = i17 + i7;
        i10 = i7 + i18;
        TextView textView4 = this.f5752g;
        textView4.layout(i14, i9, i15, textView4.getMeasuredHeight() + i9);
        int min2 = Math.min(paddingLeft, (i14 - this.f5756k) - measuredWidth);
        TextView textView22 = this.f5751f;
        textView22.layout(min2, i8, measuredWidth + min2, textView22.getMeasuredHeight() + i8);
        int max32 = Math.max((width - paddingRight) - measuredWidth3, i15 + this.f5756k);
        TextView textView32 = this.f5753h;
        textView32.layout(max32, i10, max32 + measuredWidth3, textView32.getMeasuredHeight() + i10);
        this.f5755j = f6;
        this.f5759n = false;
    }

    int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f5756k;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        AbstractC1266a adapter = viewPager.getAdapter();
        viewPager.m7180O(this.f5760o);
        viewPager.m7183b(this.f5760o);
        this.f5750c = viewPager;
        WeakReference<AbstractC1266a> weakReference = this.f5761p;
        m7147a(weakReference != null ? weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f5750c;
        if (viewPager != null) {
            m7147a(viewPager.getAdapter(), null);
            this.f5750c.m7180O(null);
            this.f5750c.m7176H(this.f5760o);
            this.f5750c = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        if (this.f5750c != null) {
            float f6 = this.f5755j;
            if (f6 < 0.0f) {
                f6 = 0.0f;
            }
            mo7146c(this.f5754i, f6, true);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int max;
        if (View.MeasureSpec.getMode(i6) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, paddingTop, -2);
        int size = View.MeasureSpec.getSize(i6);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i6, (int) (size * 0.2f), -2);
        this.f5751f.measure(childMeasureSpec2, childMeasureSpec);
        this.f5752g.measure(childMeasureSpec2, childMeasureSpec);
        this.f5753h.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i7) == 1073741824) {
            max = View.MeasureSpec.getSize(i7);
        } else {
            max = Math.max(getMinHeight(), this.f5752g.getMeasuredHeight() + paddingTop);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(max, i7, this.f5752g.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f5758m) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i6) {
        this.f5757l = i6;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f6) {
        int i6 = ((int) (f6 * 255.0f)) & 255;
        this.f5762q = i6;
        int i7 = (i6 << 24) | (this.f5763r & 16777215);
        this.f5751f.setTextColor(i7);
        this.f5753h.setTextColor(i7);
    }

    public void setTextColor(int i6) {
        this.f5763r = i6;
        this.f5752g.setTextColor(i6);
        int i7 = (this.f5762q << 24) | (this.f5763r & 16777215);
        this.f5751f.setTextColor(i7);
        this.f5753h.setTextColor(i7);
    }

    public void setTextSize(int i6, float f6) {
        this.f5751f.setTextSize(i6, f6);
        this.f5752g.setTextSize(i6, f6);
        this.f5753h.setTextSize(i6, f6);
    }

    public void setTextSpacing(int i6) {
        this.f5756k = i6;
        requestLayout();
    }
}
