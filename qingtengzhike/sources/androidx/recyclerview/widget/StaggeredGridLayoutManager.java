package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.AbstractC1099o implements RecyclerView.AbstractC1108x.b {

    /* renamed from: B */
    private BitSet f4979B;

    /* renamed from: G */
    private boolean f4984G;

    /* renamed from: H */
    private boolean f4985H;

    /* renamed from: I */
    private SavedState f4986I;

    /* renamed from: J */
    private int f4987J;

    /* renamed from: O */
    private int[] f4992O;

    /* renamed from: t */
    C1115c[] f4995t;

    /* renamed from: u */
    AbstractC1124i f4996u;

    /* renamed from: v */
    AbstractC1124i f4997v;

    /* renamed from: w */
    private int f4998w;

    /* renamed from: x */
    private int f4999x;

    /* renamed from: y */
    private final C1121f f5000y;

    /* renamed from: s */
    private int f4994s = -1;

    /* renamed from: z */
    boolean f5001z = false;

    /* renamed from: A */
    boolean f4978A = false;

    /* renamed from: C */
    int f4980C = -1;

    /* renamed from: D */
    int f4981D = Integer.MIN_VALUE;

    /* renamed from: E */
    LazySpanLookup f4982E = new LazySpanLookup();

    /* renamed from: F */
    private int f4983F = 2;

    /* renamed from: K */
    private final Rect f4988K = new Rect();

    /* renamed from: L */
    private final C1114b f4989L = new C1114b();

    /* renamed from: M */
    private boolean f4990M = false;

    /* renamed from: N */
    private boolean f4991N = true;

    /* renamed from: P */
    private final Runnable f4993P = new RunnableC1113a();

    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: e */
        C1115c f5002e;

        /* renamed from: f */
        boolean f5003f;

        public LayoutParams(int i6, int i7) {
            super(i6, i7);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        /* renamed from: e */
        public boolean m6422e() {
            return this.f5003f;
        }
    }

    static class LazySpanLookup {

        /* renamed from: a */
        int[] f5004a;

        /* renamed from: b */
        List<FullSpanItem> f5005b;

        @SuppressLint({"BanParcelableUsage"})
        static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new C1111a();

            /* renamed from: c */
            int f5006c;

            /* renamed from: f */
            int f5007f;

            /* renamed from: g */
            int[] f5008g;

            /* renamed from: h */
            boolean f5009h;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem$a */
            class C1111a implements Parcelable.Creator<FullSpanItem> {
                C1111a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i6) {
                    return new FullSpanItem[i6];
                }
            }

            FullSpanItem() {
            }

            FullSpanItem(Parcel parcel) {
                this.f5006c = parcel.readInt();
                this.f5007f = parcel.readInt();
                this.f5009h = parcel.readInt() == 1;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f5008g = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            /* renamed from: f */
            int m6438f(int i6) {
                int[] iArr = this.f5008g;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i6];
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f5006c + ", mGapDir=" + this.f5007f + ", mHasUnwantedGapAfter=" + this.f5009h + ", mGapPerSpan=" + Arrays.toString(this.f5008g) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i6) {
                parcel.writeInt(this.f5006c);
                parcel.writeInt(this.f5007f);
                parcel.writeInt(this.f5009h ? 1 : 0);
                int[] iArr = this.f5008g;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f5008g);
                }
            }
        }

        LazySpanLookup() {
        }

        /* renamed from: i */
        private int m6423i(int i6) {
            if (this.f5005b == null) {
                return -1;
            }
            FullSpanItem m6431f = m6431f(i6);
            if (m6431f != null) {
                this.f5005b.remove(m6431f);
            }
            int size = this.f5005b.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    i7 = -1;
                    break;
                }
                if (this.f5005b.get(i7).f5006c >= i6) {
                    break;
                }
                i7++;
            }
            if (i7 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = this.f5005b.get(i7);
            this.f5005b.remove(i7);
            return fullSpanItem.f5006c;
        }

        /* renamed from: l */
        private void m6424l(int i6, int i7) {
            List<FullSpanItem> list = this.f5005b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f5005b.get(size);
                int i8 = fullSpanItem.f5006c;
                if (i8 >= i6) {
                    fullSpanItem.f5006c = i8 + i7;
                }
            }
        }

        /* renamed from: m */
        private void m6425m(int i6, int i7) {
            List<FullSpanItem> list = this.f5005b;
            if (list == null) {
                return;
            }
            int i8 = i6 + i7;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f5005b.get(size);
                int i9 = fullSpanItem.f5006c;
                if (i9 >= i6) {
                    if (i9 < i8) {
                        this.f5005b.remove(size);
                    } else {
                        fullSpanItem.f5006c = i9 - i7;
                    }
                }
            }
        }

        /* renamed from: a */
        public void m6426a(FullSpanItem fullSpanItem) {
            if (this.f5005b == null) {
                this.f5005b = new ArrayList();
            }
            int size = this.f5005b.size();
            for (int i6 = 0; i6 < size; i6++) {
                FullSpanItem fullSpanItem2 = this.f5005b.get(i6);
                if (fullSpanItem2.f5006c == fullSpanItem.f5006c) {
                    this.f5005b.remove(i6);
                }
                if (fullSpanItem2.f5006c >= fullSpanItem.f5006c) {
                    this.f5005b.add(i6, fullSpanItem);
                    return;
                }
            }
            this.f5005b.add(fullSpanItem);
        }

        /* renamed from: b */
        void m6427b() {
            int[] iArr = this.f5004a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f5005b = null;
        }

        /* renamed from: c */
        void m6428c(int i6) {
            int[] iArr = this.f5004a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i6, 10) + 1];
                this.f5004a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i6 >= iArr.length) {
                int[] iArr3 = new int[m6437o(i6)];
                this.f5004a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f5004a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* renamed from: d */
        int m6429d(int i6) {
            List<FullSpanItem> list = this.f5005b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f5005b.get(size).f5006c >= i6) {
                        this.f5005b.remove(size);
                    }
                }
            }
            return m6433h(i6);
        }

        /* renamed from: e */
        public FullSpanItem m6430e(int i6, int i7, int i8, boolean z5) {
            List<FullSpanItem> list = this.f5005b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                FullSpanItem fullSpanItem = this.f5005b.get(i9);
                int i10 = fullSpanItem.f5006c;
                if (i10 >= i7) {
                    return null;
                }
                if (i10 >= i6 && (i8 == 0 || fullSpanItem.f5007f == i8 || (z5 && fullSpanItem.f5009h))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* renamed from: f */
        public FullSpanItem m6431f(int i6) {
            List<FullSpanItem> list = this.f5005b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f5005b.get(size);
                if (fullSpanItem.f5006c == i6) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* renamed from: g */
        int m6432g(int i6) {
            int[] iArr = this.f5004a;
            if (iArr == null || i6 >= iArr.length) {
                return -1;
            }
            return iArr[i6];
        }

        /* renamed from: h */
        int m6433h(int i6) {
            int[] iArr = this.f5004a;
            if (iArr == null || i6 >= iArr.length) {
                return -1;
            }
            int m6423i = m6423i(i6);
            if (m6423i == -1) {
                int[] iArr2 = this.f5004a;
                Arrays.fill(iArr2, i6, iArr2.length, -1);
                return this.f5004a.length;
            }
            int min = Math.min(m6423i + 1, this.f5004a.length);
            Arrays.fill(this.f5004a, i6, min, -1);
            return min;
        }

        /* renamed from: j */
        void m6434j(int i6, int i7) {
            int[] iArr = this.f5004a;
            if (iArr == null || i6 >= iArr.length) {
                return;
            }
            int i8 = i6 + i7;
            m6428c(i8);
            int[] iArr2 = this.f5004a;
            System.arraycopy(iArr2, i6, iArr2, i8, (iArr2.length - i6) - i7);
            Arrays.fill(this.f5004a, i6, i8, -1);
            m6424l(i6, i7);
        }

        /* renamed from: k */
        void m6435k(int i6, int i7) {
            int[] iArr = this.f5004a;
            if (iArr == null || i6 >= iArr.length) {
                return;
            }
            int i8 = i6 + i7;
            m6428c(i8);
            int[] iArr2 = this.f5004a;
            System.arraycopy(iArr2, i8, iArr2, i6, (iArr2.length - i6) - i7);
            int[] iArr3 = this.f5004a;
            Arrays.fill(iArr3, iArr3.length - i7, iArr3.length, -1);
            m6425m(i6, i7);
        }

        /* renamed from: n */
        void m6436n(int i6, C1115c c1115c) {
            m6428c(i6);
            this.f5004a[i6] = c1115c.f5032e;
        }

        /* renamed from: o */
        int m6437o(int i6) {
            int length = this.f5004a.length;
            while (length <= i6) {
                length *= 2;
            }
            return length;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1112a();

        /* renamed from: c */
        int f5010c;

        /* renamed from: f */
        int f5011f;

        /* renamed from: g */
        int f5012g;

        /* renamed from: h */
        int[] f5013h;

        /* renamed from: i */
        int f5014i;

        /* renamed from: j */
        int[] f5015j;

        /* renamed from: k */
        List<LazySpanLookup.FullSpanItem> f5016k;

        /* renamed from: l */
        boolean f5017l;

        /* renamed from: m */
        boolean f5018m;

        /* renamed from: n */
        boolean f5019n;

        /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState$a */
        class C1112a implements Parcelable.Creator<SavedState> {
            C1112a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        public SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f5010c = parcel.readInt();
            this.f5011f = parcel.readInt();
            int readInt = parcel.readInt();
            this.f5012g = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f5013h = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f5014i = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f5015j = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f5017l = parcel.readInt() == 1;
            this.f5018m = parcel.readInt() == 1;
            this.f5019n = parcel.readInt() == 1;
            this.f5016k = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f5012g = savedState.f5012g;
            this.f5010c = savedState.f5010c;
            this.f5011f = savedState.f5011f;
            this.f5013h = savedState.f5013h;
            this.f5014i = savedState.f5014i;
            this.f5015j = savedState.f5015j;
            this.f5017l = savedState.f5017l;
            this.f5018m = savedState.f5018m;
            this.f5019n = savedState.f5019n;
            this.f5016k = savedState.f5016k;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: f */
        void m6441f() {
            this.f5013h = null;
            this.f5012g = 0;
            this.f5010c = -1;
            this.f5011f = -1;
        }

        /* renamed from: m */
        void m6442m() {
            this.f5013h = null;
            this.f5012g = 0;
            this.f5014i = 0;
            this.f5015j = null;
            this.f5016k = null;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeInt(this.f5010c);
            parcel.writeInt(this.f5011f);
            parcel.writeInt(this.f5012g);
            if (this.f5012g > 0) {
                parcel.writeIntArray(this.f5013h);
            }
            parcel.writeInt(this.f5014i);
            if (this.f5014i > 0) {
                parcel.writeIntArray(this.f5015j);
            }
            parcel.writeInt(this.f5017l ? 1 : 0);
            parcel.writeInt(this.f5018m ? 1 : 0);
            parcel.writeInt(this.f5019n ? 1 : 0);
            parcel.writeList(this.f5016k);
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$a */
    class RunnableC1113a implements Runnable {
        RunnableC1113a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m6412S1();
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$b */
    class C1114b {

        /* renamed from: a */
        int f5021a;

        /* renamed from: b */
        int f5022b;

        /* renamed from: c */
        boolean f5023c;

        /* renamed from: d */
        boolean f5024d;

        /* renamed from: e */
        boolean f5025e;

        /* renamed from: f */
        int[] f5026f;

        C1114b() {
            m6447c();
        }

        /* renamed from: a */
        void m6445a() {
            this.f5022b = this.f5023c ? StaggeredGridLayoutManager.this.f4996u.mo6602i() : StaggeredGridLayoutManager.this.f4996u.mo6606m();
        }

        /* renamed from: b */
        void m6446b(int i6) {
            this.f5022b = this.f5023c ? StaggeredGridLayoutManager.this.f4996u.mo6602i() - i6 : StaggeredGridLayoutManager.this.f4996u.mo6606m() + i6;
        }

        /* renamed from: c */
        void m6447c() {
            this.f5021a = -1;
            this.f5022b = Integer.MIN_VALUE;
            this.f5023c = false;
            this.f5024d = false;
            this.f5025e = false;
            int[] iArr = this.f5026f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* renamed from: d */
        void m6448d(C1115c[] c1115cArr) {
            int length = c1115cArr.length;
            int[] iArr = this.f5026f;
            if (iArr == null || iArr.length < length) {
                this.f5026f = new int[StaggeredGridLayoutManager.this.f4995t.length];
            }
            for (int i6 = 0; i6 < length; i6++) {
                this.f5026f[i6] = c1115cArr[i6].m6464p(Integer.MIN_VALUE);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$c */
    class C1115c {

        /* renamed from: a */
        ArrayList<View> f5028a = new ArrayList<>();

        /* renamed from: b */
        int f5029b = Integer.MIN_VALUE;

        /* renamed from: c */
        int f5030c = Integer.MIN_VALUE;

        /* renamed from: d */
        int f5031d = 0;

        /* renamed from: e */
        final int f5032e;

        C1115c(int i6) {
            this.f5032e = i6;
        }

        /* renamed from: a */
        void m6449a(View view) {
            LayoutParams m6462n = m6462n(view);
            m6462n.f5002e = this;
            this.f5028a.add(view);
            this.f5030c = Integer.MIN_VALUE;
            if (this.f5028a.size() == 1) {
                this.f5029b = Integer.MIN_VALUE;
            }
            if (m6462n.m6041c() || m6462n.m6040b()) {
                this.f5031d += StaggeredGridLayoutManager.this.f4996u.mo6598e(view);
            }
        }

        /* renamed from: b */
        void m6450b(boolean z5, int i6) {
            int m6460l = z5 ? m6460l(Integer.MIN_VALUE) : m6464p(Integer.MIN_VALUE);
            m6453e();
            if (m6460l == Integer.MIN_VALUE) {
                return;
            }
            if (!z5 || m6460l >= StaggeredGridLayoutManager.this.f4996u.mo6602i()) {
                if (z5 || m6460l <= StaggeredGridLayoutManager.this.f4996u.mo6606m()) {
                    if (i6 != Integer.MIN_VALUE) {
                        m6460l += i6;
                    }
                    this.f5030c = m6460l;
                    this.f5029b = m6460l;
                }
            }
        }

        /* renamed from: c */
        void m6451c() {
            LazySpanLookup.FullSpanItem m6431f;
            ArrayList<View> arrayList = this.f5028a;
            View view = arrayList.get(arrayList.size() - 1);
            LayoutParams m6462n = m6462n(view);
            this.f5030c = StaggeredGridLayoutManager.this.f4996u.mo6597d(view);
            if (m6462n.f5003f && (m6431f = StaggeredGridLayoutManager.this.f4982E.m6431f(m6462n.m6039a())) != null && m6431f.f5007f == 1) {
                this.f5030c += m6431f.m6438f(this.f5032e);
            }
        }

        /* renamed from: d */
        void m6452d() {
            LazySpanLookup.FullSpanItem m6431f;
            View view = this.f5028a.get(0);
            LayoutParams m6462n = m6462n(view);
            this.f5029b = StaggeredGridLayoutManager.this.f4996u.mo6600g(view);
            if (m6462n.f5003f && (m6431f = StaggeredGridLayoutManager.this.f4982E.m6431f(m6462n.m6039a())) != null && m6431f.f5007f == -1) {
                this.f5029b -= m6431f.m6438f(this.f5032e);
            }
        }

        /* renamed from: e */
        void m6453e() {
            this.f5028a.clear();
            m6465q();
            this.f5031d = 0;
        }

        /* renamed from: f */
        public int m6454f() {
            return StaggeredGridLayoutManager.this.f5001z ? m6457i(this.f5028a.size() - 1, -1, true) : m6457i(0, this.f5028a.size(), true);
        }

        /* renamed from: g */
        public int m6455g() {
            return StaggeredGridLayoutManager.this.f5001z ? m6457i(0, this.f5028a.size(), true) : m6457i(this.f5028a.size() - 1, -1, true);
        }

        /* renamed from: h */
        int m6456h(int i6, int i7, boolean z5, boolean z6, boolean z7) {
            int mo6606m = StaggeredGridLayoutManager.this.f4996u.mo6606m();
            int mo6602i = StaggeredGridLayoutManager.this.f4996u.mo6602i();
            int i8 = i7 > i6 ? 1 : -1;
            while (i6 != i7) {
                View view = this.f5028a.get(i6);
                int mo6600g = StaggeredGridLayoutManager.this.f4996u.mo6600g(view);
                int mo6597d = StaggeredGridLayoutManager.this.f4996u.mo6597d(view);
                boolean z8 = false;
                boolean z9 = !z7 ? mo6600g >= mo6602i : mo6600g > mo6602i;
                if (!z7 ? mo6597d > mo6606m : mo6597d >= mo6606m) {
                    z8 = true;
                }
                if (z9 && z8) {
                    if (!z5 || !z6) {
                        if (!z6 && mo6600g >= mo6606m && mo6597d <= mo6602i) {
                        }
                        return StaggeredGridLayoutManager.this.m6233h0(view);
                    }
                    if (mo6600g >= mo6606m && mo6597d <= mo6602i) {
                        return StaggeredGridLayoutManager.this.m6233h0(view);
                    }
                }
                i6 += i8;
            }
            return -1;
        }

        /* renamed from: i */
        int m6457i(int i6, int i7, boolean z5) {
            return m6456h(i6, i7, false, false, z5);
        }

        /* renamed from: j */
        public int m6458j() {
            return this.f5031d;
        }

        /* renamed from: k */
        int m6459k() {
            int i6 = this.f5030c;
            if (i6 != Integer.MIN_VALUE) {
                return i6;
            }
            m6451c();
            return this.f5030c;
        }

        /* renamed from: l */
        int m6460l(int i6) {
            int i7 = this.f5030c;
            if (i7 != Integer.MIN_VALUE) {
                return i7;
            }
            if (this.f5028a.size() == 0) {
                return i6;
            }
            m6451c();
            return this.f5030c;
        }

        /* renamed from: m */
        public View m6461m(int i6, int i7) {
            View view = null;
            if (i7 != -1) {
                int size = this.f5028a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f5028a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f5001z && staggeredGridLayoutManager.m6233h0(view2) >= i6) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f5001z && staggeredGridLayoutManager2.m6233h0(view2) <= i6) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f5028a.size();
                int i8 = 0;
                while (i8 < size2) {
                    View view3 = this.f5028a.get(i8);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f5001z && staggeredGridLayoutManager3.m6233h0(view3) <= i6) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f5001z && staggeredGridLayoutManager4.m6233h0(view3) >= i6) || !view3.hasFocusable()) {
                        break;
                    }
                    i8++;
                    view = view3;
                }
            }
            return view;
        }

        /* renamed from: n */
        LayoutParams m6462n(View view) {
            return (LayoutParams) view.getLayoutParams();
        }

        /* renamed from: o */
        int m6463o() {
            int i6 = this.f5029b;
            if (i6 != Integer.MIN_VALUE) {
                return i6;
            }
            m6452d();
            return this.f5029b;
        }

        /* renamed from: p */
        int m6464p(int i6) {
            int i7 = this.f5029b;
            if (i7 != Integer.MIN_VALUE) {
                return i7;
            }
            if (this.f5028a.size() == 0) {
                return i6;
            }
            m6452d();
            return this.f5029b;
        }

        /* renamed from: q */
        void m6465q() {
            this.f5029b = Integer.MIN_VALUE;
            this.f5030c = Integer.MIN_VALUE;
        }

        /* renamed from: r */
        void m6466r(int i6) {
            int i7 = this.f5029b;
            if (i7 != Integer.MIN_VALUE) {
                this.f5029b = i7 + i6;
            }
            int i8 = this.f5030c;
            if (i8 != Integer.MIN_VALUE) {
                this.f5030c = i8 + i6;
            }
        }

        /* renamed from: s */
        void m6467s() {
            int size = this.f5028a.size();
            View remove = this.f5028a.remove(size - 1);
            LayoutParams m6462n = m6462n(remove);
            m6462n.f5002e = null;
            if (m6462n.m6041c() || m6462n.m6040b()) {
                this.f5031d -= StaggeredGridLayoutManager.this.f4996u.mo6598e(remove);
            }
            if (size == 1) {
                this.f5029b = Integer.MIN_VALUE;
            }
            this.f5030c = Integer.MIN_VALUE;
        }

        /* renamed from: t */
        void m6468t() {
            View remove = this.f5028a.remove(0);
            LayoutParams m6462n = m6462n(remove);
            m6462n.f5002e = null;
            if (this.f5028a.size() == 0) {
                this.f5030c = Integer.MIN_VALUE;
            }
            if (m6462n.m6041c() || m6462n.m6040b()) {
                this.f5031d -= StaggeredGridLayoutManager.this.f4996u.mo6598e(remove);
            }
            this.f5029b = Integer.MIN_VALUE;
        }

        /* renamed from: u */
        void m6469u(View view) {
            LayoutParams m6462n = m6462n(view);
            m6462n.f5002e = this;
            this.f5028a.add(0, view);
            this.f5029b = Integer.MIN_VALUE;
            if (this.f5028a.size() == 1) {
                this.f5030c = Integer.MIN_VALUE;
            }
            if (m6462n.m6041c() || m6462n.m6040b()) {
                this.f5031d += StaggeredGridLayoutManager.this.f4996u.mo6598e(view);
            }
        }

        /* renamed from: v */
        void m6470v(int i6) {
            this.f5029b = i6;
            this.f5030c = i6;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        RecyclerView.AbstractC1099o.d m6168i0 = RecyclerView.AbstractC1099o.m6168i0(context, attributeSet, i6, i7);
        m6404H2(m6168i0.f4927a);
        m6406J2(m6168i0.f4928b);
        m6405I2(m6168i0.f4929c);
        this.f5000y = new C1121f();
        m6386a2();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
    
        if (r4.f5157e == (-1)) goto L11;
     */
    /* renamed from: A2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m6364A2(androidx.recyclerview.widget.RecyclerView.C1105u r3, androidx.recyclerview.widget.C1121f r4) {
        /*
            r2 = this;
            boolean r0 = r4.f5153a
            if (r0 == 0) goto L4d
            boolean r0 = r4.f5161i
            if (r0 == 0) goto L9
            goto L4d
        L9:
            int r0 = r4.f5154b
            r1 = -1
            if (r0 != 0) goto L1e
            int r0 = r4.f5157e
            if (r0 != r1) goto L18
        L12:
            int r4 = r4.f5159g
        L14:
            r2.m6365B2(r3, r4)
            goto L4d
        L18:
            int r4 = r4.f5158f
        L1a:
            r2.m6366C2(r3, r4)
            goto L4d
        L1e:
            int r0 = r4.f5157e
            if (r0 != r1) goto L37
            int r0 = r4.f5158f
            int r1 = r2.m6393m2(r0)
            int r0 = r0 - r1
            if (r0 >= 0) goto L2c
            goto L12
        L2c:
            int r1 = r4.f5159g
            int r4 = r4.f5154b
            int r4 = java.lang.Math.min(r0, r4)
            int r4 = r1 - r4
            goto L14
        L37:
            int r0 = r4.f5159g
            int r0 = r2.m6394n2(r0)
            int r1 = r4.f5159g
            int r0 = r0 - r1
            if (r0 >= 0) goto L43
            goto L18
        L43:
            int r1 = r4.f5158f
            int r4 = r4.f5154b
            int r4 = java.lang.Math.min(r0, r4)
            int r4 = r4 + r1
            goto L1a
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m6364A2(androidx.recyclerview.widget.RecyclerView$u, androidx.recyclerview.widget.f):void");
    }

    /* renamed from: B2 */
    private void m6365B2(RecyclerView.C1105u c1105u, int i6) {
        for (int m6193J = m6193J() - 1; m6193J >= 0; m6193J--) {
            View m6192I = m6192I(m6193J);
            if (this.f4996u.mo6600g(m6192I) < i6 || this.f4996u.mo6610q(m6192I) < i6) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) m6192I.getLayoutParams();
            if (layoutParams.f5003f) {
                for (int i7 = 0; i7 < this.f4994s; i7++) {
                    if (this.f4995t[i7].f5028a.size() == 1) {
                        return;
                    }
                }
                for (int i8 = 0; i8 < this.f4994s; i8++) {
                    this.f4995t[i8].m6467s();
                }
            } else if (layoutParams.f5002e.f5028a.size() == 1) {
                return;
            } else {
                layoutParams.f5002e.m6467s();
            }
            m6244m1(m6192I, c1105u);
        }
    }

    /* renamed from: C2 */
    private void m6366C2(RecyclerView.C1105u c1105u, int i6) {
        while (m6193J() > 0) {
            View m6192I = m6192I(0);
            if (this.f4996u.mo6597d(m6192I) > i6 || this.f4996u.mo6609p(m6192I) > i6) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) m6192I.getLayoutParams();
            if (layoutParams.f5003f) {
                for (int i7 = 0; i7 < this.f4994s; i7++) {
                    if (this.f4995t[i7].f5028a.size() == 1) {
                        return;
                    }
                }
                for (int i8 = 0; i8 < this.f4994s; i8++) {
                    this.f4995t[i8].m6468t();
                }
            } else if (layoutParams.f5002e.f5028a.size() == 1) {
                return;
            } else {
                layoutParams.f5002e.m6468t();
            }
            m6244m1(m6192I, c1105u);
        }
    }

    /* renamed from: D2 */
    private void m6367D2() {
        if (this.f4997v.mo6604k() == 1073741824) {
            return;
        }
        int m6193J = m6193J();
        float f6 = 0.0f;
        for (int i6 = 0; i6 < m6193J; i6++) {
            View m6192I = m6192I(i6);
            float mo6598e = this.f4997v.mo6598e(m6192I);
            if (mo6598e >= f6) {
                if (((LayoutParams) m6192I.getLayoutParams()).m6422e()) {
                    mo6598e = (mo6598e * 1.0f) / this.f4994s;
                }
                f6 = Math.max(f6, mo6598e);
            }
        }
        int i7 = this.f4999x;
        int round = Math.round(f6 * this.f4994s);
        if (this.f4997v.mo6604k() == Integer.MIN_VALUE) {
            round = Math.min(round, this.f4997v.mo6607n());
        }
        m6411P2(round);
        if (this.f4999x == i7) {
            return;
        }
        for (int i8 = 0; i8 < m6193J; i8++) {
            View m6192I2 = m6192I(i8);
            LayoutParams layoutParams = (LayoutParams) m6192I2.getLayoutParams();
            if (!layoutParams.f5003f) {
                if (m6420t2() && this.f4998w == 1) {
                    int i9 = this.f4994s;
                    int i10 = layoutParams.f5002e.f5032e;
                    m6192I2.offsetLeftAndRight(((-((i9 - 1) - i10)) * this.f4999x) - ((-((i9 - 1) - i10)) * i7));
                } else {
                    int i11 = layoutParams.f5002e.f5032e;
                    int i12 = this.f4998w;
                    int i13 = (this.f4999x * i11) - (i11 * i7);
                    if (i12 == 1) {
                        m6192I2.offsetLeftAndRight(i13);
                    } else {
                        m6192I2.offsetTopAndBottom(i13);
                    }
                }
            }
        }
    }

    /* renamed from: E2 */
    private void m6368E2() {
        this.f4978A = (this.f4998w == 1 || !m6420t2()) ? this.f5001z : !this.f5001z;
    }

    /* renamed from: G2 */
    private void m6369G2(int i6) {
        C1121f c1121f = this.f5000y;
        c1121f.f5157e = i6;
        c1121f.f5156d = this.f4978A != (i6 == -1) ? -1 : 1;
    }

    /* renamed from: K2 */
    private void m6370K2(int i6, int i7) {
        for (int i8 = 0; i8 < this.f4994s; i8++) {
            if (!this.f4995t[i8].f5028a.isEmpty()) {
                m6376Q2(this.f4995t[i8], i6, i7);
            }
        }
    }

    /* renamed from: L2 */
    private boolean m6371L2(RecyclerView.C1109y c1109y, C1114b c1114b) {
        boolean z5 = this.f4984G;
        int m6358b = c1109y.m6358b();
        c1114b.f5021a = z5 ? m6389g2(m6358b) : m6388c2(m6358b);
        c1114b.f5022b = Integer.MIN_VALUE;
        return true;
    }

    /* renamed from: M1 */
    private void m6372M1(View view) {
        for (int i6 = this.f4994s - 1; i6 >= 0; i6--) {
            this.f4995t[i6].m6449a(view);
        }
    }

    /* renamed from: N1 */
    private void m6373N1(C1114b c1114b) {
        boolean z5;
        SavedState savedState = this.f4986I;
        int i6 = savedState.f5012g;
        if (i6 > 0) {
            if (i6 == this.f4994s) {
                for (int i7 = 0; i7 < this.f4994s; i7++) {
                    this.f4995t[i7].m6453e();
                    SavedState savedState2 = this.f4986I;
                    int i8 = savedState2.f5013h[i7];
                    if (i8 != Integer.MIN_VALUE) {
                        i8 += savedState2.f5018m ? this.f4996u.mo6602i() : this.f4996u.mo6606m();
                    }
                    this.f4995t[i7].m6470v(i8);
                }
            } else {
                savedState.m6442m();
                SavedState savedState3 = this.f4986I;
                savedState3.f5010c = savedState3.f5011f;
            }
        }
        SavedState savedState4 = this.f4986I;
        this.f4985H = savedState4.f5019n;
        m6405I2(savedState4.f5017l);
        m6368E2();
        SavedState savedState5 = this.f4986I;
        int i9 = savedState5.f5010c;
        if (i9 != -1) {
            this.f4980C = i9;
            z5 = savedState5.f5018m;
        } else {
            z5 = this.f4978A;
        }
        c1114b.f5023c = z5;
        if (savedState5.f5014i > 1) {
            LazySpanLookup lazySpanLookup = this.f4982E;
            lazySpanLookup.f5004a = savedState5.f5015j;
            lazySpanLookup.f5005b = savedState5.f5016k;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* renamed from: O2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m6374O2(int r5, androidx.recyclerview.widget.RecyclerView.C1109y r6) {
        /*
            r4 = this;
            androidx.recyclerview.widget.f r0 = r4.f5000y
            r1 = 0
            r0.f5154b = r1
            r0.f5155c = r5
            boolean r0 = r4.m6262x0()
            r2 = 1
            if (r0 == 0) goto L2e
            int r6 = r6.m6359c()
            r0 = -1
            if (r6 == r0) goto L2e
            boolean r0 = r4.f4978A
            if (r6 >= r5) goto L1b
            r5 = 1
            goto L1c
        L1b:
            r5 = 0
        L1c:
            if (r0 != r5) goto L25
            androidx.recyclerview.widget.i r5 = r4.f4996u
            int r5 = r5.mo6607n()
            goto L2f
        L25:
            androidx.recyclerview.widget.i r5 = r4.f4996u
            int r5 = r5.mo6607n()
            r6 = r5
            r5 = 0
            goto L30
        L2e:
            r5 = 0
        L2f:
            r6 = 0
        L30:
            boolean r0 = r4.m6197M()
            if (r0 == 0) goto L4d
            androidx.recyclerview.widget.f r0 = r4.f5000y
            androidx.recyclerview.widget.i r3 = r4.f4996u
            int r3 = r3.mo6606m()
            int r3 = r3 - r6
            r0.f5158f = r3
            androidx.recyclerview.widget.f r6 = r4.f5000y
            androidx.recyclerview.widget.i r0 = r4.f4996u
            int r0 = r0.mo6602i()
            int r0 = r0 + r5
            r6.f5159g = r0
            goto L5d
        L4d:
            androidx.recyclerview.widget.f r0 = r4.f5000y
            androidx.recyclerview.widget.i r3 = r4.f4996u
            int r3 = r3.mo6601h()
            int r3 = r3 + r5
            r0.f5159g = r3
            androidx.recyclerview.widget.f r5 = r4.f5000y
            int r6 = -r6
            r5.f5158f = r6
        L5d:
            androidx.recyclerview.widget.f r5 = r4.f5000y
            r5.f5160h = r1
            r5.f5153a = r2
            androidx.recyclerview.widget.i r6 = r4.f4996u
            int r6 = r6.mo6604k()
            if (r6 != 0) goto L74
            androidx.recyclerview.widget.i r6 = r4.f4996u
            int r6 = r6.mo6601h()
            if (r6 != 0) goto L74
            r1 = 1
        L74:
            r5.f5161i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m6374O2(int, androidx.recyclerview.widget.RecyclerView$y):void");
    }

    /* renamed from: Q1 */
    private void m6375Q1(View view, LayoutParams layoutParams, C1121f c1121f) {
        if (c1121f.f5157e == 1) {
            if (layoutParams.f5003f) {
                m6372M1(view);
                return;
            } else {
                layoutParams.f5002e.m6449a(view);
                return;
            }
        }
        if (layoutParams.f5003f) {
            m6402z2(view);
        } else {
            layoutParams.f5002e.m6469u(view);
        }
    }

    /* renamed from: Q2 */
    private void m6376Q2(C1115c c1115c, int i6, int i7) {
        int m6458j = c1115c.m6458j();
        if (i6 == -1) {
            if (c1115c.m6463o() + m6458j > i7) {
                return;
            }
        } else if (c1115c.m6459k() - m6458j < i7) {
            return;
        }
        this.f4979B.set(c1115c.f5032e, false);
    }

    /* renamed from: R1 */
    private int m6377R1(int i6) {
        if (m6193J() == 0) {
            return this.f4978A ? 1 : -1;
        }
        return (i6 < m6416j2()) != this.f4978A ? -1 : 1;
    }

    /* renamed from: R2 */
    private int m6378R2(int i6, int i7, int i8) {
        if (i7 == 0 && i8 == 0) {
            return i6;
        }
        int mode = View.MeasureSpec.getMode(i6);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i6) - i7) - i8), mode) : i6;
    }

    /* renamed from: T1 */
    private boolean m6379T1(C1115c c1115c) {
        if (this.f4978A) {
            if (c1115c.m6459k() < this.f4996u.mo6602i()) {
                ArrayList<View> arrayList = c1115c.f5028a;
                return !c1115c.m6462n(arrayList.get(arrayList.size() - 1)).f5003f;
            }
        } else if (c1115c.m6463o() > this.f4996u.mo6606m()) {
            return !c1115c.m6462n(c1115c.f5028a.get(0)).f5003f;
        }
        return false;
    }

    /* renamed from: U1 */
    private int m6380U1(RecyclerView.C1109y c1109y) {
        if (m6193J() == 0) {
            return 0;
        }
        return C1127l.m6628a(c1109y, this.f4996u, m6414e2(!this.f4991N), m6413d2(!this.f4991N), this, this.f4991N);
    }

    /* renamed from: V1 */
    private int m6381V1(RecyclerView.C1109y c1109y) {
        if (m6193J() == 0) {
            return 0;
        }
        return C1127l.m6629b(c1109y, this.f4996u, m6414e2(!this.f4991N), m6413d2(!this.f4991N), this, this.f4991N, this.f4978A);
    }

    /* renamed from: W1 */
    private int m6382W1(RecyclerView.C1109y c1109y) {
        if (m6193J() == 0) {
            return 0;
        }
        return C1127l.m6630c(c1109y, this.f4996u, m6414e2(!this.f4991N), m6413d2(!this.f4991N), this, this.f4991N);
    }

    /* renamed from: X1 */
    private int m6383X1(int i6) {
        return i6 != 1 ? i6 != 2 ? i6 != 17 ? i6 != 33 ? i6 != 66 ? (i6 == 130 && this.f4998w == 1) ? 1 : Integer.MIN_VALUE : this.f4998w == 0 ? 1 : Integer.MIN_VALUE : this.f4998w == 1 ? -1 : Integer.MIN_VALUE : this.f4998w == 0 ? -1 : Integer.MIN_VALUE : (this.f4998w != 1 && m6420t2()) ? -1 : 1 : (this.f4998w != 1 && m6420t2()) ? 1 : -1;
    }

    /* renamed from: Y1 */
    private LazySpanLookup.FullSpanItem m6384Y1(int i6) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f5008g = new int[this.f4994s];
        for (int i7 = 0; i7 < this.f4994s; i7++) {
            fullSpanItem.f5008g[i7] = i6 - this.f4995t[i7].m6460l(i6);
        }
        return fullSpanItem;
    }

    /* renamed from: Z1 */
    private LazySpanLookup.FullSpanItem m6385Z1(int i6) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f5008g = new int[this.f4994s];
        for (int i7 = 0; i7 < this.f4994s; i7++) {
            fullSpanItem.f5008g[i7] = this.f4995t[i7].m6464p(i6) - i6;
        }
        return fullSpanItem;
    }

    /* renamed from: a2 */
    private void m6386a2() {
        this.f4996u = AbstractC1124i.m6595b(this, this.f4998w);
        this.f4997v = AbstractC1124i.m6595b(this, 1 - this.f4998w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* renamed from: b2 */
    private int m6387b2(RecyclerView.C1105u c1105u, C1121f c1121f, RecyclerView.C1109y c1109y) {
        int i6;
        C1115c c1115c;
        int mo6598e;
        int i7;
        int i8;
        int mo6598e2;
        RecyclerView.AbstractC1099o abstractC1099o;
        View view;
        int i9;
        int i10;
        ?? r9 = 0;
        this.f4979B.set(0, this.f4994s, true);
        if (this.f5000y.f5161i) {
            i6 = c1121f.f5157e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i6 = c1121f.f5157e == 1 ? c1121f.f5159g + c1121f.f5154b : c1121f.f5158f - c1121f.f5154b;
        }
        m6370K2(c1121f.f5157e, i6);
        int mo6602i = this.f4978A ? this.f4996u.mo6602i() : this.f4996u.mo6606m();
        boolean z5 = false;
        while (c1121f.m6575a(c1109y) && (this.f5000y.f5161i || !this.f4979B.isEmpty())) {
            View m6576b = c1121f.m6576b(c1105u);
            LayoutParams layoutParams = (LayoutParams) m6576b.getLayoutParams();
            int m6039a = layoutParams.m6039a();
            int m6432g = this.f4982E.m6432g(m6039a);
            boolean z6 = m6432g == -1;
            if (z6) {
                c1115c = layoutParams.f5003f ? this.f4995t[r9] : m6396p2(c1121f);
                this.f4982E.m6436n(m6039a, c1115c);
            } else {
                c1115c = this.f4995t[m6432g];
            }
            C1115c c1115c2 = c1115c;
            layoutParams.f5002e = c1115c2;
            if (c1121f.f5157e == 1) {
                m6223d(m6576b);
            } else {
                m6225e(m6576b, r9);
            }
            m6399v2(m6576b, layoutParams, r9);
            if (c1121f.f5157e == 1) {
                int m6392l2 = layoutParams.f5003f ? m6392l2(mo6602i) : c1115c2.m6460l(mo6602i);
                int mo6598e3 = this.f4996u.mo6598e(m6576b) + m6392l2;
                if (z6 && layoutParams.f5003f) {
                    LazySpanLookup.FullSpanItem m6384Y1 = m6384Y1(m6392l2);
                    m6384Y1.f5007f = -1;
                    m6384Y1.f5006c = m6039a;
                    this.f4982E.m6426a(m6384Y1);
                }
                i7 = mo6598e3;
                mo6598e = m6392l2;
            } else {
                int m6395o2 = layoutParams.f5003f ? m6395o2(mo6602i) : c1115c2.m6464p(mo6602i);
                mo6598e = m6395o2 - this.f4996u.mo6598e(m6576b);
                if (z6 && layoutParams.f5003f) {
                    LazySpanLookup.FullSpanItem m6385Z1 = m6385Z1(m6395o2);
                    m6385Z1.f5007f = 1;
                    m6385Z1.f5006c = m6039a;
                    this.f4982E.m6426a(m6385Z1);
                }
                i7 = m6395o2;
            }
            if (layoutParams.f5003f && c1121f.f5156d == -1) {
                if (!z6) {
                    if (!(c1121f.f5157e == 1 ? m6409O1() : m6410P1())) {
                        LazySpanLookup.FullSpanItem m6431f = this.f4982E.m6431f(m6039a);
                        if (m6431f != null) {
                            m6431f.f5009h = true;
                        }
                    }
                }
                this.f4990M = true;
            }
            m6375Q1(m6576b, layoutParams, c1121f);
            if (m6420t2() && this.f4998w == 1) {
                int mo6602i2 = layoutParams.f5003f ? this.f4997v.mo6602i() : this.f4997v.mo6602i() - (((this.f4994s - 1) - c1115c2.f5032e) * this.f4999x);
                mo6598e2 = mo6602i2;
                i8 = mo6602i2 - this.f4997v.mo6598e(m6576b);
            } else {
                int mo6606m = layoutParams.f5003f ? this.f4997v.mo6606m() : (c1115c2.f5032e * this.f4999x) + this.f4997v.mo6606m();
                i8 = mo6606m;
                mo6598e2 = this.f4997v.mo6598e(m6576b) + mo6606m;
            }
            if (this.f4998w == 1) {
                abstractC1099o = this;
                view = m6576b;
                i9 = i8;
                i8 = mo6598e;
                i10 = mo6598e2;
            } else {
                abstractC1099o = this;
                view = m6576b;
                i9 = mo6598e;
                i10 = i7;
                i7 = mo6598e2;
            }
            abstractC1099o.m6265z0(view, i9, i8, i10, i7);
            if (layoutParams.f5003f) {
                m6370K2(this.f5000y.f5157e, i6);
            } else {
                m6376Q2(c1115c2, this.f5000y.f5157e, i6);
            }
            m6364A2(c1105u, this.f5000y);
            if (this.f5000y.f5160h && m6576b.hasFocusable()) {
                if (layoutParams.f5003f) {
                    this.f4979B.clear();
                } else {
                    this.f4979B.set(c1115c2.f5032e, false);
                    z5 = true;
                    r9 = 0;
                }
            }
            z5 = true;
            r9 = 0;
        }
        if (!z5) {
            m6364A2(c1105u, this.f5000y);
        }
        int mo6606m2 = this.f5000y.f5157e == -1 ? this.f4996u.mo6606m() - m6395o2(this.f4996u.mo6606m()) : m6392l2(this.f4996u.mo6602i()) - this.f4996u.mo6602i();
        if (mo6606m2 > 0) {
            return Math.min(c1121f.f5154b, mo6606m2);
        }
        return 0;
    }

    /* renamed from: c2 */
    private int m6388c2(int i6) {
        int m6193J = m6193J();
        for (int i7 = 0; i7 < m6193J; i7++) {
            int m6233h0 = m6233h0(m6192I(i7));
            if (m6233h0 >= 0 && m6233h0 < i6) {
                return m6233h0;
            }
        }
        return 0;
    }

    /* renamed from: g2 */
    private int m6389g2(int i6) {
        for (int m6193J = m6193J() - 1; m6193J >= 0; m6193J--) {
            int m6233h0 = m6233h0(m6192I(m6193J));
            if (m6233h0 >= 0 && m6233h0 < i6) {
                return m6233h0;
            }
        }
        return 0;
    }

    /* renamed from: h2 */
    private void m6390h2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, boolean z5) {
        int mo6602i;
        int m6392l2 = m6392l2(Integer.MIN_VALUE);
        if (m6392l2 != Integer.MIN_VALUE && (mo6602i = this.f4996u.mo6602i() - m6392l2) > 0) {
            int i6 = mo6602i - (-m6403F2(-mo6602i, c1105u, c1109y));
            if (!z5 || i6 <= 0) {
                return;
            }
            this.f4996u.mo6611r(i6);
        }
    }

    /* renamed from: i2 */
    private void m6391i2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, boolean z5) {
        int mo6606m;
        int m6395o2 = m6395o2(Integer.MAX_VALUE);
        if (m6395o2 != Integer.MAX_VALUE && (mo6606m = m6395o2 - this.f4996u.mo6606m()) > 0) {
            int m6403F2 = mo6606m - m6403F2(mo6606m, c1105u, c1109y);
            if (!z5 || m6403F2 <= 0) {
                return;
            }
            this.f4996u.mo6611r(-m6403F2);
        }
    }

    /* renamed from: l2 */
    private int m6392l2(int i6) {
        int m6460l = this.f4995t[0].m6460l(i6);
        for (int i7 = 1; i7 < this.f4994s; i7++) {
            int m6460l2 = this.f4995t[i7].m6460l(i6);
            if (m6460l2 > m6460l) {
                m6460l = m6460l2;
            }
        }
        return m6460l;
    }

    /* renamed from: m2 */
    private int m6393m2(int i6) {
        int m6464p = this.f4995t[0].m6464p(i6);
        for (int i7 = 1; i7 < this.f4994s; i7++) {
            int m6464p2 = this.f4995t[i7].m6464p(i6);
            if (m6464p2 > m6464p) {
                m6464p = m6464p2;
            }
        }
        return m6464p;
    }

    /* renamed from: n2 */
    private int m6394n2(int i6) {
        int m6460l = this.f4995t[0].m6460l(i6);
        for (int i7 = 1; i7 < this.f4994s; i7++) {
            int m6460l2 = this.f4995t[i7].m6460l(i6);
            if (m6460l2 < m6460l) {
                m6460l = m6460l2;
            }
        }
        return m6460l;
    }

    /* renamed from: o2 */
    private int m6395o2(int i6) {
        int m6464p = this.f4995t[0].m6464p(i6);
        for (int i7 = 1; i7 < this.f4994s; i7++) {
            int m6464p2 = this.f4995t[i7].m6464p(i6);
            if (m6464p2 < m6464p) {
                m6464p = m6464p2;
            }
        }
        return m6464p;
    }

    /* renamed from: p2 */
    private C1115c m6396p2(C1121f c1121f) {
        int i6;
        int i7;
        int i8;
        if (m6401x2(c1121f.f5157e)) {
            i7 = this.f4994s - 1;
            i6 = -1;
            i8 = -1;
        } else {
            i6 = this.f4994s;
            i7 = 0;
            i8 = 1;
        }
        C1115c c1115c = null;
        if (c1121f.f5157e == 1) {
            int mo6606m = this.f4996u.mo6606m();
            int i9 = Integer.MAX_VALUE;
            while (i7 != i6) {
                C1115c c1115c2 = this.f4995t[i7];
                int m6460l = c1115c2.m6460l(mo6606m);
                if (m6460l < i9) {
                    c1115c = c1115c2;
                    i9 = m6460l;
                }
                i7 += i8;
            }
            return c1115c;
        }
        int mo6602i = this.f4996u.mo6602i();
        int i10 = Integer.MIN_VALUE;
        while (i7 != i6) {
            C1115c c1115c3 = this.f4995t[i7];
            int m6464p = c1115c3.m6464p(mo6602i);
            if (m6464p > i10) {
                c1115c = c1115c3;
                i10 = m6464p;
            }
            i7 += i8;
        }
        return c1115c;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003c  */
    /* renamed from: q2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m6397q2(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.f4978A
            if (r0 == 0) goto L9
            int r0 = r6.m6417k2()
            goto Ld
        L9:
            int r0 = r6.m6416j2()
        Ld:
            r1 = 8
            if (r9 != r1) goto L1a
            if (r7 >= r8) goto L16
            int r2 = r8 + 1
            goto L1c
        L16:
            int r2 = r7 + 1
            r3 = r8
            goto L1d
        L1a:
            int r2 = r7 + r8
        L1c:
            r3 = r7
        L1d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r4 = r6.f4982E
            r4.m6433h(r3)
            r4 = 1
            if (r9 == r4) goto L3c
            r5 = 2
            if (r9 == r5) goto L36
            if (r9 == r1) goto L2b
            goto L41
        L2b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f4982E
            r9.m6435k(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r7 = r6.f4982E
            r7.m6434j(r8, r4)
            goto L41
        L36:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f4982E
            r9.m6435k(r7, r8)
            goto L41
        L3c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f4982E
            r9.m6434j(r7, r8)
        L41:
            if (r2 > r0) goto L44
            return
        L44:
            boolean r7 = r6.f4978A
            if (r7 == 0) goto L4d
            int r7 = r6.m6416j2()
            goto L51
        L4d:
            int r7 = r6.m6417k2()
        L51:
            if (r3 > r7) goto L56
            r6.m6256t1()
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m6397q2(int, int, int):void");
    }

    /* renamed from: u2 */
    private void m6398u2(View view, int i6, int i7, boolean z5) {
        m6237j(view, this.f4988K);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        Rect rect = this.f4988K;
        int m6378R2 = m6378R2(i6, i8 + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int i9 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        Rect rect2 = this.f4988K;
        int m6378R22 = m6378R2(i7, i9 + rect2.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect2.bottom);
        if (z5 ? m6191H1(view, m6378R2, m6378R22, layoutParams) : m6186F1(view, m6378R2, m6378R22, layoutParams)) {
            view.measure(m6378R2, m6378R22);
        }
    }

    /* renamed from: v2 */
    private void m6399v2(View view, LayoutParams layoutParams, boolean z5) {
        int m6165K;
        int m6165K2;
        if (layoutParams.f5003f) {
            if (this.f4998w != 1) {
                m6398u2(view, RecyclerView.AbstractC1099o.m6165K(m6247o0(), m6249p0(), m6226e0() + m6228f0(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), this.f4987J, z5);
                return;
            }
            m6165K = this.f4987J;
        } else {
            if (this.f4998w != 1) {
                m6165K = RecyclerView.AbstractC1099o.m6165K(m6247o0(), m6249p0(), m6226e0() + m6228f0(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true);
                m6165K2 = RecyclerView.AbstractC1099o.m6165K(this.f4999x, m6212X(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
                m6398u2(view, m6165K, m6165K2, z5);
            }
            m6165K = RecyclerView.AbstractC1099o.m6165K(this.f4999x, m6249p0(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
        }
        m6165K2 = RecyclerView.AbstractC1099o.m6165K(m6211W(), m6212X(), m6230g0() + m6224d0(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true);
        m6398u2(view, m6165K, m6165K2, z5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x014b, code lost:
    
        if (m6412S1() != false) goto L90;
     */
    /* renamed from: w2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m6400w2(androidx.recyclerview.widget.RecyclerView.C1105u r9, androidx.recyclerview.widget.RecyclerView.C1109y r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m6400w2(androidx.recyclerview.widget.RecyclerView$u, androidx.recyclerview.widget.RecyclerView$y, boolean):void");
    }

    /* renamed from: x2 */
    private boolean m6401x2(int i6) {
        if (this.f4998w == 0) {
            return (i6 == -1) != this.f4978A;
        }
        return ((i6 == -1) == this.f4978A) == m6420t2();
    }

    /* renamed from: z2 */
    private void m6402z2(View view) {
        for (int i6 = this.f4994s - 1; i6 >= 0; i6--) {
            this.f4995t[i6].m6469u(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: C0 */
    public void mo6180C0(int i6) {
        super.mo6180C0(i6);
        for (int i7 = 0; i7 < this.f4994s; i7++) {
            this.f4995t[i7].m6466r(i6);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: C1 */
    public void mo5768C1(Rect rect, int i6, int i7) {
        int m6169n;
        int m6169n2;
        int m6226e0 = m6226e0() + m6228f0();
        int m6230g0 = m6230g0() + m6224d0();
        if (this.f4998w == 1) {
            m6169n2 = RecyclerView.AbstractC1099o.m6169n(i7, rect.height() + m6230g0, m6219b0());
            m6169n = RecyclerView.AbstractC1099o.m6169n(i6, (this.f4999x * this.f4994s) + m6226e0, m6222c0());
        } else {
            m6169n = RecyclerView.AbstractC1099o.m6169n(i6, rect.width() + m6226e0, m6222c0());
            m6169n2 = RecyclerView.AbstractC1099o.m6169n(i7, (this.f4999x * this.f4994s) + m6230g0, m6219b0());
        }
        m6179B1(m6169n, m6169n2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: D */
    public RecyclerView.LayoutParams mo5769D() {
        return this.f4998w == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: D0 */
    public void mo6181D0(int i6) {
        super.mo6181D0(i6);
        for (int i7 = 0; i7 < this.f4994s; i7++) {
            this.f4995t[i7].m6466r(i6);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: E */
    public RecyclerView.LayoutParams mo5770E(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: E0 */
    public void mo6183E0(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        this.f4982E.m6427b();
        for (int i6 = 0; i6 < this.f4994s; i6++) {
            this.f4995t[i6].m6453e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: F */
    public RecyclerView.LayoutParams mo5771F(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    /* renamed from: F2 */
    int m6403F2(int i6, RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        if (m6193J() == 0 || i6 == 0) {
            return 0;
        }
        m6421y2(i6, c1109y);
        int m6387b2 = m6387b2(c1105u, this.f5000y, c1109y);
        if (this.f5000y.f5154b >= m6387b2) {
            i6 = i6 < 0 ? -m6387b2 : m6387b2;
        }
        this.f4996u.mo6611r(-i6);
        this.f4984G = this.f4978A;
        C1121f c1121f = this.f5000y;
        c1121f.f5154b = 0;
        m6364A2(c1105u, c1121f);
        return i6;
    }

    /* renamed from: H2 */
    public void m6404H2(int i6) {
        if (i6 != 0 && i6 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        mo5852g(null);
        if (i6 == this.f4998w) {
            return;
        }
        this.f4998w = i6;
        AbstractC1124i abstractC1124i = this.f4996u;
        this.f4996u = this.f4997v;
        this.f4997v = abstractC1124i;
        m6256t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: I0 */
    public void mo5835I0(RecyclerView recyclerView, RecyclerView.C1105u c1105u) {
        super.mo5835I0(recyclerView, c1105u);
        m6248o1(this.f4993P);
        for (int i6 = 0; i6 < this.f4994s; i6++) {
            this.f4995t[i6].m6453e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: I1 */
    public void mo5836I1(RecyclerView recyclerView, RecyclerView.C1109y c1109y, int i6) {
        C1122g c1122g = new C1122g(recyclerView.getContext());
        c1122g.m6349p(i6);
        m6194J1(c1122g);
    }

    /* renamed from: I2 */
    public void m6405I2(boolean z5) {
        mo5852g(null);
        SavedState savedState = this.f4986I;
        if (savedState != null && savedState.f5017l != z5) {
            savedState.f5017l = z5;
        }
        this.f5001z = z5;
        m6256t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: J0 */
    public View mo5772J0(View view, int i6, RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        View m6177B;
        View m6461m;
        if (m6193J() == 0 || (m6177B = m6177B(view)) == null) {
            return null;
        }
        m6368E2();
        int m6383X1 = m6383X1(i6);
        if (m6383X1 == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) m6177B.getLayoutParams();
        boolean z5 = layoutParams.f5003f;
        C1115c c1115c = layoutParams.f5002e;
        int m6417k2 = m6383X1 == 1 ? m6417k2() : m6416j2();
        m6374O2(m6417k2, c1109y);
        m6369G2(m6383X1);
        C1121f c1121f = this.f5000y;
        c1121f.f5155c = c1121f.f5156d + m6417k2;
        c1121f.f5154b = (int) (this.f4996u.mo6607n() * 0.33333334f);
        C1121f c1121f2 = this.f5000y;
        c1121f2.f5160h = true;
        c1121f2.f5153a = false;
        m6387b2(c1105u, c1121f2, c1109y);
        this.f4984G = this.f4978A;
        if (!z5 && (m6461m = c1115c.m6461m(m6417k2, m6383X1)) != null && m6461m != m6177B) {
            return m6461m;
        }
        if (m6401x2(m6383X1)) {
            for (int i7 = this.f4994s - 1; i7 >= 0; i7--) {
                View m6461m2 = this.f4995t[i7].m6461m(m6417k2, m6383X1);
                if (m6461m2 != null && m6461m2 != m6177B) {
                    return m6461m2;
                }
            }
        } else {
            for (int i8 = 0; i8 < this.f4994s; i8++) {
                View m6461m3 = this.f4995t[i8].m6461m(m6417k2, m6383X1);
                if (m6461m3 != null && m6461m3 != m6177B) {
                    return m6461m3;
                }
            }
        }
        boolean z6 = (this.f5001z ^ true) == (m6383X1 == -1);
        if (!z5) {
            View mo5833C = mo5833C(z6 ? c1115c.m6454f() : c1115c.m6455g());
            if (mo5833C != null && mo5833C != m6177B) {
                return mo5833C;
            }
        }
        if (m6401x2(m6383X1)) {
            for (int i9 = this.f4994s - 1; i9 >= 0; i9--) {
                if (i9 != c1115c.f5032e) {
                    C1115c[] c1115cArr = this.f4995t;
                    View mo5833C2 = mo5833C(z6 ? c1115cArr[i9].m6454f() : c1115cArr[i9].m6455g());
                    if (mo5833C2 != null && mo5833C2 != m6177B) {
                        return mo5833C2;
                    }
                }
            }
        } else {
            for (int i10 = 0; i10 < this.f4994s; i10++) {
                C1115c[] c1115cArr2 = this.f4995t;
                View mo5833C3 = mo5833C(z6 ? c1115cArr2[i10].m6454f() : c1115cArr2[i10].m6455g());
                if (mo5833C3 != null && mo5833C3 != m6177B) {
                    return mo5833C3;
                }
            }
        }
        return null;
    }

    /* renamed from: J2 */
    public void m6406J2(int i6) {
        mo5852g(null);
        if (i6 != this.f4994s) {
            m6419s2();
            this.f4994s = i6;
            this.f4979B = new BitSet(this.f4994s);
            this.f4995t = new C1115c[this.f4994s];
            for (int i7 = 0; i7 < this.f4994s; i7++) {
                this.f4995t[i7] = new C1115c(i7);
            }
            m6256t1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: K0 */
    public void mo5837K0(AccessibilityEvent accessibilityEvent) {
        super.mo5837K0(accessibilityEvent);
        if (m6193J() > 0) {
            View m6414e2 = m6414e2(false);
            View m6413d2 = m6413d2(false);
            if (m6414e2 == null || m6413d2 == null) {
                return;
            }
            int m6233h0 = m6233h0(m6414e2);
            int m6233h02 = m6233h0(m6413d2);
            if (m6233h0 < m6233h02) {
                accessibilityEvent.setFromIndex(m6233h0);
                accessibilityEvent.setToIndex(m6233h02);
            } else {
                accessibilityEvent.setFromIndex(m6233h02);
                accessibilityEvent.setToIndex(m6233h0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: L1 */
    public boolean mo5773L1() {
        return this.f4986I == null;
    }

    /* renamed from: M2 */
    boolean m6407M2(RecyclerView.C1109y c1109y, C1114b c1114b) {
        int i6;
        int mo6606m;
        int mo6600g;
        if (!c1109y.m6361e() && (i6 = this.f4980C) != -1) {
            if (i6 >= 0 && i6 < c1109y.m6358b()) {
                SavedState savedState = this.f4986I;
                if (savedState == null || savedState.f5010c == -1 || savedState.f5012g < 1) {
                    View mo5833C = mo5833C(this.f4980C);
                    if (mo5833C != null) {
                        c1114b.f5021a = this.f4978A ? m6417k2() : m6416j2();
                        if (this.f4981D != Integer.MIN_VALUE) {
                            if (c1114b.f5023c) {
                                mo6606m = this.f4996u.mo6602i() - this.f4981D;
                                mo6600g = this.f4996u.mo6597d(mo5833C);
                            } else {
                                mo6606m = this.f4996u.mo6606m() + this.f4981D;
                                mo6600g = this.f4996u.mo6600g(mo5833C);
                            }
                            c1114b.f5022b = mo6606m - mo6600g;
                            return true;
                        }
                        if (this.f4996u.mo6598e(mo5833C) > this.f4996u.mo6607n()) {
                            c1114b.f5022b = c1114b.f5023c ? this.f4996u.mo6602i() : this.f4996u.mo6606m();
                            return true;
                        }
                        int mo6600g2 = this.f4996u.mo6600g(mo5833C) - this.f4996u.mo6606m();
                        if (mo6600g2 < 0) {
                            c1114b.f5022b = -mo6600g2;
                            return true;
                        }
                        int mo6602i = this.f4996u.mo6602i() - this.f4996u.mo6597d(mo5833C);
                        if (mo6602i < 0) {
                            c1114b.f5022b = mo6602i;
                            return true;
                        }
                        c1114b.f5022b = Integer.MIN_VALUE;
                    } else {
                        int i7 = this.f4980C;
                        c1114b.f5021a = i7;
                        int i8 = this.f4981D;
                        if (i8 == Integer.MIN_VALUE) {
                            c1114b.f5023c = m6377R1(i7) == 1;
                            c1114b.m6445a();
                        } else {
                            c1114b.m6446b(i8);
                        }
                        c1114b.f5024d = true;
                    }
                } else {
                    c1114b.f5022b = Integer.MIN_VALUE;
                    c1114b.f5021a = this.f4980C;
                }
                return true;
            }
            this.f4980C = -1;
            this.f4981D = Integer.MIN_VALUE;
        }
        return false;
    }

    /* renamed from: N2 */
    void m6408N2(RecyclerView.C1109y c1109y, C1114b c1114b) {
        if (m6407M2(c1109y, c1114b) || m6371L2(c1109y, c1114b)) {
            return;
        }
        c1114b.m6445a();
        c1114b.f5021a = 0;
    }

    /* renamed from: O1 */
    boolean m6409O1() {
        int m6460l = this.f4995t[0].m6460l(Integer.MIN_VALUE);
        for (int i6 = 1; i6 < this.f4994s; i6++) {
            if (this.f4995t[i6].m6460l(Integer.MIN_VALUE) != m6460l) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: P1 */
    boolean m6410P1() {
        int m6464p = this.f4995t[0].m6464p(Integer.MIN_VALUE);
        for (int i6 = 1; i6 < this.f4994s; i6++) {
            if (this.f4995t[i6].m6464p(Integer.MIN_VALUE) != m6464p) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: P2 */
    void m6411P2(int i6) {
        this.f4999x = i6 / this.f4994s;
        this.f4987J = View.MeasureSpec.makeMeasureSpec(i6, this.f4997v.mo6604k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: R0 */
    public void mo5777R0(RecyclerView recyclerView, int i6, int i7) {
        m6397q2(i6, i7, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: S0 */
    public void mo5778S0(RecyclerView recyclerView) {
        this.f4982E.m6427b();
        m6256t1();
    }

    /* renamed from: S1 */
    boolean m6412S1() {
        int m6416j2;
        int m6417k2;
        if (m6193J() == 0 || this.f4983F == 0 || !m6253r0()) {
            return false;
        }
        if (this.f4978A) {
            m6416j2 = m6417k2();
            m6417k2 = m6416j2();
        } else {
            m6416j2 = m6416j2();
            m6417k2 = m6417k2();
        }
        if (m6416j2 == 0 && m6418r2() != null) {
            this.f4982E.m6427b();
        } else {
            if (!this.f4990M) {
                return false;
            }
            int i6 = this.f4978A ? -1 : 1;
            int i7 = m6417k2 + 1;
            LazySpanLookup.FullSpanItem m6430e = this.f4982E.m6430e(m6416j2, i7, i6, true);
            if (m6430e == null) {
                this.f4990M = false;
                this.f4982E.m6429d(i7);
                return false;
            }
            LazySpanLookup.FullSpanItem m6430e2 = this.f4982E.m6430e(m6416j2, m6430e.f5006c, i6 * (-1), true);
            if (m6430e2 == null) {
                this.f4982E.m6429d(m6430e.f5006c);
            } else {
                this.f4982E.m6429d(m6430e2.f5006c + 1);
            }
        }
        m6258u1();
        m6256t1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: T0 */
    public void mo5780T0(RecyclerView recyclerView, int i6, int i7, int i8) {
        m6397q2(i6, i7, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: U0 */
    public void mo5782U0(RecyclerView recyclerView, int i6, int i7) {
        m6397q2(i6, i7, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: W0 */
    public void mo5783W0(RecyclerView recyclerView, int i6, int i7, Object obj) {
        m6397q2(i6, i7, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: X0 */
    public void mo5784X0(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        m6400w2(c1105u, c1109y, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: Y0 */
    public void mo5785Y0(RecyclerView.C1109y c1109y) {
        super.mo5785Y0(c1109y);
        this.f4980C = -1;
        this.f4981D = Integer.MIN_VALUE;
        this.f4986I = null;
        this.f4989L.m6447c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1108x.b
    /* renamed from: a */
    public PointF mo5846a(int i6) {
        int m6377R1 = m6377R1(i6);
        PointF pointF = new PointF();
        if (m6377R1 == 0) {
            return null;
        }
        if (this.f4998w == 0) {
            pointF.x = m6377R1;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = m6377R1;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: c1 */
    public void mo5849c1(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f4986I = savedState;
            if (this.f4980C != -1) {
                savedState.m6441f();
                this.f4986I.m6442m();
            }
            m6256t1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: d1 */
    public Parcelable mo5851d1() {
        int m6464p;
        int mo6606m;
        int[] iArr;
        if (this.f4986I != null) {
            return new SavedState(this.f4986I);
        }
        SavedState savedState = new SavedState();
        savedState.f5017l = this.f5001z;
        savedState.f5018m = this.f4984G;
        savedState.f5019n = this.f4985H;
        LazySpanLookup lazySpanLookup = this.f4982E;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.f5004a) == null) {
            savedState.f5014i = 0;
        } else {
            savedState.f5015j = iArr;
            savedState.f5014i = iArr.length;
            savedState.f5016k = lazySpanLookup.f5005b;
        }
        if (m6193J() > 0) {
            savedState.f5010c = this.f4984G ? m6417k2() : m6416j2();
            savedState.f5011f = m6415f2();
            int i6 = this.f4994s;
            savedState.f5012g = i6;
            savedState.f5013h = new int[i6];
            for (int i7 = 0; i7 < this.f4994s; i7++) {
                if (this.f4984G) {
                    m6464p = this.f4995t[i7].m6460l(Integer.MIN_VALUE);
                    if (m6464p != Integer.MIN_VALUE) {
                        mo6606m = this.f4996u.mo6602i();
                        m6464p -= mo6606m;
                        savedState.f5013h[i7] = m6464p;
                    } else {
                        savedState.f5013h[i7] = m6464p;
                    }
                } else {
                    m6464p = this.f4995t[i7].m6464p(Integer.MIN_VALUE);
                    if (m6464p != Integer.MIN_VALUE) {
                        mo6606m = this.f4996u.mo6606m();
                        m6464p -= mo6606m;
                        savedState.f5013h[i7] = m6464p;
                    } else {
                        savedState.f5013h[i7] = m6464p;
                    }
                }
            }
        } else {
            savedState.f5010c = -1;
            savedState.f5011f = -1;
            savedState.f5012g = 0;
        }
        return savedState;
    }

    /* renamed from: d2 */
    View m6413d2(boolean z5) {
        int mo6606m = this.f4996u.mo6606m();
        int mo6602i = this.f4996u.mo6602i();
        View view = null;
        for (int m6193J = m6193J() - 1; m6193J >= 0; m6193J--) {
            View m6192I = m6192I(m6193J);
            int mo6600g = this.f4996u.mo6600g(m6192I);
            int mo6597d = this.f4996u.mo6597d(m6192I);
            if (mo6597d > mo6606m && mo6600g < mo6602i) {
                if (mo6597d <= mo6602i || !z5) {
                    return m6192I;
                }
                if (view == null) {
                    view = m6192I;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: e1 */
    public void mo6227e1(int i6) {
        if (i6 == 0) {
            m6412S1();
        }
    }

    /* renamed from: e2 */
    View m6414e2(boolean z5) {
        int mo6606m = this.f4996u.mo6606m();
        int mo6602i = this.f4996u.mo6602i();
        int m6193J = m6193J();
        View view = null;
        for (int i6 = 0; i6 < m6193J; i6++) {
            View m6192I = m6192I(i6);
            int mo6600g = this.f4996u.mo6600g(m6192I);
            if (this.f4996u.mo6597d(m6192I) > mo6606m && mo6600g < mo6602i) {
                if (mo6600g >= mo6606m || !z5) {
                    return m6192I;
                }
                if (view == null) {
                    view = m6192I;
                }
            }
        }
        return view;
    }

    /* renamed from: f2 */
    int m6415f2() {
        View m6413d2 = this.f4978A ? m6413d2(true) : m6414e2(true);
        if (m6413d2 == null) {
            return -1;
        }
        return m6233h0(m6413d2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: g */
    public void mo5852g(String str) {
        if (this.f4986I == null) {
            super.mo5852g(str);
        }
    }

    /* renamed from: j2 */
    int m6416j2() {
        if (m6193J() == 0) {
            return 0;
        }
        return m6233h0(m6192I(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: k */
    public boolean mo5853k() {
        return this.f4998w == 0;
    }

    /* renamed from: k2 */
    int m6417k2() {
        int m6193J = m6193J();
        if (m6193J == 0) {
            return 0;
        }
        return m6233h0(m6192I(m6193J - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: l */
    public boolean mo5855l() {
        return this.f4998w == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: m */
    public boolean mo5789m(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: o */
    public void mo5859o(int i6, int i7, RecyclerView.C1109y c1109y, RecyclerView.AbstractC1099o.c cVar) {
        int m6460l;
        int i8;
        if (this.f4998w != 0) {
            i6 = i7;
        }
        if (m6193J() == 0 || i6 == 0) {
            return;
        }
        m6421y2(i6, c1109y);
        int[] iArr = this.f4992O;
        if (iArr == null || iArr.length < this.f4994s) {
            this.f4992O = new int[this.f4994s];
        }
        int i9 = 0;
        for (int i10 = 0; i10 < this.f4994s; i10++) {
            C1121f c1121f = this.f5000y;
            if (c1121f.f5156d == -1) {
                m6460l = c1121f.f5158f;
                i8 = this.f4995t[i10].m6464p(m6460l);
            } else {
                m6460l = this.f4995t[i10].m6460l(c1121f.f5159g);
                i8 = this.f5000y.f5159g;
            }
            int i11 = m6460l - i8;
            if (i11 >= 0) {
                this.f4992O[i9] = i11;
                i9++;
            }
        }
        Arrays.sort(this.f4992O, 0, i9);
        for (int i12 = 0; i12 < i9 && this.f5000y.m6575a(c1109y); i12++) {
            cVar.mo6272a(this.f5000y.f5155c, this.f4992O[i12]);
            C1121f c1121f2 = this.f5000y;
            c1121f2.f5155c += c1121f2.f5156d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: q */
    public int mo5861q(RecyclerView.C1109y c1109y) {
        return m6380U1(c1109y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: r */
    public int mo5792r(RecyclerView.C1109y c1109y) {
        return m6381V1(c1109y);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
    
        if (r10 == r11) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0088, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0086, code lost:
    
        if (r10 == r11) goto L37;
     */
    /* renamed from: r2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    android.view.View m6418r2() {
        /*
            r12 = this;
            int r0 = r12.m6193J()
            r1 = 1
            int r0 = r0 - r1
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f4994s
            r2.<init>(r3)
            int r3 = r12.f4994s
            r4 = 0
            r2.set(r4, r3, r1)
            int r3 = r12.f4998w
            r5 = -1
            if (r3 != r1) goto L20
            boolean r3 = r12.m6420t2()
            if (r3 == 0) goto L20
            r3 = 1
            goto L21
        L20:
            r3 = -1
        L21:
            boolean r6 = r12.f4978A
            if (r6 == 0) goto L27
            r6 = -1
            goto L2b
        L27:
            int r0 = r0 + 1
            r6 = r0
            r0 = 0
        L2b:
            if (r0 >= r6) goto L2e
            r5 = 1
        L2e:
            if (r0 == r6) goto Lab
            android.view.View r7 = r12.m6192I(r0)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r8.f5002e
            int r9 = r9.f5032e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L54
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r8.f5002e
            boolean r9 = r12.m6379T1(r9)
            if (r9 == 0) goto L4d
            return r7
        L4d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r8.f5002e
            int r9 = r9.f5032e
            r2.clear(r9)
        L54:
            boolean r9 = r8.f5003f
            if (r9 == 0) goto L59
            goto La9
        L59:
            int r9 = r0 + r5
            if (r9 == r6) goto La9
            android.view.View r9 = r12.m6192I(r9)
            boolean r10 = r12.f4978A
            if (r10 == 0) goto L77
            androidx.recyclerview.widget.i r10 = r12.f4996u
            int r10 = r10.mo6597d(r7)
            androidx.recyclerview.widget.i r11 = r12.f4996u
            int r11 = r11.mo6597d(r9)
            if (r10 >= r11) goto L74
            return r7
        L74:
            if (r10 != r11) goto L8a
            goto L88
        L77:
            androidx.recyclerview.widget.i r10 = r12.f4996u
            int r10 = r10.mo6600g(r7)
            androidx.recyclerview.widget.i r11 = r12.f4996u
            int r11 = r11.mo6600g(r9)
            if (r10 <= r11) goto L86
            return r7
        L86:
            if (r10 != r11) goto L8a
        L88:
            r10 = 1
            goto L8b
        L8a:
            r10 = 0
        L8b:
            if (r10 == 0) goto La9
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r8 = r8.f5002e
            int r8 = r8.f5032e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r9.f5002e
            int r9 = r9.f5032e
            int r8 = r8 - r9
            if (r8 >= 0) goto La0
            r8 = 1
            goto La1
        La0:
            r8 = 0
        La1:
            if (r3 >= 0) goto La5
            r9 = 1
            goto La6
        La5:
            r9 = 0
        La6:
            if (r8 == r9) goto La9
            return r7
        La9:
            int r0 = r0 + r5
            goto L2e
        Lab:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m6418r2():android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: s */
    public int mo5793s(RecyclerView.C1109y c1109y) {
        return m6382W1(c1109y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: s0 */
    public boolean mo5862s0() {
        return this.f4983F != 0;
    }

    /* renamed from: s2 */
    public void m6419s2() {
        this.f4982E.m6427b();
        m6256t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: t */
    public int mo5863t(RecyclerView.C1109y c1109y) {
        return m6380U1(c1109y);
    }

    /* renamed from: t2 */
    boolean m6420t2() {
        return m6214Z() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: u */
    public int mo5794u(RecyclerView.C1109y c1109y) {
        return m6381V1(c1109y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: v */
    public int mo5795v(RecyclerView.C1109y c1109y) {
        return m6382W1(c1109y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: w1 */
    public int mo5796w1(int i6, RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        return m6403F2(i6, c1105u, c1109y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: x1 */
    public void mo5865x1(int i6) {
        SavedState savedState = this.f4986I;
        if (savedState != null && savedState.f5010c != i6) {
            savedState.m6441f();
        }
        this.f4980C = i6;
        this.f4981D = Integer.MIN_VALUE;
        m6256t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: y1 */
    public int mo5797y1(int i6, RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        return m6403F2(i6, c1105u, c1109y);
    }

    /* renamed from: y2 */
    void m6421y2(int i6, RecyclerView.C1109y c1109y) {
        int m6416j2;
        int i7;
        if (i6 > 0) {
            m6416j2 = m6417k2();
            i7 = 1;
        } else {
            m6416j2 = m6416j2();
            i7 = -1;
        }
        this.f5000y.f5153a = true;
        m6374O2(m6416j2, c1109y);
        m6369G2(i7);
        C1121f c1121f = this.f5000y;
        c1121f.f5155c = m6416j2 + c1121f.f5156d;
        c1121f.f5154b = Math.abs(i6);
    }
}
