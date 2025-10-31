package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.InterfaceC0177p;
import androidx.core.view.AbstractC0662b;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0634c0;
import p014c.C1361d;
import p014c.C1363f;
import p014c.C1364g;
import p014c.C1365h;
import p014c.C1367j;

/* loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup {

    /* renamed from: c */
    final C0203f f964c;

    /* renamed from: f */
    private final ViewOnClickListenerC0204g f965f;

    /* renamed from: g */
    private final View f966g;

    /* renamed from: h */
    private final Drawable f967h;

    /* renamed from: i */
    final FrameLayout f968i;

    /* renamed from: j */
    private final ImageView f969j;

    /* renamed from: k */
    final FrameLayout f970k;

    /* renamed from: l */
    private final ImageView f971l;

    /* renamed from: m */
    private final int f972m;

    /* renamed from: n */
    AbstractC0662b f973n;

    /* renamed from: o */
    final DataSetObserver f974o;

    /* renamed from: p */
    private final ViewTreeObserver.OnGlobalLayoutListener f975p;

    /* renamed from: q */
    private ListPopupWindow f976q;

    /* renamed from: r */
    PopupWindow.OnDismissListener f977r;

    /* renamed from: s */
    boolean f978s;

    /* renamed from: t */
    int f979t;

    /* renamed from: u */
    private boolean f980u;

    /* renamed from: v */
    private int f981v;

    public static class InnerLayout extends LinearLayout {

        /* renamed from: c */
        private static final int[] f982c = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            C0312m2 m1331u = C0312m2.m1331u(context, attributeSet, f982c);
            setBackgroundDrawable(m1331u.m1339g(0));
            m1331u.m1352w();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$a */
    class C0198a extends DataSetObserver {
        C0198a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.f964c.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            ActivityChooserView.this.f964c.notifyDataSetInvalidated();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$b */
    class ViewTreeObserverOnGlobalLayoutListenerC0199b implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserverOnGlobalLayoutListenerC0199b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ActivityChooserView.this.m886b()) {
                if (!ActivityChooserView.this.isShown()) {
                    ActivityChooserView.this.getListPopupWindow().dismiss();
                    return;
                }
                ActivityChooserView.this.getListPopupWindow().mo660a();
                AbstractC0662b abstractC0662b = ActivityChooserView.this.f973n;
                if (abstractC0662b != null) {
                    abstractC0662b.m3547k(true);
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$c */
    class C0200c extends View.AccessibilityDelegate {
        C0200c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            C0634c0.m3407I0(accessibilityNodeInfo).m3449Z(true);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$d */
    class C0201d extends AbstractViewOnTouchListenerC0343u1 {
        C0201d(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0343u1
        /* renamed from: b */
        public InterfaceC0177p mo616b() {
            return ActivityChooserView.this.getListPopupWindow();
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0343u1
        /* renamed from: c */
        protected boolean mo617c() {
            ActivityChooserView.this.m887c();
            return true;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0343u1
        /* renamed from: d */
        protected boolean mo867d() {
            ActivityChooserView.this.m885a();
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$e */
    class C0202e extends DataSetObserver {
        C0202e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.m889e();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$f */
    private class C0203f extends BaseAdapter {

        /* renamed from: c */
        private int f988c = 4;

        /* renamed from: f */
        private boolean f989f;

        /* renamed from: g */
        private boolean f990g;

        /* renamed from: h */
        private boolean f991h;

        C0203f() {
        }

        /* renamed from: a */
        public int m890a() {
            throw null;
        }

        /* renamed from: b */
        public C0269c m891b() {
            return null;
        }

        /* renamed from: c */
        public ResolveInfo m892c() {
            throw null;
        }

        /* renamed from: d */
        public int m893d() {
            throw null;
        }

        /* renamed from: e */
        public boolean m894e() {
            return this.f989f;
        }

        /* renamed from: f */
        public void m895f(C0269c c0269c) {
            ActivityChooserView.this.f964c.m891b();
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            throw null;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i6) {
            int itemViewType = getItemViewType(i6);
            if (itemViewType == 0) {
                boolean z5 = this.f989f;
                throw null;
            }
            if (itemViewType == 1) {
                return null;
            }
            throw new IllegalArgumentException();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i6) {
            return i6;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i6) {
            return (this.f991h && i6 == getCount() - 1) ? 1 : 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i6, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i6);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                if (view != null && view.getId() == 1) {
                    return view;
                }
                View inflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(C1364g.abc_activity_chooser_view_list_item, viewGroup, false);
                inflate.setId(1);
                ((TextView) inflate.findViewById(C1363f.title)).setText(ActivityChooserView.this.getContext().getString(C1365h.abc_activity_chooser_view_see_all));
                return inflate;
            }
            if (view == null || view.getId() != C1363f.list_item) {
                view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(C1364g.abc_activity_chooser_view_list_item, viewGroup, false);
            }
            PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
            ImageView imageView = (ImageView) view.findViewById(C1363f.icon);
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i6);
            imageView.setImageDrawable(resolveInfo.loadIcon(packageManager));
            ((TextView) view.findViewById(C1363f.title)).setText(resolveInfo.loadLabel(packageManager));
            if (this.f989f && i6 == 0 && this.f990g) {
                view.setActivated(true);
            } else {
                view.setActivated(false);
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$g */
    private class ViewOnClickListenerC0204g implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        ViewOnClickListenerC0204g() {
        }

        /* renamed from: a */
        private void m896a() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.f977r;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.f970k) {
                activityChooserView.m885a();
                ActivityChooserView.this.f964c.m892c();
                ActivityChooserView.this.f964c.m891b();
                throw null;
            }
            if (view != activityChooserView.f968i) {
                throw new IllegalArgumentException();
            }
            activityChooserView.f978s = false;
            activityChooserView.m888d(activityChooserView.f979t);
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            m896a();
            AbstractC0662b abstractC0662b = ActivityChooserView.this.f973n;
            if (abstractC0662b != null) {
                abstractC0662b.m3547k(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
            int itemViewType = ((C0203f) adapterView.getAdapter()).getItemViewType(i6);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                ActivityChooserView.this.m888d(Integer.MAX_VALUE);
                return;
            }
            ActivityChooserView.this.m885a();
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (!activityChooserView.f978s) {
                activityChooserView.f964c.m894e();
                ActivityChooserView.this.f964c.m891b();
                throw null;
            }
            if (i6 <= 0) {
                return;
            }
            activityChooserView.f964c.m891b();
            throw null;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.f970k) {
                throw new IllegalArgumentException();
            }
            if (activityChooserView.f964c.getCount() > 0) {
                ActivityChooserView activityChooserView2 = ActivityChooserView.this;
                activityChooserView2.f978s = true;
                activityChooserView2.m888d(activityChooserView2.f979t);
            }
            return true;
        }
    }

    public ActivityChooserView(Context context) {
        this(context, null);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f974o = new C0198a();
        this.f975p = new ViewTreeObserverOnGlobalLayoutListenerC0199b();
        this.f979t = 4;
        int[] iArr = C1367j.ActivityChooserView;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i6, 0);
        C0664b1.m3634s0(this, context, iArr, attributeSet, obtainStyledAttributes, i6, 0);
        this.f979t = obtainStyledAttributes.getInt(C1367j.ActivityChooserView_initialActivityCount, 4);
        Drawable drawable = obtainStyledAttributes.getDrawable(C1367j.ActivityChooserView_expandActivityOverflowButtonDrawable);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(C1364g.abc_activity_chooser_view, (ViewGroup) this, true);
        ViewOnClickListenerC0204g viewOnClickListenerC0204g = new ViewOnClickListenerC0204g();
        this.f965f = viewOnClickListenerC0204g;
        View findViewById = findViewById(C1363f.activity_chooser_view_content);
        this.f966g = findViewById;
        this.f967h = findViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(C1363f.default_activity_button);
        this.f970k = frameLayout;
        frameLayout.setOnClickListener(viewOnClickListenerC0204g);
        frameLayout.setOnLongClickListener(viewOnClickListenerC0204g);
        int i7 = C1363f.image;
        this.f971l = (ImageView) frameLayout.findViewById(i7);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(C1363f.expand_activities_button);
        frameLayout2.setOnClickListener(viewOnClickListenerC0204g);
        frameLayout2.setAccessibilityDelegate(new C0200c());
        frameLayout2.setOnTouchListener(new C0201d(frameLayout2));
        this.f968i = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(i7);
        this.f969j = imageView;
        imageView.setImageDrawable(drawable);
        C0203f c0203f = new C0203f();
        this.f964c = c0203f;
        c0203f.registerDataSetObserver(new C0202e());
        Resources resources = context.getResources();
        this.f972m = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C1361d.abc_config_prefDialogWidth));
    }

    /* renamed from: a */
    public boolean m885a() {
        if (!m886b()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.f975p);
        return true;
    }

    /* renamed from: b */
    public boolean m886b() {
        return getListPopupWindow().mo661c();
    }

    /* renamed from: c */
    public boolean m887c() {
        if (m886b() || !this.f980u) {
            return false;
        }
        this.f978s = false;
        m888d(this.f979t);
        return true;
    }

    /* renamed from: d */
    void m888d(int i6) {
        this.f964c.m891b();
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    /* renamed from: e */
    void m889e() {
        View view;
        Drawable drawable;
        if (this.f964c.getCount() > 0) {
            this.f968i.setEnabled(true);
        } else {
            this.f968i.setEnabled(false);
        }
        int m890a = this.f964c.m890a();
        int m893d = this.f964c.m893d();
        if (m890a == 1 || (m890a > 1 && m893d > 0)) {
            this.f970k.setVisibility(0);
            ResolveInfo m892c = this.f964c.m892c();
            PackageManager packageManager = getContext().getPackageManager();
            this.f971l.setImageDrawable(m892c.loadIcon(packageManager));
            if (this.f981v != 0) {
                this.f970k.setContentDescription(getContext().getString(this.f981v, m892c.loadLabel(packageManager)));
            }
        } else {
            this.f970k.setVisibility(8);
        }
        if (this.f970k.getVisibility() == 0) {
            view = this.f966g;
            drawable = this.f967h;
        } else {
            view = this.f966g;
            drawable = null;
        }
        view.setBackgroundDrawable(drawable);
    }

    public C0269c getDataModel() {
        this.f964c.m891b();
        return null;
    }

    ListPopupWindow getListPopupWindow() {
        if (this.f976q == null) {
            ListPopupWindow listPopupWindow = new ListPopupWindow(getContext());
            this.f976q = listPopupWindow;
            listPopupWindow.mo926p(this.f964c);
            this.f976q.m958D(this);
            this.f976q.m964J(true);
            this.f976q.m966L(this.f965f);
            this.f976q.m965K(this.f965f);
        }
        return this.f976q;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f964c.m891b();
        this.f980u = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f964c.m891b();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f975p);
        }
        if (m886b()) {
            m885a();
        }
        this.f980u = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        this.f966g.layout(0, 0, i8 - i6, i9 - i7);
        if (m886b()) {
            return;
        }
        m885a();
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        View view = this.f966g;
        if (this.f970k.getVisibility() != 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i7), 1073741824);
        }
        measureChild(view, i6, i7);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(C0269c c0269c) {
        this.f964c.m895f(c0269c);
        if (m886b()) {
            m885a();
            m887c();
        }
    }

    public void setDefaultActionButtonContentDescription(int i6) {
        this.f981v = i6;
    }

    public void setExpandActivityOverflowButtonContentDescription(int i6) {
        this.f969j.setContentDescription(getContext().getString(i6));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f969j.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i6) {
        this.f979t = i6;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f977r = onDismissListener;
    }

    public void setProvider(AbstractC0662b abstractC0662b) {
        this.f973n = abstractC0662b;
    }
}
