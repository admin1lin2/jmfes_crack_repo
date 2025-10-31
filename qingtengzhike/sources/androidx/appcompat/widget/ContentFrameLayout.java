package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.core.view.C0664b1;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: c */
    private TypedValue f1071c;

    /* renamed from: f */
    private TypedValue f1072f;

    /* renamed from: g */
    private TypedValue f1073g;

    /* renamed from: h */
    private TypedValue f1074h;

    /* renamed from: i */
    private TypedValue f1075i;

    /* renamed from: j */
    private TypedValue f1076j;

    /* renamed from: k */
    private final Rect f1077k;

    /* renamed from: l */
    private InterfaceC0215a f1078l;

    /* renamed from: androidx.appcompat.widget.ContentFrameLayout$a */
    public interface InterfaceC0215a {
        /* renamed from: a */
        void mo418a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1077k = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f1075i == null) {
            this.f1075i = new TypedValue();
        }
        return this.f1075i;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f1076j == null) {
            this.f1076j = new TypedValue();
        }
        return this.f1076j;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f1073g == null) {
            this.f1073g = new TypedValue();
        }
        return this.f1073g;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f1074h == null) {
            this.f1074h = new TypedValue();
        }
        return this.f1074h;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f1071c == null) {
            this.f1071c = new TypedValue();
        }
        return this.f1071c;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f1072f == null) {
            this.f1072f = new TypedValue();
        }
        return this.f1072f;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC0215a interfaceC0215a = this.f1078l;
        if (interfaceC0215a != null) {
            interfaceC0215a.mo418a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC0215a interfaceC0215a = this.f1078l;
        if (interfaceC0215a != null) {
            interfaceC0215a.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ae  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(InterfaceC0215a interfaceC0215a) {
        this.f1078l = interfaceC0215a;
    }

    public void setDecorPadding(int i6, int i7, int i8, int i9) {
        this.f1077k.set(i6, i7, i8, i9);
        if (C0664b1.m3595Y(this)) {
            requestLayout();
        }
    }
}
