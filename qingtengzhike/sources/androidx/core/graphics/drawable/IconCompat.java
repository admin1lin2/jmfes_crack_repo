package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k */
    static final PorterDuff.Mode f3178k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    Object f3180b;

    /* renamed from: j */
    public String f3188j;

    /* renamed from: a */
    public int f3179a = -1;

    /* renamed from: c */
    public byte[] f3181c = null;

    /* renamed from: d */
    public Parcelable f3182d = null;

    /* renamed from: e */
    public int f3183e = 0;

    /* renamed from: f */
    public int f3184f = 0;

    /* renamed from: g */
    public ColorStateList f3185g = null;

    /* renamed from: h */
    PorterDuff.Mode f3186h = f3178k;

    /* renamed from: i */
    public String f3187i = null;

    /* renamed from: androidx.core.graphics.drawable.IconCompat$a */
    static class C0533a {
        /* renamed from: a */
        static int m3085a(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C0535c.m3092a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException e6) {
                Log.e("IconCompat", "Unable to get icon resource", e6);
                return 0;
            } catch (NoSuchMethodException e7) {
                Log.e("IconCompat", "Unable to get icon resource", e7);
                return 0;
            } catch (InvocationTargetException e8) {
                Log.e("IconCompat", "Unable to get icon resource", e8);
                return 0;
            }
        }

        /* renamed from: b */
        static String m3086b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C0535c.m3093b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException e6) {
                Log.e("IconCompat", "Unable to get icon package", e6);
                return null;
            } catch (NoSuchMethodException e7) {
                Log.e("IconCompat", "Unable to get icon package", e7);
                return null;
            } catch (InvocationTargetException e8) {
                Log.e("IconCompat", "Unable to get icon package", e8);
                return null;
            }
        }

        /* renamed from: c */
        static Uri m3087c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C0535c.m3095d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException e6) {
                Log.e("IconCompat", "Unable to get icon uri", e6);
                return null;
            } catch (NoSuchMethodException e7) {
                Log.e("IconCompat", "Unable to get icon uri", e7);
                return null;
            } catch (InvocationTargetException e8) {
                Log.e("IconCompat", "Unable to get icon uri", e8);
                return null;
            }
        }

        /* renamed from: d */
        static Drawable m3088d(Icon icon, Context context) {
            Drawable loadDrawable;
            loadDrawable = icon.loadDrawable(context);
            return loadDrawable;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x00bf  */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        static android.graphics.drawable.Icon m3089e(androidx.core.graphics.drawable.IconCompat r4, android.content.Context r5) {
            /*
                int r0 = r4.f3179a
                r1 = 0
                r2 = 26
                switch(r0) {
                    case -1: goto Lc3;
                    case 0: goto L8;
                    case 1: goto Laa;
                    case 2: goto L9f;
                    case 3: goto L92;
                    case 4: goto L89;
                    case 5: goto L6f;
                    case 6: goto L10;
                    default: goto L8;
                }
            L8:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r5 = "Unknown type"
                r4.<init>(r5)
                throw r4
            L10:
                int r0 = android.os.Build.VERSION.SDK_INT
                r3 = 30
                if (r0 < r3) goto L20
                android.net.Uri r5 = r4.m3081d()
                android.graphics.drawable.Icon r5 = androidx.core.graphics.drawable.IconCompat.C0536d.m3096a(r5)
                goto Lb2
            L20:
                if (r5 == 0) goto L54
                java.io.InputStream r5 = r4.m3082e(r5)
                if (r5 == 0) goto L39
                android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeStream(r5)
                if (r0 < r2) goto L2f
                goto L77
            L2f:
                android.graphics.Bitmap r5 = androidx.core.graphics.drawable.IconCompat.m3077a(r5, r1)
                android.graphics.drawable.Icon r5 = androidx.core.graphics.drawable.C0541e.m3134a(r5)
                goto Lb2
            L39:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Cannot load adaptive icon from uri: "
                r0.append(r1)
                android.net.Uri r4 = r4.m3081d()
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                r5.<init>(r4)
                throw r5
            L54:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Context is required to resolve the file uri of the icon: "
                r0.append(r1)
                android.net.Uri r4 = r4.m3081d()
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                r5.<init>(r4)
                throw r5
            L6f:
                int r5 = android.os.Build.VERSION.SDK_INT
                if (r5 < r2) goto L7c
                java.lang.Object r5 = r4.f3180b
                android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            L77:
                android.graphics.drawable.Icon r5 = androidx.core.graphics.drawable.IconCompat.C0534b.m3091b(r5)
                goto Lb2
            L7c:
                java.lang.Object r5 = r4.f3180b
                android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
                android.graphics.Bitmap r5 = androidx.core.graphics.drawable.IconCompat.m3077a(r5, r1)
                android.graphics.drawable.Icon r5 = androidx.core.graphics.drawable.C0541e.m3134a(r5)
                goto Lb2
            L89:
                java.lang.Object r5 = r4.f3180b
                java.lang.String r5 = (java.lang.String) r5
                android.graphics.drawable.Icon r5 = androidx.core.graphics.drawable.C0544h.m3137a(r5)
                goto Lb2
            L92:
                java.lang.Object r5 = r4.f3180b
                byte[] r5 = (byte[]) r5
                int r0 = r4.f3183e
                int r1 = r4.f3184f
                android.graphics.drawable.Icon r5 = androidx.core.graphics.drawable.C0543g.m3136a(r5, r0, r1)
                goto Lb2
            L9f:
                java.lang.String r5 = r4.m3080c()
                int r0 = r4.f3183e
                android.graphics.drawable.Icon r5 = androidx.core.graphics.drawable.C0542f.m3135a(r5, r0)
                goto Lb2
            Laa:
                java.lang.Object r5 = r4.f3180b
                android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
                android.graphics.drawable.Icon r5 = androidx.core.graphics.drawable.C0541e.m3134a(r5)
            Lb2:
                android.content.res.ColorStateList r0 = r4.f3185g
                if (r0 == 0) goto Lb9
                androidx.core.graphics.drawable.C0545i.m3138a(r5, r0)
            Lb9:
                android.graphics.PorterDuff$Mode r4 = r4.f3186h
                android.graphics.PorterDuff$Mode r0 = androidx.core.graphics.drawable.IconCompat.f3178k
                if (r4 == r0) goto Lc2
                androidx.core.graphics.drawable.C0546j.m3139a(r5, r4)
            Lc2:
                return r5
            Lc3:
                java.lang.Object r4 = r4.f3180b
                android.graphics.drawable.Icon r4 = (android.graphics.drawable.Icon) r4
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.C0533a.m3089e(androidx.core.graphics.drawable.IconCompat, android.content.Context):android.graphics.drawable.Icon");
        }
    }

    /* renamed from: androidx.core.graphics.drawable.IconCompat$b */
    static class C0534b {
        /* renamed from: a */
        static Drawable m3090a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        /* renamed from: b */
        static Icon m3091b(Bitmap bitmap) {
            Icon createWithAdaptiveBitmap;
            createWithAdaptiveBitmap = Icon.createWithAdaptiveBitmap(bitmap);
            return createWithAdaptiveBitmap;
        }
    }

    /* renamed from: androidx.core.graphics.drawable.IconCompat$c */
    static class C0535c {
        /* renamed from: a */
        static int m3092a(Object obj) {
            int resId;
            resId = ((Icon) obj).getResId();
            return resId;
        }

        /* renamed from: b */
        static String m3093b(Object obj) {
            String resPackage;
            resPackage = ((Icon) obj).getResPackage();
            return resPackage;
        }

        /* renamed from: c */
        static int m3094c(Object obj) {
            int type;
            type = ((Icon) obj).getType();
            return type;
        }

        /* renamed from: d */
        static Uri m3095d(Object obj) {
            Uri uri;
            uri = ((Icon) obj).getUri();
            return uri;
        }
    }

    /* renamed from: androidx.core.graphics.drawable.IconCompat$d */
    static class C0536d {
        /* renamed from: a */
        static Icon m3096a(Uri uri) {
            Icon createWithAdaptiveBitmapContentUri;
            createWithAdaptiveBitmapContentUri = Icon.createWithAdaptiveBitmapContentUri(uri);
            return createWithAdaptiveBitmapContentUri;
        }
    }

    /* renamed from: a */
    static Bitmap m3077a(Bitmap bitmap, boolean z5) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f6 = min;
        float f7 = 0.5f * f6;
        float f8 = 0.9166667f * f7;
        if (z5) {
            float f9 = 0.010416667f * f6;
            paint.setColor(0);
            paint.setShadowLayer(f9, 0.0f, f6 * 0.020833334f, 1023410176);
            canvas.drawCircle(f7, f7, f8, paint);
            paint.setShadowLayer(f9, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f7, f7, f8, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2.0f, (-(bitmap.getHeight() - min)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f7, f7, f8, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    /* renamed from: h */
    private static String m3078h(int i6) {
        switch (i6) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    /* renamed from: b */
    public int m3079b() {
        int i6 = this.f3179a;
        if (i6 == -1 && Build.VERSION.SDK_INT >= 23) {
            return C0533a.m3085a(this.f3180b);
        }
        if (i6 == 2) {
            return this.f3183e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    /* renamed from: c */
    public String m3080c() {
        int i6 = this.f3179a;
        if (i6 == -1 && Build.VERSION.SDK_INT >= 23) {
            return C0533a.m3086b(this.f3180b);
        }
        if (i6 == 2) {
            String str = this.f3188j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f3180b).split(":", -1)[0] : this.f3188j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    /* renamed from: d */
    public Uri m3081d() {
        int i6 = this.f3179a;
        if (i6 == -1 && Build.VERSION.SDK_INT >= 23) {
            return C0533a.m3087c(this.f3180b);
        }
        if (i6 == 4 || i6 == 6) {
            return Uri.parse((String) this.f3180b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* renamed from: e */
    public InputStream m3082e(Context context) {
        StringBuilder sb;
        String str;
        Uri m3081d = m3081d();
        String scheme = m3081d.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(m3081d);
            } catch (Exception e6) {
                e = e6;
                sb = new StringBuilder();
                str = "Unable to load image from URI: ";
            }
        } else {
            try {
                return new FileInputStream(new File((String) this.f3180b));
            } catch (FileNotFoundException e7) {
                e = e7;
                sb = new StringBuilder();
                str = "Unable to load image from path: ";
            }
        }
        sb.append(str);
        sb.append(m3081d);
        Log.w("IconCompat", sb.toString(), e);
        return null;
    }

    /* renamed from: f */
    public void m3083f() {
        Parcelable parcelable;
        this.f3186h = PorterDuff.Mode.valueOf(this.f3187i);
        switch (this.f3179a) {
            case -1:
                parcelable = this.f3182d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                break;
            case 0:
            default:
                return;
            case 1:
            case 5:
                parcelable = this.f3182d;
                if (parcelable == null) {
                    byte[] bArr = this.f3181c;
                    this.f3180b = bArr;
                    this.f3179a = 3;
                    this.f3183e = 0;
                    this.f3184f = bArr.length;
                    return;
                }
                break;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f3181c, Charset.forName("UTF-16"));
                this.f3180b = str;
                if (this.f3179a == 2 && this.f3188j == null) {
                    this.f3188j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f3180b = this.f3181c;
                return;
        }
        this.f3180b = parcelable;
    }

    /* renamed from: g */
    public void m3084g(boolean z5) {
        this.f3187i = this.f3186h.name();
        switch (this.f3179a) {
            case -1:
                if (z5) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                break;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (z5) {
                    Bitmap bitmap = (Bitmap) this.f3180b;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.f3181c = byteArrayOutputStream.toByteArray();
                    return;
                }
                break;
            case 2:
                this.f3181c = ((String) this.f3180b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f3181c = (byte[]) this.f3180b;
                return;
            case 4:
            case 6:
                this.f3181c = this.f3180b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
        this.f3182d = (Parcelable) this.f3180b;
    }

    public String toString() {
        int height;
        if (this.f3179a == -1) {
            return String.valueOf(this.f3180b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(m3078h(this.f3179a));
        switch (this.f3179a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f3180b).getWidth());
                sb.append("x");
                height = ((Bitmap) this.f3180b).getHeight();
                sb.append(height);
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f3188j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m3079b())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f3183e);
                if (this.f3184f != 0) {
                    sb.append(" off=");
                    height = this.f3184f;
                    sb.append(height);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f3180b);
                break;
        }
        if (this.f3185g != null) {
            sb.append(" tint=");
            sb.append(this.f3185g);
        }
        if (this.f3186h != f3178k) {
            sb.append(" mode=");
            sb.append(this.f3186h);
        }
        sb.append(")");
        return sb.toString();
    }
}
