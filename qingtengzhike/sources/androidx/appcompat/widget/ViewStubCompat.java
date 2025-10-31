package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import p014c.C1367j;

/* loaded from: classes.dex */
public final class ViewStubCompat extends View {

    /* renamed from: c */
    private int f1340c;

    /* renamed from: f */
    private int f1341f;

    /* renamed from: g */
    private WeakReference<View> f1342g;

    /* renamed from: h */
    private LayoutInflater f1343h;

    /* renamed from: androidx.appcompat.widget.ViewStubCompat$a */
    public interface InterfaceC0260a {
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1340c = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1367j.ViewStubCompat, i6, 0);
        this.f1341f = obtainStyledAttributes.getResourceId(C1367j.ViewStubCompat_android_inflatedId, -1);
        this.f1340c = obtainStyledAttributes.getResourceId(C1367j.ViewStubCompat_android_layout, 0);
        setId(obtainStyledAttributes.getResourceId(C1367j.ViewStubCompat_android_id, -1));
        obtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    /* renamed from: a */
    public View m1120a() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        }
        if (this.f1340c == 0) {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        LayoutInflater layoutInflater = this.f1343h;
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(getContext());
        }
        View inflate = layoutInflater.inflate(this.f1340c, viewGroup, false);
        int i6 = this.f1341f;
        if (i6 != -1) {
            inflate.setId(i6);
        }
        int indexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(inflate, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(inflate, indexOfChild);
        }
        this.f1342g = new WeakReference<>(inflate);
        return inflate;
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.f1341f;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f1343h;
    }

    public int getLayoutResource() {
        return this.f1340c;
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i6) {
        this.f1341f = i6;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f1343h = layoutInflater;
    }

    public void setLayoutResource(int i6) {
        this.f1340c = i6;
    }

    public void setOnInflateListener(InterfaceC0260a interfaceC0260a) {
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        WeakReference<View> weakReference = this.f1342g;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view == null) {
                throw new IllegalStateException("setVisibility called on un-referenced view");
            }
            view.setVisibility(i6);
            return;
        }
        super.setVisibility(i6);
        if (i6 == 0 || i6 == 4) {
            m1120a();
        }
    }
}
