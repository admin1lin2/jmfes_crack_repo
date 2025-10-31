package com.google.android.material.circularreveal;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.circularreveal.InterfaceC1605c;
import p158x2.C3472a;

/* renamed from: com.google.android.material.circularreveal.b */
/* loaded from: classes.dex */
public class C1604b {

    /* renamed from: j */
    public static final int f7526j = 2;

    /* renamed from: a */
    private final a f7527a;

    /* renamed from: b */
    private final View f7528b;

    /* renamed from: c */
    private final Path f7529c;

    /* renamed from: d */
    private final Paint f7530d;

    /* renamed from: e */
    private final Paint f7531e;

    /* renamed from: f */
    private InterfaceC1605c.e f7532f;

    /* renamed from: g */
    private Drawable f7533g;

    /* renamed from: h */
    private boolean f7534h;

    /* renamed from: i */
    private boolean f7535i;

    /* renamed from: com.google.android.material.circularreveal.b$a */
    public interface a {
        /* renamed from: b */
        void mo9183b(Canvas canvas);

        /* renamed from: d */
        boolean mo9185d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1604b(a aVar) {
        this.f7527a = aVar;
        View view = (View) aVar;
        this.f7528b = view;
        view.setWillNotDraw(false);
        this.f7529c = new Path();
        this.f7530d = new Paint(7);
        Paint paint = new Paint(1);
        this.f7531e = paint;
        paint.setColor(0);
    }

    /* renamed from: d */
    private void m9188d(Canvas canvas) {
        if (m9192o()) {
            Rect bounds = this.f7533g.getBounds();
            float width = this.f7532f.f7540a - (bounds.width() / 2.0f);
            float height = this.f7532f.f7541b - (bounds.height() / 2.0f);
            canvas.translate(width, height);
            this.f7533g.draw(canvas);
            canvas.translate(-width, -height);
        }
    }

    /* renamed from: g */
    private float m9189g(InterfaceC1605c.e eVar) {
        return C3472a.m17077b(eVar.f7540a, eVar.f7541b, 0.0f, 0.0f, this.f7528b.getWidth(), this.f7528b.getHeight());
    }

    /* renamed from: i */
    private void m9190i() {
        if (f7526j == 1) {
            this.f7529c.rewind();
            InterfaceC1605c.e eVar = this.f7532f;
            if (eVar != null) {
                this.f7529c.addCircle(eVar.f7540a, eVar.f7541b, eVar.f7542c, Path.Direction.CW);
            }
        }
        this.f7528b.invalidate();
    }

    /* renamed from: n */
    private boolean m9191n() {
        InterfaceC1605c.e eVar = this.f7532f;
        boolean z5 = eVar == null || eVar.m9209a();
        return f7526j == 0 ? !z5 && this.f7535i : !z5;
    }

    /* renamed from: o */
    private boolean m9192o() {
        return (this.f7534h || this.f7533g == null || this.f7532f == null) ? false : true;
    }

    /* renamed from: p */
    private boolean m9193p() {
        return (this.f7534h || Color.alpha(this.f7531e.getColor()) == 0) ? false : true;
    }

    /* renamed from: a */
    public void m9194a() {
        if (f7526j == 0) {
            this.f7534h = true;
            this.f7535i = false;
            this.f7528b.buildDrawingCache();
            Bitmap drawingCache = this.f7528b.getDrawingCache();
            if (drawingCache == null && this.f7528b.getWidth() != 0 && this.f7528b.getHeight() != 0) {
                drawingCache = Bitmap.createBitmap(this.f7528b.getWidth(), this.f7528b.getHeight(), Bitmap.Config.ARGB_8888);
                this.f7528b.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                Paint paint = this.f7530d;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(drawingCache, tileMode, tileMode));
            }
            this.f7534h = false;
            this.f7535i = true;
        }
    }

