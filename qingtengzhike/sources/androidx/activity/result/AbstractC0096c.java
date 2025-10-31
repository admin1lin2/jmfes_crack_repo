package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.InterfaceC0990l;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import p007b.AbstractC1328a;

/* renamed from: androidx.activity.result.c */
/* loaded from: classes.dex */
public abstract class AbstractC0096c {

    /* renamed from: a */
    private Random f229a = new Random();

    /* renamed from: b */
    private final Map<Integer, String> f230b = new HashMap();

    /* renamed from: c */
    final Map<String, Integer> f231c = new HashMap();

    /* renamed from: d */
    private final Map<String, c> f232d = new HashMap();

    /* renamed from: e */
    ArrayList<String> f233e = new ArrayList<>();

    /* renamed from: f */
    final transient Map<String, b<?>> f234f = new HashMap();

    /* renamed from: g */
    final Map<String, Object> f235g = new HashMap();

    /* renamed from: h */
    final Bundle f236h = new Bundle();

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* renamed from: androidx.activity.result.c$a */
    class a<I> extends AbstractC0095b<I> {

        /* renamed from: a */
        final /* synthetic */ String f237a;

        /* renamed from: b */
        final /* synthetic */ AbstractC1328a f238b;

        a(String str, AbstractC1328a abstractC1328a) {
            this.f237a = str;
            this.f238b = abstractC1328a;
        }

        @Override // androidx.activity.result.AbstractC0095b
        /* renamed from: a */
        public void mo243a() {
            AbstractC0096c.this.m252i(this.f237a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.activity.result.c$b */
    static class b<O> {

        /* renamed from: a */
        final InterfaceC0094a<O> f240a;

        /* renamed from: b */
        final AbstractC1328a<?, O> f241b;

        b(InterfaceC0094a<O> interfaceC0094a, AbstractC1328a<?, O> abstractC1328a) {
            this.f240a = interfaceC0094a;
            this.f241b = abstractC1328a;
        }
    }

    /* renamed from: androidx.activity.result.c$c */
    private static class c {

        /* renamed from: a */
        final Lifecycle f242a;

        /* renamed from: b */
        private final ArrayList<InterfaceC0990l> f243b;

        /* renamed from: a */
        void m253a() {
            Iterator<InterfaceC0990l> it = this.f243b.iterator();
            while (it.hasNext()) {
                this.f242a.mo5223c(it.next());
            }
            this.f243b.clear();
        }
    }

    /* renamed from: a */
    private void m244a(int i6, String str) {
        this.f230b.put(Integer.valueOf(i6), str);
        this.f231c.put(str, Integer.valueOf(i6));
    }

    /* renamed from: c */
    private <O> void m245c(String str, int i6, Intent intent, b<O> bVar) {
        if (bVar == null || bVar.f240a == null || !this.f233e.contains(str)) {
            this.f235g.remove(str);
            this.f236h.putParcelable(str, new ActivityResult(i6, intent));
        } else {
            bVar.f240a.mo242a(bVar.f241b.mo4840a(i6, intent));
            this.f233e.remove(str);
        }
    }

    /* renamed from: d */
    private int m246d() {
        int nextInt = this.f229a.nextInt(2147418112);
        while (true) {
            int i6 = nextInt + 65536;
            if (!this.f230b.containsKey(Integer.valueOf(i6))) {
                return i6;
            }
            nextInt = this.f229a.nextInt(2147418112);
        }
    }

    /* renamed from: h */
    private void m247h(String str) {
        if (this.f231c.get(str) != null) {
            return;
        }
        m244a(m246d(), str);
    }

    /* renamed from: b */
    public final boolean m248b(int i6, int i7, Intent intent) {
        String str = this.f230b.get(Integer.valueOf(i6));
        if (str == null) {
            return false;
        }
        m245c(str, i7, intent, this.f234f.get(str));
        return true;
    }

    /* renamed from: e */
    public final void m249e(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.f233e = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f229a = (Random) bundle.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
        this.f236h.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        for (int i6 = 0; i6 < stringArrayList.size(); i6++) {
            String str = stringArrayList.get(i6);
            if (this.f231c.containsKey(str)) {
                Integer remove = this.f231c.remove(str);
                if (!this.f236h.containsKey(str)) {
                    this.f230b.remove(remove);
                }
            }
            m244a(integerArrayList.get(i6).intValue(), stringArrayList.get(i6));
        }
    }

    /* renamed from: f */
    public final void m250f(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f231c.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f231c.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f233e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f236h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", this.f229a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final <I, O> AbstractC0095b<I> m251g(String str, AbstractC1328a<I, O> abstractC1328a, InterfaceC0094a<O> interfaceC0094a) {
        m247h(str);
        this.f234f.put(str, new b<>(interfaceC0094a, abstractC1328a));
        if (this.f235g.containsKey(str)) {
            Object obj = this.f235g.get(str);
            this.f235g.remove(str);
            interfaceC0094a.mo242a(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.f236h.getParcelable(str);
        if (activityResult != null) {
            this.f236h.remove(str);
            interfaceC0094a.mo242a(abstractC1328a.mo4840a(activityResult.m237m(), activityResult.m236f()));
        }
        return new a(str, abstractC1328a);
    }

    /* renamed from: i */
    final void m252i(String str) {
        Integer remove;
        if (!this.f233e.contains(str) && (remove = this.f231c.remove(str)) != null) {
            this.f230b.remove(remove);
        }
        this.f234f.remove(str);
        if (this.f235g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f235g.get(str));
            this.f235g.remove(str);
        }
        if (this.f236h.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f236h.getParcelable(str));
            this.f236h.remove(str);
        }
        c cVar = this.f232d.get(str);
        if (cVar != null) {
            cVar.m253a();
            this.f232d.remove(str);
        }
    }
}
