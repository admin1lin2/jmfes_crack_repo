package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import com.google.android.material.circularreveal.C1604b;
import p158x2.C3472a;

/* renamed from: com.google.android.material.circularreveal.c */
/* loaded from: classes.dex */
public interface InterfaceC1605c extends C1604b.a {

    /* renamed from: com.google.android.material.circularreveal.c$b */
    public static class b implements TypeEvaluator<e> {

        /* renamed from: b */
        public static final TypeEvaluator<e> f7536b = new b();

        /* renamed from: a */
        private final e f7537a = new e();

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e evaluate(float f6, e eVar, e eVar2) {
            this.f7537a.m9210b(C3472a.m17079d(eVar.f7540a, eVar2.f7540a, f6), C3472a.m17079d(eVar.f7541b, eVar2.f7541b, f6), C3472a.m17079d(eVar.f7542c, eVar2.f7542c, f6));
            return this.f7537a;
        }
    }

    /* renamed from: com.google.android.material.circularreveal.c$c */
    public static class c extends Property<InterfaceC1605c, e> {

        /* renamed from: a */
        public static final Property<InterfaceC1605c, e> f7538a = new c("circularReveal");

        private c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e get(InterfaceC1605c interfaceC1605c) {
            return interfaceC1605c.getRevealInfo();
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(InterfaceC1605c interfaceC1605c, e eVar) {
            interfaceC1605c.setRevealInfo(eVar);
        }
    }

    /* renamed from: com.google.android.material.circularreveal.c$d */
    public static class d extends Property<InterfaceC1605c, Integer> {

        /* renamed from: a */
        public static final Property<InterfaceC1605c, Integer> f7539a = new d("circularRevealScrimColor");

        private d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(InterfaceC1605c interfaceC1605c) {
            return Integer.valueOf(interfaceC1605c.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(InterfaceC1605c interfaceC1605c, Integer num) {
            interfaceC1605c.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* renamed from: com.google.android.material.circularreveal.c$e */
    public static class e {

        /* renamed from: a */
        public float f7540a;

        /* renamed from: b */
        public float f7541b;

        /* renamed from: c */
        public float f7542c;

        private e() {
        }

        public e(float f6, float f7, float f8) {
            this.f7540a = f6;
            this.f7541b = f7;
            this.f7542c = f8;
        }

        public e(e eVar) {
            this(eVar.f7540a, eVar.f7541b, eVar.f7542c);
        }

        /* renamed from: a */
        public boolean m9209a() {
            return this.f7542c == Float.MAX_VALUE;
        }

        /* renamed from: b */
        public void m9210b(float f6, float f7, float f8) {
            this.f7540a = f6;
            this.f7541b = f7;
            this.f7542c = f8;
        }

        /* renamed from: c */
        public void m9211c(e eVar) {
            m9210b(eVar.f7540a, eVar.f7541b, eVar.f7542c);
        }
    }

    /* renamed from: a */
    void mo9182a();

    /* renamed from: c */
    void mo9184c();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i6);

    void setRevealInfo(e eVar);
}
