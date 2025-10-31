package p024d1;

import android.graphics.Typeface;
import android.view.View;
import com.contrarywind.view.WheelView;
import java.util.List;
import p009b1.InterfaceC1338c;
import p025d2.InterfaceC2357b;
import p156x0.C3465b;
import p162y0.C3484a;

/* renamed from: d1.d */
/* loaded from: classes.dex */
public class C2354d<T> {

    /* renamed from: a */
    private View f11368a;

    /* renamed from: b */
    private WheelView f11369b;

    /* renamed from: c */
    private WheelView f11370c;

    /* renamed from: d */
    private WheelView f11371d;

    /* renamed from: e */
    private List<T> f11372e;

    /* renamed from: f */
    private List<List<T>> f11373f;

    /* renamed from: g */
    private List<List<List<T>>> f11374g;

    /* renamed from: h */
    private boolean f11375h = true;

    /* renamed from: i */
    private boolean f11376i;

    /* renamed from: j */
    private InterfaceC2357b f11377j;

    /* renamed from: k */
    private InterfaceC2357b f11378k;

    /* renamed from: d1.d$a */
    class a implements InterfaceC2357b {
        a() {
        }

        @Override // p025d2.InterfaceC2357b
        /* renamed from: a */
        public void mo12698a(int i6) {
            int i7;
            if (C2354d.this.f11373f != null) {
                if (C2354d.this.f11376i) {
                    i7 = 0;
                } else {
                    i7 = C2354d.this.f11370c.getCurrentItem();
                    if (i7 >= ((List) C2354d.this.f11373f.get(i6)).size() - 1) {
                        i7 = ((List) C2354d.this.f11373f.get(i6)).size() - 1;
                    }
                }
                C2354d.this.f11370c.setAdapter(new C3484a((List) C2354d.this.f11373f.get(i6)));
                C2354d.this.f11370c.setCurrentItem(i7);
                if (C2354d.this.f11374g != null) {
                    C2354d.this.f11378k.mo12698a(i7);
                    return;
                }
            }
            C2354d.m12674b(C2354d.this);
        }
    }

    /* renamed from: d1.d$b */
    class b implements InterfaceC2357b {
        b() {
        }

        @Override // p025d2.InterfaceC2357b
        /* renamed from: a */
        public void mo12698a(int i6) {
            if (C2354d.this.f11374g != null) {
                int currentItem = C2354d.this.f11369b.getCurrentItem();
                if (currentItem >= C2354d.this.f11374g.size() - 1) {
                    currentItem = C2354d.this.f11374g.size() - 1;
                }
                if (i6 >= ((List) C2354d.this.f11373f.get(currentItem)).size() - 1) {
                    i6 = ((List) C2354d.this.f11373f.get(currentItem)).size() - 1;
                }
                int size = !C2354d.this.f11376i ? C2354d.this.f11371d.getCurrentItem() >= ((List) ((List) C2354d.this.f11374g.get(currentItem)).get(i6)).size() + (-1) ? ((List) ((List) C2354d.this.f11374g.get(currentItem)).get(i6)).size() - 1 : C2354d.this.f11371d.getCurrentItem() : 0;
                C2354d.this.f11371d.setAdapter(new C3484a((List) ((List) C2354d.this.f11374g.get(C2354d.this.f11369b.getCurrentItem())).get(i6)));
                C2354d.this.f11371d.setCurrentItem(size);
            }
            C2354d.m12674b(C2354d.this);
        }
    }

    public C2354d(View view, boolean z5) {
        this.f11376i = z5;
        this.f11368a = view;
        this.f11369b = (WheelView) view.findViewById(C3465b.options1);
        this.f11370c = (WheelView) view.findViewById(C3465b.options2);
        this.f11371d = (WheelView) view.findViewById(C3465b.options3);
    }

    /* renamed from: b */
    static /* synthetic */ InterfaceC1338c m12674b(C2354d c2354d) {
        c2354d.getClass();
        return null;
    }

    /* renamed from: k */
    private void m12681k(int i6, int i7, int i8) {
        if (this.f11372e != null) {
            this.f11369b.setCurrentItem(i6);
        }
        List<List<T>> list = this.f11373f;
        if (list != null) {
            this.f11370c.setAdapter(new C3484a(list.get(i6)));
            this.f11370c.setCurrentItem(i7);
        }
        List<List<List<T>>> list2 = this.f11374g;
        if (list2 != null) {
            this.f11371d.setAdapter(new C3484a(list2.get(i6).get(i7)));
            this.f11371d.setCurrentItem(i8);
        }
    }

    /* renamed from: i */
    public int[] m12682i() {
        int[] iArr = new int[3];
        iArr[0] = this.f11369b.getCurrentItem();
        List<List<T>> list = this.f11373f;
        if (list == null || list.size() <= 0) {
            iArr[1] = this.f11370c.getCurrentItem();
        } else {
            iArr[1] = this.f11370c.getCurrentItem() > this.f11373f.get(iArr[0]).size() - 1 ? 0 : this.f11370c.getCurrentItem();
        }
        List<List<List<T>>> list2 = this.f11374g;
        if (list2 == null || list2.size() <= 0) {
            iArr[2] = this.f11371d.getCurrentItem();
        } else {
            iArr[2] = this.f11371d.getCurrentItem() <= this.f11374g.get(iArr[0]).get(iArr[1]).size() - 1 ? this.f11371d.getCurrentItem() : 0;
        }
        return iArr;
    }

