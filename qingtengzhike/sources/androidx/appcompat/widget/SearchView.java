package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.InterfaceC0149c;
import androidx.core.view.C0664b1;
import androidx.customview.view.AbsSavedState;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p014c.C1358a;
import p014c.C1361d;
import p014c.C1363f;
import p014c.C1364g;
import p014c.C1365h;
import p014c.C1367j;
import p155x.AbstractC3461a;

/* loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements InterfaceC0149c {

    /* renamed from: r0 */
    static final C0249o f1169r0;

    /* renamed from: A */
    final ImageView f1170A;

    /* renamed from: B */
    private final View f1171B;

    /* renamed from: C */
    private C0250p f1172C;

    /* renamed from: D */
    private Rect f1173D;

    /* renamed from: E */
    private Rect f1174E;

    /* renamed from: F */
    private int[] f1175F;

    /* renamed from: G */
    private int[] f1176G;

    /* renamed from: H */
    private final ImageView f1177H;

    /* renamed from: I */
    private final Drawable f1178I;

    /* renamed from: J */
    private final int f1179J;

    /* renamed from: K */
    private final int f1180K;

    /* renamed from: L */
    private final Intent f1181L;

    /* renamed from: M */
    private final Intent f1182M;

    /* renamed from: N */
    private final CharSequence f1183N;

    /* renamed from: O */
    View.OnFocusChangeListener f1184O;

    /* renamed from: P */
    private View.OnClickListener f1185P;

    /* renamed from: Q */
    private boolean f1186Q;

    /* renamed from: R */
    private boolean f1187R;

    /* renamed from: S */
    AbstractC3461a f1188S;

    /* renamed from: T */
    private boolean f1189T;

    /* renamed from: U */
    private CharSequence f1190U;

    /* renamed from: V */
    private boolean f1191V;

    /* renamed from: W */
    private boolean f1192W;

    /* renamed from: a0 */
    private int f1193a0;

    /* renamed from: b0 */
    private boolean f1194b0;

    /* renamed from: c0 */
    private CharSequence f1195c0;

    /* renamed from: d0 */
    private CharSequence f1196d0;

    /* renamed from: e0 */
    private boolean f1197e0;

    /* renamed from: f0 */
    private int f1198f0;

    /* renamed from: g0 */
    SearchableInfo f1199g0;

    /* renamed from: h0 */
    private Bundle f1200h0;

    /* renamed from: i0 */
    private final Runnable f1201i0;

    /* renamed from: j0 */
    private Runnable f1202j0;

    /* renamed from: k0 */
    private final WeakHashMap<String, Drawable.ConstantState> f1203k0;

    /* renamed from: l0 */
    private final View.OnClickListener f1204l0;

    /* renamed from: m0 */
    View.OnKeyListener f1205m0;

    /* renamed from: n0 */
    private final TextView.OnEditorActionListener f1206n0;

    /* renamed from: o0 */
    private final AdapterView.OnItemClickListener f1207o0;

    /* renamed from: p0 */
    private final AdapterView.OnItemSelectedListener f1208p0;

    /* renamed from: q0 */
    private TextWatcher f1209q0;

    /* renamed from: t */
    final SearchAutoComplete f1210t;

    /* renamed from: u */
    private final View f1211u;

    /* renamed from: v */
    private final View f1212v;

    /* renamed from: w */
    private final View f1213w;

    /* renamed from: x */
    final ImageView f1214x;

    /* renamed from: y */
    final ImageView f1215y;

    /* renamed from: z */
    final ImageView f1216z;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0233a();

        /* renamed from: g */
        boolean f1217g;

        /* renamed from: androidx.appcompat.widget.SearchView$SavedState$a */
        class C0233a implements Parcelable.ClassLoaderCreator<SavedState> {
            C0233a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1217g = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f1217g + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeValue(Boolean.valueOf(this.f1217g));
        }
    }

    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* renamed from: i */
        private int f1218i;

        /* renamed from: j */
        private SearchView f1219j;

        /* renamed from: k */
        private boolean f1220k;

        /* renamed from: l */
        final Runnable f1221l;

        /* renamed from: androidx.appcompat.widget.SearchView$SearchAutoComplete$a */
        class RunnableC0234a implements Runnable {
            RunnableC0234a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.m1050d();
            }
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, C1358a.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i6) {
            super(context, attributeSet, i6);
            this.f1221l = new RunnableC0234a();
            this.f1218i = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i6 = configuration.screenWidthDp;
            int i7 = configuration.screenHeightDp;
            if (i6 >= 960 && i7 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i6 < 600) {
                return (i6 < 640 || i7 < 480) ? 160 : 192;
            }
            return 192;
        }

        /* renamed from: b */
        void m1048b() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f1169r0.m1056c(this);
                return;
            }
            C0245k.m1052b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        /* renamed from: c */
        boolean m1049c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        /* renamed from: d */
        void m1050d() {
            if (this.f1220k) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f1220k = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f1218i <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f1220k) {
                removeCallbacks(this.f1221l);
                post(this.f1221l);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z5, int i6, Rect rect) {
            super.onFocusChanged(z5, i6, rect);
            this.f1219j.m1041X();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i6, KeyEvent keyEvent) {
            if (i6 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f1219j.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i6, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z5) {
            super.onWindowFocusChanged(z5);
            if (z5 && this.f1219j.hasFocus() && getVisibility() == 0) {
                this.f1220k = true;
                if (SearchView.m1017K(getContext())) {
                    m1048b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        void setImeVisibility(boolean z5) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z5) {
                this.f1220k = false;
                removeCallbacks(this.f1221l);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f1220k = true;
                    return;
                }
                this.f1220k = false;
                removeCallbacks(this.f1221l);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f1219j = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i6) {
            super.setThreshold(i6);
            this.f1218i = i6;
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$a */
    class C0235a implements TextWatcher {
        C0235a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            SearchView.this.m1040W(charSequence);
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$b */
    class RunnableC0236b implements Runnable {
        RunnableC0236b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.m1043c0();
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$c */
    class RunnableC0237c implements Runnable {
        RunnableC0237c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3461a abstractC3461a = SearchView.this.f1188S;
            if (abstractC3461a instanceof ViewOnClickListenerC0288g2) {
                abstractC3461a.mo1254a(null);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$d */
    class ViewOnFocusChangeListenerC0238d implements View.OnFocusChangeListener {
        ViewOnFocusChangeListenerC0238d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z5) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f1184O;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z5);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$e */
    class ViewOnLayoutChangeListenerC0239e implements View.OnLayoutChangeListener {
        ViewOnLayoutChangeListenerC0239e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
            SearchView.this.m1044z();
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$f */
    class ViewOnClickListenerC0240f implements View.OnClickListener {
        ViewOnClickListenerC0240f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f1214x) {
                searchView.m1037T();
                return;
            }
            if (view == searchView.f1216z) {
                searchView.m1033P();
                return;
            }
            if (view == searchView.f1215y) {
                searchView.m1038U();
            } else if (view == searchView.f1170A) {
                searchView.m1042Y();
            } else if (view == searchView.f1210t) {
                searchView.m1030F();
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$g */
    class ViewOnKeyListenerC0241g implements View.OnKeyListener {
        ViewOnKeyListenerC0241g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i6, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f1199g0 == null) {
                return false;
            }
            if (searchView.f1210t.isPopupShowing() && SearchView.this.f1210t.getListSelection() != -1) {
                return SearchView.this.m1039V(view, i6, keyEvent);
            }
            if (SearchView.this.f1210t.m1049c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i6 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.m1032N(0, null, searchView2.f1210t.getText().toString());
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$h */
    class C0242h implements TextView.OnEditorActionListener {
        C0242h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
            SearchView.this.m1038U();
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$i */
    class C0243i implements AdapterView.OnItemClickListener {
        C0243i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
            SearchView.this.m1034Q(i6, 0, null);
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$j */
    class C0244j implements AdapterView.OnItemSelectedListener {
        C0244j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i6, long j6) {
            SearchView.this.m1035R(i6);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$k */
    static class C0245k {
        /* renamed from: a */
        static void m1051a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        /* renamed from: b */
        static void m1052b(SearchAutoComplete searchAutoComplete, int i6) {
            searchAutoComplete.setInputMethodMode(i6);
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$l */
    public interface InterfaceC0246l {
    }

    /* renamed from: androidx.appcompat.widget.SearchView$m */
    public interface InterfaceC0247m {
    }

    /* renamed from: androidx.appcompat.widget.SearchView$n */
    public interface InterfaceC0248n {
    }

    /* renamed from: androidx.appcompat.widget.SearchView$o */
    private static class C0249o {

        /* renamed from: a */
        private Method f1233a;

        /* renamed from: b */
        private Method f1234b;

        /* renamed from: c */
        private Method f1235c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        C0249o() {
            this.f1233a = null;
            this.f1234b = null;
            this.f1235c = null;
            m1053d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f1233a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f1234b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f1235c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        /* renamed from: d */
        private static void m1053d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        /* renamed from: a */
        void m1054a(AutoCompleteTextView autoCompleteTextView) {
            m1053d();
            Method method = this.f1234b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: b */
        void m1055b(AutoCompleteTextView autoCompleteTextView) {
            m1053d();
            Method method = this.f1233a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: c */
        void m1056c(AutoCompleteTextView autoCompleteTextView) {
            m1053d();
            Method method = this.f1235c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$p */
    private static class C0250p extends TouchDelegate {

        /* renamed from: a */
        private final View f1236a;

        /* renamed from: b */
        private final Rect f1237b;

        /* renamed from: c */
        private final Rect f1238c;

        /* renamed from: d */
        private final Rect f1239d;

        /* renamed from: e */
        private final int f1240e;

        /* renamed from: f */
        private boolean f1241f;

        public C0250p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f1240e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f1237b = new Rect();
            this.f1239d = new Rect();
            this.f1238c = new Rect();
            m1057a(rect, rect2);
            this.f1236a = view;
        }

        /* renamed from: a */
        public void m1057a(Rect rect, Rect rect2) {
            this.f1237b.set(rect);
            this.f1239d.set(rect);
            Rect rect3 = this.f1239d;
            int i6 = this.f1240e;
            rect3.inset(-i6, -i6);
            this.f1238c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z5;
            float f6;
            int i6;
            boolean z6;
            int x5 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z7 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z6 = this.f1241f;
                    if (z6 && !this.f1239d.contains(x5, y5)) {
                        z7 = z6;
                        z5 = false;
                    }
                } else {
                    if (action == 3) {
                        z6 = this.f1241f;
                        this.f1241f = false;
                    }
                    z5 = true;
                    z7 = false;
                }
                z7 = z6;
                z5 = true;
            } else {
                if (this.f1237b.contains(x5, y5)) {
                    this.f1241f = true;
                    z5 = true;
                }
                z5 = true;
                z7 = false;
            }
            if (!z7) {
                return false;
            }
            if (!z5 || this.f1238c.contains(x5, y5)) {
                Rect rect = this.f1238c;
                f6 = x5 - rect.left;
                i6 = y5 - rect.top;
            } else {
                f6 = this.f1236a.getWidth() / 2;
                i6 = this.f1236a.getHeight() / 2;
            }
            motionEvent.setLocation(f6, i6);
            return this.f1236a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f1169r0 = Build.VERSION.SDK_INT < 29 ? new C0249o() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1358a.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1173D = new Rect();
        this.f1174E = new Rect();
        this.f1175F = new int[2];
        this.f1176G = new int[2];
        this.f1201i0 = new RunnableC0236b();
        this.f1202j0 = new RunnableC0237c();
        this.f1203k0 = new WeakHashMap<>();
        ViewOnClickListenerC0240f viewOnClickListenerC0240f = new ViewOnClickListenerC0240f();
        this.f1204l0 = viewOnClickListenerC0240f;
        this.f1205m0 = new ViewOnKeyListenerC0241g();
        C0242h c0242h = new C0242h();
        this.f1206n0 = c0242h;
        C0243i c0243i = new C0243i();
        this.f1207o0 = c0243i;
        C0244j c0244j = new C0244j();
        this.f1208p0 = c0244j;
        this.f1209q0 = new C0235a();
        int[] iArr = C1367j.SearchView;
        C0312m2 m1332v = C0312m2.m1332v(context, attributeSet, iArr, i6, 0);
        C0664b1.m3634s0(this, context, iArr, attributeSet, m1332v.m1350r(), i6, 0);
        LayoutInflater.from(context).inflate(m1332v.m1346n(C1367j.SearchView_layout, C1364g.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(C1363f.search_src_text);
        this.f1210t = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f1211u = findViewById(C1363f.search_edit_frame);
        View findViewById = findViewById(C1363f.search_plate);
        this.f1212v = findViewById;
        View findViewById2 = findViewById(C1363f.submit_area);
        this.f1213w = findViewById2;
        ImageView imageView = (ImageView) findViewById(C1363f.search_button);
        this.f1214x = imageView;
        ImageView imageView2 = (ImageView) findViewById(C1363f.search_go_btn);
        this.f1215y = imageView2;
        ImageView imageView3 = (ImageView) findViewById(C1363f.search_close_btn);
        this.f1216z = imageView3;
        ImageView imageView4 = (ImageView) findViewById(C1363f.search_voice_btn);
        this.f1170A = imageView4;
        ImageView imageView5 = (ImageView) findViewById(C1363f.search_mag_icon);
        this.f1177H = imageView5;
        C0664b1.m3646y0(findViewById, m1332v.m1339g(C1367j.SearchView_queryBackground));
        C0664b1.m3646y0(findViewById2, m1332v.m1339g(C1367j.SearchView_submitBackground));
        int i7 = C1367j.SearchView_searchIcon;
        imageView.setImageDrawable(m1332v.m1339g(i7));
        imageView2.setImageDrawable(m1332v.m1339g(C1367j.SearchView_goIcon));
        imageView3.setImageDrawable(m1332v.m1339g(C1367j.SearchView_closeIcon));
        imageView4.setImageDrawable(m1332v.m1339g(C1367j.SearchView_voiceIcon));
        imageView5.setImageDrawable(m1332v.m1339g(i7));
        this.f1178I = m1332v.m1339g(C1367j.SearchView_searchHintIcon);
        C0328q2.m1423a(imageView, getResources().getString(C1365h.abc_searchview_description_search));
        this.f1179J = m1332v.m1346n(C1367j.SearchView_suggestionRowLayout, C1364g.abc_search_dropdown_item_icons_2line);
        this.f1180K = m1332v.m1346n(C1367j.SearchView_commitIcon, 0);
        imageView.setOnClickListener(viewOnClickListenerC0240f);
        imageView3.setOnClickListener(viewOnClickListenerC0240f);
        imageView2.setOnClickListener(viewOnClickListenerC0240f);
        imageView4.setOnClickListener(viewOnClickListenerC0240f);
        searchAutoComplete.setOnClickListener(viewOnClickListenerC0240f);
        searchAutoComplete.addTextChangedListener(this.f1209q0);
        searchAutoComplete.setOnEditorActionListener(c0242h);
        searchAutoComplete.setOnItemClickListener(c0243i);
        searchAutoComplete.setOnItemSelectedListener(c0244j);
        searchAutoComplete.setOnKeyListener(this.f1205m0);
        searchAutoComplete.setOnFocusChangeListener(new ViewOnFocusChangeListenerC0238d());
        setIconifiedByDefault(m1332v.m1333a(C1367j.SearchView_iconifiedByDefault, true));
        int m1338f = m1332v.m1338f(C1367j.SearchView_android_maxWidth, -1);
        if (m1338f != -1) {
            setMaxWidth(m1338f);
        }
        this.f1183N = m1332v.m1348p(C1367j.SearchView_defaultQueryHint);
        this.f1190U = m1332v.m1348p(C1367j.SearchView_queryHint);
        int m1343k = m1332v.m1343k(C1367j.SearchView_android_imeOptions, -1);
        if (m1343k != -1) {
            setImeOptions(m1343k);
        }
        int m1343k2 = m1332v.m1343k(C1367j.SearchView_android_inputType, -1);
        if (m1343k2 != -1) {
            setInputType(m1343k2);
        }
        setFocusable(m1332v.m1333a(C1367j.SearchView_android_focusable, true));
        m1332v.m1352w();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f1181L = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f1182M = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f1171B = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0239e());
        }
        m1028h0(this.f1186Q);
        m1024d0();
    }

    /* renamed from: A */
    private Intent m1009A(String str, Uri uri, String str2, String str3, int i6, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f1196d0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f1200h0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i6 != 0) {
            intent.putExtra("action_key", i6);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f1199g0.getSearchActivity());
        return intent;
    }

    /* renamed from: B */
    private Intent m1010B(Cursor cursor, int i6, String str) {
        int i7;
        String m1244n;
        try {
            String m1244n2 = ViewOnClickListenerC0288g2.m1244n(cursor, "suggest_intent_action");
            if (m1244n2 == null) {
                m1244n2 = this.f1199g0.getSuggestIntentAction();
            }
            if (m1244n2 == null) {
                m1244n2 = "android.intent.action.SEARCH";
            }
            String str2 = m1244n2;
            String m1244n3 = ViewOnClickListenerC0288g2.m1244n(cursor, "suggest_intent_data");
            if (m1244n3 == null) {
                m1244n3 = this.f1199g0.getSuggestIntentData();
            }
            if (m1244n3 != null && (m1244n = ViewOnClickListenerC0288g2.m1244n(cursor, "suggest_intent_data_id")) != null) {
                m1244n3 = m1244n3 + "/" + Uri.encode(m1244n);
            }
            return m1009A(str2, m1244n3 == null ? null : Uri.parse(m1244n3), ViewOnClickListenerC0288g2.m1244n(cursor, "suggest_intent_extra_data"), ViewOnClickListenerC0288g2.m1244n(cursor, "suggest_intent_query"), i6, str);
        } catch (RuntimeException e6) {
            try {
                i7 = cursor.getPosition();
            } catch (RuntimeException unused) {
                i7 = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + i7 + " returned exception.", e6);
            return null;
        }
    }

    /* renamed from: C */
    private Intent m1011C(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1200h0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    /* renamed from: D */
    private Intent m1012D(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    /* renamed from: E */
    private void m1013E() {
        this.f1210t.dismissDropDown();
    }

    /* renamed from: G */
    private void m1014G(View view, Rect rect) {
        view.getLocationInWindow(this.f1175F);
        getLocationInWindow(this.f1176G);
        int[] iArr = this.f1175F;
        int i6 = iArr[1];
        int[] iArr2 = this.f1176G;
        int i7 = i6 - iArr2[1];
        int i8 = iArr[0] - iArr2[0];
        rect.set(i8, i7, view.getWidth() + i8, view.getHeight() + i7);
    }

    /* renamed from: H */
    private CharSequence m1015H(CharSequence charSequence) {
        if (!this.f1186Q || this.f1178I == null) {
            return charSequence;
        }
        int textSize = (int) (this.f1210t.getTextSize() * 1.25d);
        this.f1178I.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f1178I), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    /* renamed from: I */
    private boolean m1016I() {
        SearchableInfo searchableInfo = this.f1199g0;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        Intent intent = this.f1199g0.getVoiceSearchLaunchWebSearch() ? this.f1181L : this.f1199g0.getVoiceSearchLaunchRecognizer() ? this.f1182M : null;
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    /* renamed from: K */
    static boolean m1017K(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    /* renamed from: L */
    private boolean m1018L() {
        return (this.f1189T || this.f1194b0) && !m1031J();
    }

    /* renamed from: M */
    private void m1019M(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e6) {
            Log.e("SearchView", "Failed launch activity: " + intent, e6);
        }
    }

    /* renamed from: O */
    private boolean m1020O(int i6, int i7, String str) {
        Cursor mo17069b = this.f1188S.mo17069b();
        if (mo17069b == null || !mo17069b.moveToPosition(i6)) {
            return false;
        }
        m1019M(m1010B(mo17069b, i7, str));
        return true;
    }

    /* renamed from: Z */
    private void m1021Z() {
        post(this.f1201i0);
    }

    /* renamed from: a0 */
    private void m1022a0(int i6) {
        CharSequence convertToString;
        Editable text = this.f1210t.getText();
        Cursor mo17069b = this.f1188S.mo17069b();
        if (mo17069b == null) {
            return;
        }
        if (!mo17069b.moveToPosition(i6) || (convertToString = this.f1188S.convertToString(mo17069b)) == null) {
            setQuery(text);
        } else {
            setQuery(convertToString);
        }
    }

    /* renamed from: b0 */
    private void m1023b0() {
        boolean z5 = true;
        boolean z6 = !TextUtils.isEmpty(this.f1210t.getText());
        if (!z6 && (!this.f1186Q || this.f1197e0)) {
            z5 = false;
        }
        this.f1216z.setVisibility(z5 ? 0 : 8);
        Drawable drawable = this.f1216z.getDrawable();
        if (drawable != null) {
            drawable.setState(z6 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    /* renamed from: d0 */
    private void m1024d0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f1210t;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(m1015H(queryHint));
    }

    /* renamed from: e0 */
    private void m1025e0() {
        this.f1210t.setThreshold(this.f1199g0.getSuggestThreshold());
        this.f1210t.setImeOptions(this.f1199g0.getImeOptions());
        int inputType = this.f1199g0.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f1199g0.getSuggestAuthority() != null) {
                inputType = inputType | 65536 | 524288;
            }
        }
        this.f1210t.setInputType(inputType);
        AbstractC3461a abstractC3461a = this.f1188S;
        if (abstractC3461a != null) {
            abstractC3461a.mo1254a(null);
        }
        if (this.f1199g0.getSuggestAuthority() != null) {
            ViewOnClickListenerC0288g2 viewOnClickListenerC0288g2 = new ViewOnClickListenerC0288g2(getContext(), this, this.f1199g0, this.f1203k0);
            this.f1188S = viewOnClickListenerC0288g2;
            this.f1210t.setAdapter(viewOnClickListenerC0288g2);
            ((ViewOnClickListenerC0288g2) this.f1188S).m1260w(this.f1191V ? 2 : 1);
        }
    }

    /* renamed from: f0 */
    private void m1026f0() {
        this.f1213w.setVisibility((m1018L() && (this.f1215y.getVisibility() == 0 || this.f1170A.getVisibility() == 0)) ? 0 : 8);
    }

    /* renamed from: g0 */
    private void m1027g0(boolean z5) {
        this.f1215y.setVisibility((this.f1189T && m1018L() && hasFocus() && (z5 || !this.f1194b0)) ? 0 : 8);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(C1361d.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(C1361d.abc_search_view_preferred_width);
    }

    /* renamed from: h0 */
    private void m1028h0(boolean z5) {
        this.f1187R = z5;
        int i6 = z5 ? 0 : 8;
        boolean z6 = !TextUtils.isEmpty(this.f1210t.getText());
        this.f1214x.setVisibility(i6);
        m1027g0(z6);
        this.f1211u.setVisibility(z5 ? 8 : 0);
        this.f1177H.setVisibility((this.f1177H.getDrawable() == null || this.f1186Q) ? 8 : 0);
        m1023b0();
        m1029i0(!z6);
        m1026f0();
    }

    /* renamed from: i0 */
    private void m1029i0(boolean z5) {
        int i6 = 8;
        if (this.f1194b0 && !m1031J() && z5) {
            this.f1215y.setVisibility(8);
            i6 = 0;
        }
        this.f1170A.setVisibility(i6);
    }

    private void setQuery(CharSequence charSequence) {
        this.f1210t.setText(charSequence);
        this.f1210t.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* renamed from: F */
    void m1030F() {
        if (Build.VERSION.SDK_INT >= 29) {
            C0245k.m1051a(this.f1210t);
            return;
        }
        C0249o c0249o = f1169r0;
        c0249o.m1055b(this.f1210t);
        c0249o.m1054a(this.f1210t);
    }

    /* renamed from: J */
    public boolean m1031J() {
        return this.f1187R;
    }

    /* renamed from: N */
    void m1032N(int i6, String str, String str2) {
        getContext().startActivity(m1009A("android.intent.action.SEARCH", null, null, str2, i6, str));
    }

    /* renamed from: P */
    void m1033P() {
        if (!TextUtils.isEmpty(this.f1210t.getText())) {
            this.f1210t.setText("");
            this.f1210t.requestFocus();
            this.f1210t.setImeVisibility(true);
        } else if (this.f1186Q) {
            clearFocus();
            m1028h0(true);
        }
    }

    /* renamed from: Q */
    boolean m1034Q(int i6, int i7, String str) {
        m1020O(i6, 0, null);
        this.f1210t.setImeVisibility(false);
        m1013E();
        return true;
    }

    /* renamed from: R */
    boolean m1035R(int i6) {
        m1022a0(i6);
        return true;
    }

    /* renamed from: S */
    protected void m1036S(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* renamed from: T */
    void m1037T() {
        m1028h0(false);
        this.f1210t.requestFocus();
        this.f1210t.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f1185P;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* renamed from: U */
    void m1038U() {
        Editable text = this.f1210t.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f1199g0 != null) {
            m1032N(0, null, text.toString());
        }
        this.f1210t.setImeVisibility(false);
        m1013E();
    }

    /* renamed from: V */
    boolean m1039V(View view, int i6, KeyEvent keyEvent) {
        if (this.f1199g0 != null && this.f1188S != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i6 == 66 || i6 == 84 || i6 == 61) {
                return m1034Q(this.f1210t.getListSelection(), 0, null);
            }
            if (i6 == 21 || i6 == 22) {
                this.f1210t.setSelection(i6 == 21 ? 0 : this.f1210t.length());
                this.f1210t.setListSelection(0);
                this.f1210t.clearListSelection();
                this.f1210t.m1048b();
                return true;
            }
            if (i6 == 19) {
                this.f1210t.getListSelection();
                return false;
            }
        }
        return false;
    }

    /* renamed from: W */
    void m1040W(CharSequence charSequence) {
        Editable text = this.f1210t.getText();
        this.f1196d0 = text;
        boolean z5 = !TextUtils.isEmpty(text);
        m1027g0(z5);
        m1029i0(!z5);
        m1023b0();
        m1026f0();
        this.f1195c0 = charSequence.toString();
    }

    /* renamed from: X */
    void m1041X() {
        m1028h0(m1031J());
        m1021Z();
        if (this.f1210t.hasFocus()) {
            m1030F();
        }
    }

    /* renamed from: Y */
    void m1042Y() {
        Intent m1011C;
        SearchableInfo searchableInfo = this.f1199g0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                m1011C = m1012D(this.f1181L, searchableInfo);
            } else if (!searchableInfo.getVoiceSearchLaunchRecognizer()) {
                return;
            } else {
                m1011C = m1011C(this.f1182M, searchableInfo);
            }
            getContext().startActivity(m1011C);
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    /* renamed from: c0 */
    void m1043c0() {
        int[] iArr = this.f1210t.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f1212v.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f1213w.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f1192W = true;
        super.clearFocus();
        this.f1210t.clearFocus();
        this.f1210t.setImeVisibility(false);
        this.f1192W = false;
    }

    public int getImeOptions() {
        return this.f1210t.getImeOptions();
    }

    public int getInputType() {
        return this.f1210t.getInputType();
    }

    public int getMaxWidth() {
        return this.f1193a0;
    }

    public CharSequence getQuery() {
        return this.f1210t.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f1190U;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f1199g0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f1183N : getContext().getText(this.f1199g0.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.f1180K;
    }

    int getSuggestionRowLayout() {
        return this.f1179J;
    }

    public AbstractC3461a getSuggestionsAdapter() {
        return this.f1188S;
    }

    @Override // androidx.appcompat.view.InterfaceC0149c
    public void onActionViewCollapsed() {
        setQuery("", false);
        clearFocus();
        m1028h0(true);
        this.f1210t.setImeOptions(this.f1198f0);
        this.f1197e0 = false;
    }

    @Override // androidx.appcompat.view.InterfaceC0149c
    public void onActionViewExpanded() {
        if (this.f1197e0) {
            return;
        }
        this.f1197e0 = true;
        int imeOptions = this.f1210t.getImeOptions();
        this.f1198f0 = imeOptions;
        this.f1210t.setImeOptions(imeOptions | 33554432);
        this.f1210t.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f1201i0);
        post(this.f1202j0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (z5) {
            m1014G(this.f1210t, this.f1173D);
            Rect rect = this.f1174E;
            Rect rect2 = this.f1173D;
            rect.set(rect2.left, 0, rect2.right, i9 - i7);
            C0250p c0250p = this.f1172C;
            if (c0250p != null) {
                c0250p.m1057a(this.f1174E, this.f1173D);
                return;
            }
            C0250p c0250p2 = new C0250p(this.f1174E, this.f1173D, this.f1210t);
            this.f1172C = c0250p2;
            setTouchDelegate(c0250p2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        if (r0 <= 0) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r4, int r5) {
        /*
            r3 = this;
            boolean r0 = r3.m1031J()
            if (r0 == 0) goto La
            super.onMeasure(r4, r5)
            return
        La:
            int r0 = android.view.View.MeasureSpec.getMode(r4)
            int r4 = android.view.View.MeasureSpec.getSize(r4)
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 == r1) goto L2c
            if (r0 == 0) goto L22
            if (r0 == r2) goto L1d
            goto L39
        L1d:
            int r0 = r3.f1193a0
            if (r0 <= 0) goto L39
            goto L30
        L22:
            int r4 = r3.f1193a0
            if (r4 <= 0) goto L27
            goto L39
        L27:
            int r4 = r3.getPreferredWidth()
            goto L39
        L2c:
            int r0 = r3.f1193a0
            if (r0 <= 0) goto L31
        L30:
            goto L35
        L31:
            int r0 = r3.getPreferredWidth()
        L35:
            int r4 = java.lang.Math.min(r0, r4)
        L39:
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            if (r0 == r1) goto L4b
            if (r0 == 0) goto L46
            goto L53
        L46:
            int r5 = r3.getPreferredHeight()
            goto L53
        L4b:
            int r0 = r3.getPreferredHeight()
            int r5 = java.lang.Math.min(r0, r5)
        L53:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r2)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r2)
            super.onMeasure(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.onMeasure(int, int):void");
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m4322f());
        m1028h0(savedState.f1217g);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1217g = m1031J();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z5) {
        super.onWindowFocusChanged(z5);
        m1021Z();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i6, Rect rect) {
        if (this.f1192W || !isFocusable()) {
            return false;
        }
        if (m1031J()) {
            return super.requestFocus(i6, rect);
        }
        boolean requestFocus = this.f1210t.requestFocus(i6, rect);
        if (requestFocus) {
            m1028h0(false);
        }
        return requestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f1200h0 = bundle;
    }

    public void setIconified(boolean z5) {
        if (z5) {
            m1033P();
        } else {
            m1037T();
        }
    }

    public void setIconifiedByDefault(boolean z5) {
        if (this.f1186Q == z5) {
            return;
        }
        this.f1186Q = z5;
        m1028h0(z5);
        m1024d0();
    }

    public void setImeOptions(int i6) {
        this.f1210t.setImeOptions(i6);
    }

    public void setInputType(int i6) {
        this.f1210t.setInputType(i6);
    }

    public void setMaxWidth(int i6) {
        this.f1193a0 = i6;
        requestLayout();
    }

    public void setOnCloseListener(InterfaceC0246l interfaceC0246l) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f1184O = onFocusChangeListener;
    }

    public void setOnQueryTextListener(InterfaceC0247m interfaceC0247m) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f1185P = onClickListener;
    }

    public void setOnSuggestionListener(InterfaceC0248n interfaceC0248n) {
    }

    public void setQuery(CharSequence charSequence, boolean z5) {
        this.f1210t.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f1210t;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f1196d0 = charSequence;
        }
        if (!z5 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        m1038U();
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f1190U = charSequence;
        m1024d0();
    }

    public void setQueryRefinementEnabled(boolean z5) {
        this.f1191V = z5;
        AbstractC3461a abstractC3461a = this.f1188S;
        if (abstractC3461a instanceof ViewOnClickListenerC0288g2) {
            ((ViewOnClickListenerC0288g2) abstractC3461a).m1260w(z5 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f1199g0 = searchableInfo;
        if (searchableInfo != null) {
            m1025e0();
            m1024d0();
        }
        boolean m1016I = m1016I();
        this.f1194b0 = m1016I;
        if (m1016I) {
            this.f1210t.setPrivateImeOptions("nm");
        }
        m1028h0(m1031J());
    }

    public void setSubmitButtonEnabled(boolean z5) {
        this.f1189T = z5;
        m1028h0(m1031J());
    }

    public void setSuggestionsAdapter(AbstractC3461a abstractC3461a) {
        this.f1188S = abstractC3461a;
        this.f1210t.setAdapter(abstractC3461a);
    }

    /* renamed from: z */
    void m1044z() {
        if (this.f1171B.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f1212v.getPaddingLeft();
            Rect rect = new Rect();
            boolean m1512b = C0352w2.m1512b(this);
            int dimensionPixelSize = this.f1186Q ? resources.getDimensionPixelSize(C1361d.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(C1361d.abc_dropdownitem_text_padding_left) : 0;
            this.f1210t.getDropDownBackground().getPadding(rect);
            int i6 = rect.left;
            this.f1210t.setDropDownHorizontalOffset(m1512b ? -i6 : paddingLeft - (i6 + dimensionPixelSize));
            this.f1210t.setDropDownWidth((((this.f1171B.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }
}
