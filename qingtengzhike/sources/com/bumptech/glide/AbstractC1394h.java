package com.bumptech.glide;

import com.bumptech.glide.AbstractC1394h;
import p157x1.C3469a;
import p157x1.InterfaceC3471c;

/* renamed from: com.bumptech.glide.h */
/* loaded from: classes.dex */
public abstract class AbstractC1394h<CHILD extends AbstractC1394h<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: c */
    private InterfaceC3471c<? super TranscodeType> f6260c = C3469a.m17074a();

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e6) {
            throw new RuntimeException(e6);
        }
    }

    /* renamed from: b */
    final InterfaceC3471c<? super TranscodeType> m7714b() {
        return this.f6260c;
    }
}
