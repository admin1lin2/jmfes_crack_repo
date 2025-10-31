package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.C0586e;
import androidx.core.view.C0664b1;
import androidx.core.view.ViewTreeObserverOnPreDrawListenerC0773v0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@SuppressLint({"UnknownNullness"})
/* renamed from: androidx.fragment.app.b0 */
/* loaded from: classes.dex */
public abstract class AbstractC0909b0 {

    /* renamed from: androidx.fragment.app.b0$a */
    class a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ int f4047c;

        /* renamed from: f */
        final /* synthetic */ ArrayList f4048f;

        /* renamed from: g */
        final /* synthetic */ ArrayList f4049g;

        /* renamed from: h */
        final /* synthetic */ ArrayList f4050h;

        /* renamed from: i */
        final /* synthetic */ ArrayList f4051i;

        a(int i6, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f4047c = i6;
            this.f4048f = arrayList;
            this.f4049g = arrayList2;
            this.f4050h = arrayList3;
            this.f4051i = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i6 = 0; i6 < this.f4047c; i6++) {
                C0664b1.m3580P0((View) this.f4048f.get(i6), (String) this.f4049g.get(i6));
                C0664b1.m3580P0((View) this.f4050h.get(i6), (String) this.f4051i.get(i6));
            }
        }
    }

    /* renamed from: d */
    protected static void m4941d(List<View> list, View view) {
        int size = list.size();
        if (m4942g(list, view, size)) {
            return;
        }
        if (C0664b1.m3575N(view) != null) {
            list.add(view);
        }
        for (int i6 = size; i6 < list.size(); i6++) {
            View view2 = list.get(i6);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = viewGroup.getChildAt(i7);
                    if (!m4942g(list, childAt, size) && C0664b1.m3575N(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    /* renamed from: g */
    private static boolean m4942g(List<View> list, View view, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            if (list.get(i7) == view) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    protected static boolean m4943i(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: a */
    public abstract void mo4905a(Object obj, View view);

    /* renamed from: b */
    public abstract void mo4906b(Object obj, ArrayList<View> arrayList);

    /* renamed from: c */
    public abstract void mo4907c(ViewGroup viewGroup, Object obj);

    /* renamed from: e */
    public abstract boolean mo4908e(Object obj);

    /* renamed from: f */
    public abstract Object mo4909f(Object obj);

    /* renamed from: h */
    protected void m4944h(View view, Rect rect) {
        if (C0664b1.m3594X(view)) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            view.getRootView().getLocationOnScreen(new int[2]);
            rectF.offset(r1[0], r1[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* renamed from: j */
    public abstract Object mo4910j(Object obj, Object obj2, Object obj3);

    /* renamed from: k */
    public abstract Object mo4911k(Object obj, Object obj2, Object obj3);

    /* renamed from: l */
    ArrayList<String> m4945l(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = arrayList.get(i6);
            arrayList2.add(C0664b1.m3575N(view));
            C0664b1.m3580P0(view, null);
        }
        return arrayList2;
    }

    /* renamed from: m */
    public abstract void mo4912m(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: n */
    public abstract void mo4913n(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* renamed from: o */
    public abstract void mo4914o(Object obj, Rect rect);

    /* renamed from: p */
    public abstract void mo4915p(Object obj, View view);

    /* renamed from: q */
    public void mo4916q(Fragment fragment, Object obj, C0586e c0586e, Runnable runnable) {
        runnable.run();
    }

    /* renamed from: r */
    void m4946r(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i6 = 0; i6 < size; i6++) {
            View view2 = arrayList.get(i6);
            String m3575N = C0664b1.m3575N(view2);
            arrayList4.add(m3575N);
            if (m3575N != null) {
                C0664b1.m3580P0(view2, null);
                String str = map.get(m3575N);
                int i7 = 0;
                while (true) {
                    if (i7 >= size) {
                        break;
                    }
                    if (str.equals(arrayList3.get(i7))) {
                        C0664b1.m3580P0(arrayList2.get(i7), m3575N);
                        break;
                    }
                    i7++;
                }
            }
        }
        ViewTreeObserverOnPreDrawListenerC0773v0.m4076a(view, new a(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    /* renamed from: s */
    public abstract void mo4917s(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: t */
    public abstract void mo4918t(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: u */
    public abstract Object mo4919u(Object obj);
}
