package androidx.gridlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.LogPrinter;
import android.util.Pair;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0664b1;
import androidx.core.view.C0795z2;
import androidx.legacy.widget.Space;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p044g0.C2465a;
import p044g0.C2466b;

/* loaded from: classes.dex */
public class GridLayout extends ViewGroup {

    /* renamed from: A */
    public static final AbstractC0947i f4168A;

    /* renamed from: B */
    public static final AbstractC0947i f4169B;

    /* renamed from: C */
    public static final AbstractC0947i f4170C;

    /* renamed from: D */
    public static final AbstractC0947i f4171D;

    /* renamed from: E */
    public static final AbstractC0947i f4172E;

    /* renamed from: F */
    public static final AbstractC0947i f4173F;

    /* renamed from: G */
    public static final AbstractC0947i f4174G;

    /* renamed from: m */
    static final Printer f4175m = new LogPrinter(3, GridLayout.class.getName());

    /* renamed from: n */
    static final Printer f4176n = new C0939a();

    /* renamed from: o */
    private static final int f4177o = C2466b.GridLayout_orientation;

    /* renamed from: p */
    private static final int f4178p = C2466b.GridLayout_rowCount;

    /* renamed from: q */
    private static final int f4179q = C2466b.GridLayout_columnCount;

    /* renamed from: r */
    private static final int f4180r = C2466b.GridLayout_useDefaultMargins;

    /* renamed from: s */
    private static final int f4181s = C2466b.GridLayout_alignmentMode;

    /* renamed from: t */
    private static final int f4182t = C2466b.GridLayout_rowOrderPreserved;

    /* renamed from: u */
    private static final int f4183u = C2466b.GridLayout_columnOrderPreserved;

    /* renamed from: v */
    static final AbstractC0947i f4184v = new C0940b();

    /* renamed from: w */
    private static final AbstractC0947i f4185w;

    /* renamed from: x */
    private static final AbstractC0947i f4186x;

    /* renamed from: y */
    public static final AbstractC0947i f4187y;

    /* renamed from: z */
    public static final AbstractC0947i f4188z;

    /* renamed from: c */
    final C0949k f4189c;

    /* renamed from: f */
    final C0949k f4190f;

    /* renamed from: g */
    int f4191g;

    /* renamed from: h */
    boolean f4192h;

    /* renamed from: i */
    int f4193i;

    /* renamed from: j */
    int f4194j;

    /* renamed from: k */
    int f4195k;

    /* renamed from: l */
    Printer f4196l;

    static final class Assoc<K, V> extends ArrayList<Pair<K, V>> {
        private final Class<K> keyType;
        private final Class<V> valueType;

        private Assoc(Class<K> cls, Class<V> cls2) {
            this.keyType = cls;
            this.valueType = cls2;
        }

        /* renamed from: of */
        public static <K, V> Assoc<K, V> m5144of(Class<K> cls, Class<V> cls2) {
            return new Assoc<>(cls, cls2);
        }

