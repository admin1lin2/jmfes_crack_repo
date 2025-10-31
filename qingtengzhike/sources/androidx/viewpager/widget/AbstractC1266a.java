package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.viewpager.widget.a */
/* loaded from: classes.dex */
public abstract class AbstractC1266a {

    /* renamed from: a */
    private final DataSetObservable f5845a = new DataSetObservable();

    /* renamed from: b */
    private DataSetObserver f5846b;

    @Deprecated
    /* renamed from: a */
    public void m7202a(View view, int i6, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    /* renamed from: b */
    public void mo7203b(ViewGroup viewGroup, int i6, Object obj) {
        m7202a(viewGroup, i6, obj);
    }

    @Deprecated
    /* renamed from: c */
    public void m7204c(View view) {
    }

    /* renamed from: d */
    public void m7205d(ViewGroup viewGroup) {
        m7204c(viewGroup);
    }

    /* renamed from: e */
    public abstract int mo7206e();

    /* renamed from: f */
    public int mo7207f(Object obj) {
        return -1;
    }

    /* renamed from: g */
    public CharSequence m7208g(int i6) {
        return null;
    }

    /* renamed from: h */
    public float m7209h(int i6) {
        return 1.0f;
    }

    @Deprecated
    /* renamed from: i */
    public Object m7210i(View view, int i6) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    /* renamed from: j */
    public Object mo7211j(ViewGroup viewGroup, int i6) {
        return m7210i(viewGroup, i6);
    }

    /* renamed from: k */
    public abstract boolean mo7212k(View view, Object obj);

    /* renamed from: l */
    public void m7213l() {
        synchronized (this) {
            DataSetObserver dataSetObserver = this.f5846b;
            if (dataSetObserver != null) {
                dataSetObserver.onChanged();
            }
        }
        this.f5845a.notifyChanged();
    }

    /* renamed from: m */
    public void m7214m(DataSetObserver dataSetObserver) {
        this.f5845a.registerObserver(dataSetObserver);
    }

    /* renamed from: n */
    public void m7215n(Parcelable parcelable, ClassLoader classLoader) {
    }

    /* renamed from: o */
    public Parcelable m7216o() {
        return null;
    }

    @Deprecated
    /* renamed from: p */
    public void m7217p(View view, int i6, Object obj) {
    }

    /* renamed from: q */
    public void m7218q(ViewGroup viewGroup, int i6, Object obj) {
        m7217p(viewGroup, i6, obj);
    }

    /* renamed from: r */
    void m7219r(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f5846b = dataSetObserver;
        }
    }

    @Deprecated
    /* renamed from: s */
    public void m7220s(View view) {
    }

    /* renamed from: t */
    public void m7221t(ViewGroup viewGroup) {
        m7220s(viewGroup);
    }

    /* renamed from: u */
    public void m7222u(DataSetObserver dataSetObserver) {
        this.f5845a.unregisterObserver(dataSetObserver);
    }
}
