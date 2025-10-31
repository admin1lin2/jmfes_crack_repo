package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import p014c.C1367j;
import p015c0.C1368a;

/* renamed from: androidx.appcompat.widget.h */
/* loaded from: classes.dex */
class C0289h {

    /* renamed from: a */
    private final EditText f1424a;

    /* renamed from: b */
    private final C1368a f1425b;

    C0289h(EditText editText) {
        this.f1424a = editText;
        this.f1425b = new C1368a(editText, false);
    }

    /* renamed from: a */
    KeyListener m1261a(KeyListener keyListener) {
        return m1262b(keyListener) ? this.f1425b.m7523a(keyListener) : keyListener;
    }

    /* renamed from: b */
    boolean m1262b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    /* renamed from: c */
    void m1263c(AttributeSet attributeSet, int i6) {
        TypedArray obtainStyledAttributes = this.f1424a.getContext().obtainStyledAttributes(attributeSet, C1367j.AppCompatTextView, i6, 0);
        try {
            int i7 = C1367j.AppCompatTextView_emojiCompatEnabled;
            boolean z5 = obtainStyledAttributes.hasValue(i7) ? obtainStyledAttributes.getBoolean(i7, true) : true;
            obtainStyledAttributes.recycle();
            m1265e(z5);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: d */
    InputConnection m1264d(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f1425b.m7524b(inputConnection, editorInfo);
    }

    /* renamed from: e */
    void m1265e(boolean z5) {
        this.f1425b.m7525c(z5);
    }
}
