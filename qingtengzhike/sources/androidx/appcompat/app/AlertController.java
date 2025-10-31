package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.C0664b1;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
import p014c.C1358a;
import p014c.C1363f;
import p014c.C1367j;

/* loaded from: classes.dex */
class AlertController {

    /* renamed from: A */
    NestedScrollView f245A;

    /* renamed from: C */
    private Drawable f247C;

    /* renamed from: D */
    private ImageView f248D;

    /* renamed from: E */
    private TextView f249E;

    /* renamed from: F */
    private TextView f250F;

    /* renamed from: G */
    private View f251G;

    /* renamed from: H */
    ListAdapter f252H;

    /* renamed from: J */
    private int f254J;

    /* renamed from: K */
    private int f255K;

    /* renamed from: L */
    int f256L;

    /* renamed from: M */
    int f257M;

    /* renamed from: N */
    int f258N;

    /* renamed from: O */
    int f259O;

    /* renamed from: P */
    private boolean f260P;

    /* renamed from: R */
    Handler f262R;

    /* renamed from: a */
    private final Context f264a;

    /* renamed from: b */
    final DialogC0140k f265b;

    /* renamed from: c */
    private final Window f266c;

    /* renamed from: d */
    private final int f267d;

    /* renamed from: e */
    private CharSequence f268e;

    /* renamed from: f */
    private CharSequence f269f;

    /* renamed from: g */
    ListView f270g;

    /* renamed from: h */
    private View f271h;

    /* renamed from: i */
    private int f272i;

    /* renamed from: j */
    private int f273j;

    /* renamed from: k */
    private int f274k;

    /* renamed from: l */
    private int f275l;

    /* renamed from: m */
    private int f276m;

    /* renamed from: o */
    Button f278o;

    /* renamed from: p */
    private CharSequence f279p;

    /* renamed from: q */
    Message f280q;

    /* renamed from: r */
    private Drawable f281r;

    /* renamed from: s */
    Button f282s;

    /* renamed from: t */
    private CharSequence f283t;

    /* renamed from: u */
    Message f284u;

    /* renamed from: v */
    private Drawable f285v;

    /* renamed from: w */
    Button f286w;

    /* renamed from: x */
    private CharSequence f287x;

    /* renamed from: y */
    Message f288y;

    /* renamed from: z */
    private Drawable f289z;

    /* renamed from: n */
    private boolean f277n = false;

    /* renamed from: B */
    private int f246B = 0;

    /* renamed from: I */
    int f253I = -1;

    /* renamed from: Q */
    private int f261Q = 0;

    /* renamed from: S */
    private final View.OnClickListener f263S = new ViewOnClickListenerC0100a();

    public static class RecycleListView extends ListView {

        /* renamed from: c */
        private final int f290c;