    /* renamed from: b */
    public void m9195b() {
        if (f7526j == 0) {
            this.f7535i = false;
            this.f7528b.destroyDrawingCache();
            this.f7530d.setShader(null);
            this.f7528b.invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (m9193p() != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x008d, code lost:
    
        r9.drawRect(0.0f, 0.0f, r8.f7528b.getWidth(), r8.f7528b.getHeight(), r8.f7531e);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008b, code lost:
    
        if (m9193p() != false) goto L24;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m9196c(android.graphics.Canvas r9) {
        /*
            r8 = this;
            boolean r0 = r8.m9191n()
            if (r0 == 0) goto L82
            int r0 = com.google.android.material.circularreveal.C1604b.f7526j
            if (r0 == 0) goto L61
            r1 = 1
            if (r0 == r1) goto L33
            r1 = 2
            if (r0 != r1) goto L1c
            com.google.android.material.circularreveal.b$a r0 = r8.f7527a
            r0.mo9183b(r9)
            boolean r0 = r8.m9193p()
            if (r0 == 0) goto La3
            goto L8d
        L1c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unsupported strategy "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r9.<init>(r0)
            throw r9
        L33:
            int r0 = r9.save()
            android.graphics.Path r1 = r8.f7529c
            r9.clipPath(r1)
            com.google.android.material.circularreveal.b$a r1 = r8.f7527a
            r1.mo9183b(r9)
            boolean r1 = r8.m9193p()
            if (r1 == 0) goto L5d
            r3 = 0
            r4 = 0
            android.view.View r1 = r8.f7528b
            int r1 = r1.getWidth()
            float r5 = (float) r1
            android.view.View r1 = r8.f7528b
            int r1 = r1.getHeight()
            float r6 = (float) r1
            android.graphics.Paint r7 = r8.f7531e
            r2 = r9
            r2.drawRect(r3, r4, r5, r6, r7)
        L5d:
            r9.restoreToCount(r0)
            goto La3
        L61:
            com.google.android.material.circularreveal.c$e r0 = r8.f7532f
            float r1 = r0.f7540a
            float r2 = r0.f7541b
            float r0 = r0.f7542c
            android.graphics.Paint r3 = r8.f7530d
            r9.drawCircle(r1, r2, r0, r3)
            boolean r0 = r8.m9193p()
            if (r0 == 0) goto La3
            com.google.android.material.circularreveal.c$e r0 = r8.f7532f
            float r1 = r0.f7540a
            float r2 = r0.f7541b
            float r0 = r0.f7542c
            android.graphics.Paint r3 = r8.f7531e
            r9.drawCircle(r1, r2, r0, r3)
            goto La3
        L82:
            com.google.android.material.circularreveal.b$a r0 = r8.f7527a
            r0.mo9183b(r9)
            boolean r0 = r8.m9193p()
            if (r0 == 0) goto La3
        L8d:
            r2 = 0
            r3 = 0
            android.view.View r0 = r8.f7528b
            int r0 = r0.getWidth()
            float r4 = (float) r0
            android.view.View r0 = r8.f7528b
            int r0 = r0.getHeight()
            float r5 = (float) r0
            android.graphics.Paint r6 = r8.f7531e
            r1 = r9
            r1.drawRect(r2, r3, r4, r5, r6)
        La3:
            r8.m9188d(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.circularreveal.C1604b.m9196c(android.graphics.Canvas):void");
    }

    /* renamed from: e */
    public Drawable m9197e() {
        return this.f7533g;
    }

    /* renamed from: f */
    public int m9198f() {
        return this.f7531e.getColor();
    }

    /* renamed from: h */
    public InterfaceC1605c.e m9199h() {
        InterfaceC1605c.e eVar = this.f7532f;
        if (eVar == null) {
            return null;
        }
        InterfaceC1605c.e eVar2 = new InterfaceC1605c.e(eVar);
        if (eVar2.m9209a()) {
            eVar2.f7542c = m9189g(eVar2);
        }
        return eVar2;
    }

    /* renamed from: j */
    public boolean m9200j() {
        return this.f7527a.mo9185d() && !m9191n();
    }

    /* renamed from: k */
    public void m9201k(Drawable drawable) {
        this.f7533g = drawable;
        this.f7528b.invalidate();
    }

    /* renamed from: l */
    public void m9202l(int i6) {
        this.f7531e.setColor(i6);
        this.f7528b.invalidate();
    }

    /* renamed from: m */
    public void m9203m(InterfaceC1605c.e eVar) {
        if (eVar == null) {
            this.f7532f = null;
        } else {
            InterfaceC1605c.e eVar2 = this.f7532f;
            if (eVar2 == null) {
                this.f7532f = new InterfaceC1605c.e(eVar);
            } else {
                eVar2.m9211c(eVar);
            }
            if (C3472a.m17078c(eVar.f7542c, m9189g(eVar), 1.0E-4f)) {
                this.f7532f.f7542c = Float.MAX_VALUE;
            }
        }
        m9190i();
    }
}
