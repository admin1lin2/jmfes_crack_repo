package p032e2;

import android.os.Handler;
import android.os.Message;
import com.contrarywind.view.WheelView;

/* renamed from: e2.b */
/* loaded from: classes.dex */
public final class HandlerC2410b extends Handler {

    /* renamed from: a */
    private final WheelView f11732a;

    public HandlerC2410b(WheelView wheelView) {
        this.f11732a = wheelView;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i6 = message.what;
        if (i6 == 1000) {
            this.f11732a.invalidate();
        } else if (i6 == 2000) {
            this.f11732a.m8208t(WheelView.ACTION.FLING);
        } else {
            if (i6 != 3000) {
                return;
            }
            this.f11732a.m8206o();
        }
    }
}
