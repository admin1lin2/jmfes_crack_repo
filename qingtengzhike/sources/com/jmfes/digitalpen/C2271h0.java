package com.jmfes.digitalpen;

import android.graphics.Path;
import android.graphics.PathMeasure;
import com.google.gson.C1906d;
import com.google.gson.C1908f;
import com.google.gson.C1927l;
import java.util.ArrayList;

/* renamed from: com.jmfes.digitalpen.h0 */
/* loaded from: classes.dex */
public class C2271h0 {

    /* renamed from: a */
    private static final C1906d f10990a = new C1906d();

    /* renamed from: a */
    public static float[] m12321a(String str) {
        C1908f m11050d = new C1927l().m11120b(str).m11050d();
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < m11050d.size(); i6++) {
            C1908f m11050d2 = m11050d.m11048n(i6).m11050d();
            arrayList.add(Float.valueOf(m11050d2.m11048n(0).mo11043b()));
            arrayList.add(Float.valueOf(m11050d2.m11048n(1).mo11043b()));
        }
        int size = arrayList.size();
        float[] fArr = new float[size];
        for (int i7 = 0; i7 < size; i7++) {
            fArr[i7] = ((Float) arrayList.get(i7)).floatValue();
        }
        return fArr;
    }

    /* renamed from: b */
    public static Path m12322b(String str) {
        Path path = new Path();
        float[] m12321a = m12321a(str);
        for (int i6 = 0; i6 < m12321a.length; i6 += 2) {
            if (i6 == 0) {
                path.moveTo(m12321a[i6], m12321a[i6 + 1]);
            } else {
                path.lineTo(m12321a[i6], m12321a[i6 + 1]);
            }
        }
        return path;
    }

    /* renamed from: c */
    public static String m12323c(Path path) {
        ArrayList arrayList = new ArrayList();
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        do {
            float length = pathMeasure.getLength();
            for (float f6 = 0.0f; f6 <= length; f6 += 5.0f) {
                if (pathMeasure.getPosTan(f6, fArr, null)) {
                    arrayList.add(new float[]{fArr[0], fArr[1]});
                }
            }
        } while (pathMeasure.nextContour());
        return f10990a.m11022r(arrayList);
    }
}
