package p095n2;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

/* renamed from: n2.g */
/* loaded from: classes.dex */
public class C3013g extends Property<ImageView, Matrix> {

    /* renamed from: a */
    private final Matrix f13153a;

    public C3013g() {
        super(Matrix.class, "imageMatrixProperty");
        this.f13153a = new Matrix();
    }

    @Override // android.util.Property
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Matrix get(ImageView imageView) {
        this.f13153a.set(imageView.getImageMatrix());
        return this.f13153a;
    }

    @Override // android.util.Property
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(ImageView imageView, Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }
}
