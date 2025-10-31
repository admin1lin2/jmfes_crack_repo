package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.core.content.res.C0517h;
import androidx.core.content.res.C0523n;
import androidx.core.graphics.drawable.C0537a;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p071k.C2607a;

/* renamed from: androidx.vectordrawable.graphics.drawable.e */
/* loaded from: classes.dex */
public class C1240e extends AbstractC1244i implements Animatable {

    /* renamed from: f */
    private c f5631f;

    /* renamed from: g */
    private Context f5632g;

    /* renamed from: h */
    private ArgbEvaluator f5633h;

    /* renamed from: i */
    d f5634i;

    /* renamed from: j */
    private Animator.AnimatorListener f5635j;

    /* renamed from: k */
    ArrayList<AbstractC1237b> f5636k;

    /* renamed from: l */
    final Drawable.Callback f5637l;

    /* renamed from: androidx.vectordrawable.graphics.drawable.e$a */
    class a implements Drawable.Callback {
        a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            C1240e.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
            C1240e.this.scheduleSelf(runnable, j6);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            C1240e.this.unscheduleSelf(runnable);
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.e$b */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(C1240e.this.f5636k);
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((AbstractC1237b) arrayList.get(i6)).mo7029b(C1240e.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(C1240e.this.f5636k);
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((AbstractC1237b) arrayList.get(i6)).mo7030c(C1240e.this);
            }
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.e$c */
    private static class c extends Drawable.ConstantState {

        /* renamed from: a */
        int f5640a;

        /* renamed from: b */
        C1245j f5641b;

        /* renamed from: c */
        AnimatorSet f5642c;

        /* renamed from: d */
        ArrayList<Animator> f5643d;

        /* renamed from: e */
        C2607a<Animator, String> f5644e;

        public c(Context context, c cVar, Drawable.Callback callback, Resources resources) {
            if (cVar != null) {
                this.f5640a = cVar.f5640a;
                C1245j c1245j = cVar.f5641b;
                if (c1245j != null) {
                    Drawable.ConstantState constantState = c1245j.getConstantState();
                    this.f5641b = (C1245j) (resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
                    C1245j c1245j2 = (C1245j) this.f5641b.mutate();
                    this.f5641b = c1245j2;
                    c1245j2.setCallback(callback);
                    this.f5641b.setBounds(cVar.f5641b.getBounds());
                    this.f5641b.m7072h(false);
                }
                ArrayList<Animator> arrayList = cVar.f5643d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f5643d = new ArrayList<>(size);
                    this.f5644e = new C2607a<>(size);
                    for (int i6 = 0; i6 < size; i6++) {
                        Animator animator = cVar.f5643d.get(i6);
                        Animator clone = animator.clone();
                        String str = cVar.f5644e.get(animator);
                        clone.setTarget(this.f5641b.m7071d(str));
                        this.f5643d.add(clone);
                        this.f5644e.put(clone, str);
                    }
                    m7041a();
                }
            }
        }

        /* renamed from: a */
        public void m7041a() {
            if (this.f5642c == null) {
                this.f5642c = new AnimatorSet();
            }
            this.f5642c.playTogether(this.f5643d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5640a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.e$d */
    private static class d extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f5645a;

        public d(Drawable.ConstantState constantState) {
            this.f5645a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f5645a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5645a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C1240e c1240e = new C1240e();
            Drawable newDrawable = this.f5645a.newDrawable();
            c1240e.f5648c = newDrawable;
            newDrawable.setCallback(c1240e.f5637l);
            return c1240e;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C1240e c1240e = new C1240e();
            Drawable newDrawable = this.f5645a.newDrawable(resources);
            c1240e.f5648c = newDrawable;
            newDrawable.setCallback(c1240e.f5637l);
            return c1240e;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C1240e c1240e = new C1240e();
            Drawable newDrawable = this.f5645a.newDrawable(resources, theme);
            c1240e.f5648c = newDrawable;
            newDrawable.setCallback(c1240e.f5637l);
            return c1240e;
        }
    }

    C1240e() {
        this(null, null, null);
    }

    private C1240e(Context context) {
        this(context, null, null);
    }

    private C1240e(Context context, c cVar, Resources resources) {
        this.f5633h = null;
        this.f5635j = null;
        this.f5636k = null;
        a aVar = new a();
        this.f5637l = aVar;
        this.f5632g = context;
        if (cVar != null) {
            this.f5631f = cVar;
        } else {
            this.f5631f = new c(context, cVar, aVar, resources);
        }
    }

    /* renamed from: a */
    public static C1240e m7033a(Context context, int i6) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            C1240e c1240e = new C1240e(context);
            Drawable m2999e = C0517h.m2999e(context.getResources(), i6, context.getTheme());
            c1240e.f5648c = m2999e;
            m2999e.setCallback(c1240e.f5637l);
            c1240e.f5634i = new d(c1240e.f5648c.getConstantState());
            return c1240e;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i6);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return m7034b(context, context.getResources(), xml, asAttributeSet, context.getTheme());
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException | XmlPullParserException e6) {
            Log.e("AnimatedVDCompat", "parser error", e6);
            return null;
        }
    }

    /* renamed from: b */
    public static C1240e m7034b(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        C1240e c1240e = new C1240e(context);
        c1240e.inflate(resources, xmlPullParser, attributeSet, theme);
        return c1240e;
    }

    /* renamed from: d */
    private static void m7035d(AnimatedVectorDrawable animatedVectorDrawable, AbstractC1237b abstractC1237b) {
        animatedVectorDrawable.registerAnimationCallback(abstractC1237b.m7028a());
    }

