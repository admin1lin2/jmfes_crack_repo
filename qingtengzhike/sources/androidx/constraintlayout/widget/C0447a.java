package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.constraintlayout.widget.a */
/* loaded from: classes.dex */
public class C0447a {

    /* renamed from: a */
    private final ConstraintLayout f2813a;

    /* renamed from: b */
    C0448b f2814b;

    /* renamed from: c */
    int f2815c = -1;

    /* renamed from: d */
    int f2816d = -1;

    /* renamed from: e */
    private SparseArray<a> f2817e = new SparseArray<>();

    /* renamed from: f */
    private SparseArray<C0448b> f2818f = new SparseArray<>();

    /* renamed from: androidx.constraintlayout.widget.a$a */
    static class a {

        /* renamed from: a */
        int f2819a;

        /* renamed from: b */
        ArrayList<b> f2820b = new ArrayList<>();

        /* renamed from: c */
        int f2821c;

        /* renamed from: d */
        C0448b f2822d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f2821c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0451e.State);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.State_android_id) {
                    this.f2819a = obtainStyledAttributes.getResourceId(index, this.f2819a);
                } else if (index == C0451e.State_constraints) {
                    this.f2821c = obtainStyledAttributes.getResourceId(index, this.f2821c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2821c);
                    context.getResources().getResourceName(this.f2821c);
                    if ("layout".equals(resourceTypeName)) {
                        C0448b c0448b = new C0448b();
                        this.f2822d = c0448b;
                        c0448b.m2639n(context, this.f2821c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        void m2602a(b bVar) {
            this.f2820b.add(bVar);
        }

        /* renamed from: b */
        public int m2603b(float f6, float f7) {
            for (int i6 = 0; i6 < this.f2820b.size(); i6++) {
                if (this.f2820b.get(i6).m2604a(f6, f7)) {
                    return i6;
                }
            }
            return -1;
        }
    }

    /* renamed from: androidx.constraintlayout.widget.a$b */
    static class b {

        /* renamed from: a */
        float f2823a;

        /* renamed from: b */
        float f2824b;

        /* renamed from: c */
        float f2825c;

        /* renamed from: d */
        float f2826d;

        /* renamed from: e */
        int f2827e;

        /* renamed from: f */
        C0448b f2828f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f2823a = Float.NaN;
            this.f2824b = Float.NaN;
            this.f2825c = Float.NaN;
            this.f2826d = Float.NaN;
            this.f2827e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0451e.Variant);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.Variant_constraints) {
                    this.f2827e = obtainStyledAttributes.getResourceId(index, this.f2827e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2827e);
                    context.getResources().getResourceName(this.f2827e);
                    if ("layout".equals(resourceTypeName)) {
                        C0448b c0448b = new C0448b();
                        this.f2828f = c0448b;
                        c0448b.m2639n(context, this.f2827e);
                    }
                } else if (index == C0451e.Variant_region_heightLessThan) {
                    this.f2826d = obtainStyledAttributes.getDimension(index, this.f2826d);
                } else if (index == C0451e.Variant_region_heightMoreThan) {
                    this.f2824b = obtainStyledAttributes.getDimension(index, this.f2824b);
                } else if (index == C0451e.Variant_region_widthLessThan) {
                    this.f2825c = obtainStyledAttributes.getDimension(index, this.f2825c);
                } else if (index == C0451e.Variant_region_widthMoreThan) {
                    this.f2823a = obtainStyledAttributes.getDimension(index, this.f2823a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        boolean m2604a(float f6, float f7) {
            if (!Float.isNaN(this.f2823a) && f6 < this.f2823a) {
                return false;
            }
            if (!Float.isNaN(this.f2824b) && f7 < this.f2824b) {
                return false;
            }
            if (Float.isNaN(this.f2825c) || f6 <= this.f2825c) {
                return Float.isNaN(this.f2826d) || f7 <= this.f2826d;
            }
            return false;
        }
    }

    C0447a(Context context, ConstraintLayout constraintLayout, int i6) {
        this.f2813a = constraintLayout;
        m2598a(context, i6);
    }

    /* renamed from: a */
    private void m2598a(Context context, int i6) {
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            int eventType = xml.getEventType();
            a aVar = null;
            while (true) {
                char c6 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                c6 = 2;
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
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                c6 = 0;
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
                        aVar = new a(context, xml);
                        this.f2817e.put(aVar.f2819a, aVar);
                    } else if (c6 == 3) {
                        b bVar = new b(context, xml);
                        if (aVar != null) {
                            aVar.m2602a(bVar);
                        }
                    } else if (c6 == 4) {
                        m2599b(context, xml);
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        } catch (XmlPullParserException e7) {
            e7.printStackTrace();
        }
    }

    /* renamed from: b */
    private void m2599b(Context context, XmlPullParser xmlPullParser) {
        C0448b c0448b = new C0448b();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i6 = 0; i6 < attributeCount; i6++) {
            String attributeName = xmlPullParser.getAttributeName(i6);
            String attributeValue = xmlPullParser.getAttributeValue(i6);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                c0448b.m2628D(context, xmlPullParser);
                this.f2818f.put(identifier, c0448b);
                return;
            }
        }
    }

    /* renamed from: c */
    public void m2600c(AbstractC0449c abstractC0449c) {
    }

    /* renamed from: d */
    public void m2601d(int i6, float f6, float f7) {
        int m2603b;
        int i7 = this.f2815c;
        if (i7 == i6) {
            a valueAt = i6 == -1 ? this.f2817e.valueAt(0) : this.f2817e.get(i7);
            int i8 = this.f2816d;
            if ((i8 == -1 || !valueAt.f2820b.get(i8).m2604a(f6, f7)) && this.f2816d != (m2603b = valueAt.m2603b(f6, f7))) {
                C0448b c0448b = m2603b == -1 ? this.f2814b : valueAt.f2820b.get(m2603b).f2828f;
                if (m2603b != -1) {
                    int i9 = valueAt.f2820b.get(m2603b).f2827e;
                }
                if (c0448b == null) {
                    return;
                }
                this.f2816d = m2603b;
                c0448b.m2635i(this.f2813a);
                return;
            }
            return;
        }
        this.f2815c = i6;
        a aVar = this.f2817e.get(i6);
        int m2603b2 = aVar.m2603b(f6, f7);
        C0448b c0448b2 = m2603b2 == -1 ? aVar.f2822d : aVar.f2820b.get(m2603b2).f2828f;
        if (m2603b2 != -1) {
            int i10 = aVar.f2820b.get(m2603b2).f2827e;
        }
        if (c0448b2 != null) {
            this.f2816d = m2603b2;
            c0448b2.m2635i(this.f2813a);
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i6 + ", dim =" + f6 + ", " + f7);
    }
}
