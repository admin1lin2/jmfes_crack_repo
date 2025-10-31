package p018c3;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.core.graphics.C0525a;

/* renamed from: c3.a */
/* loaded from: classes.dex */
public class C1380a {

    /* renamed from: i */
    private static final int[] f6120i = new int[3];

    /* renamed from: j */
    private static final float[] f6121j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k */
    private static final int[] f6122k = new int[4];

    /* renamed from: l */
    private static final float[] f6123l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a */
    private final Paint f6124a;

    /* renamed from: b */
    private final Paint f6125b;

    /* renamed from: c */
    private final Paint f6126c;

    /* renamed from: d */
    private int f6127d;

    /* renamed from: e */
    private int f6128e;

    /* renamed from: f */
    private int f6129f;

    /* renamed from: g */
    private final Path f6130g;

    /* renamed from: h */
    private final Paint f6131h;

    public C1380a() {
        this(-16777216);
    }

    public C1380a(int i6) {
        this.f6130g = new Path();
        Paint paint = new Paint();
        this.f6131h = paint;
        this.f6124a = new Paint();
        m7577d(i6);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f6125b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f6126c = new Paint(paint2);
    }

    /* renamed from: a */
    public void m7574a(Canvas canvas, Matrix matrix, RectF rectF, int i6, float f6, float f7) {
        boolean z5 = f7 < 0.0f;
        Path path = this.f6130g;
        if (z5) {
            int[] iArr = f6122k;
            iArr[0] = 0;
            iArr[1] = this.f6129f;
            iArr[2] = this.f6128e;
            iArr[3] = this.f6127d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f6, f7);
            path.close();
            float f8 = -i6;
            rectF.inset(f8, f8);
            int[] iArr2 = f6122k;
            iArr2[0] = 0;
            iArr2[1] = this.f6127d;
            iArr2[2] = this.f6128e;
            iArr2[3] = this.f6129f;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f9 = 1.0f - (i6 / width);
        float[] fArr = f6123l;
        fArr[1] = f9;
        fArr[2] = ((1.0f - f9) / 2.0f) + f9;
        this.f6125b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, f6122k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z5) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f6131h);
        }
        canvas.drawArc(rectF, f6, f7, true, this.f6125b);
        canvas.restore();
    }

    /* renamed from: b */
    public void m7575b(Canvas canvas, Matrix matrix, RectF rectF, int i6) {
        rectF.bottom += i6;
        rectF.offset(0.0f, -i6);
        int[] iArr = f6120i;
        iArr[0] = this.f6129f;
        iArr[1] = this.f6128e;
        iArr[2] = this.f6127d;
        Paint paint = this.f6126c;
        float f6 = rectF.left;
        paint.setShader(new LinearGradient(f6, rectF.top, f6, rectF.bottom, iArr, f6121j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f6126c);
        canvas.restore();
    }

    /* renamed from: c */
    public Paint m7576c() {
        return this.f6124a;
    }

    /* renamed from: d */
    public void m7577d(int i6) {
        this.f6127d = C0525a.m3059k(i6, 68);
        this.f6128e = C0525a.m3059k(i6, 20);
        this.f6129f = C0525a.m3059k(i6, 0);
        this.f6124a.setColor(this.f6127d);
    }
}
