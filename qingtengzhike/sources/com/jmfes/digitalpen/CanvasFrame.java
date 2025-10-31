package com.jmfes.digitalpen;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.google.gson.AbstractC1911i;
import com.google.gson.C1906d;
import com.google.gson.C1908f;
import com.google.gson.C1926k;
import com.google.gson.C1927l;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import okhttp3.AbstractC3118z;
import okhttp3.C3075a0;
import okhttp3.C3115w;
import okhttp3.C3116x;
import okhttp3.C3117y;
import okhttp3.InterfaceC3081e;
import okhttp3.InterfaceC3082f;
import org.json.JSONException;
import org.json.JSONObject;
import p075k3.C2621a;
import p153w3.C3459b;

/* loaded from: classes.dex */
public class CanvasFrame extends LinearLayout {

    /* renamed from: l */
    public static final C3115w f9602l = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: c */
    private C2294t f9603c;

    /* renamed from: f */
    final C3116x f9604f;

    /* renamed from: g */
    private String f9605g;

    /* renamed from: h */
    private Context f9606h;

    /* renamed from: i */
    public SignatureView f9607i;

    /* renamed from: j */
    Matrix f9608j;

    /* renamed from: k */
    public ViewOnTouchListenerC2004b f9609k;

    public class SignatureView extends View {

        /* renamed from: c */
        private float f9610c;

        /* renamed from: f */
        private Bitmap f9611f;

        /* renamed from: g */
        private Paint f9612g;

        /* renamed from: h */
        private Path f9613h;

        /* renamed from: i */
        public ArrayList<C2002c> f9614i;

        /* renamed from: j */
        C2002c f9615j;

        /* renamed from: k */
        boolean f9616k;

        /* renamed from: l */
        C3459b f9617l;

        /* renamed from: m */
        private final RectF f9618m;

        /* renamed from: n */
        int f9619n;

        /* renamed from: o */
        int f9620o;

        /* renamed from: p */
        int f9621p;

        /* renamed from: q */
        int f9622q;

        /* renamed from: r */
        String f9623r;

        /* renamed from: s */
        String f9624s;

        /* renamed from: t */
        C1908f f9625t;

        /* renamed from: u */
        int f9626u;

        /* renamed from: v */
        int f9627v;

        /* renamed from: w */
        public ArrayList<C2002c> f9628w;

        /* renamed from: com.jmfes.digitalpen.CanvasFrame$SignatureView$a */
        class C2000a implements InterfaceC3082f {
            C2000a() {
            }

            @Override // okhttp3.InterfaceC3082f
            /* renamed from: a */
            public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
                Log.d("CanvasFrame_tag", "respStr: " + c3075a0.m15383c().m15415l());
            }

