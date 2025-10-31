package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.C0429p;
import androidx.constraintlayout.widget.C0448b;
import androidx.constraintlayout.widget.C0450d;
import androidx.constraintlayout.widget.C0451e;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p085m.C2945c;
import p085m.C2946d;

/* renamed from: androidx.constraintlayout.motion.widget.s */
/* loaded from: classes.dex */
public class C0432s {

    /* renamed from: w */
    private static String f2490w = "ViewTransition";

    /* renamed from: a */
    private int f2491a;

    /* renamed from: e */
    int f2495e;

    /* renamed from: f */
    C0420g f2496f;

    /* renamed from: g */
    C0448b.a f2497g;

    /* renamed from: j */
    private int f2500j;

    /* renamed from: k */
    private String f2501k;

    /* renamed from: o */
    Context f2505o;

    /* renamed from: b */
    private int f2492b = -1;

    /* renamed from: c */
    private boolean f2493c = false;

    /* renamed from: d */
    private int f2494d = 0;

    /* renamed from: h */
    private int f2498h = -1;

    /* renamed from: i */
    private int f2499i = -1;

    /* renamed from: l */
    private int f2502l = 0;

    /* renamed from: m */
    private String f2503m = null;

    /* renamed from: n */
    private int f2504n = -1;

    /* renamed from: p */
    private int f2506p = -1;

    /* renamed from: q */
    private int f2507q = -1;

    /* renamed from: r */
    private int f2508r = -1;

    /* renamed from: s */
    private int f2509s = -1;

    /* renamed from: t */
    private int f2510t = -1;

    /* renamed from: u */
    private int f2511u = -1;

    /* renamed from: v */
    private int f2512v = -1;

    /* renamed from: androidx.constraintlayout.motion.widget.s$a */
    class a implements Interpolator {

        /* renamed from: a */
        final /* synthetic */ C2945c f2513a;

