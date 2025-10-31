package p029e;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.C0272c2;
import androidx.core.content.res.C0523n;
import androidx.core.graphics.drawable.InterfaceC0553q;
import androidx.vectordrawable.graphics.drawable.C1240e;
import androidx.vectordrawable.graphics.drawable.C1245j;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p029e.C2398b;
import p029e.C2401e;
import p036f.C2429b;
import p036f.C2430c;
import p036f.C2432e;
import p071k.C2610d;
import p071k.C2614h;

/* renamed from: e.a */
/* loaded from: classes.dex */
public class C2397a extends C2401e implements InterfaceC0553q {

    /* renamed from: s */
    private c f11609s;

    /* renamed from: t */
    private g f11610t;

    /* renamed from: u */
    private int f11611u;

    /* renamed from: v */
    private int f11612v;

    /* renamed from: w */
    private boolean f11613w;

    /* renamed from: e.a$b */
    private static class b extends g {

        /* renamed from: a */
        private final Animatable f11614a;

        b(Animatable animatable) {
            super();
            this.f11614a = animatable;
        }

        @Override // p029e.C2397a.g
        /* renamed from: c */
        public void mo13047c() {
            this.f11614a.start();
        }

        @Override // p029e.C2397a.g
        /* renamed from: d */
        public void mo13048d() {
            this.f11614a.stop();
        }
    }

    /* renamed from: e.a$c */
    static class c extends C2401e.a {

        /* renamed from: K */
        C2610d<Long> f11615K;

        /* renamed from: L */
        C2614h<Integer> f11616L;

        c(c cVar, C2397a c2397a, Resources resources) {
            super(cVar, c2397a, resources);
            C2614h<Integer> c2614h;
            if (cVar != null) {
                this.f11615K = cVar.f11615K;
                c2614h = cVar.f11616L;
            } else {
                this.f11615K = new C2610d<>();
                c2614h = new C2614h<>();
            }
            this.f11616L = c2614h;
        }

        /* renamed from: D */
        private static long m13049D(int i6, int i7) {
            return i7 | (i6 << 32);
        }

        /* renamed from: B */
        int m13050B(int[] iArr, Drawable drawable, int i6) {
            int m13107z = super.m13107z(iArr, drawable);
            this.f11616L.m13898m(m13107z, Integer.valueOf(i6));
            return m13107z;
        }

        /* renamed from: C */
        int m13051C(int i6, int i7, Drawable drawable, boolean z5) {
            int m13076a = super.m13076a(drawable);
            long m13049D = m13049D(i6, i7);
            long j6 = z5 ? 8589934592L : 0L;
            long j7 = m13076a;
            this.f11615K.m13844a(m13049D, Long.valueOf(j7 | j6));
            if (z5) {
                this.f11615K.m13844a(m13049D(i7, i6), Long.valueOf(4294967296L | j7 | j6));
            }
            return m13076a;
        }

        /* renamed from: E */
        int m13052E(int i6) {
            if (i6 < 0) {
                return 0;
            }
            return this.f11616L.m13893h(i6, 0).intValue();
        }

        /* renamed from: F */
        int m13053F(int[] iArr) {
            int m13106A = super.m13106A(iArr);
            return m13106A >= 0 ? m13106A : super.m13106A(StateSet.WILD_CARD);
        }

        /* renamed from: G */
        int m13054G(int i6, int i7) {
            return (int) this.f11615K.m13848g(m13049D(i6, i7), -1L).longValue();
        }

        /* renamed from: H */
        boolean m13055H(int i6, int i7) {
            return (this.f11615K.m13848g(m13049D(i6, i7), -1L).longValue() & 4294967296L) != 0;
        }

        /* renamed from: I */
        boolean m13056I(int i6, int i7) {
            return (this.f11615K.m13848g(m13049D(i6, i7), -1L).longValue() & 8589934592L) != 0;
        }

