package com.bumptech.glide.load.data;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* renamed from: com.bumptech.glide.load.data.d */
/* loaded from: classes.dex */
public interface InterfaceC1400d<T> {

    /* renamed from: com.bumptech.glide.load.data.d$a */
    public interface a<T> {
        /* renamed from: c */
        void mo7747c(Exception exc);

        /* renamed from: d */
        void mo7748d(T t5);
    }

    /* renamed from: a */
    Class<T> mo7734a();

    /* renamed from: b */
    void mo7739b();

    void cancel();

    /* renamed from: e */
    DataSource mo7742e();

    /* renamed from: f */
    void mo7743f(Priority priority, a<? super T> aVar);
}
