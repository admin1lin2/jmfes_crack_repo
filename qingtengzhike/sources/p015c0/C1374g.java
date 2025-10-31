package p015c0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.C0852e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* renamed from: c0.g */
/* loaded from: classes.dex */
final class C1374g implements TextWatcher {

    /* renamed from: c */
    private final EditText f6102c;

    /* renamed from: f */
    private final boolean f6103f;

    /* renamed from: g */
    private C0852e.e f6104g;

    /* renamed from: h */
    private int f6105h = Integer.MAX_VALUE;

    /* renamed from: i */
    private int f6106i = 0;

    /* renamed from: j */
    private boolean f6107j = true;

    /* renamed from: c0.g$a */
    private static class a extends C0852e.e {

        /* renamed from: a */
        private final Reference<EditText> f6108a;

        a(EditText editText) {
            this.f6108a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.C0852e.e
        /* renamed from: b */
        public void mo1077b() {
            super.mo1077b();
            C1374g.m7556b(this.f6108a.get(), 1);
        }
    }

    C1374g(EditText editText, boolean z5) {
        this.f6102c = editText;
        this.f6103f = z5;
    }

    /* renamed from: a */
    private C0852e.e m7555a() {
        if (this.f6104g == null) {
            this.f6104g = new a(this.f6102c);
        }
        return this.f6104g;
    }

    /* renamed from: b */
    static void m7556b(EditText editText, int i6) {
        if (i6 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C0852e.m4429b().m4442o(editableText);
            C1371d.m7533b(editableText, selectionStart, selectionEnd);
        }
    }

    /* renamed from: d */
    private boolean m7557d() {
        return (this.f6107j && (this.f6103f || C0852e.m4433h())) ? false : true;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
    }

    /* renamed from: c */
    public void m7558c(boolean z5) {
        if (this.f6107j != z5) {
            if (this.f6104g != null) {
                C0852e.m4429b().m4447t(this.f6104g);
            }
            this.f6107j = z5;
            if (z5) {
                m7556b(this.f6102c, C0852e.m4429b().m4437d());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        if (this.f6102c.isInEditMode() || m7557d() || i7 > i8 || !(charSequence instanceof Spannable)) {
            return;
        }
        int m4437d = C0852e.m4429b().m4437d();
        if (m4437d != 0) {
            if (m4437d == 1) {
                C0852e.m4429b().m4445r((Spannable) charSequence, i6, i6 + i8, this.f6105h, this.f6106i);
                return;
            } else if (m4437d != 3) {
                return;
            }
        }
        C0852e.m4429b().m4446s(m7555a());
    }
}
