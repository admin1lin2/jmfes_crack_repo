package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.core.graphics.C0562g;
import androidx.core.text.C0611o;
import androidx.core.widget.C0828t;
import androidx.core.widget.InterfaceC0803b;
import androidx.core.widget.InterfaceC0816h0;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p022d.C2348a;

/* loaded from: classes.dex */
public class AppCompatTextView extends TextView implements InterfaceC0816h0, InterfaceC0803b {

    /* renamed from: c */
    private final C0273d f1059c;

    /* renamed from: f */
    private final C0318o0 f1060f;

    /* renamed from: g */
    private final C0314n0 f1061g;

    /* renamed from: h */
    private C0293i f1062h;

    /* renamed from: i */
    private boolean f1063i;

    /* renamed from: j */
    private Future<C0611o> f1064j;

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet, int i6) {
        super(C0300j2.m1290b(context), attributeSet, i6);
        this.f1063i = false;
        C0292h2.m1272a(this, getContext());
        C0273d c0273d = new C0273d(this);
        this.f1059c = c0273d;
        c0273d.m1175e(attributeSet, i6);
        C0318o0 c0318o0 = new C0318o0(this);
        this.f1060f = c0318o0;
        c0318o0.m1376m(attributeSet, i6);
        c0318o0.m1366b();
        this.f1061g = new C0314n0(this);
        getEmojiTextViewHelper().m1280c(attributeSet, i6);
    }

    /* renamed from: e */
    private void m931e() {
        Future<C0611o> future = this.f1064j;
        if (future != null) {
            try {
                this.f1064j = null;
                C0828t.m4281n(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    private C0293i getEmojiTextViewHelper() {
        if (this.f1062h == null) {
            this.f1062h = new C0293i(this);
        }
        return this.f1062h;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0273d c0273d = this.f1059c;
        if (c0273d != null) {
            c0273d.m1172b();
        }
        C0318o0 c0318o0 = this.f1060f;
        if (c0318o0 != null) {
            c0318o0.m1366b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (InterfaceC0803b.f3575a) {
            return super.getAutoSizeMaxTextSize();
        }
        C0318o0 c0318o0 = this.f1060f;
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
        C0318o0 c0318o0 = this.f1060f;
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
        C0318o0 c0318o0 = this.f1060f;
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
        C0318o0 c0318o0 = this.f1060f;
        return c0318o0 != null ? c0318o0.m1371h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (InterfaceC0803b.f3575a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C0318o0 c0318o0 = this.f1060f;
        if (c0318o0 != null) {
            return c0318o0.m1372i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0828t.m4284q(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return C0828t.m4269b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return C0828t.m4270c(this);
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0273d c0273d = this.f1059c;
        if (c0273d != null) {
            return c0273d.m1173c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0273d c0273d = this.f1059c;
        if (c0273d != null) {
            return c0273d.m1174d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1060f.m1373j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1060f.m1374k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m931e();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0314n0 c0314n0;
        return (Build.VERSION.SDK_INT >= 28 || (c0314n0 = this.f1061g) == null) ? super.getTextClassifier() : c0314n0.m1354a();
    }

    public C0611o.a getTextMetricsParamsCompat() {
        return C0828t.m4274g(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f1060f.m1381r(this, onCreateInputConnection, editorInfo);
        return C0297j.m1286a(onCreateInputConnection, editorInfo, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        C0318o0 c0318o0 = this.f1060f;
        if (c0318o0 != null) {
            c0318o0.m1378o(z5, i6, i7, i8, i9);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i6, int i7) {
        m931e();
        super.onMeasure(i6, i7);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        super.onTextChanged(charSequence, i6, i7, i8);
        C0318o0 c0318o0 = this.f1060f;
        if (c0318o0 == null || InterfaceC0803b.f3575a || !c0318o0.m1375l()) {
            return;
        }
        this.f1060f.m1367c();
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
        C0318o0 c0318o0 = this.f1060f;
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
        C0318o0 c0318o0 = this.f1060f;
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
        C0318o0 c0318o0 = this.f1060f;
        if (c0318o0 != null) {
            c0318o0.m1385v(i6);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0273d c0273d = this.f1059c;
        if (c0273d != null) {
            c0273d.m1176f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        C0273d c0273d = this.f1059c;
        if (c0273d != null) {
            c0273d.m1177g(i6);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0318o0 c0318o0 = this.f1060f;
        if (c0318o0 != null) {
            c0318o0.m1379p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0318o0 c0318o0 = this.f1060f;
        if (c0318o0 != null) {
            c0318o0.m1379p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i6 != 0 ? C2348a.m12578b(context, i6) : null, i7 != 0 ? C2348a.m12578b(context, i7) : null, i8 != 0 ? C2348a.m12578b(context, i8) : null, i9 != 0 ? C2348a.m12578b(context, i9) : null);
        C0318o0 c0318o0 = this.f1060f;
        if (c0318o0 != null) {
            c0318o0.m1379p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0318o0 c0318o0 = this.f1060f;
        if (c0318o0 != null) {
            c0318o0.m1379p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i6 != 0 ? C2348a.m12578b(context, i6) : null, i7 != 0 ? C2348a.m12578b(context, i7) : null, i8 != 0 ? C2348a.m12578b(context, i8) : null, i9 != 0 ? C2348a.m12578b(context, i9) : null);
        C0318o0 c0318o0 = this.f1060f;
        if (c0318o0 != null) {
            c0318o0.m1379p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0318o0 c0318o0 = this.f1060f;
        if (c0318o0 != null) {
            c0318o0.m1379p();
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

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i6) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i6);
        } else {
            C0828t.m4278k(this, i6);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i6) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i6);
        } else {
            C0828t.m4279l(this, i6);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i6) {
        C0828t.m4280m(this, i6);
    }

    public void setPrecomputedText(C0611o c0611o) {
        C0828t.m4281n(this, c0611o);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0273d c0273d = this.f1059c;
        if (c0273d != null) {
            c0273d.m1179i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0273d c0273d = this.f1059c;
        if (c0273d != null) {
            c0273d.m1180j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC0816h0
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f1060f.m1386w(colorStateList);
        this.f1060f.m1366b();
    }

    @Override // androidx.core.widget.InterfaceC0816h0
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f1060f.m1387x(mode);
        this.f1060f.m1366b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        C0318o0 c0318o0 = this.f1060f;
        if (c0318o0 != null) {
            c0318o0.m1380q(context, i6);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0314n0 c0314n0;
        if (Build.VERSION.SDK_INT >= 28 || (c0314n0 = this.f1061g) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0314n0.m1355b(textClassifier);
        }
    }

    public void setTextFuture(Future<C0611o> future) {
        this.f1064j = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C0611o.a aVar) {
        C0828t.m4283p(this, aVar);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i6, float f6) {
        if (InterfaceC0803b.f3575a) {
            super.setTextSize(i6, f6);
            return;
        }
        C0318o0 c0318o0 = this.f1060f;
        if (c0318o0 != null) {
            c0318o0.m1365A(i6, f6);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i6) {
        if (this.f1063i) {
            return;
        }
        Typeface m3187a = (typeface == null || i6 <= 0) ? null : C0562g.m3187a(getContext(), typeface, i6);
        this.f1063i = true;
        if (m3187a != null) {
            typeface = m3187a;
        }
        try {
            super.setTypeface(typeface, i6);
        } finally {
            this.f1063i = false;
        }
    }
}
