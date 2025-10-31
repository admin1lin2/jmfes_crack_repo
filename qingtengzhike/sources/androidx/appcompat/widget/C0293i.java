package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import p014c.C1367j;
import p015c0.C1373f;

/* renamed from: androidx.appcompat.widget.i */
/* loaded from: classes.dex */
class C0293i {

    /* renamed from: a */
    private final TextView f1442a;

    /* renamed from: b */
    private final C1373f f1443b;

    C0293i(TextView textView) {
        this.f1442a = textView;
        this.f1443b = new C1373f(textView, false);
    }

    /* renamed from: a */
    InputFilter[] m1278a(InputFilter[] inputFilterArr) {
        return this.f1443b.m7536a(inputFilterArr);
    }

    /* renamed from: b */
    public boolean m1279b() {
        return this.f1443b.m7537b();
    }

    /* renamed from: c */
    void m1280c(AttributeSet attributeSet, int i6) {
        TypedArray obtainStyledAttributes = this.f1442a.getContext().obtainStyledAttributes(attributeSet, C1367j.AppCompatTextView, i6, 0);
        try {
            int i7 = C1367j.AppCompatTextView_emojiCompatEnabled;
            boolean z5 = obtainStyledAttributes.hasValue(i7) ? obtainStyledAttributes.getBoolean(i7, true) : true;
            obtainStyledAttributes.recycle();
            m1282e(z5);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: d */
    void m1281d(boolean z5) {
        this.f1443b.m7538c(z5);
    }

    /* renamed from: e */
    void m1282e(boolean z5) {
        this.f1443b.m7539d(z5);
    }

    /* renamed from: f */
    public TransformationMethod m1283f(TransformationMethod transformationMethod) {
        return this.f1443b.m7540e(transformationMethod);
    }
}
