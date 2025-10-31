package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import p071k.C2608b;

/* renamed from: androidx.appcompat.app.d */
/* loaded from: classes.dex */
public abstract class AbstractC0133d {

    /* renamed from: c */
    private static int f467c = -100;

    /* renamed from: f */
    private static final C2608b<WeakReference<AbstractC0133d>> f468f = new C2608b<>();

    /* renamed from: g */
    private static final Object f469g = new Object();

    AbstractC0133d() {
    }

    /* renamed from: c */
    static void m462c(AbstractC0133d abstractC0133d) {
        synchronized (f469g) {
            m467z(abstractC0133d);
            f468f.add(new WeakReference<>(abstractC0133d));
        }
    }

    /* renamed from: g */
    public static AbstractC0133d m463g(Activity activity, InterfaceC0132c interfaceC0132c) {
        return new AppCompatDelegateImpl(activity, interfaceC0132c);
    }

    /* renamed from: h */
    public static AbstractC0133d m464h(Dialog dialog, InterfaceC0132c interfaceC0132c) {
        return new AppCompatDelegateImpl(dialog, interfaceC0132c);
    }

    /* renamed from: j */
    public static int m465j() {
        return f467c;
    }

    /* renamed from: y */
    static void m466y(AbstractC0133d abstractC0133d) {
        synchronized (f469g) {
            m467z(abstractC0133d);
        }
    }

    /* renamed from: z */
    private static void m467z(AbstractC0133d abstractC0133d) {
        synchronized (f469g) {
            Iterator<WeakReference<AbstractC0133d>> it = f468f.iterator();
            while (it.hasNext()) {
                AbstractC0133d abstractC0133d2 = it.next().get();
                if (abstractC0133d2 == abstractC0133d || abstractC0133d2 == null) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: A */
    public abstract boolean mo355A(int i6);

    /* renamed from: B */
    public abstract void mo356B(int i6);

    /* renamed from: C */
    public abstract void mo357C(View view);

    /* renamed from: D */
    public abstract void mo358D(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: E */
    public void mo359E(int i6) {
    }

    /* renamed from: F */
    public abstract void mo361F(CharSequence charSequence);

    /* renamed from: d */
    public abstract void mo379d(View view, ViewGroup.LayoutParams layoutParams);

    @Deprecated
    /* renamed from: e */
    public void m468e(Context context) {
    }

    /* renamed from: f */
    public Context mo381f(Context context) {
        m468e(context);
        return context;
    }

    /* renamed from: i */
    public abstract <T extends View> T mo384i(int i6);

    /* renamed from: k */
    public abstract InterfaceC0130a mo385k();

    /* renamed from: l */
    public int mo386l() {
        return -100;
    }

    /* renamed from: m */
    public abstract MenuInflater mo387m();

    /* renamed from: n */
    public abstract ActionBar mo388n();

    /* renamed from: o */
    public abstract void mo390o();

    /* renamed from: p */
    public abstract void mo392p();

    /* renamed from: q */
    public abstract void mo394q(Configuration configuration);

    /* renamed from: r */
    public abstract void mo396r(Bundle bundle);

    /* renamed from: s */
    public abstract void mo397s();

    /* renamed from: t */
    public abstract void mo399t(Bundle bundle);

    /* renamed from: u */
    public abstract void mo401u();

    /* renamed from: v */
    public abstract void mo402v(Bundle bundle);

    /* renamed from: w */
    public abstract void mo404w();

    /* renamed from: x */
    public abstract void mo406x();
}
