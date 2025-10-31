package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;
import java.util.Map;

/* renamed from: androidx.appcompat.app.n */
/* loaded from: classes.dex */
class C0143n {

    /* renamed from: a */
    private static Field f486a;

    /* renamed from: b */
    private static boolean f487b;

    /* renamed from: c */
    private static Class<?> f488c;

    /* renamed from: d */
    private static boolean f489d;

    /* renamed from: e */
    private static Field f490e;

    /* renamed from: f */
    private static boolean f491f;

    /* renamed from: g */
    private static Field f492g;

    /* renamed from: h */
    private static boolean f493h;

    /* renamed from: androidx.appcompat.app.n$a */
    static class a {
        /* renamed from: a */
        static void m511a(LongSparseArray longSparseArray) {
            longSparseArray.clear();
        }
    }

    /* renamed from: a */
    static void m506a(Resources resources) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 28) {
            return;
        }
        if (i6 >= 24) {
            m509d(resources);
        } else if (i6 >= 23) {
            m508c(resources);
        } else {
            m507b(resources);
        }
    }

    /* renamed from: b */
    private static void m507b(Resources resources) {
        Map map;
        if (!f487b) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f486a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e6) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e6);
            }
            f487b = true;
        }
        Field field = f486a;
        if (field != null) {
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException e7) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e7);
                map = null;
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m508c(android.content.res.Resources r4) {
        /*
            boolean r0 = androidx.appcompat.app.C0143n.f487b
            java.lang.String r1 = "ResourcesFlusher"
            if (r0 != 0) goto L1d
            r0 = 1
            java.lang.Class<android.content.res.Resources> r2 = android.content.res.Resources.class
            java.lang.String r3 = "mDrawableCache"
            java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch: java.lang.NoSuchFieldException -> L15
            androidx.appcompat.app.C0143n.f486a = r2     // Catch: java.lang.NoSuchFieldException -> L15
            r2.setAccessible(r0)     // Catch: java.lang.NoSuchFieldException -> L15
            goto L1b
        L15:
            r2 = move-exception
            java.lang.String r3 = "Could not retrieve Resources#mDrawableCache field"
            android.util.Log.e(r1, r3, r2)
        L1b:
            androidx.appcompat.app.C0143n.f487b = r0
        L1d:
            java.lang.reflect.Field r0 = androidx.appcompat.app.C0143n.f486a
            if (r0 == 0) goto L2c
            java.lang.Object r4 = r0.get(r4)     // Catch: java.lang.IllegalAccessException -> L26
            goto L2d
        L26:
            r4 = move-exception
            java.lang.String r0 = "Could not retrieve value from Resources#mDrawableCache"
            android.util.Log.e(r1, r0, r4)
        L2c:
            r4 = 0
        L2d:
            if (r4 != 0) goto L30
            return
        L30:
            m510e(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.C0143n.m508c(android.content.res.Resources):void");
    }

    /* renamed from: d */
    private static void m509d(Resources resources) {
        Object obj;
        if (!f493h) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f492g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e6) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e6);
            }
            f493h = true;
        }
        Field field = f492g;
        if (field == null) {
            return;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException e7) {
            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e7);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!f487b) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f486a = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException e8) {
                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e8);
            }
            f487b = true;
        }
        Field field2 = f486a;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException e9) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e9);
            }
        }
        if (obj2 != null) {
            m510e(obj2);
        }
    }

    /* renamed from: e */
    private static void m510e(Object obj) {
        LongSparseArray longSparseArray;
        if (!f489d) {
            try {
                f488c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e6) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e6);
            }
            f489d = true;
        }
        Class<?> cls = f488c;
        if (cls == null) {
            return;
        }
        if (!f491f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f490e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e7) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e7);
            }
            f491f = true;
        }
        Field field = f490e;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e8) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e8);
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            a.m511a(longSparseArray);
        }
    }
}
