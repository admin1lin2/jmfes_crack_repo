package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.constraintlayout.motion.widget.g */
/* loaded from: classes.dex */
public class C0420g {

    /* renamed from: b */
    static HashMap<String, Constructor<? extends AbstractC0417d>> f2265b;

    /* renamed from: a */
    private HashMap<Integer, ArrayList<AbstractC0417d>> f2266a = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends AbstractC0417d>> hashMap = new HashMap<>();
        f2265b = hashMap;
        try {
            hashMap.put("KeyAttribute", C0418e.class.getConstructor(new Class[0]));
            f2265b.put("KeyPosition", C0421h.class.getConstructor(new Class[0]));
            f2265b.put("KeyCycle", C0419f.class.getConstructor(new Class[0]));
            f2265b.put("KeyTimeCycle", C0423j.class.getConstructor(new Class[0]));
            f2265b.put("KeyTrigger", C0424k.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException e6) {
            Log.e("KeyFrames", "unable to load", e6);
        }
    }

    public C0420g() {
    }

    public C0420g(Context context, XmlPullParser xmlPullParser) {
        Exception e6;
        AbstractC0417d abstractC0417d;
        Constructor<? extends AbstractC0417d> constructor;
        try {
            int eventType = xmlPullParser.getEventType();
            AbstractC0417d abstractC0417d2 = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (f2265b.containsKey(name)) {
                        try {
                            constructor = f2265b.get(name);
                        } catch (Exception e7) {
                            AbstractC0417d abstractC0417d3 = abstractC0417d2;
                            e6 = e7;
                            abstractC0417d = abstractC0417d3;
                        }
                        if (constructor == null) {
                            throw new NullPointerException("Keymaker for " + name + " not found");
                        }
                        abstractC0417d = constructor.newInstance(new Object[0]);
                        try {
                            abstractC0417d.mo2156e(context, Xml.asAttributeSet(xmlPullParser));
                            m2241c(abstractC0417d);
                        } catch (Exception e8) {
                            e6 = e8;
                            Log.e("KeyFrames", "unable to create ", e6);
                            abstractC0417d2 = abstractC0417d;
                            eventType = xmlPullParser.next();
                        }
                        abstractC0417d2 = abstractC0417d;
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (abstractC0417d2 != null) {
                            HashMap<String, ConstraintAttribute> hashMap = abstractC0417d2.f2225e;
                            if (hashMap == null) {
                            }
                            ConstraintAttribute.m2545i(context, xmlPullParser, hashMap);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && abstractC0417d2 != null && (hashMap = abstractC0417d2.f2225e) != null) {
                        ConstraintAttribute.m2545i(context, xmlPullParser, hashMap);
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e9) {
            e9.printStackTrace();
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m2239a(C0426m c0426m) {
        ArrayList<AbstractC0417d> arrayList = this.f2266a.get(-1);
        if (arrayList != null) {
            c0426m.m2326b(arrayList);
        }
    }

    /* renamed from: b */
    public void m2240b(C0426m c0426m) {
        ArrayList<AbstractC0417d> arrayList = this.f2266a.get(Integer.valueOf(c0426m.f2366c));
        if (arrayList != null) {
            c0426m.m2326b(arrayList);
        }
        ArrayList<AbstractC0417d> arrayList2 = this.f2266a.get(-1);
        if (arrayList2 != null) {
            Iterator<AbstractC0417d> it = arrayList2.iterator();
            while (it.hasNext()) {
                AbstractC0417d next = it.next();
                if (next.m2157f(((ConstraintLayout.LayoutParams) c0426m.f2365b.getLayoutParams()).f2735c0)) {
                    c0426m.m2325a(next);
                }
            }
        }
    }

    /* renamed from: c */
    public void m2241c(AbstractC0417d abstractC0417d) {
        if (!this.f2266a.containsKey(Integer.valueOf(abstractC0417d.f2222b))) {
            this.f2266a.put(Integer.valueOf(abstractC0417d.f2222b), new ArrayList<>());
        }
        ArrayList<AbstractC0417d> arrayList = this.f2266a.get(Integer.valueOf(abstractC0417d.f2222b));
        if (arrayList != null) {
            arrayList.add(abstractC0417d);
        }
    }

    /* renamed from: d */
    public ArrayList<AbstractC0417d> m2242d(int i6) {
        return this.f2266a.get(Integer.valueOf(i6));
    }
}
