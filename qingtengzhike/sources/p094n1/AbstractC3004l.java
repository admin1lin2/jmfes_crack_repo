package p094n1;

import android.annotation.SuppressLint;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import com.bumptech.glide.load.resource.bitmap.C1473o;
import com.bumptech.glide.load.resource.bitmap.C1477s;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import p045g1.C2469c;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;

/* renamed from: n1.l */
/* loaded from: classes.dex */
public abstract class AbstractC3004l<T> implements InterfaceC2471e<ImageDecoder.Source, T> {

    /* renamed from: a */
    final C1477s f13133a = C1477s.m8024b();

    /* renamed from: n1.l$a */
    class a implements ImageDecoder.OnHeaderDecodedListener {

        /* renamed from: a */
        final /* synthetic */ int f13134a;

        /* renamed from: b */
        final /* synthetic */ int f13135b;

        /* renamed from: c */
        final /* synthetic */ boolean f13136c;

        /* renamed from: d */
        final /* synthetic */ DecodeFormat f13137d;

        /* renamed from: e */
        final /* synthetic */ DownsampleStrategy f13138e;

        /* renamed from: f */
        final /* synthetic */ PreferredColorSpace f13139f;

        /* renamed from: n1.l$a$a, reason: collision with other inner class name */
        class C3536a implements ImageDecoder.OnPartialImageListener {
            C3536a() {
            }

            @Override // android.graphics.ImageDecoder.OnPartialImageListener
            public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return false;
            }
        }

        a(int i6, int i7, boolean z5, DecodeFormat decodeFormat, DownsampleStrategy downsampleStrategy, PreferredColorSpace preferredColorSpace) {
            this.f13134a = i6;
            this.f13135b = i7;
            this.f13136c = z5;
            this.f13137d = decodeFormat;
            this.f13138e = downsampleStrategy;
            this.f13139f = preferredColorSpace;
        }

        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
        @SuppressLint({"Override"})
        public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            Size size;
            ColorSpace.Named named;
            ColorSpace colorSpace;
            ColorSpace colorSpace2;
            ColorSpace colorSpace3;
            ColorSpace colorSpace4;
            boolean isWideGamut;
            boolean z5 = false;
            if (AbstractC3004l.this.f13133a.m8030e(this.f13134a, this.f13135b, this.f13136c, false)) {
                imageDecoder.setAllocator(3);
            } else {
                imageDecoder.setAllocator(1);
            }
            if (this.f13137d == DecodeFormat.PREFER_RGB_565) {
                imageDecoder.setMemorySizePolicy(0);
            }
            imageDecoder.setOnPartialImageListener(new C3536a());
            size = imageInfo.getSize();
            int i6 = this.f13134a;
            if (i6 == Integer.MIN_VALUE) {
                i6 = size.getWidth();
            }
            int i7 = this.f13135b;
            if (i7 == Integer.MIN_VALUE) {
                i7 = size.getHeight();
            }
            float mo7945b = this.f13138e.mo7945b(size.getWidth(), size.getHeight(), i6, i7);
            int round = Math.round(size.getWidth() * mo7945b);
            int round2 = Math.round(size.getHeight() * mo7945b);
            if (Log.isLoggable("ImageDecoder", 2)) {
                Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + round + "x" + round2 + "] scaleFactor: " + mo7945b);
            }
            imageDecoder.setTargetSize(round, round2);
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 28) {
                if (i8 >= 26) {
                    named = ColorSpace.Named.SRGB;
                    colorSpace = ColorSpace.get(named);
                    imageDecoder.setTargetColorSpace(colorSpace);
                    return;
                }
                return;
            }
            if (this.f13139f == PreferredColorSpace.DISPLAY_P3) {
                colorSpace3 = imageInfo.getColorSpace();
                if (colorSpace3 != null) {
                    colorSpace4 = imageInfo.getColorSpace();
                    isWideGamut = colorSpace4.isWideGamut();
                    if (isWideGamut) {
                        z5 = true;
                    }
                }
            }
            colorSpace2 = ColorSpace.get(z5 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            imageDecoder.setTargetColorSpace(colorSpace2);
        }
    }

    /* renamed from: c */
    protected abstract InterfaceC1436s<T> mo7976c(ImageDecoder.Source source, int i6, int i7, ImageDecoder.OnHeaderDecodedListener onHeaderDecodedListener);

    @Override // p045g1.InterfaceC2471e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1436s<T> mo7957b(ImageDecoder.Source source, int i6, int i7, C2470d c2470d) {
        DecodeFormat decodeFormat = (DecodeFormat) c2470d.m13318c(C1473o.f6565f);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) c2470d.m13318c(DownsampleStrategy.f6533h);
        C2469c<Boolean> c2469c = C1473o.f6569j;
        return mo7976c(source, i6, i7, new a(i6, i7, c2470d.m13318c(c2469c) != null && ((Boolean) c2470d.m13318c(c2469c)).booleanValue(), decodeFormat, downsampleStrategy, (PreferredColorSpace) c2470d.m13318c(C1473o.f6566g)));
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final boolean mo7956a(ImageDecoder.Source source, C2470d c2470d) {
        return true;
    }
}
