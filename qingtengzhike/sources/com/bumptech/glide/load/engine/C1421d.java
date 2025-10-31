package com.bumptech.glide.load.engine;

import java.io.File;
import p045g1.C2470d;
import p045g1.InterfaceC2467a;
import p066j1.InterfaceC2591a;

/* renamed from: com.bumptech.glide.load.engine.d */
/* loaded from: classes.dex */
class C1421d<DataType> implements InterfaceC2591a.b {

    /* renamed from: a */
    private final InterfaceC2467a<DataType> f6374a;

    /* renamed from: b */
    private final DataType f6375b;

    /* renamed from: c */
    private final C2470d f6376c;

    C1421d(InterfaceC2467a<DataType> interfaceC2467a, DataType datatype, C2470d c2470d) {
        this.f6374a = interfaceC2467a;
        this.f6375b = datatype;
        this.f6376c = c2470d;
    }

    @Override // p066j1.InterfaceC2591a.b
    /* renamed from: a */
    public boolean mo7829a(File file) {
        return this.f6374a.mo7970b(this.f6375b, file, this.f6376c);
    }
}
