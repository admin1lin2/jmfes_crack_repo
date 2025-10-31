package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;
import p014c.C1358a;

/* renamed from: androidx.appcompat.app.b */
/* loaded from: classes.dex */
public class DialogInterfaceC0131b extends DialogC0140k implements DialogInterface {

    /* renamed from: i */
    final AlertController f464i;

    /* renamed from: androidx.appcompat.app.b$a */
    public static class a {

        /* renamed from: a */
        private final AlertController.C0105f f465a;

        /* renamed from: b */
        private final int f466b;

        public a(Context context) {
            this(context, DialogInterfaceC0131b.m445o(context, 0));
        }

        public a(Context context, int i6) {
            this.f465a = new AlertController.C0105f(new ContextThemeWrapper(context, DialogInterfaceC0131b.m445o(context, i6)));
            this.f466b = i6;
        }

        /* renamed from: a */
        public DialogInterfaceC0131b m447a() {
            DialogInterfaceC0131b dialogInterfaceC0131b = new DialogInterfaceC0131b(this.f465a.f320a, this.f466b);
            this.f465a.m306a(dialogInterfaceC0131b.f464i);
            dialogInterfaceC0131b.setCancelable(this.f465a.f337r);
            if (this.f465a.f337r) {
                dialogInterfaceC0131b.setCanceledOnTouchOutside(true);
            }
            dialogInterfaceC0131b.setOnCancelListener(this.f465a.f338s);
            dialogInterfaceC0131b.setOnDismissListener(this.f465a.f339t);
            DialogInterface.OnKeyListener onKeyListener = this.f465a.f340u;
            if (onKeyListener != null) {
                dialogInterfaceC0131b.setOnKeyListener(onKeyListener);
            }
            return dialogInterfaceC0131b;
        }

        /* renamed from: b */
        public Context m448b() {
            return this.f465a.f320a;
        }

        /* renamed from: c */
        public a m449c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0105f c0105f = this.f465a;
            c0105f.f342w = listAdapter;
            c0105f.f343x = onClickListener;
            return this;
        }

        /* renamed from: d */
        public a m450d(boolean z5) {
            this.f465a.f337r = z5;
            return this;
        }

        /* renamed from: e */
        public a m451e(View view) {
            this.f465a.f326g = view;
            return this;
        }

        /* renamed from: f */
        public a m452f(int i6) {
            this.f465a.f322c = i6;
            return this;
        }

        /* renamed from: g */
        public a m453g(Drawable drawable) {
            this.f465a.f323d = drawable;
            return this;
        }

        /* renamed from: h */
        public a m454h(CharSequence charSequence) {
            this.f465a.f327h = charSequence;
            return this;
        }

        /* renamed from: i */
        public a m455i(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0105f c0105f = this.f465a;
            c0105f.f331l = charSequence;
            c0105f.f333n = onClickListener;
            return this;
        }

        /* renamed from: j */
        public a m456j(DialogInterface.OnKeyListener onKeyListener) {
            this.f465a.f340u = onKeyListener;
            return this;
        }

        /* renamed from: k */
        public a m457k(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0105f c0105f = this.f465a;
            c0105f.f328i = charSequence;
            c0105f.f330k = onClickListener;
            return this;
        }

        /* renamed from: l */
        public a m458l(ListAdapter listAdapter, int i6, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0105f c0105f = this.f465a;
            c0105f.f342w = listAdapter;
            c0105f.f343x = onClickListener;
            c0105f.f313I = i6;
            c0105f.f312H = true;
            return this;
        }

        /* renamed from: m */
        public a m459m(CharSequence charSequence) {
            this.f465a.f325f = charSequence;
            return this;
        }

        /* renamed from: n */
        public a m460n(View view) {
            AlertController.C0105f c0105f = this.f465a;
            c0105f.f345z = view;
            c0105f.f344y = 0;
            c0105f.f309E = false;
            return this;
        }

        /* renamed from: o */
        public DialogInterfaceC0131b m461o() {
            DialogInterfaceC0131b m447a = m447a();
            m447a.show();
            return m447a;
        }
    }

    protected DialogInterfaceC0131b(Context context, int i6) {
        super(context, m445o(context, i6));
        this.f464i = new AlertController(getContext(), this, getWindow());
    }

    /* renamed from: o */
    static int m445o(Context context, int i6) {
        if (((i6 >>> 24) & 255) >= 1) {
            return i6;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C1358a.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: n */
    public ListView m446n() {
        return this.f464i.m291d();
    }

    @Override // androidx.appcompat.app.DialogC0140k, androidx.activity.DialogC0087f, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f464i.m292e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (this.f464i.m293g(i6, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i6, KeyEvent keyEvent) {
        if (this.f464i.m294h(i6, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i6, keyEvent);
    }

    @Override // androidx.appcompat.app.DialogC0140k, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f464i.m300q(charSequence);
    }
}
