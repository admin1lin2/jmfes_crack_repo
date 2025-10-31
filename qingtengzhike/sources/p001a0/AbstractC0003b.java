package p001a0;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.C0664b1;
import java.util.ArrayList;
import p001a0.AbstractC0003b;
import p001a0.C0002a;

/* renamed from: a0.b */
/* loaded from: classes.dex */
public abstract class AbstractC0003b<T extends AbstractC0003b<T>> implements C0002a.b {

    /* renamed from: m */
    public static final r f14m = new f("translationX");

    /* renamed from: n */
    public static final r f15n = new g("translationY");

    /* renamed from: o */
    public static final r f16o = new h("translationZ");

    /* renamed from: p */
    public static final r f17p = new i("scaleX");

    /* renamed from: q */
    public static final r f18q = new j("scaleY");

    /* renamed from: r */
    public static final r f19r = new k("rotation");

    /* renamed from: s */
    public static final r f20s = new l("rotationX");

    /* renamed from: t */
    public static final r f21t = new m("rotationY");

    /* renamed from: u */
    public static final r f22u = new n("x");

    /* renamed from: v */
    public static final r f23v = new a("y");

    /* renamed from: w */
    public static final r f24w = new b("z");

    /* renamed from: x */
    public static final r f25x = new c("alpha");

    /* renamed from: y */
    public static final r f26y = new d("scrollX");

    /* renamed from: z */
    public static final r f27z = new e("scrollY");

    /* renamed from: d */
    final Object f31d;

    /* renamed from: e */
    final AbstractC0004c f32e;

    /* renamed from: j */
    private float f37j;

    /* renamed from: a */
    float f28a = 0.0f;

    /* renamed from: b */
    float f29b = Float.MAX_VALUE;

    /* renamed from: c */
    boolean f30c = false;

    /* renamed from: f */
    boolean f33f = false;

    /* renamed from: g */
    float f34g = Float.MAX_VALUE;

    /* renamed from: h */
    float f35h = -Float.MAX_VALUE;

    /* renamed from: i */
    private long f36i = 0;

    /* renamed from: k */
    private final ArrayList<p> f38k = new ArrayList<>();

    /* renamed from: l */
    private final ArrayList<q> f39l = new ArrayList<>();