        a(C0432s c0432s, C2945c c2945c) {
            this.f2513a = c2945c;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            return (float) this.f2513a.mo15124a(f6);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$b */
    static class b {

        /* renamed from: a */
        private final int f2514a;

        /* renamed from: b */
        private final int f2515b;

        /* renamed from: c */
        long f2516c;

        /* renamed from: d */
        C0426m f2517d;

        /* renamed from: e */
        int f2518e;

        /* renamed from: f */
        int f2519f;

        /* renamed from: h */
        C0433t f2521h;

        /* renamed from: i */
        Interpolator f2522i;

        /* renamed from: k */
        float f2524k;

        /* renamed from: l */
        float f2525l;

        /* renamed from: m */
        long f2526m;

        /* renamed from: o */
        boolean f2528o;

        /* renamed from: g */
        C2946d f2520g = new C2946d();

        /* renamed from: j */
        boolean f2523j = false;

        /* renamed from: n */
        Rect f2527n = new Rect();

        b(C0433t c0433t, C0426m c0426m, int i6, int i7, int i8, Interpolator interpolator, int i9, int i10) {
            this.f2528o = false;
            this.f2521h = c0433t;
            this.f2517d = c0426m;
            this.f2518e = i6;
            this.f2519f = i7;
            long nanoTime = System.nanoTime();
            this.f2516c = nanoTime;
            this.f2526m = nanoTime;
            this.f2521h.m2506b(this);
            this.f2522i = interpolator;
            this.f2514a = i9;
            this.f2515b = i10;
            if (i8 == 3) {
                this.f2528o = true;
            }
            this.f2525l = i6 == 0 ? Float.MAX_VALUE : 1.0f / i6;
            m2498a();
        }

        /* renamed from: a */
        void m2498a() {
            if (this.f2523j) {
                m2500c();
            } else {
                m2499b();
            }
        }

        /* renamed from: b */
        void m2499b() {
            long nanoTime = System.nanoTime();
            long j6 = nanoTime - this.f2526m;
            this.f2526m = nanoTime;
            float f6 = this.f2524k + (((float) (j6 * 1.0E-6d)) * this.f2525l);
            this.f2524k = f6;
            if (f6 >= 1.0f) {
                this.f2524k = 1.0f;
            }
            Interpolator interpolator = this.f2522i;
            float interpolation = interpolator == null ? this.f2524k : interpolator.getInterpolation(this.f2524k);
            C0426m c0426m = this.f2517d;
            boolean m2344x = c0426m.m2344x(c0426m.f2365b, interpolation, nanoTime, this.f2520g);
            if (this.f2524k >= 1.0f) {
                if (this.f2514a != -1) {
                    this.f2517d.m2343v().setTag(this.f2514a, Long.valueOf(System.nanoTime()));
                }
                if (this.f2515b != -1) {
                    this.f2517d.m2343v().setTag(this.f2515b, null);
                }
                if (!this.f2528o) {
                    this.f2521h.m2510g(this);
                }
            }
            if (this.f2524k < 1.0f || m2344x) {
                this.f2521h.m2509e();
            }
        }

        /* renamed from: c */
        void m2500c() {
            long nanoTime = System.nanoTime();
            long j6 = nanoTime - this.f2526m;
            this.f2526m = nanoTime;
            float f6 = this.f2524k - (((float) (j6 * 1.0E-6d)) * this.f2525l);
            this.f2524k = f6;
            if (f6 < 0.0f) {
                this.f2524k = 0.0f;
            }
            Interpolator interpolator = this.f2522i;
            float interpolation = interpolator == null ? this.f2524k : interpolator.getInterpolation(this.f2524k);
            C0426m c0426m = this.f2517d;
            boolean m2344x = c0426m.m2344x(c0426m.f2365b, interpolation, nanoTime, this.f2520g);
            if (this.f2524k <= 0.0f) {
                if (this.f2514a != -1) {
                    this.f2517d.m2343v().setTag(this.f2514a, Long.valueOf(System.nanoTime()));
                }
                if (this.f2515b != -1) {
                    this.f2517d.m2343v().setTag(this.f2515b, null);
                }
                this.f2521h.m2510g(this);
            }
            if (this.f2524k > 0.0f || m2344x) {
                this.f2521h.m2509e();
            }
        }

        /* renamed from: d */
        public void m2501d(int i6, float f6, float f7) {
            if (i6 == 1) {
                if (this.f2523j) {
                    return;
                }
                m2502e(true);
            } else {
                if (i6 != 2) {
                    return;
                }
                this.f2517d.m2343v().getHitRect(this.f2527n);
                if (this.f2527n.contains((int) f6, (int) f7) || this.f2523j) {
                    return;
                }
                m2502e(true);
            }
        }

        /* renamed from: e */
        void m2502e(boolean z5) {
            int i6;
            this.f2523j = z5;
            if (z5 && (i6 = this.f2519f) != -1) {
                this.f2525l = i6 == 0 ? Float.MAX_VALUE : 1.0f / i6;
            }
            this.f2521h.m2509e();
            this.f2526m = System.nanoTime();
        }
    }

    C0432s(Context context, XmlPullParser xmlPullParser) {
        char c6;
        this.f2505o = context;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (name.equals("ConstraintOverride")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 366511058:
                            if (name.equals("CustomMethod")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1791837707:
                            if (name.equals("CustomAttribute")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    if (c6 == 0) {
                        m2486l(context, xmlPullParser);
                    } else if (c6 == 1) {
                        this.f2496f = new C0420g(context, xmlPullParser);
                    } else if (c6 == 2) {
                        this.f2497g = C0448b.m2621m(context, xmlPullParser);
                    } else if (c6 == 3 || c6 == 4) {
                        ConstraintAttribute.m2545i(context, xmlPullParser, this.f2497g.f2845g);
                    } else {
                        Log.e(f2490w, C0414a.m2144a() + " unknown tag " + name);
                        Log.e(f2490w, ".xml:" + xmlPullParser.getLineNumber());
                    }
                } else if (eventType != 3) {
                    continue;
                } else if ("ViewTransition".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public /* synthetic */ void m2485j(View[] viewArr) {
        if (this.f2506p != -1) {
            for (View view : viewArr) {
                view.setTag(this.f2506p, Long.valueOf(System.nanoTime()));
            }
        }
        if (this.f2507q != -1) {
            for (View view2 : viewArr) {
                view2.setTag(this.f2507q, null);
            }
        }
    }

    /* renamed from: l */
    private void m2486l(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0451e.ViewTransition);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            if (index == C0451e.ViewTransition_android_id) {
                this.f2491a = obtainStyledAttributes.getResourceId(index, this.f2491a);
            } else if (index == C0451e.ViewTransition_motionTarget) {
                if (MotionLayout.f2086g1) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, this.f2500j);
                    this.f2500j = resourceId;
                    if (resourceId != -1) {
                    }
                    this.f2501k = obtainStyledAttributes.getString(index);
                } else {
                    if (obtainStyledAttributes.peekValue(index).type != 3) {
                        this.f2500j = obtainStyledAttributes.getResourceId(index, this.f2500j);
                    }
                    this.f2501k = obtainStyledAttributes.getString(index);
                }
            } else if (index == C0451e.ViewTransition_onStateTransition) {
                this.f2492b = obtainStyledAttributes.getInt(index, this.f2492b);
            } else if (index == C0451e.ViewTransition_transitionDisable) {
                this.f2493c = obtainStyledAttributes.getBoolean(index, this.f2493c);
            } else if (index == C0451e.ViewTransition_pathMotionArc) {
                this.f2494d = obtainStyledAttributes.getInt(index, this.f2494d);
            } else if (index == C0451e.ViewTransition_duration) {
                this.f2498h = obtainStyledAttributes.getInt(index, this.f2498h);
            } else if (index == C0451e.ViewTransition_upDuration) {
                this.f2499i = obtainStyledAttributes.getInt(index, this.f2499i);
            } else if (index == C0451e.ViewTransition_viewTransitionMode) {
                this.f2495e = obtainStyledAttributes.getInt(index, this.f2495e);
            } else if (index == C0451e.ViewTransition_motionInterpolator) {
                int i7 = obtainStyledAttributes.peekValue(index).type;
                if (i7 == 1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, -1);
                    this.f2504n = resourceId2;
                    if (resourceId2 == -1) {
                    }
                    this.f2502l = -2;
                } else if (i7 == 3) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f2503m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f2502l = -1;
                    } else {
                        this.f2504n = obtainStyledAttributes.getResourceId(index, -1);
                        this.f2502l = -2;
                    }
                } else {
                    this.f2502l = obtainStyledAttributes.getInteger(index, this.f2502l);
                }
            } else if (index == C0451e.ViewTransition_setsTag) {
                this.f2506p = obtainStyledAttributes.getResourceId(index, this.f2506p);
            } else if (index == C0451e.ViewTransition_clearsTag) {
                this.f2507q = obtainStyledAttributes.getResourceId(index, this.f2507q);
            } else if (index == C0451e.ViewTransition_ifTagSet) {
                this.f2508r = obtainStyledAttributes.getResourceId(index, this.f2508r);
            } else if (index == C0451e.ViewTransition_ifTagNotSet) {
                this.f2509s = obtainStyledAttributes.getResourceId(index, this.f2509s);
            } else if (index == C0451e.ViewTransition_SharedValueId) {
                this.f2511u = obtainStyledAttributes.getResourceId(index, this.f2511u);
            } else if (index == C0451e.ViewTransition_SharedValue) {
                this.f2510t = obtainStyledAttributes.getInteger(index, this.f2510t);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: n */
    private void m2487n(C0429p.b bVar, View view) {
        int i6 = this.f2498h;
        if (i6 != -1) {
            bVar.m2445E(i6);
        }
        bVar.m2448H(this.f2494d);
        bVar.m2446F(this.f2502l, this.f2503m, this.f2504n);
        int id = view.getId();
        C0420g c0420g = this.f2496f;
        if (c0420g != null) {
            ArrayList<AbstractC0417d> m2242d = c0420g.m2242d(-1);
            C0420g c0420g2 = new C0420g();
            Iterator<AbstractC0417d> it = m2242d.iterator();
            while (it.hasNext()) {
                c0420g2.m2241c(it.next().clone().m2160i(id));
            }
            bVar.m2449t(c0420g2);
        }
    }

    /* renamed from: b */
    void m2488b(C0433t c0433t, MotionLayout motionLayout, View view) {
        C0426m c0426m = new C0426m(view);
        c0426m.m2316B(view);
        this.f2496f.m2239a(c0426m);
        c0426m.m2323I(motionLayout.getWidth(), motionLayout.getHeight(), this.f2498h, System.nanoTime());
        new b(c0433t, c0426m, this.f2498h, this.f2499i, this.f2492b, m2492f(motionLayout.getContext()), this.f2506p, this.f2507q);
    }

    /* renamed from: c */
    void m2489c(C0433t c0433t, MotionLayout motionLayout, int i6, C0448b c0448b, final View... viewArr) {
        if (this.f2493c) {
            return;
        }
        int i7 = this.f2495e;
        if (i7 == 2) {
            m2488b(c0433t, motionLayout, viewArr[0]);
            return;
        }
        if (i7 == 1) {
            for (int i8 : motionLayout.getConstraintSetIds()) {
                if (i8 != i6) {
                    C0448b m2094l0 = motionLayout.m2094l0(i8);
                    for (View view : viewArr) {
                        C0448b.a m2644v = m2094l0.m2644v(view.getId());
                        C0448b.a aVar = this.f2497g;
                        if (aVar != null) {
                            aVar.m2655d(m2644v);
                            m2644v.f2845g.putAll(this.f2497g.f2845g);
                        }
                    }
                }
            }
        }
        C0448b c0448b2 = new C0448b();
        c0448b2.m2641p(c0448b);
        for (View view2 : viewArr) {
            C0448b.a m2644v2 = c0448b2.m2644v(view2.getId());
            C0448b.a aVar2 = this.f2497g;
            if (aVar2 != null) {
                aVar2.m2655d(m2644v2);
                m2644v2.f2845g.putAll(this.f2497g.f2845g);
            }
        }
        motionLayout.m2085G0(i6, c0448b2);
        int i9 = C0450d.view_transition;
        motionLayout.m2085G0(i9, c0448b);
        motionLayout.setState(i9, -1, -1);
        C0429p.b bVar = new C0429p.b(-1, motionLayout.f2089C, i9, i6);
        for (View view3 : viewArr) {
            m2487n(bVar, view3);
        }
        motionLayout.setTransition(bVar);
        motionLayout.m2079A0(new Runnable() { // from class: androidx.constraintlayout.motion.widget.r
            @Override // java.lang.Runnable
            public final void run() {
                C0432s.this.m2485j(viewArr);
            }
        });
    }

    /* renamed from: d */
    boolean m2490d(View view) {
        int i6 = this.f2508r;
        boolean z5 = i6 == -1 || view.getTag(i6) != null;
        int i7 = this.f2509s;
        return z5 && (i7 == -1 || view.getTag(i7) == null);
    }

    /* renamed from: e */
    int m2491e() {
        return this.f2491a;
    }

    /* renamed from: f */
    Interpolator m2492f(Context context) {
        int i6 = this.f2502l;
        if (i6 == -2) {
            return AnimationUtils.loadInterpolator(context, this.f2504n);
        }
        if (i6 == -1) {
            return new a(this, C2945c.m15123c(this.f2503m));
        }
        if (i6 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i6 == 1) {
            return new AccelerateInterpolator();
        }
        if (i6 == 2) {
            return new DecelerateInterpolator();
        }
        if (i6 == 4) {
            return new BounceInterpolator();
        }
        if (i6 == 5) {
            return new OvershootInterpolator();
        }
        if (i6 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    /* renamed from: g */
    public int m2493g() {
        return this.f2510t;
    }

    /* renamed from: h */
    public int m2494h() {
        return this.f2511u;
    }

    /* renamed from: i */
    public int m2495i() {
        return this.f2492b;
    }

    /* renamed from: k */
    boolean m2496k(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f2500j == -1 && this.f2501k == null) || !m2490d(view)) {
            return false;
        }
        if (view.getId() == this.f2500j) {
            return true;
        }
        return this.f2501k != null && (view.getLayoutParams() instanceof ConstraintLayout.LayoutParams) && (str = ((ConstraintLayout.LayoutParams) view.getLayoutParams()).f2735c0) != null && str.matches(this.f2501k);
    }

    /* renamed from: m */
    boolean m2497m(int i6) {
        int i7 = this.f2492b;
        return i7 == 1 ? i6 == 0 : i7 == 2 ? i6 == 1 : i7 == 3 && i6 == 0;
    }

    public String toString() {
        return "ViewTransition(" + C0414a.m2146c(this.f2505o, this.f2491a) + ")";
    }
}
