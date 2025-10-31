package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C1122g;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.google.android.material.datepicker.r */
/* loaded from: classes.dex */
class C1650r extends LinearLayoutManager {

    /* renamed from: com.google.android.material.datepicker.r$a */
    class a extends C1122g {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C1122g
        /* renamed from: v */
        protected float mo6584v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    C1650r(Context context, int i6, boolean z5) {
        super(context, i6, z5);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: I1 */
    public void mo5836I1(RecyclerView recyclerView, RecyclerView.C1109y c1109y, int i6) {
        a aVar = new a(recyclerView.getContext());
        aVar.m6349p(i6);
        m6194J1(aVar);
    }
}
