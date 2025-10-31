package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.C0451e;

/* loaded from: classes.dex */
public class MockView extends View {

    /* renamed from: c */
    private Paint f2583c;

    /* renamed from: f */
    private Paint f2584f;

    /* renamed from: g */
    private Paint f2585g;

    /* renamed from: h */
    private boolean f2586h;

    /* renamed from: i */
    private boolean f2587i;

    /* renamed from: j */
    protected String f2588j;

    /* renamed from: k */
    private Rect f2589k;

    /* renamed from: l */
    private int f2590l;

    /* renamed from: m */
    private int f2591m;

    /* renamed from: n */
    private int f2592n;

    /* renamed from: o */
    private int f2593o;

    public MockView(Context context) {
        super(context);
        this.f2583c = new Paint();
        this.f2584f = new Paint();
        this.f2585g = new Paint();
        this.f2586h = true;
        this.f2587i = true;
        this.f2588j = null;
        this.f2589k = new Rect();
        this.f2590l = Color.argb(255, 0, 0, 0);
        this.f2591m = Color.argb(255, 200, 200, 200);
        this.f2592n = Color.argb(255, 50, 50, 50);
        this.f2593o = 4;
        m2527a(context, null);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2583c = new Paint();
        this.f2584f = new Paint();
        this.f2585g = new Paint();
        this.f2586h = true;
        this.f2587i = true;
        this.f2588j = null;
        this.f2589k = new Rect();
        this.f2590l = Color.argb(255, 0, 0, 0);
        this.f2591m = Color.argb(255, 200, 200, 200);
        this.f2592n = Color.argb(255, 50, 50, 50);
        this.f2593o = 4;
        m2527a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2583c = new Paint();
        this.f2584f = new Paint();
        this.f2585g = new Paint();
        this.f2586h = true;
        this.f2587i = true;
        this.f2588j = null;
        this.f2589k = new Rect();
        this.f2590l = Color.argb(255, 0, 0, 0);
        this.f2591m = Color.argb(255, 200, 200, 200);
        this.f2592n = Color.argb(255, 50, 50, 50);
        this.f2593o = 4;
        m2527a(context, attributeSet);
    }

    /* renamed from: a */
    private void m2527a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0451e.MockView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.MockView_mock_label) {
                    this.f2588j = obtainStyledAttributes.getString(index);
                } else if (index == C0451e.MockView_mock_showDiagonals) {
                    this.f2586h = obtainStyledAttributes.getBoolean(index, this.f2586h);
                } else if (index == C0451e.MockView_mock_diagonalsColor) {
                    this.f2590l = obtainStyledAttributes.getColor(index, this.f2590l);
                } else if (index == C0451e.MockView_mock_labelBackgroundColor) {
                    this.f2592n = obtainStyledAttributes.getColor(index, this.f2592n);
                } else if (index == C0451e.MockView_mock_labelColor) {
                    this.f2591m = obtainStyledAttributes.getColor(index, this.f2591m);
                } else if (index == C0451e.MockView_mock_showLabel) {
                    this.f2587i = obtainStyledAttributes.getBoolean(index, this.f2587i);
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.f2588j == null) {
            try {
                this.f2588j = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.f2583c.setColor(this.f2590l);
        this.f2583c.setAntiAlias(true);
        this.f2584f.setColor(this.f2591m);
        this.f2584f.setAntiAlias(true);
        this.f2585g.setColor(this.f2592n);
        this.f2593o = Math.round(this.f2593o * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f2586h) {
            width--;
            height--;
            float f6 = width;
            float f7 = height;
            canvas.drawLine(0.0f, 0.0f, f6, f7, this.f2583c);
            canvas.drawLine(0.0f, f7, f6, 0.0f, this.f2583c);
            canvas.drawLine(0.0f, 0.0f, f6, 0.0f, this.f2583c);
            canvas.drawLine(f6, 0.0f, f6, f7, this.f2583c);
            canvas.drawLine(f6, f7, 0.0f, f7, this.f2583c);
            canvas.drawLine(0.0f, f7, 0.0f, 0.0f, this.f2583c);
        }
        String str = this.f2588j;
        if (str == null || !this.f2587i) {
            return;
        }
        this.f2584f.getTextBounds(str, 0, str.length(), this.f2589k);
        float width2 = (width - this.f2589k.width()) / 2.0f;
        float height2 = ((height - this.f2589k.height()) / 2.0f) + this.f2589k.height();
        this.f2589k.offset((int) width2, (int) height2);
        Rect rect = this.f2589k;
        int i6 = rect.left;
        int i7 = this.f2593o;
        rect.set(i6 - i7, rect.top - i7, rect.right + i7, rect.bottom + i7);
        canvas.drawRect(this.f2589k, this.f2585g);
        canvas.drawText(this.f2588j, width2, height2, this.f2584f);
    }
}
