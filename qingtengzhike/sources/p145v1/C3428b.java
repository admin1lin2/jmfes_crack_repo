package p145v1;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* renamed from: v1.b */
/* loaded from: classes.dex */
public final class C3428b {

    /* renamed from: a */
    private final List<ImageHeaderParser> f14342a = new ArrayList();

    /* renamed from: a */
    public synchronized void m16982a(ImageHeaderParser imageHeaderParser) {
        this.f14342a.add(imageHeaderParser);
    }

    /* renamed from: b */
    public synchronized List<ImageHeaderParser> m16983b() {
        return this.f14342a;
    }
}