    /* renamed from: j */
    public void m12683j(boolean z5) {
        this.f11369b.m8204i(z5);
        this.f11370c.m8204i(z5);
        this.f11371d.m8204i(z5);
    }

    /* renamed from: l */
    public void m12684l(boolean z5) {
        this.f11369b.setAlphaGradient(z5);
        this.f11370c.setAlphaGradient(z5);
        this.f11371d.setAlphaGradient(z5);
    }

    /* renamed from: m */
    public void m12685m(int i6, int i7, int i8) {
        if (this.f11375h) {
            m12681k(i6, i7, i8);
            return;
        }
        this.f11369b.setCurrentItem(i6);
        this.f11370c.setCurrentItem(i7);
        this.f11371d.setCurrentItem(i8);
    }

    /* renamed from: n */
    public void m12686n(boolean z5, boolean z6, boolean z7) {
        this.f11369b.setCyclic(z5);
        this.f11370c.setCyclic(z6);
        this.f11371d.setCyclic(z7);
    }

    /* renamed from: o */
    public void m12687o(int i6) {
        this.f11369b.setDividerColor(i6);
        this.f11370c.setDividerColor(i6);
        this.f11371d.setDividerColor(i6);
    }

    /* renamed from: p */
    public void m12688p(WheelView.DividerType dividerType) {
        this.f11369b.setDividerType(dividerType);
        this.f11370c.setDividerType(dividerType);
        this.f11371d.setDividerType(dividerType);
    }

    /* renamed from: q */
    public void m12689q(int i6) {
        this.f11369b.setItemsVisibleCount(i6);
        this.f11370c.setItemsVisibleCount(i6);
        this.f11371d.setItemsVisibleCount(i6);
    }

    /* renamed from: r */
    public void m12690r(String str, String str2, String str3) {
        if (str != null) {
            this.f11369b.setLabel(str);
        }
        if (str2 != null) {
            this.f11370c.setLabel(str2);
        }
        if (str3 != null) {
            this.f11371d.setLabel(str3);
        }
    }

    /* renamed from: s */
    public void m12691s(float f6) {
        this.f11369b.setLineSpacingMultiplier(f6);
        this.f11370c.setLineSpacingMultiplier(f6);
        this.f11371d.setLineSpacingMultiplier(f6);
    }

    /* renamed from: t */
    public void m12692t(List<T> list, List<List<T>> list2, List<List<List<T>>> list3) {
        this.f11372e = list;
        this.f11373f = list2;
        this.f11374g = list3;
        this.f11369b.setAdapter(new C3484a(list));
        this.f11369b.setCurrentItem(0);
        List<List<T>> list4 = this.f11373f;
        if (list4 != null) {
            this.f11370c.setAdapter(new C3484a(list4.get(0)));
        }
        WheelView wheelView = this.f11370c;
        wheelView.setCurrentItem(wheelView.getCurrentItem());
        List<List<List<T>>> list5 = this.f11374g;
        if (list5 != null) {
            this.f11371d.setAdapter(new C3484a(list5.get(0).get(0)));
        }
        WheelView wheelView2 = this.f11371d;
        wheelView2.setCurrentItem(wheelView2.getCurrentItem());
        this.f11369b.setIsOptions(true);
        this.f11370c.setIsOptions(true);
        this.f11371d.setIsOptions(true);
        if (this.f11373f == null) {
            this.f11370c.setVisibility(8);
        } else {
            this.f11370c.setVisibility(0);
        }
        if (this.f11374g == null) {
            this.f11371d.setVisibility(8);
        } else {
            this.f11371d.setVisibility(0);
        }
        this.f11377j = new a();
        this.f11378k = new b();
        if (list != null && this.f11375h) {
            this.f11369b.setOnItemSelectedListener(this.f11377j);
        }
        if (list2 == null || !this.f11375h) {
            return;
        }
        this.f11370c.setOnItemSelectedListener(this.f11378k);
    }

    /* renamed from: u */
    public void m12693u(int i6) {
        this.f11369b.setTextColorCenter(i6);
        this.f11370c.setTextColorCenter(i6);
        this.f11371d.setTextColorCenter(i6);
    }

    /* renamed from: v */
    public void m12694v(int i6) {
        this.f11369b.setTextColorOut(i6);
        this.f11370c.setTextColorOut(i6);
        this.f11371d.setTextColorOut(i6);
    }

    /* renamed from: w */
    public void m12695w(int i6) {
        float f6 = i6;
        this.f11369b.setTextSize(f6);
        this.f11370c.setTextSize(f6);
        this.f11371d.setTextSize(f6);
    }

    /* renamed from: x */
    public void m12696x(int i6, int i7, int i8) {
        this.f11369b.setTextXOffset(i6);
        this.f11370c.setTextXOffset(i7);
        this.f11371d.setTextXOffset(i8);
    }

    /* renamed from: y */
    public void m12697y(Typeface typeface) {
        this.f11369b.setTypeface(typeface);
        this.f11370c.setTypeface(typeface);
        this.f11371d.setTypeface(typeface);
    }
}
