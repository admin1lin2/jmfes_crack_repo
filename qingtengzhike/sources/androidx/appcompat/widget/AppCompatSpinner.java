package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.app.DialogInterfaceC0131b;
import androidx.appcompat.view.menu.InterfaceC0177p;
import androidx.core.view.C0664b1;
import p014c.C1358a;
import p022d.C2348a;

/* loaded from: classes.dex */
public class AppCompatSpinner extends Spinner {

    /* renamed from: m */
    @SuppressLint({"ResourceType"})
    private static final int[] f1030m = {R.attr.spinnerMode};

    /* renamed from: c */
    private final C0273d f1031c;

    /* renamed from: f */
    private final Context f1032f;

    /* renamed from: g */
    private AbstractViewOnTouchListenerC0343u1 f1033g;

    /* renamed from: h */
    private SpinnerAdapter f1034h;

    /* renamed from: i */
    private final boolean f1035i;

    /* renamed from: j */
    private InterfaceC0214i f1036j;

    /* renamed from: k */
    int f1037k;

    /* renamed from: l */
    final Rect f1038l;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0205a();

        /* renamed from: c */
        boolean f1039c;

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$SavedState$a */
        class C0205a implements Parcelable.Creator<SavedState> {
            C0205a() {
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

        SavedState(Parcel parcel) {
            super(parcel);
            this.f1039c = parcel.readByte() != 0;
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeByte(this.f1039c ? (byte) 1 : (byte) 0);
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$a */
    class C0206a extends AbstractViewOnTouchListenerC0343u1 {

        /* renamed from: n */
        final /* synthetic */ C0213h f1040n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0206a(View view, C0213h c0213h) {
            super(view);
            this.f1040n = c0213h;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0343u1
        /* renamed from: b */
        public InterfaceC0177p mo616b() {
            return this.f1040n;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0343u1
        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: c */
        public boolean mo617c() {
            if (AppCompatSpinner.this.getInternalPopup().mo916c()) {
                return true;
            }
            AppCompatSpinner.this.m906b();
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$b */
    class ViewTreeObserverOnGlobalLayoutListenerC0207b implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserverOnGlobalLayoutListenerC0207b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!AppCompatSpinner.this.getInternalPopup().mo916c()) {
                AppCompatSpinner.this.m906b();
            }
            ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                C0208c.m909a(viewTreeObserver, this);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$c */
    private static final class C0208c {
        /* renamed from: a */
        static void m909a(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$d */
    private static final class C0209d {
        /* renamed from: a */
        static int m910a(View view) {
            return view.getTextAlignment();
        }

        /* renamed from: b */
        static int m911b(View view) {
            return view.getTextDirection();
        }

        /* renamed from: c */
        static void m912c(View view, int i6) {
            view.setTextAlignment(i6);
        }

        /* renamed from: d */
        static void m913d(View view, int i6) {
            view.setTextDirection(i6);
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$e */
    private static final class C0210e {
        /* renamed from: a */
        static void m914a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            Resources.Theme dropDownViewTheme;
            dropDownViewTheme = themedSpinnerAdapter.getDropDownViewTheme();
            if (dropDownViewTheme != theme) {
                themedSpinnerAdapter.setDropDownViewTheme(theme);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$f */
    class DialogInterfaceOnClickListenerC0211f implements InterfaceC0214i, DialogInterface.OnClickListener {

        /* renamed from: c */
        DialogInterfaceC0131b f1043c;

        /* renamed from: f */
        private ListAdapter f1044f;

        /* renamed from: g */
        private CharSequence f1045g;

        DialogInterfaceOnClickListenerC0211f() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: b */
        public void mo915b(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: c */
        public boolean mo916c() {
            DialogInterfaceC0131b dialogInterfaceC0131b = this.f1043c;
            if (dialogInterfaceC0131b != null) {
                return dialogInterfaceC0131b.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: d */
        public int mo917d() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        public void dismiss() {
            DialogInterfaceC0131b dialogInterfaceC0131b = this.f1043c;
            if (dialogInterfaceC0131b != null) {
                dialogInterfaceC0131b.dismiss();
                this.f1043c = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: g */
        public Drawable mo918g() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: i */
        public void mo919i(CharSequence charSequence) {
            this.f1045g = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: j */
        public void mo920j(int i6) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: k */
        public void mo921k(int i6) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: l */
        public void mo922l(int i6) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: m */
        public void mo923m(int i6, int i7) {
            if (this.f1044f == null) {
                return;
            }
            DialogInterfaceC0131b.a aVar = new DialogInterfaceC0131b.a(AppCompatSpinner.this.getPopupContext());
            CharSequence charSequence = this.f1045g;
            if (charSequence != null) {
                aVar.m459m(charSequence);
            }
            DialogInterfaceC0131b m447a = aVar.m458l(this.f1044f, AppCompatSpinner.this.getSelectedItemPosition(), this).m447a();
            this.f1043c = m447a;
            ListView m446n = m447a.m446n();
            C0209d.m913d(m446n, i6);
            C0209d.m912c(m446n, i7);
            this.f1043c.show();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: n */
        public int mo924n() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: o */
        public CharSequence mo925o() {
            return this.f1045g;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            AppCompatSpinner.this.setSelection(i6);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i6, this.f1044f.getItemId(i6));
            }
            dismiss();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: p */
        public void mo926p(ListAdapter listAdapter) {
            this.f1044f = listAdapter;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$g */
    private static class C0212g implements ListAdapter, SpinnerAdapter {

        /* renamed from: c */
        private SpinnerAdapter f1047c;

        /* renamed from: f */
        private ListAdapter f1048f;

        public C0212g(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f1047c = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f1048f = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (Build.VERSION.SDK_INT >= 23 && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                    C0210e.m914a((ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof InterfaceC0296i2) {
                    InterfaceC0296i2 interfaceC0296i2 = (InterfaceC0296i2) spinnerAdapter;
                    if (interfaceC0296i2.getDropDownViewTheme() == null) {
                        interfaceC0296i2.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f1048f;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f1047c;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i6, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f1047c;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i6, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i6) {
            SpinnerAdapter spinnerAdapter = this.f1047c;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i6);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i6) {
            SpinnerAdapter spinnerAdapter = this.f1047c;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i6);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i6) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i6, View view, ViewGroup viewGroup) {
            return getDropDownView(i6, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f1047c;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i6) {
            ListAdapter listAdapter = this.f1048f;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i6);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1047c;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1047c;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$h */
    class C0213h extends ListPopupWindow implements InterfaceC0214i {

        /* renamed from: N */
        private CharSequence f1049N;

        /* renamed from: O */
        ListAdapter f1050O;

        /* renamed from: P */
        private final Rect f1051P;

        /* renamed from: Q */
        private int f1052Q;

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$h$a */
        class a implements AdapterView.OnItemClickListener {

            /* renamed from: c */
            final /* synthetic */ AppCompatSpinner f1054c;

            a(AppCompatSpinner appCompatSpinner) {
                this.f1054c = appCompatSpinner;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
                AppCompatSpinner.this.setSelection(i6);
                if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                    C0213h c0213h = C0213h.this;
                    AppCompatSpinner.this.performItemClick(view, i6, c0213h.f1050O.getItemId(i6));
                }
                C0213h.this.dismiss();
            }
        }

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$h$b */
        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                C0213h c0213h = C0213h.this;
                if (!c0213h.m930V(AppCompatSpinner.this)) {
                    C0213h.this.dismiss();
                } else {
                    C0213h.this.m928T();
                    C0213h.super.mo660a();
                }
            }
        }

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$h$c */
        class c implements PopupWindow.OnDismissListener {

            /* renamed from: c */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f1057c;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f1057c = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f1057c);
                }
            }
        }

        public C0213h(Context context, AttributeSet attributeSet, int i6) {
            super(context, attributeSet, i6);
            this.f1051P = new Rect();
            m958D(AppCompatSpinner.this);
            m964J(true);
            m969P(0);
            m966L(new a(AppCompatSpinner.this));
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x009a  */
        /* renamed from: T */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void m928T() {
            /*
                r8 = this;
                android.graphics.drawable.Drawable r0 = r8.m974g()
                if (r0 == 0) goto L24
                androidx.appcompat.widget.AppCompatSpinner r1 = androidx.appcompat.widget.AppCompatSpinner.this
                android.graphics.Rect r1 = r1.f1038l
                r0.getPadding(r1)
                androidx.appcompat.widget.AppCompatSpinner r0 = androidx.appcompat.widget.AppCompatSpinner.this
                boolean r0 = androidx.appcompat.widget.C0352w2.m1512b(r0)
                if (r0 == 0) goto L1c
                androidx.appcompat.widget.AppCompatSpinner r0 = androidx.appcompat.widget.AppCompatSpinner.this
                android.graphics.Rect r0 = r0.f1038l
                int r0 = r0.right
                goto L2e
            L1c:
                androidx.appcompat.widget.AppCompatSpinner r0 = androidx.appcompat.widget.AppCompatSpinner.this
                android.graphics.Rect r0 = r0.f1038l
                int r0 = r0.left
                int r0 = -r0
                goto L2e
            L24:
                androidx.appcompat.widget.AppCompatSpinner r0 = androidx.appcompat.widget.AppCompatSpinner.this
                android.graphics.Rect r0 = r0.f1038l
                r1 = 0
                r0.right = r1
                r0.left = r1
                r0 = 0
            L2e:
                androidx.appcompat.widget.AppCompatSpinner r1 = androidx.appcompat.widget.AppCompatSpinner.this
                int r1 = r1.getPaddingLeft()
                androidx.appcompat.widget.AppCompatSpinner r2 = androidx.appcompat.widget.AppCompatSpinner.this
                int r2 = r2.getPaddingRight()
                androidx.appcompat.widget.AppCompatSpinner r3 = androidx.appcompat.widget.AppCompatSpinner.this
                int r3 = r3.getWidth()
                androidx.appcompat.widget.AppCompatSpinner r4 = androidx.appcompat.widget.AppCompatSpinner.this
                int r5 = r4.f1037k
                r6 = -2
                if (r5 != r6) goto L78
                android.widget.ListAdapter r5 = r8.f1050O
                android.widget.SpinnerAdapter r5 = (android.widget.SpinnerAdapter) r5
                android.graphics.drawable.Drawable r6 = r8.m974g()
                int r4 = r4.m905a(r5, r6)
                androidx.appcompat.widget.AppCompatSpinner r5 = androidx.appcompat.widget.AppCompatSpinner.this
                android.content.Context r5 = r5.getContext()
                android.content.res.Resources r5 = r5.getResources()
                android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
                int r5 = r5.widthPixels
                androidx.appcompat.widget.AppCompatSpinner r6 = androidx.appcompat.widget.AppCompatSpinner.this
                android.graphics.Rect r6 = r6.f1038l
                int r7 = r6.left
                int r5 = r5 - r7
                int r6 = r6.right
                int r5 = r5 - r6
                if (r4 <= r5) goto L70
                r4 = r5
            L70:
                int r5 = r3 - r1
                int r5 = r5 - r2
                int r4 = java.lang.Math.max(r4, r5)
                goto L7e
            L78:
                r4 = -1
                if (r5 != r4) goto L82
                int r4 = r3 - r1
                int r4 = r4 - r2
            L7e:
                r8.m960F(r4)
                goto L85
            L82:
                r8.m960F(r5)
            L85:
                androidx.appcompat.widget.AppCompatSpinner r4 = androidx.appcompat.widget.AppCompatSpinner.this
                boolean r4 = androidx.appcompat.widget.C0352w2.m1512b(r4)
                if (r4 == 0) goto L9a
                int r3 = r3 - r2
                int r1 = r8.m985z()
                int r3 = r3 - r1
                int r1 = r8.m929U()
                int r3 = r3 - r1
                int r0 = r0 + r3
                goto La0
            L9a:
                int r2 = r8.m929U()
                int r1 = r1 + r2
                int r0 = r0 + r1
            La0:
                r8.m976l(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.C0213h.m928T():void");
        }

        /* renamed from: U */
        public int m929U() {
            return this.f1052Q;
        }

        /* renamed from: V */
        boolean m930V(View view) {
            return C0664b1.m3594X(view) && view.getGlobalVisibleRect(this.f1051P);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: i */
        public void mo919i(CharSequence charSequence) {
            this.f1049N = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: k */
        public void mo921k(int i6) {
            this.f1052Q = i6;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: m */
        public void mo923m(int i6, int i7) {
            ViewTreeObserver viewTreeObserver;
            boolean mo661c = mo661c();
            m928T();
            m963I(2);
            super.mo660a();
            ListView mo663h = mo663h();
            mo663h.setChoiceMode(1);
            C0209d.m913d(mo663h, i6);
            C0209d.m912c(mo663h, i7);
            m970Q(AppCompatSpinner.this.getSelectedItemPosition());
            if (mo661c || (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            m965K(new c(bVar));
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: o */
        public CharSequence mo925o() {
            return this.f1049N;
        }

        @Override // androidx.appcompat.widget.ListPopupWindow, androidx.appcompat.widget.AppCompatSpinner.InterfaceC0214i
        /* renamed from: p */
        public void mo926p(ListAdapter listAdapter) {
            super.mo926p(listAdapter);
            this.f1050O = listAdapter;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$i */
    interface InterfaceC0214i {
        /* renamed from: b */
        void mo915b(Drawable drawable);

        /* renamed from: c */
        boolean mo916c();

        /* renamed from: d */
        int mo917d();

        void dismiss();

        /* renamed from: g */
        Drawable mo918g();

        /* renamed from: i */
        void mo919i(CharSequence charSequence);

        /* renamed from: j */
        void mo920j(int i6);

        /* renamed from: k */
        void mo921k(int i6);

        /* renamed from: l */
        void mo922l(int i6);

        /* renamed from: m */
        void mo923m(int i6, int i7);

        /* renamed from: n */
        int mo924n();

        /* renamed from: o */
        CharSequence mo925o();

        /* renamed from: p */
        void mo926p(ListAdapter listAdapter);
    }

    public AppCompatSpinner(Context context) {
        this(context, null);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1358a.spinnerStyle);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, -1);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i6, int i7) {
        this(context, attributeSet, i6, i7, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005e, code lost:
    
        if (r11 == null) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, androidx.appcompat.widget.AppCompatSpinner] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppCompatSpinner(android.content.Context r7, android.util.AttributeSet r8, int r9, int r10, android.content.res.Resources.Theme r11) {
        /*
            r6 = this;
            r6.<init>(r7, r8, r9)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r6.f1038l = r0
            android.content.Context r0 = r6.getContext()
            androidx.appcompat.widget.C0292h2.m1272a(r6, r0)
            int[] r0 = p014c.C1367j.Spinner
            r1 = 0
            androidx.appcompat.widget.m2 r0 = androidx.appcompat.widget.C0312m2.m1332v(r7, r8, r0, r9, r1)
            androidx.appcompat.widget.d r2 = new androidx.appcompat.widget.d
            r2.<init>(r6)
            r6.f1031c = r2
            if (r11 == 0) goto L29
            androidx.appcompat.view.d r2 = new androidx.appcompat.view.d
            r2.<init>(r7, r11)
        L26:
            r6.f1032f = r2
            goto L39
        L29:
            int r11 = p014c.C1367j.Spinner_popupTheme
            int r11 = r0.m1346n(r11, r1)
            if (r11 == 0) goto L37
            androidx.appcompat.view.d r2 = new androidx.appcompat.view.d
            r2.<init>(r7, r11)
            goto L26
        L37:
            r6.f1032f = r7
        L39:
            r11 = -1
            r2 = 0
            if (r10 != r11) goto L69
            int[] r11 = androidx.appcompat.widget.AppCompatSpinner.f1030m     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L55
            android.content.res.TypedArray r11 = r7.obtainStyledAttributes(r8, r11, r9, r1)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L55
            boolean r3 = r11.hasValue(r1)     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L61
            if (r3 == 0) goto L4d
            int r10 = r11.getInt(r1, r1)     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L61
        L4d:
            r11.recycle()
            goto L69
        L51:
            r3 = move-exception
            goto L57
        L53:
            r7 = move-exception
            goto L63
        L55:
            r3 = move-exception
            r11 = r2
        L57:
            java.lang.String r4 = "AppCompatSpinner"
            java.lang.String r5 = "Could not read android:spinnerMode"
            android.util.Log.i(r4, r5, r3)     // Catch: java.lang.Throwable -> L61
            if (r11 == 0) goto L69
            goto L4d
        L61:
            r7 = move-exception
            r2 = r11
        L63:
            if (r2 == 0) goto L68
            r2.recycle()
        L68:
            throw r7
        L69:
            r11 = 1
            if (r10 == 0) goto La6
            if (r10 == r11) goto L6f
            goto Lb6
        L6f:
            androidx.appcompat.widget.AppCompatSpinner$h r10 = new androidx.appcompat.widget.AppCompatSpinner$h
            android.content.Context r3 = r6.f1032f
            r10.<init>(r3, r8, r9)
            android.content.Context r3 = r6.f1032f
            int[] r4 = p014c.C1367j.Spinner
            androidx.appcompat.widget.m2 r1 = androidx.appcompat.widget.C0312m2.m1332v(r3, r8, r4, r9, r1)
            int r3 = p014c.C1367j.Spinner_android_dropDownWidth
            r4 = -2
            int r3 = r1.m1345m(r3, r4)
            r6.f1037k = r3
            int r3 = p014c.C1367j.Spinner_android_popupBackground
            android.graphics.drawable.Drawable r3 = r1.m1339g(r3)
            r10.m972b(r3)
            int r3 = p014c.C1367j.Spinner_android_prompt
            java.lang.String r3 = r0.m1347o(r3)
            r10.mo919i(r3)
            r1.m1352w()
            r6.f1036j = r10
            androidx.appcompat.widget.AppCompatSpinner$a r1 = new androidx.appcompat.widget.AppCompatSpinner$a
            r1.<init>(r6, r10)
            r6.f1033g = r1
            goto Lb6
        La6:
            androidx.appcompat.widget.AppCompatSpinner$f r10 = new androidx.appcompat.widget.AppCompatSpinner$f
            r10.<init>()
            r6.f1036j = r10
            int r1 = p014c.C1367j.Spinner_android_prompt
            java.lang.String r1 = r0.m1347o(r1)
            r10.mo919i(r1)
        Lb6:
            int r10 = p014c.C1367j.Spinner_android_entries
            java.lang.CharSequence[] r10 = r0.m1349q(r10)
            if (r10 == 0) goto Lce
            android.widget.ArrayAdapter r1 = new android.widget.ArrayAdapter
            r3 = 17367048(0x1090008, float:2.5162948E-38)
            r1.<init>(r7, r3, r10)
            int r7 = p014c.C1364g.support_simple_spinner_dropdown_item
            r1.setDropDownViewResource(r7)
            r6.setAdapter(r1)
        Lce:
            r0.m1352w()
            r6.f1035i = r11
            android.widget.SpinnerAdapter r7 = r6.f1034h
            if (r7 == 0) goto Ldc
            r6.setAdapter(r7)
            r6.f1034h = r2
        Ldc:
            androidx.appcompat.widget.d r7 = r6.f1031c
            r7.m1175e(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }

    /* renamed from: a */
    int m905a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i6 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i7 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i6) {
                view = null;
                i6 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i7 = Math.max(i7, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i7;
        }
        drawable.getPadding(this.f1038l);
        Rect rect = this.f1038l;
        return i7 + rect.left + rect.right;
    }

    /* renamed from: b */
    void m906b() {
        this.f1036j.mo923m(C0209d.m911b(this), C0209d.m910a(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0273d c0273d = this.f1031c;
        if (c0273d != null) {
            c0273d.m1172b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC0214i interfaceC0214i = this.f1036j;
        return interfaceC0214i != null ? interfaceC0214i.mo917d() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC0214i interfaceC0214i = this.f1036j;
        return interfaceC0214i != null ? interfaceC0214i.mo924n() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f1036j != null ? this.f1037k : super.getDropDownWidth();
    }

    final InterfaceC0214i getInternalPopup() {
        return this.f1036j;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC0214i interfaceC0214i = this.f1036j;
        return interfaceC0214i != null ? interfaceC0214i.mo918g() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f1032f;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC0214i interfaceC0214i = this.f1036j;
        return interfaceC0214i != null ? interfaceC0214i.mo925o() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0273d c0273d = this.f1031c;
        if (c0273d != null) {
            return c0273d.m1173c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0273d c0273d = this.f1031c;
        if (c0273d != null) {
            return c0273d.m1174d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC0214i interfaceC0214i = this.f1036j;
        if (interfaceC0214i == null || !interfaceC0214i.mo916c()) {
            return;
        }
        this.f1036j.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (this.f1036j == null || View.MeasureSpec.getMode(i6) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m905a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i6)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.f1039c || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0207b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        InterfaceC0214i interfaceC0214i = this.f1036j;
        savedState.f1039c = interfaceC0214i != null && interfaceC0214i.mo916c();
        return savedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC0343u1 abstractViewOnTouchListenerC0343u1 = this.f1033g;
        if (abstractViewOnTouchListenerC0343u1 == null || !abstractViewOnTouchListenerC0343u1.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        InterfaceC0214i interfaceC0214i = this.f1036j;
        if (interfaceC0214i == null) {
            return super.performClick();
        }
        if (interfaceC0214i.mo916c()) {
            return true;
        }
        m906b();
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f1035i) {
            this.f1034h = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f1036j != null) {
            Context context = this.f1032f;
            if (context == null) {
                context = getContext();
            }
            this.f1036j.mo926p(new C0212g(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0273d c0273d = this.f1031c;
        if (c0273d != null) {
            c0273d.m1176f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        C0273d c0273d = this.f1031c;
        if (c0273d != null) {
            c0273d.m1177g(i6);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i6) {
        InterfaceC0214i interfaceC0214i = this.f1036j;
        if (interfaceC0214i == null) {
            super.setDropDownHorizontalOffset(i6);
        } else {
            interfaceC0214i.mo921k(i6);
            this.f1036j.mo922l(i6);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i6) {
        InterfaceC0214i interfaceC0214i = this.f1036j;
        if (interfaceC0214i != null) {
            interfaceC0214i.mo920j(i6);
        } else {
            super.setDropDownVerticalOffset(i6);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i6) {
        if (this.f1036j != null) {
            this.f1037k = i6;
        } else {
            super.setDropDownWidth(i6);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC0214i interfaceC0214i = this.f1036j;
        if (interfaceC0214i != null) {
            interfaceC0214i.mo915b(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i6) {
        setPopupBackgroundDrawable(C2348a.m12578b(getPopupContext(), i6));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC0214i interfaceC0214i = this.f1036j;
        if (interfaceC0214i != null) {
            interfaceC0214i.mo919i(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0273d c0273d = this.f1031c;
        if (c0273d != null) {
            c0273d.m1179i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0273d c0273d = this.f1031c;
        if (c0273d != null) {
            c0273d.m1180j(mode);
        }
    }
}
