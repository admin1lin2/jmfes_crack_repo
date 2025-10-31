package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.content.C0502a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p137u.InterfaceMenuC3369a;

/* renamed from: androidx.appcompat.view.menu.g */
/* loaded from: classes.dex */
public class C0168g implements InterfaceMenuC3369a {

    /* renamed from: A */
    private static final int[] f741A = {1, 4, 5, 3, 2, 0};

    /* renamed from: a */
    private final Context f742a;

    /* renamed from: b */
    private final Resources f743b;

    /* renamed from: c */
    private boolean f744c;

    /* renamed from: d */
    private boolean f745d;

    /* renamed from: e */
    private a f746e;

    /* renamed from: m */
    private ContextMenu.ContextMenuInfo f754m;

    /* renamed from: n */
    CharSequence f755n;

    /* renamed from: o */
    Drawable f756o;

    /* renamed from: p */
    View f757p;

    /* renamed from: x */
    private C0170i f765x;

    /* renamed from: z */
    private boolean f767z;

    /* renamed from: l */
    private int f753l = 0;

    /* renamed from: q */
    private boolean f758q = false;

    /* renamed from: r */
    private boolean f759r = false;

    /* renamed from: s */
    private boolean f760s = false;

    /* renamed from: t */
    private boolean f761t = false;

    /* renamed from: u */
    private boolean f762u = false;

    /* renamed from: v */
    private ArrayList<C0170i> f763v = new ArrayList<>();

    /* renamed from: w */
    private CopyOnWriteArrayList<WeakReference<InterfaceC0174m>> f764w = new CopyOnWriteArrayList<>();

    /* renamed from: y */
    private boolean f766y = false;

    /* renamed from: f */
    private ArrayList<C0170i> f747f = new ArrayList<>();

    /* renamed from: g */
    private ArrayList<C0170i> f748g = new ArrayList<>();

    /* renamed from: h */
    private boolean f749h = true;

    /* renamed from: i */
    private ArrayList<C0170i> f750i = new ArrayList<>();

    /* renamed from: j */
    private ArrayList<C0170i> f751j = new ArrayList<>();

    /* renamed from: k */
    private boolean f752k = true;

    /* renamed from: androidx.appcompat.view.menu.g$a */
    public interface a {
        /* renamed from: a */
        boolean mo376a(C0168g c0168g, MenuItem menuItem);

        /* renamed from: b */
        void mo377b(C0168g c0168g);
    }

    /* renamed from: androidx.appcompat.view.menu.g$b */
    public interface b {
        /* renamed from: a */
        boolean mo619a(C0170i c0170i);
    }

    public C0168g(Context context) {
        this.f742a = context;
        this.f743b = context.getResources();
        m691f0(true);
    }