        @Override // p029e.C2401e.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C2397a(this, null);
        }

        @Override // p029e.C2401e.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C2397a(this, resources);
        }

        @Override // p029e.C2401e.a, p029e.C2398b.d
        /* renamed from: r */
        void mo13057r() {
            this.f11615K = this.f11615K.clone();
            this.f11616L = this.f11616L.clone();
        }
    }

    /* renamed from: e.a$d */
    private static class d extends g {

        /* renamed from: a */
        private final C1240e f11617a;

        d(C1240e c1240e) {
            super();
            this.f11617a = c1240e;
        }

        @Override // p029e.C2397a.g
        /* renamed from: c */
        public void mo13047c() {
            this.f11617a.start();
        }

        @Override // p029e.C2397a.g
        /* renamed from: d */
        public void mo13048d() {
            this.f11617a.stop();
        }
    }

    /* renamed from: e.a$e */
    private static class e extends g {

        /* renamed from: a */
        private final ObjectAnimator f11618a;

        /* renamed from: b */
        private final boolean f11619b;

        e(AnimationDrawable animationDrawable, boolean z5, boolean z6) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i6 = z5 ? numberOfFrames - 1 : 0;
            int i7 = z5 ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z5);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i6, i7);
            C2429b.m13219a(ofInt, true);
            ofInt.setDuration(fVar.m13060a());
            ofInt.setInterpolator(fVar);
            this.f11619b = z6;
            this.f11618a = ofInt;
        }

        @Override // p029e.C2397a.g
        /* renamed from: a */
        public boolean mo13058a() {
            return this.f11619b;
        }

        @Override // p029e.C2397a.g
        /* renamed from: b */
        public void mo13059b() {
            this.f11618a.reverse();
        }

        @Override // p029e.C2397a.g
        /* renamed from: c */
        public void mo13047c() {
            this.f11618a.start();
        }

        @Override // p029e.C2397a.g
        /* renamed from: d */
        public void mo13048d() {
            this.f11618a.cancel();
        }
    }

    /* renamed from: e.a$f */
    private static class f implements TimeInterpolator {

        /* renamed from: a */
        private int[] f11620a;

        /* renamed from: b */
        private int f11621b;

        /* renamed from: c */
        private int f11622c;

        f(AnimationDrawable animationDrawable, boolean z5) {
            m13061b(animationDrawable, z5);
        }

        /* renamed from: a */
        int m13060a() {
            return this.f11622c;
        }

        /* renamed from: b */
        int m13061b(AnimationDrawable animationDrawable, boolean z5) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f11621b = numberOfFrames;
            int[] iArr = this.f11620a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f11620a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f11620a;
            int i6 = 0;
            for (int i7 = 0; i7 < numberOfFrames; i7++) {
                int duration = animationDrawable.getDuration(z5 ? (numberOfFrames - i7) - 1 : i7);
                iArr2[i7] = duration;
                i6 += duration;
            }
            this.f11622c = i6;
            return i6;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            int i6 = (int) ((f6 * this.f11622c) + 0.5f);
            int i7 = this.f11621b;
            int[] iArr = this.f11620a;
            int i8 = 0;
            while (i8 < i7) {
                int i9 = iArr[i8];
                if (i6 < i9) {
                    break;
                }
                i6 -= i9;
                i8++;
            }
            return (i8 / i7) + (i8 < i7 ? i6 / this.f11622c : 0.0f);
        }
    }

    /* renamed from: e.a$g */
    private static abstract class g {
        private g() {
        }

        /* renamed from: a */
        public boolean mo13058a() {
            return false;
        }

        /* renamed from: b */
        public void mo13059b() {
        }

        /* renamed from: c */
        public abstract void mo13047c();

        /* renamed from: d */
        public abstract void mo13048d();
    }

    public C2397a() {
        this(null, null);
    }

    C2397a(c cVar, Resources resources) {
        super(null);
        this.f11611u = -1;
        this.f11612v = -1;
        mo13043h(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* renamed from: m */
    public static C2397a m13035m(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            C2397a c2397a = new C2397a();
            c2397a.m13046n(context, resources, xmlPullParser, attributeSet, theme);
            return c2397a;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    /* renamed from: o */
    private void m13036o(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    m13038q(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    m13039r(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    /* renamed from: p */
    private void m13037p() {
        onStateChange(getState());
    }

    /* renamed from: q */
    private int m13038q(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray m3036k = C0523n.m3036k(resources, theme, attributeSet, C2432e.AnimatedStateListDrawableItem);
        int resourceId = m3036k.getResourceId(C2432e.AnimatedStateListDrawableItem_android_id, 0);
        int resourceId2 = m3036k.getResourceId(C2432e.AnimatedStateListDrawableItem_android_drawable, -1);
        Drawable m1153j = resourceId2 > 0 ? C0272c2.m1144h().m1153j(context, resourceId2) : null;
        m3036k.recycle();
        int[] m13105k = m13105k(attributeSet);
        if (m1153j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            m1153j = xmlPullParser.getName().equals("vector") ? C1245j.m7066c(resources, xmlPullParser, attributeSet, theme) : C2430c.m13220a(resources, xmlPullParser, attributeSet, theme);
        }
        if (m1153j != null) {
            return this.f11609s.m13050B(m13105k, m1153j, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    /* renamed from: r */
    private int m13039r(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray m3036k = C0523n.m3036k(resources, theme, attributeSet, C2432e.AnimatedStateListDrawableTransition);
        int resourceId = m3036k.getResourceId(C2432e.AnimatedStateListDrawableTransition_android_fromId, -1);
        int resourceId2 = m3036k.getResourceId(C2432e.AnimatedStateListDrawableTransition_android_toId, -1);
        int resourceId3 = m3036k.getResourceId(C2432e.AnimatedStateListDrawableTransition_android_drawable, -1);
        Drawable m1153j = resourceId3 > 0 ? C0272c2.m1144h().m1153j(context, resourceId3) : null;
        boolean z5 = m3036k.getBoolean(C2432e.AnimatedStateListDrawableTransition_android_reversible, false);
        m3036k.recycle();
        if (m1153j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            m1153j = xmlPullParser.getName().equals("animated-vector") ? C1240e.m7034b(context, resources, xmlPullParser, attributeSet, theme) : C2430c.m13220a(resources, xmlPullParser, attributeSet, theme);
        }
        if (m1153j == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.f11609s.m13051C(resourceId, resourceId2, m1153j, z5);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    /* renamed from: s */
    private boolean m13040s(int i6) {
        int m13066c;
        int m13054G;
        g bVar;
        g gVar = this.f11610t;
        if (gVar == null) {
            m13066c = m13066c();
        } else {
            if (i6 == this.f11611u) {
                return true;
            }
            if (i6 == this.f11612v && gVar.mo13058a()) {
                gVar.mo13059b();
                this.f11611u = this.f11612v;
                this.f11612v = i6;
                return true;
            }
            m13066c = this.f11611u;
            gVar.mo13048d();
        }
        this.f11610t = null;
        this.f11612v = -1;
        this.f11611u = -1;
        c cVar = this.f11609s;
        int m13052E = cVar.m13052E(m13066c);
        int m13052E2 = cVar.m13052E(i6);
        if (m13052E2 == 0 || m13052E == 0 || (m13054G = cVar.m13054G(m13052E, m13052E2)) < 0) {
            return false;
        }
        boolean m13056I = cVar.m13056I(m13052E, m13052E2);
        m13067g(m13054G);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            bVar = new e((AnimationDrawable) current, cVar.m13055H(m13052E, m13052E2), m13056I);
        } else {
            if (!(current instanceof C1240e)) {
                if (current instanceof Animatable) {
                    bVar = new b((Animatable) current);
                }
                return false;
            }
            bVar = new d((C1240e) current);
        }
        bVar.mo13047c();
        this.f11610t = bVar;
        this.f11612v = m13066c;
        this.f11611u = i6;
        return true;
    }

    /* renamed from: t */
    private void m13041t(TypedArray typedArray) {
        c cVar = this.f11609s;
        cVar.f11649d |= C2430c.m13221b(typedArray);
        cVar.m13096x(typedArray.getBoolean(C2432e.AnimatedStateListDrawableCompat_android_variablePadding, cVar.f11654i));
        cVar.m13092t(typedArray.getBoolean(C2432e.AnimatedStateListDrawableCompat_android_constantSize, cVar.f11657l));
        cVar.m13093u(typedArray.getInt(C2432e.AnimatedStateListDrawableCompat_android_enterFadeDuration, cVar.f11637A));
        cVar.m13094v(typedArray.getInt(C2432e.AnimatedStateListDrawableCompat_android_exitFadeDuration, cVar.f11638B));
        setDither(typedArray.getBoolean(C2432e.AnimatedStateListDrawableCompat_android_dither, cVar.f11669x));
    }

    @Override // p029e.C2401e, p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean canApplyTheme() {
        return super.canApplyTheme();
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getHotspotBounds(Rect rect) {
        super.getHotspotBounds(rect);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
        return super.getIntrinsicWidth();
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getOutline(Outline outline) {
        super.getOutline(outline);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // p029e.C2401e, p029e.C2398b
    /* renamed from: h */
    void mo13043h(C2398b.d dVar) {
        super.mo13043h(dVar);
        if (dVar instanceof c) {
            this.f11609s = (c) dVar;
        }
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
        return super.isAutoMirrored();
    }

    @Override // p029e.C2401e, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.f11610t;
        if (gVar != null) {
            gVar.mo13048d();
            this.f11610t = null;
            m13067g(this.f11611u);
            this.f11611u = -1;
            this.f11612v = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p029e.C2401e
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public c mo13042b() {
        return new c(this.f11609s, this, null);
    }

    @Override // p029e.C2401e, p029e.C2398b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f11613w && super.mutate() == this) {
            this.f11609s.mo13057r();
            this.f11613w = true;
        }
        return this;
    }

    /* renamed from: n */
    public void m13046n(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray m3036k = C0523n.m3036k(resources, theme, attributeSet, C2432e.AnimatedStateListDrawableCompat);
        setVisible(m3036k.getBoolean(C2432e.AnimatedStateListDrawableCompat_android_visible, true), true);
        m13041t(m3036k);
        m13068i(resources);
        m3036k.recycle();
        m13036o(context, resources, xmlPullParser, attributeSet, theme);
        m13037p();
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean onLayoutDirectionChanged(int i6) {
        return super.onLayoutDirectionChanged(i6);
    }

    @Override // p029e.C2401e, p029e.C2398b, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int m13053F = this.f11609s.m13053F(iArr);
        boolean z5 = m13053F != m13066c() && (m13040s(m13053F) || m13067g(m13053F));
        Drawable current = getCurrent();
        return current != null ? z5 | current.setState(iArr) : z5;
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        super.scheduleDrawable(drawable, runnable, j6);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i6) {
        super.setAlpha(i6);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z5) {
        super.setAutoMirrored(z5);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setDither(boolean z5) {
        super.setDither(z5);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f6, float f7) {
        super.setHotspot(f6, f7);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i6, int i7, int i8, int i9) {
        super.setHotspotBounds(i6, i7, i8, i9);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTint(int i6) {
        super.setTint(i6);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTintMode(PorterDuff.Mode mode) {
        super.setTintMode(mode);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        g gVar = this.f11610t;
        if (gVar != null && (visible || z6)) {
            if (z5) {
                gVar.mo13047c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        super.unscheduleDrawable(drawable, runnable);
    }
}
