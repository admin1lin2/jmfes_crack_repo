package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.C0167f;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.view.menu.C0170i;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class MenuPopupWindow extends ListPopupWindow implements InterfaceC0359y1 {

    /* renamed from: O */
    private static Method f1138O;

    /* renamed from: N */
    private InterfaceC0359y1 f1139N;

    public static class MenuDropDownListView extends C0335s1 {

        /* renamed from: s */
        final int f1140s;

        /* renamed from: t */
        final int f1141t;

        /* renamed from: u */
        private InterfaceC0359y1 f1142u;

        /* renamed from: v */
        private MenuItem f1143v;

        /* renamed from: androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView$a */
        static class C0225a {
            /* renamed from: a */
            static int m995a(Configuration configuration) {
                return configuration.getLayoutDirection();
            }
        }

        public MenuDropDownListView(Context context, boolean z5) {
            super(context, z5);
            if (1 == C0225a.m995a(context.getResources().getConfiguration())) {
                this.f1140s = 21;
                this.f1141t = 22;
            } else {
                this.f1140s = 22;
                this.f1141t = 21;
            }
        }

        @Override // androidx.appcompat.widget.C0335s1
        /* renamed from: d */
        public /* bridge */ /* synthetic */ int mo993d(int i6, int i7, int i8, int i9, int i10) {
            return super.mo993d(i6, i7, i8, i9, i10);
        }

        @Override // androidx.appcompat.widget.C0335s1
        /* renamed from: e */
        public /* bridge */ /* synthetic */ boolean mo994e(MotionEvent motionEvent, int i6) {
            return super.mo994e(motionEvent, i6);
        }

        @Override // androidx.appcompat.widget.C0335s1, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.C0335s1, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.C0335s1, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.C0335s1, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.C0335s1, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            C0167f c0167f;
            int i6;
            int pointToPosition;
            int i7;
            if (this.f1142u != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i6 = headerViewListAdapter.getHeadersCount();
                    c0167f = (C0167f) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c0167f = (C0167f) adapter;
                    i6 = 0;
                }
                C0170i item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i7 = pointToPosition - i6) < 0 || i7 >= c0167f.getCount()) ? null : c0167f.getItem(i7);
                MenuItem menuItem = this.f1143v;
                if (menuItem != item) {
                    C0168g m685b = c0167f.m685b();
                    if (menuItem != null) {
                        this.f1142u.mo676f(m685b, menuItem);
                    }
                    this.f1143v = item;
                    if (item != null) {
                        this.f1142u.mo675e(m685b, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i6, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i6 == this.f1140s) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i6 != this.f1141t) {
                return super.onKeyDown(i6, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C0167f) adapter).m685b().m729e(false);
            return true;
        }

        @Override // androidx.appcompat.widget.C0335s1, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(InterfaceC0359y1 interfaceC0359y1) {
            this.f1142u = interfaceC0359y1;
        }

        @Override // androidx.appcompat.widget.C0335s1, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    /* renamed from: androidx.appcompat.widget.MenuPopupWindow$a */
    static class C0226a {
        /* renamed from: a */
        static void m996a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        /* renamed from: b */
        static void m997b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    /* renamed from: androidx.appcompat.widget.MenuPopupWindow$b */
    static class C0227b {
        /* renamed from: a */
        static void m998a(PopupWindow popupWindow, boolean z5) {
            popupWindow.setTouchModal(z5);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f1138O = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public MenuPopupWindow(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
    }

    /* renamed from: S */
    public void m989S(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            C0226a.m996a(this.f1108J, (Transition) obj);
        }
    }

    /* renamed from: T */
    public void m990T(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            C0226a.m997b(this.f1108J, (Transition) obj);
        }
    }

    /* renamed from: U */
    public void m991U(InterfaceC0359y1 interfaceC0359y1) {
        this.f1139N = interfaceC0359y1;
    }

    /* renamed from: V */
    public void m992V(boolean z5) {
        if (Build.VERSION.SDK_INT > 28) {
            C0227b.m998a(this.f1108J, z5);
            return;
        }
        Method method = f1138O;
        if (method != null) {
            try {
                method.invoke(this.f1108J, Boolean.valueOf(z5));
            } catch (Exception unused) {
                Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0359y1
    /* renamed from: e */
    public void mo675e(C0168g c0168g, MenuItem menuItem) {
        InterfaceC0359y1 interfaceC0359y1 = this.f1139N;
        if (interfaceC0359y1 != null) {
            interfaceC0359y1.mo675e(c0168g, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0359y1
    /* renamed from: f */
    public void mo676f(C0168g c0168g, MenuItem menuItem) {
        InterfaceC0359y1 interfaceC0359y1 = this.f1139N;
        if (interfaceC0359y1 != null) {
            interfaceC0359y1.mo676f(c0168g, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    /* renamed from: s */
    C0335s1 mo979s(Context context, boolean z5) {
        MenuDropDownListView menuDropDownListView = new MenuDropDownListView(context, z5);
        menuDropDownListView.setHoverListener(this);
        return menuDropDownListView;
    }
}
