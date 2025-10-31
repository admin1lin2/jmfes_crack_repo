package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.bumptech.glide.load.engine.v */
/* loaded from: classes.dex */
class C1439v {

    /* renamed from: a */
    private boolean f6510a;

    /* renamed from: b */
    private final Handler f6511b = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: com.bumptech.glide.load.engine.v$a */
    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((InterfaceC1436s) message.obj).mo7900a();
            return true;
        }
    }

    C1439v() {
    }

    /* renamed from: a */
    synchronized void m7921a(InterfaceC1436s<?> interfaceC1436s, boolean z5) {
        if (!this.f6510a && !z5) {
            this.f6510a = true;
            interfaceC1436s.mo7900a();
            this.f6510a = false;
        }
        this.f6511b.obtainMessage(1, interfaceC1436s).sendToTarget();
    }
}
