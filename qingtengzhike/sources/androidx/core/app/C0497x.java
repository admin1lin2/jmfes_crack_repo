package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.core.content.C0502a;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.core.app.x */
/* loaded from: classes.dex */
public final class C0497x implements Iterable<Intent> {

    /* renamed from: c */
    private final ArrayList<Intent> f3101c = new ArrayList<>();

    /* renamed from: f */
    private final Context f3102f;

    /* renamed from: androidx.core.app.x$a */
    public interface a {
        /* renamed from: s */
        Intent mo322s();
    }

    private C0497x(Context context) {
        this.f3102f = context;
    }

    /* renamed from: e */
    public static C0497x m2875e(Context context) {
        return new C0497x(context);
    }

    /* renamed from: a */
    public C0497x m2876a(Intent intent) {
        this.f3101c.add(intent);
        return this;
    }

    /* renamed from: b */
    public C0497x m2877b(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.f3102f.getPackageManager());
        }
        if (component != null) {
            m2879d(component);
        }
        m2876a(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public C0497x m2878c(Activity activity) {
        Intent mo322s = activity instanceof a ? ((a) activity).mo322s() : null;
        if (mo322s == null) {
            mo322s = C0492s.m2865a(activity);
        }
        if (mo322s != null) {
            ComponentName component = mo322s.getComponent();
            if (component == null) {
                component = mo322s.resolveActivity(this.f3102f.getPackageManager());
            }
            m2879d(component);
            m2876a(mo322s);
        }
        return this;
    }

    /* renamed from: d */
    public C0497x m2879d(ComponentName componentName) {
        int size = this.f3101c.size();
        try {
            Context context = this.f3102f;
            while (true) {
                Intent m2866b = C0492s.m2866b(context, componentName);
                if (m2866b == null) {
                    return this;
                }
                this.f3101c.add(size, m2866b);
                context = this.f3102f;
                componentName = m2866b.getComponent();
            }
        } catch (PackageManager.NameNotFoundException e6) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e6);
        }
    }

    /* renamed from: f */
    public void m2880f() {
        m2881g(null);
    }

    /* renamed from: g */
    public void m2881g(Bundle bundle) {
        if (this.f3101c.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f3101c.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (C0502a.m2905j(this.f3102f, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f3102f.startActivity(intent);
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f3101c.iterator();
    }
}
