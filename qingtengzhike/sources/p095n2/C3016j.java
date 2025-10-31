package p095n2;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* renamed from: n2.j */
/* loaded from: classes.dex */
public class C3016j {

    /* renamed from: a */
    private long f13159a;

    /* renamed from: b */
    private long f13160b;

    /* renamed from: c */
    private TimeInterpolator f13161c;

    /* renamed from: d */
    private int f13162d;

    /* renamed from: e */
    private int f13163e;

    public C3016j(long j6, long j7) {
        this.f13161c = null;
        this.f13162d = 0;
        this.f13163e = 1;
        this.f13159a = j6;
        this.f13160b = j7;
    }

    public C3016j(long j6, long j7, TimeInterpolator timeInterpolator) {
        this.f13162d = 0;
        this.f13163e = 1;
        this.f13159a = j6;
        this.f13160b = j7;
        this.f13161c = timeInterpolator;
    }

    /* renamed from: b */
    static C3016j m15269b(ValueAnimator valueAnimator) {
        C3016j c3016j = new C3016j(valueAnimator.getStartDelay(), valueAnimator.getDuration(), m15270f(valueAnimator));
        c3016j.f13162d = valueAnimator.getRepeatCount();
        c3016j.f13163e = valueAnimator.getRepeatMode();
        return c3016j;
    }

    /* renamed from: f */
    private static TimeInterpolator m15270f(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        return ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) ? C3008b.f13145b : interpolator instanceof AccelerateInterpolator ? C3008b.f13146c : interpolator instanceof DecelerateInterpolator ? C3008b.f13147d : interpolator;
    }

    /* renamed from: a */
    public void m15271a(Animator animator) {
        animator.setStartDelay(m15272c());
        animator.setDuration(m15273d());
        animator.setInterpolator(m15274e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(m15275g());
            valueAnimator.setRepeatMode(m15276h());
        }
    }

    /* renamed from: c */
    public long m15272c() {
        return this.f13159a;
    }

    /* renamed from: d */
    public long m15273d() {
        return this.f13160b;
    }

    /* renamed from: e */
    public TimeInterpolator m15274e() {
        TimeInterpolator timeInterpolator = this.f13161c;
        return timeInterpolator != null ? timeInterpolator : C3008b.f13145b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3016j)) {
            return false;
        }
        C3016j c3016j = (C3016j) obj;
        if (m15272c() == c3016j.m15272c() && m15273d() == c3016j.m15273d() && m15275g() == c3016j.m15275g() && m15276h() == c3016j.m15276h()) {
            return m15274e().getClass().equals(c3016j.m15274e().getClass());
        }
        return false;
    }

    /* renamed from: g */
    public int m15275g() {
        return this.f13162d;
    }

    /* renamed from: h */
    public int m15276h() {
        return this.f13163e;
    }

    public int hashCode() {
        return (((((((((int) (m15272c() ^ (m15272c() >>> 32))) * 31) + ((int) (m15273d() ^ (m15273d() >>> 32)))) * 31) + m15274e().getClass().hashCode()) * 31) + m15275g()) * 31) + m15276h();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m15272c() + " duration: " + m15273d() + " interpolator: " + m15274e().getClass() + " repeatCount: " + m15275g() + " repeatMode: " + m15276h() + "}\n";
    }
}
