package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.haibin.calendarview.Calendar;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class YearView extends View {

    /* renamed from: A */
    protected int f9267A;

    /* renamed from: B */
    protected int f9268B;

    /* renamed from: C */
    protected int f9269C;

    /* renamed from: c */
    C1967c f9270c;

    /* renamed from: f */
    protected Paint f9271f;

    /* renamed from: g */
    protected Paint f9272g;

    /* renamed from: h */
    protected Paint f9273h;

    /* renamed from: i */
    protected Paint f9274i;

    /* renamed from: j */
    protected Paint f9275j;

    /* renamed from: k */
    protected Paint f9276k;

    /* renamed from: l */
    protected Paint f9277l;

    /* renamed from: m */
    protected Paint f9278m;

    /* renamed from: n */
    protected Paint f9279n;

    /* renamed from: o */
    protected Paint f9280o;

    /* renamed from: p */
    protected Paint f9281p;

    /* renamed from: q */
    protected Paint f9282q;

    /* renamed from: r */
    protected Paint f9283r;

    /* renamed from: s */
    protected Paint f9284s;

    /* renamed from: t */
    List<Calendar> f9285t;

    /* renamed from: u */
    protected int f9286u;

    /* renamed from: v */
    protected int f9287v;

    /* renamed from: w */
    protected float f9288w;

    /* renamed from: x */
    protected float f9289x;

    /* renamed from: y */
    protected float f9290y;

    /* renamed from: z */
    protected int f9291z;

    public YearView(Context context) {
        this(context, null);
    }

    public YearView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9271f = new Paint();
        this.f9272g = new Paint();
        this.f9273h = new Paint();
        this.f9274i = new Paint();
        this.f9275j = new Paint();
        this.f9276k = new Paint();
        this.f9277l = new Paint();
        this.f9278m = new Paint();
        this.f9279n = new Paint();
        this.f9280o = new Paint();
        this.f9281p = new Paint();
        this.f9282q = new Paint();
        this.f9283r = new Paint();
        this.f9284s = new Paint();
        m11307d();
    }

    /* renamed from: a */
    private void m11305a() {
        List<Calendar.Scheme> list;
        Map<String, Calendar> map = this.f9270c.f9354m0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (Calendar calendar : this.f9285t) {
            if (this.f9270c.f9354m0.containsKey(calendar.toString())) {
                Calendar calendar2 = this.f9270c.f9354m0.get(calendar.toString());
                calendar.setScheme(TextUtils.isEmpty(calendar2.getScheme()) ? this.f9270c.m11376E() : calendar2.getScheme());
                calendar.setSchemeColor(calendar2.getSchemeColor());
                list = calendar2.getSchemes();
            } else {
                calendar.setScheme("");
                calendar.setSchemeColor(0);
                list = null;
            }
            calendar.setSchemes(list);
        }
    }

    /* renamed from: b */
    private void m11306b(Canvas canvas, Calendar calendar, int i6, int i7, int i8) {
        int m11421g0 = (i7 * this.f9287v) + this.f9270c.m11421g0();
        int monthViewTop = (i6 * this.f9286u) + getMonthViewTop();
        boolean equals = calendar.equals(this.f9270c.f9360p0);
        boolean hasScheme = calendar.hasScheme();
        if (hasScheme) {
            if ((equals ? mo11217j(canvas, calendar, m11421g0, monthViewTop, true) : false) || !equals) {
                this.f9277l.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f9270c.m11380G());
                mo11216i(canvas, calendar, m11421g0, monthViewTop);
            }
        } else if (equals) {
            mo11217j(canvas, calendar, m11421g0, monthViewTop, false);
        }
        mo11218k(canvas, calendar, m11421g0, monthViewTop, hasScheme, equals);
    }

    /* renamed from: d */
    private void m11307d() {
        this.f9271f.setAntiAlias(true);
        this.f9271f.setTextAlign(Paint.Align.CENTER);
        this.f9271f.setColor(-15658735);
        this.f9271f.setFakeBoldText(true);
        this.f9272g.setAntiAlias(true);
        this.f9272g.setTextAlign(Paint.Align.CENTER);
        this.f9272g.setColor(-1973791);
        this.f9272g.setFakeBoldText(true);
        this.f9273h.setAntiAlias(true);
        this.f9273h.setTextAlign(Paint.Align.CENTER);
        this.f9274i.setAntiAlias(true);
        this.f9274i.setTextAlign(Paint.Align.CENTER);
        this.f9275j.setAntiAlias(true);
        this.f9275j.setTextAlign(Paint.Align.CENTER);
        this.f9283r.setAntiAlias(true);
        this.f9283r.setFakeBoldText(true);
        this.f9284s.setAntiAlias(true);
        this.f9284s.setFakeBoldText(true);
        this.f9284s.setTextAlign(Paint.Align.CENTER);
        this.f9276k.setAntiAlias(true);
        this.f9276k.setTextAlign(Paint.Align.CENTER);
        this.f9279n.setAntiAlias(true);
        this.f9279n.setStyle(Paint.Style.FILL);
        this.f9279n.setTextAlign(Paint.Align.CENTER);
        this.f9279n.setColor(-1223853);
        this.f9279n.setFakeBoldText(true);
        this.f9280o.setAntiAlias(true);
        this.f9280o.setStyle(Paint.Style.FILL);
        this.f9280o.setTextAlign(Paint.Align.CENTER);
        this.f9280o.setColor(-1223853);
        this.f9280o.setFakeBoldText(true);
        this.f9277l.setAntiAlias(true);
        this.f9277l.setStyle(Paint.Style.FILL);
        this.f9277l.setStrokeWidth(2.0f);
        this.f9277l.setColor(-1052689);
        this.f9281p.setAntiAlias(true);
        this.f9281p.setTextAlign(Paint.Align.CENTER);
        this.f9281p.setColor(-65536);
        this.f9281p.setFakeBoldText(true);
        this.f9282q.setAntiAlias(true);
        this.f9282q.setTextAlign(Paint.Align.CENTER);
        this.f9282q.setColor(-65536);
        this.f9282q.setFakeBoldText(true);
        this.f9278m.setAntiAlias(true);
        this.f9278m.setStyle(Paint.Style.FILL);
        this.f9278m.setStrokeWidth(2.0f);
    }

    /* renamed from: f */
    private void m11308f(Canvas canvas) {
        mo11215g(canvas, this.f9291z, this.f9267A, this.f9270c.m11421g0(), this.f9270c.m11415d0(), getWidth() - (this.f9270c.m11421g0() * 2), this.f9270c.m11411b0() + this.f9270c.m11415d0());
    }

    private int getMonthViewTop() {
        return this.f9270c.m11415d0() + this.f9270c.m11411b0() + this.f9270c.m11413c0() + this.f9270c.m11427j0();
    }

    /* renamed from: h */
    private void m11309h(Canvas canvas) {
        int i6 = 0;
        int i7 = 0;
        while (i7 < this.f9269C) {
            int i8 = i6;
            for (int i9 = 0; i9 < 7; i9++) {
                Calendar calendar = this.f9285t.get(i8);
                if (i8 > this.f9285t.size() - this.f9268B) {
                    return;
                }
                if (calendar.isCurrentMonth()) {
                    m11306b(canvas, calendar, i7, i9, i8);
                }
                i8++;
            }
            i7++;
            i6 = i8;
        }
    }

    /* renamed from: l */
    private void m11310l(Canvas canvas) {
        if (this.f9270c.m11427j0() <= 0) {
            return;
        }
        int m11399R = this.f9270c.m11399R();
        if (m11399R > 0) {
            m11399R--;
        }
        int width = (getWidth() - (this.f9270c.m11421g0() * 2)) / 7;
        for (int i6 = 0; i6 < 7; i6++) {
            mo11219m(canvas, m11399R, this.f9270c.m11421g0() + (i6 * width), this.f9270c.m11411b0() + this.f9270c.m11415d0() + this.f9270c.m11413c0(), width, this.f9270c.m11427j0());
            m11399R++;
            if (m11399R >= 7) {
                m11399R = 0;
            }
        }
    }

    /* renamed from: c */
    final void m11311c(int i6, int i7) {
        this.f9291z = i6;
        this.f9267A = i7;
        this.f9268B = C1966b.m11347h(i6, i7, this.f9270c.m11399R());
        C1966b.m11352m(this.f9291z, this.f9267A, this.f9270c.m11399R());
        this.f9285t = C1966b.m11365z(this.f9291z, this.f9267A, this.f9270c.m11424i(), this.f9270c.m11399R());
        this.f9269C = 6;
        m11305a();
    }

    /* renamed from: e */
    final void m11312e(int i6, int i7) {
        Rect rect = new Rect();
        this.f9271f.getTextBounds("1", 0, 1, rect);
        int height = (rect.height() * 12) + getMonthViewTop();
        if (i7 < height) {
            i7 = height;
        }
        getLayoutParams().width = i6;
        getLayoutParams().height = i7;
        this.f9286u = (i7 - getMonthViewTop()) / 6;
        Paint.FontMetrics fontMetrics = this.f9271f.getFontMetrics();
        this.f9288w = ((this.f9286u / 2) - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f);
        Paint.FontMetrics fontMetrics2 = this.f9283r.getFontMetrics();
        this.f9289x = ((this.f9270c.m11411b0() / 2) - fontMetrics2.descent) + ((fontMetrics2.bottom - fontMetrics2.top) / 2.0f);
        Paint.FontMetrics fontMetrics3 = this.f9284s.getFontMetrics();
        this.f9290y = ((this.f9270c.m11427j0() / 2) - fontMetrics3.descent) + ((fontMetrics3.bottom - fontMetrics3.top) / 2.0f);
        invalidate();
    }

    /* renamed from: g */
    protected abstract void mo11215g(Canvas canvas, int i6, int i7, int i8, int i9, int i10, int i11);

    /* renamed from: i */
    protected abstract void mo11216i(Canvas canvas, Calendar calendar, int i6, int i7);

    /* renamed from: j */
    protected abstract boolean mo11217j(Canvas canvas, Calendar calendar, int i6, int i7, boolean z5);

    /* renamed from: k */
    protected abstract void mo11218k(Canvas canvas, Calendar calendar, int i6, int i7, boolean z5, boolean z6);

    /* renamed from: m */
    protected abstract void mo11219m(Canvas canvas, int i6, int i7, int i8, int i9, int i10);

    /* renamed from: n */
    protected void m11313n() {
    }

    /* renamed from: o */
    final void m11314o() {
        if (this.f9270c == null) {
            return;
        }
        this.f9271f.setTextSize(r0.m11409a0());
        this.f9279n.setTextSize(this.f9270c.m11409a0());
        this.f9272g.setTextSize(this.f9270c.m11409a0());
        this.f9281p.setTextSize(this.f9270c.m11409a0());
        this.f9280o.setTextSize(this.f9270c.m11409a0());
        this.f9279n.setColor(this.f9270c.m11423h0());
        this.f9271f.setColor(this.f9270c.m11407Z());
        this.f9272g.setColor(this.f9270c.m11407Z());
        this.f9281p.setColor(this.f9270c.m11406Y());
        this.f9280o.setColor(this.f9270c.m11425i0());
        this.f9283r.setTextSize(this.f9270c.m11419f0());
        this.f9283r.setColor(this.f9270c.m11417e0());
        this.f9284s.setColor(this.f9270c.m11429k0());
        this.f9284s.setTextSize(this.f9270c.m11431l0());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f9287v = (getWidth() - (this.f9270c.m11421g0() * 2)) / 7;
        m11313n();
        m11308f(canvas);
        m11310l(canvas);
        m11309h(canvas);
    }

    final void setup(C1967c c1967c) {
        this.f9270c = c1967c;
        m11314o();
    }
}
