package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.widget.j2 */
/* loaded from: classes.dex */
public class C0300j2 extends ContextWrapper {

    /* renamed from: c */
    private static final Object f1444c = new Object();

    /* renamed from: d */
    private static ArrayList<WeakReference<C0300j2>> f1445d;

    /* renamed from: a */
    private final Resources f1446a;

    /* renamed from: b */
    private final Resources.Theme f1447b;

    private C0300j2(Context context) {
        super(context);
        if (!C0348v2.m1476c()) {
            this.f1446a = new C0308l2(this, context.getResources());
            this.f1447b = null;
            return;
        }
        C0348v2 c0348v2 = new C0348v2(this, context.getResources());
        this.f1446a = c0348v2;
        Resources.Theme newTheme = c0348v2.newTheme();
        this.f1447b = newTheme;
        newTheme.setTo(context.getTheme());
    }

    /* renamed from: a */
    private static boolean m1289a(Context context) {
        return ((context instanceof C0300j2) || (context.getResources() instanceof C0308l2) || (context.getResources() instanceof C0348v2) || !C0348v2.m1476c()) ? false : true;
    }

    /* renamed from: b */
    public static Context m1290b(Context context) {
        if (!m1289a(context)) {
            return context;
        }
        synchronized (f1444c) {
            ArrayList<WeakReference<C0300j2>> arrayList = f1445d;
            if (arrayList == null) {
                f1445d = new ArrayList<>();
            } else {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    WeakReference<C0300j2> weakReference = f1445d.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        f1445d.remove(size);
                    }
                }
                for (int size2 = f1445d.size() - 1; size2 >= 0; size2--) {
                    WeakReference<C0300j2> weakReference2 = f1445d.get(size2);
                    C0300j2 c0300j2 = weakReference2 != null ? weakReference2.get() : null;
                    if (c0300j2 != null && c0300j2.getBaseContext() == context) {
                        return c0300j2;
                    }
                }
            }
            C0300j2 c0300j22 = new C0300j2(context);
            f1445d.add(new WeakReference<>(c0300j22));
            return c0300j22;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f1446a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f1446a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1447b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i6) {
        Resources.Theme theme = this.f1447b;
        if (theme == null) {
            super.setTheme(i6);
        } else {
            theme.applyStyle(i6, true);
        }
    }
}
