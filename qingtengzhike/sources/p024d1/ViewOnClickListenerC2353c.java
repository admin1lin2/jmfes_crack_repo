package p024d1;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.text.ParseException;
import java.util.Calendar;
import p002a1.C0007a;
import p156x0.C3465b;
import p156x0.C3466c;
import p156x0.C3467d;

/* renamed from: d1.c */
/* loaded from: classes.dex */
public class ViewOnClickListenerC2353c extends C2351a implements View.OnClickListener {

    /* renamed from: t */
    private C2355e f11367t;

    public ViewOnClickListenerC2353c(C0007a c0007a) {
        super(c0007a.f69N);
        this.f11349i = c0007a;
        m12670x(c0007a.f69N);
    }

    /* renamed from: A */
    private void m12666A() {
        C2355e c2355e = this.f11367t;
        C0007a c0007a = this.f11349i;
        c2355e.m12720D(c0007a.f111s, c0007a.f112t);
        m12669w();
    }

    /* renamed from: B */
    private void m12667B() {
        this.f11367t.m12721G(this.f11349i.f113u);
        this.f11367t.m12731w(this.f11349i.f114v);
    }

    /* renamed from: C */
    private void m12668C() {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = this.f11349i.f110r;
        if (calendar2 == null) {
            calendar.setTimeInMillis(System.currentTimeMillis());
            i6 = calendar.get(1);
            i7 = calendar.get(2);
            i8 = calendar.get(5);
            i9 = calendar.get(11);
            i10 = calendar.get(12);
        } else {
            i6 = calendar2.get(1);
            i7 = this.f11349i.f110r.get(2);
            i8 = this.f11349i.f110r.get(5);
            i9 = this.f11349i.f110r.get(11);
            i10 = this.f11349i.f110r.get(12);
            calendar = this.f11349i.f110r;
        }
        int i11 = calendar.get(13);
        int i12 = i8;
        int i13 = i7;
        C2355e c2355e = this.f11367t;
        c2355e.m12719C(i6, i13, i12, i9, i10, i11);
    }

    /* renamed from: w */
    private void m12669w() {
        C0007a c0007a = this.f11349i;
        Calendar calendar = c0007a.f111s;
        if (calendar != null && c0007a.f112t != null) {
            Calendar calendar2 = c0007a.f110r;
            if (calendar2 != null && calendar2.getTimeInMillis() >= this.f11349i.f111s.getTimeInMillis() && this.f11349i.f110r.getTimeInMillis() <= this.f11349i.f112t.getTimeInMillis()) {
                return;
            }
            c0007a = this.f11349i;
            calendar = c0007a.f111s;
        } else if (calendar == null && (calendar = c0007a.f112t) == null) {
            return;
        }
        c0007a.f110r = calendar;
    }

    /* renamed from: x */
    private void m12670x(Context context) {
        m12657r();
        m12654n();
        m12652l();
        this.f11349i.getClass();
        LayoutInflater.from(context).inflate(C3466c.pickerview_time, this.f11346f);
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
        LinearLayout linearLayout = (LinearLayout) m12651i(C3465b.timepicker);
        linearLayout.setBackgroundColor(this.f11349i.f76U);
        m12671y(linearLayout);
    }

    /* renamed from: y */
    private void m12671y(LinearLayout linearLayout) {
        int i6;
        C0007a c0007a = this.f11349i;
        this.f11367t = new C2355e(linearLayout, c0007a.f109q, c0007a.f68M, c0007a.f80Y);
        this.f11349i.getClass();
        this.f11367t.m12718B(this.f11349i.f116x);
        C0007a c0007a2 = this.f11349i;
        int i7 = c0007a2.f113u;
        if (i7 != 0 && (i6 = c0007a2.f114v) != 0 && i7 <= i6) {
            m12667B();
        }
        C0007a c0007a3 = this.f11349i;
        Calendar calendar = c0007a3.f111s;
        if (calendar == null || c0007a3.f112t == null) {
            if (calendar == null) {
                Calendar calendar2 = c0007a3.f112t;
                if (calendar2 != null && calendar2.get(1) > 2100) {
                    throw new IllegalArgumentException("The endDate should not be later than 2100");
                }
            } else if (calendar.get(1) < 1900) {
                throw new IllegalArgumentException("The startDate can not as early as 1900");
            }
        } else if (calendar.getTimeInMillis() > this.f11349i.f112t.getTimeInMillis()) {
            throw new IllegalArgumentException("startDate can't be later than endDate");
        }
        m12666A();
        m12668C();
        C2355e c2355e = this.f11367t;
        C0007a c0007a4 = this.f11349i;
        c2355e.m12733y(c0007a4.f117y, c0007a4.f118z, c0007a4.f56A, c0007a4.f57B, c0007a4.f58C, c0007a4.f59D);
        C2355e c2355e2 = this.f11367t;
        C0007a c0007a5 = this.f11349i;
        c2355e2.m12724J(c0007a5.f60E, c0007a5.f61F, c0007a5.f62G, c0007a5.f63H, c0007a5.f64I, c0007a5.f65J);
        this.f11367t.m12732x(this.f11349i.f101j0);
        this.f11367t.m12727q(this.f11349i.f103k0);
        m12659t(this.f11349i.f93f0);
        this.f11367t.m12728t(this.f11349i.f115w);
        this.f11367t.m12729u(this.f11349i.f85b0);
        this.f11367t.m12730v(this.f11349i.f99i0);
        this.f11367t.m12734z(this.f11349i.f89d0);
        this.f11367t.m12723I(this.f11349i.f81Z);
        this.f11367t.m12722H(this.f11349i.f83a0);
        this.f11367t.m12726p(this.f11349i.f95g0);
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
            m12672z();
        } else if (str.equals("cancel") && (onClickListener = this.f11349i.f86c) != null) {
            onClickListener.onClick(view);
        }
        m12649f();
    }

    /* renamed from: z */
    public void m12672z() {
        if (this.f11349i.f84b != null) {
            try {
                this.f11349i.f84b.mo7452a(C2355e.f11381t.parse(this.f11367t.m12725o()), this.f11356p);
            } catch (ParseException e6) {
                e6.printStackTrace();
            }
        }
    }
}
