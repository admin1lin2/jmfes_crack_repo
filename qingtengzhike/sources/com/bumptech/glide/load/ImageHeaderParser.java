package com.bumptech.glide.load;

import java.io.InputStream;
import java.nio.ByteBuffer;
import p059i1.InterfaceC2522b;

/* loaded from: classes.dex */
public interface ImageHeaderParser {

    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        UNKNOWN(false);

        private final boolean hasAlpha;

        ImageType(boolean z5) {
            this.hasAlpha = z5;
        }

        public boolean hasAlpha() {
            return this.hasAlpha;
        }
    }

    /* renamed from: a */
    ImageType mo7715a(ByteBuffer byteBuffer);

    /* renamed from: b */
    ImageType mo7716b(InputStream inputStream);

    /* renamed from: c */
    int mo7717c(InputStream inputStream, InterfaceC2522b interfaceC2522b);
}
