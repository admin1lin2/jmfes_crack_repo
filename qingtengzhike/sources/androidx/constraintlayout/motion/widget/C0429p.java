package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0448b;
import androidx.constraintlayout.widget.C0450d;
import androidx.constraintlayout.widget.C0451e;
import androidx.constraintlayout.widget.C0453g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p085m.C2945c;

/* renamed from: androidx.constraintlayout.motion.widget.p */
/* loaded from: classes.dex */
public class C0429p {

    /* renamed from: a */
    private final MotionLayout f2411a;

    /* renamed from: n */
    private MotionEvent f2424n;

    /* renamed from: q */
    private MotionLayout.InterfaceC0410g f2427q;

    /* renamed from: r */
    private boolean f2428r;

    /* renamed from: s */
    final C0433t f2429s;

    /* renamed from: t */
    float f2430t;

    /* renamed from: u */
    float f2431u;

    /* renamed from: b */
    C0453g f2412b = null;

    /* renamed from: c */
    b f2413c = null;

    /* renamed from: d */
    private boolean f2414d = false;

    /* renamed from: e */
    private ArrayList<b> f2415e = new ArrayList<>();

    /* renamed from: f */
    private b f2416f = null;

    /* renamed from: g */
    private ArrayList<b> f2417g = new ArrayList<>();

    /* renamed from: h */
    private SparseArray<C0448b> f2418h = new SparseArray<>();

    /* renamed from: i */
    private HashMap<String, Integer> f2419i = new HashMap<>();

    /* renamed from: j */
    private SparseIntArray f2420j = new SparseIntArray();

    /* renamed from: k */
    private boolean f2421k = false;

    /* renamed from: l */
    private int f2422l = 400;

    /* renamed from: m */
    private int f2423m = 0;

    /* renamed from: o */
    private boolean f2425o = false;

    /* renamed from: p */
    private boolean f2426p = false;

    /* renamed from: androidx.constraintlayout.motion.widget.p$a */
    class a implements Interpolator {

        /* renamed from: a */
        final /* synthetic */ C2945c f2432a;

