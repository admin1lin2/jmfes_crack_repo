package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.C0451e;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import java.util.Arrays;

/* loaded from: classes.dex */
public class CircularFlow extends VirtualLayout {

    /* renamed from: A */
    private static float f2042A;

    /* renamed from: z */
    private static int f2043z;

    /* renamed from: p */
    ConstraintLayout f2044p;

    /* renamed from: q */
    int f2045q;

    /* renamed from: r */
    private float[] f2046r;

    /* renamed from: s */
    private int[] f2047s;

    /* renamed from: t */
    private int f2048t;

    /* renamed from: u */
    private int f2049u;

    /* renamed from: v */
    private String f2050v;

    /* renamed from: w */
    private String f2051w;

    /* renamed from: x */
    private Float f2052x;

    /* renamed from: y */
    private Integer f2053y;

    public CircularFlow(Context context) {
        super(context);
    }

    public CircularFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CircularFlow(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
    }

    /* renamed from: A */
    private void m2019A() {
        this.f2044p = (ConstraintLayout) getParent();
        for (int i6 = 0; i6 < this.f2672f; i6++) {
            View m2580o = this.f2044p.m2580o(this.f2671c[i6]);
            if (m2580o != null) {
                int i7 = f2043z;
                float f6 = f2042A;
                int[] iArr = this.f2047s;
                if (iArr == null || i6 >= iArr.length) {
                    Integer num = this.f2053y;
                    if (num == null || num.intValue() == -1) {
                        Log.e("CircularFlow", "Added radius to view with id: " + this.f2679m.get(Integer.valueOf(m2580o.getId())));
                    } else {
                        this.f2048t++;
                        if (this.f2047s == null) {
                            this.f2047s = new int[1];
                        }
                        int[] radius = getRadius();
                        this.f2047s = radius;
                        radius[this.f2048t - 1] = i7;
                    }
                } else {
                    i7 = iArr[i6];
                }
                float[] fArr = this.f2046r;
                if (fArr == null || i6 >= fArr.length) {
                    Float f7 = this.f2052x;
                    if (f7 == null || f7.floatValue() == -1.0f) {
                        Log.e("CircularFlow", "Added angle to view with id: " + this.f2679m.get(Integer.valueOf(m2580o.getId())));
                    } else {
                        this.f2049u++;
                        if (this.f2046r == null) {
                            this.f2046r = new float[1];
                        }
                        float[] angles = getAngles();
                        this.f2046r = angles;
                        angles[this.f2049u - 1] = f6;
                    }
                } else {
                    f6 = fArr[i6];
                }
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) m2580o.getLayoutParams();
                layoutParams.f2764r = f6;
                layoutParams.f2760p = this.f2045q;
                layoutParams.f2762q = i7;
                m2580o.setLayoutParams(layoutParams);
            }
        }
        m2562h();
    }

    private void setAngles(String str) {
        if (str == null) {
            return;
        }
        int i6 = 0;
        this.f2049u = 0;
        while (true) {
            int indexOf = str.indexOf(44, i6);
            if (indexOf == -1) {
                m2020y(str.substring(i6).trim());
                return;
            } else {
                m2020y(str.substring(i6, indexOf).trim());
                i6 = indexOf + 1;
            }
        }
    }

    private void setRadius(String str) {
        if (str == null) {
            return;
        }
        int i6 = 0;
        this.f2048t = 0;
        while (true) {
            int indexOf = str.indexOf(44, i6);
            if (indexOf == -1) {
                m2021z(str.substring(i6).trim());
                return;
            } else {
                m2021z(str.substring(i6, indexOf).trim());
                i6 = indexOf + 1;
            }
        }
    }

    /* renamed from: y */
    private void m2020y(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.f2673g == null || (fArr = this.f2046r) == null) {
            return;
        }
        if (this.f2049u + 1 > fArr.length) {
            this.f2046r = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.f2046r[this.f2049u] = Integer.parseInt(str);
        this.f2049u++;
    }

    /* renamed from: z */
    private void m2021z(String str) {
        int[] iArr;
        if (str == null || str.length() == 0 || this.f2673g == null || (iArr = this.f2047s) == null) {
            return;
        }
        if (this.f2048t + 1 > iArr.length) {
            this.f2047s = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.f2047s[this.f2048t] = (int) (Integer.parseInt(str) * this.f2673g.getResources().getDisplayMetrics().density);
        this.f2048t++;
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.f2046r, this.f2049u);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.f2047s, this.f2048t);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    protected void mo2022o(AttributeSet attributeSet) {
        super.mo2022o(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0451e.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.ConstraintLayout_Layout_circularflow_viewCenter) {
                    this.f2045q = obtainStyledAttributes.getResourceId(index, 0);
                } else if (index == C0451e.ConstraintLayout_Layout_circularflow_angles) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f2050v = string;
                    setAngles(string);
                } else if (index == C0451e.ConstraintLayout_Layout_circularflow_radiusInDP) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f2051w = string2;
                    setRadius(string2);
                } else if (index == C0451e.ConstraintLayout_Layout_circularflow_defaultAngle) {
                    Float valueOf = Float.valueOf(obtainStyledAttributes.getFloat(index, f2042A));
                    this.f2052x = valueOf;
                    setDefaultAngle(valueOf.floatValue());
                } else if (index == C0451e.ConstraintLayout_Layout_circularflow_defaultRadius) {
                    Integer valueOf2 = Integer.valueOf(obtainStyledAttributes.getDimensionPixelSize(index, f2043z));
                    this.f2053y = valueOf2;
                    setDefaultRadius(valueOf2.intValue());
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f2050v;
        if (str != null) {
            this.f2046r = new float[1];
            setAngles(str);
        }
        String str2 = this.f2051w;
        if (str2 != null) {
            this.f2047s = new int[1];
            setRadius(str2);
        }
        Float f6 = this.f2052x;
        if (f6 != null) {
            setDefaultAngle(f6.floatValue());
        }
        Integer num = this.f2053y;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        m2019A();
    }

    public void setDefaultAngle(float f6) {
        f2042A = f6;
    }

    public void setDefaultRadius(int i6) {
        f2043z = i6;
    }
}
