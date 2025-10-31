package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.e2 */
/* loaded from: classes.dex */
class C0280e2 {

    /* renamed from: a */
    private int f1382a = 0;

    /* renamed from: b */
    private int f1383b = 0;

    /* renamed from: c */
    private int f1384c = Integer.MIN_VALUE;

    /* renamed from: d */
    private int f1385d = Integer.MIN_VALUE;

    /* renamed from: e */
    private int f1386e = 0;

    /* renamed from: f */
    private int f1387f = 0;

    /* renamed from: g */
    private boolean f1388g = false;

    /* renamed from: h */
    private boolean f1389h = false;

    C0280e2() {
    }

    /* renamed from: a */
    public int m1198a() {
        return this.f1388g ? this.f1382a : this.f1383b;
    }

    /* renamed from: b */
    public int m1199b() {
        return this.f1382a;
    }

    /* renamed from: c */
    public int m1200c() {
        return this.f1383b;
    }

    /* renamed from: d */
    public int m1201d() {
        return this.f1388g ? this.f1383b : this.f1382a;
    }

    /* renamed from: e */
    public void m1202e(int i6, int i7) {
        this.f1389h = false;
        if (i6 != Integer.MIN_VALUE) {
            this.f1386e = i6;
            this.f1382a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f1387f = i7;
            this.f1383b = i7;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001a, code lost:
    
        if (r2 != Integer.MIN_VALUE) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0028, code lost:
    
        if (r2 != Integer.MIN_VALUE) goto L25;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1203f(boolean r2) {
        /*
            r1 = this;
            boolean r0 = r1.f1388g
            if (r2 != r0) goto L5
            return
        L5:
            r1.f1388g = r2
            boolean r0 = r1.f1389h
            if (r0 == 0) goto L2b
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == 0) goto L1d
            int r2 = r1.f1385d
            if (r2 == r0) goto L14
            goto L16
        L14:
            int r2 = r1.f1386e
        L16:
            r1.f1382a = r2
            int r2 = r1.f1384c
            if (r2 == r0) goto L2f
            goto L31
        L1d:
            int r2 = r1.f1384c
            if (r2 == r0) goto L22
            goto L24
        L22:
            int r2 = r1.f1386e
        L24:
            r1.f1382a = r2
            int r2 = r1.f1385d
            if (r2 == r0) goto L2f
            goto L31
        L2b:
            int r2 = r1.f1386e
            r1.f1382a = r2
        L2f:
            int r2 = r1.f1387f
        L31:
            r1.f1383b = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0280e2.m1203f(boolean):void");
    }

    /* renamed from: g */
    public void m1204g(int i6, int i7) {
        this.f1384c = i6;
        this.f1385d = i7;
        this.f1389h = true;
        if (this.f1388g) {
            if (i7 != Integer.MIN_VALUE) {
                this.f1382a = i7;
            }
            if (i6 != Integer.MIN_VALUE) {
                this.f1383b = i6;
                return;
            }
            return;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f1382a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f1383b = i7;
        }
    }
}
