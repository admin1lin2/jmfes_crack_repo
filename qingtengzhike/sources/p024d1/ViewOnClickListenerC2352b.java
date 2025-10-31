package p024d1;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.List;
import p002a1.C0007a;
import p156x0.C3465b;
import p156x0.C3467d;

/* renamed from: d1.b */
/* loaded from: classes.dex */
public class ViewOnClickListenerC2352b<T> extends C2351a implements View.OnClickListener {

    /* renamed from: t */
    private C2354d<T> f11366t;

    public ViewOnClickListenerC2352b(C0007a c0007a) {
        super(c0007a.f69N);
        this.f11349i = c0007a;
        m12661w(c0007a.f69N);
    }

    /* renamed from: w */
    private void m12661w(Context context) {
        m12657r();
        m12654n();
        m12652l();
        m12653m();
        this.f11349i.getClass();
        LayoutInflater.from(context).inflate(this.f11349i.f66K, this.f11346f);
        TextView textView = (TextView) m12651i(C3465b.tvTitle);
        RelativeLayout relativeLayout = (RelativeLayout) m12651i(C3465b.rv_topbar);
        Button button = (Button) m12651i(C3465b.btnSubmit);
        Button button2 = (Button) m12651i(C3465b.btnCancel);
        button.setTag("submit");
        button2.setTag("cancel");
        button.setOnClickListener(this);
        button2.setOnClickListener(this);
        button.setText(TextUtils.isEmpty(this.f11349i.f70O) ? context.getResources().getString(C3467d.pickerview_submit) : this.f11349i.f70O);
        button2.setText(TextUtils.isEmpty(this.f11349i.f71P) ? context.getResources().getString(C3467d.pickerview_cancel) : this.f11349i.f71P);
        textView.setText(TextUtils.isEmpty(this.f11349i.f72Q) ? "" : this.f11349i.f72Q);
        button.setTextColor(this.f11349i.f73R);
        button2.setTextColor(this.f11349i.f74S);
        textView.setTextColor(this.f11349i.f75T);
        relativeLayout.setBackgroundColor(this.f11349i.f77V);
        button.setTextSize(this.f11349i.f78W);
        button2.setTextSize(this.f11349i.f78W);
        textView.setTextSize(this.f11349i.f79X);
        LinearLayout linearLayout = (LinearLayout) m12651i(C3465b.optionspicker);
        linearLayout.setBackgroundColor(this.f11349i.f76U);
        this.f11366t = new C2354d<>(linearLayout, this.f11349i.f108p);
        this.f11349i.getClass();
        this.f11366t.m12695w(this.f11349i.f80Y);
        this.f11366t.m12689q(this.f11349i.f101j0);
        this.f11366t.m12684l(this.f11349i.f103k0);
        C2354d<T> c2354d = this.f11366t;
        C0007a c0007a = this.f11349i;
        c2354d.m12690r(c0007a.f88d, c0007a.f90e, c0007a.f92f);
        C2354d<T> c2354d2 = this.f11366t;
        C0007a c0007a2 = this.f11349i;
        c2354d2.m12696x(c0007a2.f100j, c0007a2.f102k, c0007a2.f104l);
        C2354d<T> c2354d3 = this.f11366t;
        C0007a c0007a3 = this.f11349i;
        c2354d3.m12686n(c0007a3.f105m, c0007a3.f106n, c0007a3.f107o);
        this.f11366t.m12697y(this.f11349i.f97h0);
        m12659t(this.f11349i.f93f0);
        this.f11366t.m12687o(this.f11349i.f85b0);
        this.f11366t.m12688p(this.f11349i.f99i0);
        this.f11366t.m12691s(this.f11349i.f89d0);
        this.f11366t.m12694v(this.f11349i.f81Z);
        this.f11366t.m12693u(this.f11349i.f83a0);
        this.f11366t.m12683j(this.f11349i.f95g0);
    }

    /* renamed from: x */
    private void m12662x() {
        C2354d<T> c2354d = this.f11366t;
        if (c2354d != null) {
            C0007a c0007a = this.f11349i;
            c2354d.m12685m(c0007a.f94g, c0007a.f96h, c0007a.f98i);
        }
    }

    /* renamed from: A */
    public void m12663A(List<T> list, List<List<T>> list2, List<List<List<T>>> list3) {
        this.f11366t.m12692t(list, list2, list3);
        m12662x();
    }

    @Override // p024d1.C2351a
    /* renamed from: o */
    public boolean mo12655o() {
        return this.f11349i.f91e0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        String str = (String) view.getTag();
        if (str.equals("submit")) {
            m12664y();
        } else if (str.equals("cancel") && (onClickListener = this.f11349i.f86c) != null) {
            onClickListener.onClick(view);
        }
        m12649f();
    }

    /* renamed from: y */
    public void m12664y() {
        if (this.f11349i.f82a != null) {
            int[] m12682i = this.f11366t.m12682i();
            this.f11349i.f82a.mo7451a(m12682i[0], m12682i[1], m12682i[2], this.f11356p);
        }
    }

    /* renamed from: z */
    public void m12665z(List<T> list, List<List<T>> list2) {
        m12663A(list, list2, null);
    }
}
