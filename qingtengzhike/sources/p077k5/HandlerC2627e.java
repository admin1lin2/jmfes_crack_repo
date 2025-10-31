package p077k5;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import org.greenrobot.eventbus.EventBusException;

/* renamed from: k5.e */
/* loaded from: classes.dex */
public class HandlerC2627e extends Handler implements InterfaceC2633k {

    /* renamed from: c */
    private final C2632j f12371c;

    /* renamed from: f */
    private final int f12372f;

    /* renamed from: g */
    private final C2625c f12373g;

    /* renamed from: h */
    private boolean f12374h;

    protected HandlerC2627e(C2625c c2625c, Looper looper, int i6) {
        super(looper);
        this.f12373g = c2625c;
        this.f12372f = i6;
        this.f12371c = new C2632j();
    }

    @Override // p077k5.InterfaceC2633k
    /* renamed from: a */
    public void mo13924a(C2638p c2638p, Object obj) {
        C2631i m13953a = C2631i.m13953a(c2638p, obj);
        synchronized (this) {
            this.f12371c.m13955a(m13953a);
            if (!this.f12374h) {
                this.f12374h = true;
                if (!sendMessage(obtainMessage())) {
                    throw new EventBusException("Could not send handler message");
                }
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long uptimeMillis = SystemClock.uptimeMillis();
            do {
                C2631i m13956b = this.f12371c.m13956b();
                if (m13956b == null) {
                    synchronized (this) {
                        m13956b = this.f12371c.m13956b();
                        if (m13956b == null) {
                            return;
                        }
                    }
                }
                this.f12373g.m13938g(m13956b);
            } while (SystemClock.uptimeMillis() - uptimeMillis < this.f12372f);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.f12374h = true;
        } finally {
            this.f12374h = false;
        }
    }
}
