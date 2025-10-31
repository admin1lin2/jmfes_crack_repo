package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.util.C0618d;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0634c0;
import com.google.android.material.internal.C1698e0;
import java.util.Calendar;
import java.util.Iterator;
import p088m2.C2973g;

/* loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {

    /* renamed from: c */
    private final Calendar f7602c;

    /* renamed from: f */
    private final boolean f7603f;

    /* renamed from: com.google.android.material.datepicker.MaterialCalendarGridView$a */
    class C1626a extends C0623a {
        C1626a() {
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            super.mo3371g(view, c0634c0);
            c0634c0.m3458e0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f7602c = C1655w.m9432q();
        if (C1643k.m9371k2(getContext())) {
            setNextFocusLeftId(C2973g.cancel_button);
            setNextFocusRightId(C2973g.confirm_button);
        }
        this.f7603f = C1643k.m9373m2(getContext());
        C0664b1.m3638u0(this, new C1626a());
    }

    /* renamed from: a */
    private void m9282a(int i6, Rect rect) {
        int m9392b;
        if (i6 == 33) {
            m9392b = getAdapter().m9399m();
        } else {
            if (i6 != 130) {
                super.onFocusChanged(true, i6, rect);
                return;
            }
            m9392b = getAdapter().m9392b();
        }
        setSelection(m9392b);
    }

    /* renamed from: c */
    private View m9283c(int i6) {
        return getChildAt(i6 - getFirstVisiblePosition());
    }

    /* renamed from: d */
    private static int m9284d(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    /* renamed from: e */
    private static boolean m9285e(Long l6, Long l7, Long l8, Long l9) {
        return l6 == null || l7 == null || l8 == null || l9 == null || l8.longValue() > l7.longValue() || l9.longValue() < l6.longValue();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C1646n getAdapter2() {
        return (C1646n) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int m9391a;
        int m9284d;
        int m9391a2;
        int m9284d2;
        int i6;
        int i7;
        int right;
        int right2;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        C1646n adapter = getAdapter();
        DateSelector<?> dateSelector = adapter.f7708f;
        C1634b c1634b = adapter.f7710h;
        int max = Math.max(adapter.m9392b(), getFirstVisiblePosition());
        int min = Math.min(adapter.m9399m(), getLastVisiblePosition());
        Long item = adapter.getItem(max);
        Long item2 = adapter.getItem(min);
        Iterator<C0618d<Long, Long>> it = dateSelector.mo9239d().iterator();
        while (it.hasNext()) {
            C0618d<Long, Long> next = it.next();
            Long l6 = next.f3333a;
            if (l6 == null) {
                materialCalendarGridView = this;
            } else if (next.f3334b != null) {
                long longValue = l6.longValue();
                long longValue2 = next.f3334b.longValue();
                if (!m9285e(item, item2, Long.valueOf(longValue), Long.valueOf(longValue2))) {
                    boolean m9806n = C1698e0.m9806n(this);
                    if (longValue < item.longValue()) {
                        if (adapter.m9396h(max)) {
                            right2 = 0;
                        } else {
                            View m9283c = materialCalendarGridView.m9283c(max - 1);
                            right2 = !m9806n ? m9283c.getRight() : m9283c.getLeft();
                        }
                        m9284d = right2;
                        m9391a = max;
                    } else {
                        materialCalendarGridView.f7602c.setTimeInMillis(longValue);
                        m9391a = adapter.m9391a(materialCalendarGridView.f7602c.get(5));
                        m9284d = m9284d(materialCalendarGridView.m9283c(m9391a));
                    }
                    if (longValue2 > item2.longValue()) {
                        if (adapter.m9397i(min)) {
                            right = getWidth();
                        } else {
                            View m9283c2 = materialCalendarGridView.m9283c(min);
                            right = !m9806n ? m9283c2.getRight() : m9283c2.getLeft();
                        }
                        m9284d2 = right;
                        m9391a2 = min;
                    } else {
                        materialCalendarGridView.f7602c.setTimeInMillis(longValue2);
                        m9391a2 = adapter.m9391a(materialCalendarGridView.f7602c.get(5));
                        m9284d2 = m9284d(materialCalendarGridView.m9283c(m9391a2));
                    }
                    int itemId = (int) adapter.getItemId(m9391a);
                    int i8 = max;
                    int i9 = min;
                    int itemId2 = (int) adapter.getItemId(m9391a2);
                    while (itemId <= itemId2) {
                        int numColumns = getNumColumns() * itemId;
                        C1646n c1646n = adapter;
                        int numColumns2 = (numColumns + getNumColumns()) - 1;
                        View m9283c3 = materialCalendarGridView.m9283c(numColumns);
                        int top = m9283c3.getTop() + c1634b.f7640a.m9324c();
                        Iterator<C0618d<Long, Long>> it2 = it;
                        int bottom = m9283c3.getBottom() - c1634b.f7640a.m9323b();
                        if (m9806n) {
                            int i10 = m9391a2 > numColumns2 ? 0 : m9284d2;
                            int width = numColumns > m9391a ? getWidth() : m9284d;
                            i6 = i10;
                            i7 = width;
                        } else {
                            i6 = numColumns > m9391a ? 0 : m9284d;
                            i7 = m9391a2 > numColumns2 ? getWidth() : m9284d2;
                        }
                        canvas.drawRect(i6, top, i7, bottom, c1634b.f7647h);
                        itemId++;
                        materialCalendarGridView = this;
                        itemId2 = itemId2;
                        adapter = c1646n;
                        it = it2;
                    }
                    materialCalendarGridView = this;
                    max = i8;
                    min = i9;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z5, int i6, Rect rect) {
        if (z5) {
            m9282a(i6, rect);
        } else {
            super.onFocusChanged(false, i6, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (!super.onKeyDown(i6, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().m9392b()) {
            return true;
        }
        if (19 != i6) {
            return false;
        }
        setSelection(getAdapter().m9392b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i6, int i7) {
        if (!this.f7603f) {
            super.onMeasure(i6, i7);
            return;
        }
        super.onMeasure(i6, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof C1646n)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), C1646n.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i6) {
        if (i6 < getAdapter().m9392b()) {
            i6 = getAdapter().m9392b();
        }
        super.setSelection(i6);
    }
}
