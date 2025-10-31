package androidx.fragment.app;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import java.util.ArrayList;

@Deprecated
/* loaded from: classes.dex */
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {

    /* renamed from: c */
    private final ArrayList<C0900a> f3946c;

    /* renamed from: f */
    private FrameLayout f3947f;

    /* renamed from: g */
    private Context f3948g;

    /* renamed from: h */
    private FragmentManager f3949h;

    /* renamed from: i */
    private int f3950i;

    /* renamed from: j */
    private TabHost.OnTabChangeListener f3951j;

    /* renamed from: k */
    private C0900a f3952k;

    /* renamed from: l */
    private boolean f3953l;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0899a();

        /* renamed from: c */
        String f3954c;

        /* renamed from: androidx.fragment.app.FragmentTabHost$SavedState$a */
        class C0899a implements Parcelable.Creator<SavedState> {
            C0899a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f3954c = parcel.readString();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.f3954c + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeString(this.f3954c);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentTabHost$a */
    static final class C0900a {

        /* renamed from: a */
        final String f3955a;

        /* renamed from: b */
        final Class<?> f3956b;

        /* renamed from: c */
        final Bundle f3957c;

        /* renamed from: d */
        Fragment f3958d;
    }

    @Deprecated
    public FragmentTabHost(Context context) {
        super(context, null);
        this.f3946c = new ArrayList<>();
        m4852e(context, null);
    }

    @Deprecated
    public FragmentTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3946c = new ArrayList<>();
        m4852e(context, attributeSet);
    }

    /* renamed from: a */
    private AbstractC0937y m4848a(String str, AbstractC0937y abstractC0937y) {
        Fragment fragment;
        C0900a m4851d = m4851d(str);
        if (this.f3952k != m4851d) {
            if (abstractC0937y == null) {
                abstractC0937y = this.f3949h.m4809o();
            }
            C0900a c0900a = this.f3952k;
            if (c0900a != null && (fragment = c0900a.f3958d) != null) {
                abstractC0937y.mo4895m(fragment);
            }
            if (m4851d != null) {
                Fragment fragment2 = m4851d.f3958d;
                if (fragment2 == null) {
                    Fragment mo4836a = this.f3949h.m4819t0().mo4836a(this.f3948g.getClassLoader(), m4851d.f3956b.getName());
                    m4851d.f3958d = mo4836a;
                    mo4836a.m4663w1(m4851d.f3957c);
                    abstractC0937y.m5091b(this.f3950i, m4851d.f3958d, m4851d.f3955a);
                } else {
                    abstractC0937y.m5097h(fragment2);
                }
            }
            this.f3952k = m4851d;
        }
        return abstractC0937y;
    }

    /* renamed from: b */
    private void m4849b() {
        if (this.f3947f == null) {
            FrameLayout frameLayout = (FrameLayout) findViewById(this.f3950i);
            this.f3947f = frameLayout;
            if (frameLayout != null) {
                return;
            }
            throw new IllegalStateException("No tab content FrameLayout found for id " + this.f3950i);
        }
    }

    /* renamed from: c */
    private void m4850c(Context context) {
        if (findViewById(R.id.tabs) == null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
            TabWidget tabWidget = new TabWidget(context);
            tabWidget.setId(R.id.tabs);
            tabWidget.setOrientation(0);
            linearLayout.addView(tabWidget, new LinearLayout.LayoutParams(-1, -2, 0.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setId(R.id.tabcontent);
            linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(0, 0, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.f3947f = frameLayout2;
            frameLayout2.setId(this.f3950i);
            linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
    }

    /* renamed from: d */
    private C0900a m4851d(String str) {
        int size = this.f3946c.size();
        for (int i6 = 0; i6 < size; i6++) {
            C0900a c0900a = this.f3946c.get(i6);
            if (c0900a.f3955a.equals(str)) {
                return c0900a;
            }
        }
        return null;
    }

    /* renamed from: e */
    private void m4852e(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.inflatedId}, 0, 0);
        this.f3950i = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.f3946c.size();
        AbstractC0937y abstractC0937y = null;
        for (int i6 = 0; i6 < size; i6++) {
            C0900a c0900a = this.f3946c.get(i6);
            Fragment m4798i0 = this.f3949h.m4798i0(c0900a.f3955a);
            c0900a.f3958d = m4798i0;
            if (m4798i0 != null && !m4798i0.m4609c0()) {
                if (c0900a.f3955a.equals(currentTabTag)) {
                    this.f3952k = c0900a;
                } else {
                    if (abstractC0937y == null) {
                        abstractC0937y = this.f3949h.m4809o();
                    }
                    abstractC0937y.mo4895m(c0900a.f3958d);
                }
            }
        }
        this.f3953l = true;
        AbstractC0937y m4848a = m4848a(currentTabTag, abstractC0937y);
        if (m4848a != null) {
            m4848a.mo4891i();
            this.f3949h.m4792e0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3953l = false;
    }

    @Override // android.view.View
    @Deprecated
    protected void onRestoreInstanceState(@SuppressLint({"UnknownNullness"}) Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.f3954c);
    }

    @Override // android.view.View
    @Deprecated
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f3954c = getCurrentTabTag();
        return savedState;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(String str) {
        AbstractC0937y m4848a;
        if (this.f3953l && (m4848a = m4848a(str, null)) != null) {
            m4848a.mo4891i();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f3951j;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(TabHost.OnTabChangeListener onTabChangeListener) {
        this.f3951j = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    @Deprecated
    public void setup(Context context, FragmentManager fragmentManager) {
        m4850c(context);
        super.setup();
        this.f3948g = context;
        this.f3949h = fragmentManager;
        m4849b();
    }

    @Deprecated
    public void setup(Context context, FragmentManager fragmentManager, int i6) {
        m4850c(context);
        super.setup();
        this.f3948g = context;
        this.f3949h = fragmentManager;
        this.f3950i = i6;
        m4849b();
        this.f3947f.setId(i6);
        if (getId() == -1) {
            setId(R.id.tabhost);
        }
    }
}
