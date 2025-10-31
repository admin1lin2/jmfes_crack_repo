package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import androidx.core.content.res.C0523n;
import androidx.core.graphics.C0560f;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.vectordrawable.graphics.drawable.g */
/* loaded from: classes.dex */
public class C1242g {

    /* renamed from: androidx.vectordrawable.graphics.drawable.g$a */
    private static class a implements TypeEvaluator<C0560f.b[]> {

        /* renamed from: a */
        private C0560f.b[] f5646a;

        a() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0560f.b[] evaluate(float f6, C0560f.b[] bVarArr, C0560f.b[] bVarArr2) {
            if (!C0560f.m3164b(bVarArr, bVarArr2)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!C0560f.m3164b(this.f5646a, bVarArr)) {
                this.f5646a = C0560f.m3168f(bVarArr);
            }
            for (int i6 = 0; i6 < bVarArr.length; i6++) {
                this.f5646a[i6].m3177d(bVarArr[i6], bVarArr2[i6], f6);
            }
            return this.f5646a;
        }
    }

    /* renamed from: a */
    private static Animator m7043a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f6) {
        return m7044b(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.animation.Animator m7044b(android.content.Context r18, android.content.res.Resources r19, android.content.res.Resources.Theme r20, org.xmlpull.v1.XmlPullParser r21, android.util.AttributeSet r22, android.animation.AnimatorSet r23, int r24, float r25) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.C1242g.m7044b(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.animation.AnimatorSet, int, float):android.animation.Animator");
    }

    /* renamed from: c */
    private static Keyframe m7045c(Keyframe keyframe, float f6) {
        return keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(f6) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f6) : Keyframe.ofObject(f6);
    }

    /* renamed from: d */
    private static void m7046d(Keyframe[] keyframeArr, float f6, int i6, int i7) {
        float f7 = f6 / ((i7 - i6) + 2);
        while (i6 <= i7) {
            keyframeArr[i6].setFraction(keyframeArr[i6 - 1].getFraction() + f7);
            i6++;
        }
    }

    /* renamed from: e */
    private static PropertyValuesHolder m7047e(TypedArray typedArray, int i6, int i7, int i8, String str) {
        PropertyValuesHolder ofFloat;
        PropertyValuesHolder ofObject;
        TypedValue peekValue = typedArray.peekValue(i7);
        boolean z5 = peekValue != null;
        int i9 = z5 ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i8);
        boolean z6 = peekValue2 != null;
        int i10 = z6 ? peekValue2.type : 0;
        if (i6 == 4) {
            i6 = ((z5 && m7050h(i9)) || (z6 && m7050h(i10))) ? 3 : 0;
        }
        boolean z7 = i6 == 0;
        PropertyValuesHolder propertyValuesHolder = null;
        if (i6 != 2) {
            C1243h m7063a = i6 == 3 ? C1243h.m7063a() : null;
            if (z7) {
                if (z5) {
                    float dimension = i9 == 5 ? typedArray.getDimension(i7, 0.0f) : typedArray.getFloat(i7, 0.0f);
                    if (z6) {
                        ofFloat = PropertyValuesHolder.ofFloat(str, dimension, i10 == 5 ? typedArray.getDimension(i8, 0.0f) : typedArray.getFloat(i8, 0.0f));
                    } else {
                        ofFloat = PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    ofFloat = PropertyValuesHolder.ofFloat(str, i10 == 5 ? typedArray.getDimension(i8, 0.0f) : typedArray.getFloat(i8, 0.0f));
                }
                propertyValuesHolder = ofFloat;
            } else if (z5) {
                int dimension2 = i9 == 5 ? (int) typedArray.getDimension(i7, 0.0f) : m7050h(i9) ? typedArray.getColor(i7, 0) : typedArray.getInt(i7, 0);
                if (z6) {
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, dimension2, i10 == 5 ? (int) typedArray.getDimension(i8, 0.0f) : m7050h(i10) ? typedArray.getColor(i8, 0) : typedArray.getInt(i8, 0));
                } else {
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, dimension2);
                }
            } else if (z6) {
                propertyValuesHolder = PropertyValuesHolder.ofInt(str, i10 == 5 ? (int) typedArray.getDimension(i8, 0.0f) : m7050h(i10) ? typedArray.getColor(i8, 0) : typedArray.getInt(i8, 0));
            }
            if (propertyValuesHolder == null || m7063a == null) {
                return propertyValuesHolder;
            }
            propertyValuesHolder.setEvaluator(m7063a);
            return propertyValuesHolder;
        }
        String string = typedArray.getString(i7);
        String string2 = typedArray.getString(i8);
        C0560f.b[] m3166d = C0560f.m3166d(string);
        C0560f.b[] m3166d2 = C0560f.m3166d(string2);
        if (m3166d == null && m3166d2 == null) {
            return null;
        }
        if (m3166d == null) {
            if (m3166d2 != null) {
                return PropertyValuesHolder.ofObject(str, new a(), m3166d2);
            }
            return null;
        }
        a aVar = new a();
        if (m3166d2 == null) {
            ofObject = PropertyValuesHolder.ofObject(str, aVar, m3166d);
        } else {
            if (!C0560f.m3164b(m3166d, m3166d2)) {
                throw new InflateException(" Can't morph from " + string + " to " + string2);
            }
            ofObject = PropertyValuesHolder.ofObject(str, aVar, m3166d, m3166d2);
        }
        return ofObject;
    }

    /* renamed from: f */
    private static int m7048f(TypedArray typedArray, int i6, int i7) {
        TypedValue peekValue = typedArray.peekValue(i6);
        boolean z5 = peekValue != null;
        int i8 = z5 ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i7);
        boolean z6 = peekValue2 != null;
        return ((z5 && m7050h(i8)) || (z6 && m7050h(z6 ? peekValue2.type : 0))) ? 3 : 0;
    }

    /* renamed from: g */
    private static int m7049g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray m3036k = C0523n.m3036k(resources, theme, attributeSet, C1236a.f5626j);
        int i6 = 0;
        TypedValue m3037l = C0523n.m3037l(m3036k, xmlPullParser, "value", 0);
        if ((m3037l != null) && m7050h(m3037l.type)) {
            i6 = 3;
        }
        m3036k.recycle();
        return i6;
    }

    /* renamed from: h */
    private static boolean m7050h(int i6) {
        return i6 >= 28 && i6 <= 31;
    }

    /* renamed from: i */
    public static Animator m7051i(Context context, int i6) {
        return Build.VERSION.SDK_INT >= 24 ? AnimatorInflater.loadAnimator(context, i6) : m7052j(context, context.getResources(), context.getTheme(), i6);
    }

    /* renamed from: j */
    public static Animator m7052j(Context context, Resources resources, Resources.Theme theme, int i6) {
        return m7053k(context, resources, theme, i6, 1.0f);
    }

    /* renamed from: k */
    public static Animator m7053k(Context context, Resources resources, Resources.Theme theme, int i6, float f6) {
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = resources.getAnimation(i6);
                    return m7043a(context, resources, theme, xmlResourceParser, f6);
                } catch (IOException e6) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i6));
                    notFoundException.initCause(e6);
                    throw notFoundException;
                }
            } catch (XmlPullParserException e7) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i6));
                notFoundException2.initCause(e7);
                throw notFoundException2;
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }

    /* renamed from: l */
    private static ValueAnimator m7054l(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f6, XmlPullParser xmlPullParser) {
        TypedArray m3036k = C0523n.m3036k(resources, theme, attributeSet, C1236a.f5623g);
        TypedArray m3036k2 = C0523n.m3036k(resources, theme, attributeSet, C1236a.f5627k);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        m7059q(valueAnimator, m3036k, m3036k2, f6, xmlPullParser);
        int m3033h = C0523n.m3033h(m3036k, xmlPullParser, "interpolator", 0, 0);
        if (m3033h > 0) {
            valueAnimator.setInterpolator(C1241f.m7042a(context, m3033h));
        }
        m3036k.recycle();
        if (m3036k2 != null) {
            m3036k2.recycle();
        }
        return valueAnimator;
    }

    /* renamed from: m */
    private static Keyframe m7055m(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i6, XmlPullParser xmlPullParser) {
        TypedArray m3036k = C0523n.m3036k(resources, theme, attributeSet, C1236a.f5626j);
        float m3031f = C0523n.m3031f(m3036k, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue m3037l = C0523n.m3037l(m3036k, xmlPullParser, "value", 0);
        boolean z5 = m3037l != null;
        if (i6 == 4) {
            i6 = (z5 && m7050h(m3037l.type)) ? 3 : 0;
        }
        Keyframe ofInt = z5 ? i6 != 0 ? (i6 == 1 || i6 == 3) ? Keyframe.ofInt(m3031f, C0523n.m3032g(m3036k, xmlPullParser, "value", 0, 0)) : null : Keyframe.ofFloat(m3031f, C0523n.m3031f(m3036k, xmlPullParser, "value", 0, 0.0f)) : i6 == 0 ? Keyframe.ofFloat(m3031f) : Keyframe.ofInt(m3031f);
        int m3033h = C0523n.m3033h(m3036k, xmlPullParser, "interpolator", 1, 0);
        if (m3033h > 0) {
            ofInt.setInterpolator(C1241f.m7042a(context, m3033h));
        }
        m3036k.recycle();
        return ofInt;
    }

    /* renamed from: n */
    private static ObjectAnimator m7056n(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f6, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        m7054l(context, resources, theme, attributeSet, objectAnimator, f6, xmlPullParser);
        return objectAnimator;
    }

    /* renamed from: o */
    private static PropertyValuesHolder m7057o(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i6) {
        int size;
        PropertyValuesHolder propertyValuesHolder = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            }
            if (xmlPullParser.getName().equals("keyframe")) {
                if (i6 == 4) {
                    i6 = m7049g(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                Keyframe m7055m = m7055m(context, resources, theme, Xml.asAttributeSet(xmlPullParser), i6, xmlPullParser);
                if (m7055m != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(m7055m);
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null && (size = arrayList.size()) > 0) {
            Keyframe keyframe = (Keyframe) arrayList.get(0);
            Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
            float fraction = keyframe2.getFraction();
            if (fraction < 1.0f) {
                if (fraction < 0.0f) {
                    keyframe2.setFraction(1.0f);
                } else {
                    arrayList.add(arrayList.size(), m7045c(keyframe2, 1.0f));
                    size++;
                }
            }
            float fraction2 = keyframe.getFraction();
            if (fraction2 != 0.0f) {
                if (fraction2 < 0.0f) {
                    keyframe.setFraction(0.0f);
                } else {
                    arrayList.add(0, m7045c(keyframe, 0.0f));
                    size++;
                }
            }
            Keyframe[] keyframeArr = new Keyframe[size];
            arrayList.toArray(keyframeArr);
            for (int i7 = 0; i7 < size; i7++) {
                Keyframe keyframe3 = keyframeArr[i7];
                if (keyframe3.getFraction() < 0.0f) {
                    if (i7 == 0) {
                        keyframe3.setFraction(0.0f);
                    } else {
                        int i8 = size - 1;
                        if (i7 == i8) {
                            keyframe3.setFraction(1.0f);
                        } else {
                            int i9 = i7;
                            for (int i10 = i7 + 1; i10 < i8 && keyframeArr[i10].getFraction() < 0.0f; i10++) {
                                i9 = i10;
                            }
                            m7046d(keyframeArr, keyframeArr[i9 + 1].getFraction() - keyframeArr[i7 - 1].getFraction(), i7, i9);
                        }
                    }
                }
            }
            propertyValuesHolder = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
            if (i6 == 3) {
                propertyValuesHolder.setEvaluator(C1243h.m7063a());
            }
        }
        return propertyValuesHolder;
    }

    /* renamed from: p */
    private static PropertyValuesHolder[] m7058p(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        int i6;
        PropertyValuesHolder[] propertyValuesHolderArr = null;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType == 2 && xmlPullParser.getName().equals("propertyValuesHolder")) {
                TypedArray m3036k = C0523n.m3036k(resources, theme, attributeSet, C1236a.f5625i);
                String m3034i = C0523n.m3034i(m3036k, xmlPullParser, "propertyName", 3);
                int m3032g = C0523n.m3032g(m3036k, xmlPullParser, "valueType", 2, 4);
                PropertyValuesHolder m7057o = m7057o(context, resources, theme, xmlPullParser, m3034i, m3032g);
                if (m7057o == null) {
                    m7057o = m7047e(m3036k, m3032g, 0, 1, m3034i);
                }
                if (m7057o != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(m7057o);
                }
                m3036k.recycle();
            }
            xmlPullParser.next();
        }
        if (arrayList != null) {
            int size = arrayList.size();
            propertyValuesHolderArr = new PropertyValuesHolder[size];
            for (i6 = 0; i6 < size; i6++) {
                propertyValuesHolderArr[i6] = (PropertyValuesHolder) arrayList.get(i6);
            }
        }
        return propertyValuesHolderArr;
    }

    /* renamed from: q */
    private static void m7059q(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f6, XmlPullParser xmlPullParser) {
        long m3032g = C0523n.m3032g(typedArray, xmlPullParser, "duration", 1, 300);
        long m3032g2 = C0523n.m3032g(typedArray, xmlPullParser, "startOffset", 2, 0);
        int m3032g3 = C0523n.m3032g(typedArray, xmlPullParser, "valueType", 7, 4);
        if (C0523n.m3035j(xmlPullParser, "valueFrom") && C0523n.m3035j(xmlPullParser, "valueTo")) {
            if (m3032g3 == 4) {
                m3032g3 = m7048f(typedArray, 5, 6);
            }
            PropertyValuesHolder m7047e = m7047e(typedArray, m3032g3, 5, 6, "");
            if (m7047e != null) {
                valueAnimator.setValues(m7047e);
            }
        }
        valueAnimator.setDuration(m3032g);
        valueAnimator.setStartDelay(m3032g2);
        valueAnimator.setRepeatCount(C0523n.m3032g(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(C0523n.m3032g(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            m7060r(valueAnimator, typedArray2, m3032g3, f6, xmlPullParser);
        }
    }

    /* renamed from: r */
    private static void m7060r(ValueAnimator valueAnimator, TypedArray typedArray, int i6, float f6, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String m3034i = C0523n.m3034i(typedArray, xmlPullParser, "pathData", 1);
        if (m3034i == null) {
            objectAnimator.setPropertyName(C0523n.m3034i(typedArray, xmlPullParser, "propertyName", 0));
            return;
        }
        String m3034i2 = C0523n.m3034i(typedArray, xmlPullParser, "propertyXName", 2);
        String m3034i3 = C0523n.m3034i(typedArray, xmlPullParser, "propertyYName", 3);
        if (i6 != 2) {
        }
        if (m3034i2 != null || m3034i3 != null) {
            m7061s(C0560f.m3167e(m3034i), objectAnimator, f6 * 0.5f, m3034i2, m3034i3);
            return;
        }
        throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    }

    /* renamed from: s */
    private static void m7061s(Path path, ObjectAnimator objectAnimator, float f6, String str, String str2) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        float f7 = 0.0f;
        arrayList.add(Float.valueOf(0.0f));
        float f8 = 0.0f;
        do {
            f8 += pathMeasure.getLength();
            arrayList.add(Float.valueOf(f8));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int min = Math.min(100, ((int) (f8 / f6)) + 1);
        float[] fArr = new float[min];
        float[] fArr2 = new float[min];
        float[] fArr3 = new float[2];
        float f9 = f8 / (min - 1);
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 >= min) {
                break;
            }
            pathMeasure2.getPosTan(f7 - ((Float) arrayList.get(i7)).floatValue(), fArr3, null);
            fArr[i6] = fArr3[0];
            fArr2[i6] = fArr3[1];
            f7 += f9;
            int i8 = i7 + 1;
            if (i8 < arrayList.size() && f7 > ((Float) arrayList.get(i8)).floatValue()) {
                pathMeasure2.nextContour();
                i7 = i8;
            }
            i6++;
        }
        PropertyValuesHolder ofFloat = str != null ? PropertyValuesHolder.ofFloat(str, fArr) : null;
        PropertyValuesHolder ofFloat2 = str2 != null ? PropertyValuesHolder.ofFloat(str2, fArr2) : null;
        if (ofFloat == null) {
            objectAnimator.setValues(ofFloat2);
        } else if (ofFloat2 == null) {
            objectAnimator.setValues(ofFloat);
        } else {
            objectAnimator.setValues(ofFloat, ofFloat2);
        }
    }
}
