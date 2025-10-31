package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.C1395a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C1407k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.util.List;
import p059i1.InterfaceC2522b;
import p169z1.C3505j;

/* renamed from: com.bumptech.glide.load.resource.bitmap.t */
/* loaded from: classes.dex */
interface InterfaceC1478t {

    /* renamed from: com.bumptech.glide.load.resource.bitmap.t$a */
    public static final class a implements InterfaceC1478t {

        /* renamed from: a */
        private final C1407k f6593a;

        /* renamed from: b */
        private final InterfaceC2522b f6594b;

        /* renamed from: c */
        private final List<ImageHeaderParser> f6595c;

        a(InputStream inputStream, List<ImageHeaderParser> list, InterfaceC2522b interfaceC2522b) {
            this.f6594b = (InterfaceC2522b) C3505j.m17337d(interfaceC2522b);
            this.f6595c = (List) C3505j.m17337d(list);
            this.f6593a = new C1407k(inputStream, interfaceC2522b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC1478t
        /* renamed from: a */
        public Bitmap mo8032a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.f6593a.mo7728a(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC1478t
        /* renamed from: b */
        public void mo8033b() {
            this.f6593a.m7762c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC1478t
        /* renamed from: c */
        public int mo8034c() {
            return C1395a.m7719b(this.f6595c, this.f6593a.mo7728a(), this.f6594b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC1478t
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo8035d() {
            return C1395a.m7722e(this.f6595c, this.f6593a.mo7728a(), this.f6594b);
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.t$b */
    public static final class b implements InterfaceC1478t {

        /* renamed from: a */
        private final InterfaceC2522b f6596a;

        /* renamed from: b */
        private final List<ImageHeaderParser> f6597b;

        /* renamed from: c */
        private final ParcelFileDescriptorRewinder f6598c;

        b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, InterfaceC2522b interfaceC2522b) {
            this.f6596a = (InterfaceC2522b) C3505j.m17337d(interfaceC2522b);
            this.f6597b = (List) C3505j.m17337d(list);
            this.f6598c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC1478t
        /* renamed from: a */
        public Bitmap mo8032a(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f6598c.mo7728a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC1478t
        /* renamed from: b */
        public void mo8033b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC1478t
        /* renamed from: c */
        public int mo8034c() {
            return C1395a.m7718a(this.f6597b, this.f6598c, this.f6596a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC1478t
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo8035d() {
            return C1395a.m7721d(this.f6597b, this.f6598c, this.f6596a);
        }
    }

    /* renamed from: a */
    Bitmap mo8032a(BitmapFactory.Options options);

    /* renamed from: b */
    void mo8033b();

    /* renamed from: c */
    int mo8034c();

    /* renamed from: d */
    ImageHeaderParser.ImageType mo8035d();
}
