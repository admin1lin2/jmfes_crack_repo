package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C0170i;
import androidx.appcompat.view.menu.MenuItemC0171j;
import androidx.appcompat.widget.C0312m2;
import androidx.appcompat.widget.C0327q1;
import androidx.core.view.AbstractC0662b;
import androidx.core.view.C0717k0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParserException;
import p014c.C1367j;
import p137u.InterfaceMenuC3369a;

/* renamed from: androidx.appcompat.view.g */
/* loaded from: classes.dex */
public class C0153g extends MenuInflater {

    /* renamed from: e */
    static final Class<?>[] f570e;

    /* renamed from: f */
    static final Class<?>[] f571f;

    /* renamed from: a */
    final Object[] f572a;

    /* renamed from: b */
    final Object[] f573b;

    /* renamed from: c */
    Context f574c;

    /* renamed from: d */
    private Object f575d;

    /* renamed from: androidx.appcompat.view.g$a */
    private static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c */
        private static final Class<?>[] f576c = {MenuItem.class};

        /* renamed from: a */
        private Object f577a;

        /* renamed from: b */
        private Method f578b;

        public a(Object obj, String str) {
            this.f577a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f578b = cls.getMethod(str, f576c);
            } catch (Exception e6) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e6);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f578b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f578b.invoke(this.f577a, menuItem)).booleanValue();
                }
                this.f578b.invoke(this.f577a, menuItem);
                return true;
            } catch (Exception e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    /* renamed from: androidx.appcompat.view.g$b */
    private class b {

        /* renamed from: A */
        AbstractC0662b f579A;

        /* renamed from: B */
        private CharSequence f580B;

        /* renamed from: C */
        private CharSequence f581C;

        /* renamed from: D */
        private ColorStateList f582D = null;

        /* renamed from: E */
        private PorterDuff.Mode f583E = null;

        /* renamed from: a */
        private Menu f585a;

        /* renamed from: b */
        private int f586b;

        /* renamed from: c */
        private int f587c;

        /* renamed from: d */
        private int f588d;

        /* renamed from: e */
        private int f589e;

        /* renamed from: f */
        private boolean f590f;

        /* renamed from: g */
        private boolean f591g;

        /* renamed from: h */
        private boolean f592h;

        /* renamed from: i */
        private int f593i;

        /* renamed from: j */
        private int f594j;

        /* renamed from: k */
        private CharSequence f595k;

        /* renamed from: l */
        private CharSequence f596l;

        /* renamed from: m */
        private int f597m;

        /* renamed from: n */
        private char f598n;

        /* renamed from: o */
        private int f599o;

        /* renamed from: p */
        private char f600p;

        /* renamed from: q */
        private int f601q;

        /* renamed from: r */
        private int f602r;

        /* renamed from: s */
        private boolean f603s;

        /* renamed from: t */
        private boolean f604t;

        /* renamed from: u */
        private boolean f605u;

        /* renamed from: v */
        private int f606v;

        /* renamed from: w */
        private int f607w;

        /* renamed from: x */
        private String f608x;

        /* renamed from: y */
        private String f609y;

        /* renamed from: z */
        private String f610z;

        public b(Menu menu) {
            this.f585a = menu;
            m590h();
        }

        /* renamed from: c */
        private char m582c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* renamed from: e */
        private <T> T m583e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, C0153g.this.f574c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e6) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e6);
                return null;
            }
        }

        /* renamed from: i */
        private void m584i(MenuItem menuItem) {
            boolean z5 = false;
            menuItem.setChecked(this.f603s).setVisible(this.f604t).setEnabled(this.f605u).setCheckable(this.f602r >= 1).setTitleCondensed(this.f596l).setIcon(this.f597m);
            int i6 = this.f606v;
            if (i6 >= 0) {
                menuItem.setShowAsAction(i6);
            }
            if (this.f610z != null) {
                if (C0153g.this.f574c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(C0153g.this.m581b(), this.f610z));
            }
            if (this.f602r >= 2) {
                if (menuItem instanceof C0170i) {
                    ((C0170i) menuItem).m769t(true);
                } else if (menuItem instanceof MenuItemC0171j) {
                    ((MenuItemC0171j) menuItem).m776h(true);
                }
            }
            String str = this.f608x;
            if (str != null) {
                menuItem.setActionView((View) m583e(str, C0153g.f570e, C0153g.this.f572a));
                z5 = true;
            }
            int i7 = this.f607w;
            if (i7 > 0) {
                if (z5) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i7);
                }
            }
            AbstractC0662b abstractC0662b = this.f579A;
            if (abstractC0662b != null) {
                C0717k0.m3953a(menuItem, abstractC0662b);
            }
            C0717k0.m3955c(menuItem, this.f580B);
            C0717k0.m3959g(menuItem, this.f581C);
            C0717k0.m3954b(menuItem, this.f598n, this.f599o);
            C0717k0.m3958f(menuItem, this.f600p, this.f601q);
            PorterDuff.Mode mode = this.f583E;
            if (mode != null) {
                C0717k0.m3957e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f582D;
            if (colorStateList != null) {
                C0717k0.m3956d(menuItem, colorStateList);
            }
        }

        /* renamed from: a */
        public void m585a() {
            this.f592h = true;
            m584i(this.f585a.add(this.f586b, this.f593i, this.f594j, this.f595k));
        }

        /* renamed from: b */
        public SubMenu m586b() {
            this.f592h = true;
            SubMenu addSubMenu = this.f585a.addSubMenu(this.f586b, this.f593i, this.f594j, this.f595k);
            m584i(addSubMenu.getItem());
            return addSubMenu;
        }

        /* renamed from: d */
        public boolean m587d() {
            return this.f592h;
        }

        /* renamed from: f */
        public void m588f(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = C0153g.this.f574c.obtainStyledAttributes(attributeSet, C1367j.MenuGroup);
            this.f586b = obtainStyledAttributes.getResourceId(C1367j.MenuGroup_android_id, 0);
            this.f587c = obtainStyledAttributes.getInt(C1367j.MenuGroup_android_menuCategory, 0);
            this.f588d = obtainStyledAttributes.getInt(C1367j.MenuGroup_android_orderInCategory, 0);
            this.f589e = obtainStyledAttributes.getInt(C1367j.MenuGroup_android_checkableBehavior, 0);
            this.f590f = obtainStyledAttributes.getBoolean(C1367j.MenuGroup_android_visible, true);
            this.f591g = obtainStyledAttributes.getBoolean(C1367j.MenuGroup_android_enabled, true);
            obtainStyledAttributes.recycle();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: g */
        public void m589g(AttributeSet attributeSet) {
            C0312m2 m1331u = C0312m2.m1331u(C0153g.this.f574c, attributeSet, C1367j.MenuItem);
            this.f593i = m1331u.m1346n(C1367j.MenuItem_android_id, 0);
            this.f594j = (m1331u.m1343k(C1367j.MenuItem_android_menuCategory, this.f587c) & (-65536)) | (m1331u.m1343k(C1367j.MenuItem_android_orderInCategory, this.f588d) & 65535);
            this.f595k = m1331u.m1348p(C1367j.MenuItem_android_title);
            this.f596l = m1331u.m1348p(C1367j.MenuItem_android_titleCondensed);
            this.f597m = m1331u.m1346n(C1367j.MenuItem_android_icon, 0);
            this.f598n = m582c(m1331u.m1347o(C1367j.MenuItem_android_alphabeticShortcut));
            this.f599o = m1331u.m1343k(C1367j.MenuItem_alphabeticModifiers, 4096);
            this.f600p = m582c(m1331u.m1347o(C1367j.MenuItem_android_numericShortcut));
            this.f601q = m1331u.m1343k(C1367j.MenuItem_numericModifiers, 4096);
            int i6 = C1367j.MenuItem_android_checkable;
            this.f602r = m1331u.m1351s(i6) ? m1331u.m1333a(i6, false) : this.f589e;
            this.f603s = m1331u.m1333a(C1367j.MenuItem_android_checked, false);
            this.f604t = m1331u.m1333a(C1367j.MenuItem_android_visible, this.f590f);
            this.f605u = m1331u.m1333a(C1367j.MenuItem_android_enabled, this.f591g);
            this.f606v = m1331u.m1343k(C1367j.MenuItem_showAsAction, -1);
            this.f610z = m1331u.m1347o(C1367j.MenuItem_android_onClick);
            this.f607w = m1331u.m1346n(C1367j.MenuItem_actionLayout, 0);
            this.f608x = m1331u.m1347o(C1367j.MenuItem_actionViewClass);
            String m1347o = m1331u.m1347o(C1367j.MenuItem_actionProviderClass);
            this.f609y = m1347o;
            boolean z5 = m1347o != null;
            if (z5 && this.f607w == 0 && this.f608x == null) {
                this.f579A = (AbstractC0662b) m583e(m1347o, C0153g.f571f, C0153g.this.f573b);
            } else {
                if (z5) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f579A = null;
            }
            this.f580B = m1331u.m1348p(C1367j.MenuItem_contentDescription);
            this.f581C = m1331u.m1348p(C1367j.MenuItem_tooltipText);
            int i7 = C1367j.MenuItem_iconTintMode;
            if (m1331u.m1351s(i7)) {
                this.f583E = C0327q1.m1420e(m1331u.m1343k(i7, -1), this.f583E);
            } else {
                this.f583E = null;
            }
            int i8 = C1367j.MenuItem_iconTint;
            if (m1331u.m1351s(i8)) {
                this.f582D = m1331u.m1335c(i8);
            } else {
                this.f582D = null;
            }
            m1331u.m1352w();
            this.f592h = false;
        }

        /* renamed from: h */
        public void m590h() {
            this.f586b = 0;
            this.f587c = 0;
            this.f588d = 0;
            this.f589e = 0;
            this.f590f = true;
            this.f591g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f570e = clsArr;
        f571f = clsArr;
    }

    public C0153g(Context context) {
        super(context);
        this.f574c = context;
        Object[] objArr = {context};
        this.f572a = objArr;
        this.f573b = objArr;
    }

    /* renamed from: a */
    private Object m579a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m579a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
    
        if (r15 == 2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        if (r15 == 3) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r15.equals(r8) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        r8 = null;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b9, code lost:
    
        r15 = r13.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (r15.equals("group") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        r0.m590h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (r15.equals("item") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        if (r0.m587d() != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
    
        r15 = r0.f579A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        if (r15 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r15.mo777a() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
    
        r0.m586b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        r0.m585a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        if (r15.equals("menu") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008e, code lost:
    
        if (r7 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0091, code lost:
    
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (r15.equals("group") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
    
        r0.m588f(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a3, code lost:
    
        if (r15.equals("item") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a5, code lost:
    
        r0.m589g(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ad, code lost:
    
        if (r15.equals("menu") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00af, code lost:
    
        m580c(r13, r14, r0.m586b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b7, code lost:
    
        r8 = r15;
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c5, code lost:
    
        throw new java.lang.RuntimeException("Unexpected end of document");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003b, code lost:
    
        r8 = null;
        r6 = false;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0040, code lost:
    
        if (r6 != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0042, code lost:
    
        if (r15 == 1) goto L61;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m580c(org.xmlpull.v1.XmlPullParser r13, android.util.AttributeSet r14, android.view.Menu r15) {
        /*
            r12 = this;
            androidx.appcompat.view.g$b r0 = new androidx.appcompat.view.g$b
            r0.<init>(r15)
            int r15 = r13.getEventType()
        L9:
            r1 = 2
            java.lang.String r2 = "menu"
            r3 = 1
            if (r15 != r1) goto L35
            java.lang.String r15 = r13.getName()
            boolean r4 = r15.equals(r2)
            if (r4 == 0) goto L1e
            int r15 = r13.next()
            goto L3b
        L1e:
            java.lang.RuntimeException r13 = new java.lang.RuntimeException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r0 = "Expecting menu, got "
            r14.append(r0)
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        L35:
            int r15 = r13.next()
            if (r15 != r3) goto L9
        L3b:
            r4 = 0
            r5 = 0
            r8 = r5
            r6 = 0
            r7 = 0
        L40:
            if (r6 != 0) goto Lc6
            if (r15 == r3) goto Lbe
            java.lang.String r9 = "item"
            java.lang.String r10 = "group"
            if (r15 == r1) goto L8e
            r11 = 3
            if (r15 == r11) goto L4f
            goto Lb9
        L4f:
            java.lang.String r15 = r13.getName()
            if (r7 == 0) goto L5e
            boolean r11 = r15.equals(r8)
            if (r11 == 0) goto L5e
            r8 = r5
            r7 = 0
            goto Lb9
        L5e:
            boolean r10 = r15.equals(r10)
            if (r10 == 0) goto L68
            r0.m590h()
            goto Lb9
        L68:
            boolean r9 = r15.equals(r9)
            if (r9 == 0) goto L86
            boolean r15 = r0.m587d()
            if (r15 != 0) goto Lb9
            androidx.core.view.b r15 = r0.f579A
            if (r15 == 0) goto L82
            boolean r15 = r15.mo777a()
            if (r15 == 0) goto L82
            r0.m586b()
            goto Lb9
        L82:
            r0.m585a()
            goto Lb9
        L86:
            boolean r15 = r15.equals(r2)
            if (r15 == 0) goto Lb9
            r6 = 1
            goto Lb9
        L8e:
            if (r7 == 0) goto L91
            goto Lb9
        L91:
            java.lang.String r15 = r13.getName()
            boolean r10 = r15.equals(r10)
            if (r10 == 0) goto L9f
            r0.m588f(r14)
            goto Lb9
        L9f:
            boolean r9 = r15.equals(r9)
            if (r9 == 0) goto La9
            r0.m589g(r14)
            goto Lb9
        La9:
            boolean r9 = r15.equals(r2)
            if (r9 == 0) goto Lb7
            android.view.SubMenu r15 = r0.m586b()
            r12.m580c(r13, r14, r15)
            goto Lb9
        Lb7:
            r8 = r15
            r7 = 1
        Lb9:
            int r15 = r13.next()
            goto L40
        Lbe:
            java.lang.RuntimeException r13 = new java.lang.RuntimeException
            java.lang.String r14 = "Unexpected end of document"
            r13.<init>(r14)
            throw r13
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.C0153g.m580c(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.view.Menu):void");
    }

    /* renamed from: b */
    Object m581b() {
        if (this.f575d == null) {
            this.f575d = m579a(this.f574c);
        }
        return this.f575d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i6, Menu menu) {
        if (!(menu instanceof InterfaceMenuC3369a)) {
            super.inflate(i6, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f574c.getResources().getLayout(i6);
                    m580c(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                } catch (IOException e6) {
                    throw new InflateException("Error inflating menu XML", e6);
                }
            } catch (XmlPullParserException e7) {
                throw new InflateException("Error inflating menu XML", e7);
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }
}
