package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import androidx.core.util.C0622h;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: androidx.emoji2.text.n */
/* loaded from: classes.dex */
public final class C0861n extends SpannableStringBuilder {

    /* renamed from: c */
    private final Class<?> f3741c;

    /* renamed from: f */
    private final List<a> f3742f;

    /* renamed from: androidx.emoji2.text.n$a */
    private static class a implements TextWatcher, SpanWatcher {

        /* renamed from: c */
        final Object f3743c;

        /* renamed from: f */
        private final AtomicInteger f3744f = new AtomicInteger(0);

        a(Object obj) {
            this.f3743c = obj;
        }

        /* renamed from: b */
        private boolean m4524b(Object obj) {
            return obj instanceof AbstractC0856i;
        }

        /* renamed from: a */
        final void m4525a() {
            this.f3744f.incrementAndGet();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((TextWatcher) this.f3743c).afterTextChanged(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            ((TextWatcher) this.f3743c).beforeTextChanged(charSequence, i6, i7, i8);
        }

        /* renamed from: c */
        final void m4526c() {
            this.f3744f.decrementAndGet();
        }

        @Override // android.text.SpanWatcher
        public void onSpanAdded(Spannable spannable, Object obj, int i6, int i7) {
            if (this.f3744f.get() <= 0 || !m4524b(obj)) {
                ((SpanWatcher) this.f3743c).onSpanAdded(spannable, obj, i6, i7);
            }
        }

        @Override // android.text.SpanWatcher
        public void onSpanChanged(Spannable spannable, Object obj, int i6, int i7, int i8, int i9) {
            int i10;
            int i11;
            if (this.f3744f.get() <= 0 || !m4524b(obj)) {
                if (Build.VERSION.SDK_INT < 28) {
                    if (i6 > i7) {
                        i6 = 0;
                    }
                    if (i8 > i9) {
                        i10 = i6;
                        i11 = 0;
                        ((SpanWatcher) this.f3743c).onSpanChanged(spannable, obj, i10, i7, i11, i9);
                    }
                }
                i10 = i6;
                i11 = i8;
                ((SpanWatcher) this.f3743c).onSpanChanged(spannable, obj, i10, i7, i11, i9);
            }
        }

        @Override // android.text.SpanWatcher
        public void onSpanRemoved(Spannable spannable, Object obj, int i6, int i7) {
            if (this.f3744f.get() <= 0 || !m4524b(obj)) {
                ((SpanWatcher) this.f3743c).onSpanRemoved(spannable, obj, i6, i7);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            ((TextWatcher) this.f3743c).onTextChanged(charSequence, i6, i7, i8);
        }
    }

    C0861n(Class<?> cls, CharSequence charSequence) {
        super(charSequence);
        this.f3742f = new ArrayList();
        C0622h.m3362g(cls, "watcherClass cannot be null");
        this.f3741c = cls;
    }

    C0861n(Class<?> cls, CharSequence charSequence, int i6, int i7) {
        super(charSequence, i6, i7);
        this.f3742f = new ArrayList();
        C0622h.m3362g(cls, "watcherClass cannot be null");
        this.f3741c = cls;
    }

    /* renamed from: b */
    private void m4515b() {
        for (int i6 = 0; i6 < this.f3742f.size(); i6++) {
            this.f3742f.get(i6).m4525a();
        }
    }

    /* renamed from: c */
    public static C0861n m4516c(Class<?> cls, CharSequence charSequence) {
        return new C0861n(cls, charSequence);
    }

    /* renamed from: e */
    private void m4517e() {
        for (int i6 = 0; i6 < this.f3742f.size(); i6++) {
            this.f3742f.get(i6).onTextChanged(this, 0, length(), length());
        }
    }

    /* renamed from: f */
    private a m4518f(Object obj) {
        for (int i6 = 0; i6 < this.f3742f.size(); i6++) {
            a aVar = this.f3742f.get(i6);
            if (aVar.f3743c == obj) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: g */
    private boolean m4519g(Class<?> cls) {
        return this.f3741c == cls;
    }

    /* renamed from: h */
    private boolean m4520h(Object obj) {
        return obj != null && m4519g(obj.getClass());
    }

    /* renamed from: i */
    private void m4521i() {
        for (int i6 = 0; i6 < this.f3742f.size(); i6++) {
            this.f3742f.get(i6).m4526c();
        }
    }

    /* renamed from: a */
    public void m4522a() {
        m4515b();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(char c6) {
        super.append(c6);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(@SuppressLint({"UnknownNullness"}) CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(@SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i6, int i7) {
        super.append(charSequence, i6, i7);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder append(CharSequence charSequence, Object obj, int i6) {
        super.append(charSequence, obj, i6);
        return this;
    }

    /* renamed from: d */
    public void m4523d() {
        m4521i();
        m4517e();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder delete(int i6, int i7) {
        super.delete(i6, i7);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanEnd(Object obj) {
        a m4518f;
        if (m4520h(obj) && (m4518f = m4518f(obj)) != null) {
            obj = m4518f;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanFlags(Object obj) {
        a m4518f;
        if (m4520h(obj) && (m4518f = m4518f(obj)) != null) {
            obj = m4518f;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanStart(Object obj) {
        a m4518f;
        if (m4520h(obj) && (m4518f = m4518f(obj)) != null) {
            obj = m4518f;
        }
        return super.getSpanStart(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    @SuppressLint({"UnknownNullness"})
    public <T> T[] getSpans(int i6, int i7, Class<T> cls) {
        if (!m4519g(cls)) {
            return (T[]) super.getSpans(i6, i7, cls);
        }
        a[] aVarArr = (a[]) super.getSpans(i6, i7, a.class);
        T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, aVarArr.length));
        for (int i8 = 0; i8 < aVarArr.length; i8++) {
            tArr[i8] = aVarArr[i8].f3743c;
        }
        return tArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder insert(int i6, CharSequence charSequence) {
        super.insert(i6, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder insert(int i6, CharSequence charSequence, int i7, int i8) {
        super.insert(i6, charSequence, i7, i8);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int nextSpanTransition(int i6, int i7, Class cls) {
        if (cls == null || m4519g(cls)) {
            cls = a.class;
        }
        return super.nextSpanTransition(i6, i7, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void removeSpan(Object obj) {
        a aVar;
        if (m4520h(obj)) {
            aVar = m4518f(obj);
            if (aVar != null) {
                obj = aVar;
            }
        } else {
            aVar = null;
        }
        super.removeSpan(obj);
        if (aVar != null) {
            this.f3742f.remove(aVar);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder replace(int i6, int i7, CharSequence charSequence) {
        m4515b();
        super.replace(i6, i7, charSequence);
        m4521i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder replace(int i6, int i7, CharSequence charSequence, int i8, int i9) {
        m4515b();
        super.replace(i6, i7, charSequence, i8, i9);
        m4521i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(Object obj, int i6, int i7, int i8) {
        if (m4520h(obj)) {
            a aVar = new a(obj);
            this.f3742f.add(aVar);
            obj = aVar;
        }
        super.setSpan(obj, i6, i7, i8);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    @SuppressLint({"UnknownNullness"})
    public CharSequence subSequence(int i6, int i7) {
        return new C0861n(this.f3741c, this, i6, i7);
    }
}
