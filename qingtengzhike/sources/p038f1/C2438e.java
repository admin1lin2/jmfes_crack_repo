package p038f1;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import p038f1.InterfaceC2434a;

/* renamed from: f1.e */
/* loaded from: classes.dex */
public class C2438e implements InterfaceC2434a {

    /* renamed from: u */
    private static final String f11804u = "e";

    /* renamed from: a */
    private int[] f11805a;

    /* renamed from: b */
    private final int[] f11806b;

    /* renamed from: c */
    private final InterfaceC2434a.a f11807c;

    /* renamed from: d */
    private ByteBuffer f11808d;

    /* renamed from: e */
    private byte[] f11809e;

    /* renamed from: f */
    private short[] f11810f;

    /* renamed from: g */
    private byte[] f11811g;

    /* renamed from: h */
    private byte[] f11812h;

    /* renamed from: i */
    private byte[] f11813i;

    /* renamed from: j */
    private int[] f11814j;

    /* renamed from: k */
    private int f11815k;

    /* renamed from: l */
    private C2436c f11816l;

    /* renamed from: m */
    private Bitmap f11817m;

    /* renamed from: n */
    private boolean f11818n;

    /* renamed from: o */
    private int f11819o;

    /* renamed from: p */
    private int f11820p;

    /* renamed from: q */
    private int f11821q;

    /* renamed from: r */
    private int f11822r;

    /* renamed from: s */
    private Boolean f11823s;

    /* renamed from: t */
    private Bitmap.Config f11824t;

    public C2438e(InterfaceC2434a.a aVar) {
        this.f11806b = new int[256];
        this.f11824t = Bitmap.Config.ARGB_8888;
        this.f11807c = aVar;
        this.f11816l = new C2436c();
    }

    public C2438e(InterfaceC2434a.a aVar, C2436c c2436c, ByteBuffer byteBuffer, int i6) {
        this(aVar);
        m13268q(c2436c, byteBuffer, i6);
    }

