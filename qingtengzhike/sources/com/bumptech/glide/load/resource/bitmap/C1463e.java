package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import p059i1.C2525e;
import p059i1.InterfaceC2524d;
import p094n1.AbstractC3004l;

/* renamed from: com.bumptech.glide.load.resource.bitmap.e */
/* loaded from: classes.dex */
public final class C1463e extends AbstractC3004l<Bitmap> {

    /* renamed from: b */
    private final InterfaceC2524d f6560b = new C2525e();

    @Override // p094n1.AbstractC3004l
    /* renamed from: c */
    protected InterfaceC1436s<Bitmap> mo7976c(ImageDecoder.Source source, int i6, int i7, ImageDecoder.OnHeaderDecodedListener onHeaderDecodedListener) {
        Bitmap decodeBitmap;
        decodeBitmap = ImageDecoder.decodeBitmap(source, onHeaderDecodedListener);
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + decodeBitmap.getWidth() + "x" + decodeBitmap.getHeight() + "] for [" + i6 + "x" + i7 + "]");
        }
        return new C1464f(decodeBitmap, this.f6560b);
    }
}
