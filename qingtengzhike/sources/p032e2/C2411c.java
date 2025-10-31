package p032e2;

import com.contrarywind.view.WheelView;
import java.util.TimerTask;

/* renamed from: e2.c */
/* loaded from: classes.dex */
public final class C2411c extends TimerTask {

    /* renamed from: c */
    private int f11733c = Integer.MAX_VALUE;

    /* renamed from: f */
    private int f11734f = 0;

    /* renamed from: g */
    private int f11735g;

    /* renamed from: h */
    private final WheelView f11736h;

    public C2411c(WheelView wheelView, int i6) {
        this.f11736h = wheelView;
        this.f11735g = i6;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.f11733c == Integer.MAX_VALUE) {
            this.f11733c = this.f11735g;
        }
        int i6 = this.f11733c;
        int i7 = (int) (i6 * 0.1f);
        this.f11734f = i7;
        if (i7 == 0) {
            if (i6 < 0) {
                this.f11734f = -1;
            } else {
                this.f11734f = 1;
            }
        }
        if (Math.abs(i6) <= 1) {
            this.f11736h.m8202b();
            this.f11736h.getHandler().sendEmptyMessage(3000);
            return;
        }
        WheelView wheelView = this.f11736h;
        wheelView.setTotalScrollY(wheelView.getTotalScrollY() + this.f11734f);
        if (!this.f11736h.m8205j()) {
            float itemHeight = this.f11736h.getItemHeight();
            float itemsCount = ((this.f11736h.getItemsCount() - 1) - this.f11736h.getInitPosition()) * itemHeight;
            if (this.f11736h.getTotalScrollY() <= (-this.f11736h.getInitPosition()) * itemHeight || this.f11736h.getTotalScrollY() >= itemsCount) {
                WheelView wheelView2 = this.f11736h;
                wheelView2.setTotalScrollY(wheelView2.getTotalScrollY() - this.f11734f);
                this.f11736h.m8202b();
                this.f11736h.getHandler().sendEmptyMessage(3000);
                return;
            }
        }
        this.f11736h.getHandler().sendEmptyMessage(1000);
        this.f11733c -= this.f11734f;
    }
}
