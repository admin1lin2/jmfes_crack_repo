package p007b;

import android.content.Intent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.C2644a0;
import kotlin.collections.C2658i;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2704f;

/* renamed from: b.b */
/* loaded from: classes.dex */
public final class C1329b extends AbstractC1328a<String[], Map<String, Boolean>> {

    /* renamed from: a */
    public static final a f6024a = new a(null);

    /* renamed from: b.b$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }
    }

    @Override // p007b.AbstractC1328a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map<String, Boolean> mo4840a(int i6, Intent intent) {
        Map<String, Boolean> m13981d;
        List m14037n;
        List m14139c0;
        Map<String, Boolean> m13984g;
        Map<String, Boolean> m13981d2;
        Map<String, Boolean> m13981d3;
        if (i6 != -1) {
            m13981d3 = C2644a0.m13981d();
            return m13981d3;
        }
        if (intent == null) {
            m13981d2 = C2644a0.m13981d();
            return m13981d2;
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            m13981d = C2644a0.m13981d();
            return m13981d;
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i7 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i7 == 0));
        }
        m14037n = C2658i.m14037n(stringArrayExtra);
        m14139c0 = C2670u.m14139c0(m14037n, arrayList);
        m13984g = C2644a0.m13984g(m14139c0);
        return m13984g;
    }
}
