package androidx.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.DialogC0087f;
import androidx.appcompat.view.AbstractC0148b;
import androidx.core.view.C0757s;
import p014c.C1358a;

/* renamed from: androidx.appcompat.app.k */
/* loaded from: classes.dex */
public class DialogC0140k extends DialogC0087f implements InterfaceC0132c {

    /* renamed from: g */
    private AbstractC0133d f471g;

    /* renamed from: h */
    private final C0757s.a f472h;

    public DialogC0140k(Context context, int i6) {
        super(context, m475k(context, i6));
        this.f472h = new C0757s.a() { // from class: androidx.appcompat.app.j
            @Override // androidx.core.view.C0757s.a
            /* renamed from: f */
            public final boolean mo474f(KeyEvent keyEvent) {
                return DialogC0140k.this.m477l(keyEvent);
            }
        };
        AbstractC0133d m476j = m476j();
        m476j.mo359E(m475k(context, i6));
        m476j.mo396r(null);
    }

    /* renamed from: k */
    private static int m475k(Context context, int i6) {
        if (i6 != 0) {
            return i6;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C1358a.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.activity.DialogC0087f, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m476j().mo379d(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m476j().mo397s();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return C0757s.m4051e(this.f472h, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i6) {
        return (T) m476j().mo384i(i6);
    }

    @Override // androidx.appcompat.app.InterfaceC0132c
    /* renamed from: h */
    public void mo315h(AbstractC0148b abstractC0148b) {
    }

    @Override // androidx.appcompat.app.InterfaceC0132c
    /* renamed from: i */
    public void mo317i(AbstractC0148b abstractC0148b) {
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        m476j().mo392p();
    }

    /* renamed from: j */
    public AbstractC0133d m476j() {
        if (this.f471g == null) {
            this.f471g = AbstractC0133d.m464h(this, this);
        }
        return this.f471g;
    }

    /* renamed from: l */
    boolean m477l(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: m */
    public boolean m478m(int i6) {
        return m476j().mo355A(i6);
    }

    @Override // androidx.activity.DialogC0087f, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        m476j().mo390o();
        super.onCreate(bundle);
        m476j().mo396r(bundle);
    }

    @Override // androidx.activity.DialogC0087f, android.app.Dialog
    protected void onStop() {
        super.onStop();
        m476j().mo406x();
    }

    @Override // androidx.activity.DialogC0087f, android.app.Dialog
    public void setContentView(int i6) {
        m476j().mo356B(i6);
    }

    @Override // androidx.activity.DialogC0087f, android.app.Dialog
    public void setContentView(View view) {
        m476j().mo357C(view);
    }

    @Override // androidx.activity.DialogC0087f, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m476j().mo358D(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i6) {
        super.setTitle(i6);
        m476j().mo361F(getContext().getString(i6));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m476j().mo361F(charSequence);
    }

    @Override // androidx.appcompat.app.InterfaceC0132c
    /* renamed from: v */
    public AbstractC0148b mo323v(AbstractC0148b.a aVar) {
        return null;
    }
}