            @Override // okhttp3.InterfaceC3082f
            /* renamed from: b */
            public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
            }
        }

        /* renamed from: com.jmfes.digitalpen.CanvasFrame$SignatureView$b */
        class C2001b implements InterfaceC3082f {

            /* renamed from: com.jmfes.digitalpen.CanvasFrame$SignatureView$b$a */
            class a extends C2621a<List<StrokeBean>> {
                a() {
                }
            }

            C2001b() {
            }

            @Override // okhttp3.InterfaceC3082f
            /* renamed from: a */
            public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("CanvasFrame_tag", "respStr: " + m15415l);
                try {
                    new JSONObject(m15415l);
                    List list = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                    Log.d("repStrokes.size()", list.size() + "");
                    if (list.size() == 0) {
                        return;
                    }
                    String str = ((StrokeBean) list.get(0)).getSave_strokes().toString();
                    Log.d("repStrokes.get(0)", str);
                    SignatureView.this.m11595i(str);
                } catch (JSONException unused) {
                }
            }

            @Override // okhttp3.InterfaceC3082f
            /* renamed from: b */
            public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
            }
        }

        /* renamed from: com.jmfes.digitalpen.CanvasFrame$SignatureView$c */
        public class C2002c {

            /* renamed from: a */
            private ArrayList<C3459b> f9633a;

            /* renamed from: b */
            public int f9634b;

            /* renamed from: c */
            public Path f9635c;

            /* renamed from: d */
            ArrayList<a> f9636d = new ArrayList<>();

            /* renamed from: e */
            int f9637e;

            /* renamed from: com.jmfes.digitalpen.CanvasFrame$SignatureView$c$a */
            public class a {

                /* renamed from: a */
                public float f9639a;

                /* renamed from: b */
                public float f9640b;

                public a(float f6, float f7) {
                    this.f9639a = f6;
                    this.f9640b = f7;
                }
            }

            public C2002c() {
                this.f9633a = null;
                this.f9633a = new ArrayList<>();
                for (int i6 = 0; i6 < 4; i6++) {
                    this.f9636d.add(new a(0.0f, 0.0f));
                }
            }

            /* renamed from: a */
            private a m11598a(int i6, int i7, int i8, int i9) {
                float f6 = DrawActivity.f9854B;
                float f7 = DrawActivity.f9855C;
                float f8 = i6;
                if (f8 < f6) {
                    f6 = f8 * (i8 / f6);
                }
                float f9 = i7;
                if (f9 < f7) {
                    f7 = f9 * (i9 / f7);
                }
                return new a(f6, f7);
            }

            /* renamed from: f */
            private void m11601f(int i6, int i7, int i8, int i9) {
                if (i6 == 0 || i7 == 0) {
                    return;
                }
                try {
                    if (m11602g() == null || m11602g().size() <= 0) {
                        return;
                    }
                    if (this.f9635c == null) {
                        this.f9635c = new Path();
                        this.f9637e = 0;
                    }
                    for (int i10 = i8; i10 < i9; i10++) {
                        C3459b c3459b = m11602g().get(i10);
                        a m11598a = m11598a(c3459b.f14405c, c3459b.f14406d, i6, i7);
                        if (i10 == 0) {
                            this.f9636d.set(0, m11598a);
                            this.f9635c.moveTo(this.f9636d.get(0).f9639a, this.f9636d.get(0).f9640b);
                        } else {
                            float f6 = m11598a.f9639a - this.f9636d.get(0).f9639a;
                            float f7 = m11598a.f9640b - this.f9636d.get(0).f9640b;
                            this.f9635c.cubicTo(this.f9636d.get(0).f9639a, this.f9636d.get(0).f9640b, (f6 / 3.0f) + this.f9636d.get(0).f9639a, (f7 / 3.0f) + this.f9636d.get(0).f9640b, ((f6 * 2.0f) / 3.0f) + this.f9636d.get(0).f9639a, ((f7 * 2.0f) / 3.0f) + this.f9636d.get(0).f9640b);
                            this.f9636d.set(0, m11598a);
                        }
                    }
                    this.f9634b = i9;
                } catch (Exception e6) {
                    e6.printStackTrace();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: g */
            public ArrayList<C3459b> m11602g() {
                return this.f9633a;
            }

            /* renamed from: d */
            public boolean m11603d(C3459b c3459b) {
                this.f9633a.add(c3459b);
                return true;
            }

            /* renamed from: e */
            public void m11604e(int i6, int i7) {
                m11601f(i6, i7, this.f9634b, this.f9633a.size());
            }
        }

        public SignatureView(Context context) {
            super(context);
            this.f9610c = 2.0f;
            this.f9611f = null;
            this.f9612g = new Paint();
            this.f9613h = new Path();
            this.f9614i = new ArrayList<>();
            this.f9615j = new C2002c();
            this.f9618m = new RectF();
            this.f9619n = DrawActivity.f9854B;
            this.f9620o = DrawActivity.f9855C;
            this.f9621p = 0;
            this.f9622q = 0;
            this.f9623r = "";
            this.f9624s = "";
            this.f9625t = new C1908f();
            this.f9626u = 1080;
            this.f9627v = 1920;
            this.f9628w = new ArrayList<>();
            m11587d(context);
        }

        /* renamed from: d */
        private void m11587d(Context context) {
            setWillNotDraw(false);
            this.f9612g.setAntiAlias(true);
            this.f9612g.setColor(-16777216);
            this.f9612g.setStyle(Paint.Style.STROKE);
            this.f9612g.setStrokeJoin(Paint.Join.ROUND);
            this.f9612g.setStrokeCap(Paint.Cap.ROUND);
            this.f9612g.setStrokeWidth(this.f9610c);
            this.f9612g.setDither(true);
            this.f9613h.reset();
        }

        /* renamed from: a */
        public void m11588a(C3459b c3459b) {
            Log.e("CanvasFrame_tag", "this.CoordinateInfo:" + c3459b.f14404b + "," + c3459b.f14405c + "," + c3459b.f14406d);
            this.f9624s = c3459b.f14404b;
            int i6 = c3459b.f14403a;
            if (i6 == 1) {
                int i7 = this.f9619n;
                int i8 = c3459b.f14405c;
                if (i7 > i8) {
                    this.f9619n = i8;
                }
                int i9 = this.f9620o;
                int i10 = c3459b.f14406d;
                if (i9 > i10) {
                    this.f9620o = i10;
                }
                if (this.f9621p < i8) {
                    this.f9621p = i8;
                }
                if (this.f9622q < i10) {
                    this.f9622q = i10;
                }
                if (this.f9621p > 5600) {
                    this.f9622q = 5600;
                }
                if (this.f9622q > 7920) {
                    this.f9622q = 7920;
                }
            }
            if (i6 == 1) {
                if (this.f9616k) {
                    this.f9616k = false;
                }
                this.f9615j.m11603d(c3459b);
                this.f9617l = c3459b;
                if (this.f9615j.f9633a.size() % 3 != 0) {
                    return;
                } else {
                    this.f9615j.m11604e(getWidth(), getHeight());
                }
            } else {
                if (i6 == 0) {
                    this.f9616k = true;
                    C2002c c2002c = new C2002c();
                    this.f9615j = c2002c;
                    this.f9614i.add(c2002c);
                    return;
                }
                if (i6 != 2) {
                    return;
                }
                this.f9615j.m11604e(getWidth(), getHeight());
                Log.d("addDot", "onaddDot: " + this.f9614i.size());
            }
            invalidate();
        }

        /* renamed from: b */
        public void m11589b() {
            this.f9614i = new ArrayList<>();
            this.f9615j = new C2002c();
            this.f9619n = DrawActivity.f9854B;
            this.f9620o = DrawActivity.f9855C;
            this.f9621p = 0;
            this.f9622q = 0;
            this.f9624s = "";
            invalidate();
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String m11590c(java.lang.String r5) {
            /*
                r4 = this;
                if (r5 == 0) goto L54
                int r0 = r5.length()
                if (r0 != 0) goto L9
                goto L54
            L9:
                java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
                r0.<init>()
                r1 = 0
                java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L21 java.io.IOException -> L23
                r2.<init>(r0)     // Catch: java.lang.Throwable -> L21 java.io.IOException -> L23
                byte[] r1 = r5.getBytes()     // Catch: java.io.IOException -> L1f java.lang.Throwable -> L47
                r2.write(r1)     // Catch: java.io.IOException -> L1f java.lang.Throwable -> L47
                r2.close()     // Catch: java.io.IOException -> L30
                goto L34
            L1f:
                r1 = move-exception
                goto L27
            L21:
                r5 = move-exception
                goto L49
            L23:
                r2 = move-exception
                r3 = r2
                r2 = r1
                r1 = r3
            L27:
                r1.printStackTrace()     // Catch: java.lang.Throwable -> L47
                if (r2 == 0) goto L34
                r2.close()     // Catch: java.io.IOException -> L30
                goto L34
            L30:
                r1 = move-exception
                r1.printStackTrace()
            L34:
                int r1 = android.os.Build.VERSION.SDK_INT
                r2 = 26
                if (r1 < r2) goto L46
                java.util.Base64$Encoder r5 = com.jmfes.digitalpen.C2270h.m12320a()
                byte[] r0 = r0.toByteArray()
                java.lang.String r5 = com.jmfes.digitalpen.C2272i.m12324a(r5, r0)
            L46:
                return r5
            L47:
                r5 = move-exception
                r1 = r2
            L49:
                if (r1 == 0) goto L53
                r1.close()     // Catch: java.io.IOException -> L4f
                goto L53
            L4f:
                r0 = move-exception
                r0.printStackTrace()
            L53:
                throw r5
            L54:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.CanvasFrame.SignatureView.m11590c(java.lang.String):java.lang.String");
        }

        /* renamed from: e */
        public void m11591e() {
            Matrix matrix = getMatrix();
            float height = getHeight();
            Log.e("CanvasFrame_tag", "getHeight():" + height);
            CanvasFrame.this.f9608j.set(matrix);
            float[] fArr = new float[9];
            CanvasFrame.this.f9608j.getValues(fArr);
            CanvasFrame.this.f9608j.postTranslate(CanvasFrame.this.f9609k.m11607c(fArr, 0.0f), CanvasFrame.this.f9609k.m11608d(fArr, height));
            CanvasFrame canvasFrame = CanvasFrame.this;
            canvasFrame.setMatrix(canvasFrame.f9608j);
        }

        /* renamed from: f */
        public void m11592f(int i6) {
            Matrix matrix = getMatrix();
            float height = (getHeight() * i6) / DrawActivity.f9855C;
            CanvasFrame.this.f9608j.set(matrix);
            CanvasFrame.this.f9608j.getValues(new float[9]);
            CanvasFrame.this.f9608j.postTranslate(0.0f, height);
            CanvasFrame canvasFrame = CanvasFrame.this;
            canvasFrame.setMatrix(canvasFrame.f9608j);
        }

        /* renamed from: g */
        public void m11593g() {
            String account = CanvasFrame.this.f9603c.m12385k().getAccount();
            if (account == "" || account == null) {
                return;
            }
            CanvasFrame canvasFrame = CanvasFrame.this;
            canvasFrame.f9605g = canvasFrame.f9603c.m12384j();
            Log.i("CanvasFrame_tag", "current thread is " + Thread.currentThread().getName());
            C1906d c1906d = new C1906d();
            HashMap hashMap = new HashMap();
            hashMap.put("username", account);
            String m11022r = c1906d.m11022r(hashMap);
            Log.d("CanvasFrame_tag", "formdata: " + m11022r);
            Log.d("CanvasFrame_tag", "token: " + CanvasFrame.this.f9605g);
            CanvasFrame.this.f9604f.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getSaveStrokes").m15964a("Authorization", "bearer " + CanvasFrame.this.f9605g).m15969f(AbstractC3118z.m15973c(m11022r, CanvasFrame.f9602l)).m15965b()).mo15439f(new C2001b());
        }

        /* renamed from: h */
        public void m11594h(String str, int i6, int i7, String str2) {
            if (str == null || str == "") {
                return;
            }
            String m11597k = m11597k(str);
            Log.e("CanvasFrame_tag", m11597k);
            C1908f m11050d = new C1927l().m11120b(m11597k).m11050d();
            this.f9626u = i6;
            this.f9627v = i7;
            this.f9625t = m11050d;
            this.f9623r = str2;
            invalidate();
        }

        /* renamed from: i */
        public void m11595i(String str) {
            if (str == null || str == "") {
                Log.d("resetLastByStokes", " return ");
                return;
            }
            String m11597k = m11597k(str);
            Log.e("CanvasFrame_tag", m11597k);
            C1927l c1927l = new C1927l();
            C1908f m11050d = c1927l.m11120b(m11597k).m11050d();
            for (int i6 = 0; i6 < m11050d.size(); i6++) {
                C1908f m11050d2 = c1927l.m11120b(String.valueOf(m11050d.m11048n(i6).m11051e().m11118o("d"))).m11050d();
                C3459b c3459b = null;
                int i7 = 0;
                while (i7 < m11050d2.size()) {
                    C1926k m11051e = m11050d2.m11048n(i7).m11051e();
                    C3459b c3459b2 = new C3459b(m11051e.m11118o("a").mo11044c(), m11051e.m11118o("b").mo11044c(), m11051e.m11118o("c").mo11046h(), m11051e.m11118o("d").mo11044c(), m11051e.m11118o("e").mo11044c(), m11051e.m11118o("f").mo11044c(), m11051e.m11118o("g").mo11044c(), m11051e.m11118o("h").mo11045g(), m11051e.m11118o("i").mo11042a(), m11051e.m11118o("j").mo11044c(), m11051e.m11118o("k").mo11044c());
                    if (i7 == 0) {
                        m11588a(new C3459b(2, 0, "null", 0, 0, 0, 25, c3459b2.f14409g - 1, false, 0, 0));
                    }
                    m11588a(c3459b2);
                    i7++;
                    c3459b = c3459b2;
                }
                if (c3459b != null) {
                    m11588a(new C3459b(2, 0, c3459b.f14404b, 0, 0, 0, 25, c3459b.f14409g + 1, false, 0, 0));
                }
            }
        }

        /* renamed from: j */
        public String m11596j(Integer num) {
            Log.d("save", "onGetStrokes: " + this.f9614i.size());
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < this.f9614i.size(); i6++) {
                Log.d("resetLast", "onGet Save_strokes: " + i6);
                ArrayList m11602g = this.f9614i.get(i6).m11602g();
                ArrayList arrayList2 = new ArrayList();
                for (int i7 = 0; i7 < m11602g.size(); i7++) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("a", Integer.valueOf(((C3459b) m11602g.get(i7)).f14410h));
                    hashMap.put("b", Integer.valueOf(((C3459b) m11602g.get(i7)).f14403a));
                    hashMap.put("c", ((C3459b) m11602g.get(i7)).f14404b);
                    hashMap.put("d", Integer.valueOf(((C3459b) m11602g.get(i7)).f14405c));
                    hashMap.put("e", Integer.valueOf(((C3459b) m11602g.get(i7)).f14406d));
                    hashMap.put("f", Integer.valueOf(((C3459b) m11602g.get(i7)).f14407e));
                    hashMap.put("g", Integer.valueOf(((C3459b) m11602g.get(i7)).f14408f));
                    hashMap.put("h", Long.valueOf(((C3459b) m11602g.get(i7)).f14409g));
                    hashMap.put("i", Boolean.valueOf(((C3459b) m11602g.get(i7)).f14411i));
                    hashMap.put("j", Integer.valueOf(((C3459b) m11602g.get(i7)).f14412j));
                    hashMap.put("k", Integer.valueOf(((C3459b) m11602g.get(i7)).f14413k));
                    Log.d("resetLastDot" + i6, "onGet json: " + hashMap.toString());
                    arrayList2.add(hashMap);
                }
                HashMap hashMap2 = new HashMap();
                hashMap2.put("d", arrayList2);
                arrayList.add(hashMap2);
            }
            invalidate();
            String account = CanvasFrame.this.f9603c.m12385k().getAccount();
            CanvasFrame canvasFrame = CanvasFrame.this;
            canvasFrame.f9605g = canvasFrame.f9603c.m12384j();
            Long m12376a = CanvasFrame.this.f9603c.m12376a();
            String m12382h = CanvasFrame.this.f9603c.m12382h();
            Log.i("CanvasFrame_tag", "current thread is " + Thread.currentThread().getName());
            C1906d c1906d = new C1906d();
            String m11590c = m11590c(c1906d.m11022r(arrayList));
            if (account != "" && account != null) {
                HashMap hashMap3 = new HashMap();
                hashMap3.put("username", account);
                hashMap3.put("assign_id", m12376a);
                hashMap3.put("question_id", m12382h);
                hashMap3.put("save_strokes", m11590c);
                hashMap3.put("page_index", num);
                String m11022r = c1906d.m11022r(hashMap3);
                Log.d("CanvasFrame_tag", "formdata: " + m11022r);
                Log.d("CanvasFrame_tag", "token: " + CanvasFrame.this.f9605g);
                CanvasFrame.this.f9604f.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/setSaveStrokes").m15964a("Authorization", "bearer " + CanvasFrame.this.f9605g).m15969f(AbstractC3118z.m15973c(m11022r, CanvasFrame.f9602l)).m15965b()).mo15439f(new C2000a());
            }
            return m11590c;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:29:0x003d
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
            */
        /* renamed from: k */
        public java.lang.String m11597k(java.lang.String r8) {
            /*
                r7 = this;
                r0 = 0
                if (r8 != 0) goto L4
                return r0
            L4:
                java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
                r1.<init>()
                int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L55
                r3 = 26
                if (r2 < r3) goto L18
                java.util.Base64$Decoder r2 = com.jmfes.digitalpen.C2266f.m12308a()     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L55
                byte[] r8 = com.jmfes.digitalpen.C2268g.m12310a(r2, r8)     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L55
                goto L19
            L18:
                r8 = r0
            L19:
                java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L55
                r2.<init>(r8)     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L55
                java.util.zip.GZIPInputStream r8 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
                r8.<init>(r2)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
                r3 = 1024(0x400, float:1.435E-42)
                byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
            L27:
                int r4 = r8.read(r3)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
                r5 = -1
                if (r4 == r5) goto L33
                r5 = 0
                r1.write(r3, r5, r4)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
                goto L27
            L33:
                java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
                r8.close()     // Catch: java.io.IOException -> L3a
            L3a:
                r2.close()     // Catch: java.io.IOException -> L3d
            L3d:
                r1.close()     // Catch: java.io.IOException -> L68
                goto L68
            L41:
                r0 = move-exception
                r6 = r0
                r0 = r8
                r8 = r6
                goto L6c
            L46:
                r3 = move-exception
                r6 = r2
                r2 = r8
                r8 = r3
                r3 = r6
                goto L58
            L4c:
                r8 = move-exception
                goto L6c
            L4e:
                r8 = move-exception
                r3 = r2
                r2 = r0
                goto L58
            L52:
                r8 = move-exception
                r2 = r0
                goto L6c
            L55:
                r8 = move-exception
                r2 = r0
                r3 = r2
            L58:
                r8.printStackTrace()     // Catch: java.lang.Throwable -> L69
                if (r2 == 0) goto L62
                r2.close()     // Catch: java.io.IOException -> L61
                goto L62
            L61:
            L62:
                if (r3 == 0) goto L3d
                r3.close()     // Catch: java.io.IOException -> L3d
                goto L3d
            L68:
                return r0
            L69:
                r8 = move-exception
                r0 = r2
                r2 = r3
            L6c:
                if (r0 == 0) goto L73
                r0.close()     // Catch: java.io.IOException -> L72
                goto L73
            L72:
            L73:
                if (r2 == 0) goto L78
                r2.close()     // Catch: java.io.IOException -> L78
            L78:
                r1.close()     // Catch: java.io.IOException -> L7b
            L7b:
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.CanvasFrame.SignatureView.m11597k(java.lang.String):java.lang.String");
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            if (this.f9611f != null) {
                canvas.drawBitmap(this.f9611f, (Rect) null, new Rect(0, 0, getWidth(), getHeight()), (Paint) null);
            }
            for (int i6 = 0; i6 < this.f9614i.size(); i6++) {
                if (this.f9614i.get(i6).f9635c != null) {
                    canvas.drawPath(this.f9614i.get(i6).f9635c, this.f9612g);
                }
            }
            Path path = this.f9615j.f9635c;
            if (path != null) {
                canvas.drawPath(path, this.f9612g);
            }
            Paint paint = new Paint();
            paint.setColor(-65536);
            paint.setTextSize(100.0f);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(5.0f);
            float floatValue = BigDecimal.valueOf(7920.0d / this.f9627v).setScale(3, 4).floatValue();
            Log.e("CanvasFrame_tag", "onDraw:" + floatValue + ":" + this.f9627v + ":" + DrawActivity.f9855C + ":");
            for (int i7 = 0; i7 < this.f9625t.size(); i7++) {
                AbstractC1911i m11048n = this.f9625t.m11048n(i7);
                float mo11044c = m11048n.m11051e().m11118o("a").mo11044c() / floatValue;
                float mo11044c2 = m11048n.m11051e().m11118o("b").mo11044c() / floatValue;
                float mo11044c3 = m11048n.m11051e().m11118o("c").mo11044c() / floatValue;
                float mo11044c4 = m11048n.m11051e().m11118o("d").mo11044c() / floatValue;
                m11048n.m11051e().m11118o("e").mo11046h();
                String mo11046h = m11048n.m11051e().m11118o("f").mo11046h();
                Log.e("CanvasFrame_tag", "STARTXY:" + mo11044c + ":" + mo11044c2 + ":" + mo11044c3 + ":" + mo11044c4);
                StringBuilder sb = new StringBuilder();
                sb.append("canvasName:");
                sb.append(mo11046h);
                Log.e("CanvasFrame_tag", sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("this.canvasName:");
                sb2.append(this.f9623r);
                Log.e("CanvasFrame_tag", sb2.toString());
                if (mo11046h.equals(this.f9623r)) {
                    canvas.drawLine(mo11044c, mo11044c2, mo11044c3, mo11044c4, paint);
                }
            }
            this.f9625t = new C1908f();
        }

        @Override // android.view.View
        protected void onSizeChanged(int i6, int i7, int i8, int i9) {
            super.onSizeChanged(i6, i7, i8, i9);
            this.f9618m.set(0.0f, 0.0f, i6, i7);
        }

        public void setSignatureBitmap(Bitmap bitmap) {
            this.f9611f = bitmap;
            invalidate();
        }
    }

    /* renamed from: com.jmfes.digitalpen.CanvasFrame$a */
    class RunnableC2003a implements Runnable {
        RunnableC2003a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CanvasFrame.this.postInvalidate();
        }
    }

    /* renamed from: com.jmfes.digitalpen.CanvasFrame$b */
    public class ViewOnTouchListenerC2004b implements View.OnTouchListener {

        /* renamed from: k */
        private float f9649k;

        /* renamed from: l */
        private PointF f9650l;

        /* renamed from: t */
        private int f9658t;

        /* renamed from: u */
        private int f9659u;

        /* renamed from: v */
        private int f9660v;

        /* renamed from: w */
        private int f9661w;

        /* renamed from: g */
        private Matrix f9645g = new Matrix();

        /* renamed from: h */
        private Matrix f9646h = new Matrix();

        /* renamed from: i */
        private int f9647i = 0;

        /* renamed from: j */
        private PointF f9648j = new PointF();

        /* renamed from: m */
        private float f9651m = 300.0f;

        /* renamed from: n */
        private float f9652n = 1.0f;

        /* renamed from: o */
        private float f9653o = 0.21774194f;

        /* renamed from: p */
        private boolean f9654p = false;

        /* renamed from: q */
        private boolean f9655q = false;

        /* renamed from: r */
        private boolean f9656r = false;

        /* renamed from: s */
        private boolean f9657s = false;

        /* renamed from: c */
        double f9643c = 1.0d;

        /* renamed from: f */
        double f9644f = 1.0d;

        public ViewOnTouchListenerC2004b(int i6, int i7) {
            this.f9658t = i6;
            this.f9659u = i7;
            this.f9660v = CanvasFrame.this.getMeasuredWidth();
            this.f9661w = CanvasFrame.this.getMeasuredHeight();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public float m11607c(float[] fArr, float f6) {
            float f7 = this.f9658t;
            int i6 = this.f9660v;
            float f8 = fArr[0];
            if (i6 * f8 < f7) {
                return 0.0f;
            }
            float f9 = fArr[2];
            return f9 + f6 > 0.0f ? -f9 : f9 + f6 < (-((((float) i6) * f8) - f7)) ? (-((i6 * f8) - f7)) - f9 : f6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public float m11608d(float[] fArr, float f6) {
            float f7 = this.f9659u;
            int i6 = this.f9661w;
            float f8 = fArr[4];
            if (i6 * f8 < f7) {
                return 0.0f;
            }
            float f9 = fArr[5];
            return f9 + f6 > 0.0f ? -f9 : f9 + f6 < (-((((float) i6) * f8) - f7)) ? (-((i6 * f8) - f7)) - f9 : f6;
        }

        /* renamed from: e */
        private float m11609e(float f6, float[] fArr) {
            float f7 = fArr[0];
            float f8 = f6 * f7;
            float f9 = this.f9652n;
            if (f8 > f9) {
                f6 = f9 / f7;
            }
            float f10 = f6 * f7;
            float f11 = this.f9653o;
            if (f10 >= f11) {
                return f6;
            }
            float f12 = f11 / f7;
            this.f9655q = true;
            return f12;
        }

        /* renamed from: f */
        private float m11610f(MotionEvent motionEvent) {
            float x5 = motionEvent.getX(1) - motionEvent.getX(0);
            float y5 = motionEvent.getY(1) - motionEvent.getY(0);
            return (float) Math.sqrt((x5 * x5) + (y5 * y5));
        }

        /* renamed from: g */
        private void m11611g(float[] fArr) {
            float f6 = this.f9661w * fArr[4];
            float f7 = this.f9660v * fArr[0];
            float f8 = fArr[5];
            float f9 = fArr[2];
            float f10 = f8 + f6;
            float f11 = f9 + f7;
            int i6 = this.f9659u;
            if (f6 < i6) {
                this.f9645g.postTranslate(0.0f, ((i6 - f6) / 2.0f) - f8);
            }
            int i7 = this.f9658t;
            if (f7 < i7) {
                this.f9645g.postTranslate(((i7 - f7) / 2.0f) - f9, 0.0f);
            }
            if (f6 >= this.f9659u) {
                if (f8 > 0.0f) {
                    this.f9645g.postTranslate(0.0f, -f8);
                }
                int i8 = this.f9659u;
                if (f10 < i8) {
                    this.f9645g.postTranslate(0.0f, i8 - f10);
                }
            }
            if (f7 >= this.f9658t) {
                if (f9 > 0.0f) {
                    this.f9645g.postTranslate(-f9, 0.0f);
                }
                int i9 = this.f9658t;
                if (f11 < i9) {
                    this.f9645g.postTranslate(i9 - f11, 0.0f);
                }
            }
        }

        /* renamed from: h */
        private PointF m11612h(MotionEvent motionEvent) {
            return new PointF((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f, (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r0 != 6) goto L58;
         */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
            /*
                Method dump skipped, instructions count: 404
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.CanvasFrame.ViewOnTouchListenerC2004b.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    public CanvasFrame(Context context) {
        super(context);
        this.f9603c = C2294t.m12374d();
        this.f9604f = new C3116x();
        this.f9608j = new Matrix();
        this.f9606h = context;
        m11586d();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i6 = displayMetrics.widthPixels;
        setLayoutParams(new LinearLayout.LayoutParams(i6, (int) (i6 * DrawActivity.f9856D)));
        setWillNotDraw(false);
        setLayerType(0, null);
    }

    public CanvasFrame(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9603c = C2294t.m12374d();
        this.f9604f = new C3116x();
        this.f9608j = new Matrix();
        this.f9606h = context;
        setWillNotDraw(false);
    }

    public CanvasFrame(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f9603c = C2294t.m12374d();
        this.f9604f = new C3116x();
        this.f9608j = new Matrix();
        this.f9606h = context;
        setWillNotDraw(false);
    }

    /* renamed from: d */
    private void m11586d() {
        SignatureView signatureView = new SignatureView(this.f9606h);
        this.f9607i = signatureView;
        addView(signatureView);
    }

    @Override // android.view.View
    public Matrix getMatrix() {
        return this.f9608j;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.concat(this.f9608j);
    }

    public void setLayout(int i6, int i7) {
        this.f9609k = new ViewOnTouchListenerC2004b(i6, i7);
    }

    public void setMatrix(Matrix matrix) {
        this.f9608j = matrix;
        new Handler().post(new RunnableC2003a());
    }
}