    /* renamed from: i */
    private int m13259i(int i6, int i7, int i8) {
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = i6; i14 < this.f11820p + i6; i14++) {
            byte[] bArr = this.f11813i;
            if (i14 >= bArr.length || i14 >= i7) {
                break;
            }
            int i15 = this.f11805a[bArr[i14] & 255];
            if (i15 != 0) {
                i9 += (i15 >> 24) & 255;
                i10 += (i15 >> 16) & 255;
                i11 += (i15 >> 8) & 255;
                i12 += i15 & 255;
                i13++;
            }
        }
        int i16 = i6 + i8;
        for (int i17 = i16; i17 < this.f11820p + i16; i17++) {
            byte[] bArr2 = this.f11813i;
            if (i17 >= bArr2.length || i17 >= i7) {
                break;
            }
            int i18 = this.f11805a[bArr2[i17] & 255];
            if (i18 != 0) {
                i9 += (i18 >> 24) & 255;
                i10 += (i18 >> 16) & 255;
                i11 += (i18 >> 8) & 255;
                i12 += i18 & 255;
                i13++;
            }
        }
        if (i13 == 0) {
            return 0;
        }
        return ((i9 / i13) << 24) | ((i10 / i13) << 16) | ((i11 / i13) << 8) | (i12 / i13);
    }

    /* renamed from: j */
    private void m13260j(C2435b c2435b) {
        Boolean bool;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr = this.f11814j;
        int i11 = c2435b.f11779d;
        int i12 = this.f11820p;
        int i13 = i11 / i12;
        int i14 = c2435b.f11777b / i12;
        int i15 = c2435b.f11778c / i12;
        int i16 = c2435b.f11776a / i12;
        boolean z5 = this.f11815k == 0;
        int i17 = this.f11822r;
        int i18 = this.f11821q;
        byte[] bArr = this.f11813i;
        int[] iArr2 = this.f11805a;
        Boolean bool2 = this.f11823s;
        int i19 = 8;
        int i20 = 0;
        int i21 = 0;
        int i22 = 1;
        while (true) {
            bool = bool2;
            if (i21 >= i13) {
                break;
            }
            if (c2435b.f11780e) {
                if (i20 >= i13) {
                    int i23 = i22 + 1;
                    i6 = i13;
                    if (i23 == 2) {
                        i22 = i23;
                        i20 = 4;
                    } else if (i23 != 3) {
                        i22 = i23;
                        if (i23 == 4) {
                            i20 = 1;
                            i19 = 2;
                        }
                    } else {
                        i22 = i23;
                        i20 = 2;
                        i19 = 4;
                    }
                } else {
                    i6 = i13;
                }
                i7 = i20 + i19;
            } else {
                i6 = i13;
                i7 = i20;
                i20 = i21;
            }
            int i24 = i20 + i14;
            boolean z6 = i12 == 1;
            if (i24 < i18) {
                int i25 = i24 * i17;
                int i26 = i25 + i16;
                int i27 = i26 + i15;
                int i28 = i25 + i17;
                if (i28 < i27) {
                    i27 = i28;
                }
                i8 = i7;
                int i29 = i21 * i12 * c2435b.f11778c;
                if (z6) {
                    int i30 = i26;
                    while (true) {
                        i9 = i14;
                        if (i30 >= i27) {
                            break;
                        }
                        int i31 = iArr2[bArr[i29] & 255];
                        if (i31 != 0) {
                            iArr[i30] = i31;
                        } else if (z5 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i29 += i12;
                        i30++;
                        i14 = i9;
                    }
                } else {
                    i9 = i14;
                    int i32 = ((i27 - i26) * i12) + i29;
                    int i33 = i26;
                    while (true) {
                        i10 = i15;
                        if (i33 < i27) {
                            int m13259i = m13259i(i29, i32, c2435b.f11778c);
                            if (m13259i != 0) {
                                iArr[i33] = m13259i;
                            } else if (z5 && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i29 += i12;
                            i33++;
                            i15 = i10;
                        }
                    }
                    bool2 = bool;
                    i21++;
                    i14 = i9;
                    i13 = i6;
                    i15 = i10;
                    i20 = i8;
                }
            } else {
                i8 = i7;
                i9 = i14;
            }
            i10 = i15;
            bool2 = bool;
            i21++;
            i14 = i9;
            i13 = i6;
            i15 = i10;
            i20 = i8;
        }
        if (this.f11823s == null) {
            this.f11823s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    /* renamed from: k */
    private void m13261k(C2435b c2435b) {
        C2435b c2435b2 = c2435b;
        int[] iArr = this.f11814j;
        int i6 = c2435b2.f11779d;
        int i7 = c2435b2.f11777b;
        int i8 = c2435b2.f11778c;
        int i9 = c2435b2.f11776a;
        boolean z5 = this.f11815k == 0;
        int i10 = this.f11822r;
        byte[] bArr = this.f11813i;
        int[] iArr2 = this.f11805a;
        int i11 = 0;
        byte b6 = -1;
        while (i11 < i6) {
            int i12 = (i11 + i7) * i10;
            int i13 = i12 + i9;
            int i14 = i13 + i8;
            int i15 = i12 + i10;
            if (i15 < i14) {
                i14 = i15;
            }
            int i16 = c2435b2.f11778c * i11;
            int i17 = i13;
            while (i17 < i14) {
                byte b7 = bArr[i16];
                int i18 = i6;
                int i19 = b7 & 255;
                if (i19 != b6) {
                    int i20 = iArr2[i19];
                    if (i20 != 0) {
                        iArr[i17] = i20;
                    } else {
                        b6 = b7;
                    }
                }
                i16++;
                i17++;
                i6 = i18;
            }
            i11++;
            c2435b2 = c2435b;
        }
        Boolean bool = this.f11823s;
        this.f11823s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f11823s == null && z5 && b6 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15, types: [short] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* renamed from: l */
    private void m13262l(C2435b c2435b) {
        int i6;
        int i7;
        short s5;
        C2438e c2438e = this;
        if (c2435b != null) {
            c2438e.f11808d.position(c2435b.f11785j);
        }
        if (c2435b == null) {
            C2436c c2436c = c2438e.f11816l;
            i6 = c2436c.f11792f;
            i7 = c2436c.f11793g;
        } else {
            i6 = c2435b.f11778c;
            i7 = c2435b.f11779d;
        }
        int i8 = i6 * i7;
        byte[] bArr = c2438e.f11813i;
        if (bArr == null || bArr.length < i8) {
            c2438e.f11813i = c2438e.f11807c.mo13233c(i8);
        }
        byte[] bArr2 = c2438e.f11813i;
        if (c2438e.f11810f == null) {
            c2438e.f11810f = new short[4096];
        }
        short[] sArr = c2438e.f11810f;
        if (c2438e.f11811g == null) {
            c2438e.f11811g = new byte[4096];
        }
        byte[] bArr3 = c2438e.f11811g;
        if (c2438e.f11812h == null) {
            c2438e.f11812h = new byte[4097];
        }
        byte[] bArr4 = c2438e.f11812h;
        int m13265p = m13265p();
        int i9 = 1 << m13265p;
        int i10 = i9 + 1;
        int i11 = i9 + 2;
        int i12 = m13265p + 1;
        int i13 = (1 << i12) - 1;
        int i14 = 0;
        for (int i15 = 0; i15 < i9; i15++) {
            sArr[i15] = 0;
            bArr3[i15] = (byte) i15;
        }
        byte[] bArr5 = c2438e.f11809e;
        int i16 = i12;
        int i17 = i11;
        int i18 = i13;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = -1;
        int i25 = 0;
        int i26 = 0;
        while (true) {
            if (i14 >= i8) {
                break;
            }
            if (i19 == 0) {
                i19 = m13264o();
                if (i19 <= 0) {
                    c2438e.f11819o = 3;
                    break;
                }
                i20 = 0;
            }
            i22 += (bArr5[i20] & 255) << i21;
            i20++;
            i19--;
            int i27 = i21 + 8;
            int i28 = i17;
            int i29 = i16;
            int i30 = i24;
            int i31 = i12;
            int i32 = i25;
            while (true) {
                if (i27 < i29) {
                    i24 = i30;
                    i17 = i28;
                    i21 = i27;
                    c2438e = this;
                    i25 = i32;
                    i12 = i31;
                    i16 = i29;
                    break;
                }
                int i33 = i11;
                int i34 = i22 & i18;
                i22 >>= i29;
                i27 -= i29;
                if (i34 == i9) {
                    i18 = i13;
                    i29 = i31;
                    i28 = i33;
                    i11 = i28;
                    i30 = -1;
                } else {
                    if (i34 == i10) {
                        i21 = i27;
                        i25 = i32;
                        i17 = i28;
                        i12 = i31;
                        i11 = i33;
                        i24 = i30;
                        i16 = i29;
                        c2438e = this;
                        break;
                    }
                    if (i30 == -1) {
                        bArr2[i23] = bArr3[i34];
                        i23++;
                        i14++;
                        i30 = i34;
                        i32 = i30;
                        i11 = i33;
                        i27 = i27;
                    } else {
                        if (i34 >= i28) {
                            bArr4[i26] = (byte) i32;
                            i26++;
                            s5 = i30;
                        } else {
                            s5 = i34;
                        }
                        while (s5 >= i9) {
                            bArr4[i26] = bArr3[s5];
                            i26++;
                            s5 = sArr[s5];
                        }
                        i32 = bArr3[s5] & 255;
                        byte b6 = (byte) i32;
                        bArr2[i23] = b6;
                        while (true) {
                            i23++;
                            i14++;
                            if (i26 <= 0) {
                                break;
                            }
                            i26--;
                            bArr2[i23] = bArr4[i26];
                        }
                        byte[] bArr6 = bArr4;
                        if (i28 < 4096) {
                            sArr[i28] = (short) i30;
                            bArr3[i28] = b6;
                            i28++;
                            if ((i28 & i18) == 0 && i28 < 4096) {
                                i29++;
                                i18 += i28;
                            }
                        }
                        i30 = i34;
                        i11 = i33;
                        i27 = i27;
                        bArr4 = bArr6;
                    }
                }
            }
        }
        Arrays.fill(bArr2, i23, i8, (byte) 0);
    }

    /* renamed from: n */
    private Bitmap m13263n() {
        Boolean bool = this.f11823s;
        Bitmap mo13231a = this.f11807c.mo13231a(this.f11822r, this.f11821q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f11824t);
        mo13231a.setHasAlpha(true);
        return mo13231a;
    }

    /* renamed from: o */
    private int m13264o() {
        int m13265p = m13265p();
        if (m13265p <= 0) {
            return m13265p;
        }
        ByteBuffer byteBuffer = this.f11808d;
        byteBuffer.get(this.f11809e, 0, Math.min(m13265p, byteBuffer.remaining()));
        return m13265p;
    }

    /* renamed from: p */
    private int m13265p() {
        return this.f11808d.get() & 255;
    }

    /* renamed from: r */
    private Bitmap m13266r(C2435b c2435b, C2435b c2435b2) {
        int i6;
        int i7;
        Bitmap bitmap;
        int[] iArr = this.f11814j;
        int i8 = 0;
        if (c2435b2 == null) {
            Bitmap bitmap2 = this.f11817m;
            if (bitmap2 != null) {
                this.f11807c.mo13236f(bitmap2);
            }
            this.f11817m = null;
            Arrays.fill(iArr, 0);
        }
        if (c2435b2 != null && c2435b2.f11782g == 3 && this.f11817m == null) {
            Arrays.fill(iArr, 0);
        }
        if (c2435b2 != null && (i7 = c2435b2.f11782g) > 0) {
            if (i7 == 2) {
                if (!c2435b.f11781f) {
                    C2436c c2436c = this.f11816l;
                    int i9 = c2436c.f11798l;
                    if (c2435b.f11786k == null || c2436c.f11796j != c2435b.f11783h) {
                        i8 = i9;
                    }
                }
                int i10 = c2435b2.f11779d;
                int i11 = this.f11820p;
                int i12 = i10 / i11;
                int i13 = c2435b2.f11777b / i11;
                int i14 = c2435b2.f11778c / i11;
                int i15 = c2435b2.f11776a / i11;
                int i16 = this.f11822r;
                int i17 = (i13 * i16) + i15;
                int i18 = (i12 * i16) + i17;
                while (i17 < i18) {
                    int i19 = i17 + i14;
                    for (int i20 = i17; i20 < i19; i20++) {
                        iArr[i20] = i8;
                    }
                    i17 += this.f11822r;
                }
            } else if (i7 == 3 && (bitmap = this.f11817m) != null) {
                int i21 = this.f11822r;
                bitmap.getPixels(iArr, 0, i21, 0, 0, i21, this.f11821q);
            }
        }
        m13262l(c2435b);
        if (c2435b.f11780e || this.f11820p != 1) {
            m13260j(c2435b);
        } else {
            m13261k(c2435b);
        }
        if (this.f11818n && ((i6 = c2435b.f11782g) == 0 || i6 == 1)) {
            if (this.f11817m == null) {
                this.f11817m = m13263n();
            }
            Bitmap bitmap3 = this.f11817m;
            int i22 = this.f11822r;
            bitmap3.setPixels(iArr, 0, i22, 0, 0, i22, this.f11821q);
        }
        Bitmap m13263n = m13263n();
        int i23 = this.f11822r;
        m13263n.setPixels(iArr, 0, i23, 0, 0, i23, this.f11821q);
        return m13263n;
    }

    @Override // p038f1.InterfaceC2434a
    /* renamed from: a */
    public int mo13223a() {
        return this.f11815k;
    }

    @Override // p038f1.InterfaceC2434a
    /* renamed from: b */
    public synchronized Bitmap mo13224b() {
        if (this.f11816l.f11789c <= 0 || this.f11815k < 0) {
            String str = f11804u;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.f11816l.f11789c + ", framePointer=" + this.f11815k);
            }
            this.f11819o = 1;
        }
        int i6 = this.f11819o;
        if (i6 != 1 && i6 != 2) {
            this.f11819o = 0;
            if (this.f11809e == null) {
                this.f11809e = this.f11807c.mo13233c(255);
            }
            C2435b c2435b = this.f11816l.f11791e.get(this.f11815k);
            int i7 = this.f11815k - 1;
            C2435b c2435b2 = i7 >= 0 ? this.f11816l.f11791e.get(i7) : null;
            int[] iArr = c2435b.f11786k;
            if (iArr == null) {
                iArr = this.f11816l.f11787a;
            }
            this.f11805a = iArr;
            if (iArr == null) {
                String str2 = f11804u;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.f11815k);
                }
                this.f11819o = 1;
                return null;
            }
            if (c2435b.f11781f) {
                System.arraycopy(iArr, 0, this.f11806b, 0, iArr.length);
                int[] iArr2 = this.f11806b;
                this.f11805a = iArr2;
                iArr2[c2435b.f11783h] = 0;
                if (c2435b.f11782g == 2 && this.f11815k == 0) {
                    this.f11823s = Boolean.TRUE;
                }
            }
            return m13266r(c2435b, c2435b2);
        }
        String str3 = f11804u;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.f11819o);
        }
        return null;
    }

    @Override // p038f1.InterfaceC2434a
    /* renamed from: c */
    public void mo13225c() {
        this.f11815k = (this.f11815k + 1) % this.f11816l.f11789c;
    }

    @Override // p038f1.InterfaceC2434a
    public void clear() {
        this.f11816l = null;
        byte[] bArr = this.f11813i;
        if (bArr != null) {
            this.f11807c.mo13232b(bArr);
        }
        int[] iArr = this.f11814j;
        if (iArr != null) {
            this.f11807c.mo13234d(iArr);
        }
        Bitmap bitmap = this.f11817m;
        if (bitmap != null) {
            this.f11807c.mo13236f(bitmap);
        }
        this.f11817m = null;
        this.f11808d = null;
        this.f11823s = null;
        byte[] bArr2 = this.f11809e;
        if (bArr2 != null) {
            this.f11807c.mo13232b(bArr2);
        }
    }

    @Override // p038f1.InterfaceC2434a
    /* renamed from: d */
    public int mo13226d() {
        return this.f11816l.f11789c;
    }

    @Override // p038f1.InterfaceC2434a
    /* renamed from: e */
    public int mo13227e() {
        int i6;
        if (this.f11816l.f11789c <= 0 || (i6 = this.f11815k) < 0) {
            return 0;
        }
        return m13267m(i6);
    }

    @Override // p038f1.InterfaceC2434a
    /* renamed from: f */
    public int mo13228f() {
        return this.f11808d.limit() + this.f11813i.length + (this.f11814j.length * 4);
    }

    @Override // p038f1.InterfaceC2434a
    /* renamed from: g */
    public void mo13229g(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.f11824t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    @Override // p038f1.InterfaceC2434a
    public ByteBuffer getData() {
        return this.f11808d;
    }

    @Override // p038f1.InterfaceC2434a
    /* renamed from: h */
    public void mo13230h() {
        this.f11815k = -1;
    }

    /* renamed from: m */
    public int m13267m(int i6) {
        if (i6 >= 0) {
            C2436c c2436c = this.f11816l;
            if (i6 < c2436c.f11789c) {
                return c2436c.f11791e.get(i6).f11784i;
            }
        }
        return -1;
    }

    /* renamed from: q */
    public synchronized void m13268q(C2436c c2436c, ByteBuffer byteBuffer, int i6) {
        if (i6 <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i6);
        }
        int highestOneBit = Integer.highestOneBit(i6);
        this.f11819o = 0;
        this.f11816l = c2436c;
        this.f11815k = -1;
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f11808d = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f11808d.order(ByteOrder.LITTLE_ENDIAN);
        this.f11818n = false;
        Iterator<C2435b> it = c2436c.f11791e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().f11782g == 3) {
                this.f11818n = true;
                break;
            }
        }
        this.f11820p = highestOneBit;
        int i7 = c2436c.f11792f;
        this.f11822r = i7 / highestOneBit;
        int i8 = c2436c.f11793g;
        this.f11821q = i8 / highestOneBit;
        this.f11813i = this.f11807c.mo13233c(i7 * i8);
        this.f11814j = this.f11807c.mo13235e(this.f11822r * this.f11821q);
    }
}