    /* renamed from: D */
    private static int m688D(int i6) {
        int i7 = ((-65536) & i6) >> 16;
        if (i7 >= 0) {
            int[] iArr = f741A;
            if (i7 < iArr.length) {
                return (i6 & 65535) | (iArr[i7] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* renamed from: P */
    private void m689P(int i6, boolean z5) {
        if (i6 < 0 || i6 >= this.f747f.size()) {
            return;
        }
        this.f747f.remove(i6);
        if (z5) {
            mo709M(true);
        }
    }

    /* renamed from: a0 */
    private void m690a0(int i6, CharSequence charSequence, int i7, Drawable drawable, View view) {
        Resources m701E = m701E();
        if (view != null) {
            this.f757p = view;
            this.f755n = null;
            this.f756o = null;
        } else {
            if (i6 > 0) {
                this.f755n = m701E.getText(i6);
            } else if (charSequence != null) {
                this.f755n = charSequence;
            }
            if (i7 > 0) {
                this.f756o = C0502a.m2899d(m744w(), i7);
            } else if (drawable != null) {
                this.f756o = drawable;
            }
            this.f757p = null;
        }
        mo709M(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if (androidx.core.view.C0780w2.m4094e(android.view.ViewConfiguration.get(r2.f742a), r2.f742a) != false) goto L9;
     */
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m691f0(boolean r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1c
            android.content.res.Resources r3 = r2.f743b
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.keyboard
            r0 = 1
            if (r3 == r0) goto L1c
            android.content.Context r3 = r2.f742a
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            android.content.Context r1 = r2.f742a
            boolean r3 = androidx.core.view.C0780w2.m4094e(r3, r1)
            if (r3 == 0) goto L1c
            goto L1d
        L1c:
            r0 = 0
        L1d:
            r2.f745d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.C0168g.m691f0(boolean):void");
    }

    /* renamed from: g */
    private C0170i m692g(int i6, int i7, int i8, int i9, CharSequence charSequence, int i10) {
        return new C0170i(this, i6, i7, i8, i9, charSequence, i10);
    }

    /* renamed from: i */
    private void m693i(boolean z5) {
        if (this.f764w.isEmpty()) {
            return;
        }
        m734h0();
        Iterator<WeakReference<InterfaceC0174m>> it = this.f764w.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC0174m> next = it.next();
            InterfaceC0174m interfaceC0174m = next.get();
            if (interfaceC0174m == null) {
                this.f764w.remove(next);
            } else {
                interfaceC0174m.mo636g(z5);
            }
        }
        m732g0();
    }

    /* renamed from: j */
    private void m694j(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || this.f764w.isEmpty()) {
            return;
        }
        Iterator<WeakReference<InterfaceC0174m>> it = this.f764w.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC0174m> next = it.next();
            InterfaceC0174m interfaceC0174m = next.get();
            if (interfaceC0174m == null) {
                this.f764w.remove(next);
            } else {
                int id = interfaceC0174m.getId();
                if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                    interfaceC0174m.mo662e(parcelable);
                }
            }
        }
    }

    /* renamed from: k */
    private void m695k(Bundle bundle) {
        Parcelable mo665j;
        if (this.f764w.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        Iterator<WeakReference<InterfaceC0174m>> it = this.f764w.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC0174m> next = it.next();
            InterfaceC0174m interfaceC0174m = next.get();
            if (interfaceC0174m == null) {
                this.f764w.remove(next);
            } else {
                int id = interfaceC0174m.getId();
                if (id > 0 && (mo665j = interfaceC0174m.mo665j()) != null) {
                    sparseArray.put(id, mo665j);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    /* renamed from: l */
    private boolean m696l(SubMenuC0179r subMenuC0179r, InterfaceC0174m interfaceC0174m) {
        if (this.f764w.isEmpty()) {
            return false;
        }
        boolean mo635f = interfaceC0174m != null ? interfaceC0174m.mo635f(subMenuC0179r) : false;
        Iterator<WeakReference<InterfaceC0174m>> it = this.f764w.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC0174m> next = it.next();
            InterfaceC0174m interfaceC0174m2 = next.get();
            if (interfaceC0174m2 == null) {
                this.f764w.remove(next);
            } else if (!mo635f) {
                mo635f = interfaceC0174m2.mo635f(subMenuC0179r);
            }
        }
        return mo635f;
    }

    /* renamed from: p */
    private static int m697p(ArrayList<C0170i> arrayList, int i6) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).m755f() <= i6) {
                return size + 1;
            }
        }
        return 0;
    }

    /* renamed from: A */
    public View m698A() {
        return this.f757p;
    }

    /* renamed from: B */
    public ArrayList<C0170i> m699B() {
        m741t();
        return this.f751j;
    }

    /* renamed from: C */
    boolean m700C() {
        return this.f761t;
    }

    /* renamed from: E */
    Resources m701E() {
        return this.f743b;
    }

    /* renamed from: F */
    public C0168g mo702F() {
        return this;
    }

    /* renamed from: G */
    public ArrayList<C0170i> m703G() {
        if (!this.f749h) {
            return this.f748g;
        }
        this.f748g.clear();
        int size = this.f747f.size();
        for (int i6 = 0; i6 < size; i6++) {
            C0170i c0170i = this.f747f.get(i6);
            if (c0170i.isVisible()) {
                this.f748g.add(c0170i);
            }
        }
        this.f749h = false;
        this.f752k = true;
        return this.f748g;
    }

    /* renamed from: H */
    public boolean mo704H() {
        return this.f766y;
    }

    /* renamed from: I */
    boolean mo705I() {
        return this.f744c;
    }

    /* renamed from: J */
    public boolean mo706J() {
        return this.f745d;
    }

    /* renamed from: K */
    void m707K(C0170i c0170i) {
        this.f752k = true;
        mo709M(true);
    }

    /* renamed from: L */
    void m708L(C0170i c0170i) {
        this.f749h = true;
        mo709M(true);
    }

    /* renamed from: M */
    public void mo709M(boolean z5) {
        if (this.f758q) {
            this.f759r = true;
            if (z5) {
                this.f760s = true;
                return;
            }
            return;
        }
        if (z5) {
            this.f749h = true;
            this.f752k = true;
        }
        m693i(z5);
    }

    /* renamed from: N */
    public boolean m710N(MenuItem menuItem, int i6) {
        return m711O(menuItem, null, i6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if (r1 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        m729e(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if ((r9 & 1) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0068, code lost:
    
        if (r1 == false) goto L17;
     */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m711O(android.view.MenuItem r7, androidx.appcompat.view.menu.InterfaceC0174m r8, int r9) {
        /*
            r6 = this;
            androidx.appcompat.view.menu.i r7 = (androidx.appcompat.view.menu.C0170i) r7
            r0 = 0
            if (r7 == 0) goto L6c
            boolean r1 = r7.isEnabled()
            if (r1 != 0) goto Lc
            goto L6c
        Lc:
            boolean r1 = r7.m760k()
            androidx.core.view.b r2 = r7.mo628b()
            r3 = 1
            if (r2 == 0) goto L1f
            boolean r4 = r2.mo777a()
            if (r4 == 0) goto L1f
            r4 = 1
            goto L20
        L1f:
            r4 = 0
        L20:
            boolean r5 = r7.m759j()
            if (r5 == 0) goto L31
            boolean r7 = r7.expandActionView()
            r1 = r1 | r7
            if (r1 == 0) goto L6b
        L2d:
            r6.m729e(r3)
            goto L6b
        L31:
            boolean r5 = r7.hasSubMenu()
            if (r5 != 0) goto L3f
            if (r4 == 0) goto L3a
            goto L3f
        L3a:
            r7 = r9 & 1
            if (r7 != 0) goto L6b
            goto L2d
        L3f:
            r9 = r9 & 4
            if (r9 != 0) goto L46
            r6.m729e(r0)
        L46:
            boolean r9 = r7.hasSubMenu()
            if (r9 != 0) goto L58
            androidx.appcompat.view.menu.r r9 = new androidx.appcompat.view.menu.r
            android.content.Context r0 = r6.m744w()
            r9.<init>(r0, r6, r7)
            r7.m773x(r9)
        L58:
            android.view.SubMenu r7 = r7.getSubMenu()
            androidx.appcompat.view.menu.r r7 = (androidx.appcompat.view.menu.SubMenuC0179r) r7
            if (r4 == 0) goto L63
            r2.mo780f(r7)
        L63:
            boolean r7 = r6.m696l(r7, r8)
            r1 = r1 | r7
            if (r1 != 0) goto L6b
            goto L2d
        L6b:
            return r1
        L6c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.C0168g.m711O(android.view.MenuItem, androidx.appcompat.view.menu.m, int):boolean");
    }

    /* renamed from: Q */
    public void m712Q(InterfaceC0174m interfaceC0174m) {
        Iterator<WeakReference<InterfaceC0174m>> it = this.f764w.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC0174m> next = it.next();
            InterfaceC0174m interfaceC0174m2 = next.get();
            if (interfaceC0174m2 == null || interfaceC0174m2 == interfaceC0174m) {
                this.f764w.remove(next);
            }
        }
    }

    /* renamed from: R */
    public void m713R(Bundle bundle) {
        MenuItem findItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo743v());
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = getItem(i6);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC0179r) item.getSubMenu()).m713R(bundle);
            }
        }
        int i7 = bundle.getInt("android:menu:expandedactionview");
        if (i7 <= 0 || (findItem = findItem(i7)) == null) {
            return;
        }
        findItem.expandActionView();
    }

    /* renamed from: S */
    public void m714S(Bundle bundle) {
        m694j(bundle);
    }

    /* renamed from: T */
    public void m715T(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = getItem(i6);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC0179r) item.getSubMenu()).m715T(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo743v(), sparseArray);
        }
    }

    /* renamed from: U */
    public void m716U(Bundle bundle) {
        m695k(bundle);
    }

    /* renamed from: V */
    public void mo717V(a aVar) {
        this.f746e = aVar;
    }

    /* renamed from: W */
    public C0168g m718W(int i6) {
        this.f753l = i6;
        return this;
    }

    /* renamed from: X */
    void m719X(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f747f.size();
        m734h0();
        for (int i6 = 0; i6 < size; i6++) {
            C0170i c0170i = this.f747f.get(i6);
            if (c0170i.getGroupId() == groupId && c0170i.m762m() && c0170i.isCheckable()) {
                c0170i.m768s(c0170i == menuItem);
            }
        }
        m732g0();
    }

    /* renamed from: Y */
    protected C0168g m720Y(int i6) {
        m690a0(0, null, i6, null, null);
        return this;
    }

    /* renamed from: Z */
    protected C0168g m721Z(Drawable drawable) {
        m690a0(0, null, 0, drawable, null);
        return this;
    }

    /* renamed from: a */
    protected MenuItem mo722a(int i6, int i7, int i8, CharSequence charSequence) {
        int m688D = m688D(i8);
        C0170i m692g = m692g(i6, i7, i8, m688D, charSequence, this.f753l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f754m;
        if (contextMenuInfo != null) {
            m692g.m771v(contextMenuInfo);
        }
        ArrayList<C0170i> arrayList = this.f747f;
        arrayList.add(m697p(arrayList, m688D), m692g);
        mo709M(true);
        return m692g;
    }

    @Override // android.view.Menu
    public MenuItem add(int i6) {
        return mo722a(0, 0, 0, this.f743b.getString(i6));
    }

    @Override // android.view.Menu
    public MenuItem add(int i6, int i7, int i8, int i9) {
        return mo722a(i6, i7, i8, this.f743b.getString(i9));
    }

    @Override // android.view.Menu
    public MenuItem add(int i6, int i7, int i8, CharSequence charSequence) {
        return mo722a(i6, i7, i8, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return mo722a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i6, int i7, int i8, ComponentName componentName, Intent[] intentArr, Intent intent, int i9, MenuItem[] menuItemArr) {
        int i10;
        PackageManager packageManager = this.f742a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i9 & 1) == 0) {
            removeGroup(i6);
        }
        for (int i11 = 0; i11 < size; i11++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i11);
            int i12 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i12 < 0 ? intent : intentArr[i12]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i6, i7, i8, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i10 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i10] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6) {
        return addSubMenu(0, 0, 0, this.f743b.getString(i6));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, int i9) {
        return addSubMenu(i6, i7, i8, this.f743b.getString(i9));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, CharSequence charSequence) {
        C0170i c0170i = (C0170i) mo722a(i6, i7, i8, charSequence);
        SubMenuC0179r subMenuC0179r = new SubMenuC0179r(this.f742a, this, c0170i);
        c0170i.m773x(subMenuC0179r);
        return subMenuC0179r;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* renamed from: b */
    public void m723b(InterfaceC0174m interfaceC0174m) {
        m725c(interfaceC0174m, this.f742a);
    }

    /* renamed from: b0 */
    protected C0168g m724b0(int i6) {
        m690a0(i6, null, 0, null, null);
        return this;
    }

    /* renamed from: c */
    public void m725c(InterfaceC0174m interfaceC0174m, Context context) {
        this.f764w.add(new WeakReference<>(interfaceC0174m));
        interfaceC0174m.mo634d(context, this);
        this.f752k = true;
    }

    /* renamed from: c0 */
    protected C0168g m726c0(CharSequence charSequence) {
        m690a0(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public void clear() {
        C0170i c0170i = this.f765x;
        if (c0170i != null) {
            mo731f(c0170i);
        }
        this.f747f.clear();
        mo709M(true);
    }

    public void clearHeader() {
        this.f756o = null;
        this.f755n = null;
        this.f757p = null;
        mo709M(false);
    }

    @Override // android.view.Menu
    public void close() {
        m729e(true);
    }

    /* renamed from: d */
    public void m727d() {
        a aVar = this.f746e;
        if (aVar != null) {
            aVar.mo377b(this);
        }
    }

    /* renamed from: d0 */
    protected C0168g m728d0(View view) {
        m690a0(0, null, 0, null, view);
        return this;
    }

    /* renamed from: e */
    public final void m729e(boolean z5) {
        if (this.f762u) {
            return;
        }
        this.f762u = true;
        Iterator<WeakReference<InterfaceC0174m>> it = this.f764w.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC0174m> next = it.next();
            InterfaceC0174m interfaceC0174m = next.get();
            if (interfaceC0174m == null) {
                this.f764w.remove(next);
            } else {
                interfaceC0174m.mo632b(this, z5);
            }
        }
        this.f762u = false;
    }

    /* renamed from: e0 */
    public void m730e0(boolean z5) {
        this.f767z = z5;
    }

    /* renamed from: f */
    public boolean mo731f(C0170i c0170i) {
        boolean z5 = false;
        if (!this.f764w.isEmpty() && this.f765x == c0170i) {
            m734h0();
            Iterator<WeakReference<InterfaceC0174m>> it = this.f764w.iterator();
            while (it.hasNext()) {
                WeakReference<InterfaceC0174m> next = it.next();
                InterfaceC0174m interfaceC0174m = next.get();
                if (interfaceC0174m == null) {
                    this.f764w.remove(next);
                } else {
                    z5 = interfaceC0174m.mo638k(this, c0170i);
                    if (z5) {
                        break;
                    }
                }
            }
            m732g0();
            if (z5) {
                this.f765x = null;
            }
        }
        return z5;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i6) {
        MenuItem findItem;
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            C0170i c0170i = this.f747f.get(i7);
            if (c0170i.getItemId() == i6) {
                return c0170i;
            }
            if (c0170i.hasSubMenu() && (findItem = c0170i.getSubMenu().findItem(i6)) != null) {
                return findItem;
            }
        }
        return null;
    }

    /* renamed from: g0 */
    public void m732g0() {
        this.f758q = false;
        if (this.f759r) {
            this.f759r = false;
            mo709M(this.f760s);
        }
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i6) {
        return this.f747f.get(i6);
    }

    /* renamed from: h */
    boolean mo733h(C0168g c0168g, MenuItem menuItem) {
        a aVar = this.f746e;
        return aVar != null && aVar.mo376a(c0168g, menuItem);
    }

    /* renamed from: h0 */
    public void m734h0() {
        if (this.f758q) {
            return;
        }
        this.f758q = true;
        this.f759r = false;
        this.f760s = false;
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f767z) {
            return true;
        }
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            if (this.f747f.get(i6).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i6, KeyEvent keyEvent) {
        return m739r(i6, keyEvent) != null;
    }

    /* renamed from: m */
    public boolean mo735m(C0170i c0170i) {
        boolean z5 = false;
        if (this.f764w.isEmpty()) {
            return false;
        }
        m734h0();
        Iterator<WeakReference<InterfaceC0174m>> it = this.f764w.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC0174m> next = it.next();
            InterfaceC0174m interfaceC0174m = next.get();
            if (interfaceC0174m == null) {
                this.f764w.remove(next);
            } else {
                z5 = interfaceC0174m.mo639l(this, c0170i);
                if (z5) {
                    break;
                }
            }
        }
        m732g0();
        if (z5) {
            this.f765x = c0170i;
        }
        return z5;
    }

    /* renamed from: n */
    public int m736n(int i6) {
        return m737o(i6, 0);
    }

    /* renamed from: o */
    public int m737o(int i6, int i7) {
        int size = size();
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < size) {
            if (this.f747f.get(i7).getGroupId() == i6) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i6, int i7) {
        return m710N(findItem(i6), i7);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i6, KeyEvent keyEvent, int i7) {
        C0170i m739r = m739r(i6, keyEvent);
        boolean m710N = m739r != null ? m710N(m739r, i7) : false;
        if ((i7 & 2) != 0) {
            m729e(true);
        }
        return m710N;
    }

    /* renamed from: q */
    public int m738q(int i6) {
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.f747f.get(i7).getItemId() == i6) {
                return i7;
            }
        }
        return -1;
    }

    /* renamed from: r */
    C0170i m739r(int i6, KeyEvent keyEvent) {
        ArrayList<C0170i> arrayList = this.f763v;
        arrayList.clear();
        m740s(arrayList, i6, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean mo705I = mo705I();
        for (int i7 = 0; i7 < size; i7++) {
            C0170i c0170i = arrayList.get(i7);
            char alphabeticShortcut = mo705I ? c0170i.getAlphabeticShortcut() : c0170i.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (mo705I && alphabeticShortcut == '\b' && i6 == 67))) {
                return c0170i;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public void removeGroup(int i6) {
        int m736n = m736n(i6);
        if (m736n >= 0) {
            int size = this.f747f.size() - m736n;
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                if (i7 >= size || this.f747f.get(m736n).getGroupId() != i6) {
                    break;
                }
                m689P(m736n, false);
                i7 = i8;
            }
            mo709M(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i6) {
        m689P(m738q(i6), true);
    }

    /* renamed from: s */
    void m740s(List<C0170i> list, int i6, KeyEvent keyEvent) {
        boolean mo705I = mo705I();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i6 == 67) {
            int size = this.f747f.size();
            for (int i7 = 0; i7 < size; i7++) {
                C0170i c0170i = this.f747f.get(i7);
                if (c0170i.hasSubMenu()) {
                    ((C0168g) c0170i.getSubMenu()).m740s(list, i6, keyEvent);
                }
                char alphabeticShortcut = mo705I ? c0170i.getAlphabeticShortcut() : c0170i.getNumericShortcut();
                if (((modifiers & 69647) == ((mo705I ? c0170i.getAlphabeticModifiers() : c0170i.getNumericModifiers()) & 69647)) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (mo705I && alphabeticShortcut == '\b' && i6 == 67)) && c0170i.isEnabled()) {
                        list.add(c0170i);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i6, boolean z5, boolean z6) {
        int size = this.f747f.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0170i c0170i = this.f747f.get(i7);
            if (c0170i.getGroupId() == i6) {
                c0170i.m769t(z6);
                c0170i.setCheckable(z5);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z5) {
        this.f766y = z5;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i6, boolean z5) {
        int size = this.f747f.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0170i c0170i = this.f747f.get(i7);
            if (c0170i.getGroupId() == i6) {
                c0170i.setEnabled(z5);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i6, boolean z5) {
        int size = this.f747f.size();
        boolean z6 = false;
        for (int i7 = 0; i7 < size; i7++) {
            C0170i c0170i = this.f747f.get(i7);
            if (c0170i.getGroupId() == i6 && c0170i.m774y(z5)) {
                z6 = true;
            }
        }
        if (z6) {
            mo709M(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z5) {
        this.f744c = z5;
        mo709M(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f747f.size();
    }

    /* renamed from: t */
    public void m741t() {
        ArrayList<C0170i> m703G = m703G();
        if (this.f752k) {
            Iterator<WeakReference<InterfaceC0174m>> it = this.f764w.iterator();
            boolean z5 = false;
            while (it.hasNext()) {
                WeakReference<InterfaceC0174m> next = it.next();
                InterfaceC0174m interfaceC0174m = next.get();
                if (interfaceC0174m == null) {
                    this.f764w.remove(next);
                } else {
                    z5 |= interfaceC0174m.mo664i();
                }
            }
            if (z5) {
                this.f750i.clear();
                this.f751j.clear();
                int size = m703G.size();
                for (int i6 = 0; i6 < size; i6++) {
                    C0170i c0170i = m703G.get(i6);
                    (c0170i.m761l() ? this.f750i : this.f751j).add(c0170i);
                }
            } else {
                this.f750i.clear();
                this.f751j.clear();
                this.f751j.addAll(m703G());
            }
            this.f752k = false;
        }
    }

    /* renamed from: u */
    public ArrayList<C0170i> m742u() {
        m741t();
        return this.f750i;
    }

    /* renamed from: v */
    protected String mo743v() {
        return "android:menu:actionviewstates";
    }

    /* renamed from: w */
    public Context m744w() {
        return this.f742a;
    }

    /* renamed from: x */
    public C0170i m745x() {
        return this.f765x;
    }

    /* renamed from: y */
    public Drawable m746y() {
        return this.f756o;
    }

    /* renamed from: z */
    public CharSequence m747z() {
        return this.f755n;
    }
}
