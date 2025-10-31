package com.google.gson;

import com.google.gson.internal.C1917a;
import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigInteger;

/* renamed from: com.google.gson.m */
/* loaded from: classes.dex */
public final class C1928m extends AbstractC1911i {

    /* renamed from: f */
    private static final Class<?>[] f9156f = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};

    /* renamed from: c */
    private Object f9157c;

    public C1928m(Boolean bool) {
        m11130u(bool);
    }

    public C1928m(Number number) {
        m11130u(number);
    }

    public C1928m(String str) {
        m11130u(str);
    }

    /* renamed from: q */
    private static boolean m11122q(C1928m c1928m) {
        Object obj = c1928m.f9157c;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    /* renamed from: s */
    private static boolean m11123s(Object obj) {
        if (obj instanceof String) {
            return true;
        }
        Class<?> cls = obj.getClass();
        for (Class<?> cls2 : f9156f) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.gson.AbstractC1911i
    /* renamed from: a */
    public boolean mo11042a() {
        return m11127p() ? m11124m().booleanValue() : Boolean.parseBoolean(mo11046h());
    }

    @Override // com.google.gson.AbstractC1911i
    /* renamed from: b */
    public float mo11043b() {
        return m11128r() ? m11126o().floatValue() : Float.parseFloat(mo11046h());
    }

    @Override // com.google.gson.AbstractC1911i
    /* renamed from: c */
    public int mo11044c() {
        return m11128r() ? m11126o().intValue() : Integer.parseInt(mo11046h());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1928m.class != obj.getClass()) {
            return false;
        }
        C1928m c1928m = (C1928m) obj;
        if (this.f9157c == null) {
            return c1928m.f9157c == null;
        }
        if (m11122q(this) && m11122q(c1928m)) {
            return m11126o().longValue() == c1928m.m11126o().longValue();
        }
        Object obj2 = this.f9157c;
        if (!(obj2 instanceof Number) || !(c1928m.f9157c instanceof Number)) {
            return obj2.equals(c1928m.f9157c);
        }
        double doubleValue = m11126o().doubleValue();
        double doubleValue2 = c1928m.m11126o().doubleValue();
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    @Override // com.google.gson.AbstractC1911i
    /* renamed from: g */
    public long mo11045g() {
        return m11128r() ? m11126o().longValue() : Long.parseLong(mo11046h());
    }

    @Override // com.google.gson.AbstractC1911i
    /* renamed from: h */
    public String mo11046h() {
        return m11128r() ? m11126o().toString() : m11127p() ? m11124m().toString() : (String) this.f9157c;
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f9157c == null) {
            return 31;
        }
        if (m11122q(this)) {
            doubleToLongBits = m11126o().longValue();
        } else {
            Object obj = this.f9157c;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(m11126o().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    /* renamed from: m */
    Boolean m11124m() {
        return (Boolean) this.f9157c;
    }

    /* renamed from: n */
    public double m11125n() {
        return m11128r() ? m11126o().doubleValue() : Double.parseDouble(mo11046h());
    }

    /* renamed from: o */
    public Number m11126o() {
        Object obj = this.f9157c;
        return obj instanceof String ? new LazilyParsedNumber((String) obj) : (Number) obj;
    }

    /* renamed from: p */
    public boolean m11127p() {
        return this.f9157c instanceof Boolean;
    }

    /* renamed from: r */
    public boolean m11128r() {
        return this.f9157c instanceof Number;
    }

    /* renamed from: t */
    public boolean m11129t() {
        return this.f9157c instanceof String;
    }

    /* renamed from: u */
    void m11130u(Object obj) {
        if (obj instanceof Character) {
            obj = String.valueOf(((Character) obj).charValue());
        } else {
            C1917a.m11088a((obj instanceof Number) || m11123s(obj));
        }
        this.f9157c = obj;
    }
}
