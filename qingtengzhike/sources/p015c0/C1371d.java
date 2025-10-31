package p015c0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.C0852e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* renamed from: c0.d */
/* loaded from: classes.dex */
final class C1371d implements InputFilter {

    /* renamed from: a */
    private final TextView f6091a;

    /* renamed from: b */
    private C0852e.e f6092b;

    /* renamed from: c0.d$a */
    private static class a extends C0852e.e {

        /* renamed from: a */
        private final Reference<TextView> f6093a;

        /* renamed from: b */
        private final Reference<C1371d> f6094b;

        a(TextView textView, C1371d c1371d) {
            this.f6093a = new WeakReference(textView);
            this.f6094b = new WeakReference(c1371d);
        }

        /* renamed from: c */
        private boolean m7534c(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.emoji2.text.C0852e.e
        /* renamed from: b */
        public void mo1077b() {
            CharSequence text;
            CharSequence m4442o;
            super.mo1077b();
            TextView textView = this.f6093a.get();
            if (m7534c(textView, this.f6094b.get()) && textView.isAttachedToWindow() && text != (m4442o = C0852e.m4429b().m4442o((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(m4442o);
                int selectionEnd = Selection.getSelectionEnd(m4442o);
                textView.setText(m4442o);
                if (m4442o instanceof Spannable) {
                    C1371d.m7533b((Spannable) m4442o, selectionStart, selectionEnd);
                }
            }
        }
    }

    C1371d(TextView textView) {
        this.f6091a = textView;
    }

    /* renamed from: a */
    private C0852e.e m7532a() {
        if (this.f6092b == null) {
            this.f6092b = new a(this.f6091a, this);
        }
        return this.f6092b;
    }

    /* renamed from: b */
    static void m7533b(Spannable spannable, int i6, int i7) {
        if (i6 >= 0 && i7 >= 0) {
            Selection.setSelection(spannable, i6, i7);
        } else if (i6 >= 0) {
            Selection.setSelection(spannable, i6);
        } else if (i7 >= 0) {
            Selection.setSelection(spannable, i7);
        }
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i6, int i7, Spanned spanned, int i8, int i9) {
        if (this.f6091a.isInEditMode()) {
            return charSequence;
        }
        int m4437d = C0852e.m4429b().m4437d();
        if (m4437d != 0) {
            boolean z5 = true;
            if (m4437d == 1) {
                if (i9 == 0 && i8 == 0 && spanned.length() == 0 && charSequence == this.f6091a.getText()) {
                    z5 = false;
                }
                if (!z5 || charSequence == null) {
                    return charSequence;
                }
                if (i6 != 0 || i7 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i6, i7);
                }
                return C0852e.m4429b().m4443p(charSequence, 0, charSequence.length());
            }
            if (m4437d != 3) {
                return charSequence;
            }
        }
        C0852e.m4429b().m4446s(m7532a());
        return charSequence;
    }
}
