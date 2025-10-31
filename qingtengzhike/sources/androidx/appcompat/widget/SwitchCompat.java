package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import androidx.core.widget.C0828t;
import androidx.emoji2.text.C0852e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import p014c.C1358a;
import p014c.C1365h;
import p014c.C1367j;
import p022d.C2348a;
import p043g.C2464a;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: W */
    private static final Property<SwitchCompat, Float> f1242W = new C0251a(Float.class, "thumbPos");

    /* renamed from: a0 */
    private static final int[] f1243a0 = {R.attr.state_checked};

    /* renamed from: A */
    private float f1244A;

    /* renamed from: B */
    private VelocityTracker f1245B;

    /* renamed from: C */
    private int f1246C;

    /* renamed from: D */
    float f1247D;

    /* renamed from: E */
    private int f1248E;

    /* renamed from: F */
    private int f1249F;

    /* renamed from: G */
    private int f1250G;

    /* renamed from: H */
    private int f1251H;

    /* renamed from: I */
    private int f1252I;

    /* renamed from: J */
    private int f1253J;

    /* renamed from: K */
    private int f1254K;

    /* renamed from: L */
    private boolean f1255L;

    /* renamed from: M */
    private final TextPaint f1256M;

    /* renamed from: N */
    private ColorStateList f1257N;

    /* renamed from: O */
    private Layout f1258O;

    /* renamed from: P */
    private Layout f1259P;

    /* renamed from: Q */
    private TransformationMethod f1260Q;

    /* renamed from: R */
    ObjectAnimator f1261R;

    /* renamed from: S */
    private final C0318o0 f1262S;

    /* renamed from: T */
    private C0293i f1263T;

    /* renamed from: U */
    private C0253c f1264U;

    /* renamed from: V */
    private final Rect f1265V;

    /* renamed from: c */
    private Drawable f1266c;

    /* renamed from: f */
    private ColorStateList f1267f;

    /* renamed from: g */
    private PorterDuff.Mode f1268g;

    /* renamed from: h */
    private boolean f1269h;

    /* renamed from: i */
    private boolean f1270i;

    /* renamed from: j */
    private Drawable f1271j;

    /* renamed from: k */
    private ColorStateList f1272k;

    /* renamed from: l */
    private PorterDuff.Mode f1273l;

    /* renamed from: m */
    private boolean f1274m;

    /* renamed from: n */
    private boolean f1275n;

    /* renamed from: o */
    private int f1276o;

    /* renamed from: p */
    private int f1277p;

    /* renamed from: q */
    private int f1278q;

    /* renamed from: r */
    private boolean f1279r;

    /* renamed from: s */
    private CharSequence f1280s;

    /* renamed from: t */
    private CharSequence f1281t;

    /* renamed from: u */
    private CharSequence f1282u;

    /* renamed from: v */
    private CharSequence f1283v;

    /* renamed from: w */
    private boolean f1284w;

    /* renamed from: x */
    private int f1285x;

    /* renamed from: y */
    private int f1286y;

    /* renamed from: z */
    private float f1287z;

    /* renamed from: androidx.appcompat.widget.SwitchCompat$a */
    class C0251a extends Property<SwitchCompat, Float> {
        C0251a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f1247D);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f6) {
            switchCompat.setThumbPosition(f6.floatValue());
        }
    }

    /* renamed from: androidx.appcompat.widget.SwitchCompat$b */
    static class C0252b {
        /* renamed from: a */
        static void m1075a(ObjectAnimator objectAnimator, boolean z5) {
            objectAnimator.setAutoCancel(z5);
        }
    }

    /* renamed from: androidx.appcompat.widget.SwitchCompat$c */
    static class C0253c extends C0852e.e {

        /* renamed from: a */
        private final Reference<SwitchCompat> f1288a;

        C0253c(SwitchCompat switchCompat) {
            this.f1288a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.C0852e.e
        /* renamed from: a */
        public void mo1076a(Throwable th) {
            SwitchCompat switchCompat = this.f1288a.get();
            if (switchCompat != null) {
                switchCompat.m1072j();
            }
        }

        @Override // androidx.emoji2.text.C0852e.e
        /* renamed from: b */
        public void mo1077b() {
            SwitchCompat switchCompat = this.f1288a.get();
            if (switchCompat != null) {
                switchCompat.m1072j();
            }
        }
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1358a.switchStyle);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1267f = null;
        this.f1268g = null;
        this.f1269h = false;
        this.f1270i = false;
        this.f1272k = null;
        this.f1273l = null;
        this.f1274m = false;
        this.f1275n = false;
        this.f1245B = VelocityTracker.obtain();
        this.f1255L = true;
        this.f1265V = new Rect();
        C0292h2.m1272a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f1256M = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = C1367j.SwitchCompat;
        C0312m2 m1332v = C0312m2.m1332v(context, attributeSet, iArr, i6, 0);
        C0664b1.m3634s0(this, context, iArr, attributeSet, m1332v.m1350r(), i6, 0);
        Drawable m1339g = m1332v.m1339g(C1367j.SwitchCompat_android_thumb);
        this.f1266c = m1339g;
        if (m1339g != null) {
            m1339g.setCallback(this);
        }
        Drawable m1339g2 = m1332v.m1339g(C1367j.SwitchCompat_track);
        this.f1271j = m1339g2;
        if (m1339g2 != null) {
            m1339g2.setCallback(this);
        }
        setTextOnInternal(m1332v.m1348p(C1367j.SwitchCompat_android_textOn));
        setTextOffInternal(m1332v.m1348p(C1367j.SwitchCompat_android_textOff));
        this.f1284w = m1332v.m1333a(C1367j.SwitchCompat_showText, true);
        this.f1276o = m1332v.m1338f(C1367j.SwitchCompat_thumbTextPadding, 0);
        this.f1277p = m1332v.m1338f(C1367j.SwitchCompat_switchMinWidth, 0);
        this.f1278q = m1332v.m1338f(C1367j.SwitchCompat_switchPadding, 0);
        this.f1279r = m1332v.m1333a(C1367j.SwitchCompat_splitTrack, false);
        ColorStateList m1335c = m1332v.m1335c(C1367j.SwitchCompat_thumbTint);
        if (m1335c != null) {
            this.f1267f = m1335c;
            this.f1269h = true;
        }
        PorterDuff.Mode m1420e = C0327q1.m1420e(m1332v.m1343k(C1367j.SwitchCompat_thumbTintMode, -1), null);
        if (this.f1268g != m1420e) {
            this.f1268g = m1420e;
            this.f1270i = true;
        }
        if (this.f1269h || this.f1270i) {
            m1059b();
        }
        ColorStateList m1335c2 = m1332v.m1335c(C1367j.SwitchCompat_trackTint);
        if (m1335c2 != null) {
            this.f1272k = m1335c2;
            this.f1274m = true;
        }
        PorterDuff.Mode m1420e2 = C0327q1.m1420e(m1332v.m1343k(C1367j.SwitchCompat_trackTintMode, -1), null);
        if (this.f1273l != m1420e2) {
            this.f1273l = m1420e2;
            this.f1275n = true;
        }
        if (this.f1274m || this.f1275n) {
            m1060c();
        }
        int m1346n = m1332v.m1346n(C1367j.SwitchCompat_switchTextAppearance, 0);
        if (m1346n != 0) {
            setSwitchTextAppearance(context, m1346n);
        }
        C0318o0 c0318o0 = new C0318o0(this);
        this.f1262S = c0318o0;
        c0318o0.m1376m(attributeSet, i6);
        m1332v.m1352w();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f1286y = viewConfiguration.getScaledTouchSlop();
        this.f1246C = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().m1280c(attributeSet, i6);
        refreshDrawableState();
        setChecked(isChecked());
    }

    /* renamed from: a */
    private void m1058a(boolean z5) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f1242W, z5 ? 1.0f : 0.0f);
        this.f1261R = ofFloat;
        ofFloat.setDuration(250L);
        C0252b.m1075a(this.f1261R, true);
        this.f1261R.start();
    }

    /* renamed from: b */
    private void m1059b() {
        Drawable drawable = this.f1266c;
        if (drawable != null) {
            if (this.f1269h || this.f1270i) {
                Drawable mutate = C0537a.m3114r(drawable).mutate();
                this.f1266c = mutate;
                if (this.f1269h) {
                    C0537a.m3111o(mutate, this.f1267f);
                }
                if (this.f1270i) {
                    C0537a.m3112p(this.f1266c, this.f1268g);
                }
                if (this.f1266c.isStateful()) {
                    this.f1266c.setState(getDrawableState());
                }
            }
        }
    }

    /* renamed from: c */
    private void m1060c() {
        Drawable drawable = this.f1271j;
        if (drawable != null) {
            if (this.f1274m || this.f1275n) {
                Drawable mutate = C0537a.m3114r(drawable).mutate();
                this.f1271j = mutate;
                if (this.f1274m) {
                    C0537a.m3111o(mutate, this.f1272k);
                }
                if (this.f1275n) {
                    C0537a.m3112p(this.f1271j, this.f1273l);
                }
                if (this.f1271j.isStateful()) {
                    this.f1271j.setState(getDrawableState());
                }
            }
        }
    }

    /* renamed from: d */
    private void m1061d() {
        ObjectAnimator objectAnimator = this.f1261R;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* renamed from: e */
    private void m1062e(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        super.onTouchEvent(obtain);
        obtain.recycle();
    }

    /* renamed from: f */
    private static float m1063f(float f6, float f7, float f8) {
        return f6 < f7 ? f7 : f6 > f8 ? f8 : f6;
    }

    /* renamed from: g */
    private CharSequence m1064g(CharSequence charSequence) {
        TransformationMethod m1283f = getEmojiTextViewHelper().m1283f(this.f1260Q);
        return m1283f != null ? m1283f.getTransformation(charSequence, this) : charSequence;
    }

    private C0293i getEmojiTextViewHelper() {
        if (this.f1263T == null) {
            this.f1263T = new C0293i(this);
        }
        return this.f1263T;
    }

    private boolean getTargetCheckedState() {
        return this.f1247D > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((C0352w2.m1512b(this) ? 1.0f - this.f1247D : this.f1247D) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f1271j;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f1265V;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f1266c;
        Rect m1419d = drawable2 != null ? C0327q1.m1419d(drawable2) : C0327q1.f1511c;
        return ((((this.f1248E - this.f1250G) - rect.left) - rect.right) - m1419d.left) - m1419d.right;
    }

    /* renamed from: h */
    private boolean m1065h(float f6, float f7) {
        if (this.f1266c == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f1266c.getPadding(this.f1265V);
        int i6 = this.f1252I;
        int i7 = this.f1286y;
        int i8 = i6 - i7;
        int i9 = (this.f1251H + thumbOffset) - i7;
        int i10 = this.f1250G + i9;
        Rect rect = this.f1265V;
        return f6 > ((float) i9) && f6 < ((float) (((i10 + rect.left) + rect.right) + i7)) && f7 > ((float) i8) && f7 < ((float) (this.f1254K + i7));
    }

    /* renamed from: i */
    private Layout m1066i(CharSequence charSequence) {
        return new StaticLayout(charSequence, this.f1256M, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, r2)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    /* renamed from: k */
    private void m1067k() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence = this.f1282u;
            if (charSequence == null) {
                charSequence = getResources().getString(C1365h.abc_capital_off);
            }
            C0664b1.m3578O0(this, charSequence);
        }
    }

    /* renamed from: l */
    private void m1068l() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence = this.f1280s;
            if (charSequence == null) {
                charSequence = getResources().getString(C1365h.abc_capital_on);
            }
            C0664b1.m3578O0(this, charSequence);
        }
    }

    /* renamed from: m */
    private void m1069m(int i6, int i7) {
        setSwitchTypeface(i6 != 1 ? i6 != 2 ? i6 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF, i7);
    }

    /* renamed from: n */
    private void m1070n() {
        if (this.f1264U == null && this.f1263T.m1279b() && C0852e.m4433h()) {
            C0852e m4429b = C0852e.m4429b();
            int m4437d = m4429b.m4437d();
            if (m4437d == 3 || m4437d == 0) {
                C0253c c0253c = new C0253c(this);
                this.f1264U = c0253c;
                m4429b.m4446s(c0253c);
            }
        }
    }

    /* renamed from: o */
    private void m1071o(MotionEvent motionEvent) {
        this.f1285x = 0;
        boolean z5 = true;
        boolean z6 = motionEvent.getAction() == 1 && isEnabled();
        boolean isChecked = isChecked();
        if (z6) {
            this.f1245B.computeCurrentVelocity(1000);
            float xVelocity = this.f1245B.getXVelocity();
            if (Math.abs(xVelocity) <= this.f1246C) {
                z5 = getTargetCheckedState();
            } else if (!C0352w2.m1512b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                z5 = false;
            }
        } else {
            z5 = isChecked;
        }
        if (z5 != isChecked) {
            playSoundEffect(0);
        }
        setChecked(z5);
        m1062e(motionEvent);
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f1282u = charSequence;
        this.f1283v = m1064g(charSequence);
        this.f1259P = null;
        if (this.f1284w) {
            m1070n();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f1280s = charSequence;
        this.f1281t = m1064g(charSequence);
        this.f1258O = null;
        if (this.f1284w) {
            m1070n();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i6;
        int i7;
        Rect rect = this.f1265V;
        int i8 = this.f1251H;
        int i9 = this.f1252I;
        int i10 = this.f1253J;
        int i11 = this.f1254K;
        int thumbOffset = getThumbOffset() + i8;
        Drawable drawable = this.f1266c;
        Rect m1419d = drawable != null ? C0327q1.m1419d(drawable) : C0327q1.f1511c;
        Drawable drawable2 = this.f1271j;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i12 = rect.left;
            thumbOffset += i12;
            if (m1419d != null) {
                int i13 = m1419d.left;
                if (i13 > i12) {
                    i8 += i13 - i12;
                }
                int i14 = m1419d.top;
                int i15 = rect.top;
                i6 = i14 > i15 ? (i14 - i15) + i9 : i9;
                int i16 = m1419d.right;
                int i17 = rect.right;
                if (i16 > i17) {
                    i10 -= i16 - i17;
                }
                int i18 = m1419d.bottom;
                int i19 = rect.bottom;
                if (i18 > i19) {
                    i7 = i11 - (i18 - i19);
                    this.f1271j.setBounds(i8, i6, i10, i7);
                }
            } else {
                i6 = i9;
            }
            i7 = i11;
            this.f1271j.setBounds(i8, i6, i10, i7);
        }
        Drawable drawable3 = this.f1266c;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i20 = thumbOffset - rect.left;
            int i21 = thumbOffset + this.f1250G + rect.right;
            this.f1266c.setBounds(i20, i9, i21, i11);
            Drawable background = getBackground();
            if (background != null) {
                C0537a.m3108l(background, i20, i9, i21, i11);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f6, float f7) {
        super.drawableHotspotChanged(f6, f7);
        Drawable drawable = this.f1266c;
        if (drawable != null) {
            C0537a.m3107k(drawable, f6, f7);
        }
        Drawable drawable2 = this.f1271j;
        if (drawable2 != null) {
            C0537a.m3107k(drawable2, f6, f7);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1266c;
        boolean z5 = false;
        if (drawable != null && drawable.isStateful()) {
            z5 = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f1271j;
        if (drawable2 != null && drawable2.isStateful()) {
            z5 |= drawable2.setState(drawableState);
        }
        if (z5) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!C0352w2.m1512b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f1248E;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f1278q : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (C0352w2.m1512b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f1248E;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f1278q : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0828t.m4284q(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f1284w;
    }

    public boolean getSplitTrack() {
        return this.f1279r;
    }

    public int getSwitchMinWidth() {
        return this.f1277p;
    }

    public int getSwitchPadding() {
        return this.f1278q;
    }

    public CharSequence getTextOff() {
        return this.f1282u;
    }

    public CharSequence getTextOn() {
        return this.f1280s;
    }

    public Drawable getThumbDrawable() {
        return this.f1266c;
    }

    protected final float getThumbPosition() {
        return this.f1247D;
    }

    public int getThumbTextPadding() {
        return this.f1276o;
    }

    public ColorStateList getThumbTintList() {
        return this.f1267f;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f1268g;
    }

    public Drawable getTrackDrawable() {
        return this.f1271j;
    }

    public ColorStateList getTrackTintList() {
        return this.f1272k;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f1273l;
    }

    /* renamed from: j */
    void m1072j() {
        setTextOnInternal(this.f1280s);
        setTextOffInternal(this.f1282u);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1266c;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1271j;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f1261R;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f1261R.end();
        this.f1261R = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f1243a0);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f1265V;
        Drawable drawable = this.f1271j;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i6 = this.f1252I;
        int i7 = this.f1254K;
        int i8 = i6 + rect.top;
        int i9 = i7 - rect.bottom;
        Drawable drawable2 = this.f1266c;
        if (drawable != null) {
            if (!this.f1279r || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect m1419d = C0327q1.m1419d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += m1419d.left;
                rect.right -= m1419d.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.f1258O : this.f1259P;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f1257N;
            if (colorStateList != null) {
                this.f1256M.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f1256M.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i8 + i9) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f1280s : this.f1282u;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10;
        int width;
        int i11;
        int i12;
        int i13;
        int i14;
        super.onLayout(z5, i6, i7, i8, i9);
        int i15 = 0;
        if (this.f1266c != null) {
            Rect rect = this.f1265V;
            Drawable drawable = this.f1271j;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect m1419d = C0327q1.m1419d(this.f1266c);
            i10 = Math.max(0, m1419d.left - rect.left);
            i15 = Math.max(0, m1419d.right - rect.right);
        } else {
            i10 = 0;
        }
        if (C0352w2.m1512b(this)) {
            i11 = getPaddingLeft() + i10;
            width = ((this.f1248E + i11) - i10) - i15;
        } else {
            width = (getWidth() - getPaddingRight()) - i15;
            i11 = (width - this.f1248E) + i10 + i15;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int paddingTop = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
            i12 = this.f1249F;
            i13 = paddingTop - (i12 / 2);
        } else {
            if (gravity == 80) {
                i14 = getHeight() - getPaddingBottom();
                i13 = i14 - this.f1249F;
                this.f1251H = i11;
                this.f1252I = i13;
                this.f1254K = i14;
                this.f1253J = width;
            }
            i13 = getPaddingTop();
            i12 = this.f1249F;
        }
        i14 = i12 + i13;
        this.f1251H = i11;
        this.f1252I = i13;
        this.f1254K = i14;
        this.f1253J = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        if (this.f1284w) {
            if (this.f1258O == null) {
                this.f1258O = m1066i(this.f1281t);
            }
            if (this.f1259P == null) {
                this.f1259P = m1066i(this.f1283v);
            }
        }
        Rect rect = this.f1265V;
        Drawable drawable = this.f1266c;
        int i10 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i8 = (this.f1266c.getIntrinsicWidth() - rect.left) - rect.right;
            i9 = this.f1266c.getIntrinsicHeight();
        } else {
            i8 = 0;
            i9 = 0;
        }
        this.f1250G = Math.max(this.f1284w ? Math.max(this.f1258O.getWidth(), this.f1259P.getWidth()) + (this.f1276o * 2) : 0, i8);
        Drawable drawable2 = this.f1271j;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i10 = this.f1271j.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i11 = rect.left;
        int i12 = rect.right;
        Drawable drawable3 = this.f1266c;
        if (drawable3 != null) {
            Rect m1419d = C0327q1.m1419d(drawable3);
            i11 = Math.max(i11, m1419d.left);
            i12 = Math.max(i12, m1419d.right);
        }
        int max = this.f1255L ? Math.max(this.f1277p, (this.f1250G * 2) + i11 + i12) : this.f1277p;
        int max2 = Math.max(i10, i9);
        this.f1248E = max;
        this.f1249F = max2;
        super.onMeasure(i6, i7);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f1280s : this.f1282u;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
    
        if (r0 != 3) goto L44;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            android.view.VelocityTracker r0 = r6.f1245B
            r0.addMovement(r7)
            int r0 = r7.getActionMasked()
            r1 = 1
            if (r0 == 0) goto L9f
            r2 = 2
            if (r0 == r1) goto L8b
            if (r0 == r2) goto L16
            r3 = 3
            if (r0 == r3) goto L8b
            goto Lb9
        L16:
            int r0 = r6.f1285x
            if (r0 == r1) goto L57
            if (r0 == r2) goto L1e
            goto Lb9
        L1e:
            float r7 = r7.getX()
            int r0 = r6.getThumbScrollRange()
            float r2 = r6.f1287z
            float r2 = r7 - r2
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            if (r0 == 0) goto L32
            float r0 = (float) r0
            float r2 = r2 / r0
            goto L3d
        L32:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L39
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L3d
        L39:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
        L3d:
            boolean r0 = androidx.appcompat.widget.C0352w2.m1512b(r6)
            if (r0 == 0) goto L44
            float r2 = -r2
        L44:
            float r0 = r6.f1247D
            float r0 = r0 + r2
            float r0 = m1063f(r0, r4, r3)
            float r2 = r6.f1247D
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L56
            r6.f1287z = r7
            r6.setThumbPosition(r0)
        L56:
            return r1
        L57:
            float r0 = r7.getX()
            float r3 = r7.getY()
            float r4 = r6.f1287z
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f1286y
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L7d
            float r4 = r6.f1244A
            float r4 = r3 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f1286y
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto Lb9
        L7d:
            r6.f1285x = r2
            android.view.ViewParent r7 = r6.getParent()
            r7.requestDisallowInterceptTouchEvent(r1)
            r6.f1287z = r0
            r6.f1244A = r3
            return r1
        L8b:
            int r0 = r6.f1285x
            if (r0 != r2) goto L96
            r6.m1071o(r7)
            super.onTouchEvent(r7)
            return r1
        L96:
            r0 = 0
            r6.f1285x = r0
            android.view.VelocityTracker r0 = r6.f1245B
            r0.clear()
            goto Lb9
        L9f:
            float r0 = r7.getX()
            float r2 = r7.getY()
            boolean r3 = r6.isEnabled()
            if (r3 == 0) goto Lb9
            boolean r3 = r6.m1065h(r0, r2)
            if (r3 == 0) goto Lb9
            r6.f1285x = r1
            r6.f1287z = r0
            r6.f1244A = r2
        Lb9:
            boolean r7 = super.onTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().m1281d(z5);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z5) {
        super.setChecked(z5);
        boolean isChecked = isChecked();
        if (isChecked) {
            m1068l();
        } else {
            m1067k();
        }
        if (getWindowToken() != null && C0664b1.m3595Y(this)) {
            m1058a(isChecked);
        } else {
            m1061d();
            setThumbPosition(isChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0828t.m4285r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().m1282e(z5);
        setTextOnInternal(this.f1280s);
        setTextOffInternal(this.f1282u);
        requestLayout();
    }

    protected final void setEnforceSwitchWidth(boolean z5) {
        this.f1255L = z5;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m1278a(inputFilterArr));
    }

    public void setShowText(boolean z5) {
        if (this.f1284w != z5) {
            this.f1284w = z5;
            requestLayout();
            if (z5) {
                m1070n();
            }
        }
    }

    public void setSplitTrack(boolean z5) {
        this.f1279r = z5;
        invalidate();
    }

    public void setSwitchMinWidth(int i6) {
        this.f1277p = i6;
        requestLayout();
    }

    public void setSwitchPadding(int i6) {
        this.f1278q = i6;
        requestLayout();
    }

    public void setSwitchTextAppearance(Context context, int i6) {
        C0312m2 m1330t = C0312m2.m1330t(context, i6, C1367j.TextAppearance);
        ColorStateList m1335c = m1330t.m1335c(C1367j.TextAppearance_android_textColor);
        if (m1335c == null) {
            m1335c = getTextColors();
        }
        this.f1257N = m1335c;
        int m1338f = m1330t.m1338f(C1367j.TextAppearance_android_textSize, 0);
        if (m1338f != 0) {
            float f6 = m1338f;
            if (f6 != this.f1256M.getTextSize()) {
                this.f1256M.setTextSize(f6);
                requestLayout();
            }
        }
        m1069m(m1330t.m1343k(C1367j.TextAppearance_android_typeface, -1), m1330t.m1343k(C1367j.TextAppearance_android_textStyle, -1));
        this.f1260Q = m1330t.m1333a(C1367j.TextAppearance_textAllCaps, false) ? new C2464a(getContext()) : null;
        setTextOnInternal(this.f1280s);
        setTextOffInternal(this.f1282u);
        m1330t.m1352w();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f1256M.getTypeface() == null || this.f1256M.getTypeface().equals(typeface)) && (this.f1256M.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f1256M.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setSwitchTypeface(Typeface typeface, int i6) {
        if (i6 <= 0) {
            this.f1256M.setFakeBoldText(false);
            this.f1256M.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i6) : Typeface.create(typeface, i6);
            setSwitchTypeface(defaultFromStyle);
            int i7 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i6;
            this.f1256M.setFakeBoldText((i7 & 1) != 0);
            this.f1256M.setTextSkewX((i7 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        m1067k();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            m1068l();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1266c;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1266c = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f6) {
        this.f1247D = f6;
        invalidate();
    }

    public void setThumbResource(int i6) {
        setThumbDrawable(C2348a.m12578b(getContext(), i6));
    }

    public void setThumbTextPadding(int i6) {
        this.f1276o = i6;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f1267f = colorStateList;
        this.f1269h = true;
        m1059b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f1268g = mode;
        this.f1270i = true;
        m1059b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1271j;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1271j = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i6) {
        setTrackDrawable(C2348a.m12578b(getContext(), i6));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f1272k = colorStateList;
        this.f1274m = true;
        m1060c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f1273l = mode;
        this.f1275n = true;
        m1060c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1266c || drawable == this.f1271j;
    }
}
