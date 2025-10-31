package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;
import p113q.AbstractC3272d;

/* renamed from: androidx.constraintlayout.motion.widget.d */
/* loaded from: classes.dex */
public abstract class AbstractC0417d {

    /* renamed from: f */
    public static int f2220f = -1;

    /* renamed from: a */
    int f2221a;

    /* renamed from: b */
    int f2222b;

    /* renamed from: c */
    String f2223c;

    /* renamed from: d */
    protected int f2224d;

    /* renamed from: e */
    HashMap<String, ConstraintAttribute> f2225e;

    public AbstractC0417d() {
        int i6 = f2220f;
        this.f2221a = i6;
        this.f2222b = i6;
        this.f2223c = null;
    }

    /* renamed from: a */
    public abstract void mo2152a(HashMap<String, AbstractC3272d> hashMap);

    @Override // 
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC0417d clone();

    /* renamed from: c */
    public AbstractC0417d mo2154c(AbstractC0417d abstractC0417d) {
        this.f2221a = abstractC0417d.f2221a;
        this.f2222b = abstractC0417d.f2222b;
        this.f2223c = abstractC0417d.f2223c;
        this.f2224d = abstractC0417d.f2224d;
        this.f2225e = abstractC0417d.f2225e;
        return this;
    }

    /* renamed from: d */
    abstract void mo2155d(HashSet<String> hashSet);

    /* renamed from: e */
    abstract void mo2156e(Context context, AttributeSet attributeSet);

    /* renamed from: f */
    boolean m2157f(String str) {
        String str2 = this.f2223c;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    /* renamed from: g */
    public void m2158g(int i6) {
        this.f2221a = i6;
    }

    /* renamed from: h */
    public void mo2159h(HashMap<String, Integer> hashMap) {
    }

    /* renamed from: i */
    public AbstractC0417d m2160i(int i6) {
        this.f2222b = i6;
        return this;
    }

    /* renamed from: j */
    boolean m2161j(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }

    /* renamed from: k */
    float m2162k(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    /* renamed from: l */
    int m2163l(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }
}