    /* renamed from: a0.b$a */
    static class a extends r {
        a(String str) {
            super(str, null);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(View view) {
            return view.getY();
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(View view, float f6) {
            view.setY(f6);
        }
    }

    /* renamed from: a0.b$b */
    static class b extends r {
        b(String str) {
            super(str, null);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(View view) {
            return C0664b1.m3583R(view);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(View view, float f6) {
            C0664b1.m3586S0(view, f6);
        }
    }

    /* renamed from: a0.b$c */
    static class c extends r {
        c(String str) {
            super(str, null);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(View view) {
            return view.getAlpha();
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(View view, float f6) {
            view.setAlpha(f6);
        }
    }

    /* renamed from: a0.b$d */
    static class d extends r {
        d(String str) {
            super(str, null);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(View view) {
            return view.getScrollX();
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(View view, float f6) {
            view.setScrollX((int) f6);
        }
    }

    /* renamed from: a0.b$e */
    static class e extends r {
        e(String str) {
            super(str, null);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(View view) {
            return view.getScrollY();
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(View view, float f6) {
            view.setScrollY((int) f6);
        }
    }

    /* renamed from: a0.b$f */
    static class f extends r {
        f(String str) {
            super(str, null);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(View view) {
            return view.getTranslationX();
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(View view, float f6) {
            view.setTranslationX(f6);
        }
    }

    /* renamed from: a0.b$g */
    static class g extends r {
        g(String str) {
            super(str, null);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(View view) {
            return view.getTranslationY();
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(View view, float f6) {
            view.setTranslationY(f6);
        }
    }

    /* renamed from: a0.b$h */
    static class h extends r {
        h(String str) {
            super(str, null);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(View view) {
            return C0664b1.m3577O(view);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(View view, float f6) {
            C0664b1.m3582Q0(view, f6);
        }
    }

    /* renamed from: a0.b$i */
    static class i extends r {
        i(String str) {
            super(str, null);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(View view) {
            return view.getScaleX();
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(View view, float f6) {
            view.setScaleX(f6);
        }
    }

    /* renamed from: a0.b$j */
    static class j extends r {
        j(String str) {
            super(str, null);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(View view) {
            return view.getScaleY();
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(View view, float f6) {
            view.setScaleY(f6);
        }
    }

    /* renamed from: a0.b$k */
    static class k extends r {
        k(String str) {
            super(str, null);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(View view) {
            return view.getRotation();
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(View view, float f6) {
            view.setRotation(f6);
        }
    }

    /* renamed from: a0.b$l */
    static class l extends r {
        l(String str) {
            super(str, null);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(View view) {
            return view.getRotationX();
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(View view, float f6) {
            view.setRotationX(f6);
        }
    }

    /* renamed from: a0.b$m */
    static class m extends r {
        m(String str) {
            super(str, null);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(View view) {
            return view.getRotationY();
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(View view, float f6) {
            view.setRotationY(f6);
        }
    }

    /* renamed from: a0.b$n */
    static class n extends r {
        n(String str) {
            super(str, null);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(View view) {
            return view.getX();
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(View view, float f6) {
            view.setX(f6);
        }
    }

    /* renamed from: a0.b$o */
    static class o {

        /* renamed from: a */
        float f40a;

        /* renamed from: b */
        float f41b;

        o() {
        }
    }

    /* renamed from: a0.b$p */
    public interface p {
        /* renamed from: a */
        void m54a(AbstractC0003b abstractC0003b, boolean z5, float f6, float f7);
    }

    /* renamed from: a0.b$q */
    public interface q {
        /* renamed from: a */
        void m55a(AbstractC0003b abstractC0003b, float f6, float f7);
    }

    /* renamed from: a0.b$r */
    public static abstract class r extends AbstractC0004c<View> {
        private r(String str) {
            super(str);
        }

        /* synthetic */ r(String str, f fVar) {
            this(str);
        }
    }

    <K> AbstractC0003b(K k6, AbstractC0004c<K> abstractC0004c) {
        float f6;
        this.f31d = k6;
        this.f32e = abstractC0004c;
        if (abstractC0004c == f19r || abstractC0004c == f20s || abstractC0004c == f21t) {
            f6 = 0.1f;
        } else {
            if (abstractC0004c == f25x || abstractC0004c == f17p || abstractC0004c == f18q) {
                this.f37j = 0.00390625f;
                return;
            }
            f6 = 1.0f;
        }
        this.f37j = f6;
    }

    /* renamed from: b */
    private void m14b(boolean z5) {
        this.f33f = false;
        C0002a.m5d().m10g(this);
        this.f36i = 0L;
        this.f30c = false;
        for (int i6 = 0; i6 < this.f38k.size(); i6++) {
            if (this.f38k.get(i6) != null) {
                this.f38k.get(i6).m54a(this, z5, this.f29b, this.f28a);
            }
        }
        m16f(this.f38k);
    }

    /* renamed from: c */
    private float m15c() {
        return this.f32e.mo24a(this.f31d);
    }

    /* renamed from: f */
    private static <T> void m16f(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    /* renamed from: j */
    private void m17j() {
        if (this.f33f) {
            return;
        }
        this.f33f = true;
        if (!this.f30c) {
            this.f29b = m15c();
        }
        float f6 = this.f29b;
        if (f6 > this.f34g || f6 < this.f35h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        C0002a.m5d().m7a(this, 0L);
    }

    @Override // p001a0.C0002a.b
    /* renamed from: a */
    public boolean mo12a(long j6) {
        long j7 = this.f36i;
        if (j7 == 0) {
            this.f36i = j6;
            m20g(this.f29b);
            return false;
        }
        this.f36i = j6;
        boolean mo23k = mo23k(j6 - j7);
        float min = Math.min(this.f29b, this.f34g);
        this.f29b = min;
        float max = Math.max(min, this.f35h);
        this.f29b = max;
        m20g(max);
        if (mo23k) {
            m14b(false);
        }
        return mo23k;
    }

    /* renamed from: d */
    float m18d() {
        return this.f37j * 0.75f;
    }

    /* renamed from: e */
    public boolean m19e() {
        return this.f33f;
    }

    /* renamed from: g */
    void m20g(float f6) {
        this.f32e.mo25b(this.f31d, f6);
        for (int i6 = 0; i6 < this.f39l.size(); i6++) {
            if (this.f39l.get(i6) != null) {
                this.f39l.get(i6).m55a(this, this.f29b, this.f28a);
            }
        }
        m16f(this.f39l);
    }

    /* renamed from: h */
    public T m21h(float f6) {
        this.f29b = f6;
        this.f30c = true;
        return this;
    }

    /* renamed from: i */
    public void mo22i() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f33f) {
            return;
        }
        m17j();
    }

    /* renamed from: k */
    abstract boolean mo23k(long j6);
}
