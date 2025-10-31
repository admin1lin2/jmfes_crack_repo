package com.github.barteksc.pdfviewer;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import p060i2.C2537b;
import p081l2.C2935a;

/* renamed from: com.github.barteksc.pdfviewer.b */
/* loaded from: classes.dex */
class C1506b {

    /* renamed from: a */
    private final PriorityQueue<C2537b> f6841a;

    /* renamed from: b */
    private final PriorityQueue<C2537b> f6842b;

    /* renamed from: c */
    private final List<C2537b> f6843c;

    /* renamed from: d */
    private final Object f6844d = new Object();

    /* renamed from: e */
    private final a f6845e;

    /* renamed from: com.github.barteksc.pdfviewer.b$a */
    class a implements Comparator<C2537b> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C2537b c2537b, C2537b c2537b2) {
            if (c2537b.m13486a() == c2537b2.m13486a()) {
                return 0;
            }
            return c2537b.m13486a() > c2537b2.m13486a() ? 1 : -1;
        }
    }

    public C1506b() {
        a aVar = new a();
        this.f6845e = aVar;
        this.f6842b = new PriorityQueue<>(C2935a.a.f12863a, aVar);
        this.f6841a = new PriorityQueue<>(C2935a.a.f12863a, aVar);
        this.f6843c = new ArrayList();
    }

    /* renamed from: a */
    private void m8293a(Collection<C2537b> collection, C2537b c2537b) {
        Iterator<C2537b> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next().equals(c2537b)) {
                c2537b.m13489d().recycle();
                return;
            }
        }
        collection.add(c2537b);
    }

    /* renamed from: e */
    private static C2537b m8294e(PriorityQueue<C2537b> priorityQueue, C2537b c2537b) {
        Iterator<C2537b> it = priorityQueue.iterator();
        while (it.hasNext()) {
            C2537b next = it.next();
            if (next.equals(c2537b)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: h */
    private void m8295h() {
        synchronized (this.f6844d) {
            while (this.f6842b.size() + this.f6841a.size() >= C2935a.a.f12863a && !this.f6841a.isEmpty()) {
                this.f6841a.poll().m13489d().recycle();
            }
            while (this.f6842b.size() + this.f6841a.size() >= C2935a.a.f12863a && !this.f6842b.isEmpty()) {
                this.f6842b.poll().m13489d().recycle();
            }
        }
    }

    /* renamed from: b */
    public void m8296b(C2537b c2537b) {
        synchronized (this.f6844d) {
            m8295h();
            this.f6842b.offer(c2537b);
        }
    }

    /* renamed from: c */
    public void m8297c(C2537b c2537b) {
        synchronized (this.f6843c) {
            while (this.f6843c.size() >= C2935a.a.f12864b) {
                this.f6843c.remove(0).m13489d().recycle();
            }
            m8293a(this.f6843c, c2537b);
        }
    }

    /* renamed from: d */
    public boolean m8298d(int i6, RectF rectF) {
        C2537b c2537b = new C2537b(i6, null, rectF, true, 0);
        synchronized (this.f6843c) {
            Iterator<C2537b> it = this.f6843c.iterator();
            while (it.hasNext()) {
                if (it.next().equals(c2537b)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: f */
    public List<C2537b> m8299f() {
        ArrayList arrayList;
        synchronized (this.f6844d) {
            arrayList = new ArrayList(this.f6841a);
            arrayList.addAll(this.f6842b);
        }
        return arrayList;
    }

    /* renamed from: g */
    public List<C2537b> m8300g() {
        List<C2537b> list;
        synchronized (this.f6843c) {
            list = this.f6843c;
        }
        return list;
    }

    /* renamed from: i */
    public void m8301i() {
        synchronized (this.f6844d) {
            this.f6841a.addAll(this.f6842b);
            this.f6842b.clear();
        }
    }

    /* renamed from: j */
    public void m8302j() {
        synchronized (this.f6844d) {
            Iterator<C2537b> it = this.f6841a.iterator();
            while (it.hasNext()) {
                it.next().m13489d().recycle();
            }
            this.f6841a.clear();
            Iterator<C2537b> it2 = this.f6842b.iterator();
            while (it2.hasNext()) {
                it2.next().m13489d().recycle();
            }
            this.f6842b.clear();
        }
        synchronized (this.f6843c) {
            Iterator<C2537b> it3 = this.f6843c.iterator();
            while (it3.hasNext()) {
                it3.next().m13489d().recycle();
            }
            this.f6843c.clear();
        }
    }

    /* renamed from: k */
    public boolean m8303k(int i6, RectF rectF, int i7) {
        C2537b c2537b = new C2537b(i6, null, rectF, false, 0);
        synchronized (this.f6844d) {
            C2537b m8294e = m8294e(this.f6841a, c2537b);
            boolean z5 = true;
            if (m8294e == null) {
                if (m8294e(this.f6842b, c2537b) == null) {
                    z5 = false;
                }
                return z5;
            }
            this.f6841a.remove(m8294e);
            m8294e.m13491f(i7);
            this.f6842b.offer(m8294e);
            return true;
        }
    }
}