        public C0953o<K, V> pack() {
            int size = size();
            Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.keyType, size);
            Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) this.valueType, size);
            for (int i6 = 0; i6 < size; i6++) {
                objArr[i6] = get(i6).first;
                objArr2[i6] = get(i6).second;
            }
            return new C0953o<>(objArr, objArr2);
        }

        public void put(K k6, V v5) {
            add(Pair.create(k6, v5));
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: c */
        private static final C0951m f4197c;

        /* renamed from: d */
        private static final int f4198d;

        /* renamed from: e */
        private static final int f4199e;

        /* renamed from: f */
        private static final int f4200f;

        /* renamed from: g */
        private static final int f4201g;

        /* renamed from: h */
        private static final int f4202h;

        /* renamed from: i */
        private static final int f4203i;

        /* renamed from: j */
        private static final int f4204j;

        /* renamed from: k */
        private static final int f4205k;

        /* renamed from: l */
        private static final int f4206l;

        /* renamed from: m */
        private static final int f4207m;

        /* renamed from: n */
        private static final int f4208n;

        /* renamed from: o */
        private static final int f4209o;

        /* renamed from: p */
        private static final int f4210p;

        /* renamed from: a */
        public C0954p f4211a;

        /* renamed from: b */
        public C0954p f4212b;

        static {
            C0951m c0951m = new C0951m(Integer.MIN_VALUE, -2147483647);
            f4197c = c0951m;
            f4198d = c0951m.m5208b();
            f4199e = C2466b.GridLayout_Layout_android_layout_margin;
            f4200f = C2466b.GridLayout_Layout_android_layout_marginLeft;
            f4201g = C2466b.GridLayout_Layout_android_layout_marginTop;
            f4202h = C2466b.GridLayout_Layout_android_layout_marginRight;
            f4203i = C2466b.GridLayout_Layout_android_layout_marginBottom;
            f4204j = C2466b.GridLayout_Layout_layout_column;
            f4205k = C2466b.GridLayout_Layout_layout_columnSpan;
            f4206l = C2466b.GridLayout_Layout_layout_columnWeight;
            f4207m = C2466b.GridLayout_Layout_layout_row;
            f4208n = C2466b.GridLayout_Layout_layout_rowSpan;
            f4209o = C2466b.GridLayout_Layout_layout_rowWeight;
            f4210p = C2466b.GridLayout_Layout_layout_gravity;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public LayoutParams() {
            /*
                r1 = this;
                androidx.gridlayout.widget.GridLayout$p r0 = androidx.gridlayout.widget.GridLayout.C0954p.f4259e
                r1.<init>(r0, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.gridlayout.widget.GridLayout.LayoutParams.<init>():void");
        }

        private LayoutParams(int i6, int i7, int i8, int i9, int i10, int i11, C0954p c0954p, C0954p c0954p2) {
            super(i6, i7);
            C0954p c0954p3 = C0954p.f4259e;
            this.f4211a = c0954p3;
            this.f4212b = c0954p3;
            setMargins(i8, i9, i10, i11);
            this.f4211a = c0954p;
            this.f4212b = c0954p2;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            C0954p c0954p = C0954p.f4259e;
            this.f4211a = c0954p;
            this.f4212b = c0954p;
            m5146b(context, attributeSet);
            m5145a(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            C0954p c0954p = C0954p.f4259e;
            this.f4211a = c0954p;
            this.f4212b = c0954p;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            C0954p c0954p = C0954p.f4259e;
            this.f4211a = c0954p;
            this.f4212b = c0954p;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            C0954p c0954p = C0954p.f4259e;
            this.f4211a = c0954p;
            this.f4212b = c0954p;
            this.f4211a = layoutParams.f4211a;
            this.f4212b = layoutParams.f4212b;
        }

        public LayoutParams(C0954p c0954p, C0954p c0954p2) {
            this(-2, -2, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, c0954p, c0954p2);
        }

        /* renamed from: a */
        private void m5145a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2466b.GridLayout_Layout);
            try {
                int i6 = obtainStyledAttributes.getInt(f4210p, 0);
                int i7 = obtainStyledAttributes.getInt(f4204j, Integer.MIN_VALUE);
                int i8 = f4205k;
                int i9 = f4198d;
                this.f4212b = GridLayout.m5116I(i7, obtainStyledAttributes.getInt(i8, i9), GridLayout.m5127m(i6, true), obtainStyledAttributes.getFloat(f4206l, 0.0f));
                this.f4211a = GridLayout.m5116I(obtainStyledAttributes.getInt(f4207m, Integer.MIN_VALUE), obtainStyledAttributes.getInt(f4208n, i9), GridLayout.m5127m(i6, false), obtainStyledAttributes.getFloat(f4209o, 0.0f));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }

        /* renamed from: b */
        private void m5146b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2466b.GridLayout_Layout);
            try {
                int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(f4199e, Integer.MIN_VALUE);
                ((ViewGroup.MarginLayoutParams) this).leftMargin = obtainStyledAttributes.getDimensionPixelSize(f4200f, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).topMargin = obtainStyledAttributes.getDimensionPixelSize(f4201g, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).rightMargin = obtainStyledAttributes.getDimensionPixelSize(f4202h, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = obtainStyledAttributes.getDimensionPixelSize(f4203i, dimensionPixelSize);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }

        /* renamed from: c */
        final void m5147c(C0951m c0951m) {
            this.f4212b = this.f4212b.m5213a(c0951m);
        }

        /* renamed from: d */
        final void m5148d(C0951m c0951m) {
            this.f4211a = this.f4211a.m5213a(c0951m);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            LayoutParams layoutParams = (LayoutParams) obj;
            return this.f4212b.equals(layoutParams.f4212b) && this.f4211a.equals(layoutParams.f4211a);
        }

        public int hashCode() {
            return (this.f4211a.hashCode() * 31) + this.f4212b.hashCode();
        }

        @Override // android.view.ViewGroup.LayoutParams
        protected void setBaseAttributes(TypedArray typedArray, int i6, int i7) {
            ((ViewGroup.MarginLayoutParams) this).width = typedArray.getLayoutDimension(i6, -2);
            ((ViewGroup.MarginLayoutParams) this).height = typedArray.getLayoutDimension(i7, -2);
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$a */
    static class C0939a implements Printer {
        C0939a() {
        }

        @Override // android.util.Printer
        public void println(String str) {
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$b */
    static class C0940b extends AbstractC0947i {
        C0940b() {
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: a */
        public int mo5149a(View view, int i6, int i7) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: c */
        String mo5150c() {
            return "UNDEFINED";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: d */
        int mo5151d(View view, int i6) {
            return Integer.MIN_VALUE;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$c */
    static class C0941c extends AbstractC0947i {
        C0941c() {
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: a */
        public int mo5149a(View view, int i6, int i7) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: c */
        String mo5150c() {
            return "LEADING";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: d */
        int mo5151d(View view, int i6) {
            return 0;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$d */
    static class C0942d extends AbstractC0947i {
        C0942d() {
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: a */
        public int mo5149a(View view, int i6, int i7) {
            return i6;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: c */
        String mo5150c() {
            return "TRAILING";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: d */
        int mo5151d(View view, int i6) {
            return i6;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$e */
    static class C0943e extends AbstractC0947i {

        /* renamed from: a */
        final /* synthetic */ AbstractC0947i f4213a;

        /* renamed from: b */
        final /* synthetic */ AbstractC0947i f4214b;

        C0943e(AbstractC0947i abstractC0947i, AbstractC0947i abstractC0947i2) {
            this.f4213a = abstractC0947i;
            this.f4214b = abstractC0947i2;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: a */
        public int mo5149a(View view, int i6, int i7) {
            return (!(C0664b1.m3557E(view) == 1) ? this.f4213a : this.f4214b).mo5149a(view, i6, i7);
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: c */
        String mo5150c() {
            return "SWITCHING[L:" + this.f4213a.mo5150c() + ", R:" + this.f4214b.mo5150c() + "]";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: d */
        int mo5151d(View view, int i6) {
            return (!(C0664b1.m3557E(view) == 1) ? this.f4213a : this.f4214b).mo5151d(view, i6);
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$f */
    static class C0944f extends AbstractC0947i {
        C0944f() {
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: a */
        public int mo5149a(View view, int i6, int i7) {
            return i6 >> 1;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: c */
        String mo5150c() {
            return "CENTER";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: d */
        int mo5151d(View view, int i6) {
            return i6 >> 1;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$g */
    static class C0945g extends AbstractC0947i {

        /* renamed from: androidx.gridlayout.widget.GridLayout$g$a */
        class a extends C0950l {

            /* renamed from: d */
            private int f4215d;

            a() {
            }

            @Override // androidx.gridlayout.widget.GridLayout.C0950l
            /* renamed from: a */
            protected int mo5153a(GridLayout gridLayout, View view, AbstractC0947i abstractC0947i, int i6, boolean z5) {
                return Math.max(0, super.mo5153a(gridLayout, view, abstractC0947i, i6, z5));
            }

            @Override // androidx.gridlayout.widget.GridLayout.C0950l
            /* renamed from: b */
            protected void mo5154b(int i6, int i7) {
                super.mo5154b(i6, i7);
                this.f4215d = Math.max(this.f4215d, i6 + i7);
            }

            @Override // androidx.gridlayout.widget.GridLayout.C0950l
            /* renamed from: d */
            protected void mo5155d() {
                super.mo5155d();
                this.f4215d = Integer.MIN_VALUE;
            }

            @Override // androidx.gridlayout.widget.GridLayout.C0950l
            /* renamed from: e */
            protected int mo5156e(boolean z5) {
                return Math.max(super.mo5156e(z5), this.f4215d);
            }
        }

        C0945g() {
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: a */
        public int mo5149a(View view, int i6, int i7) {
            if (view.getVisibility() == 8) {
                return 0;
            }
            int baseline = view.getBaseline();
            if (baseline == -1) {
                return Integer.MIN_VALUE;
            }
            return baseline;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: b */
        public C0950l mo5152b() {
            return new a();
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: c */
        String mo5150c() {
            return "BASELINE";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: d */
        int mo5151d(View view, int i6) {
            return 0;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$h */
    static class C0946h extends AbstractC0947i {
        C0946h() {
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: a */
        public int mo5149a(View view, int i6, int i7) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: c */
        String mo5150c() {
            return "FILL";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: d */
        int mo5151d(View view, int i6) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0947i
        /* renamed from: e */
        public int mo5157e(View view, int i6, int i7) {
            return i7;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$i */
    public static abstract class AbstractC0947i {
        AbstractC0947i() {
        }

        /* renamed from: a */
        abstract int mo5149a(View view, int i6, int i7);

        /* renamed from: b */
        C0950l mo5152b() {
            return new C0950l();
        }

        /* renamed from: c */
        abstract String mo5150c();

        /* renamed from: d */
        abstract int mo5151d(View view, int i6);

        /* renamed from: e */
        int mo5157e(View view, int i6, int i7) {
            return i6;
        }

        public String toString() {
            return "Alignment:" + mo5150c();
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$j */
    static final class C0948j {

        /* renamed from: a */
        public final C0951m f4217a;

        /* renamed from: b */
        public final C0952n f4218b;

        /* renamed from: c */
        public boolean f4219c = true;

        public C0948j(C0951m c0951m, C0952n c0952n) {
            this.f4217a = c0951m;
            this.f4218b = c0952n;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f4217a);
            sb.append(" ");
            sb.append(!this.f4219c ? "+>" : "->");
            sb.append(" ");
            sb.append(this.f4218b);
            return sb.toString();
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$k */
    final class C0949k {

        /* renamed from: a */
        public final boolean f4220a;

        /* renamed from: d */
        C0953o<C0954p, C0950l> f4223d;

        /* renamed from: f */
        C0953o<C0951m, C0952n> f4225f;

        /* renamed from: h */
        C0953o<C0951m, C0952n> f4227h;

        /* renamed from: j */
        public int[] f4229j;

        /* renamed from: l */
        public int[] f4231l;

        /* renamed from: n */
        public C0948j[] f4233n;

        /* renamed from: p */
        public int[] f4235p;

        /* renamed from: r */
        public boolean f4237r;

        /* renamed from: t */
        public int[] f4239t;

        /* renamed from: b */
        public int f4221b = Integer.MIN_VALUE;

        /* renamed from: c */
        private int f4222c = Integer.MIN_VALUE;

        /* renamed from: e */
        public boolean f4224e = false;

        /* renamed from: g */
        public boolean f4226g = false;

        /* renamed from: i */
        public boolean f4228i = false;

        /* renamed from: k */
        public boolean f4230k = false;

        /* renamed from: m */
        public boolean f4232m = false;

        /* renamed from: o */
        public boolean f4234o = false;

        /* renamed from: q */
        public boolean f4236q = false;

        /* renamed from: s */
        public boolean f4238s = false;

        /* renamed from: u */
        boolean f4240u = true;

        /* renamed from: v */
        private C0952n f4241v = new C0952n(0);

        /* renamed from: w */
        private C0952n f4242w = new C0952n(-100000);

        /* renamed from: androidx.gridlayout.widget.GridLayout$k$a */
        class a {

            /* renamed from: a */
            C0948j[] f4244a;

            /* renamed from: b */
            int f4245b;

            /* renamed from: c */
            C0948j[][] f4246c;

            /* renamed from: d */
            int[] f4247d;

            /* renamed from: e */
            final /* synthetic */ C0948j[] f4248e;

            a(C0948j[] c0948jArr) {
                this.f4248e = c0948jArr;
                this.f4244a = new C0948j[c0948jArr.length];
                this.f4245b = r0.length - 1;
                this.f4246c = C0949k.this.m5203z(c0948jArr);
                this.f4247d = new int[C0949k.this.m5196p() + 1];
            }

            /* renamed from: a */
            C0948j[] m5204a() {
                int length = this.f4246c.length;
                for (int i6 = 0; i6 < length; i6++) {
                    m5205b(i6);
                }
                return this.f4244a;
            }

            /* renamed from: b */
            void m5205b(int i6) {
                int[] iArr = this.f4247d;
                if (iArr[i6] != 0) {
                    return;
                }
                iArr[i6] = 1;
                for (C0948j c0948j : this.f4246c[i6]) {
                    m5205b(c0948j.f4217a.f4254b);
                    C0948j[] c0948jArr = this.f4244a;
                    int i7 = this.f4245b;
                    this.f4245b = i7 - 1;
                    c0948jArr[i7] = c0948j;
                }
                this.f4247d[i6] = 2;
            }
        }

        C0949k(boolean z5) {
            this.f4220a = z5;
        }

        /* renamed from: A */
        private boolean m5158A() {
            if (!this.f4238s) {
                this.f4237r = m5179g();
                this.f4238s = true;
            }
            return this.f4237r;
        }

        /* renamed from: B */
        private void m5159B(List<C0948j> list, C0951m c0951m, C0952n c0952n) {
            m5160C(list, c0951m, c0952n, true);
        }

        /* renamed from: C */
        private void m5160C(List<C0948j> list, C0951m c0951m, C0952n c0952n, boolean z5) {
            if (c0951m.m5208b() == 0) {
                return;
            }
            if (z5) {
                Iterator<C0948j> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().f4217a.equals(c0951m)) {
                        return;
                    }
                }
            }
            list.add(new C0948j(c0951m, c0952n));
        }

        /* renamed from: D */
        private void m5161D(int[] iArr) {
            Arrays.fill(iArr, 0);
        }

        /* renamed from: H */
        private void m5162H(String str, C0948j[] c0948jArr, boolean[] zArr) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i6 = 0; i6 < c0948jArr.length; i6++) {
                C0948j c0948j = c0948jArr[i6];
                if (zArr[i6]) {
                    arrayList.add(c0948j);
                }
                if (!c0948j.f4219c) {
                    arrayList2.add(c0948j);
                }
            }
            GridLayout.this.f4196l.println(str + " constraints: " + m5174b(arrayList) + " are inconsistent; permanently removing: " + m5174b(arrayList2) + ". ");
        }

        /* renamed from: I */
        private boolean m5163I(int[] iArr, C0948j c0948j) {
            if (!c0948j.f4219c) {
                return false;
            }
            C0951m c0951m = c0948j.f4217a;
            int i6 = c0951m.f4253a;
            int i7 = c0951m.f4254b;
            int i8 = iArr[i6] + c0948j.f4218b.f4255a;
            if (i8 <= iArr[i7]) {
                return false;
            }
            iArr[i7] = i8;
            return true;
        }

        /* renamed from: L */
        private void m5164L(int i6, int i7) {
            this.f4241v.f4255a = i6;
            this.f4242w.f4255a = -i7;
            this.f4236q = false;
        }

        /* renamed from: M */
        private void m5165M(int i6, float f6) {
            Arrays.fill(this.f4239t, 0);
            int childCount = GridLayout.this.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = GridLayout.this.getChildAt(i7);
                if (childAt.getVisibility() != 8) {
                    LayoutParams m5141q = GridLayout.this.m5141q(childAt);
                    float f7 = (this.f4220a ? m5141q.f4212b : m5141q.f4211a).f4263d;
                    if (f7 != 0.0f) {
                        int round = Math.round((i6 * f7) / f6);
                        this.f4239t[i7] = round;
                        i6 -= round;
                        f6 -= f7;
                    }
                }
            }
        }

        /* renamed from: N */
        private int m5166N(int[] iArr) {
            return iArr[m5196p()];
        }

        /* renamed from: O */
        private boolean m5167O(int[] iArr) {
            return m5168P(m5195n(), iArr);
        }

        /* renamed from: P */
        private boolean m5168P(C0948j[] c0948jArr, int[] iArr) {
            return m5169Q(c0948jArr, iArr, true);
        }

        /* renamed from: Q */
        private boolean m5169Q(C0948j[] c0948jArr, int[] iArr, boolean z5) {
            String str = this.f4220a ? "horizontal" : "vertical";
            int m5196p = m5196p() + 1;
            boolean[] zArr = null;
            for (int i6 = 0; i6 < c0948jArr.length; i6++) {
                m5161D(iArr);
                for (int i7 = 0; i7 < m5196p; i7++) {
                    boolean z6 = false;
                    for (C0948j c0948j : c0948jArr) {
                        z6 |= m5163I(iArr, c0948j);
                    }
                    if (!z6) {
                        if (zArr != null) {
                            m5162H(str, c0948jArr, zArr);
                        }
                        return true;
                    }
                }
                if (!z5) {
                    return false;
                }
                boolean[] zArr2 = new boolean[c0948jArr.length];
                for (int i8 = 0; i8 < m5196p; i8++) {
                    int length = c0948jArr.length;
                    for (int i9 = 0; i9 < length; i9++) {
                        zArr2[i9] = zArr2[i9] | m5163I(iArr, c0948jArr[i9]);
                    }
                }
                if (i6 == 0) {
                    zArr = zArr2;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= c0948jArr.length) {
                        break;
                    }
                    if (zArr2[i10]) {
                        C0948j c0948j2 = c0948jArr[i10];
                        C0951m c0951m = c0948j2.f4217a;
                        if (c0951m.f4253a >= c0951m.f4254b) {
                            c0948j2.f4219c = false;
                            break;
                        }
                    }
                    i10++;
                }
            }
            return true;
        }

        /* renamed from: R */
        private void m5170R(int[] iArr) {
            Arrays.fill(m5197q(), 0);
            m5167O(iArr);
            boolean z5 = true;
            int childCount = (this.f4241v.f4255a * GridLayout.this.getChildCount()) + 1;
            if (childCount < 2) {
                return;
            }
            float m5176d = m5176d();
            int i6 = -1;
            int i7 = 0;
            while (i7 < childCount) {
                int i8 = (int) ((i7 + childCount) / 2);
                m5191F();
                m5165M(i8, m5176d);
                boolean m5169Q = m5169Q(m5195n(), iArr, false);
                if (m5169Q) {
                    i7 = i8 + 1;
                    i6 = i8;
                } else {
                    childCount = i8;
                }
                z5 = m5169Q;
            }
            if (i6 <= 0 || z5) {
                return;
            }
            m5191F();
            m5165M(i6, m5176d);
            m5167O(iArr);
        }

        /* renamed from: S */
        private C0948j[] m5171S(List<C0948j> list) {
            return m5172T((C0948j[]) list.toArray(new C0948j[list.size()]));
        }

        /* renamed from: T */
        private C0948j[] m5172T(C0948j[] c0948jArr) {
            return new a(c0948jArr).m5204a();
        }

        /* renamed from: a */
        private void m5173a(List<C0948j> list, C0953o<C0951m, C0952n> c0953o) {
            int i6 = 0;
            while (true) {
                C0951m[] c0951mArr = c0953o.f4257b;
                if (i6 >= c0951mArr.length) {
                    return;
                }
                m5160C(list, c0951mArr[i6], c0953o.f4258c[i6], false);
                i6++;
            }
        }

        /* renamed from: b */
        private String m5174b(List<C0948j> list) {
            StringBuilder sb;
            String str = this.f4220a ? "x" : "y";
            StringBuilder sb2 = new StringBuilder();
            boolean z5 = true;
            for (C0948j c0948j : list) {
                if (z5) {
                    z5 = false;
                } else {
                    sb2.append(", ");
                }
                C0951m c0951m = c0948j.f4217a;
                int i6 = c0951m.f4253a;
                int i7 = c0951m.f4254b;
                int i8 = c0948j.f4218b.f4255a;
                if (i6 < i7) {
                    sb = new StringBuilder();
                    sb.append(str);
                    sb.append(i7);
                    sb.append("-");
                    sb.append(str);
                    sb.append(i6);
                    sb.append(">=");
                } else {
                    sb = new StringBuilder();
                    sb.append(str);
                    sb.append(i6);
                    sb.append("-");
                    sb.append(str);
                    sb.append(i7);
                    sb.append("<=");
                    i8 = -i8;
                }
                sb.append(i8);
                sb2.append(sb.toString());
            }
            return sb2.toString();
        }

        /* renamed from: c */
        private int m5175c() {
            int childCount = GridLayout.this.getChildCount();
            int i6 = -1;
            for (int i7 = 0; i7 < childCount; i7++) {
                LayoutParams m5141q = GridLayout.this.m5141q(GridLayout.this.getChildAt(i7));
                C0951m c0951m = (this.f4220a ? m5141q.f4212b : m5141q.f4211a).f4261b;
                i6 = Math.max(Math.max(Math.max(i6, c0951m.f4253a), c0951m.f4254b), c0951m.m5208b());
            }
            if (i6 == -1) {
                return Integer.MIN_VALUE;
            }
            return i6;
        }

        /* renamed from: d */
        private float m5176d() {
            int childCount = GridLayout.this.getChildCount();
            float f6 = 0.0f;
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = GridLayout.this.getChildAt(i6);
                if (childAt.getVisibility() != 8) {
                    LayoutParams m5141q = GridLayout.this.m5141q(childAt);
                    f6 += (this.f4220a ? m5141q.f4212b : m5141q.f4211a).f4263d;
                }
            }
            return f6;
        }

        /* renamed from: e */
        private void m5177e() {
            m5187r();
            m5186o();
        }

        /* renamed from: f */
        private void m5178f() {
            for (C0950l c0950l : this.f4223d.f4258c) {
                c0950l.mo5155d();
            }
            int childCount = GridLayout.this.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = GridLayout.this.getChildAt(i6);
                LayoutParams m5141q = GridLayout.this.m5141q(childAt);
                boolean z5 = this.f4220a;
                C0954p c0954p = z5 ? m5141q.f4212b : m5141q.f4211a;
                this.f4223d.m5212c(i6).m5206c(GridLayout.this, childAt, c0954p, this, GridLayout.this.m5143u(childAt, z5) + (c0954p.f4263d == 0.0f ? 0 : m5197q()[i6]));
            }
        }

        /* renamed from: g */
        private boolean m5179g() {
            int childCount = GridLayout.this.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = GridLayout.this.getChildAt(i6);
                if (childAt.getVisibility() != 8) {
                    LayoutParams m5141q = GridLayout.this.m5141q(childAt);
                    if ((this.f4220a ? m5141q.f4212b : m5141q.f4211a).f4263d != 0.0f) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* renamed from: h */
        private void m5180h(C0953o<C0951m, C0952n> c0953o, boolean z5) {
            for (C0952n c0952n : c0953o.f4258c) {
                c0952n.m5209a();
            }
            C0950l[] c0950lArr = m5198s().f4258c;
            for (int i6 = 0; i6 < c0950lArr.length; i6++) {
                int mo5156e = c0950lArr[i6].mo5156e(z5);
                C0952n m5212c = c0953o.m5212c(i6);
                int i7 = m5212c.f4255a;
                if (!z5) {
                    mo5156e = -mo5156e;
                }
                m5212c.f4255a = Math.max(i7, mo5156e);
            }
        }

        /* renamed from: i */
        private void m5181i(int[] iArr) {
            if (m5158A()) {
                m5170R(iArr);
            } else {
                m5167O(iArr);
            }
            if (this.f4240u) {
                return;
            }
            int i6 = iArr[0];
            int length = iArr.length;
            for (int i7 = 0; i7 < length; i7++) {
                iArr[i7] = iArr[i7] - i6;
            }
        }

        /* renamed from: j */
        private void m5182j(boolean z5) {
            int[] iArr = z5 ? this.f4229j : this.f4231l;
            int childCount = GridLayout.this.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = GridLayout.this.getChildAt(i6);
                if (childAt.getVisibility() != 8) {
                    LayoutParams m5141q = GridLayout.this.m5141q(childAt);
                    boolean z6 = this.f4220a;
                    C0951m c0951m = (z6 ? m5141q.f4212b : m5141q.f4211a).f4261b;
                    int i7 = z5 ? c0951m.f4253a : c0951m.f4254b;
                    iArr[i7] = Math.max(iArr[i7], GridLayout.this.m5142s(childAt, z6, z5));
                }
            }
        }

        /* renamed from: k */
        private C0948j[] m5183k() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            m5173a(arrayList, m5187r());
            m5173a(arrayList2, m5186o());
            if (this.f4240u) {
                int i6 = 0;
                while (i6 < m5196p()) {
                    int i7 = i6 + 1;
                    m5159B(arrayList, new C0951m(i6, i7), new C0952n(0));
                    i6 = i7;
                }
            }
            int m5196p = m5196p();
            m5160C(arrayList, new C0951m(0, m5196p), this.f4241v, false);
            m5160C(arrayList2, new C0951m(m5196p, 0), this.f4242w, false);
            return (C0948j[]) GridLayout.m5119b(m5171S(arrayList), m5171S(arrayList2));
        }

        /* renamed from: l */
        private C0953o<C0954p, C0950l> m5184l() {
            Assoc m5144of = Assoc.m5144of(C0954p.class, C0950l.class);
            int childCount = GridLayout.this.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                LayoutParams m5141q = GridLayout.this.m5141q(GridLayout.this.getChildAt(i6));
                boolean z5 = this.f4220a;
                C0954p c0954p = z5 ? m5141q.f4212b : m5141q.f4211a;
                m5144of.put(c0954p, c0954p.m5214b(z5).mo5152b());
            }
            return m5144of.pack();
        }

        /* renamed from: m */
        private C0953o<C0951m, C0952n> m5185m(boolean z5) {
            Assoc m5144of = Assoc.m5144of(C0951m.class, C0952n.class);
            C0954p[] c0954pArr = m5198s().f4257b;
            int length = c0954pArr.length;
            for (int i6 = 0; i6 < length; i6++) {
                m5144of.put(z5 ? c0954pArr[i6].f4261b : c0954pArr[i6].f4261b.m5207a(), new C0952n());
            }
            return m5144of.pack();
        }

        /* renamed from: o */
        private C0953o<C0951m, C0952n> m5186o() {
            if (this.f4227h == null) {
                this.f4227h = m5185m(false);
            }
            if (!this.f4228i) {
                m5180h(this.f4227h, false);
                this.f4228i = true;
            }
            return this.f4227h;
        }

        /* renamed from: r */
        private C0953o<C0951m, C0952n> m5187r() {
            if (this.f4225f == null) {
                this.f4225f = m5185m(true);
            }
            if (!this.f4226g) {
                m5180h(this.f4225f, true);
                this.f4226g = true;
            }
            return this.f4225f;
        }

        /* renamed from: v */
        private int m5188v() {
            if (this.f4222c == Integer.MIN_VALUE) {
                this.f4222c = Math.max(0, m5175c());
            }
            return this.f4222c;
        }

        /* renamed from: x */
        private int m5189x(int i6, int i7) {
            m5164L(i6, i7);
            return m5166N(m5200u());
        }

        /* renamed from: E */
        public void m5190E() {
            this.f4222c = Integer.MIN_VALUE;
            this.f4223d = null;
            this.f4225f = null;
            this.f4227h = null;
            this.f4229j = null;
            this.f4231l = null;
            this.f4233n = null;
            this.f4235p = null;
            this.f4239t = null;
            this.f4238s = false;
            m5191F();
        }

        /* renamed from: F */
        public void m5191F() {
            this.f4224e = false;
            this.f4226g = false;
            this.f4228i = false;
            this.f4230k = false;
            this.f4232m = false;
            this.f4234o = false;
            this.f4236q = false;
        }

        /* renamed from: G */
        public void m5192G(int i6) {
            m5164L(i6, i6);
            m5200u();
        }

        /* renamed from: J */
        public void m5193J(int i6) {
            if (i6 != Integer.MIN_VALUE && i6 < m5188v()) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f4220a ? "column" : "row");
                sb.append("Count must be greater than or equal to the maximum of all grid indices ");
                sb.append("(and spans) defined in the LayoutParams of each child");
                GridLayout.m5134w(sb.toString());
            }
            this.f4221b = i6;
        }

        /* renamed from: K */
        public void m5194K(boolean z5) {
            this.f4240u = z5;
            m5190E();
        }

        /* renamed from: n */
        public C0948j[] m5195n() {
            if (this.f4233n == null) {
                this.f4233n = m5183k();
            }
            if (!this.f4234o) {
                m5177e();
                this.f4234o = true;
            }
            return this.f4233n;
        }

        /* renamed from: p */
        public int m5196p() {
            return Math.max(this.f4221b, m5188v());
        }

        /* renamed from: q */
        public int[] m5197q() {
            if (this.f4239t == null) {
                this.f4239t = new int[GridLayout.this.getChildCount()];
            }
            return this.f4239t;
        }

        /* renamed from: s */
        public C0953o<C0954p, C0950l> m5198s() {
            if (this.f4223d == null) {
                this.f4223d = m5184l();
            }
            if (!this.f4224e) {
                m5178f();
                this.f4224e = true;
            }
            return this.f4223d;
        }

        /* renamed from: t */
        public int[] m5199t() {
            if (this.f4229j == null) {
                this.f4229j = new int[m5196p() + 1];
            }
            if (!this.f4230k) {
                m5182j(true);
                this.f4230k = true;
            }
            return this.f4229j;
        }

        /* renamed from: u */
        public int[] m5200u() {
            if (this.f4235p == null) {
                this.f4235p = new int[m5196p() + 1];
            }
            if (!this.f4236q) {
                m5181i(this.f4235p);
                this.f4236q = true;
            }
            return this.f4235p;
        }

        /* renamed from: w */
        public int m5201w(int i6) {
            int mode = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            if (mode == Integer.MIN_VALUE) {
                return m5189x(0, size);
            }
            if (mode == 0) {
                return m5189x(0, 100000);
            }
            if (mode != 1073741824) {
                return 0;
            }
            return m5189x(size, size);
        }

        /* renamed from: y */
        public int[] m5202y() {
            if (this.f4231l == null) {
                this.f4231l = new int[m5196p() + 1];
            }
            if (!this.f4232m) {
                m5182j(false);
                this.f4232m = true;
            }
            return this.f4231l;
        }

        /* renamed from: z */
        C0948j[][] m5203z(C0948j[] c0948jArr) {
            int m5196p = m5196p() + 1;
            C0948j[][] c0948jArr2 = new C0948j[m5196p][];
            int[] iArr = new int[m5196p];
            for (C0948j c0948j : c0948jArr) {
                int i6 = c0948j.f4217a.f4253a;
                iArr[i6] = iArr[i6] + 1;
            }
            for (int i7 = 0; i7 < m5196p; i7++) {
                c0948jArr2[i7] = new C0948j[iArr[i7]];
            }
            Arrays.fill(iArr, 0);
            for (C0948j c0948j2 : c0948jArr) {
                int i8 = c0948j2.f4217a.f4253a;
                C0948j[] c0948jArr3 = c0948jArr2[i8];
                int i9 = iArr[i8];
                iArr[i8] = i9 + 1;
                c0948jArr3[i9] = c0948j2;
            }
            return c0948jArr2;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$l */
    static class C0950l {

        /* renamed from: a */
        public int f4250a;

        /* renamed from: b */
        public int f4251b;

        /* renamed from: c */
        public int f4252c;

        C0950l() {
            mo5155d();
        }

        /* renamed from: a */
        protected int mo5153a(GridLayout gridLayout, View view, AbstractC0947i abstractC0947i, int i6, boolean z5) {
            return this.f4250a - abstractC0947i.mo5149a(view, i6, C0795z2.m4117a(gridLayout));
        }

        /* renamed from: b */
        protected void mo5154b(int i6, int i7) {
            this.f4250a = Math.max(this.f4250a, i6);
            this.f4251b = Math.max(this.f4251b, i7);
        }

        /* renamed from: c */
        protected final void m5206c(GridLayout gridLayout, View view, C0954p c0954p, C0949k c0949k, int i6) {
            this.f4252c &= c0954p.m5215c();
            int mo5149a = c0954p.m5214b(c0949k.f4220a).mo5149a(view, i6, C0795z2.m4117a(gridLayout));
            mo5154b(mo5149a, i6 - mo5149a);
        }

        /* renamed from: d */
        protected void mo5155d() {
            this.f4250a = Integer.MIN_VALUE;
            this.f4251b = Integer.MIN_VALUE;
            this.f4252c = 2;
        }

        /* renamed from: e */
        protected int mo5156e(boolean z5) {
            if (z5 || !GridLayout.m5120c(this.f4252c)) {
                return this.f4250a + this.f4251b;
            }
            return 100000;
        }

        public String toString() {
            return "Bounds{before=" + this.f4250a + ", after=" + this.f4251b + '}';
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$m */
    static final class C0951m {

        /* renamed from: a */
        public final int f4253a;

        /* renamed from: b */
        public final int f4254b;

        public C0951m(int i6, int i7) {
            this.f4253a = i6;
            this.f4254b = i7;
        }

        /* renamed from: a */
        C0951m m5207a() {
            return new C0951m(this.f4254b, this.f4253a);
        }

        /* renamed from: b */
        int m5208b() {
            return this.f4254b - this.f4253a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0951m.class != obj.getClass()) {
                return false;
            }
            C0951m c0951m = (C0951m) obj;
            return this.f4254b == c0951m.f4254b && this.f4253a == c0951m.f4253a;
        }

        public int hashCode() {
            return (this.f4253a * 31) + this.f4254b;
        }

        public String toString() {
            return "[" + this.f4253a + ", " + this.f4254b + "]";
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$n */
    static final class C0952n {

        /* renamed from: a */
        public int f4255a;

        public C0952n() {
            m5209a();
        }

        public C0952n(int i6) {
            this.f4255a = i6;
        }

        /* renamed from: a */
        public void m5209a() {
            this.f4255a = Integer.MIN_VALUE;
        }

        public String toString() {
            return Integer.toString(this.f4255a);
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$o */
    static final class C0953o<K, V> {

        /* renamed from: a */
        public final int[] f4256a;

        /* renamed from: b */
        public final K[] f4257b;

        /* renamed from: c */
        public final V[] f4258c;

        C0953o(K[] kArr, V[] vArr) {
            int[] m5211b = m5211b(kArr);
            this.f4256a = m5211b;
            this.f4257b = (K[]) m5210a(kArr, m5211b);
            this.f4258c = (V[]) m5210a(vArr, m5211b);
        }

        /* renamed from: a */
        private static <K> K[] m5210a(K[] kArr, int[] iArr) {
            int length = kArr.length;
            K[] kArr2 = (K[]) ((Object[]) Array.newInstance(kArr.getClass().getComponentType(), GridLayout.m5108A(iArr, -1) + 1));
            for (int i6 = 0; i6 < length; i6++) {
                kArr2[iArr[i6]] = kArr[i6];
            }
            return kArr2;
        }

        /* renamed from: b */
        private static <K> int[] m5211b(K[] kArr) {
            int length = kArr.length;
            int[] iArr = new int[length];
            HashMap hashMap = new HashMap();
            for (int i6 = 0; i6 < length; i6++) {
                K k6 = kArr[i6];
                Integer num = (Integer) hashMap.get(k6);
                if (num == null) {
                    num = Integer.valueOf(hashMap.size());
                    hashMap.put(k6, num);
                }
                iArr[i6] = num.intValue();
            }
            return iArr;
        }

        /* renamed from: c */
        public V m5212c(int i6) {
            return this.f4258c[this.f4256a[i6]];
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$p */
    public static class C0954p {

        /* renamed from: e */
        static final C0954p f4259e = GridLayout.m5113F(Integer.MIN_VALUE);

        /* renamed from: a */
        final boolean f4260a;

        /* renamed from: b */
        final C0951m f4261b;

        /* renamed from: c */
        final AbstractC0947i f4262c;

        /* renamed from: d */
        final float f4263d;

        C0954p(boolean z5, int i6, int i7, AbstractC0947i abstractC0947i, float f6) {
            this(z5, new C0951m(i6, i7 + i6), abstractC0947i, f6);
        }

        private C0954p(boolean z5, C0951m c0951m, AbstractC0947i abstractC0947i, float f6) {
            this.f4260a = z5;
            this.f4261b = c0951m;
            this.f4262c = abstractC0947i;
            this.f4263d = f6;
        }

        /* renamed from: a */
        final C0954p m5213a(C0951m c0951m) {
            return new C0954p(this.f4260a, c0951m, this.f4262c, this.f4263d);
        }

        /* renamed from: b */
        public AbstractC0947i m5214b(boolean z5) {
            AbstractC0947i abstractC0947i = this.f4262c;
            return abstractC0947i != GridLayout.f4184v ? abstractC0947i : this.f4263d == 0.0f ? z5 ? GridLayout.f4168A : GridLayout.f4173F : GridLayout.f4174G;
        }

        /* renamed from: c */
        final int m5215c() {
            return (this.f4262c == GridLayout.f4184v && this.f4263d == 0.0f) ? 0 : 2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0954p c0954p = (C0954p) obj;
            return this.f4262c.equals(c0954p.f4262c) && this.f4261b.equals(c0954p.f4261b);
        }

        public int hashCode() {
            return (this.f4261b.hashCode() * 31) + this.f4262c.hashCode();
        }
    }

    static {
        C0941c c0941c = new C0941c();
        f4185w = c0941c;
        C0942d c0942d = new C0942d();
        f4186x = c0942d;
        f4187y = c0941c;
        f4188z = c0942d;
        f4168A = c0941c;
        f4169B = c0942d;
        f4170C = m5125h(c0941c, c0942d);
        f4171D = m5125h(c0942d, c0941c);
        f4172E = new C0944f();
        f4173F = new C0945g();
        f4174G = new C0946h();
    }

    public GridLayout(Context context) {
        this(context, null);
    }

    public GridLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GridLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f4189c = new C0949k(true);
        this.f4190f = new C0949k(false);
        this.f4191g = 0;
        this.f4192h = false;
        this.f4193i = 1;
        this.f4195k = 0;
        this.f4196l = f4175m;
        this.f4194j = context.getResources().getDimensionPixelOffset(C2465a.default_gap);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2466b.GridLayout);
        try {
            setRowCount(obtainStyledAttributes.getInt(f4178p, Integer.MIN_VALUE));
            setColumnCount(obtainStyledAttributes.getInt(f4179q, Integer.MIN_VALUE));
            setOrientation(obtainStyledAttributes.getInt(f4177o, 0));
            setUseDefaultMargins(obtainStyledAttributes.getBoolean(f4180r, false));
            setAlignmentMode(obtainStyledAttributes.getInt(f4181s, 1));
            setRowOrderPreserved(obtainStyledAttributes.getBoolean(f4182t, true));
            setColumnOrderPreserved(obtainStyledAttributes.getBoolean(f4183u, true));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: A */
    static int m5108A(int[] iArr, int i6) {
        for (int i7 : iArr) {
            i6 = Math.max(i6, i7);
        }
        return i6;
    }

    /* renamed from: B */
    private void m5109B(View view, int i6, int i7, int i8, int i9) {
        view.measure(ViewGroup.getChildMeasureSpec(i6, m5133v(view, true), i8), ViewGroup.getChildMeasureSpec(i7, m5133v(view, false), i9));
    }

    /* renamed from: C */
    private void m5110C(int i6, int i7, boolean z5) {
        int m5133v;
        int i8;
        GridLayout gridLayout;
        int i9;
        int i10;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                LayoutParams m5141q = m5141q(childAt);
                if (z5) {
                    i8 = ((ViewGroup.MarginLayoutParams) m5141q).width;
                    m5133v = ((ViewGroup.MarginLayoutParams) m5141q).height;
                } else {
                    boolean z6 = this.f4191g == 0;
                    C0954p c0954p = z6 ? m5141q.f4212b : m5141q.f4211a;
                    if (c0954p.m5214b(z6) == f4174G) {
                        C0951m c0951m = c0954p.f4261b;
                        int[] m5200u = (z6 ? this.f4189c : this.f4190f).m5200u();
                        m5133v = (m5200u[c0951m.f4254b] - m5200u[c0951m.f4253a]) - m5133v(childAt, z6);
                        if (z6) {
                            int i12 = ((ViewGroup.MarginLayoutParams) m5141q).height;
                            gridLayout = this;
                            i9 = i6;
                            i10 = i7;
                            i8 = m5133v;
                            m5133v = i12;
                            gridLayout.m5109B(childAt, i9, i10, i8, m5133v);
                        } else {
                            i8 = ((ViewGroup.MarginLayoutParams) m5141q).width;
                        }
                    }
                }
                gridLayout = this;
                i9 = i6;
                i10 = i7;
                gridLayout.m5109B(childAt, i9, i10, i8, m5133v);
            }
        }
    }

    /* renamed from: D */
    private static void m5111D(int[] iArr, int i6, int i7, int i8) {
        int length = iArr.length;
        Arrays.fill(iArr, Math.min(i6, length), Math.min(i7, length), i8);
    }

    /* renamed from: E */
    private static void m5112E(LayoutParams layoutParams, int i6, int i7, int i8, int i9) {
        layoutParams.m5148d(new C0951m(i6, i7 + i6));
        layoutParams.m5147c(new C0951m(i8, i9 + i8));
    }

    /* renamed from: F */
    public static C0954p m5113F(int i6) {
        return m5114G(i6, 1);
    }

    /* renamed from: G */
    public static C0954p m5114G(int i6, int i7) {
        return m5115H(i6, i7, f4184v);
    }

    /* renamed from: H */
    public static C0954p m5115H(int i6, int i7, AbstractC0947i abstractC0947i) {
        return m5116I(i6, i7, abstractC0947i, 0.0f);
    }

    /* renamed from: I */
    public static C0954p m5116I(int i6, int i7, AbstractC0947i abstractC0947i, float f6) {
        return new C0954p(i6 != Integer.MIN_VALUE, i6, i7, abstractC0947i, f6);
    }

    /* renamed from: J */
    private void m5117J() {
        boolean z5 = this.f4191g == 0;
        int i6 = (z5 ? this.f4189c : this.f4190f).f4221b;
        if (i6 == Integer.MIN_VALUE) {
            i6 = 0;
        }
        int[] iArr = new int[i6];
        int childCount = getChildCount();
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i9).getLayoutParams();
            C0954p c0954p = z5 ? layoutParams.f4211a : layoutParams.f4212b;
            C0951m c0951m = c0954p.f4261b;
            boolean z6 = c0954p.f4260a;
            int m5208b = c0951m.m5208b();
            if (z6) {
                i7 = c0951m.f4253a;
            }
            C0954p c0954p2 = z5 ? layoutParams.f4212b : layoutParams.f4211a;
            C0951m c0951m2 = c0954p2.f4261b;
            boolean z7 = c0954p2.f4260a;
            int m5122e = m5122e(c0951m2, z7, i6);
            if (z7) {
                i8 = c0951m2.f4253a;
            }
            if (i6 != 0) {
                if (!z6 || !z7) {
                    while (true) {
                        int i10 = i8 + m5122e;
                        if (m5126i(iArr, i7, i8, i10)) {
                            break;
                        }
                        if (z7) {
                            i7++;
                        } else if (i10 <= i6) {
                            i8++;
                        } else {
                            i7++;
                            i8 = 0;
                        }
                    }
                }
                m5111D(iArr, i8, i8 + m5122e, i7 + m5208b);
            }
            if (z5) {
                m5112E(layoutParams, i7, m5208b, i8, m5122e);
            } else {
                m5112E(layoutParams, i8, m5122e, i7, m5208b);
            }
            i8 += m5122e;
        }
    }

    /* renamed from: a */
    static int m5118a(int i6, int i7) {
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i7 + i6), View.MeasureSpec.getMode(i6));
    }

    /* renamed from: b */
    static <T> T[] m5119b(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), tArr.length + tArr2.length));
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    /* renamed from: c */
    static boolean m5120c(int i6) {
        return (i6 & 2) != 0;
    }

    /* renamed from: d */
    private void m5121d(LayoutParams layoutParams, boolean z5) {
        String str = z5 ? "column" : "row";
        C0951m c0951m = (z5 ? layoutParams.f4212b : layoutParams.f4211a).f4261b;
        int i6 = c0951m.f4253a;
        if (i6 != Integer.MIN_VALUE && i6 < 0) {
            m5134w(str + " indices must be positive");
        }
        int i7 = (z5 ? this.f4189c : this.f4190f).f4221b;
        if (i7 != Integer.MIN_VALUE) {
            if (c0951m.f4254b > i7) {
                m5134w(str + " indices (start + span) mustn't exceed the " + str + " count");
            }
            if (c0951m.m5208b() > i7) {
                m5134w(str + " span mustn't exceed the " + str + " count");
            }
        }
    }

    /* renamed from: e */
    private static int m5122e(C0951m c0951m, boolean z5, int i6) {
        int m5208b = c0951m.m5208b();
        if (i6 == 0) {
            return m5208b;
        }
        return Math.min(m5208b, i6 - (z5 ? Math.min(c0951m.f4253a, i6) : 0));
    }

    /* renamed from: f */
    private int m5123f() {
        int childCount = getChildCount();
        int i6 = 1;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                i6 = (i6 * 31) + ((LayoutParams) childAt.getLayoutParams()).hashCode();
            }
        }
        return i6;
    }

    /* renamed from: g */
    private void m5124g() {
        int i6 = this.f4195k;
        if (i6 == 0) {
            m5117J();
            this.f4195k = m5123f();
        } else if (i6 != m5123f()) {
            this.f4196l.println("The fields of some layout parameters were modified in between layout operations. Check the javadoc for GridLayout.LayoutParams#rowSpec.");
            m5135x();
            m5124g();
        }
    }

    /* renamed from: h */
    private static AbstractC0947i m5125h(AbstractC0947i abstractC0947i, AbstractC0947i abstractC0947i2) {
        return new C0943e(abstractC0947i, abstractC0947i2);
    }

    /* renamed from: i */
    private static boolean m5126i(int[] iArr, int i6, int i7, int i8) {
        if (i8 > iArr.length) {
            return false;
        }
        while (i7 < i8) {
            if (iArr[i7] > i6) {
                return false;
            }
            i7++;
        }
        return true;
    }

    /* renamed from: m */
    static AbstractC0947i m5127m(int i6, boolean z5) {
        int i7 = (i6 & (z5 ? 7 : 112)) >> (z5 ? 0 : 4);
        return i7 != 1 ? i7 != 3 ? i7 != 5 ? i7 != 7 ? i7 != 8388611 ? i7 != 8388613 ? f4184v : f4169B : f4168A : f4174G : z5 ? f4171D : f4188z : z5 ? f4170C : f4187y : f4172E;
    }

    /* renamed from: n */
    private int m5128n(View view, LayoutParams layoutParams, boolean z5, boolean z6) {
        boolean z7 = false;
        if (!this.f4192h) {
            return 0;
        }
        C0954p c0954p = z5 ? layoutParams.f4212b : layoutParams.f4211a;
        C0949k c0949k = z5 ? this.f4189c : this.f4190f;
        C0951m c0951m = c0954p.f4261b;
        if (!((z5 && m5137z()) ? !z6 : z6) ? c0951m.f4254b == c0949k.m5196p() : c0951m.f4253a == 0) {
            z7 = true;
        }
        return m5130p(view, z7, z5, z6);
    }

    /* renamed from: o */
    private int m5129o(View view, boolean z5, boolean z6) {
        if (view.getClass() == Space.class || view.getClass() == android.widget.Space.class) {
            return 0;
        }
        return this.f4194j / 2;
    }

    /* renamed from: p */
    private int m5130p(View view, boolean z5, boolean z6, boolean z7) {
        return m5129o(view, z6, z7);
    }

    /* renamed from: r */
    private int m5131r(View view, boolean z5, boolean z6) {
        if (this.f4193i == 1) {
            return m5142s(view, z5, z6);
        }
        C0949k c0949k = z5 ? this.f4189c : this.f4190f;
        int[] m5199t = z6 ? c0949k.m5199t() : c0949k.m5202y();
        LayoutParams m5141q = m5141q(view);
        C0951m c0951m = (z5 ? m5141q.f4212b : m5141q.f4211a).f4261b;
        return m5199t[z6 ? c0951m.f4253a : c0951m.f4254b];
    }

    /* renamed from: t */
    private int m5132t(View view, boolean z5) {
        return z5 ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    /* renamed from: v */
    private int m5133v(View view, boolean z5) {
        return m5131r(view, z5, true) + m5131r(view, z5, false);
    }

    /* renamed from: w */
    static void m5134w(String str) {
        throw new IllegalArgumentException(str + ". ");
    }

    /* renamed from: x */
    private void m5135x() {
        this.f4195k = 0;
        C0949k c0949k = this.f4189c;
        if (c0949k != null) {
            c0949k.m5190E();
        }
        C0949k c0949k2 = this.f4190f;
        if (c0949k2 != null) {
            c0949k2.m5190E();
        }
        m5136y();
    }

    /* renamed from: y */
    private void m5136y() {
        C0949k c0949k = this.f4189c;
        if (c0949k == null || this.f4190f == null) {
            return;
        }
        c0949k.m5191F();
        this.f4190f.m5191F();
    }

    /* renamed from: z */
    private boolean m5137z() {
        return C0664b1.m3557E(this) == 1;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof LayoutParams)) {
            return false;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        m5121d(layoutParams2, true);
        m5121d(layoutParams2, false);
        return true;
    }

    public int getAlignmentMode() {
        return this.f4193i;
    }

    public int getColumnCount() {
        return this.f4189c.m5196p();
    }

    public int getOrientation() {
        return this.f4191g;
    }

    public Printer getPrinter() {
        return this.f4196l;
    }

    public int getRowCount() {
        return this.f4190f.m5196p();
    }

    public boolean getUseDefaultMargins() {
        return this.f4192h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int[] iArr;
        int[] iArr2;
        GridLayout gridLayout = this;
        m5124g();
        int i10 = i8 - i6;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        gridLayout.f4189c.m5192G((i10 - paddingLeft) - paddingRight);
        gridLayout.f4190f.m5192G(((i9 - i7) - paddingTop) - paddingBottom);
        int[] m5200u = gridLayout.f4189c.m5200u();
        int[] m5200u2 = gridLayout.f4190f.m5200u();
        int childCount = getChildCount();
        boolean z6 = false;
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = gridLayout.getChildAt(i11);
            if (childAt.getVisibility() == 8) {
                iArr = m5200u;
                iArr2 = m5200u2;
            } else {
                LayoutParams m5141q = gridLayout.m5141q(childAt);
                C0954p c0954p = m5141q.f4212b;
                C0954p c0954p2 = m5141q.f4211a;
                C0951m c0951m = c0954p.f4261b;
                C0951m c0951m2 = c0954p2.f4261b;
                int i12 = m5200u[c0951m.f4253a];
                int i13 = m5200u2[c0951m2.f4253a];
                int i14 = m5200u[c0951m.f4254b] - i12;
                int i15 = m5200u2[c0951m2.f4254b] - i13;
                int m5132t = gridLayout.m5132t(childAt, true);
                int m5132t2 = gridLayout.m5132t(childAt, z6);
                AbstractC0947i m5214b = c0954p.m5214b(true);
                AbstractC0947i m5214b2 = c0954p2.m5214b(z6);
                C0950l m5212c = gridLayout.f4189c.m5198s().m5212c(i11);
                C0950l m5212c2 = gridLayout.f4190f.m5198s().m5212c(i11);
                iArr = m5200u;
                int mo5151d = m5214b.mo5151d(childAt, i14 - m5212c.mo5156e(true));
                int mo5151d2 = m5214b2.mo5151d(childAt, i15 - m5212c2.mo5156e(true));
                int m5131r = gridLayout.m5131r(childAt, true, true);
                int m5131r2 = gridLayout.m5131r(childAt, false, true);
                int m5131r3 = gridLayout.m5131r(childAt, true, false);
                int i16 = m5131r + m5131r3;
                int m5131r4 = m5131r2 + gridLayout.m5131r(childAt, false, false);
                int mo5153a = m5212c.mo5153a(this, childAt, m5214b, m5132t + i16, true);
                iArr2 = m5200u2;
                int mo5153a2 = m5212c2.mo5153a(this, childAt, m5214b2, m5132t2 + m5131r4, false);
                int mo5157e = m5214b.mo5157e(childAt, m5132t, i14 - i16);
                int mo5157e2 = m5214b2.mo5157e(childAt, m5132t2, i15 - m5131r4);
                int i17 = i12 + mo5151d + mo5153a;
                int i18 = !m5137z() ? paddingLeft + m5131r + i17 : (((i10 - mo5157e) - paddingRight) - m5131r3) - i17;
                int i19 = paddingTop + i13 + mo5151d2 + mo5153a2 + m5131r2;
                if (mo5157e != childAt.getMeasuredWidth() || mo5157e2 != childAt.getMeasuredHeight()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(mo5157e, 1073741824), View.MeasureSpec.makeMeasureSpec(mo5157e2, 1073741824));
                }
                childAt.layout(i18, i19, mo5157e + i18, mo5157e2 + i19);
            }
            i11++;
            z6 = false;
            gridLayout = this;
            m5200u = iArr;
            m5200u2 = iArr2;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int m5201w;
        int i8;
        m5124g();
        m5136y();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int m5118a = m5118a(i6, -paddingLeft);
        int m5118a2 = m5118a(i7, -paddingTop);
        m5110C(m5118a, m5118a2, true);
        if (this.f4191g == 0) {
            m5201w = this.f4189c.m5201w(m5118a);
            m5110C(m5118a, m5118a2, false);
            i8 = this.f4190f.m5201w(m5118a2);
        } else {
            int m5201w2 = this.f4190f.m5201w(m5118a2);
            m5110C(m5118a, m5118a2, false);
            m5201w = this.f4189c.m5201w(m5118a);
            i8 = m5201w2;
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(m5201w + paddingLeft, getSuggestedMinimumWidth()), i6, 0), View.resolveSizeAndState(Math.max(i8 + paddingTop, getSuggestedMinimumHeight()), i7, 0));
    }

    /* renamed from: q */
    final LayoutParams m5141q(View view) {
        return (LayoutParams) view.getLayoutParams();
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        m5135x();
    }

    /* renamed from: s */
    int m5142s(View view, boolean z5, boolean z6) {
        LayoutParams m5141q = m5141q(view);
        int i6 = z5 ? z6 ? ((ViewGroup.MarginLayoutParams) m5141q).leftMargin : ((ViewGroup.MarginLayoutParams) m5141q).rightMargin : z6 ? ((ViewGroup.MarginLayoutParams) m5141q).topMargin : ((ViewGroup.MarginLayoutParams) m5141q).bottomMargin;
        return i6 == Integer.MIN_VALUE ? m5128n(view, m5141q, z5, z6) : i6;
    }

    public void setAlignmentMode(int i6) {
        this.f4193i = i6;
        requestLayout();
    }

    public void setColumnCount(int i6) {
        this.f4189c.m5193J(i6);
        m5135x();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z5) {
        this.f4189c.m5194K(z5);
        m5135x();
        requestLayout();
    }

    public void setOrientation(int i6) {
        if (this.f4191g != i6) {
            this.f4191g = i6;
            m5135x();
            requestLayout();
        }
    }

    public void setPrinter(Printer printer) {
        if (printer == null) {
            printer = f4176n;
        }
        this.f4196l = printer;
    }

    public void setRowCount(int i6) {
        this.f4190f.m5193J(i6);
        m5135x();
        requestLayout();
    }

    public void setRowOrderPreserved(boolean z5) {
        this.f4190f.m5194K(z5);
        m5135x();
        requestLayout();
    }

    public void setUseDefaultMargins(boolean z5) {
        this.f4192h = z5;
        requestLayout();
    }

    /* renamed from: u */
    final int m5143u(View view, boolean z5) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        return m5132t(view, z5) + m5133v(view, z5);
    }
}
