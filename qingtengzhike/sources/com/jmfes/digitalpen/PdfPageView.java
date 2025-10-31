package com.jmfes.digitalpen;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfRenderer;
import android.view.View;

/* loaded from: classes.dex */
public class PdfPageView extends View {

    /* renamed from: c */
    private Bitmap f10586c;

    public PdfPageView(Context context) {
        super(context);
        this.f10586c = null;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.f10586c;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        Bitmap bitmap = this.f10586c;
        if (bitmap != null) {
            setMeasuredDimension(bitmap.getWidth(), this.f10586c.getHeight());
        }
        super.onMeasure(i6, i7);
    }

    public void setPage(PdfRenderer pdfRenderer, int i6) {
        PdfRenderer.Page openPage = pdfRenderer.openPage(i6);
        Bitmap createBitmap = Bitmap.createBitmap(openPage.getWidth(), openPage.getHeight(), Bitmap.Config.ARGB_8888);
        this.f10586c = createBitmap;
        openPage.render(createBitmap, null, null, 1);
        openPage.close();
        requestLayout();
        invalidate();
    }
}
