package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.DialogInterfaceC0131b;
import androidx.appcompat.view.menu.InterfaceC0174m;
import p014c.C1364g;

/* renamed from: androidx.appcompat.view.menu.h */
/* loaded from: classes.dex */
class DialogInterfaceOnKeyListenerC0169h implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC0174m.a {

    /* renamed from: c */
    private C0168g f768c;

    /* renamed from: f */
    private DialogInterfaceC0131b f769f;

    /* renamed from: g */
    C0166e f770g;

    /* renamed from: h */
    private InterfaceC0174m.a f771h;

    public DialogInterfaceOnKeyListenerC0169h(C0168g c0168g) {
        this.f768c = c0168g;
    }

    /* renamed from: a */
    public void m748a() {
        DialogInterfaceC0131b dialogInterfaceC0131b = this.f769f;
        if (dialogInterfaceC0131b != null) {
            dialogInterfaceC0131b.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m.a
    /* renamed from: b */
    public void mo423b(C0168g c0168g, boolean z5) {
        if (z5 || c0168g == this.f768c) {
            m748a();
        }
        InterfaceC0174m.a aVar = this.f771h;
        if (aVar != null) {
            aVar.mo423b(c0168g, z5);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m.a
    /* renamed from: c */
    public boolean mo424c(C0168g c0168g) {
        InterfaceC0174m.a aVar = this.f771h;
        if (aVar != null) {
            return aVar.mo424c(c0168g);
        }
        return false;
    }

    /* renamed from: d */
    public void m749d(IBinder iBinder) {
        C0168g c0168g = this.f768c;
        DialogInterfaceC0131b.a aVar = new DialogInterfaceC0131b.a(c0168g.m744w());
        C0166e c0166e = new C0166e(aVar.m448b(), C1364g.abc_list_menu_item_layout);
        this.f770g = c0166e;
        c0166e.mo640m(this);
        this.f768c.m723b(this.f770g);
        aVar.m449c(this.f770g.m678a(), this);
        View m698A = c0168g.m698A();
        if (m698A != null) {
            aVar.m451e(m698A);
        } else {
            aVar.m453g(c0168g.m746y()).m459m(c0168g.m747z());
        }
        aVar.m456j(this);
        DialogInterfaceC0131b m447a = aVar.m447a();
        this.f769f = m447a;
        m447a.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f769f.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f769f.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i6) {
        this.f768c.m710N((C0170i) this.f770g.m678a().getItem(i6), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f770g.mo632b(this.f768c, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i6, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i6 == 82 || i6 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f769f.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f769f.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f768c.m729e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f768c.performShortcut(i6, keyEvent, 0);
    }
}
