package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.haibin.calendarview.Calendar;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class BaseView extends View implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: c */
    C1967c f9166c;

    /* renamed from: f */
    protected Paint f9167f;

    /* renamed from: g */
    protected Paint f9168g;

    /* renamed from: h */
    protected Paint f9169h;

    /* renamed from: i */
    protected Paint f9170i;

    /* renamed from: j */
    protected Paint f9171j;

    /* renamed from: k */
    protected Paint f9172k;

    /* renamed from: l */
    protected Paint f9173l;

    /* renamed from: m */
    protected Paint f9174m;

    /* renamed from: n */
    protected Paint f9175n;

    /* renamed from: o */
    protected Paint f9176o;

    /* renamed from: p */
    protected Paint f9177p;

    /* renamed from: q */
    protected Paint f9178q;

    /* renamed from: r */
    CalendarLayout f9179r;

    /* renamed from: s */
    List<Calendar> f9180s;

    /* renamed from: t */
    protected int f9181t;

    /* renamed from: u */
    protected int f9182u;

    /* renamed from: v */
    protected float f9183v;

    /* renamed from: w */
    float f9184w;

    /* renamed from: x */
    float f9185x;

    /* renamed from: y */
    boolean f9186y;

    /* renamed from: z */
    int f9187z;

    public BaseView(Context context) {
        this(context, null);
    }

    public BaseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9167f = new Paint();
        this.f9168g = new Paint();
        this.f9169h = new Paint();
        this.f9170i = new Paint();
        this.f9171j = new Paint();
        this.f9172k = new Paint();
        this.f9173l = new Paint();
        this.f9174m = new Paint();
        this.f9175n = new Paint();
        this.f9176o = new Paint();
        this.f9177p = new Paint();
        this.f9178q = new Paint();
        this.f9186y = true;
        this.f9187z = -1;
        m11143c(context);
    }

    /* renamed from: c */
    private void m11143c(Context context) {
        this.f9167f.setAntiAlias(true);
        this.f9167f.setTextAlign(Paint.Align.CENTER);
        this.f9167f.setColor(-15658735);
        this.f9167f.setFakeBoldText(true);
        this.f9167f.setTextSize(C1966b.m11342c(context, 14.0f));
        this.f9168g.setAntiAlias(true);
        this.f9168g.setTextAlign(Paint.Align.CENTER);
        this.f9168g.setColor(-1973791);
        this.f9168g.setFakeBoldText(true);
        this.f9168g.setTextSize(C1966b.m11342c(context, 14.0f));
        this.f9169h.setAntiAlias(true);
        this.f9169h.setTextAlign(Paint.Align.CENTER);
        this.f9170i.setAntiAlias(true);
        this.f9170i.setTextAlign(Paint.Align.CENTER);
        this.f9171j.setAntiAlias(true);
        this.f9171j.setTextAlign(Paint.Align.CENTER);
        this.f9172k.setAntiAlias(true);
        this.f9172k.setTextAlign(Paint.Align.CENTER);
        this.f9175n.setAntiAlias(true);
        this.f9175n.setStyle(Paint.Style.FILL);
        this.f9175n.setTextAlign(Paint.Align.CENTER);
        this.f9175n.setColor(-1223853);
        this.f9175n.setFakeBoldText(true);
        this.f9175n.setTextSize(C1966b.m11342c(context, 14.0f));
        this.f9176o.setAntiAlias(true);
        this.f9176o.setStyle(Paint.Style.FILL);
        this.f9176o.setTextAlign(Paint.Align.CENTER);
        this.f9176o.setColor(-1223853);
        this.f9176o.setFakeBoldText(true);
        this.f9176o.setTextSize(C1966b.m11342c(context, 14.0f));
        this.f9173l.setAntiAlias(true);
        this.f9173l.setStyle(Paint.Style.FILL);
        this.f9173l.setStrokeWidth(2.0f);
        this.f9173l.setColor(-1052689);
        this.f9177p.setAntiAlias(true);
        this.f9177p.setTextAlign(Paint.Align.CENTER);
        this.f9177p.setColor(-65536);
        this.f9177p.setFakeBoldText(true);
        this.f9177p.setTextSize(C1966b.m11342c(context, 14.0f));
        this.f9178q.setAntiAlias(true);
        this.f9178q.setTextAlign(Paint.Align.CENTER);
        this.f9178q.setColor(-65536);
        this.f9178q.setFakeBoldText(true);
        this.f9178q.setTextSize(C1966b.m11342c(context, 14.0f));
        this.f9174m.setAntiAlias(true);
        this.f9174m.setStyle(Paint.Style.FILL);
        this.f9174m.setStrokeWidth(2.0f);
        setOnClickListener(this);
        setOnLongClickListener(this);
    }

    /* renamed from: a */
    final void m11144a() {
        List<Calendar.Scheme> list;
        Map<String, Calendar> map = this.f9166c.f9354m0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (Calendar calendar : this.f9180s) {
            if (this.f9166c.f9354m0.containsKey(calendar.toString())) {
                Calendar calendar2 = this.f9166c.f9354m0.get(calendar.toString());
                if (calendar2 != null) {
                    calendar.setScheme(TextUtils.isEmpty(calendar2.getScheme()) ? this.f9166c.m11376E() : calendar2.getScheme());
                    calendar.setSchemeColor(calendar2.getSchemeColor());
                    list = calendar2.getSchemes();
                }
            } else {
                calendar.setScheme("");
                calendar.setSchemeColor(0);
                list = null;
            }
            calendar.setSchemes(list);
        }
    }

    /* renamed from: b */
    protected void m11145b() {
    }

    /* renamed from: d */
    protected final boolean m11146d(Calendar calendar) {
        C1967c c1967c = this.f9166c;
        return c1967c != null && C1966b.m11335C(calendar, c1967c);
    }

    /* renamed from: e */
    protected final boolean m11147e(Calendar calendar) {
        this.f9166c.getClass();
        return false;
    }

    /* renamed from: f */
    protected abstract void mo11135f();

    /* renamed from: g */
    final void m11148g() {
        for (Calendar calendar : this.f9180s) {
            calendar.setScheme("");
            calendar.setSchemeColor(0);
            calendar.setSchemes(null);
        }
    }

    /* renamed from: h */
    final void m11149h() {
        Map<String, Calendar> map = this.f9166c.f9354m0;
        if (map == null || map.size() == 0) {
            m11148g();
        } else {
            m11144a();
        }
        invalidate();
    }

    /* renamed from: i */
    void mo11136i() {
        this.f9181t = this.f9166c.m11416e();
        Paint.FontMetrics fontMetrics = this.f9167f.getFontMetrics();
        this.f9183v = ((this.f9181t / 2) - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f);
    }

    /* renamed from: j */
    final void m11150j() {
        C1967c c1967c = this.f9166c;
        if (c1967c == null) {
            return;
        }
        this.f9177p.setColor(c1967c.m11422h());
        this.f9178q.setColor(this.f9166c.m11420g());
        this.f9167f.setColor(this.f9166c.m11428k());
        this.f9168g.setColor(this.f9166c.m11372C());
        this.f9169h.setColor(this.f9166c.m11426j());
        this.f9170i.setColor(this.f9166c.m11386J());
        this.f9176o.setColor(this.f9166c.m11388K());
        this.f9171j.setColor(this.f9166c.m11370B());
        this.f9172k.setColor(this.f9166c.m11374D());
        this.f9173l.setColor(this.f9166c.m11380G());
        this.f9175n.setColor(this.f9166c.m11378F());
        this.f9167f.setTextSize(this.f9166c.m11430l());
        this.f9168g.setTextSize(this.f9166c.m11430l());
        this.f9177p.setTextSize(this.f9166c.m11430l());
        this.f9175n.setTextSize(this.f9166c.m11430l());
        this.f9176o.setTextSize(this.f9166c.m11430l());
        this.f9169h.setTextSize(this.f9166c.m11433n());
        this.f9170i.setTextSize(this.f9166c.m11433n());
        this.f9178q.setTextSize(this.f9166c.m11433n());
        this.f9171j.setTextSize(this.f9166c.m11433n());
        this.f9172k.setTextSize(this.f9166c.m11433n());
        this.f9174m.setStyle(Paint.Style.FILL);
        this.f9174m.setColor(this.f9166c.m11390L());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f9184w = motionEvent.getX();
            this.f9185x = motionEvent.getY();
            this.f9186y = true;
        } else if (action == 1) {
            this.f9184w = motionEvent.getX();
            this.f9185x = motionEvent.getY();
        } else if (action == 2 && this.f9186y) {
            this.f9186y = Math.abs(motionEvent.getY() - this.f9185x) <= 50.0f;
        }
        return super.onTouchEvent(motionEvent);
    }

    final void setup(C1967c c1967c) {
        this.f9166c = c1967c;
        m11150j();
        mo11136i();
        m11145b();
    }
}
