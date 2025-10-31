package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.content.C0502a;

/* loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {

    /* renamed from: A */
    private final Paint f5730A;

    /* renamed from: B */
    private final Rect f5731B;

    /* renamed from: C */
    private int f5732C;

    /* renamed from: D */
    private boolean f5733D;

    /* renamed from: E */
    private boolean f5734E;

    /* renamed from: F */
    private int f5735F;

    /* renamed from: G */
    private boolean f5736G;

    /* renamed from: H */
    private float f5737H;

    /* renamed from: I */
    private float f5738I;

    /* renamed from: J */
    private int f5739J;

    /* renamed from: u */
    private int f5740u;

    /* renamed from: v */
    private int f5741v;

    /* renamed from: w */
    private int f5742w;

    /* renamed from: x */
    private int f5743x;

    /* renamed from: y */
    private int f5744y;

    /* renamed from: z */
    private int f5745z;

    /* renamed from: androidx.viewpager.widget.PagerTabStrip$a */
    class ViewOnClickListenerC1249a implements View.OnClickListener {
        ViewOnClickListenerC1249a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PagerTabStrip.this.f5750c.setCurrentItem(r2.getCurrentItem() - 1);
        }
    }

    /* renamed from: androidx.viewpager.widget.PagerTabStrip$b */
    class ViewOnClickListenerC1250b implements View.OnClickListener {
        ViewOnClickListenerC1250b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f5750c;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f5730A = paint;
        this.f5731B = new Rect();
        this.f5732C = 255;
        this.f5733D = false;
        this.f5734E = false;
        int i6 = this.f5763r;
        this.f5740u = i6;
        paint.setColor(i6);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f5741v = (int) ((3.0f * f6) + 0.5f);
        this.f5742w = (int) ((6.0f * f6) + 0.5f);
        this.f5743x = (int) (64.0f * f6);
        this.f5745z = (int) ((16.0f * f6) + 0.5f);
        this.f5735F = (int) ((1.0f * f6) + 0.5f);
        this.f5744y = (int) ((f6 * 32.0f) + 0.5f);
        this.f5739J = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f5751f.setFocusable(true);
        this.f5751f.setOnClickListener(new ViewOnClickListenerC1249a());
        this.f5753h.setFocusable(true);
        this.f5753h.setOnClickListener(new ViewOnClickListenerC1250b());
        if (getBackground() == null) {
            this.f5733D = true;
        }
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    /* renamed from: c */
    void mo7146c(int i6, float f6, boolean z5) {
        Rect rect = this.f5731B;
        int height = getHeight();
        int left = this.f5752g.getLeft() - this.f5745z;
        int right = this.f5752g.getRight() + this.f5745z;
        int i7 = height - this.f5741v;
        rect.set(left, i7, right, height);
        super.mo7146c(i6, f6, z5);
        this.f5732C = (int) (Math.abs(f6 - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f5752g.getLeft() - this.f5745z, i7, this.f5752g.getRight() + this.f5745z, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.f5733D;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f5744y);
    }

    public int getTabIndicatorColor() {
        return this.f5740u;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f5752g.getLeft() - this.f5745z;
        int right = this.f5752g.getRight() + this.f5745z;
        int i6 = height - this.f5741v;
        this.f5730A.setColor((this.f5732C << 24) | (this.f5740u & 16777215));
        float f6 = height;
        canvas.drawRect(left, i6, right, f6, this.f5730A);
        if (this.f5733D) {
            this.f5730A.setColor((this.f5740u & 16777215) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.f5735F, getWidth() - getPaddingRight(), f6, this.f5730A);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewPager viewPager;
        int currentItem;
        int action = motionEvent.getAction();
        if (action != 0 && this.f5736G) {
            return false;
        }
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        if (action == 0) {
            this.f5737H = x5;
            this.f5738I = y5;
            this.f5736G = false;
        } else if (action == 1) {
            if (x5 < this.f5752g.getLeft() - this.f5745z) {
                viewPager = this.f5750c;
                currentItem = viewPager.getCurrentItem() - 1;
            } else if (x5 > this.f5752g.getRight() + this.f5745z) {
                viewPager = this.f5750c;
                currentItem = viewPager.getCurrentItem() + 1;
            }
            viewPager.setCurrentItem(currentItem);
        } else if (action == 2 && (Math.abs(x5 - this.f5737H) > this.f5739J || Math.abs(y5 - this.f5738I) > this.f5739J)) {
            this.f5736G = true;
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
        super.setBackgroundColor(i6);
        if (this.f5734E) {
            return;
        }
        this.f5733D = (i6 & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.f5734E) {
            return;
        }
        this.f5733D = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        if (this.f5734E) {
            return;
        }
        this.f5733D = i6 == 0;
    }

    public void setDrawFullUnderline(boolean z5) {
        this.f5733D = z5;
        this.f5734E = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i6, int i7, int i8, int i9) {
        int i10 = this.f5742w;
        if (i9 < i10) {
            i9 = i10;
        }
        super.setPadding(i6, i7, i8, i9);
    }

    public void setTabIndicatorColor(int i6) {
        this.f5740u = i6;
        this.f5730A.setColor(i6);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i6) {
        setTabIndicatorColor(C0502a.m2897b(getContext(), i6));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i6) {
        int i7 = this.f5743x;
        if (i6 < i7) {
            i6 = i7;
        }
        super.setTextSpacing(i6);
    }
}