    /* renamed from: e */
    private void m7036e() {
        Animator.AnimatorListener animatorListener = this.f5635j;
        if (animatorListener != null) {
            this.f5631f.f5642c.removeListener(animatorListener);
            this.f5635j = null;
        }
    }

    /* renamed from: f */
    private void m7037f(String str, Animator animator) {
        animator.setTarget(this.f5631f.f5641b.m7071d(str));
        c cVar = this.f5631f;
        if (cVar.f5643d == null) {
            cVar.f5643d = new ArrayList<>();
            this.f5631f.f5644e = new C2607a<>();
        }
        this.f5631f.f5643d.add(animator);
        this.f5631f.f5644e.put(animator, str);
    }

    /* renamed from: h */
    private static boolean m7038h(AnimatedVectorDrawable animatedVectorDrawable, AbstractC1237b abstractC1237b) {
        boolean unregisterAnimationCallback;
        unregisterAnimationCallback = animatedVectorDrawable.unregisterAnimationCallback(abstractC1237b.m7028a());
        return unregisterAnimationCallback;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            C0537a.m3097a(drawable, theme);
        }
    }

    /* renamed from: c */
    public void m7039c(AbstractC1237b abstractC1237b) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            m7035d((AnimatedVectorDrawable) drawable, abstractC1237b);
            return;
        }
        if (abstractC1237b == null) {
            return;
        }
        if (this.f5636k == null) {
            this.f5636k = new ArrayList<>();
        }
        if (this.f5636k.contains(abstractC1237b)) {
            return;
        }
        this.f5636k.add(abstractC1237b);
        if (this.f5635j == null) {
            this.f5635j = new b();
        }
        this.f5631f.f5642c.addListener(this.f5635j);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            return C0537a.m3098b(drawable);
        }
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f5631f.f5641b.draw(canvas);
        if (this.f5631f.f5642c.isStarted()) {
            invalidateSelf();
        }
    }

    /* renamed from: g */
    public boolean m7040g(AbstractC1237b abstractC1237b) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            m7038h((AnimatedVectorDrawable) drawable, abstractC1237b);
        }
        ArrayList<AbstractC1237b> arrayList = this.f5636k;
        if (arrayList == null || abstractC1237b == null) {
            return false;
        }
        boolean remove = arrayList.remove(abstractC1237b);
        if (this.f5636k.size() == 0) {
            m7036e();
        }
        return remove;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f5648c;
        return drawable != null ? C0537a.m3100d(drawable) : this.f5631f.f5641b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f5648c;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f5631f.f5640a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f5648c;
        return drawable != null ? C0537a.m3101e(drawable) : this.f5631f.f5641b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f5648c == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new d(this.f5648c.getConstantState());
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f5648c;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f5631f.f5641b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f5648c;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f5631f.f5641b.getIntrinsicWidth();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f5648c;
        return drawable != null ? drawable.getOpacity() : this.f5631f.f5641b.getOpacity();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray obtainAttributes;
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            C0537a.m3103g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    obtainAttributes = C0523n.m3036k(resources, theme, attributeSet, C1236a.f5621e);
                    int resourceId = obtainAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C1245j m7065b = C1245j.m7065b(resources, resourceId, theme);
                        m7065b.m7072h(false);
                        m7065b.setCallback(this.f5637l);
                        C1245j c1245j = this.f5631f.f5641b;
                        if (c1245j != null) {
                            c1245j.setCallback(null);
                        }
                        this.f5631f.f5641b = m7065b;
                    }
                } else if ("target".equals(name)) {
                    obtainAttributes = resources.obtainAttributes(attributeSet, C1236a.f5622f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f5632g;
                        if (context == null) {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        m7037f(string, C1242g.m7051i(context, resourceId2));
                    }
                } else {
                    continue;
                }
                obtainAttributes.recycle();
            }
            eventType = xmlPullParser.next();
        }
        this.f5631f.m7041a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f5648c;
        return drawable != null ? C0537a.m3104h(drawable) : this.f5631f.f5641b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f5648c;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f5631f.f5642c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f5648c;
        return drawable != null ? drawable.isStateful() : this.f5631f.f5641b.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f5631f.f5641b.setBounds(rect);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i6) {
        Drawable drawable = this.f5648c;
        return drawable != null ? drawable.setLevel(i6) : this.f5631f.f5641b.setLevel(i6);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f5648c;
        return drawable != null ? drawable.setState(iArr) : this.f5631f.f5641b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            drawable.setAlpha(i6);
        } else {
            this.f5631f.f5641b.setAlpha(i6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z5) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            C0537a.m3106j(drawable, z5);
        } else {
            this.f5631f.f5641b.setAutoMirrored(z5);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i6) {
        super.setChangingConfigurations(i6);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i6, PorterDuff.Mode mode) {
        super.setColorFilter(i6, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f5631f.f5641b.setColorFilter(colorFilter);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z5) {
        super.setFilterBitmap(z5);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f6, float f7) {
        super.setHotspot(f6, f7);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i6, int i7, int i8, int i9) {
        super.setHotspotBounds(i6, i7, i8, i9);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i6) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            C0537a.m3110n(drawable, i6);
        } else {
            this.f5631f.f5641b.setTint(i6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            C0537a.m3111o(drawable, colorStateList);
        } else {
            this.f5631f.f5641b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            C0537a.m3112p(drawable, mode);
        } else {
            this.f5631f.f5641b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            return drawable.setVisible(z5, z6);
        }
        this.f5631f.f5641b.setVisible(z5, z6);
        return super.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f5631f.f5642c.isStarted()) {
                return;
            }
            this.f5631f.f5642c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f5631f.f5642c.end();
        }
    }
}
