package com.jmfes.digitalpen;

import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.Log;

/* renamed from: com.jmfes.digitalpen.o0 */
/* loaded from: classes.dex */
public class C2285o0 {
    /* renamed from: a */
    public static boolean m12342a(Path path, Path path2) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        RectF rectF2 = new RectF();
        path2.computeBounds(rectF2, true);
        Path m12344c = m12344c(path);
        Path m12344c2 = m12344c(path2);
        Region m12343b = m12343b(m12344c, rectF);
        Region m12343b2 = m12343b(m12344c2, rectF2);
        return !m12343b.quickReject(m12343b2) && m12343b.op(m12343b2, Region.Op.INTERSECT);
    }

    /* renamed from: b */
    private static Region m12343b(Path path, RectF rectF) {
        Log.d("bounds", rectF.toString());
        Region region = new Region();
        region.setPath(path, new Region((int) (rectF.left - 5.0f), (int) (rectF.top - 5.0f), (int) (rectF.right + 5.0f), (int) (rectF.bottom + 5.0f)));
        return region;
    }

    /* renamed from: c */
    private static Path m12344c(Path path) {
        Path path2 = new Path(path);
        if (!path2.isConvex()) {
            path2.close();
        }
        return path2;
    }
}
