package p121r1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.vectordrawable.graphics.drawable.AbstractC1237b;
import com.bumptech.glide.ComponentCallbacks2C1388b;
import java.nio.ByteBuffer;
import java.util.List;
import p038f1.InterfaceC2434a;
import p045g1.InterfaceC2473g;
import p121r1.C3297g;
import p169z1.C3505j;

/* renamed from: r1.c */
/* loaded from: classes.dex */
public class C3293c extends Drawable implements C3297g.b, Animatable {

    /* renamed from: c */
    private final a f14115c;

    /* renamed from: f */
    private boolean f14116f;

    /* renamed from: g */
    private boolean f14117g;

    /* renamed from: h */
    private boolean f14118h;

    /* renamed from: i */
    private boolean f14119i;

    /* renamed from: j */
    private int f14120j;

    /* renamed from: k */
    private int f14121k;

    /* renamed from: l */
    private boolean f14122l;

    /* renamed from: m */
    private Paint f14123m;

    /* renamed from: n */
    private Rect f14124n;

    /* renamed from: o */
    private List<AbstractC1237b> f14125o;

    /* renamed from: r1.c$a */
    static final class a extends Drawable.ConstantState {

        /* renamed from: a */
        final C3297g f14126a;

        a(C3297g c3297g) {
            this.f14126a = c3297g;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C3293c(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }
    }

    public C3293c(Context context, InterfaceC2434a interfaceC2434a, InterfaceC2473g<Bitmap> interfaceC2473g, int i6, int i7, Bitmap bitmap) {
        this(new a(new C3297g(ComponentCallbacks2C1388b.m7647c(context), interfaceC2434a, i6, i7, interfaceC2473g, bitmap)));
    }

    C3293c(a aVar) {
        this.f14119i = true;
        this.f14121k = -1;
        this.f14115c = (a) C3505j.m17337d(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private Drawable.Callback m16578b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    /* renamed from: d */
    private Rect m16579d() {
        if (this.f14124n == null) {
            this.f14124n = new Rect();
        }
        return this.f14124n;
    }

    /* renamed from: h */
    private Paint m16580h() {
        if (this.f14123m == null) {
            this.f14123m = new Paint(2);
        }
        return this.f14123m;
    }

    /* renamed from: j */
    private void m16581j() {
        List<AbstractC1237b> list = this.f14125o;
        if (list != null) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.f14125o.get(i6).mo7029b(this);
            }
        }
    }

    /* renamed from: l */
    private void m16582l() {
        this.f14120j = 0;
    }

    /* renamed from: n */
    private void m16583n() {
        C3505j.m17334a(!this.f14118h, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f14115c.f14126a.m16605f() != 1) {
            if (this.f14116f) {
                return;
            }
            this.f14116f = true;
            this.f14115c.f14126a.m16611r(this);
        }
        invalidateSelf();
    }

    /* renamed from: o */
    private void m16584o() {
        this.f14116f = false;
        this.f14115c.f14126a.m16612s(this);
    }

    @Override // p121r1.C3297g.b
    /* renamed from: a */
    public void mo16585a() {
        if (m16578b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m16589g() == m16588f() - 1) {
            this.f14120j++;
        }
        int i6 = this.f14121k;
        if (i6 == -1 || this.f14120j < i6) {
            return;
        }
        m16581j();
        stop();
    }

    /* renamed from: c */
    public ByteBuffer m16586c() {
        return this.f14115c.f14126a.m16601b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f14118h) {
            return;
        }
        if (this.f14122l) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m16579d());
            this.f14122l = false;
        }
        canvas.drawBitmap(this.f14115c.f14126a.m16602c(), (Rect) null, m16579d(), m16580h());
    }

    /* renamed from: e */
    public Bitmap m16587e() {
        return this.f14115c.f14126a.m16604e();
    }

    /* renamed from: f */
    public int m16588f() {
        return this.f14115c.f14126a.m16605f();
    }

    /* renamed from: g */
    public int m16589g() {
        return this.f14115c.f14126a.m16603d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f14115c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f14115c.f14126a.m16606h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f14115c.f14126a.m16608k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    /* renamed from: i */
    public int m16590i() {
        return this.f14115c.f14126a.m16607j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f14116f;
    }

    /* renamed from: k */
    public void m16591k() {
        this.f14118h = true;
        this.f14115c.f14126a.m16600a();
    }

    /* renamed from: m */
    public void m16592m(InterfaceC2473g<Bitmap> interfaceC2473g, Bitmap bitmap) {
        this.f14115c.f14126a.m16610o(interfaceC2473g, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f14122l = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        m16580h().setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m16580h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        C3505j.m17334a(!this.f14118h, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f14119i = z5;
        if (!z5) {
            m16584o();
        } else if (this.f14117g) {
            m16583n();
        }
        return super.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f14117g = true;
        m16582l();
        if (this.f14119i) {
            m16583n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f14117g = false;
        m16584o();
    }
}