        /* renamed from: f */
        private final int f291f;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1367j.RecycleListView);
            this.f291f = obtainStyledAttributes.getDimensionPixelOffset(C1367j.RecycleListView_paddingBottomNoButtons, -1);
            this.f290c = obtainStyledAttributes.getDimensionPixelOffset(C1367j.RecycleListView_paddingTopNoTitle, -1);
        }

        public void setHasDecor(boolean z5, boolean z6) {
            if (z6 && z5) {
                return;
            }
            setPadding(getPaddingLeft(), z5 ? getPaddingTop() : this.f290c, getPaddingRight(), z6 ? getPaddingBottom() : this.f291f);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$a */
    class ViewOnClickListenerC0100a implements View.OnClickListener {
        ViewOnClickListenerC0100a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            AlertController alertController = AlertController.this;
            Message obtain = ((view != alertController.f278o || (message2 = alertController.f280q) == null) && (view != alertController.f282s || (message2 = alertController.f284u) == null)) ? (view != alertController.f286w || (message = alertController.f288y) == null) ? null : Message.obtain(message) : Message.obtain(message2);
            if (obtain != null) {
                obtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f262R.obtainMessage(1, alertController2.f265b).sendToTarget();
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$b */
    class C0101b implements NestedScrollView.InterfaceC0800c {

        /* renamed from: a */
        final /* synthetic */ View f293a;

        /* renamed from: b */
        final /* synthetic */ View f294b;

        C0101b(View view, View view2) {
            this.f293a = view;
            this.f294b = view2;
        }

        @Override // androidx.core.widget.NestedScrollView.InterfaceC0800c
        /* renamed from: a */
        public void mo304a(NestedScrollView nestedScrollView, int i6, int i7, int i8, int i9) {
            AlertController.m280f(nestedScrollView, this.f293a, this.f294b);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$c */
    class RunnableC0102c implements Runnable {

        /* renamed from: c */
        final /* synthetic */ View f296c;

        /* renamed from: f */
        final /* synthetic */ View f297f;

        RunnableC0102c(View view, View view2) {
            this.f296c = view;
            this.f297f = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.m280f(AlertController.this.f245A, this.f296c, this.f297f);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$d */
    class C0103d implements AbsListView.OnScrollListener {

        /* renamed from: a */
        final /* synthetic */ View f299a;

        /* renamed from: b */
        final /* synthetic */ View f300b;

        C0103d(View view, View view2) {
            this.f299a = view;
            this.f300b = view2;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i6, int i7, int i8) {
            AlertController.m280f(absListView, this.f299a, this.f300b);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i6) {
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$e */
    class RunnableC0104e implements Runnable {

        /* renamed from: c */
        final /* synthetic */ View f302c;

        /* renamed from: f */
        final /* synthetic */ View f303f;

        RunnableC0104e(View view, View view2) {
            this.f302c = view;
            this.f303f = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.m280f(AlertController.this.f270g, this.f302c, this.f303f);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$f */
    public static class C0105f {

        /* renamed from: A */
        public int f305A;

        /* renamed from: B */
        public int f306B;

        /* renamed from: C */
        public int f307C;

        /* renamed from: D */
        public int f308D;

        /* renamed from: F */
        public boolean[] f310F;

        /* renamed from: G */
        public boolean f311G;

        /* renamed from: H */
        public boolean f312H;

        /* renamed from: J */
        public DialogInterface.OnMultiChoiceClickListener f314J;

        /* renamed from: K */
        public Cursor f315K;

        /* renamed from: L */
        public String f316L;

        /* renamed from: M */
        public String f317M;

        /* renamed from: N */
        public AdapterView.OnItemSelectedListener f318N;

        /* renamed from: a */
        public final Context f320a;

        /* renamed from: b */
        public final LayoutInflater f321b;

        /* renamed from: d */
        public Drawable f323d;

        /* renamed from: f */
        public CharSequence f325f;

        /* renamed from: g */
        public View f326g;

        /* renamed from: h */
        public CharSequence f327h;

        /* renamed from: i */
        public CharSequence f328i;

        /* renamed from: j */
        public Drawable f329j;

        /* renamed from: k */
        public DialogInterface.OnClickListener f330k;

        /* renamed from: l */
        public CharSequence f331l;

        /* renamed from: m */
        public Drawable f332m;

        /* renamed from: n */
        public DialogInterface.OnClickListener f333n;

        /* renamed from: o */
        public CharSequence f334o;

        /* renamed from: p */
        public Drawable f335p;

        /* renamed from: q */
        public DialogInterface.OnClickListener f336q;

        /* renamed from: s */
        public DialogInterface.OnCancelListener f338s;

        /* renamed from: t */
        public DialogInterface.OnDismissListener f339t;

        /* renamed from: u */
        public DialogInterface.OnKeyListener f340u;

        /* renamed from: v */
        public CharSequence[] f341v;

        /* renamed from: w */
        public ListAdapter f342w;

        /* renamed from: x */
        public DialogInterface.OnClickListener f343x;

        /* renamed from: y */
        public int f344y;

        /* renamed from: z */
        public View f345z;

        /* renamed from: c */
        public int f322c = 0;

        /* renamed from: e */
        public int f324e = 0;

        /* renamed from: E */
        public boolean f309E = false;

        /* renamed from: I */
        public int f313I = -1;

        /* renamed from: O */
        public boolean f319O = true;

        /* renamed from: r */
        public boolean f337r = true;

        /* renamed from: androidx.appcompat.app.AlertController$f$a */
        class a extends ArrayAdapter<CharSequence> {

            /* renamed from: c */
            final /* synthetic */ RecycleListView f346c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i6, int i7, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i6, i7, charSequenceArr);
                this.f346c = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i6, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i6, view, viewGroup);
                boolean[] zArr = C0105f.this.f310F;
                if (zArr != null && zArr[i6]) {
                    this.f346c.setItemChecked(i6, true);
                }
                return view2;
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$f$b */
        class b extends CursorAdapter {

            /* renamed from: c */
            private final int f348c;

            /* renamed from: f */
            private final int f349f;

            /* renamed from: g */
            final /* synthetic */ RecycleListView f350g;

            /* renamed from: h */
            final /* synthetic */ AlertController f351h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Context context, Cursor cursor, boolean z5, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z5);
                this.f350g = recycleListView;
                this.f351h = alertController;
                Cursor cursor2 = getCursor();
                this.f348c = cursor2.getColumnIndexOrThrow(C0105f.this.f316L);
                this.f349f = cursor2.getColumnIndexOrThrow(C0105f.this.f317M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f348c));
                this.f350g.setItemChecked(cursor.getPosition(), cursor.getInt(this.f349f) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return C0105f.this.f321b.inflate(this.f351h.f257M, viewGroup, false);
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$f$c */
        class c implements AdapterView.OnItemClickListener {

            /* renamed from: c */
            final /* synthetic */ AlertController f353c;

            c(AlertController alertController) {
                this.f353c = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
                C0105f.this.f343x.onClick(this.f353c.f265b, i6);
                if (C0105f.this.f312H) {
                    return;
                }
                this.f353c.f265b.dismiss();
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$f$d */
        class d implements AdapterView.OnItemClickListener {

            /* renamed from: c */
            final /* synthetic */ RecycleListView f355c;

            /* renamed from: f */
            final /* synthetic */ AlertController f356f;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f355c = recycleListView;
                this.f356f = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
                boolean[] zArr = C0105f.this.f310F;
                if (zArr != null) {
                    zArr[i6] = this.f355c.isItemChecked(i6);
                }
                C0105f.this.f314J.onClick(this.f356f.f265b, i6, this.f355c.isItemChecked(i6));
            }
        }

        public C0105f(Context context) {
            this.f320a = context;
            this.f321b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0097  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void m305b(androidx.appcompat.app.AlertController r11) {
            /*
                r10 = this;
                android.view.LayoutInflater r0 = r10.f321b
                int r1 = r11.f256L
                r2 = 0
                android.view.View r0 = r0.inflate(r1, r2)
                androidx.appcompat.app.AlertController$RecycleListView r0 = (androidx.appcompat.app.AlertController.RecycleListView) r0
                boolean r1 = r10.f311G
                r8 = 1
                if (r1 == 0) goto L35
                android.database.Cursor r1 = r10.f315K
                if (r1 != 0) goto L26
                androidx.appcompat.app.AlertController$f$a r9 = new androidx.appcompat.app.AlertController$f$a
                android.content.Context r3 = r10.f320a
                int r4 = r11.f257M
                r5 = 16908308(0x1020014, float:2.3877285E-38)
                java.lang.CharSequence[] r6 = r10.f341v
                r1 = r9
                r2 = r10
                r7 = r0
                r1.<init>(r3, r4, r5, r6, r7)
                goto L6b
            L26:
                androidx.appcompat.app.AlertController$f$b r9 = new androidx.appcompat.app.AlertController$f$b
                android.content.Context r3 = r10.f320a
                android.database.Cursor r4 = r10.f315K
                r5 = 0
                r1 = r9
                r2 = r10
                r6 = r0
                r7 = r11
                r1.<init>(r3, r4, r5, r6, r7)
                goto L6b
            L35:
                boolean r1 = r10.f312H
                if (r1 == 0) goto L3c
                int r1 = r11.f258N
                goto L3e
            L3c:
                int r1 = r11.f259O
            L3e:
                r4 = r1
                android.database.Cursor r1 = r10.f315K
                r2 = 16908308(0x1020014, float:2.3877285E-38)
                if (r1 == 0) goto L5d
                android.widget.SimpleCursorAdapter r9 = new android.widget.SimpleCursorAdapter
                android.content.Context r3 = r10.f320a
                android.database.Cursor r5 = r10.f315K
                java.lang.String[] r6 = new java.lang.String[r8]
                java.lang.String r1 = r10.f316L
                r7 = 0
                r6[r7] = r1
                int[] r1 = new int[r8]
                r1[r7] = r2
                r2 = r9
                r7 = r1
                r2.<init>(r3, r4, r5, r6, r7)
                goto L6b
            L5d:
                android.widget.ListAdapter r9 = r10.f342w
                if (r9 == 0) goto L62
                goto L6b
            L62:
                androidx.appcompat.app.AlertController$h r9 = new androidx.appcompat.app.AlertController$h
                android.content.Context r1 = r10.f320a
                java.lang.CharSequence[] r3 = r10.f341v
                r9.<init>(r1, r4, r2, r3)
            L6b:
                r11.f252H = r9
                int r1 = r10.f313I
                r11.f253I = r1
                android.content.DialogInterface$OnClickListener r1 = r10.f343x
                if (r1 == 0) goto L7e
                androidx.appcompat.app.AlertController$f$c r1 = new androidx.appcompat.app.AlertController$f$c
                r1.<init>(r11)
            L7a:
                r0.setOnItemClickListener(r1)
                goto L88
            L7e:
                android.content.DialogInterface$OnMultiChoiceClickListener r1 = r10.f314J
                if (r1 == 0) goto L88
                androidx.appcompat.app.AlertController$f$d r1 = new androidx.appcompat.app.AlertController$f$d
                r1.<init>(r0, r11)
                goto L7a
            L88:
                android.widget.AdapterView$OnItemSelectedListener r1 = r10.f318N
                if (r1 == 0) goto L8f
                r0.setOnItemSelectedListener(r1)
            L8f:
                boolean r1 = r10.f312H
                if (r1 == 0) goto L97
                r0.setChoiceMode(r8)
                goto L9f
            L97:
                boolean r1 = r10.f311G
                if (r1 == 0) goto L9f
                r1 = 2
                r0.setChoiceMode(r1)
            L9f:
                r11.f270g = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AlertController.C0105f.m305b(androidx.appcompat.app.AlertController):void");
        }

        /* renamed from: a */
        public void m306a(AlertController alertController) {
            View view = this.f326g;
            if (view != null) {
                alertController.m296l(view);
            } else {
                CharSequence charSequence = this.f325f;
                if (charSequence != null) {
                    alertController.m300q(charSequence);
                }
                Drawable drawable = this.f323d;
                if (drawable != null) {
                    alertController.m298n(drawable);
                }
                int i6 = this.f322c;
                if (i6 != 0) {
                    alertController.m297m(i6);
                }
                int i7 = this.f324e;
                if (i7 != 0) {
                    alertController.m297m(alertController.m290c(i7));
                }
            }
            CharSequence charSequence2 = this.f327h;
            if (charSequence2 != null) {
                alertController.m299o(charSequence2);
            }
            CharSequence charSequence3 = this.f328i;
            if (charSequence3 != null || this.f329j != null) {
                alertController.m295k(-1, charSequence3, this.f330k, null, this.f329j);
            }
            CharSequence charSequence4 = this.f331l;
            if (charSequence4 != null || this.f332m != null) {
                alertController.m295k(-2, charSequence4, this.f333n, null, this.f332m);
            }
            CharSequence charSequence5 = this.f334o;
            if (charSequence5 != null || this.f335p != null) {
                alertController.m295k(-3, charSequence5, this.f336q, null, this.f335p);
            }
            if (this.f341v != null || this.f315K != null || this.f342w != null) {
                m305b(alertController);
            }
            View view2 = this.f345z;
            if (view2 != null) {
                if (this.f309E) {
                    alertController.m303t(view2, this.f305A, this.f306B, this.f307C, this.f308D);
                    return;
                } else {
                    alertController.m302s(view2);
                    return;
                }
            }
            int i8 = this.f344y;
            if (i8 != 0) {
                alertController.m301r(i8);
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$g */
    private static final class HandlerC0106g extends Handler {

        /* renamed from: a */
        private WeakReference<DialogInterface> f358a;

        public HandlerC0106g(DialogInterface dialogInterface) {
            this.f358a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == -3 || i6 == -2 || i6 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f358a.get(), message.what);
            } else {
                if (i6 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$h */
    private static class C0107h extends ArrayAdapter<CharSequence> {
        public C0107h(Context context, int i6, int i7, CharSequence[] charSequenceArr) {
            super(context, i6, i7, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i6) {
            return i6;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, DialogC0140k dialogC0140k, Window window) {
        this.f264a = context;
        this.f265b = dialogC0140k;
        this.f266c = window;
        this.f262R = new HandlerC0106g(dialogC0140k);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, C1367j.AlertDialog, C1358a.alertDialogStyle, 0);
        this.f254J = obtainStyledAttributes.getResourceId(C1367j.AlertDialog_android_layout, 0);
        this.f255K = obtainStyledAttributes.getResourceId(C1367j.AlertDialog_buttonPanelSideLayout, 0);
        this.f256L = obtainStyledAttributes.getResourceId(C1367j.AlertDialog_listLayout, 0);
        this.f257M = obtainStyledAttributes.getResourceId(C1367j.AlertDialog_multiChoiceItemLayout, 0);
        this.f258N = obtainStyledAttributes.getResourceId(C1367j.AlertDialog_singleChoiceItemLayout, 0);
        this.f259O = obtainStyledAttributes.getResourceId(C1367j.AlertDialog_listItemLayout, 0);
        this.f260P = obtainStyledAttributes.getBoolean(C1367j.AlertDialog_showTitle, true);
        this.f267d = obtainStyledAttributes.getDimensionPixelSize(C1367j.AlertDialog_buttonIconDimen, 0);
        obtainStyledAttributes.recycle();
        dialogC0140k.m478m(1);
    }

    /* renamed from: a */
    static boolean m278a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m278a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private void m279b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    /* renamed from: f */
    static void m280f(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    /* renamed from: i */
    private ViewGroup m281i(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* renamed from: j */
    private int m282j() {
        int i6 = this.f255K;
        return (i6 != 0 && this.f261Q == 1) ? i6 : this.f254J;
    }

    /* renamed from: p */
    private void m283p(ViewGroup viewGroup, View view, int i6, int i7) {
        View view2;
        Runnable runnableC0104e;
        View findViewById = this.f266c.findViewById(C1363f.scrollIndicatorUp);
        View findViewById2 = this.f266c.findViewById(C1363f.scrollIndicatorDown);
        if (Build.VERSION.SDK_INT < 23) {
            if (findViewById != null && (i6 & 1) == 0) {
                viewGroup.removeView(findViewById);
                findViewById = null;
            }
            if (findViewById2 != null && (i6 & 2) == 0) {
                viewGroup.removeView(findViewById2);
                findViewById2 = null;
            }
            if (findViewById == null && findViewById2 == null) {
                return;
            }
            if (this.f269f != null) {
                this.f245A.setOnScrollChangeListener(new C0101b(findViewById, findViewById2));
                view2 = this.f245A;
                runnableC0104e = new RunnableC0102c(findViewById, findViewById2);
            } else {
                ListView listView = this.f270g;
                if (listView != null) {
                    listView.setOnScrollListener(new C0103d(findViewById, findViewById2));
                    view2 = this.f270g;
                    runnableC0104e = new RunnableC0104e(findViewById, findViewById2);
                } else {
                    if (findViewById != null) {
                        viewGroup.removeView(findViewById);
                    }
                    if (findViewById2 == null) {
                        return;
                    }
                }
            }
            view2.post(runnableC0104e);
            return;
        }
        C0664b1.m3576N0(view, i6, i7);
        if (findViewById != null) {
            viewGroup.removeView(findViewById);
        }
        if (findViewById2 == null) {
            return;
        }
        viewGroup.removeView(findViewById2);
    }

    /* renamed from: u */
    private void m284u(ViewGroup viewGroup) {
        int i6;
        Button button;
        Button button2 = (Button) viewGroup.findViewById(R.id.button1);
        this.f278o = button2;
        button2.setOnClickListener(this.f263S);
        if (TextUtils.isEmpty(this.f279p) && this.f281r == null) {
            this.f278o.setVisibility(8);
            i6 = 0;
        } else {
            this.f278o.setText(this.f279p);
            Drawable drawable = this.f281r;
            if (drawable != null) {
                int i7 = this.f267d;
                drawable.setBounds(0, 0, i7, i7);
                this.f278o.setCompoundDrawables(this.f281r, null, null, null);
            }
            this.f278o.setVisibility(0);
            i6 = 1;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button2);
        this.f282s = button3;
        button3.setOnClickListener(this.f263S);
        if (TextUtils.isEmpty(this.f283t) && this.f285v == null) {
            this.f282s.setVisibility(8);
        } else {
            this.f282s.setText(this.f283t);
            Drawable drawable2 = this.f285v;
            if (drawable2 != null) {
                int i8 = this.f267d;
                drawable2.setBounds(0, 0, i8, i8);
                this.f282s.setCompoundDrawables(this.f285v, null, null, null);
            }
            this.f282s.setVisibility(0);
            i6 |= 2;
        }
        Button button4 = (Button) viewGroup.findViewById(R.id.button3);
        this.f286w = button4;
        button4.setOnClickListener(this.f263S);
        if (TextUtils.isEmpty(this.f287x) && this.f289z == null) {
            this.f286w.setVisibility(8);
        } else {
            this.f286w.setText(this.f287x);
            Drawable drawable3 = this.f289z;
            if (drawable3 != null) {
                int i9 = this.f267d;
                drawable3.setBounds(0, 0, i9, i9);
                this.f286w.setCompoundDrawables(this.f289z, null, null, null);
            }
            this.f286w.setVisibility(0);
            i6 |= 4;
        }
        if (m289z(this.f264a)) {
            if (i6 == 1) {
                button = this.f278o;
            } else if (i6 == 2) {
                button = this.f282s;
            } else if (i6 == 4) {
                button = this.f286w;
            }
            m279b(button);
        }
        if (i6 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* renamed from: v */
    private void m285v(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f266c.findViewById(C1363f.scrollView);
        this.f245A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f245A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f250F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f269f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f245A.removeView(this.f250F);
        if (this.f270g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f245A.getParent();
        int indexOfChild = viewGroup2.indexOfChild(this.f245A);
        viewGroup2.removeViewAt(indexOfChild);
        viewGroup2.addView(this.f270g, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    /* renamed from: w */
    private void m286w(ViewGroup viewGroup) {
        View view = this.f271h;
        if (view == null) {
            view = this.f272i != 0 ? LayoutInflater.from(this.f264a).inflate(this.f272i, viewGroup, false) : null;
        }
        boolean z5 = view != null;
        if (!z5 || !m278a(view)) {
            this.f266c.setFlags(131072, 131072);
        }
        if (!z5) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f266c.findViewById(C1363f.custom);
        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
        if (this.f277n) {
            frameLayout.setPadding(this.f273j, this.f274k, this.f275l, this.f276m);
        }
        if (this.f270g != null) {
            ((LinearLayout.LayoutParams) ((LinearLayoutCompat.LayoutParams) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [android.view.View] */
    /* renamed from: x */
    private void m287x(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (this.f251G != null) {
            viewGroup.addView(this.f251G, 0, new ViewGroup.LayoutParams(-1, -2));
            viewGroup2 = this.f266c.findViewById(C1363f.title_template);
        } else {
            this.f248D = (ImageView) this.f266c.findViewById(R.id.icon);
            if ((!TextUtils.isEmpty(this.f268e)) && this.f260P) {
                TextView textView = (TextView) this.f266c.findViewById(C1363f.alertTitle);
                this.f249E = textView;
                textView.setText(this.f268e);
                int i6 = this.f246B;
                if (i6 != 0) {
                    this.f248D.setImageResource(i6);
                    return;
                }
                Drawable drawable = this.f247C;
                if (drawable != null) {
                    this.f248D.setImageDrawable(drawable);
                    return;
                } else {
                    this.f249E.setPadding(this.f248D.getPaddingLeft(), this.f248D.getPaddingTop(), this.f248D.getPaddingRight(), this.f248D.getPaddingBottom());
                    this.f248D.setVisibility(8);
                    return;
                }
            }
            this.f266c.findViewById(C1363f.title_template).setVisibility(8);
            this.f248D.setVisibility(8);
            viewGroup2 = viewGroup;
        }
        viewGroup2.setVisibility(8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0092, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009f, code lost:
    
        r1.setVisibility(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009d, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m288y() {
        /*
            r8 = this;
            android.view.Window r0 = r8.f266c
            int r1 = p014c.C1363f.parentPanel
            android.view.View r0 = r0.findViewById(r1)
            int r1 = p014c.C1363f.topPanel
            android.view.View r2 = r0.findViewById(r1)
            int r3 = p014c.C1363f.contentPanel
            android.view.View r4 = r0.findViewById(r3)
            int r5 = p014c.C1363f.buttonPanel
            android.view.View r6 = r0.findViewById(r5)
            int r7 = p014c.C1363f.customPanel
            android.view.View r0 = r0.findViewById(r7)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r8.m286w(r0)
            android.view.View r1 = r0.findViewById(r1)
            android.view.View r3 = r0.findViewById(r3)
            android.view.View r5 = r0.findViewById(r5)
            android.view.ViewGroup r1 = r8.m281i(r1, r2)
            android.view.ViewGroup r2 = r8.m281i(r3, r4)
            android.view.ViewGroup r3 = r8.m281i(r5, r6)
            r8.m285v(r2)
            r8.m284u(r3)
            r8.m287x(r1)
            int r0 = r0.getVisibility()
            r4 = 8
            r5 = 1
            r6 = 0
            if (r0 == r4) goto L52
            r0 = 1
            goto L53
        L52:
            r0 = 0
        L53:
            if (r1 == 0) goto L5d
            int r7 = r1.getVisibility()
            if (r7 == r4) goto L5d
            r7 = 1
            goto L5e
        L5d:
            r7 = 0
        L5e:
            if (r3 == 0) goto L68
            int r3 = r3.getVisibility()
            if (r3 == r4) goto L68
            r3 = 1
            goto L69
        L68:
            r3 = 0
        L69:
            if (r3 != 0) goto L78
            if (r2 == 0) goto L78
            int r4 = p014c.C1363f.textSpacerNoButtons
            android.view.View r4 = r2.findViewById(r4)
            if (r4 == 0) goto L78
            r4.setVisibility(r6)
        L78:
            if (r7 == 0) goto L95
            androidx.core.widget.NestedScrollView r4 = r8.f245A
            if (r4 == 0) goto L81
            r4.setClipToPadding(r5)
        L81:
            java.lang.CharSequence r4 = r8.f269f
            if (r4 != 0) goto L8c
            android.widget.ListView r4 = r8.f270g
            if (r4 == 0) goto L8a
            goto L8c
        L8a:
            r1 = 0
            goto L92
        L8c:
            int r4 = p014c.C1363f.titleDividerNoCustom
            android.view.View r1 = r1.findViewById(r4)
        L92:
            if (r1 == 0) goto La2
            goto L9f
        L95:
            if (r2 == 0) goto La2
            int r1 = p014c.C1363f.textSpacerNoTitle
            android.view.View r1 = r2.findViewById(r1)
            if (r1 == 0) goto La2
        L9f:
            r1.setVisibility(r6)
        La2:
            android.widget.ListView r1 = r8.f270g
            boolean r4 = r1 instanceof androidx.appcompat.app.AlertController.RecycleListView
            if (r4 == 0) goto Lad
            androidx.appcompat.app.AlertController$RecycleListView r1 = (androidx.appcompat.app.AlertController.RecycleListView) r1
            r1.setHasDecor(r7, r3)
        Lad:
            if (r0 != 0) goto Lc1
            android.widget.ListView r0 = r8.f270g
            if (r0 == 0) goto Lb4
            goto Lb6
        Lb4:
            androidx.core.widget.NestedScrollView r0 = r8.f245A
        Lb6:
            if (r0 == 0) goto Lc1
            if (r3 == 0) goto Lbb
            r6 = 2
        Lbb:
            r1 = r7 | r6
            r3 = 3
            r8.m283p(r2, r0, r1, r3)
        Lc1:
            android.widget.ListView r0 = r8.f270g
            if (r0 == 0) goto Ld7
            android.widget.ListAdapter r1 = r8.f252H
            if (r1 == 0) goto Ld7
            r0.setAdapter(r1)
            int r1 = r8.f253I
            r2 = -1
            if (r1 <= r2) goto Ld7
            r0.setItemChecked(r1, r5)
            r0.setSelection(r1)
        Ld7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AlertController.m288y():void");
    }

    /* renamed from: z */
    private static boolean m289z(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C1358a.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
    }

    /* renamed from: c */
    public int m290c(int i6) {
        TypedValue typedValue = new TypedValue();
        this.f264a.getTheme().resolveAttribute(i6, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: d */
    public ListView m291d() {
        return this.f270g;
    }

    /* renamed from: e */
    public void m292e() {
        this.f265b.setContentView(m282j());
        m288y();
    }

    /* renamed from: g */
    public boolean m293g(int i6, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f245A;
        return nestedScrollView != null && nestedScrollView.m4166r(keyEvent);
    }

    /* renamed from: h */
    public boolean m294h(int i6, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f245A;
        return nestedScrollView != null && nestedScrollView.m4166r(keyEvent);
    }

    /* renamed from: k */
    public void m295k(int i6, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f262R.obtainMessage(i6, onClickListener);
        }
        if (i6 == -3) {
            this.f287x = charSequence;
            this.f288y = message;
            this.f289z = drawable;
        } else if (i6 == -2) {
            this.f283t = charSequence;
            this.f284u = message;
            this.f285v = drawable;
        } else {
            if (i6 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f279p = charSequence;
            this.f280q = message;
            this.f281r = drawable;
        }
    }

    /* renamed from: l */
    public void m296l(View view) {
        this.f251G = view;
    }

    /* renamed from: m */
    public void m297m(int i6) {
        this.f247C = null;
        this.f246B = i6;
        ImageView imageView = this.f248D;
        if (imageView != null) {
            if (i6 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f248D.setImageResource(this.f246B);
            }
        }
    }

    /* renamed from: n */
    public void m298n(Drawable drawable) {
        this.f247C = drawable;
        this.f246B = 0;
        ImageView imageView = this.f248D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f248D.setImageDrawable(drawable);
            }
        }
    }

    /* renamed from: o */
    public void m299o(CharSequence charSequence) {
        this.f269f = charSequence;
        TextView textView = this.f250F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: q */
    public void m300q(CharSequence charSequence) {
        this.f268e = charSequence;
        TextView textView = this.f249E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: r */
    public void m301r(int i6) {
        this.f271h = null;
        this.f272i = i6;
        this.f277n = false;
    }

    /* renamed from: s */
    public void m302s(View view) {
        this.f271h = view;
        this.f272i = 0;
        this.f277n = false;
    }

    /* renamed from: t */
    public void m303t(View view, int i6, int i7, int i8, int i9) {
        this.f271h = view;
        this.f272i = 0;
        this.f277n = true;
        this.f273j = i6;
        this.f274k = i7;
        this.f275l = i8;
        this.f276m = i9;
    }
}