        a(C0429p c0429p, C2945c c2945c) {
            this.f2432a = c2945c;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            return (float) this.f2432a.mo15124a(f6);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.p$b */
    public static class b {

        /* renamed from: a */
        private int f2433a;

        /* renamed from: b */
        private boolean f2434b;

        /* renamed from: c */
        private int f2435c;

        /* renamed from: d */
        private int f2436d;

        /* renamed from: e */
        private int f2437e;

        /* renamed from: f */
        private String f2438f;

        /* renamed from: g */
        private int f2439g;

        /* renamed from: h */
        private int f2440h;

        /* renamed from: i */
        private float f2441i;

        /* renamed from: j */
        private final C0429p f2442j;

        /* renamed from: k */
        private ArrayList<C0420g> f2443k;

        /* renamed from: l */
        private C0430q f2444l;

        /* renamed from: m */
        private ArrayList<a> f2445m;

        /* renamed from: n */
        private int f2446n;

        /* renamed from: o */
        private boolean f2447o;

        /* renamed from: p */
        private int f2448p;

        /* renamed from: q */
        private int f2449q;

        /* renamed from: r */
        private int f2450r;

        /* renamed from: androidx.constraintlayout.motion.widget.p$b$a */
        public static class a implements View.OnClickListener {

            /* renamed from: c */
            private final b f2451c;

            /* renamed from: f */
            int f2452f;

            /* renamed from: g */
            int f2453g;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.f2452f = -1;
                this.f2453g = 17;
                this.f2451c = bVar;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0451e.OnClick);
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i6 = 0; i6 < indexCount; i6++) {
                    int index = obtainStyledAttributes.getIndex(i6);
                    if (index == C0451e.OnClick_targetId) {
                        this.f2452f = obtainStyledAttributes.getResourceId(index, this.f2452f);
                    } else if (index == C0451e.OnClick_clickAction) {
                        this.f2453g = obtainStyledAttributes.getInt(index, this.f2453g);
                    }
                }
                obtainStyledAttributes.recycle();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v4, types: [android.view.View] */
            /* renamed from: a */
            public void m2454a(MotionLayout motionLayout, int i6, b bVar) {
                int i7 = this.f2452f;
                MotionLayout motionLayout2 = motionLayout;
                if (i7 != -1) {
                    motionLayout2 = motionLayout.findViewById(i7);
                }
                if (motionLayout2 == null) {
                    Log.e("MotionScene", "OnClick could not find id " + this.f2452f);
                    return;
                }
                int i8 = bVar.f2436d;
                int i9 = bVar.f2435c;
                if (i8 == -1) {
                    motionLayout2.setOnClickListener(this);
                    return;
                }
                int i10 = this.f2453g;
                boolean z5 = false;
                boolean z6 = ((i10 & 1) != 0 && i6 == i8) | ((i10 & 1) != 0 && i6 == i8) | ((i10 & 256) != 0 && i6 == i8) | ((i10 & 16) != 0 && i6 == i9);
                if ((i10 & 4096) != 0 && i6 == i9) {
                    z5 = true;
                }
                if (z6 || z5) {
                    motionLayout2.setOnClickListener(this);
                }
            }

            /* renamed from: b */
            boolean m2455b(b bVar, MotionLayout motionLayout) {
                b bVar2 = this.f2451c;
                if (bVar2 == bVar) {
                    return true;
                }
                int i6 = bVar2.f2435c;
                int i7 = this.f2451c.f2436d;
                int i8 = motionLayout.f2099H;
                return i7 == -1 ? i8 != i6 : i8 == i7 || i8 == i6;
            }

            /* renamed from: c */
            public void m2456c(MotionLayout motionLayout) {
                int i6 = this.f2452f;
                if (i6 == -1) {
                    return;
                }
                View findViewById = motionLayout.findViewById(i6);
                if (findViewById != null) {
                    findViewById.setOnClickListener(null);
                    return;
                }
                Log.e("MotionScene", " (*)  could not find id " + this.f2452f);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                float f6;
                MotionLayout motionLayout = this.f2451c.f2442j.f2411a;
                if (motionLayout.m2098r0()) {
                    if (this.f2451c.f2436d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.m2081C0(this.f2451c.f2435c);
                            return;
                        }
                        b bVar = new b(this.f2451c.f2442j, this.f2451c);
                        bVar.f2436d = currentState;
                        bVar.f2435c = this.f2451c.f2435c;
                        motionLayout.setTransition(bVar);
                        motionLayout.m2104z0();
                        return;
                    }
                    b bVar2 = this.f2451c.f2442j.f2413c;
                    int i6 = this.f2453g;
                    boolean z5 = false;
                    boolean z6 = ((i6 & 1) == 0 && (i6 & 256) == 0) ? false : true;
                    boolean z7 = ((i6 & 16) == 0 && (i6 & 4096) == 0) ? false : true;
                    if (z6 && z7) {
                        b bVar3 = this.f2451c.f2442j.f2413c;
                        b bVar4 = this.f2451c;
                        if (bVar3 != bVar4) {
                            motionLayout.setTransition(bVar4);
                        }
                        if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                            z5 = z6;
                            z7 = false;
                        }
                    } else {
                        z5 = z6;
                    }
                    if (m2455b(bVar2, motionLayout)) {
                        if (z5 && (this.f2453g & 1) != 0) {
                            motionLayout.setTransition(this.f2451c);
                            motionLayout.m2104z0();
                            return;
                        }
                        if (z7 && (this.f2453g & 16) != 0) {
                            motionLayout.setTransition(this.f2451c);
                            motionLayout.m2080B0();
                            return;
                        }
                        if (z5 && (this.f2453g & 256) != 0) {
                            motionLayout.setTransition(this.f2451c);
                            f6 = 1.0f;
                        } else {
                            if (!z7 || (this.f2453g & 4096) == 0) {
                                return;
                            }
                            motionLayout.setTransition(this.f2451c);
                            f6 = 0.0f;
                        }
                        motionLayout.setProgress(f6);
                    }
                }
            }
        }

        public b(int i6, C0429p c0429p, int i7, int i8) {
            this.f2433a = -1;
            this.f2434b = false;
            this.f2435c = -1;
            this.f2436d = -1;
            this.f2437e = 0;
            this.f2438f = null;
            this.f2439g = -1;
            this.f2440h = 400;
            this.f2441i = 0.0f;
            this.f2443k = new ArrayList<>();
            this.f2444l = null;
            this.f2445m = new ArrayList<>();
            this.f2446n = 0;
            this.f2447o = false;
            this.f2448p = -1;
            this.f2449q = 0;
            this.f2450r = 0;
            this.f2433a = i6;
            this.f2442j = c0429p;
            this.f2436d = i7;
            this.f2435c = i8;
            this.f2440h = c0429p.f2422l;
            this.f2449q = c0429p.f2423m;
        }

        b(C0429p c0429p, Context context, XmlPullParser xmlPullParser) {
            this.f2433a = -1;
            this.f2434b = false;
            this.f2435c = -1;
            this.f2436d = -1;
            this.f2437e = 0;
            this.f2438f = null;
            this.f2439g = -1;
            this.f2440h = 400;
            this.f2441i = 0.0f;
            this.f2443k = new ArrayList<>();
            this.f2444l = null;
            this.f2445m = new ArrayList<>();
            this.f2446n = 0;
            this.f2447o = false;
            this.f2448p = -1;
            this.f2449q = 0;
            this.f2450r = 0;
            this.f2440h = c0429p.f2422l;
            this.f2449q = c0429p.f2423m;
            this.f2442j = c0429p;
            m2440w(c0429p, context, Xml.asAttributeSet(xmlPullParser));
        }

        b(C0429p c0429p, b bVar) {
            this.f2433a = -1;
            this.f2434b = false;
            this.f2435c = -1;
            this.f2436d = -1;
            this.f2437e = 0;
            this.f2438f = null;
            this.f2439g = -1;
            this.f2440h = 400;
            this.f2441i = 0.0f;
            this.f2443k = new ArrayList<>();
            this.f2444l = null;
            this.f2445m = new ArrayList<>();
            this.f2446n = 0;
            this.f2447o = false;
            this.f2448p = -1;
            this.f2449q = 0;
            this.f2450r = 0;
            this.f2442j = c0429p;
            this.f2440h = c0429p.f2422l;
            if (bVar != null) {
                this.f2448p = bVar.f2448p;
                this.f2437e = bVar.f2437e;
                this.f2438f = bVar.f2438f;
                this.f2439g = bVar.f2439g;
                this.f2440h = bVar.f2440h;
                this.f2443k = bVar.f2443k;
                this.f2441i = bVar.f2441i;
                this.f2449q = bVar.f2449q;
            }
        }

        /* renamed from: v */
        private void m2439v(C0429p c0429p, Context context, TypedArray typedArray) {
            C0448b c0448b;
            SparseArray sparseArray;
            int i6;
            int indexCount = typedArray.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArray.getIndex(i7);
                if (index == C0451e.Transition_constraintSetEnd) {
                    this.f2435c = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2435c);
                    if ("layout".equals(resourceTypeName)) {
                        c0448b = new C0448b();
                        c0448b.m2627C(context, this.f2435c);
                        sparseArray = c0429p.f2418h;
                        i6 = this.f2435c;
                        sparseArray.append(i6, c0448b);
                    } else {
                        if ("xml".equals(resourceTypeName)) {
                            this.f2435c = c0429p.m2369M(context, this.f2435c);
                        }
                    }
                } else {
                    if (index == C0451e.Transition_constraintSetStart) {
                        this.f2436d = typedArray.getResourceId(index, this.f2436d);
                        String resourceTypeName2 = context.getResources().getResourceTypeName(this.f2436d);
                        if ("layout".equals(resourceTypeName2)) {
                            c0448b = new C0448b();
                            c0448b.m2627C(context, this.f2436d);
                            sparseArray = c0429p.f2418h;
                            i6 = this.f2436d;
                            sparseArray.append(i6, c0448b);
                        } else if ("xml".equals(resourceTypeName2)) {
                            this.f2436d = c0429p.m2369M(context, this.f2436d);
                        }
                    } else if (index == C0451e.Transition_motionInterpolator) {
                        int i8 = typedArray.peekValue(index).type;
                        if (i8 == 1) {
                            int resourceId = typedArray.getResourceId(index, -1);
                            this.f2439g = resourceId;
                            if (resourceId == -1) {
                            }
                            this.f2437e = -2;
                        } else if (i8 == 3) {
                            String string = typedArray.getString(index);
                            this.f2438f = string;
                            if (string != null) {
                                if (string.indexOf("/") > 0) {
                                    this.f2439g = typedArray.getResourceId(index, -1);
                                    this.f2437e = -2;
                                } else {
                                    this.f2437e = -1;
                                }
                            }
                        } else {
                            this.f2437e = typedArray.getInteger(index, this.f2437e);
                        }
                    } else if (index == C0451e.Transition_duration) {
                        int i9 = typedArray.getInt(index, this.f2440h);
                        this.f2440h = i9;
                        if (i9 < 8) {
                            this.f2440h = 8;
                        }
                    } else if (index == C0451e.Transition_staggered) {
                        this.f2441i = typedArray.getFloat(index, this.f2441i);
                    } else if (index == C0451e.Transition_autoTransition) {
                        this.f2446n = typedArray.getInteger(index, this.f2446n);
                    } else if (index == C0451e.Transition_android_id) {
                        this.f2433a = typedArray.getResourceId(index, this.f2433a);
                    } else if (index == C0451e.Transition_transitionDisable) {
                        this.f2447o = typedArray.getBoolean(index, this.f2447o);
                    } else if (index == C0451e.Transition_pathMotionArc) {
                        this.f2448p = typedArray.getInteger(index, -1);
                    } else if (index == C0451e.Transition_layoutDuringTransition) {
                        this.f2449q = typedArray.getInteger(index, 0);
                    } else if (index == C0451e.Transition_transitionFlags) {
                        this.f2450r = typedArray.getInteger(index, 0);
                    }
                }
            }
            if (this.f2436d == -1) {
                this.f2434b = true;
            }
        }

        /* renamed from: w */
        private void m2440w(C0429p c0429p, Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0451e.Transition);
            m2439v(c0429p, context, obtainStyledAttributes);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: A */
        public int m2441A() {
            return this.f2436d;
        }

        /* renamed from: B */
        public C0430q m2442B() {
            return this.f2444l;
        }

        /* renamed from: C */
        public boolean m2443C() {
            return !this.f2447o;
        }

        /* renamed from: D */
        public boolean m2444D(int i6) {
            return (i6 & this.f2450r) != 0;
        }

        /* renamed from: E */
        public void m2445E(int i6) {
            this.f2440h = Math.max(i6, 8);
        }

        /* renamed from: F */
        public void m2446F(int i6, String str, int i7) {
            this.f2437e = i6;
            this.f2438f = str;
            this.f2439g = i7;
        }

        /* renamed from: G */
        public void m2447G(int i6) {
            C0430q m2442B = m2442B();
            if (m2442B != null) {
                m2442B.m2482y(i6);
            }
        }

        /* renamed from: H */
        public void m2448H(int i6) {
            this.f2448p = i6;
        }

        /* renamed from: t */
        public void m2449t(C0420g c0420g) {
            this.f2443k.add(c0420g);
        }

        /* renamed from: u */
        public void m2450u(Context context, XmlPullParser xmlPullParser) {
            this.f2445m.add(new a(context, this, xmlPullParser));
        }

        /* renamed from: x */
        public int m2451x() {
            return this.f2446n;
        }

        /* renamed from: y */
        public int m2452y() {
            return this.f2435c;
        }

        /* renamed from: z */
        public int m2453z() {
            return this.f2449q;
        }
    }

    C0429p(Context context, MotionLayout motionLayout, int i6) {
        this.f2411a = motionLayout;
        this.f2429s = new C0433t(motionLayout);
        m2367K(context, i6);
        SparseArray<C0448b> sparseArray = this.f2418h;
        int i7 = C0450d.motion_base;
        sparseArray.put(i7, new C0448b());
        this.f2419i.put("motion_base", Integer.valueOf(i7));
    }

    /* renamed from: I */
    private boolean m2365I(int i6) {
        int i7 = this.f2420j.get(i6);
        int size = this.f2420j.size();
        while (i7 > 0) {
            if (i7 == i6) {
                return true;
            }
            int i8 = size - 1;
            if (size < 0) {
                return true;
            }
            i7 = this.f2420j.get(i7);
            size = i8;
        }
        return false;
    }

    /* renamed from: J */
    private boolean m2366J() {
        return this.f2427q != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: K */
    private void m2367K(Context context, int i6) {
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            int eventType = xml.getEventType();
            b bVar = null;
            while (true) {
                char c6 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    if (this.f2421k) {
                        System.out.println("parsing = " + name);
                    }
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c6 = 5;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                c6 = '\b';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -687739768:
                            if (name.equals("Include")) {
                                c6 = 7;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                c6 = '\t';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 312750793:
                            if (name.equals("OnClick")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1942574248:
                            if (name.equals("include")) {
                                c6 = 6;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    switch (c6) {
                        case 0:
                            m2371O(context, xml);
                            break;
                        case 1:
                            ArrayList<b> arrayList = this.f2415e;
                            bVar = new b(this, context, xml);
                            arrayList.add(bVar);
                            if (this.f2413c == null && !bVar.f2434b) {
                                this.f2413c = bVar;
                                if (bVar.f2444l != null) {
                                    this.f2413c.f2444l.m2481x(this.f2428r);
                                }
                            }
                            if (!bVar.f2434b) {
                                break;
                            } else {
                                if (bVar.f2435c == -1) {
                                    this.f2416f = bVar;
                                } else {
                                    this.f2417g.add(bVar);
                                }
                                this.f2415e.remove(bVar);
                                break;
                            }
                        case 2:
                            if (bVar == null) {
                                Log.v("MotionScene", " OnSwipe (" + context.getResources().getResourceEntryName(i6) + ".xml:" + xml.getLineNumber() + ")");
                            }
                            if (bVar == null) {
                                break;
                            } else {
                                bVar.f2444l = new C0430q(context, this.f2411a, xml);
                                break;
                            }
                        case 3:
                            if (bVar == null) {
                                break;
                            } else {
                                bVar.m2450u(context, xml);
                                break;
                            }
                        case 4:
                            this.f2412b = new C0453g(context, xml);
                            break;
                        case 5:
                            m2368L(context, xml);
                            break;
                        case 6:
                        case 7:
                            m2370N(context, xml);
                            break;
                        case '\b':
                            C0420g c0420g = new C0420g(context, xml);
                            if (bVar == null) {
                                break;
                            } else {
                                bVar.f2443k.add(c0420g);
                                break;
                            }
                        case '\t':
                            this.f2429s.m2505a(new C0432s(context, xml));
                            break;
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: L */
    private int m2368L(Context context, XmlPullParser xmlPullParser) {
        char c6;
        char c7;
        C0448b c0448b = new C0448b();
        c0448b.m2631Q(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int i6 = -1;
        int i7 = -1;
        for (int i8 = 0; i8 < attributeCount; i8++) {
            String attributeName = xmlPullParser.getAttributeName(i8);
            String attributeValue = xmlPullParser.getAttributeValue(i8);
            if (this.f2421k) {
                System.out.println("id string = " + attributeValue);
            }
            attributeName.hashCode();
            switch (attributeName.hashCode()) {
                case -1496482599:
                    if (attributeName.equals("deriveConstraintsFrom")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1153153640:
                    if (attributeName.equals("constraintRotate")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                    i7 = m2379r(context, attributeValue);
                    break;
                case 1:
                    try {
                        c0448b.f2835d = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.hashCode();
                        switch (attributeValue.hashCode()) {
                            case -768416914:
                                if (attributeValue.equals("x_left")) {
                                    c7 = 0;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 3317767:
                                if (attributeValue.equals("left")) {
                                    c7 = 1;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 3387192:
                                if (attributeValue.equals("none")) {
                                    c7 = 2;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 108511772:
                                if (attributeValue.equals("right")) {
                                    c7 = 3;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 1954540437:
                                if (attributeValue.equals("x_right")) {
                                    c7 = 4;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            default:
                                c7 = 65535;
                                break;
                        }
                        switch (c7) {
                            case 0:
                                c0448b.f2835d = 4;
                                break;
                            case 1:
                                c0448b.f2835d = 2;
                                break;
                            case 2:
                                c0448b.f2835d = 0;
                                break;
                            case 3:
                                c0448b.f2835d = 1;
                                break;
                            case 4:
                                c0448b.f2835d = 3;
                                break;
                        }
                    }
                    break;
                case 2:
                    i6 = m2379r(context, attributeValue);
                    this.f2419i.put(m2374a0(attributeValue), Integer.valueOf(i6));
                    c0448b.f2833b = C0414a.m2146c(context, i6);
                    break;
            }
        }
        if (i6 != -1) {
            if (this.f2411a.f2138c0 != 0) {
                c0448b.m2632R(true);
            }
            c0448b.m2628D(context, xmlPullParser);
            if (i7 != -1) {
                this.f2420j.put(i6, i7);
            }
            this.f2418h.put(i6, c0448b);
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public int m2369M(Context context, int i6) {
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return m2368L(context, xml);
                }
            }
            return -1;
        } catch (IOException e6) {
            e6.printStackTrace();
            return -1;
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
            return -1;
        }
    }

    /* renamed from: N */
    private void m2370N(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0451e.include);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            if (index == C0451e.include_constraintSet) {
                m2369M(context, obtainStyledAttributes.getResourceId(index, -1));
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: O */
    private void m2371O(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0451e.MotionScene);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            if (index == C0451e.MotionScene_defaultDuration) {
                int i7 = obtainStyledAttributes.getInt(index, this.f2422l);
                this.f2422l = i7;
                if (i7 < 8) {
                    this.f2422l = 8;
                }
            } else if (index == C0451e.MotionScene_layoutDuringTransition) {
                this.f2423m = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: S */
    private void m2372S(int i6, MotionLayout motionLayout) {
        C0448b c0448b = this.f2418h.get(i6);
        c0448b.f2834c = c0448b.f2833b;
        int i7 = this.f2420j.get(i6);
        if (i7 > 0) {
            m2372S(i7, motionLayout);
            C0448b c0448b2 = this.f2418h.get(i7);
            if (c0448b2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + C0414a.m2146c(this.f2411a.getContext(), i7));
                return;
            }
            c0448b.f2834c += "/" + c0448b2.f2834c;
            c0448b.m2630L(c0448b2);
        } else {
            c0448b.f2834c += "  layout";
            c0448b.m2629K(motionLayout);
        }
        c0448b.m2634h(c0448b);
    }

    /* renamed from: a0 */
    public static String m2374a0(String str) {
        if (str == null) {
            return "";
        }
        int indexOf = str.indexOf(47);
        return indexOf < 0 ? str : str.substring(indexOf + 1);
    }

    /* renamed from: r */
    private int m2379r(Context context, String str) {
        int i6;
        if (str.contains("/")) {
            i6 = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
            if (this.f2421k) {
                System.out.println("id getMap res = " + i6);
            }
        } else {
            i6 = -1;
        }
        if (i6 != -1) {
            return i6;
        }
        if (str.length() > 1) {
            return Integer.parseInt(str.substring(1));
        }
        Log.e("MotionScene", "error in parsing id");
        return i6;
    }

    /* renamed from: y */
    private int m2380y(int i6) {
        int m2675c;
        C0453g c0453g = this.f2412b;
        return (c0453g == null || (m2675c = c0453g.m2675c(i6, -1, -1)) == -1) ? i6 : m2675c;
    }

    /* renamed from: A */
    float m2381A() {
        b bVar = this.f2413c;
        if (bVar == null || bVar.f2444l == null) {
            return 0.0f;
        }
        return this.f2413c.f2444l.m2469l();
    }

    /* renamed from: B */
    float m2382B() {
        b bVar = this.f2413c;
        if (bVar == null || bVar.f2444l == null) {
            return 0.0f;
        }
        return this.f2413c.f2444l.m2470m();
    }

    /* renamed from: C */
    float m2383C() {
        b bVar = this.f2413c;
        if (bVar == null || bVar.f2444l == null) {
            return 0.0f;
        }
        return this.f2413c.f2444l.m2471n();
    }

    /* renamed from: D */
    float m2384D() {
        b bVar = this.f2413c;
        if (bVar == null || bVar.f2444l == null) {
            return 0.0f;
        }
        return this.f2413c.f2444l.m2472o();
    }

    /* renamed from: E */
    public float m2385E() {
        b bVar = this.f2413c;
        if (bVar != null) {
            return bVar.f2441i;
        }
        return 0.0f;
    }

    /* renamed from: F */
    int m2386F() {
        b bVar = this.f2413c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f2436d;
    }

    /* renamed from: G */
    public b m2387G(int i6) {
        Iterator<b> it = this.f2415e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f2433a == i6) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: H */
    public List<b> m2388H(int i6) {
        int m2380y = m2380y(i6);
        ArrayList arrayList = new ArrayList();
        Iterator<b> it = this.f2415e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f2436d == m2380y || next.f2435c == m2380y) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* renamed from: P */
    void m2389P(float f6, float f7) {
        b bVar = this.f2413c;
        if (bVar == null || bVar.f2444l == null) {
            return;
        }
        this.f2413c.f2444l.m2478u(f6, f7);
    }

    /* renamed from: Q */
    void m2390Q(float f6, float f7) {
        b bVar = this.f2413c;
        if (bVar == null || bVar.f2444l == null) {
            return;
        }
        this.f2413c.f2444l.m2479v(f6, f7);
    }

    /* renamed from: R */
    void m2391R(MotionEvent motionEvent, int i6, MotionLayout motionLayout) {
        MotionLayout.InterfaceC0410g interfaceC0410g;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f2427q == null) {
            this.f2427q = this.f2411a.m2099s0();
        }
        this.f2427q.mo2131b(motionEvent);
        if (i6 != -1) {
            int action = motionEvent.getAction();
            boolean z5 = false;
            if (action == 0) {
                this.f2430t = motionEvent.getRawX();
                this.f2431u = motionEvent.getRawY();
                this.f2424n = motionEvent;
                this.f2425o = false;
                if (this.f2413c.f2444l != null) {
                    RectF m2463f = this.f2413c.f2444l.m2463f(this.f2411a, rectF);
                    if (m2463f != null && !m2463f.contains(this.f2424n.getX(), this.f2424n.getY())) {
                        this.f2424n = null;
                        this.f2425o = true;
                        return;
                    }
                    RectF m2473p = this.f2413c.f2444l.m2473p(this.f2411a, rectF);
                    if (m2473p == null || m2473p.contains(this.f2424n.getX(), this.f2424n.getY())) {
                        this.f2426p = false;
                    } else {
                        this.f2426p = true;
                    }
                    this.f2413c.f2444l.m2480w(this.f2430t, this.f2431u);
                    return;
                }
                return;
            }
            if (action == 2 && !this.f2425o) {
                float rawY = motionEvent.getRawY() - this.f2431u;
                float rawX = motionEvent.getRawX() - this.f2430t;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.f2424n) == null) {
                    return;
                }
                b m2404i = m2404i(i6, rawX, rawY, motionEvent2);
                if (m2404i != null) {
                    motionLayout.setTransition(m2404i);
                    RectF m2473p2 = this.f2413c.f2444l.m2473p(this.f2411a, rectF);
                    if (m2473p2 != null && !m2473p2.contains(this.f2424n.getX(), this.f2424n.getY())) {
                        z5 = true;
                    }
                    this.f2426p = z5;
                    this.f2413c.f2444l.m2483z(this.f2430t, this.f2431u);
                }
            }
        }
        if (this.f2425o) {
            return;
        }
        b bVar = this.f2413c;
        if (bVar != null && bVar.f2444l != null && !this.f2426p) {
            this.f2413c.f2444l.m2476s(motionEvent, this.f2427q, i6, this);
        }
        this.f2430t = motionEvent.getRawX();
        this.f2431u = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (interfaceC0410g = this.f2427q) == null) {
            return;
        }
        interfaceC0410g.mo2130a();
        this.f2427q = null;
        int i7 = motionLayout.f2099H;
        if (i7 != -1) {
            m2403h(motionLayout, i7);
        }
    }

    /* renamed from: T */
    void m2392T(MotionLayout motionLayout) {
        for (int i6 = 0; i6 < this.f2418h.size(); i6++) {
            int keyAt = this.f2418h.keyAt(i6);
            if (m2365I(keyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            m2372S(keyAt, motionLayout);
        }
    }

    /* renamed from: U */
    public void m2393U(int i6, C0448b c0448b) {
        this.f2418h.put(i6, c0448b);
    }

    /* renamed from: V */
    public void m2394V(int i6) {
        b bVar = this.f2413c;
        if (bVar != null) {
            bVar.m2445E(i6);
        } else {
            this.f2422l = i6;
        }
    }

    /* renamed from: W */
    public void m2395W(boolean z5) {
        this.f2428r = z5;
        b bVar = this.f2413c;
        if (bVar == null || bVar.f2444l == null) {
            return;
        }
        this.f2413c.f2444l.m2481x(this.f2428r);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r2 != (-1)) goto L13;
     */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m2396X(int r7, int r8) {
        /*
            r6 = this;
            androidx.constraintlayout.widget.g r0 = r6.f2412b
            r1 = -1
            if (r0 == 0) goto L16
            int r0 = r0.m2675c(r7, r1, r1)
            if (r0 == r1) goto Lc
            goto Ld
        Lc:
            r0 = r7
        Ld:
            androidx.constraintlayout.widget.g r2 = r6.f2412b
            int r2 = r2.m2675c(r8, r1, r1)
            if (r2 == r1) goto L17
            goto L18
        L16:
            r0 = r7
        L17:
            r2 = r8
        L18:
            androidx.constraintlayout.motion.widget.p$b r3 = r6.f2413c
            if (r3 == 0) goto L2b
            int r3 = androidx.constraintlayout.motion.widget.C0429p.b.m2420a(r3)
            if (r3 != r8) goto L2b
            androidx.constraintlayout.motion.widget.p$b r3 = r6.f2413c
            int r3 = androidx.constraintlayout.motion.widget.C0429p.b.m2422c(r3)
            if (r3 != r7) goto L2b
            return
        L2b:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.p$b> r3 = r6.f2415e
            java.util.Iterator r3 = r3.iterator()
        L31:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L6b
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.p$b r4 = (androidx.constraintlayout.motion.widget.C0429p.b) r4
            int r5 = androidx.constraintlayout.motion.widget.C0429p.b.m2420a(r4)
            if (r5 != r2) goto L49
            int r5 = androidx.constraintlayout.motion.widget.C0429p.b.m2422c(r4)
            if (r5 == r0) goto L55
        L49:
            int r5 = androidx.constraintlayout.motion.widget.C0429p.b.m2420a(r4)
            if (r5 != r8) goto L31
            int r5 = androidx.constraintlayout.motion.widget.C0429p.b.m2422c(r4)
            if (r5 != r7) goto L31
        L55:
            r6.f2413c = r4
            if (r4 == 0) goto L6a
            androidx.constraintlayout.motion.widget.q r7 = androidx.constraintlayout.motion.widget.C0429p.b.m2431l(r4)
            if (r7 == 0) goto L6a
            androidx.constraintlayout.motion.widget.p$b r7 = r6.f2413c
            androidx.constraintlayout.motion.widget.q r7 = androidx.constraintlayout.motion.widget.C0429p.b.m2431l(r7)
            boolean r8 = r6.f2428r
            r7.m2481x(r8)
        L6a:
            return
        L6b:
            androidx.constraintlayout.motion.widget.p$b r7 = r6.f2416f
            java.util.ArrayList<androidx.constraintlayout.motion.widget.p$b> r3 = r6.f2417g
            java.util.Iterator r3 = r3.iterator()
        L73:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L87
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.p$b r4 = (androidx.constraintlayout.motion.widget.C0429p.b) r4
            int r5 = androidx.constraintlayout.motion.widget.C0429p.b.m2420a(r4)
            if (r5 != r8) goto L73
            r7 = r4
            goto L73
        L87:
            androidx.constraintlayout.motion.widget.p$b r8 = new androidx.constraintlayout.motion.widget.p$b
            r8.<init>(r6, r7)
            androidx.constraintlayout.motion.widget.C0429p.b.m2423d(r8, r0)
            androidx.constraintlayout.motion.widget.C0429p.b.m2421b(r8, r2)
            if (r0 == r1) goto L99
            java.util.ArrayList<androidx.constraintlayout.motion.widget.p$b> r7 = r6.f2415e
            r7.add(r8)
        L99:
            r6.f2413c = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.C0429p.m2396X(int, int):void");
    }

    /* renamed from: Y */
    public void m2397Y(b bVar) {
        this.f2413c = bVar;
        if (bVar == null || bVar.f2444l == null) {
            return;
        }
        this.f2413c.f2444l.m2481x(this.f2428r);
    }

    /* renamed from: Z */
    void m2398Z() {
        b bVar = this.f2413c;
        if (bVar == null || bVar.f2444l == null) {
            return;
        }
        this.f2413c.f2444l.m2459A();
    }

    /* renamed from: b0 */
    boolean m2399b0() {
        Iterator<b> it = this.f2415e.iterator();
        while (it.hasNext()) {
            if (it.next().f2444l != null) {
                return true;
            }
        }
        b bVar = this.f2413c;
        return (bVar == null || bVar.f2444l == null) ? false : true;
    }

    /* renamed from: c0 */
    public void m2400c0(int i6, View... viewArr) {
        this.f2429s.m2512i(i6, viewArr);
    }

    /* renamed from: f */
    public void m2401f(MotionLayout motionLayout, int i6) {
        Iterator<b> it = this.f2415e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f2445m.size() > 0) {
                Iterator it2 = next.f2445m.iterator();
                while (it2.hasNext()) {
                    ((b.a) it2.next()).m2456c(motionLayout);
                }
            }
        }
        Iterator<b> it3 = this.f2417g.iterator();
        while (it3.hasNext()) {
            b next2 = it3.next();
            if (next2.f2445m.size() > 0) {
                Iterator it4 = next2.f2445m.iterator();
                while (it4.hasNext()) {
                    ((b.a) it4.next()).m2456c(motionLayout);
                }
            }
        }
        Iterator<b> it5 = this.f2415e.iterator();
        while (it5.hasNext()) {
            b next3 = it5.next();
            if (next3.f2445m.size() > 0) {
                Iterator it6 = next3.f2445m.iterator();
                while (it6.hasNext()) {
                    ((b.a) it6.next()).m2454a(motionLayout, i6, next3);
                }
            }
        }
        Iterator<b> it7 = this.f2417g.iterator();
        while (it7.hasNext()) {
            b next4 = it7.next();
            if (next4.f2445m.size() > 0) {
                Iterator it8 = next4.f2445m.iterator();
                while (it8.hasNext()) {
                    ((b.a) it8.next()).m2454a(motionLayout, i6, next4);
                }
            }
        }
    }

    /* renamed from: g */
    public boolean m2402g(int i6, C0426m c0426m) {
        return this.f2429s.m2508d(i6, c0426m);
    }

    /* renamed from: h */
    boolean m2403h(MotionLayout motionLayout, int i6) {
        b bVar;
        if (m2366J() || this.f2414d) {
            return false;
        }
        Iterator<b> it = this.f2415e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f2446n != 0 && ((bVar = this.f2413c) != next || !bVar.m2444D(2))) {
                if (i6 == next.f2436d && (next.f2446n == 4 || next.f2446n == 2)) {
                    MotionLayout.TransitionState transitionState = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState);
                    motionLayout.setTransition(next);
                    if (next.f2446n == 4) {
                        motionLayout.m2104z0();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.m2090f0(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState);
                        motionLayout.m2101t0();
                    }
                    return true;
                }
                if (i6 == next.f2435c && (next.f2446n == 3 || next.f2446n == 1)) {
                    MotionLayout.TransitionState transitionState2 = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState2);
                    motionLayout.setTransition(next);
                    if (next.f2446n == 3) {
                        motionLayout.m2080B0();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.m2090f0(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState2);
                        motionLayout.m2101t0();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: i */
    public b m2404i(int i6, float f6, float f7, MotionEvent motionEvent) {
        if (i6 == -1) {
            return this.f2413c;
        }
        List<b> m2388H = m2388H(i6);
        RectF rectF = new RectF();
        float f8 = 0.0f;
        b bVar = null;
        for (b bVar2 : m2388H) {
            if (!bVar2.f2447o && bVar2.f2444l != null) {
                bVar2.f2444l.m2481x(this.f2428r);
                RectF m2473p = bVar2.f2444l.m2473p(this.f2411a, rectF);
                if (m2473p == null || motionEvent == null || m2473p.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF m2463f = bVar2.f2444l.m2463f(this.f2411a, rectF);
                    if (m2463f == null || motionEvent == null || m2463f.contains(motionEvent.getX(), motionEvent.getY())) {
                        float m2460a = bVar2.f2444l.m2460a(f6, f7);
                        if (bVar2.f2444l.f2473l && motionEvent != null) {
                            m2460a = ((float) (Math.atan2(f7 + r10, f6 + r9) - Math.atan2(motionEvent.getX() - bVar2.f2444l.f2470i, motionEvent.getY() - bVar2.f2444l.f2471j))) * 10.0f;
                        }
                        float f9 = m2460a * (bVar2.f2435c == i6 ? -1.0f : 1.1f);
                        if (f9 > f8) {
                            bVar = bVar2;
                            f8 = f9;
                        }
                    }
                }
            }
        }
        return bVar;
    }

    /* renamed from: j */
    public int m2405j() {
        b bVar = this.f2413c;
        if (bVar != null) {
            return bVar.f2448p;
        }
        return -1;
    }

    /* renamed from: k */
    int m2406k() {
        b bVar = this.f2413c;
        if (bVar == null || bVar.f2444l == null) {
            return 0;
        }
        return this.f2413c.f2444l.m2461d();
    }

    /* renamed from: l */
    C0448b m2407l(int i6) {
        return m2408m(i6, -1, -1);
    }

    /* renamed from: m */
    C0448b m2408m(int i6, int i7, int i8) {
        C0448b c0448b;
        int m2675c;
        if (this.f2421k) {
            System.out.println("id " + i6);
            System.out.println("size " + this.f2418h.size());
        }
        C0453g c0453g = this.f2412b;
        if (c0453g != null && (m2675c = c0453g.m2675c(i6, i7, i8)) != -1) {
            i6 = m2675c;
        }
        if (this.f2418h.get(i6) == null) {
            Log.e("MotionScene", "Warning could not find ConstraintSet id/" + C0414a.m2146c(this.f2411a.getContext(), i6) + " In MotionScene");
            SparseArray<C0448b> sparseArray = this.f2418h;
            c0448b = sparseArray.get(sparseArray.keyAt(0));
        } else {
            c0448b = this.f2418h.get(i6);
        }
        return c0448b;
    }

    /* renamed from: n */
    public int[] m2409n() {
        int size = this.f2418h.size();
        int[] iArr = new int[size];
        for (int i6 = 0; i6 < size; i6++) {
            iArr[i6] = this.f2418h.keyAt(i6);
        }
        return iArr;
    }

    /* renamed from: o */
    public ArrayList<b> m2410o() {
        return this.f2415e;
    }

    /* renamed from: p */
    public int m2411p() {
        b bVar = this.f2413c;
        return bVar != null ? bVar.f2440h : this.f2422l;
    }

    /* renamed from: q */
    int m2412q() {
        b bVar = this.f2413c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f2435c;
    }

    /* renamed from: s */
    public Interpolator m2413s() {
        int i6 = this.f2413c.f2437e;
        if (i6 == -2) {
            return AnimationUtils.loadInterpolator(this.f2411a.getContext(), this.f2413c.f2439g);
        }
        if (i6 == -1) {
            return new a(this, C2945c.m15123c(this.f2413c.f2438f));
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

    /* renamed from: t */
    public void m2414t(C0426m c0426m) {
        b bVar = this.f2413c;
        if (bVar != null) {
            Iterator it = bVar.f2443k.iterator();
            while (it.hasNext()) {
                ((C0420g) it.next()).m2240b(c0426m);
            }
        } else {
            b bVar2 = this.f2416f;
            if (bVar2 != null) {
                Iterator it2 = bVar2.f2443k.iterator();
                while (it2.hasNext()) {
                    ((C0420g) it2.next()).m2240b(c0426m);
                }
            }
        }
    }

    /* renamed from: u */
    float m2415u() {
        b bVar = this.f2413c;
        if (bVar == null || bVar.f2444l == null) {
            return 0.0f;
        }
        return this.f2413c.f2444l.m2464g();
    }

    /* renamed from: v */
    float m2416v() {
        b bVar = this.f2413c;
        if (bVar == null || bVar.f2444l == null) {
            return 0.0f;
        }
        return this.f2413c.f2444l.m2465h();
    }

    /* renamed from: w */
    boolean m2417w() {
        b bVar = this.f2413c;
        if (bVar == null || bVar.f2444l == null) {
            return false;
        }
        return this.f2413c.f2444l.m2466i();
    }

    /* renamed from: x */
    float m2418x(float f6, float f7) {
        b bVar = this.f2413c;
        if (bVar == null || bVar.f2444l == null) {
            return 0.0f;
        }
        return this.f2413c.f2444l.m2467j(f6, f7);
    }

    /* renamed from: z */
    int m2419z() {
        b bVar = this.f2413c;
        if (bVar == null || bVar.f2444l == null) {
            return 0;
        }
        return this.f2413c.f2444l.m2468k();
    }
}
