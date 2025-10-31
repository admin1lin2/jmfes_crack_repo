package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.core.util.InterfaceC0619e;
import com.bumptech.glide.load.data.InterfaceC1401e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;
import p127s1.InterfaceC3319e;
import p169z1.C3505j;

/* renamed from: com.bumptech.glide.load.engine.g */
/* loaded from: classes.dex */
public class C1424g<DataType, ResourceType, Transcode> {

    /* renamed from: a */
    private final Class<DataType> f6395a;

    /* renamed from: b */
    private final List<? extends InterfaceC2471e<DataType, ResourceType>> f6396b;

    /* renamed from: c */
    private final InterfaceC3319e<ResourceType, Transcode> f6397c;

    /* renamed from: d */
    private final InterfaceC0619e<List<Throwable>> f6398d;

    /* renamed from: e */
    private final String f6399e;

    /* renamed from: com.bumptech.glide.load.engine.g$a */
    interface a<ResourceType> {
        /* renamed from: a */
        InterfaceC1436s<ResourceType> mo7802a(InterfaceC1436s<ResourceType> interfaceC1436s);
    }

    public C1424g(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends InterfaceC2471e<DataType, ResourceType>> list, InterfaceC3319e<ResourceType, Transcode> interfaceC3319e, InterfaceC0619e<List<Throwable>> interfaceC0619e) {
        this.f6395a = cls;
        this.f6396b = list;
        this.f6397c = interfaceC3319e;
        this.f6398d = interfaceC0619e;
        this.f6399e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: b */
    private InterfaceC1436s<ResourceType> m7854b(InterfaceC1401e<DataType> interfaceC1401e, int i6, int i7, C2470d c2470d) {
        List<Throwable> list = (List) C3505j.m17337d(this.f6398d.mo81b());
        try {
            return m7855c(interfaceC1401e, i6, i7, c2470d, list);
        } finally {
            this.f6398d.mo80a(list);
        }
    }

    /* renamed from: c */
    private InterfaceC1436s<ResourceType> m7855c(InterfaceC1401e<DataType> interfaceC1401e, int i6, int i7, C2470d c2470d, List<Throwable> list) {
        int size = this.f6396b.size();
        InterfaceC1436s<ResourceType> interfaceC1436s = null;
        for (int i8 = 0; i8 < size; i8++) {
            InterfaceC2471e<DataType, ResourceType> interfaceC2471e = this.f6396b.get(i8);
            try {
                if (interfaceC2471e.mo7956a(interfaceC1401e.mo7728a(), c2470d)) {
                    interfaceC1436s = interfaceC2471e.mo7957b(interfaceC1401e.mo7728a(), i6, i7, c2470d);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e6) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + interfaceC2471e, e6);
                }
                list.add(e6);
            }
            if (interfaceC1436s != null) {
                break;
            }
        }
        if (interfaceC1436s != null) {
            return interfaceC1436s;
        }
        throw new GlideException(this.f6399e, new ArrayList(list));
    }

    /* renamed from: a */
    public InterfaceC1436s<Transcode> m7856a(InterfaceC1401e<DataType> interfaceC1401e, int i6, int i7, C2470d c2470d, a<ResourceType> aVar) {
        return this.f6397c.mo16659a(aVar.mo7802a(m7854b(interfaceC1401e, i6, i7, c2470d)), c2470d);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f6395a + ", decoders=" + this.f6396b + ", transcoder=" + this.f6397c + '}';
    }
}
