package p170z2;

import android.content.ContentResolver;
import android.provider.Settings;

/* renamed from: z2.a */
/* loaded from: classes.dex */
public class C3507a {
    /* renamed from: a */
    public float m17361a(ContentResolver contentResolver) {
        return Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
    }
}
