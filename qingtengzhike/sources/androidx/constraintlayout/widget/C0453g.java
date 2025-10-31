package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.constraintlayout.widget.g */
/* loaded from: classes.dex */
public class C0453g {

    /* renamed from: a */
    int f2970a = -1;

    /* renamed from: b */
    int f2971b = -1;

    /* renamed from: c */
    int f2972c = -1;

    /* renamed from: d */
    private SparseArray<a> f2973d = new SparseArray<>();

    /* renamed from: e */
    private SparseArray<C0448b> f2974e = new SparseArray<>();

    /* renamed from: androidx.constraintlayout.widget.g$a */
    static class a {

        /* renamed from: a */
        int f2975a;

        /* renamed from: b */
        ArrayList<b> f2976b = new ArrayList<>();

        /* renamed from: c */
        int f2977c;

        /* renamed from: d */
        boolean f2978d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f2977c = -1;
            this.f2978d = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0451e.State);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.State_android_id) {
                    this.f2975a = obtainStyledAttributes.getResourceId(index, this.f2975a);
                } else if (index == C0451e.State_constraints) {
                    this.f2977c = obtainStyledAttributes.getResourceId(index, this.f2977c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2977c);
                    context.getResources().getResourceName(this.f2977c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f2978d = true;
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        void m2677a(b bVar) {
            this.f2976b.add(bVar);
        }

        /* renamed from: b */
        public int m2678b(float f6, float f7) {
            for (int i6 = 0; i6 < this.f2976b.size(); i6++) {
                if (this.f2976b.get(i6).m2679a(f6, f7)) {
                    return i6;
                }
            }
            return -1;
        }
    }

    /* renamed from: androidx.constraintlayout.widget.g$b */
    static class b {

        /* renamed from: a */
        float f2979a;

        /* renamed from: b */
        float f2980b;

        /* renamed from: c */
        float f2981c;

        /* renamed from: d */
        float f2982d;

        /* renamed from: e */
        int f2983e;

        /* renamed from: f */
        boolean f2984f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f2979a = Float.NaN;
            this.f2980b = Float.NaN;
            this.f2981c = Float.NaN;
            this.f2982d = Float.NaN;
            this.f2983e = -1;
            this.f2984f = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0451e.Variant);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.Variant_constraints) {
                    this.f2983e = obtainStyledAttributes.getResourceId(index, this.f2983e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2983e);
                    context.getResources().getResourceName(this.f2983e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f2984f = true;
                    }
                } else if (index == C0451e.Variant_region_heightLessThan) {
                    this.f2982d = obtainStyledAttributes.getDimension(index, this.f2982d);
                } else if (index == C0451e.Variant_region_heightMoreThan) {
                    this.f2980b = obtainStyledAttributes.getDimension(index, this.f2980b);
                } else if (index == C0451e.Variant_region_widthLessThan) {
                    this.f2981c = obtainStyledAttributes.getDimension(index, this.f2981c);
                } else if (index == C0451e.Variant_region_widthMoreThan) {
                    this.f2979a = obtainStyledAttributes.getDimension(index, this.f2979a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        boolean m2679a(float f6, float f7) {
            if (!Float.isNaN(this.f2979a) && f6 < this.f2979a) {
                return false;
            }
            if (!Float.isNaN(this.f2980b) && f7 < this.f2980b) {
                return false;
            }
            if (Float.isNaN(this.f2981c) || f6 <= this.f2981c) {
                return Float.isNaN(this.f2982d) || f7 <= this.f2982d;
            }
            return false;
        }
    }

    public C0453g(Context context, XmlPullParser xmlPullParser) {
        m2673b(context, xmlPullParser);
    }

    /* renamed from: b */
    private void m2673b(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0451e.StateSet);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            if (index == C0451e.StateSet_defaultState) {
                this.f2970a = obtainStyledAttributes.getResourceId(index, this.f2970a);
            }
        }
        obtainStyledAttributes.recycle();
        try {
            int eventType = xmlPullParser.getEventType();
            a aVar = null;
            while (true) {
                char c6 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    if (c6 == 2) {
                        aVar = new a(context, xmlPullParser);
                        this.f2973d.put(aVar.f2975a, aVar);
                    } else if (c6 == 3) {
                        b bVar = new b(context, xmlPullParser);
                        if (aVar != null) {
                            aVar.m2677a(bVar);
                        }
                    }
                } else if (eventType != 3) {
                    continue;
                } else if ("StateSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }

    /* renamed from: a */
    public int m2674a(int i6, int i7, float f6, float f7) {
        a aVar = this.f2973d.get(i7);
        if (aVar == null) {
            return i7;
        }
        if (f6 == -1.0f || f7 == -1.0f) {
            if (aVar.f2977c == i6) {
                return i6;
            }
            Iterator<b> it = aVar.f2976b.iterator();
            while (it.hasNext()) {
                if (i6 == it.next().f2983e) {
                    return i6;
                }
            }
            return aVar.f2977c;
        }
        Iterator<b> it2 = aVar.f2976b.iterator();
        b bVar = null;
        while (it2.hasNext()) {
            b next = it2.next();
            if (next.m2679a(f6, f7)) {
                if (i6 == next.f2983e) {
                    return i6;
                }
                bVar = next;
            }
        }
        return bVar != null ? bVar.f2983e : aVar.f2977c;
    }

    /* renamed from: c */
    public int m2675c(int i6, int i7, int i8) {
        return m2676d(-1, i6, i7, i8);
    }

    /* renamed from: d */
    public int m2676d(int i6, int i7, float f6, float f7) {
        int m2678b;
        if (i6 == i7) {
            a valueAt = i7 == -1 ? this.f2973d.valueAt(0) : this.f2973d.get(this.f2971b);
            if (valueAt == null) {
                return -1;
            }
            return ((this.f2972c == -1 || !valueAt.f2976b.get(i6).m2679a(f6, f7)) && i6 != (m2678b = valueAt.m2678b(f6, f7))) ? m2678b == -1 ? valueAt.f2977c : valueAt.f2976b.get(m2678b).f2983e : i6;
        }
        a aVar = this.f2973d.get(i7);
        if (aVar == null) {
            return -1;
        }
        int m2678b2 = aVar.m2678b(f6, f7);
        return m2678b2 == -1 ? aVar.f2977c : aVar.f2976b.get(m2678b2).f2983e;
    }
}
