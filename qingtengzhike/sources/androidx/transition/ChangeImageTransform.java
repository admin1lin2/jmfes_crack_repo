package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.transition.C1228s;
import java.util.Map;

/* loaded from: classes.dex */
public class ChangeImageTransform extends Transition {

    /* renamed from: N */
    private static final String[] f5391N = {"android:changeImageTransform:matrix", "android:changeImageTransform:bounds"};

    /* renamed from: O */
    private static final TypeEvaluator<Matrix> f5392O = new C1169a();

    /* renamed from: P */
    private static final Property<ImageView, Matrix> f5393P = new C1170b(Matrix.class, "animatedTransform");

    /* renamed from: androidx.transition.ChangeImageTransform$a */
    class C1169a implements TypeEvaluator<Matrix> {
        C1169a() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f6, Matrix matrix, Matrix matrix2) {
            return null;
        }
    }

    /* renamed from: androidx.transition.ChangeImageTransform$b */
    class C1170b extends Property<ImageView, Matrix> {
        C1170b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix get(ImageView imageView) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ImageView imageView, Matrix matrix) {
            C1218j.m7003a(imageView, matrix);
        }
    }

    /* renamed from: androidx.transition.ChangeImageTransform$c */
    static /* synthetic */ class C1171c {

        /* renamed from: a */
        static final /* synthetic */ int[] f5394a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f5394a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5394a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ChangeImageTransform() {
    }

    public ChangeImageTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: i0 */
    private void m6828i0(C1229t c1229t) {
        View view = c1229t.f5597b;
        if ((view instanceof ImageView) && view.getVisibility() == 0) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() == null) {
                return;
            }
            Map<String, Object> map = c1229t.f5596a;
            map.put("android:changeImageTransform:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            map.put("android:changeImageTransform:matrix", m6830k0(imageView));
        }
    }

    /* renamed from: j0 */
    private static Matrix m6829j0(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        float width = imageView.getWidth();
        float f6 = intrinsicWidth;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float height = imageView.getHeight();
        float f7 = intrinsicHeight;
        float max = Math.max(width / f6, height / f7);
        int round = Math.round((width - (f6 * max)) / 2.0f);
        int round2 = Math.round((height - (f7 * max)) / 2.0f);
        Matrix matrix = new Matrix();
        matrix.postScale(max, max);
        matrix.postTranslate(round, round2);
        return matrix;
    }

    /* renamed from: k0 */
    private static Matrix m6830k0(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return new Matrix(imageView.getImageMatrix());
        }
        int i6 = C1171c.f5394a[imageView.getScaleType().ordinal()];
        return i6 != 1 ? i6 != 2 ? new Matrix(imageView.getImageMatrix()) : m6829j0(imageView) : m6833n0(imageView);
    }

    /* renamed from: l0 */
    private ObjectAnimator m6831l0(ImageView imageView, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) f5393P, (TypeEvaluator) new C1228s.a(), (Object[]) new Matrix[]{matrix, matrix2});
    }

    /* renamed from: m0 */
    private ObjectAnimator m6832m0(ImageView imageView) {
        Property<ImageView, Matrix> property = f5393P;
        TypeEvaluator<Matrix> typeEvaluator = f5392O;
        Matrix matrix = C1220k.f5568a;
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) property, (TypeEvaluator) typeEvaluator, (Object[]) new Matrix[]{matrix, matrix});
    }

    /* renamed from: n0 */
    private static Matrix m6833n0(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        Matrix matrix = new Matrix();
        matrix.postScale(imageView.getWidth() / drawable.getIntrinsicWidth(), imageView.getHeight() / drawable.getIntrinsicHeight());
        return matrix;
    }

    @Override // androidx.transition.Transition
    /* renamed from: G */
    public String[] mo6803G() {
        return f5391N;
    }

    @Override // androidx.transition.Transition
    /* renamed from: i */
    public void mo6804i(C1229t c1229t) {
        m6828i0(c1229t);
    }

    @Override // androidx.transition.Transition
    /* renamed from: l */
    public void mo6806l(C1229t c1229t) {
        m6828i0(c1229t);
    }

    @Override // androidx.transition.Transition
    /* renamed from: p */
    public Animator mo6807p(ViewGroup viewGroup, C1229t c1229t, C1229t c1229t2) {
        if (c1229t == null || c1229t2 == null) {
            return null;
        }
        Rect rect = (Rect) c1229t.f5596a.get("android:changeImageTransform:bounds");
        Rect rect2 = (Rect) c1229t2.f5596a.get("android:changeImageTransform:bounds");
        if (rect == null || rect2 == null) {
            return null;
        }
        Matrix matrix = (Matrix) c1229t.f5596a.get("android:changeImageTransform:matrix");
        Matrix matrix2 = (Matrix) c1229t2.f5596a.get("android:changeImageTransform:matrix");
        boolean z5 = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
        if (rect.equals(rect2) && z5) {
            return null;
        }
        ImageView imageView = (ImageView) c1229t2.f5597b;
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return m6832m0(imageView);
        }
        if (matrix == null) {
            matrix = C1220k.f5568a;
        }
        if (matrix2 == null) {
            matrix2 = C1220k.f5568a;
        }
        f5393P.set(imageView, matrix);
        return m6831l0(imageView, matrix, matrix2);
    }
}
