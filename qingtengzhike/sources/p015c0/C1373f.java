package p015c0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.core.util.C0622h;
import androidx.emoji2.text.C0852e;

/* renamed from: c0.f */
/* loaded from: classes.dex */
public final class C1373f {

    /* renamed from: a */
    private final b f6097a;

    /* renamed from: c0.f$a */
    private static class a extends b {

        /* renamed from: a */
        private final TextView f6098a;

        /* renamed from: b */
        private final C1371d f6099b;

        /* renamed from: c */
        private boolean f6100c = true;

        a(TextView textView) {
            this.f6098a = textView;
            this.f6099b = new C1371d(textView);
        }

        /* renamed from: f */
        private InputFilter[] m7541f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f6099b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f6099b;
            return inputFilterArr2;
        }

        /* renamed from: g */
        private SparseArray<InputFilter> m7542g(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i6 = 0; i6 < inputFilterArr.length; i6++) {
                InputFilter inputFilter = inputFilterArr[i6];
                if (inputFilter instanceof C1371d) {
                    sparseArray.put(i6, inputFilter);
                }
            }
            return sparseArray;
        }

        /* renamed from: h */
        private InputFilter[] m7543h(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> m7542g = m7542g(inputFilterArr);
            if (m7542g.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - m7542g.size()];
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                if (m7542g.indexOfKey(i7) < 0) {
                    inputFilterArr2[i6] = inputFilterArr[i7];
                    i6++;
                }
            }
            return inputFilterArr2;
        }

        /* renamed from: j */
        private TransformationMethod m7544j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof C1375h ? ((C1375h) transformationMethod).m7559a() : transformationMethod;
        }

        /* renamed from: k */
        private void m7545k() {
            this.f6098a.setFilters(mo7547a(this.f6098a.getFilters()));
        }

        /* renamed from: m */
        private TransformationMethod m7546m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof C1375h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new C1375h(transformationMethod);
        }

        @Override // p015c0.C1373f.b
        /* renamed from: a */
        InputFilter[] mo7547a(InputFilter[] inputFilterArr) {
            return !this.f6100c ? m7543h(inputFilterArr) : m7541f(inputFilterArr);
        }

        @Override // p015c0.C1373f.b
        /* renamed from: b */
        public boolean mo7548b() {
            return this.f6100c;
        }

        @Override // p015c0.C1373f.b
        /* renamed from: c */
        void mo7549c(boolean z5) {
            if (z5) {
                m7553l();
            }
        }

        @Override // p015c0.C1373f.b
        /* renamed from: d */
        void mo7550d(boolean z5) {
            this.f6100c = z5;
            m7553l();
            m7545k();
        }

        @Override // p015c0.C1373f.b
        /* renamed from: e */
        TransformationMethod mo7551e(TransformationMethod transformationMethod) {
            return this.f6100c ? m7546m(transformationMethod) : m7544j(transformationMethod);
        }

        /* renamed from: i */
        void m7552i(boolean z5) {
            this.f6100c = z5;
        }

        /* renamed from: l */
        void m7553l() {
            this.f6098a.setTransformationMethod(mo7551e(this.f6098a.getTransformationMethod()));
        }
    }

    /* renamed from: c0.f$b */
    static class b {
        b() {
        }

        /* renamed from: a */
        InputFilter[] mo7547a(InputFilter[] inputFilterArr) {
            throw null;
        }

        /* renamed from: b */
        public boolean mo7548b() {
            throw null;
        }

        /* renamed from: c */
        void mo7549c(boolean z5) {
            throw null;
        }

        /* renamed from: d */
        void mo7550d(boolean z5) {
            throw null;
        }

        /* renamed from: e */
        TransformationMethod mo7551e(TransformationMethod transformationMethod) {
            throw null;
        }
    }

    /* renamed from: c0.f$c */
    private static class c extends b {

        /* renamed from: a */
        private final a f6101a;

        c(TextView textView) {
            this.f6101a = new a(textView);
        }

        /* renamed from: f */
        private boolean m7554f() {
            return !C0852e.m4433h();
        }

        @Override // p015c0.C1373f.b
        /* renamed from: a */
        InputFilter[] mo7547a(InputFilter[] inputFilterArr) {
            return m7554f() ? inputFilterArr : this.f6101a.mo7547a(inputFilterArr);
        }

        @Override // p015c0.C1373f.b
        /* renamed from: b */
        public boolean mo7548b() {
            return this.f6101a.mo7548b();
        }

        @Override // p015c0.C1373f.b
        /* renamed from: c */
        void mo7549c(boolean z5) {
            if (m7554f()) {
                return;
            }
            this.f6101a.mo7549c(z5);
        }

        @Override // p015c0.C1373f.b
        /* renamed from: d */
        void mo7550d(boolean z5) {
            if (m7554f()) {
                this.f6101a.m7552i(z5);
            } else {
                this.f6101a.mo7550d(z5);
            }
        }

        @Override // p015c0.C1373f.b
        /* renamed from: e */
        TransformationMethod mo7551e(TransformationMethod transformationMethod) {
            return m7554f() ? transformationMethod : this.f6101a.mo7551e(transformationMethod);
        }
    }

    public C1373f(TextView textView, boolean z5) {
        C0622h.m3362g(textView, "textView cannot be null");
        this.f6097a = !z5 ? new c(textView) : new a(textView);
    }

    /* renamed from: a */
    public InputFilter[] m7536a(InputFilter[] inputFilterArr) {
        return this.f6097a.mo7547a(inputFilterArr);
    }

    /* renamed from: b */
    public boolean m7537b() {
        return this.f6097a.mo7548b();
    }

    /* renamed from: c */
    public void m7538c(boolean z5) {
        this.f6097a.mo7549c(z5);
    }

    /* renamed from: d */
    public void m7539d(boolean z5) {
        this.f6097a.mo7550d(z5);
    }

    /* renamed from: e */
    public TransformationMethod m7540e(TransformationMethod transformationMethod) {
        return this.f6097a.mo7551e(transformationMethod);
    }
}
