package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.view.menu.InterfaceC0174m;
import androidx.core.view.C0672c3;

/* renamed from: androidx.appcompat.widget.l1 */
/* loaded from: classes.dex */
public interface InterfaceC0307l1 {
    /* renamed from: a */
    boolean mo1308a();

    /* renamed from: b */
    boolean mo1309b();

    /* renamed from: c */
    boolean mo1310c();

    void collapseActionView();

    /* renamed from: d */
    boolean mo1311d();

    /* renamed from: e */
    boolean mo1312e();

    /* renamed from: f */
    void mo1313f();

    /* renamed from: g */
    void mo1314g(ScrollingTabContainerView scrollingTabContainerView);

    Context getContext();

    CharSequence getTitle();

    /* renamed from: h */
    void mo1315h(boolean z5);

    /* renamed from: i */
    boolean mo1316i();

    /* renamed from: j */
    void mo1317j(int i6);

    /* renamed from: k */
    int mo1318k();

    /* renamed from: l */
    void mo1319l(int i6);

    /* renamed from: m */
    void mo1320m(int i6);

    /* renamed from: n */
    int mo1321n();

    /* renamed from: o */
    C0672c3 mo1322o(int i6, long j6);

    /* renamed from: p */
    void mo1323p();

    /* renamed from: q */
    void mo1324q();

    /* renamed from: r */
    void mo1325r(Drawable drawable);

    /* renamed from: s */
    void mo1326s(boolean z5);

    void setIcon(int i6);

    void setIcon(Drawable drawable);

    void setMenu(Menu menu, InterfaceC0174m.a aVar);

    void setMenuPrepared();

    void setTitle(CharSequence charSequence);

    void setVisibility(int i6);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);
}
