package p032e2;

import android.os.Handler;
import com.contrarywind.view.WheelView;
import java.util.TimerTask;

/* renamed from: e2.a */
/* loaded from: classes.dex */
public final class C2409a extends TimerTask {

    /* renamed from: c */
    private float f11729c = 2.1474836E9f;

    /* renamed from: f */
    private final float f11730f;

    /* renamed from: g */
    private final WheelView f11731g;

    public C2409a(WheelView wheelView, float f6) {
        this.f11731g = wheelView;
        this.f11730f = f6;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        Handler handler;
        int i6;
        if (this.f11729c == 2.1474836E9f) {
            if (Math.abs(this.f11730f) > 2000.0f) {
                this.f11729c = this.f11730f <= 0.0f ? -2000.0f : 2000.0f;
            } else {
                this.f11729c = this.f11730f;
            }
        }
        if (Math.abs(this.f11729c) < 0.0f || Math.abs(this.f11729c) > 20.0f) {
            int i7 = (int) (this.f11729c / 100.0f);
            WheelView wheelView = this.f11731g;
            float f6 = i7;
            wheelView.setTotalScrollY(wheelView.getTotalScrollY() - f6);
            if (!this.f11731g.m8205j()) {
                float itemHeight = this.f11731g.getItemHeight();
                float f7 = (-this.f11731g.getInitPosition()) * itemHeight;
                float itemsCount = ((this.f11731g.getItemsCount() - 1) - this.f11731g.getInitPosition()) * itemHeight;
                double d6 = itemHeight * 0.25d;
                if (this.f11731g.getTotalScrollY() - d6 < f7) {
                    f7 = this.f11731g.getTotalScrollY() + f6;
                } else if (this.f11731g.getTotalScrollY() + d6 > itemsCount) {
                    itemsCount = this.f11731g.getTotalScrollY() + f6;
                }
                if (this.f11731g.getTotalScrollY() <= f7) {
                    this.f11729c = 40.0f;
                    this.f11731g.setTotalScrollY((int) f7);
                } else if (this.f11731g.getTotalScrollY() >= itemsCount) {
                    this.f11731g.setTotalScrollY((int) itemsCount);
                    this.f11729c = -40.0f;
                }
            }
            float f8 = this.f11729c;
            this.f11729c = f8 < 0.0f ? f8 + 20.0f : f8 - 20.0f;
            handler = this.f11731g.getHandler();
            i6 = 1000;
        } else {
            this.f11731g.m8202b();
            handler = this.f11731g.getHandler();
            i6 = 2000;
        }
        handler.sendEmptyMessage(i6);
    }
}
