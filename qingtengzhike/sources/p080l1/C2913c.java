package p080l1;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p045g1.C2470d;
import p045g1.InterfaceC2467a;
import p169z1.C3496a;

/* renamed from: l1.c */
/* loaded from: classes.dex */
public class C2913c implements InterfaceC2467a<ByteBuffer> {
    @Override // p045g1.InterfaceC2467a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo7970b(ByteBuffer byteBuffer, File file, C2470d c2470d) {
        try {
            C3496a.m17312e(byteBuffer, file);
            return true;
        } catch (IOException e6) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e6);
            }
            return false;
        }
    }
}
