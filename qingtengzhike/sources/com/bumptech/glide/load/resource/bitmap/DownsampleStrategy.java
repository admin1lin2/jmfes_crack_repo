package com.bumptech.glide.load.resource.bitmap;

import p045g1.C2469c;

/* loaded from: classes.dex */
public abstract class DownsampleStrategy {

    /* renamed from: a */
    public static final DownsampleStrategy f6526a = new C1444a();

    /* renamed from: b */
    public static final DownsampleStrategy f6527b = new C1445b();

    /* renamed from: c */
    public static final DownsampleStrategy f6528c = new C1448e();

    /* renamed from: d */
    public static final DownsampleStrategy f6529d = new C1446c();

    /* renamed from: e */
    public static final DownsampleStrategy f6530e;

    /* renamed from: f */
    public static final DownsampleStrategy f6531f;

    /* renamed from: g */
    public static final DownsampleStrategy f6532g;

    /* renamed from: h */
    public static final C2469c<DownsampleStrategy> f6533h;

    /* renamed from: i */
    static final boolean f6534i;

    public enum SampleSizeRounding {
        MEMORY,
        QUALITY
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$a */
    private static class C1444a extends DownsampleStrategy {
        C1444a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public SampleSizeRounding mo7944a(int i6, int i7, int i8, int i9) {
            return SampleSizeRounding.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public float mo7945b(int i6, int i7, int i8, int i9) {
            if (Math.min(i7 / i9, i6 / i8) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r1);
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$b */
    private static class C1445b extends DownsampleStrategy {
        C1445b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public SampleSizeRounding mo7944a(int i6, int i7, int i8, int i9) {
            return SampleSizeRounding.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public float mo7945b(int i6, int i7, int i8, int i9) {
            int ceil = (int) Math.ceil(Math.max(i7 / i9, i6 / i8));
            return 1.0f / (r2 << (Math.max(1, Integer.highestOneBit(ceil)) >= ceil ? 0 : 1));
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$c */
    private static class C1446c extends DownsampleStrategy {
        C1446c() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public SampleSizeRounding mo7944a(int i6, int i7, int i8, int i9) {
            return mo7945b(i6, i7, i8, i9) == 1.0f ? SampleSizeRounding.QUALITY : DownsampleStrategy.f6528c.mo7944a(i6, i7, i8, i9);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public float mo7945b(int i6, int i7, int i8, int i9) {
            return Math.min(1.0f, DownsampleStrategy.f6528c.mo7945b(i6, i7, i8, i9));
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$d */
    private static class C1447d extends DownsampleStrategy {
        C1447d() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public SampleSizeRounding mo7944a(int i6, int i7, int i8, int i9) {
            return SampleSizeRounding.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public float mo7945b(int i6, int i7, int i8, int i9) {
            return Math.max(i8 / i6, i9 / i7);
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$e */
    private static class C1448e extends DownsampleStrategy {
        C1448e() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public SampleSizeRounding mo7944a(int i6, int i7, int i8, int i9) {
            return DownsampleStrategy.f6534i ? SampleSizeRounding.QUALITY : SampleSizeRounding.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public float mo7945b(int i6, int i7, int i8, int i9) {
            if (DownsampleStrategy.f6534i) {
                return Math.min(i8 / i6, i9 / i7);
            }
            if (Math.max(i7 / i9, i6 / i8) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r2);
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$f */
    private static class C1449f extends DownsampleStrategy {
        C1449f() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public SampleSizeRounding mo7944a(int i6, int i7, int i8, int i9) {
            return SampleSizeRounding.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public float mo7945b(int i6, int i7, int i8, int i9) {
            return 1.0f;
        }
    }

    static {
        C1447d c1447d = new C1447d();
        f6530e = c1447d;
        f6531f = new C1449f();
        f6532g = c1447d;
        f6533h = C2469c.m13314f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", c1447d);
        f6534i = true;
    }

    /* renamed from: a */
    public abstract SampleSizeRounding mo7944a(int i6, int i7, int i8, int i9);

    /* renamed from: b */
    public abstract float mo7945b(int i6, int i7, int i8, int i9);
}
