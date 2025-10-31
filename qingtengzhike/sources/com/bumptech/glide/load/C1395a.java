package com.bumptech.glide.load;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p059i1.InterfaceC2522b;

/* renamed from: com.bumptech.glide.load.a */
/* loaded from: classes.dex */
public final class C1395a {

    /* renamed from: com.bumptech.glide.load.a$a */
    class a implements g {

        /* renamed from: a */
        final /* synthetic */ InputStream f6265a;

        a(InputStream inputStream) {
            this.f6265a = inputStream;
        }

        @Override // com.bumptech.glide.load.C1395a.g
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo7725a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo7716b(this.f6265a);
            } finally {
                this.f6265a.reset();
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.a$b */
    class b implements g {

        /* renamed from: a */
        final /* synthetic */ ByteBuffer f6266a;

        b(ByteBuffer byteBuffer) {
            this.f6266a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.C1395a.g
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo7725a(ImageHeaderParser imageHeaderParser) {
            return imageHeaderParser.mo7715a(this.f6266a);
        }
    }

    /* renamed from: com.bumptech.glide.load.a$c */
    class c implements g {

        /* renamed from: a */
        final /* synthetic */ ParcelFileDescriptorRewinder f6267a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC2522b f6268b;

        c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC2522b interfaceC2522b) {
            this.f6267a = parcelFileDescriptorRewinder;
            this.f6268b = interfaceC2522b;
        }

        @Override // com.bumptech.glide.load.C1395a.g
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo7725a(ImageHeaderParser imageHeaderParser) {
            RecyclableBufferedInputStream recyclableBufferedInputStream;
            RecyclableBufferedInputStream recyclableBufferedInputStream2 = null;
            try {
                recyclableBufferedInputStream = new RecyclableBufferedInputStream(new FileInputStream(this.f6267a.mo7728a().getFileDescriptor()), this.f6268b);
            } catch (Throwable th) {
                th = th;
            }
            try {
                ImageHeaderParser.ImageType mo7716b = imageHeaderParser.mo7716b(recyclableBufferedInputStream);
                try {
                    recyclableBufferedInputStream.close();
                } catch (IOException unused) {
                }
                this.f6267a.mo7728a();
                return mo7716b;
            } catch (Throwable th2) {
                th = th2;
                recyclableBufferedInputStream2 = recyclableBufferedInputStream;
                if (recyclableBufferedInputStream2 != null) {
                    try {
                        recyclableBufferedInputStream2.close();
                    } catch (IOException unused2) {
                    }
                }
                this.f6267a.mo7728a();
                throw th;
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.a$d */
    class d implements f {

        /* renamed from: a */
        final /* synthetic */ InputStream f6269a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC2522b f6270b;

        d(InputStream inputStream, InterfaceC2522b interfaceC2522b) {
            this.f6269a = inputStream;
            this.f6270b = interfaceC2522b;
        }

        @Override // com.bumptech.glide.load.C1395a.f
        /* renamed from: a */
        public int mo7726a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo7717c(this.f6269a, this.f6270b);
            } finally {
                this.f6269a.reset();
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.a$e */
    class e implements f {

        /* renamed from: a */
        final /* synthetic */ ParcelFileDescriptorRewinder f6271a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC2522b f6272b;

        e(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC2522b interfaceC2522b) {
            this.f6271a = parcelFileDescriptorRewinder;
            this.f6272b = interfaceC2522b;
        }

        @Override // com.bumptech.glide.load.C1395a.f
        /* renamed from: a */
        public int mo7726a(ImageHeaderParser imageHeaderParser) {
            RecyclableBufferedInputStream recyclableBufferedInputStream;
            RecyclableBufferedInputStream recyclableBufferedInputStream2 = null;
            try {
                recyclableBufferedInputStream = new RecyclableBufferedInputStream(new FileInputStream(this.f6271a.mo7728a().getFileDescriptor()), this.f6272b);
            } catch (Throwable th) {
                th = th;
            }
            try {
                int mo7717c = imageHeaderParser.mo7717c(recyclableBufferedInputStream, this.f6272b);
                try {
                    recyclableBufferedInputStream.close();
                } catch (IOException unused) {
                }
                this.f6271a.mo7728a();
                return mo7717c;
            } catch (Throwable th2) {
                th = th2;
                recyclableBufferedInputStream2 = recyclableBufferedInputStream;
                if (recyclableBufferedInputStream2 != null) {
                    try {
                        recyclableBufferedInputStream2.close();
                    } catch (IOException unused2) {
                    }
                }
                this.f6271a.mo7728a();
                throw th;
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.a$f */
    private interface f {
        /* renamed from: a */
        int mo7726a(ImageHeaderParser imageHeaderParser);
    }

    /* renamed from: com.bumptech.glide.load.a$g */
    private interface g {
        /* renamed from: a */
        ImageHeaderParser.ImageType mo7725a(ImageHeaderParser imageHeaderParser);
    }

    /* renamed from: a */
    public static int m7718a(List<ImageHeaderParser> list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC2522b interfaceC2522b) {
        return m7720c(list, new e(parcelFileDescriptorRewinder, interfaceC2522b));
    }

    /* renamed from: b */
    public static int m7719b(List<ImageHeaderParser> list, InputStream inputStream, InterfaceC2522b interfaceC2522b) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, interfaceC2522b);
        }
        inputStream.mark(5242880);
        return m7720c(list, new d(inputStream, interfaceC2522b));
    }

    /* renamed from: c */
    private static int m7720c(List<ImageHeaderParser> list, f fVar) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            int mo7726a = fVar.mo7726a(list.get(i6));
            if (mo7726a != -1) {
                return mo7726a;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public static ImageHeaderParser.ImageType m7721d(List<ImageHeaderParser> list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC2522b interfaceC2522b) {
        return m7724g(list, new c(parcelFileDescriptorRewinder, interfaceC2522b));
    }

    /* renamed from: e */
    public static ImageHeaderParser.ImageType m7722e(List<ImageHeaderParser> list, InputStream inputStream, InterfaceC2522b interfaceC2522b) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, interfaceC2522b);
        }
        inputStream.mark(5242880);
        return m7724g(list, new a(inputStream));
    }

    /* renamed from: f */
    public static ImageHeaderParser.ImageType m7723f(List<ImageHeaderParser> list, ByteBuffer byteBuffer) {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : m7724g(list, new b(byteBuffer));
    }

    /* renamed from: g */
    private static ImageHeaderParser.ImageType m7724g(List<ImageHeaderParser> list, g gVar) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ImageHeaderParser.ImageType mo7725a = gVar.mo7725a(list.get(i6));
            if (mo7725a != ImageHeaderParser.ImageType.UNKNOWN) {
                return mo7725a;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
