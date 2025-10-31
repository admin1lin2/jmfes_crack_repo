package com.bumptech.glide.load.engine;

import androidx.core.util.InterfaceC0619e;
import com.bumptech.glide.load.data.InterfaceC1401e;
import com.bumptech.glide.load.engine.C1424g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p045g1.C2470d;
import p169z1.C3505j;

/* renamed from: com.bumptech.glide.load.engine.q */
/* loaded from: classes.dex */
public class C1434q<Data, ResourceType, Transcode> {

    /* renamed from: a */
    private final Class<Data> f6482a;

    /* renamed from: b */
    private final InterfaceC0619e<List<Throwable>> f6483b;

    /* renamed from: c */
    private final List<? extends C1424g<Data, ResourceType, Transcode>> f6484c;

    /* renamed from: d */
    private final String f6485d;

    public C1434q(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<C1424g<Data, ResourceType, Transcode>> list, InterfaceC0619e<List<Throwable>> interfaceC0619e) {
        this.f6482a = cls;
        this.f6483b = interfaceC0619e;
        this.f6484c = (List) C3505j.m17336c(list);
        this.f6485d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: b */
    private InterfaceC1436s<Transcode> m7912b(InterfaceC1401e<Data> interfaceC1401e, C2470d c2470d, int i6, int i7, C1424g.a<ResourceType> aVar, List<Throwable> list) {
        int size = this.f6484c.size();
        InterfaceC1436s<Transcode> interfaceC1436s = null;
        for (int i8 = 0; i8 < size; i8++) {
            try {
                interfaceC1436s = this.f6484c.get(i8).m7856a(interfaceC1401e, i6, i7, c2470d, aVar);
            } catch (GlideException e6) {
                list.add(e6);
            }
            if (interfaceC1436s != null) {
                break;
            }
        }
        if (interfaceC1436s != null) {
            return interfaceC1436s;
        }
        throw new GlideException(this.f6485d, new ArrayList(list));
    }

    /* renamed from: a */
    public InterfaceC1436s<Transcode> m7913a(InterfaceC1401e<Data> interfaceC1401e, C2470d c2470d, int i6, int i7, C1424g.a<ResourceType> aVar) {
        List<Throwable> list = (List) C3505j.m17337d(this.f6483b.mo81b());
        try {
            return m7912b(interfaceC1401e, c2470d, i6, i7, aVar, list);
        } finally {
            this.f6483b.mo80a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f6484c.toArray()) + '}';
    }
}
