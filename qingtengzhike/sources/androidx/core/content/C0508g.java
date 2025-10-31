package androidx.core.content;

import android.content.Context;
import android.os.Process;
import androidx.core.app.C0485l;
import androidx.core.util.C0617c;

/* renamed from: androidx.core.content.g */
/* loaded from: classes.dex */
public final class C0508g {
    /* renamed from: a */
    public static int m2922a(Context context, String str, int i6, int i7, String str2) {
        if (context.checkPermission(str, i6, i7) == -1) {
            return -1;
        }
        String m2848c = C0485l.m2848c(str);
        if (m2848c == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i7);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return (Process.myUid() == i7 && C0617c.m3349a(context.getPackageName(), str2) ? C0485l.m2846a(context, i7, m2848c, str2) : C0485l.m2847b(context, m2848c, str2)) == 0 ? 0 : -2;
    }

    /* renamed from: b */
    public static int m2923b(Context context, String str) {
        return m2922a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
