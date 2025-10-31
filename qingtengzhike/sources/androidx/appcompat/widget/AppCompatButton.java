package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.core.widget.C0828t;
import androidx.core.widget.InterfaceC0803b;
import androidx.core.widget.InterfaceC0816h0;
import p014c.C1358a;

/* loaded from: classes.dex */
public class AppCompatButton extends Button implements InterfaceC0803b, InterfaceC0816h0 {

    /* renamed from: c */
    private final C0273d f998c;

    /* renamed from: f */
    private final C0318o0 f999f;

    /* renamed from: g */
    private C0293i f1000g;

    public AppCompatButton(Context context) {
        this(context, null);
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1358a.buttonStyle);
    }

    public AppCompatButton(Context context, AttributeSet attributeSet, int i6) {
        super(C0300j2.m1290b(context), attributeSet, i6);
        C0292h2.m1272a(this, getContext());
        C0273d c0273d = new C0273d(this);
        this.f998c = c0273d;
        c0273d.m1175e(attributeSet, i6);
        C0318o0 c0318o0 = new C0318o0(this);
        this.f999f = c0318o0;
        c0318o0.m1376m(attributeSet, i6);
        c0318o0.m1366b();
        getEmojiTextViewHelper().m1280c(attributeSet, i6);
    }

    private C0293i getEmojiTextViewHelper() {
        if (this.f1000g == null) {
            this.f1000g = new C0293i(this);
        }
        return this.f1000g;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0273d c0273d = this.f998c;
        if (c0273d != null) {
            c0273d.m1172b();
        }
        C0318o0 c0318o0 = this.f999f;
        if (c0318o0 != null) {
            c0318o0.m1366b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (InterfaceC0803b.f3575a) {
            return super.getAutoSizeMaxTextSize();
        }
        C0318o0 c0318o0 = this.f999f;
        if (c0318o0 != null) {
            return c0318o0.m1368e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (InterfaceC0803b.f3575a) {
            return super.getAutoSizeMinTextSize();
        }
        C0318o0 c0318o0 = this.f999f;
        if (c0318o0 != null) {
            return c0318o0.m1369f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (InterfaceC0803b.f3575a) {
            return super.getAutoSizeStepGranularity();
        }
        C0318o0 c0318o0 = this.f999f;
        if (c0318o0 != null) {
            return c0318o0.m1370g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (InterfaceC0803b.f3575a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C0318o0 c0318o0 = this.f999f;
        return c0318o0 != null ? c0318o0.m1371h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (InterfaceC0803b.f3575a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C0318o0 c0318o0 = this.f999f;
        if (c0318o0 != null) {
            return c0318o0.m1372i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0828t.m4284q(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0273d c0273d = this.f998c;
        if (c0273d != null) {
            return c0273d.m1173c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0273d c0273d = this.f998c;
        if (c0273d != null) {
            return c0273d.m1174d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f999f.m1373j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f999f.m1374k();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        C0318o0 c0318o0 = this.f999f;
        if (c0318o0 != null) {
            c0318o0.m1378o(z5, i6, i7, i8, i9);
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        super.onTextChanged(charSequence, i6, i7, i8);
        C0318o0 c0318o0 = this.f999f;
        if (c0318o0 == null || InterfaceC0803b.f3575a || !c0318o0.m1375l()) {
            return;
        }
        this.f999f.m1367c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().m1281d(z5);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i6, int i7, int i8, int i9) {
        if (InterfaceC0803b.f3575a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
            return;
        }
        C0318o0 c0318o0 = this.f999f;
        if (c0318o0 != null) {
            c0318o0.m1383t(i6, i7, i8, i9);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i6) {
        if (InterfaceC0803b.f3575a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
            return;
        }
        C0318o0 c0318o0 = this.f999f;
        if (c0318o0 != null) {
            c0318o0.m1384u(iArr, i6);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i6) {
        if (InterfaceC0803b.f3575a) {
            super.setAutoSizeTextTypeWithDefaults(i6);
            return;
        }
        C0318o0 c0318o0 = this.f999f;
        if (c0318o0 != null) {
            c0318o0.m1385v(i6);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0273d c0273d = this.f998c;
        if (c0273d != null) {
            c0273d.m1176f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        C0273d c0273d = this.f998c;
        if (c0273d != null) {
            c0273d.m1177g(i6);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0828t.m4285r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().m1282e(z5);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m1278a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z5) {
        C0318o0 c0318o0 = this.f999f;
        if (c0318o0 != null) {
            c0318o0.m1382s(z5);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0273d c0273d = this.f998c;
        if (c0273d != null) {
            c0273d.m1179i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0273d c0273d = this.f998c;
        if (c0273d != null) {
            c0273d.m1180j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC0816h0
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f999f.m1386w(colorStateList);
        this.f999f.m1366b();
    }

    @Override // androidx.core.widget.InterfaceC0816h0
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f999f.m1387x(mode);
        this.f999f.m1366b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        C0318o0 c0318o0 = this.f999f;
        if (c0318o0 != null) {
            c0318o0.m1380q(context, i6);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i6, float f6) {
        if (InterfaceC0803b.f3575a) {
            super.setTextSize(i6, f6);
            return;
        }
        C0318o0 c0318o0 = this.f999f;
        if (c0318o0 != null) {
            c0318o0.m1365A(i6, f6);
        }
    }
}
