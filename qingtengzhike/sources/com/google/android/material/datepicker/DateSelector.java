package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.C0618d;
import java.util.Collection;

/* loaded from: classes.dex */
public interface DateSelector<S> extends Parcelable {
    /* renamed from: a */
    String mo9236a(Context context);

    /* renamed from: b */
    String mo9237b(Context context);

    /* renamed from: c */
    int mo9238c(Context context);

    /* renamed from: d */
    Collection<C0618d<Long, Long>> mo9239d();

    /* renamed from: g */
    boolean mo9240g();

    /* renamed from: h */
    Collection<Long> mo9241h();

    /* renamed from: i */
    S mo9242i();

    /* renamed from: j */
    void mo9243j(long j6);

    /* renamed from: k */
    View mo9244k(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, AbstractC1648p<S> abstractC1648p);

    /* renamed from: l */
    String mo9245l();
}
