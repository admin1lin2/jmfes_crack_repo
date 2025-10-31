package p121r1;

import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import java.io.File;
import java.io.IOException;
import p045g1.C2470d;
import p045g1.InterfaceC2472f;
import p169z1.C3496a;

/* renamed from: r1.d */
/* loaded from: classes.dex */
public class C3294d implements InterfaceC2472f<C3293c> {
    @Override // p045g1.InterfaceC2472f
    /* renamed from: a */
    public EncodeStrategy mo7969a(C2470d c2470d) {
        return EncodeStrategy.SOURCE;
    }

    @Override // p045g1.InterfaceC2467a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo7970b(InterfaceC1436s<C3293c> interfaceC1436s, File file, C2470d c2470d) {
        try {
            C3496a.m17312e(interfaceC1436s.get().m16586c(), file);
            return true;
        } catch (IOException e6) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e6);
            }
            return false;
        }
    }
}
