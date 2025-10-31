package p085m;

import java.util.Arrays;
import java.util.HashMap;

/* renamed from: m.d */
/* loaded from: classes.dex */
public class C2946d {

    /* renamed from: a */
    HashMap<Object, HashMap<String, float[]>> f12939a = new HashMap<>();

    /* renamed from: a */
    public float m15128a(Object obj, String str, int i6) {
        HashMap<String, float[]> hashMap;
        float[] fArr;
        if (this.f12939a.containsKey(obj) && (hashMap = this.f12939a.get(obj)) != null && hashMap.containsKey(str) && (fArr = hashMap.get(str)) != null && fArr.length > i6) {
            return fArr[i6];
        }
        return Float.NaN;
    }

    /* renamed from: b */
    public void m15129b(Object obj, String str, int i6, float f6) {
        HashMap<String, float[]> hashMap;
        if (this.f12939a.containsKey(obj)) {
            hashMap = this.f12939a.get(obj);
            if (hashMap == null) {
                hashMap = new HashMap<>();
            }
            if (hashMap.containsKey(str)) {
                float[] fArr = hashMap.get(str);
                if (fArr == null) {
                    fArr = new float[0];
                }
                if (fArr.length <= i6) {
                    fArr = Arrays.copyOf(fArr, i6 + 1);
                }
                fArr[i6] = f6;
                hashMap.put(str, fArr);
                return;
            }
            float[] fArr2 = new float[i6 + 1];
            fArr2[i6] = f6;
            hashMap.put(str, fArr2);
        } else {
            hashMap = new HashMap<>();
            float[] fArr3 = new float[i6 + 1];
            fArr3[i6] = f6;
            hashMap.put(str, fArr3);
        }
        this.f12939a.put(obj, hashMap);
    }
}
